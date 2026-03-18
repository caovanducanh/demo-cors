# Demo CORS Fullstack (Spring Boot + Next.js)

Project nay minh hoa CORS voi 2 app:
- Backend Spring Boot: `http://localhost:8080`
- Frontend Next.js: `http://localhost:3000`

## 1) Backend - Spring Boot

### API
- `GET /products`
- Tra ve danh sach san pham: `id`, `name`, `price`

### Cau hinh CORS
Trong `backend/src/main/resources/application.yml`:

```yaml
app:
  cors:
    enabled: false
    allowed-origin: http://localhost:3000
    allow-credentials: false
```

- `enabled: false`: khong add CORS header
- `enabled: true`: add CORS header cho `/products`
- `allowed-origin`: chi cho phep 1 origin, khong dung `*`
- `allow-credentials: true`: backend tra `Access-Control-Allow-Credentials: true`

### Log origin de debug
Backend log `Origin` header qua:
- `OriginLoggingFilter`
- `ProductController`

## 2) Frontend - Next.js

Trang `frontend/app/page.tsx`:
- Tu dong fetch `http://localhost:8080/products` voi `credentials: "omit"` khi vao trang
- Co 2 nut demo:
  - `Fetch (credentials: omit)`
  - `Fetch (credentials: include)`

## 3) Chay demo

### Chay backend
```bash
cd backend
mvn spring-boot:run
```

### Chay frontend
```bash
cd frontend
npm install
npm run dev
```

Mo browser: `http://localhost:3000`

## 4) Kich ban demo theo yeu cau

### Case A - Backend KHONG bat CORS (se bi loi)
1. Giu `app.cors.enabled: false`
2. Reload trang frontend
3. Ket qua:
- Network van co request den `http://localhost:8080/products`
- Browser block JS doc response do thieu CORS header
- Console thuong co loi: "blocked by CORS policy"

### Case B - Bat dung CORS (fetch thanh cong)
1. Sua config:

```yaml
app:
  cors:
    enabled: true
    allowed-origin: http://localhost:3000
    allow-credentials: false
```

2. Restart backend
3. Reload frontend
4. Ket qua:
- Response co `Access-Control-Allow-Origin: http://localhost:3000`
- Frontend doc duoc JSON va hien thi danh sach san pham

### Case C - Bonus: Vi du sai CORS origin (bi block)
1. Sua `allowed-origin` thanh `http://localhost:4000`
2. Frontend van chay o `http://localhost:3000`
3. Reload trang
4. Ket qua: browser block vi origin khong khop

## 5) Test bang DevTools (Network)

1. Mo Chrome DevTools (`F12`) -> tab `Network`
2. Filter theo `products`
3. Click request `/products`
4. Kiem tra:
- `Request Headers` -> `Origin: http://localhost:3000`
- `Response Headers`:
  - Co `Access-Control-Allow-Origin` dung gia tri -> pass
  - Khong co / sai gia tri -> fail

## 6) Vi sao request van di nhung JS khong doc duoc response?

- CORS la co che bao ve cua browser (client-side policy).
- Browser van gui HTTP request den server.
- Server co the tra response binh thuong.
- Neu response khong dung CORS headers, browser khong cho JavaScript access body/header.

Noi ngan gon: request toi server duoc, nhung browser khoa quyen doc ket qua o frontend code.

## 7) Bonus: credentials include + backend allow credentials

Frontend nut `Fetch (credentials: include)` gui:

```ts
fetch("http://localhost:8080/products", {
  method: "GET",
  credentials: "include"
});
```

Neu dung credentials, backend can:
- `Access-Control-Allow-Credentials: true`
- `Access-Control-Allow-Origin` phai la origin cu the (VD: `http://localhost:3000`), KHONG duoc la `*`

Vi sao?
- Theo spec, khi `credentials: include`, wildcard origin (`*`) khong an toan va bi cam.
- Browser se block neu ket hop sai (`include` + `*`).

Trong backend, bat bang:

```yaml
app:
  cors:
    enabled: true
    allowed-origin: http://localhost:3000
    allow-credentials: true
```

Sau do restart backend va bam nut `Fetch (credentials: include)`.
