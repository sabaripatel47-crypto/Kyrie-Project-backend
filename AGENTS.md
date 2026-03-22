# Backend Feature Implementation Rules (RuoYi / Spring Boot)

## 1. Placement / Folder Rules
- Controllers MUST be created under:
  ruoyi-admin/src/main/java/com/ruoyi/web/controller/{domain}/
- Service interfaces MUST be created under:
  ruoyi-system/src/main/java/com/ruoyi/system/service/
  Naming: I{Feature}Service
- Service implementations MUST be created under:
  ruoyi-system/src/main/java/com/ruoyi/system/service/impl/
  Naming: {Feature}ServiceImpl
- Database access MUST be via Mapper under:
  ruoyi-system/src/main/java/com/ruoyi/system/mapper/
  and (if MyBatis XML is used) corresponding XML under:
  ruoyi-system/src/main/resources/mapper/

## 2. Layering / Responsibilities
- Controller:
  - Only handles HTTP request/response concerns:
    - parameter binding, validation, pagination (startPage), response wrapping (AjaxResult/TableDataInfo)
  - MUST NOT implement business logic or direct database access.
- Service:
  - Owns business rules, orchestration, permission/data-scope checks, transactions.
  - Calls Mapper/other services.
- Mapper:
  - Only contains persistence logic (CRUD/query). No business decisions.

## 3. API Style / Conventions
- Use RESTful mappings:
  - GET /{resource}/list -> TableDataInfo (with startPage)
  - GET /{resource}/{id} -> AjaxResult.success(data)
  - POST /{resource} -> AjaxResult (toAjax)
  - PUT /{resource} -> AjaxResult (toAjax)
  - DELETE /{resource}/{ids} -> AjaxResult (toAjax)
- Responses:
  - Use AjaxResult for non-list endpoints.
  - Use TableDataInfo for list endpoints.

## 4. Security & Audit
- Any sensitive endpoint MUST include @PreAuthorize with proper permission key.
- Create/Update/Delete operations MUST include @Log with correct BusinessType.
- Follow existing permission naming patterns: '{module}:{resource}:{action}'.

## 5. Validation & Error Handling
- Request body validation MUST use @Validated and JSR-303 annotations when applicable.
- On business validation failure:
  - return error("...") in controller ONLY if it matches existing style;
  - otherwise throw a ServiceException (if project uses it) at service layer.
- Do NOT swallow exceptions. Preserve meaningful messages.

## 6. Transactions
- If an operation writes multiple tables or must be atomic:
  - MUST annotate service method with @Transactional.

## 7. No Random Refactors
- Do NOT move existing files or restructure modules unless explicitly requested.
- Do NOT change existing comments/docs unless asked.

## 8. Deliverables for a New Feature
- Controller + Service interface + Service implementation
- (If DB involved) Mapper + XML + domain/entity + migration/DDL approach (project-specific)
- At least one example endpoint wired end-to-end