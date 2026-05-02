# 🔐 Sistema de Autenticação Avançado

## 📌 Visão Geral

Sistema de autenticação e autorização robusto, projetado para aplicações escaláveis (SaaS, plataformas web, APIs
enterprise). Suporta login seguro, gestão de sessões, autenticação multifator, controle de acesso granular e
monitoramento de segurança.

---

# ⚙️ Stack Tecnológica

## Backend

- Java 25
- Spring Boot
- Spring Security
- Spring Data JPA (Hibernate)
- Spring Validation

## Segurança

- JWT (Access Token)
- Refresh Tokens (persistidos)
- BCrypt / Argon2 (hash de passwords)
- OAuth2 (Google/GitHub login)
- 2FA

## Infraestrutura

- PostgreSQL (principal DB)
- Redis (sessões, rate limiting, blacklist tokens)
- Kafka / RabbitMQ (eventos de autenticação)
- Docker

## Observabilidade

- Spring Actuator
- ELK Stack (logs)
- Prometheus + Grafana (métricas)

---

# 📦 Entidades (Domain Model)

## 👤 User

- id (UUID)
- name
- email
- password_hash
- status (ACTIVE, BLOCKED, PENDING)
- created_at
- updated_at

---

## 🔑 Role

- id
- name (ADMIN, USER, MODERATOR)
- description

---

## 🔐 Permission

- id
- name (e.g. READ_USERS, DELETE_USERS)
- description

---

## 👥 UserRole

- user_id
- role_id

---

## 🔏 RolePermission

- role_id
- permission_id

---

## 🎟️ Session

- id (UUID)
- user_id
- device_info (browser, OS)
- ip_address
- refresh_token_hash
- is_active
- created_at
- expires_at

---

## 🔑 RefreshToken

- id
- user_id
- token_hash
- revoked (boolean)
- expires_at

---

## 📲 TwoFactorAuth

- id
- user_id
- type (TOTP, EMAIL, SMS)
- secret
- enabled

---

## 📊 AuditLog

- id
- user_id
- action (LOGIN_SUCCESS, LOGIN_FAILED, LOGOUT)
- ip_address
- device_info
- timestamp

---

## 🚫 TokenBlacklist

- id
- token_id / jti
- expires_at

---

# 🔄 Requisitos Funcionais

## 👤 Autenticação

### RF-01 — Registro de usuário

- O sistema deve permitir criação de conta com email e senha.
- Senha deve ser armazenada com hash seguro (BCrypt/Argon2).

---

### RF-02 — Login

- O sistema deve autenticar usuários com email e senha.
- Deve aplicar rate limiting em tentativas de login.
- Deve bloquear conta após tentativas falhadas consecutivas.

---

### RF-03 — Geração de tokens

- Após login válido:
    - Gerar Access Token (JWT curto)
    - Gerar Refresh Token (longa duração)

---

### RF-04 — Refresh de sessão

- O sistema deve permitir renovação de Access Token via Refresh Token válido.
- Refresh Token inválido ou revogado deve negar acesso.

---

### RF-05 — Logout

- O sistema deve invalidar sessão ativa.
- Deve adicionar tokens à blacklist ou revogar refresh token.

---

## 🔐 Segurança

### RF-06 — Rate limiting

- Limitar tentativas de login por IP e usuário.

---

### RF-07 — Bloqueio de conta

- Bloquear conta após N tentativas falhadas.

---

### RF-08 — Blacklist de tokens

- Permitir invalidação de tokens antes da expiração.

---

## 📱 Sessões

### RF-09 — Gestão de sessões

- O sistema deve registrar sessões por dispositivo.
- Permitir múltiplas sessões ativas.

---

### RF-10 — Logout por dispositivo

- Permitir encerrar sessão específica.

---

### RF-11 — Logout global

- Permitir encerrar todas as sessões do usuário.

---

## 🔐 Autenticação Multifator (2FA)

### RF-12 — Ativar 2FA

- Usuário pode ativar autenticação adicional.

---

### RF-13 — Validação 2FA

- Sistema deve exigir código OTP após login (se ativo).

---

## 🧠 Autorização

### RF-14 — RBAC

- Sistema deve controlar acesso com base em roles.

---

### RF-15 — Permissões granulares

- Sistema deve permitir controle fino por permissões.

---

## 🌐 OAuth2

### RF-16 — Login social

- Suportar login via Google/GitHub.

---

## 📊 Auditoria

### RF-17 — Logs de segurança

- Registar todos os eventos de autenticação.

---

# 🔄 Fluxo do Sistema

## 🔐 1. Registro

1. User envia dados
2. Backend valida input
3. Password é hashada
4. User é salvo como ACTIVE
5. Evento de criação é registrado

---

## 🔑 2. Login

1. User envia email + password
2. Sistema valida credenciais
3. Verifica bloqueios e rate limit
4. (Opcional) verifica 2FA
5. Gera:
    - Access Token (JWT)
    - Refresh Token (DB/Redis)
6. Cria sessão ativa

---

## 🔄 3. Request autenticado

1. Client envia JWT
2. Backend valida assinatura
3. Verifica blacklist
4. Verifica roles/permissões
5. Permite ou bloqueia acesso

---

## 🔁 4. Refresh token

1. Cliente envia refresh token
2. Backend valida no DB/Redis
3. Gera novo access token
4. Mantém sessão ativa

---

## 🚪 5. Logout

1. Token é invalidado
2. Refresh token é revogado
3. Sessão é marcada como inativa

---

## 📱 6. Gestão de sessões

1. Sistema rastreia dispositivos
2. Usuário pode visualizar sessões
3. Encerrar sessões específicas ou todas

---

# 🧠 Notas de Arquitetura

- JWT nunca deve conter dados sensíveis
- Refresh token deve ser armazenado com hash
- Sessões devem ser controladas server-side
- Rate limiting deve usar Redis
- Autorização deve ser separada da autenticação
- Sistema deve suportar escala horizontal

---

# 🚀 Extensões futuras

- Biometria (WebAuthn)
- Detecção de comportamento suspeito
- Login baseado em risco (risk-based auth)
- MFA adaptativo
- Device fingerprinting