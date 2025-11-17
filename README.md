# Projeto Segurança com Spring Boot e Keycloak

## Descrição do Projeto

Exemplo de aplicação Spring Boot utilizando **Keycloak** para autenticação e autorização via JWT.
Endpoints disponíveis:

* `/public` – acesso público.
* `/user` – acesso autenticado com role `user`.
* `/admin` – acesso autenticado com role `admin`.

## Configuração do Keycloak

1. Baixe e execute Keycloak.
2. Crie o realm `demo`.
3. Crie o usuário `admin` com senha segura.
4. Crie o client `projeto-app`:

   * Client Protocol: `openid-connect`
   * Access Type: `public`
   * Direct Access Grants Enabled: ON
5. Configure roles:

   * Realm roles: `user`, `admin`
6. Atribua roles aos usuários correspondentes.
7. Configure URLs no client:

   * Root URL: `http://localhost:9091`
   * Valid Redirect URIs: `http://localhost:9091/*`
   * Web Origins: `*`

## Rodando a Aplicação

1. Certifique-se que o Keycloak está rodando em `http://localhost:8080`.
2. Clone o projeto:

```
git clone <URL_DO_REPOSITORIO>
cd seguranca
```

3. Execute:

```
mvn spring-boot:run
```

A aplicação estará em `http://localhost:9091`.

## Requisições Autenticadas

### Obter token do admin

```
curl -X POST "http://localhost:8080/realms/demo/protocol/openid-connect/token" ^
     -H "Content-Type: application/x-www-form-urlencoded" ^
     -d "grant_type=password&client_id=projeto-app&username=admin&password=SenhaForte123"
```

### Acessar endpoint admin

```
curl -H "Authorization: Bearer <ACCESS_TOKEN>" http://localhost:9091/admin
```

### Acesso público

```
curl http://localhost:9091/public
```

## Testando Endpoints

* `/public` → retorna `Acesso público`.
* `/user` → retorna `Acesso autenticado como USER. Sub: <user_id>`.
* `/admin` → retorna `Acesso somente para ADMIN. Sub: <user_id>`.
