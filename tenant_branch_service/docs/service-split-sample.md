# Tenant Branch Service Split Sample

Mau tach service trong project nay:

- `tenant_branch_service` chi giu entity/domain cua `Tenant` va `Branch`.
- `auth-service` giu `User`, `Role`, `Permission`, `UserBranch`.
- Khi can tao user hoac gan role, `tenant_branch_service` goi API noi bo cua `auth-service` qua Feign client.
- Gateway/Auth service verify JWT, sau do forward identity xuong service con bang header:
  - `X-User-Id`
  - `X-User-Role`
  - `X-Tenant-Id`
  - `X-Branch-Id`
  - `X-Permissions`

## Contract Da Dung O Tenant Branch Service

`TenantServiceImlp` tao tenant, sau do goi:

```http
POST /internal/users/tenant-admin
X-Internal-Token: dev-internal-token
```

Body:

```json
{
  "tenantId": 1,
  "tenantName": "Demo",
  "email": "demo@example.com",
  "phone": "0900000000",
  "roleName": "SUPER_ADMIN"
}
```

`BranchServiceImpl` tao branch, sau do goi:

```http
POST /internal/users/branch-employee
X-Internal-Token: dev-internal-token
```

Body:

```json
{
  "tenantId": 1,
  "branchId": 10,
  "username": "demo_manager_10",
  "password": "123456",
  "fullName": "Demo Manager",
  "phone": "0900000000",
  "email": "demo_manager_10@branch.local",
  "roleName": "MANAGER",
  "defaultBranch": true
}
```

## Auth Service Can Co

Ben `auth-service` can implement 2 endpoint noi bo:

- `POST /internal/users/tenant-admin`: tao user admin cua tenant va tra ve `{ "userId": ... }`.
- `POST /internal/users/branch-employee`: tao user, tim role, gan tenantId/branchId vao bang auth tuong ung, tra ve thong tin employee.

Khong import nguoc entity `Tenant`/`Branch` tu service nay vao auth-service. Auth-service nen luu `tenantId` va `branchId` dang ID de tranh phu thuoc module cheo.
