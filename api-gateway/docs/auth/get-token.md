# Создание realm в Keycloak: keycloak-create-realm.md

# Тестовые запросы

```shell
# Зайти в консоль пода
kubectl exec -it deploy/tasks-service -c istio-proxy -- sh

# Пробный запрос
curl -v -X POST "http://istio-ingressgateway.istio-system/tasks/create"

# или так
kubectl exec -it deploy/tasks-service -c istio-proxy -- \
curl -s -o /dev/null -w "%{http_code}\n" \
-X POST http://istio-ingressgateway.istio-system:80/tasks/create \
-H "Content-Type: application/json" \
-d '{"title":"no-token", "description":"desc","completed":true}'


#!/usr/bin/env bash

KEYCLOAK_URL="http://keycloak.default"
REALM="loadtest"
CLIENT_ID="k6-client"
CLIENT_SECRET='QHkchc46FxrwierZwh0QmV6m5jsHSPsm'


# <!-- Образец: -->
# 1. Получаем токен и вытаскиваем access_token через jq
TOKEN=$(curl -s -X POST "${KEYCLOAK_URL}/realms/${REALM}/protocol/openid-connect/token" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "grant_type=client_credentials" \
  -d "client_id=${CLIENT_ID}" \
  -d "client_secret=${CLIENT_SECRET}" | jq -r '.access_token')
  
# 2. Делаем запрос к целевому эндпоинту с полученным токеном
curl -s -X GET "https://example.com" -H "Authorization: Bearer ${TOKEN}"
# <---->

# Рабочий вариант 1:
RESPONSE=$(curl -s -X POST "${KEYCLOAK_URL}/realms/${REALM}/protocol/openid-connect/token" -H "Content-Type: application/x-www-form-urlencoded" -d "grant_type=client_credentials" -d "client_id=${CLIENT_ID}"  -d "client_secret=${CLIENT_SECRET}")
echo "$RESPONSE"
TOKEN=$(echo "$RESPONSE" | sed -n 's/.*"access_token":"\([^"]*\)".*/\1/p')
echo "TOKEN_LEN=${#TOKEN}"
curl -i -s -X POST "http://istio-ingressgateway.istio-system/tasks/create" -H "Authorization: Bearer ${TOKEN}" -H "Content-Type: application/json" -d '{"title":"test task","description":"desc","completed":true}'

# Рабочий вариант 2:
TOKEN=$(curl -s -X POST "${KEYCLOAK_URL}/realms/${REALM}/protocol/openid-connect/token" -H "Content-Type: application/x-www-form-urlencoded" -d "grant_type=client_credentials" -d "client_id=${CLIENT_ID}" -d "client_secret=${CLIENT_SECRET}" | sed -n 's/.\*"access_token":"\([^"]*\)".*/\1/p')
echo "Token length: ${#TOKEN}"
curl -s -o /dev/null -w "%{http_code}\n" -X POST "http://istio-ingressgateway.istio-system/tasks/create" -H "Content-Type: application/json" -H "Authorization: Bearer $TOKEN" -d '{"title":"Task Title","description":"desc","completed":true}'
  
  


  
  
  
  
  
  
  
  
  
  
  
  

```

Если возникает ошибка 401 статус с ошибкой Jwt verification fails,
ключ закешировался в istio-ingresgateway
```shell
kubectl rollout restart deployment/istio-ingressgateway -n istio-system
```
