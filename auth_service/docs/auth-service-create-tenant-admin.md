# Auth Service Internal API: Create Tenant Admin

## Muc dich

API nay duoc `tenant-service` goi sau khi tao tenant thanh cong, de tao user quan ly tenant ben `auth-service`.

- Service owner cua `tenant`: `tenant-service`
- Service owner cua `user/role`: `auth-service`
- Lien ket giua 2 service: `tenantId`

Khong truyen entity `Tenant` sang `auth-service`. Chi truyen du lieu can thiet qua HTTP request.

---

## Endpoint

- Method: `POST`
- URL: `/internal/users/tenant-admin`

Vi du local:

```text
http://localhost:8081/internal/users/tenant-admin
```

---

## Request Body

`Content-Type: application/json`

### JSON example

```json
{
  "username": "tenant_a_admin",
  "email": "admin@tenanta.com",
  "fullName": "Cong ty co phan Tenant A",
  "password": "0900000000",
  "phone": "0900000000",
  "roleName": "SUPER_ADMIN",
  "tenantId": 1,
  "status": "ACTIVE",
  "createdAt": "2026-04-28T10:00:00"
}
```

### Field meaning

| Field | Type | Required | Meaning |
|---|---|---:|---|
| `username` | `String` | Yes | Username cua user quan ly tenant |
| `email` | `String` | Yes | Email cua user |
| `fullName` | `String` | Yes | Ho ten hien thi |
| `password` | `String` | Yes | Mat khau raw, `auth-service` se encode |
| `phone` | `String` | No | So dien thoai |
| `roleName` | `String` | Yes | Ten role, hien tai dung `SUPER_ADMIN` |
| `tenantId` | `Long` | Yes | ID tenant vua tao ben `tenant-service` |
| `status` | `String` | Yes | Trang thai user, thuong la `ACTIVE` |
| `createdAt` | `LocalDateTime` | No | Neu khong truyen, server se tu set `now()` |

### Luu y mapping

- `roleName` phai ton tai trong bang role cua `auth-service`
- `tenantId` la ID cua tenant ben service khac, `auth-service` chi luu scalar field nay
- `password` dang duoc nhan dang plain text va encode tai server

---

## Success Response

HTTP status hien tai: `200 OK`

### JSON example

```json
{
  "code": 1000,
  "messages": "Success",
  "httpStatusCode": "OK",
  "result": {
    "id": 10,
    "name": "Cong ty co phan Tenant A",
    "email": "admin@tenanta.com",
    "phone": "0900000000",
    "status": "ACTIVE",
    "plan": "BASIC",
    "createdAt": "2026-04-28T10:00:00"
  }
}
```

### `result` fields

| Field | Type | Meaning |
|---|---|---|
| `id` | `Long` | ID user duoc tao trong `auth-service` |
| `name` | `String` | Hien tai map tu `user.fullName` |
| `email` | `String` | Email user |
| `phone` | `String` | So dien thoai |
| `status` | `String` | Trang thai user |
| `plan` | `String` | Hien tai hardcode la `BASIC` |
| `createdAt` | `LocalDateTime` | Thoi gian tao user |

---

## Error Response

API loi se tra theo format chung:

```json
{
  "code": 3001,
  "messages": "Error caused by the user :User already exists",
  "httpStatusCode": "CONFLICT"
}
```

### Cac loi business hien tai

| Case | ErrorCode | HTTP |
|---|---|---|
| Username da ton tai trong tenant | `USER_EXISTS` | `409 CONFLICT` |
| Email da ton tai | `USER_EXISTS` | `409 CONFLICT` |
| Role khong ton tai | `ROLE_NOT_FOUND` | `404 NOT_FOUND` |

### Luu y

Hien tai duplicate username va duplicate email cung dung chung `USER_EXISTS`.

---

## Feign Client example

```java
@FeignClient(
        name = "auth-service",
        url = "${services.auth.url:http://localhost:8081}"
)
public interface AuthServiceClient {

    @PostMapping("/internal/users/tenant-admin")
    ApiResponse<TenantUserCreateResponse> createTenantAdmin(
            @RequestBody TenantUserRequest request
    );
}
```

---

## Integration Flow

### Step 1: Tao tenant ben `tenant-service`

```java
Tenant savedTenant = tenantRepository.save(tenant);
```

### Step 2: Build request gui sang `auth-service`

```java
TenantUserRequest request = new TenantUserRequest(
        savedTenant.getEmail(),
        savedTenant.getEmail(),
        "Cong ty co phan " + savedTenant.getName(),
        savedTenant.getPhone(),
        savedTenant.getPhone(),
        "SUPER_ADMIN",
        savedTenant.getId(),
        "ACTIVE",
        null
);
```

### Step 3: Goi `auth-service`

```java
ApiResponse<TenantUserCreateResponse> response =
        authServiceClient.createTenantAdmin(request);
```

### Step 4: Lay user vua tao

```java
TenantUserCreateResponse adminUser = response.getResult();
```

---

## Khuyen nghi xu ly loi ben `tenant-service`

Neu tao tenant thanh cong nhung tao admin ben `auth-service` that bai, khong co distributed transaction.

Nen chon 1 trong 2 cach:

1. Danh dau tenant la `PENDING_ADMIN`
2. Xoa tenant vua tao neu business yeu cau rollback cung

Huong an thuc dung hon:

1. Tao tenant
2. Goi `auth-service`
3. Neu fail, set tenant status `PENDING_ADMIN`
4. Cho phep retry tao admin sau

---

## Business assumptions hien tai

- Role duoc dung de tao tenant admin: `SUPER_ADMIN`
- `auth-service` dang check:
  - duplicate username theo `tenantId`
  - duplicate email toan cuc
- `createdAt` co the bo qua
- `password` dang do ben goi quyet dinh va gui sang

---

## Current implementation references

- Controller: [UserController](/mnt/newvolume/importand/restaurant-system/auth_service/src/main/java/com/truong/auth_service/controller/UserController.java)
- Request DTO: [TenantUserRequest](/mnt/newvolume/importand/restaurant-system/auth_service/src/main/java/com/truong/auth_service/dto/request/TenantUserRequest.java)
- Response DTO: [TenantUserCreateResponse](/mnt/newvolume/importand/restaurant-system/auth_service/src/main/java/com/truong/auth_service/dto/ressponse/TenantUserCreateResponse.java)
- Service: [UserServiceImpl](/mnt/newvolume/importand/restaurant-system/auth_service/src/main/java/com/truong/auth_service/service/Impl/UserServiceImpl.java)
