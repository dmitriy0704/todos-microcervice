> что значит в keycloak We are sorry... HTTPS required

Сообщение «We are sorry… HTTPS required» в Keycloak означает, что вы пытаетесь
открыть страницу (обычно консоль администратора или форму входа) по обычному
HTTP с внешнего/нелокального адреса, тогда как политика безопасности реалма (SSL
Required) запрещает незащищённое подключение. [1]
(https://stackoverflow.com/questions/30622599/https-required-while-logging-in-to-keycloak-as-admin), [2]
(https://github.com/quarkusio/quarkus/discussions/48905), [3]
(https://www.reddit.com/r/KeyCloak/comments/1ok9qx6/keycloak_https_required_error/?tl=ru)

Почему это происходит

• По умолчанию Keycloak требует HTTPS для всех запросов, кроме локальных и
частных адресов (localhost, 127.0.0.1, 10.x.x.x, 192.168.x.x, 172.16.x.x).
• Если вы открываете Keycloak по внешнему IP-адресу или домену без
SSL-сертификата (либо прокси не передаёт заголовки HTTPS), сервер блокирует
доступ по HTTP. [1]
(https://stackoverflow.com/questions/30622599/https-required-while-logging-in-to-keycloak-as-admin), [2]
(https://github.com/quarkusio/quarkus/discussions/48905), [3]
(https://serverfault.com/questions/1195834/fix-were-sorry-https-required-issue-while-running-keycloak-26-4-0-on-aws-ec2)

Как это исправляют

• Для продакшена: настраивают HTTPS — обычно через обратный прокси (например,
Nginx или Caddy) с сертификатом.
• Для локального теста/разработки: отключают требование SSL для реалма через
интерфейс (Realm Settings → Login → Require SSL) или утилиту kcadm.sh
(sslRequired=NONE), либо заходят через локальный адрес / SSH-туннель. [1]
(https://stackoverflow.com/questions/30622599/https-required-while-logging-in-to-keycloak-as-admin), [2]
(https://serverfault.com/questions/1195834/fix-were-sorry-https-required-issue-while-running-keycloak-26-4-0-on-aws-ec2), [3]
(https://timeweb.cloud/tutorials/servers/nastrojka-keycloak)
Подробный разбор отключения SSL в тестовой среде описан в инструкции по
настройке Keycloak на Timeweb Cloud, а обсуждение настройки HTTPS через прокси и
сертификаты доступно в теме на Server Fault. [1]
(https://serverfault.com/questions/1195834/fix-were-sorry-https-required-issue-while-running-keycloak-26-4-0-on-aws-ec2), [2]
(https://timeweb.cloud/tutorials/servers/nastrojka-keycloak)
Подскажите, где запущен Keycloak (локально, в Docker или на удалённом сервере) и
это тестовая среда или продакшен? Тогда смогу подсказать точные шаги под ваш
случай.


> запущено локально в kind, я не могу зайти в админку. в kind развернут keycloak
> deployment и keycloak postgres deployment. может как-то сбросить можно?

Чтобы попасть в админку без настройки сертификатов, отключите требование SSL
напрямую в базе данных PostgreSQL или через консоль пода Keycloak (либо
пробросьте порт так, чтобы адрес определялся как localhost).
В kind (Kubernetes in Docker) ошибка возникает потому, что трафик до пода идёт
через виртуальную сеть Docker/CNI, и Keycloak видит IP-адрес прокси/узла,
который не воспринимает как localhost.
Ниже — два самых быстрых способа решить проблему локально.

Способ 1: Самый быстрый (через kubectl port-forward)

Если вы заходите через Ingress или NodePort по внешнему IP/домену, просто
пробросьте порт напрямую к поду или сервису Keycloak:

```bash
kubectl port-forward svc/<имя-сервиса-keycloak> 8080:8080
```

Используйте код с осторожностью.
После этого откройте в браузере http://localhost:8080/admin. Для localhost
Keycloak разрешает HTTP по умолчанию.
Зайдя в админку, сразу отключите SSL для реалма master (и остальных, если есть),
чтобы потом заходить через Ingress:

1. Перейдите в Realm Settings → вкладка Login.
2. В пункте Require SSL выберите None.
3. Нажмите Save.

Способ 2: Через утилиту kcadm.sh внутри пода (без port-forward)

Если зайти через localhost не получается, выполните команды внутри запущенного
пода Keycloak:

1. Подключитесь к терминалу пода:
   ```bash
   kubectl exec -it <имя-пода-keycloak> -- bash
   ```
   Используйте код с осторожностью.
2. Авторизуйтесь через CLI-админку (укажите логин и пароль администратора,
   заданные при деплое):
   ```bash
   /opt/keycloak/bin/kcadm.sh config credentials --server http://localhost:8080 --realm master --user admin --password <ваш_пароль>
   ```
   Используйте код с осторожностью.
3. Отключите требование SSL для реалма master:
   ```bash
   /opt/keycloak/bin/kcadm.sh update realms/master -s sslRequired=NONE
   ```
   Используйте код с осторожностью. (Если у вас есть другие реалмы, выполните ту
   же команду, заменив master на имя нужного реалма).

Способ 3: Сброс через PostgreSQL (если пароль админа неизвестен)

Если у вас есть деплоймент Postgres, можно поменять настройку прямо в таблице
REALM (после этого нужно перезапустить под Keycloak, чтобы сбросить кэш):

1. Подключитесь к поду Postgres:
   ```bash
   kubectl exec -it <имя-пода-postgres> -- psql -U <db_user> -d <db_name>
   ```
   Используйте код с осторожностью.
2. Выполните SQL-запрос:
   ```sql
   UPDATE realm SET ssl_required = 'NONE';
   ```
   Используйте код с осторожностью.
3. Перезапустите под Keycloak, чтобы он перечитал настройки из базы:
   ```bash
   kubectl rollout restart deployment/<имя-deployment-keycloak>
   ```
   Используйте код с осторожностью. (Примечание: для работы в Kubernetes за
   Ingress-контроллером также важно, чтобы в деплойменте Keycloak были заданы
   переменные окружения KC_PROXY_HEADERS=xforwarded (для свежих версий Keycloak)
   и KC_HTTP_ENABLED=true, иначе админка может бесконечно редиректить или не
   загружать скрипты).
   Если после отключения SSL админка всё равно не загружается или выдаёт ошибку
   заголовков, напишите:
   • Какая версия Keycloak используется
   • Какой способ доступа настроен в kind (Ingress, NodePort или Port-forward)
   Помогу поправить переменные окружения в вашем Deployment.

> 26.0, ingress


Для Keycloak 26.0 за Ingress на HTTP вам нужно выполнить два шага: настроить
переменные окружения в Deployment (чтобы Keycloak корректно принимал заголовки
от Ingress без TLS) и отключить sslRequired в базе или через kcadm.
В 26-й версии Keycloak изменил конфигурацию прокси: старые параметры
(KC_PROXY=edge) удалены, вместо них используется KC_PROXY_HEADERS и
KC_HOSTNAME_STRICT.

Шаг 1. Обновите env в вашем Deployment Keycloak

Добавьте или исправьте следующие переменные окружения в манифесте Deployment
(если Ingress работает по HTTP без SSL-сертификата):

```yaml
env:
  - name: KC_HTTP_ENABLED
    value: "true"
  - name: KC_PROXY_HEADERS
    value: "xforwarded"
  - name: KC_HOSTNAME_STRICT
    value: "false"
```  

Используйте код с осторожностью.
• KC_HTTP_ENABLED=true — разрешает Keycloak принимать обычный HTTP-трафик.
• KC_PROXY_HEADERS=xforwarded — указывает, что перед Keycloak стоит reverse
proxy (Ingress), который передаёт заголовки X-Forwarded-*.
• KC_HOSTNAME_STRICT=false — отключает строгую привязку к конкретному
HTTPS-домену, что избавляет от бесконечных редиректов и проблем с загрузкой
статики/скриптов в админке при локальном доступе через Ingress. (Если вы всё же
прописываете KC_HOSTNAME, то в версии 26.0 туда можно передать полный URL с
протоколом, например http://keycloak.local, но для локального kind проще
поставить KC_HOSTNAME_STRICT=false).

Шаг 2. Сбросьте sslRequired для реалма master

После применения нового Deployment под перезапустится, но в базе данных для
master всё ещё останется правило EXTERNAL. Выполните в терминале любую из двух
команд:
Вариант А — через kcadm.sh (если знаете пароль админа):

```bash
kubectl exec -it <имя-пода-keycloak> -- bash -c '
/opt/keycloak/bin/kcadm.sh config credentials --server http://localhost:8080 --realm master --user admin --password <ваш_пароль> &&
/opt/keycloak/bin/kcadm.sh update realms/master -s sslRequired=NONE
'
```

Используйте код с осторожностью.
Вариант Б — напрямую через Postgres (с перезапуском пода):

```bash
kubectl exec -it <имя-пода-postgres> -- psql -U <db_user> -d <db_name> -c "UPDATE realm SET ssl_required = 'NONE';"
kubectl rollout restart deployment/<имя-deployment-keycloak>
```

Используйте код с осторожностью.
После перезапуска пода админка по адресу вашего Ingress
(например, http://keycloak.localhost) откроется без ошибок.
Если после этих настроек админка зависает на этапе загрузки (бесконечный
спиннер) или Ingress отдаёт 502 Bad Gateway, пришлите:
• Фрагмент env и args из вашего Deployment
• Манифест Ingress
Помогу найти несостыковку в путях или портах.
