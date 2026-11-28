# Huong dan lam bai Quan ly sinh vien

## 1. Mo ta bai

Xay dung ung dung quan ly sinh vien voi cac chuc nang:

- Them sinh vien
- Sua thong tin sinh vien
- Xoa sinh vien
- Hien thi danh sach sinh vien
- Tim kiem theo ma sinh vien, ho ten, email hoac so dien thoai

Du an su dung Spring Boot, Spring Data JPA, Thymeleaf, JavaScript va SQL Server.

## 2. Cau truc du an

```text
src/main/java/com/example/quanlysinhvien
├── QuanlysinhvienApplication.java
├── controller/StudentController.java
├── entity/Student.java
├── repository/StudentRepository.java
└── service/StudentService.java

src/main/resources
├── application.properties
└── templates/students.html
```

## 3. Tao Entity Student

Mo file `entity/Student.java` va khai bao cac thuoc tinh:

- `id`: khoa chinh UUID
- `studentCode`: ma sinh vien
- `fullName`: ho va ten
- `email`: dia chi email
- `phone`: so dien thoai
- `className`: lop

Dung cac annotation:

- `@Entity` de danh dau lop la mot entity JPA
- `@Table(name = "students")` de chi dinh ten bang
- `@Id` va `@GeneratedValue(strategy = GenerationType.UUID)` de tao khoa chinh UUID
- `@Column` de chi dinh ten cot

Lop can co constructor rong, constructor tham so va cac phuong thuc getter/setter.

## 4. Tao Repository

Mo file `repository/StudentRepository.java`.

Ke thua `JpaRepository<Student, UUID>` de co cac phuong thuc CRUD mac dinh nhu:

- `findAll()`
- `findById(UUID id)`
- `save(Student student)`
- `deleteById(UUID id)`

Them mot phuong thuc tim kiem:

```java
List<Student> findByStudentCodeContainingIgnoreCaseOrFullNameContainingIgnoreCaseOrEmailContainingIgnoreCaseOrPhoneContainingIgnoreCase(
        String studentCode,
        String fullName,
        String email,
        String phone);
```

Ten phuong thuc cua Spring Data JPA se tu dong sinh cau truy van khong phan biet hoa thuong va tim trong bon cot.

## 5. Tao Service

Mo file `service/StudentService.java`.

Service thuc hien logic nghiep vu:

- `getAll()`: lay tat ca sinh vien
- `search(keyword)`: neu tu khoa rong thi lay tat ca; neu co tu khoa thi tim kiem
- `getById(id)`: tim sinh vien theo id
- `save(student)`: them moi hoac cap nhat
- `delete(id)`: xoa sinh vien theo id

Dung injection qua constructor de truyen `StudentRepository` vao Service.

## 6. Tao Controller

Mo file `controller/StudentController.java`.

Controller xay dung cac endpoint REST:

| Chuc nang | HTTP | URL |
|---|---|---|
| Hien thi trang | GET | `/` hoac `/students` |
| Lay danh sach/tim kiem | GET | `/api/students?keyword=...` |
| Lay mot sinh vien | GET | `/api/students/{id}` |
| Them sinh vien | POST | `/api/students` |
| Cap nhat sinh vien | PUT | `/api/students/{id}` |
| Xoa sinh vien | DELETE | `/api/students/{id}` |

Controller truyen du lieu vao Service va tra JSON cho JavaScript goi bang API.

## 7. Thiet lap SQL Server

Trong SQL Server Management Studio (SSMS), tao database:

```sql
CREATE DATABASE quanlysinhvien;
GO
```

Dam bao SQL Server dang hoat dong va cho phep ket noi. Du an mac dinh ket noi o port `1434`.

Neu SQL Server cua may dang dung port khac, sua `DB_URL` hoac gia tri mac dinh trong file `src/main/resources/application.properties`. Tai khoan va mat khau duoc doc tu bien moi truong de tranh luu thong tin dang nhap trong ma nguon:

```properties
spring.datasource.url=${DB_URL:jdbc:sqlserver://localhost:1434;databaseName=quanlysinhvien;encrypt=false;trustServerCertificate=true}
spring.datasource.username=${DB_USERNAME:sa}
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=com.microsoft.sqlserver.jdbc.SQLServerDriver
```

Truoc khi chay, dat bien moi truong trong PowerShell (thay gia tri mat khau bang mat khau SQL Server cua ban):

```powershell
$env:DB_USERNAME = "sa"
$env:DB_PASSWORD = "mat_khau_SQL_Server_cua_ban"
.\mvnw.cmd spring-boot:run
```

Voi cau hinh `spring.jpa.hibernate.ddl-auto=update`, Spring Boot se tu dong tao hoac cap nhat bang `students` khi chay.

## 8. Tao giao dien

Mo file `templates/students.html`.

Giao dien gom:

- O tim kiem va nut tim kiem
- Form nhap ma sinh vien, ho ten, email, so dien thoai va lop
- Bang hien thi danh sach
- Nut Sua va Xoa

Dung JavaScript `fetch` de:

- Goi API khi tai trang
- Gui du lieu khi them moi
- Gui du lieu khi cap nhat
- Goi API xoa va tai lai danh sach
- Loc sinh vien theo tu khoa

## 9. Chay du an

Mo terminal tai thu muc du an:

```text
d:\HUU NINH\LT_Web_java1\java1\quanly\quanlysinhvien
```

Chay bang Maven:

```powershell
.\mvnw.cmd spring-boot:run
```

Neu khong dung Maven Wrapper:

```powershell
mvn spring-boot:run
```

Sau khi chay thanh cong, mo trinh duyet:

```text
http://localhost:8080
```

Swagger UI:

```text
http://localhost:8080/swagger-ui/index.html
```

## 10. Thu nghiem cac chuc nang

1. Nhap day du thong tin roi nhan `Them sinh vien`.
2. Kiem tra sinh vien moi hien thi trong bang.
3. Nhan `Sua`, thay doi thong tin roi nhan `Cap nhat sinh vien`.
4. Nhan `Xoa` de xoa sinh vien.
5. Nhap tu khoa vao o tim kiem roi nhan `Tim kiem`.
6. Nhan `Xoa tim kiem` de tai lai toan bo danh sach.

## 11. Khac phuc loi thuong gap

### Loi khong ket noi SQL Server

- Kiem tra SQL Server da bat chua
- Kiem tra port trong URL co dung khong
- Kiem tra username va password
- Doi `trustServerCertificate=true` neu ung dung dang dung ket noi local

### Loi khong mo duoc trang

- Kiem tra ung dung da chay tren port `8080` chua
- Thu mo lai `http://localhost:8080/students`
- Xem loi trong terminal Maven

### Loi bang khong duoc tao

- Kiem tra database `quanlysinhvien` da ton tai
- Kiem tra `spring.jpa.hibernate.ddl-auto=update`
- Kiem tra tai khoan `sa` co quyen tao bang
