```shell
history 0
    1* kubectl delete pod -l job-name=k6-loadtest --grace-period=0 --force --wait=false
    2* kubectl get pods
    5* kubectl describe pods k6-loadtest-nhzlg
    7* kubectl delete job k6-loadtest --ignore-not-found
    9* kubectl delete pod -l job-name=k6-loadtest --grace-period=0 --force --wait=false
   12* kubectl get pod -l job-name=k6-loadtest -o jsonpath='{.items[0].metadata.annotations}'
   17* kubectl delete pod -l job-name=k6-loadtest --grace-period=0 --force --wait=false
   21* kubectl describe pod -l job-name=k6-loadtest
   22* kubectl logs k6-loadtest-9p8bs
   24* kubectl logs -f job/k6-loadtest
   25* kubectl delete job k6-loadtest
   29* kubectl -n istio-system logs deploy/istio-ingressgateway -f --tail=10
   38* istioctl proxy-config listener deploy/istio-ingressgateway -n istio-system | grep -i "http"
   39* istioctl proxy-config route deploy/istio-ingressgateway -n istio-system --name http.8080\n
   40* kubectl get configmap k6-script -o yaml | grep BASE_URL
   41* kubectl -n istio-system logs deploy/istio-ingressgateway -f --tail=10
   43* kubectl exec -it deploy/tasks-service -c istio-proxy -- \  curl -s -o /dev/null -w "%{http_code}\n" \  -X POST http://istio-ingressgateway.istio-system:80/tasks/create \  -H "Content-Type: application/json" \  -d '{"title":"istio-check","description":"text","completed":true}'
   46* kubectl -n istio-system logs deploy/istio-ingressgateway -f
   47* istioctl install --set profile=default --set meshConfig.accessLogFile=/dev/stdout -y
   48* kubectl rollout restart deployment/istio-ingressgateway -n istio-system
   49* kubectl rollout status deployment/istio-ingressgateway -n istio-system
   50* kubectl logs -n istio-system deploy/istio-ingressgateway -f --tail=10
   57* istioctl install --set profile=default --set meshConfig.accessLogFile="" -y
   58* kubectl rollout restart deployment/istio-ingressgateway -n istio-system
   59* kubectl rollout status deployment/istio-ingressgateway -n istio-system
   63* kubectl logs -n istio-system deploy/istio-ingressgateway --tail=5
  118* kubectl rollout restart deploy/ratelimit
  119* kubectl rollout restart deploy/istio-ingressgateway -n istio-system
  120* kubectl exec -it deploy/istio-ingressgateway -n istio-system -c istio-proxy -- \  curl -s localhost:15000/config_dump | grep -c "envoy.filters.http.ratelimit"
  137* kubectl exec -it tasks-postgres-deployment-7b878bf5-zbfwp -- psql -U admin -d tasksdb -c "SELECT count(*) FROM tasks;"
  138* kubectl exec -it tasks-postgres-deployment-7b878bf5-zbfwp -- psql -U admin -d tasksdb -c "TRUNCATE TABLE tasks RESTART IDENTITY CASCADE;"
  194* kubectl rollout restart deploy/ratelimit
  195* kubectl rollout restart deployment/istio-ingressgateway -n istio-system
  198* \nfor i in $(seq 1 10); do\n  echo -n "Request $i: "curl -s -o /dev/null -w "%{http_code}" \    -X POST http://istio-ingressgateway.istio-system:80/tasks/create \\n    -H "Content-Type: application/json" \    -d '{"title":"test-'$i'","description":"desc","completed":true}'\ndone
  199* kubectl get pods -l app=ratelimit
  200* kubectl get pods -l app=istio-ingressgateway -n istio-system
  201* kubectl logs deploy/ratelimit --tail=50
  202* kubectl exec -it deploy/istio-ingressgateway -n istio-system -c istio-proxy -- \  curl -s localhost:15000/clusters | grep ratelimit
  203* kubectl delete envoyfilter ratelimit-filter -n istio-system
  204* kubectl rollout restart deploy/istio-ingressgateway -n istio-system
  206* curl -X POST http://172.18.255.200/tasks/create \  -H "Content-Type: application/json" \  -d '{"title":"test","description":"description","completed":true}'
  211* kubectl logs deploy/ratelimit --tail=50
  212* kubectl rollout restart deploy/ratelimit
  213* kubectl rollout restart deployment/istio-ingressgateway -n istio-system
  220* kubectl get pods -l app=ratelimit
  221* kubectl logs deploy/ratelimit
  222* kubectl logs deploy/ratelimit | grep error
  223* kubectl rollout restart deploy/ratelimit
  226* kubectl rollout status deployment/istio-ingressgateway -n istio-system
  227* kubectl rollout status deployment/ratelimit
  229* kubectl rollout status deploy/ratelimit
  230* kubectl logs deploy/ratelimit --tail=20 | grep -i "error\|config"
  233* kubectl port-forward deploy/ratelimit 6070:6070 &\ncurl http://localhost:6070/rlconfig | jq
  234* kubectl get pods -n istio-system
  235* # Убедиться, что цепочка работает (1 запрос)\nkubectl exec -it deploy/tasks-service -c istio-proxy -- \\n  curl -s -o /dev/null -w "%{http_code}\n" \\n  -X POST http://istio-ingressgateway.istio-system:80/tasks/create \\n  -H "Content-Type: application/json" \\n  -d '{"title":"test","description":"desc","completed":true}'
  236* kubectl rollout restart deploy/ratelimit
  237* kubectl rollout status deploy/ratelimit
  238* for i in $(seq 1 10); do\n  echo -n "Request $i: "\n  curl -s -o /dev/null -w "%{http_code}\n" \    -X POST http://istio-ingressgateway.istio-system:80/tasks/create \  -H "Content-Type: application/json" \    -d '{"title":"test-'$i'","description":"desc","completed":true}'\ndone
  240* # Убедиться, что цепочка работает (1 запрос)\nkubectl exec -it deploy/tasks-service -c istio-proxy -- \\n  curl -s -o /dev/null -w "%{http_code}\n" \\n  -X POST http://istio-ingressgateway.istio-system:80/tasks/create \\n  -H "Content-Type: application/json" \\n  -d '{"title":"test","description":"desc","completed":true}'
  242* kubectl port-forward -n istio-system svc/istio-ingressgateway 8080:80\n
  243* for i in $(seq 1 10); do\n  echo -n "Request $i: "\n  curl -s -o /dev/null -w "%{http_code}\n" \\n    -X POST http://localhost:8080/tasks/create \\n    -H "Content-Type: application/json" \\n    -d '{"title":"test-'$i'","description":"desc","completed":true}'\ndone
  263* kubectl get pods -n keycloak
  266* kubectl delete namespace keycloak
  267* kubectl get namespaces
  273* kubectl port-forward -n keycloak svc/keycloak 8080:80
  275* kubectl run curl-test --image=curlimages/curl -i --tty --rm -- sh
  276* curl -i -X POST http://istio-ingressgateway.istio-system
  277* kubectl run curl-test --image=curlimages/curl -i --tty --rm -- sh
  295* kubectl run curl-test --image=curlimages/curl -i --tty --rm -- sh
  297* kubectl delete deployment curl-test
  298* kubectl delete pods curl-test
  299* kubectl run curl-test --image=curlimages/curl -i --tty --rm -- sh
  304* python3 -c '\np = "http://"\nh1 = "keycloak.default"\nh2 = "keycloak.default.svc.cluster.local"\nr = "/realms/loadtest"\nc = "/protocol/openid-connect/certs"\nprint(f"  jwtRules:\n    - issuer: \"{p}{h1}{r}\"\n      jwksUri: \"{p}{h2}{r}{c}\"\n      forwardOriginalToken: true")\n'\n
  305* kubectl rollout restart deploy/ratelimit
  306* kubectl rollout status deploy/ratelimit
  308* kubectl delete deployment curl-test
  309* kubectl delete pods curl-test
  313* kubectl logs -f job/k6-loadtest-auth
  314* kubectl delete -f k6-auth-job.yaml
  381* cd Devs/code/cources/microservices-cource/sb-k8s-java/todos/
  382* cd Devs/code/cources/microservices-cource/sb-k8s-java/todos/tasks/k6/
  383* kubectl exec -it deploy/istio-ingressgateway -n istio-system -c istio-proxy -- \\n  curl -s localhost:15000/stats | grep -i "jwks\|jwt_authn"
  391* kubectl port-forward -n default svc/keycloak 8080:80
  397* kubectl top pods -l app=keycloak
  400* kubectl logs deploy/keycloak --tail=50 | grep -i "error\|timeout"
  409* kubectl logs deploy/keycloak --tail=100 | grep -c "POST /token"
  410* kubectl logs deploy/keycloak --tail=100
  415* kubectl exec -it deploy/istio-ingressgateway -n istio-system -c istio-proxy -- \\n  curl -s localhost:15000/stats | grep -i "jwks\|jwt_authn"
  416* kubectl top pods -l app=keycloak
  420* kubectl logs deploy/keycloak --tail=100 | grep -c "POST /token"
  421* kubectl exec -it deploy/istio-ingressgateway -n istio-system -c istio-proxy -- \\n  curl -s localhost:15000/stats | head -20
  422* kubectl exec -it deploy/istio-ingressgateway -n istio-system -c istio-proxy -- \\n  pilot-agent request GET stats | head -20
  423* kubectl get requestauthentication -A
  424* kubectl get authorizationpolicy -A
  425* kubectl exec -it deploy/istio-ingressgateway -n istio-system -c istio-proxy -- \\n  curl -s localhost:15000/stats | grep -i "jwt\|authn"
  426* kubectl exec -it deploy/tasks-service -c istio-proxy -- \\n  curl -s -o /dev/null -w "%{http_code}\n" \\n  -X POST http://istio-ingressgateway.istio-system:80/tasks/create \\n  -H "Content-Type: application/json" \\n  -d '{"title":"no-token", "description":"desc","completed":true}'
  427* kubectl get authorizationpolicy -A -o yaml | grep -A10 "requestPrincipals"\n
  428* docker stats --no-stream
  430* kubectl describe pod
  431* kubectl describe pod -l app=keycloak | grep -A5 "Limits\|Requests"
  432* kubectl get pods | grep -i key
  433* kubectl logs keycloak-84cd77df95-drrh8 --tail=100 | head -30
  434* kubectl describe pod keycloak-84cd77df95-drrh8 | grep -A5 "Liveness\|Last State"
  435* kubectl describe pod keycloak-84cd77df95-drrh8 | grep -B2 -A2 "Last State"
  436* kubectl describe pod keycloak-postgres-795654b985-cjs9l | grep -B2 -A2 "Last State"
  437* kubectl rollout restart deploy/keycloak
  442* kubectl describe pod keycloak-postgres-795654b985-cjs9l | grep -A5 "Volumes"
  443* kubectl logs keycloak-postgres-795654b985-cjs9l --previous --tail=50
  444* kubectl get deploy keycloak-postgres -o yaml | grep -A10 "livenessProbe\|readinessProbe"
  445* kubectl get deploy keycloak-postgres -o yaml
  446* kubectl rollout history deploy/keycloak-postgres
  447* kubectl describe node tasks-cluster-control-plane | grep -A5 "Conditions:"
  448* kubectl get pods | grep keycloak
  452* kubectl rollout status deploy/keycloak
  456* brew install watch
  455* watch -n 30 'kubectl get pods | grep keycloak'
  489* kubectl rollout restart deployment/istio-ingressgateway -n istio-system
  521* helm repo add jaegertracing https://jaegertracing.github.io/helm-charts
  522* helm repo update
  523* helm install jaeger jaegertracing/jaeger -n monitoring --set allInOne.enabled=true --set storage.type=memory
  524* helm uninstall jaegertracing
  525* helm repo remove jaegertracing
  526* helm repo remove grafana
  527* helm repo remove prometheus-community
  528* helm repo list
  529* kubectl get pods -n istio-system
  530* kubectl get cm istio -n istio-system -o yaml
  531* kubectl edit cm istio -n istio-system
  532* kubectl get pods -n istio-system | grep jaeger
  533* kubectl get svc -n istio-system | grep -E "tracing|zipkin"
  534* kubectl logs -n istio-system deploy/istio-ingressgateway --tail=50 | grep -i "trace\|jaeger"
  535* kubectl port-forward -n istio-system svc/tracing 16686:16686
  536* kubectl port-forward -n istio-system svc/tracing 16686:80
  537* istioctl proxy-config bootstrap deploy/istio-ingressgateway -n istio-system | grep -A5 "tracing"
  538* kubectl get telemetry -n istio-system -o yaml
  539* kubectl exec -it deploy/istio-ingressgateway -n istio-system -c istio-proxy -- \\n  pilot-agent request GET stats | grep -i "tracing\|zipkin\|otel"
  540* kubectl exec -it deploy/tasks-service -c istio-proxy -- \\n  curl -s -o /dev/null -w "%{http_code}\n" \\n  -X POST http://istio-ingressgateway.istio-system:80/tasks/create \\n  -H "Content-Type: application/json" \\n  -d '{"title":"trace-test","description":"desc","completed":true}'
  541* kubectl rollout status deploy/istiod -n istio-system
  542* kubectl rollout restart deploy/istio-ingressgateway -n istio-system
  543* kubectl rollout status deploy/istio-ingressgateway -n istio-system
  544* kubectl get telemetry -A
  546* kubectl rollout status deploy/istiod -n istio-system
  547* kubectl get configmap istio -n istio-system -o yaml | grep -A5 "extensionProviders"
  548* kubectl rollout restart deploy/istio-ingressgateway -n istio-system
  549* kubectl rollout status deploy/istio-ingressgateway -n istio-system
  550* kubectl get telemetry -A -o yaml | grep -A5 "providers"
  551* kubectl exec -it deploy/tasks-service -c istio-proxy -- \  curl -s -o /dev/null -w "%{http_code}\n" \  -X POST http://istio-ingressgateway.istio-system:80/tasks/create \  -H "Content-Type: application/json" \  -d '{"title":"trace-test","description":"desc","completed":true}'
  552* kubectl port-forward -n istio-system svc/tracing 16686:80
  553* kubectl get svc tracing -n istio-system
  554* kubectl get pods -n istio-system
  556* kubectl rollout restart deploy/istio-ingressgateway -n istio-system
  557* kubectl rollout status deploy/istio-ingressgateway -n istio-system
  558* kubectl get configmap istio -n istio-system -o yaml | grep -A3 extensionProviders
  559* TOKEN=$(curl -s -X POST http://keycloak.default/realms/loadtest/protocol/openid-connect/token \\n  -H "Content-Type: application/x-www-form-urlencoded" \\n  -d "grant_type=client_credentials" \\n  -d "client_id=k6-client" \\n  -d "client_secret=XPHPJjP6VJhLGiqWWbsOxLzuDAOCnRn3" \\n  | jq -r '.access_token')
  560* echo "Token length: ${#TOKEN}"
  561* RESPONSE=$(curl -s -X POST "http://keycloak.default/realms/loadtest/protocol/openid-connect/token" -d "grant_type=client_credentials" -d "client_id=k6-client" -d "client_secret=XPHPJjP6VJhLGiqWWbsOxLzuDAOCnRn3")\n
  562* echo "$RESPONSE"
  563* curl -v -X POST "http://istio-ingressgateway.istio-system/tasks/create"
  564* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
  565* kubectl port-forward -n default svc/keycloak 8081:80
  566* kubectl exec -it deploy/istio-ingressgateway -n istio-system -c istio-proxy -- \\n  pilot-agent request GET stats | grep -i "tracing\|otel"
  567* kubectl rollout restart deploy/istio-ingressgateway -n istio-system
  568* kubectl rollout status deploy/istio-ingressgateway -n istio-system
  569* kubectl exec -it deploy/istio-ingressgateway -n istio-system -c istio-proxy -- \\n  pilot-agent request GET stats | grep -i "tracing\|otel"
  570* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
  571* kubectl port-forward -n istio-system svc/tracing 16686:80
  573* jobs
  574* lsof -i :8081
  575* kill 22245
  576* lsof -i :8081
  579* kubectl port-forward -n keycloak svc/keycloak 8080:80
  581* kubectl port-forward -n istio-system svc/tracing 16686:80
  582* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
  584* kubectl delete secrets postgres-credentials
  585* kubectl delete deployment tasks-service
  586* kubectl delete deployment tasks-postgres-deployment
  587* git add config-repo/users-service.yaml
  588* git commit -m "Добавлен манифест users-service.yaml"
  589* git push -u origin feature/kind-kafka-testing
  590* cd ../../users/
  591* docker build -t myorg/users-service:1.0 .
  592* kind load docker-image myorg/users-service:1.0 --name tasks-cluster
  593* cd ../tasks
  594* docker build -t myorg/tasks-service:1.0 .
  597* kubectl logs deploy/users-service
  598* kubectl delete deployment users-service
  599* dc ../users/
  600* cd ../users
  601* docker build -t myorg/users-service:1.0 .
  604* kubectl logs deploy/users-service
  605* kubectl delete deployment users-service
  607* kubectl logs deploy/users-service
  608* kubectl exec deploy/users-service -- \\n  curl -s http://localhost:8092/actuator/env | \\n  jq '.propertySources[] | select(.properties["spring.kafka.bootstrap-servers"]) | \n      {name, value}'
  610* kubectl exec deploy/users-service -c istio-proxy -- \\n  curl -s http://localhost:8092/actuator/env | \\n  jq '.propertySources[] | select(.properties["spring.kafka.bootstrap-servers"]) | \n      {name, value}'
  611* kubectl port-forward deploy/users-service 8092:8092
  612* curl -s http://localhost:8092/actuator/env | \\n  jq '.propertySources[] | select(.properties["spring.kafka.bootstrap-servers"]) | \n      {name, value}'
  613* kubectl exec deploy/users-service -- \\n  wget -qO- http://localhost:8092/actuator/env
  614* kubectl logs deploy/users-service | grep -i "bootstrap.servers\|group.id\|kafka"
  617* kubectl exec deploy/users-service -c istio-proxy -- \\n  curl -s http://localhost:8092/actuator/env | \\n  jq '.propertySources[] | select(.properties["spring.kafka.bootstrap-servers"]) | \n      {name, value}'
  618* kubectl port-forward deploy/users-service 8092:8092
  619* curl -s http://localhost:8092/actuator/env | \\n  jq '.propertySources[] | select(.properties["spring.kafka.bootstrap-servers"]) | \n      {name, value}'
  620* kubectl exec deploy/users-service -- \\n  wget -qO- http://localhost:8092/actuator/env
  621* kubectl exec deploy/users-service -c istio-proxy -- \\n  curl -s -w "\nHTTP_CODE: %{http_code}\n" \\n  http://localhost:8092/actuator/env | head -20
  622* docker build -t myorg/users-service:1.0 .
  624* kubectl delete deployment users-service
  626* kubectl exec deploy/users-service -c istio-proxy -- \\n  curl -s -w "\nHTTP_CODE: %{http_code}\n" \\n  http://localhost:8092/actuator/env | head -20
  627* kubectl logs deploy/users-service | grep -iE "bootstrap.servers|group.id|connected to node"\n
  628* kubectl exec deploy/users-service -- env | grep -iE "SERVER_PORT|PORT"\n
  631* kubectl exec deploy/users-service -c istio-proxy -- \\n  curl -s -w "\nCODE: %{http_code}\n" http://localhost:8092/actuator/env | head -30
  632* kubectl logs deploy/users-service | grep -iE "bootstrap.servers|group.id|connected"
  633* pwgen 15
  634* kubectl logs deploy/users-service | grep -i "auto.offset.reset"
  635* docker build -t myorg/users-service:1.0 .
  637* kubectl delete deployment users-service
  638* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
  640* kubectl logs -f deploy/users-service
  641* kubectl delete deployment users-service
  642* docker build -t myorg/users-service:1.0 .
  645* kubectl port-forward -n istio-system svc/tracing 16686:80
  646* git add .
  647* git commit -m"Зафиксировать: настроено отправка сообщения в tasks-service через кафку и получение в users-service"
  648* git push -u origin feature/kind-kafka-testing
  650* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
  651* kubectl logs -f deploy/users-service
  652* kubectl port-forward -n istio-system svc/tracing 16686:80
  654* kubectl exec -it deploy/kafka-deployment -- \\n  kafka-console-consumer.sh --bootstrap-server localhost:9092 \\n  --topic tasks-events --from-beginning --max-messages 1 \\n  --property print.headers=true
  655* kubectl exec -it deploy/kafka-deployment -- \\n  kafka-console-consumer --bootstrap-server localhost:9092 \\n  --topic tasks-events --from-beginning --max-messages 1 \\n  --property print.headers=true
  656* kubectl exec deploy/tasks-service -c tasks-service -- \\n  ls /app/BOOT-INF/lib/ | grep -E "micrometer-tracing|opentelemetry"
  657* kubectl logs deploy/tasks-service | grep -i "observation-enabled\|observationEnabled"
  658* kubectl exec deploy/tasks-service -c istio-proxy -- \\n  curl -s http://localhost:8091/actuator/env | \\n  grep -o "spring.kafka.template.observation-enabled[^,]*"
  659* cd ../tasks
  660* docker build -t myorg/tasks-service:1.0 .
  664* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
  668* kubectl exec deploy/tasks-service -c tasks-service -- \\n  ls /app/BOOT-INF/lib/ | grep -E "micrometer-tracing|opentelemetry"
  669* kubectl logs deploy/tasks-service | grep -iE "span|kafka.send|observation"\n
  670* grep -A2 "micrometer-tracing\|opentelemetry-exporter-otlp" tasks-service/pom.xml\n
  671* kubectl exec deploy/tasks-service -c tasks-service -- sh -c '\n  find / -name "micrometer-tracing*.jar" -o -name "opentelemetry-exporter-otlp*.jar" 2>/dev/null'
  672* kubectl exec deploy/tasks-service -c tasks-service -- sh -c '\n  find / -name "*.jar" 2>/dev/null | grep -E "micrometer-tracing|opentelemetry" | head -5\n'
  673* kubectl exec deploy/tasks-service -c istio-proxy -- \\n  curl -s http://localhost:8091/actuator/env | \\n  grep -o "management.tracing.sampling.probability[^,]*"
  675* docker run --rm myorg/tasks-service:1.0 sh -c '\n  find / -name "micrometer-tracing*.jar" 2>/dev/null | head -3\n'
  676* kubectl exec deploy/tasks-service -c tasks-service -- sh -c '\n  find / -name "micrometer-tracing*.jar" 2>/dev/null\n'
  677* kubectl exec deploy/tasks-service -c istio-proxy -- \\n  curl -s http://localhost:8091/actuator/env | \\n  grep -o "management.tracing.sampling.probability[^,]*"
  679* kubectl exec deploy/tasks-service -c tasks-service -- sh -c '\n  find / -name "micrometer-tracing*.jar" 2>/dev/null\n'
  680* docker build -t myorg/tasks-service:1.0 .
  682* kubectl rollout restart deploy/tasks-service
  684* kubectl exec deploy/tasks-service -c tasks-service -- sh -c '\n  find / -name "micrometer-tracing*.jar" 2>/dev/null\n'
  685* kubectl rollout restart deploy/tasks-service\n
  687* kubectl exec deploy/tasks-service -c istio-proxy -- \\n  curl -s http://localhost:8091/actuator/env | \\n  grep -o '"spring.kafka.bootstrap-servers":{"value":"[^"]*"'
  690* kubectl logs deploy/tasks-service -c tasks-service --tail=100
  692* kubectl exec deploy/tasks-service -c istio-proxy -- curl -s http://localhost:8091/actuator/env | grep -i tracing
  694* kubectl exec deploy/tasks-service -c istio-proxy -- \\n  curl -s http://localhost:8091/actuator/env | \\n  grep -o '"spring.kafka.template.observation-enabled":{"value":"[^"]*"'
  697* kubectl exec deploy/tasks-service -c tasks-service -- sh -c '\n  find / -name "micrometer-tracing*.jar" 2>/dev/null\n'
  700* # imageID в поде\nkubectl get pod -l app=tasks-service -o jsonpath='{.items[0].status.containerStatuses[0].imageID}'\n\n# imageID в Docker\ndocker images myorg/tasks-service:1.0 --format "{{.ID}}"
  701* kubectl get pod -l app=tasks-service -o jsonpath='{.items[0].status.containerStatuses[0].imageID}'
  702* docker images myorg/tasks-service:1.0 --format "{{.ID}}"
  703* kubectl exec deploy/tasks-service -c tasks-service -- sh -c 'which find; echo "---"; ls /app'
  704* kubectl exec deploy/tasks-service -c tasks-service -- ls /app/BOOT-INF/lib/ 2>/dev/null | grep -E "micrometer|opentelemetry"
  705* kubectl exec deploy/tasks-service -c tasks-service -- ls /app/lib/ 2>/dev/null | grep -E "micrometer|opentelemetry"
  706* kubectl exec deploy/tasks-service -c tasks-service -- ls /workspace/BOOT-INF/lib/ 2>/dev/null | grep -E "micrometer|opentelemetry"
  709* kubectl get pod -l app=tasks-service -o jsonpath='{.items[0].status.containerStatuses[0].imageID}'
  710* docker images myorg/tasks-service:1.0 --format "{{.ID}}"
  712* docker build -t myorg/tasks-service:1.0 .
  714* kubectl get pod -l app=tasks-service -o jsonpath='{.items[0].status.containerStatuses[0].imageID}'
  715* docker images myorg/tasks-service:1.0 --format "{{.ID}}"
  716* kubectl exec deploy/tasks-service -c istio-proxy -- \\n  curl -s http://localhost:8091/actuator/env | \\n  jq '.propertySources[]?.properties | with_entries(select(.key | contains("kafka.template")))'
  717* kubectl logs deploy/tasks-service | grep -i "kafka.send"
  720* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
  724* kubectl logs deploy/tasks-service | grep -i "kafka.send"
  726* kubectl rollout restart deploy/tasks-service
  728* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
  729* kubectl logs deploy/tasks-service | grep -i "kafka.send"
  731* kubectl exec deploy/tasks-service -c tasks-service -- \\n  ls /app/BOOT-INF/lib/ 2>/dev/null | grep -E "micrometer|opentelemetry"
  740* docker build --no-cache -t myorg/tasks-service:1.2 .
  742* kubectl set image deploy/tasks-service tasks-service=myorg/tasks-service:1.2
  746* kubectl rollout restart deploy/tasks-service
  747* kubectl set image deploy/tasks-service tasks-service=myorg/tasks-service:1.2
  749* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
  750* kubectl logs deploy/tasks-service | grep -iE "span|observation|kafka.send|create.*scope"
  751* kubectl exec deploy/tasks-service -c tasks-service -- java -Djarmode=layertools -jar /app/app.jar list
  752* kubectl exec deploy/tasks-service -c tasks-service -- jar tf /app/app.jar | grep -E "micrometer|opentelemetry"
  753* kubectl exec deploy/tasks-service -c tasks-service -- unzip -l /app/app.jar | grep -E "micrometer|opentelemetry"
  754* kubectl logs deploy/tasks-service --tail=200
  755* kubectl exec deploy/tasks-service -c tasks-service -- sh -c '\n  jar tf /app/app.jar 2>/dev/null | grep -E "micrometer-tracing|opentelemetry" | head -20\n'
  756* kubectl exec deploy/tasks-service -c tasks-service -- sh -c '\n  unzip -l /app/app.jar 2>/dev/null | grep -E "micrometer-tracing|opentelemetry" | head -20\n'
  757* kubectl cp default/$(kubectl get pod -l app=tasks-service -o jsonpath='{.items[0].metadata.name}'):/app/app.jar /tmp/app.jar\nunzip -l /tmp/app.jar | grep -E "micrometer-tracing|opentelemetry" | head -20
  759* kubectl logs deploy/tasks-service | grep -iE "span|observation|kafka.send|scope"\n
  760* kubectl logs deploy/tasks-service | grep -iE "kafka.send|Observation started|Creating new span"\n
  761* kubectl exec deploy/tasks-service -c istio-proxy -- \\n  curl -s http://localhost:8091/actuator/env | \\n  jq '.propertySources[]?.properties | with_entries(select(.key | contains("logging.level")))'
  762* kubectl exec deploy/tasks-service -- curl -s http://localhost:8091/actuator/mappings | jq '.'
  763* kubectl exec deploy/tasks-service -c istio-proxy -- \\n  curl -s http://localhost:8091/actuator/beans | \\n  jq -r '.contexts[].beans | keys[]' | grep -iE "tracer|observation|kafka"
  764* kubectl get pod -l app=tasks-service -o jsonpath='{.items[0].status.containerStatuses[0].imageID}'
  765* kubectl get pod -l app=tasks-service -o jsonpath='{.items[0].metadata.creationTimestamp}'
  767* docker build --no-cache -t myorg/tasks-service:1.5 .
  769* kubectl set image deploy/tasks-service tasks-service=myorg/tasks-service:1.5
  770* kubectl rollout status deploy/tasks-service
  771* kubectl exec deploy/tasks-service -c istio-proxy -- \\n  curl -s http://localhost:8091/actuator/beans | jq -r '.contexts[].beans | keys[]' | grep -i tracer
  772* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
  773* kubectl logs deploy/tasks-service | grep -iE "kafka.send|Creating new span"
  778* kubectl exec deploy/tasks-service -c istio-proxy -- \\n  curl -s http://localhost:8091/actuator/beans | \\n  jq -r '.contexts[].beans | keys[]' | grep -iE "tracer|tracingObservationHandler"
  779* kubectl logs deploy/tasks-service | grep -iE "kafka.send|Creating new span|Observation started"
  780* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
  781* kubectl logs deploy/tasks-service | grep -iE "kafka.send|Creating new span|Observation started"
  782* kubectl exec deploy/tasks-service -c istio-proxy -- \\n  curl -s http://localhost:8091/actuator/beans | \\n  jq -r '.contexts[].beans | keys[]' | grep -iE "tracer|tracingObservationHandler"
  783* kubectl logs deploy/tasks-service | grep -iE "kafka.send|Creating new span|Observation started"
  784* kubectl exec -it deploy/kafka-deployment -- \\n  kafka-console-consumer --bootstrap-server localhost:9092 \\n  --topic tasks-events --from-beginning --max-messages 1 \\n  --formatter-property print.headers=true
  789* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
  791* kubectl rollout restart deploy/tasks-service
  793* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
  796* kubectl rollout restart deploy/tasks-service
  798* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
  799* kubectl logs deploy/tasks-service | grep -iE "kafka.send|Creating new span|Observation started"\n
  800* kubectl logs deploy/tasks-service --tail=100
  801* kubectl exec deploy/tasks-service -c istio-proxy -- \\n  curl -s http://localhost:8091/actuator/beans | \\n  jq -r '.contexts[].beans | keys[]' | grep -iE "tracer|tracingObservationHandler"
  802* kubectl exec -it deploy/kafka-deployment -- \\n  kafka-console-consumer --bootstrap-server localhost:9092 \\n  --topic tasks-events --from-beginning --max-messages 1 \\n  --formatter-property print.headers=true
  803* kubectl exec deploy/tasks-service -c istio-proxy -- \\n  curl -s http://localhost:8091/actuator/beans | \\n  jq -r '.contexts[].beans | keys[]' | grep -iE "tracer|tracingObservationHandler"
  805* kubectl exec -it deploy/kafka-deployment -- \\n  kafka-console-consumer --bootstrap-server localhost:9092 \\n  --topic tasks-events --from-beginning --max-messages 1 \\n  --formatter-property print.headers=true
  806* kubectl port-forward -n istio-system svc/tracing 16686:80
  807* kubectl exec deploy/users-service -c istio-proxy -- \\n  curl -s http://localhost:8092/actuator/env | \\n  jq '.propertySources[]?.properties | with_entries(select(.key | contains("tracing")))'
  808* kubectl exec deploy/users-service -c istio-proxy -- \\n  curl -s http://localhost:8092/actuator/env | \\n  jq '.propertySources[]?.properties | with_entries(select(.key | contains("kafka.listener")))'
  809* kubectl delete deployment users-service
  814* kubectl logs deploy/users-service
  815* kubectl delete deployment users-service
  823* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
  824* kubectl port-forward -n istio-system svc/tracing 16686:80
  825* kubectl logs deploy/users-service
  830* kubectl logs deploy/tasks-service -c tasks-service --tail=200 | grep -i "bulkhead\|fallback\|415"
  838* kubectl delete deployment users-service
  847* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
  848* kubectl port-forward -n istio-system svc/tracing 16686:80
  852* kubectl logs deploy/tasks-service -c tasks-service --tail=200 | grep -i "traceparent"
  853* kubectl port-forward -n istio-system svc/tracing 16686:80
  854* cd Devs/code/wiki/k8s-for-developers
  855* git add .
  856* git commit -m "Добавлено: отправка сообщений через кафку и отображение в Jaeger"
  857* git push origin master
  858* cd
  859* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
  860* git add .
  861* git commit -m "Зафиксировать: настроено: отправка сообщений через кафку, трасировка и отображение в Jaeger"
  862* git push -u origin feature/kind-kafka-testing
  863* cd ../tasks/k6/
  867* kubectl delete job k6-loadtest-auth
  869* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
  870* kubectl rollout restart deploy/tasks-service
  873* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
  879* kubectl port-forward -n istio-system svc/tracing 16686:80
  902* kubectl rollout restart deploy/istio-ingressgateway -n istio-system
  904* kubectl rollout restart deployment jaeger -n istio-system
  908* kubectl port-forward -n istio-system svc/tracing 16686:80
  921* kubectl rollout restart deploy/istio-ingressgateway -n istio-system
  923* kubectl rollout restart deployment jaeger -n istio-system
  935* git add .
  936* git commit -m"Проведено нагрузочное тестирование с k6. Подобраны настройки sampling - сколько запросов будет показывать трейсы"
  937* git push -u origin feature/kind-kafka-testing
  938* cd Devs/code/wiki/k8s-for-developers
  939* git add .
  940* git commit -m "Добавлена информация о результатах тестов в kind с jaeger"
  941* git push origin master
  942* uptime
  943* mvn clean package
  944* kubectl apply -f k8s/db/tasks-postgres-secret.yaml
  947* mvn clean package
  949* grep -A2 "micrometer-tracing\|opentelemetry-exporter-otlp" tasks-service/pom.xml
  950* grep -A2 "micrometer-tracing\|opentelemetry-exporter-otlp" pom.xml
  951* grep -E "micrometer-tracing-bridge-otel|opentelemetry-exporter-otlp" pom.xml
  952* grep -E "micrometer-tracing|opentelemetry" pom.xml
  960* grep -A2 "micrometer-tracing-bridge-otel" pom.xml
  961* grep -A1 "spring-boot-starter-parent" pom.xml
  973* istioctl install -f k8s/monitoring/tracing.yaml -y
  977* mvn clean package
  989* grep -E "spring-boot-starter-opentelemetry|micrometer-tracing-bridge-otel|opentelemetry-exporter-otlp" pom.xml
  990* grep -E "spring-boot-starter-opentelemetry|micrometer-tracing-bridge-otel|opentelemetry-exporter-otlp" pom.xml\n
 1008* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
 1009* kubectl rollout restart deployment tasks-service
 1010* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
 1011* kubectl port-forward -n istio-system svc/tracing 16686:80
 1012  kubectl logs deploy/users-service | grep -c "🚀 Обработка"
 1013  kubectl logs deploy/users-service | grep -c "traceparent"
 1016* grep -rn "batch.*true\|setBatchListener\|@Bean.*KafkaListenerContainerFactory\|@Bean.*KafkaTemplate" src/main/java/\n
 1020* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
 1021* kubectl rollout restart deployment tasks-service
 1023* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
 1026* TOKEN=$(kubectl exec -it deploy/tasks-service -c istio-proxy -- sh -c '\n  curl -s -X POST http://keycloak.default/realms/loadtest/protocol/openid-connect/token \\n    -d "grant_type=client_credentials" \\n    -d "client_id=k6-client" \\n    -d "client_secret=RsckN5fIgfIYtFVUW2QKjUH6JQCynfAj"\n' | sed -n 's/.*"access_token":"\([^"]*\)".*/\1/p' | tr -d '\r')
 1027* echo "$TOKEN" | cut -d. -f2 | base64 -d 2>/dev/null | jq
 1028* TOKEN=$(kubectl exec -it deploy/tasks-service -c istio-proxy -- sh -c '\n  curl -s -X POST http://keycloak.default/realms/loadtest/protocol/openid-connect/token \\n    -d "grant_type=client_credentials" \\n    -d "client_id=k6-client" \\n    -d "client_secret=RsckN5fIgfIYtFVUW2QKjUH6JQCynfAj"\n' | sed -n 's/.*"access_token":"\([^"]*\)".*/\1/p' | tr -d '\r')
 1029* echo "$TOKEN" | cut -d. -f2 | base64 -d 2>/dev/null | jq
 1030* TOKEN=$(kubectl exec -it deploy/tasks-service -c istio-proxy -- sh -c '\n  curl -s -X POST http://keycloak.default/realms/loadtest/protocol/openid-connect/token \\n    -d "grant_type=client_credentials" \\n    -d "client_id=k6-client" \\n    -d "client_secret=RsckN5fIgfIYtFVUW2QKjUH6JQCynfAj"\n' | sed -n 's/.*"access_token":"\([^"]*\)".*/\1/p' | tr -d '\r')
 1031* echo "$TOKEN" | cut -d. -f2 | tr '_-' '/+' | awk '{l=length($0); while(l%4){$0=$0"=";l++}}1' | base64 -d 2>/dev/null | jq
 1032* echo "TOKEN_LEN=${#TOKEN}"
 1033* kubectl get requestauthentication -n istio-system -o yaml
 1034* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
 1035* kubectl exec -it deploy/istiod -n istio-system -- sh -c '\n  wget -qO- http://keycloak.default/realms/loadtest/protocol/openid-connect/certs 2>&1 | head -30\n'
 1036* kubectl logs -n istio-system deploy/istiod --tail=200 | grep -iE "jwt|jwks|issuer|audience|kid|verify" | tail -20
 1037* kubectl get svc keycloak -n default
 1038* kubectl get endpoints keycloak -n default
 1039* kubectl exec -it deploy/istiod -n istio-system -- sh -c '\n  wget -S -O- http://keycloak.default/realms/loadtest/protocol/openid-connect/certs 2>&1 | head -20\n'
 1040* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
 1041* kubectl run curl-test --rm -it --image=curlimages/curl --restart=Never -- \\n  curl -s http://keycloak.default/realms/loadtest/protocol/openid-connect/certs | jq '.keys[].kid'
 1042* kubectl logs -n istio-system deploy/istiod --since=1h | grep -iE "jwt|jwks|kid|issuer" | tail -30
 1043* kubectl get deploy keycloak-postgres -o yaml | grep -A5 "volumes:"\n
 1044* echo "$TOKEN" | cut -d. -f1 | tr '_-' '/+' | awk '{l=length($0); while(l%4){$0=$0"=";l++}}1' | base64 -d | jq
 1045* kubectl run curl-test --rm -it --image=curlimages/curl --restart=Never -- \\n  curl -s http://keycloak.default/realms/loadtest/protocol/openid-connect/certs | jq '.keys[].kid'
 1048* kubectl logs -n istio-system deploy/istiod --since=5h | grep -iE "jwt|jwks|kid|issuer"
 1049* kubectl delete deployment keycloak
 1052* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
 1054* kubectl rollout restart deployment keycloak
 1060* kubectl exec -it keycloak-6767656bcb-hcv2h -- bash
 1061* kubectl exec -it keycloak-postgres-d77478d66-vqzs4  -- psql -U keycloak -d keycloak
 1063* kubectl rollout restart deployment keycloak
 1066* kubectl exec -it keycloak-57c6df598b-rbvb8 -- bash -c '\n  /opt/keycloak/bin/kcadm.sh config credentials --server http://localhost:8080 --realm master --user admin --password admin &&\n  /opt/keycloak/bin/kcadm.sh update realms/master -s sslRequired=NONE\n'
 1075* kubectl exec -it deploy/tasks-service -c istio-proxy -- sh
```