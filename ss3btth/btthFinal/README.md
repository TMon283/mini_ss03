# StudentHub - He thong Quan ly Sinh vien

## 1) Tong quan du an
`StudentHub` la mot ung dung web nho duoc xay dung de thuc hanh Spring MVC theo mo hinh phan tang ro rang. Du an tap trung vao bai toan quan ly danh sach sinh vien trong noi bo khoa, thay the cach theo doi bang file Excel roi rac.

Muc tieu cua bai tap:
- Lam quen voi cach dieu huong URL trong Spring MVC.
- Truyen du lieu tu Controller -> View de hien thi dong bang JSP + JSTL.
- Tach biet nghiep vu tinh toan o Service, du lieu o Repository.
- Xay dung dashboard thong ke tu du lieu sinh vien co san.

---

## 2) Cong nghe va rang buoc ky thuat
- **Framework:** Spring MVC thuan (khong dung Spring Boot)
- **View:** JSP + JSTL + EL
- **Build tool:** Gradle (`war`)
- **Server:** Apache Tomcat 10.x (Jakarta EE)
- **Namespace Servlet:** Jakarta (`jakarta.servlet.*`)
- **Java:** 17

Ly do chon stack:
- Phu hop dung yeu cau hoc phan "lam quen Spring MVC".
- De thay ro co che DispatcherServlet, ViewResolver va request mapping.
- De hoc cach trien khai WAR len Tomcat thay vi chay embedded server.

---

## 3) Kien truc 4 tang (bat buoc)
Du an tuan thu 4 tang:

1. **Configuration**
   - Cau hinh Spring MVC va khoi tao DispatcherServlet.
   - File chinh:
     - `src/main/java/org/example/btthfinal/config/WebAppInitializer.java`
     - `src/main/java/org/example/btthfinal/config/WebMvcConfig.java`

2. **Controller**
   - Nhan request URL, goi Service, day Model ra JSP.
   - File chinh:
     - `src/main/java/org/example/btthfinal/controller/StudentController.java`

3. **Service**
   - Xu ly logic: loc, sap xep, thong ke dashboard.
   - File chinh:
     - `src/main/java/org/example/btthfinal/service/StudentService.java`
     - `src/main/java/org/example/btthfinal/service/DashboardStats.java`

4. **Repository**
   - Quan ly du lieu nguon (hardcoded list sinh vien).
   - File chinh:
     - `src/main/java/org/example/btthfinal/repository/StudentRepository.java`

Model:
- `src/main/java/org/example/btthfinal/model/Student.java`

---

## 4) Mo ta du lieu (Data Seeding)
Thuc hien dung yeu cau SRS: khoi tao danh sach sinh vien ngay trong constructor cua Repository.

Thuoc tinh cua `Student`:
- `id`
- `fullName`
- `studentCode`
- `faculty`
- `enrollmentYear`
- `gpa`
- `status`

Ghi chu:
- Du lieu hien tai la mau de demo.
- Khi nop bai, nen thay bang thong tin thanh vien nhom thuc te de giang vien doi chieu.

---

## 5) Danh sach chuc nang (Use Cases)

### UC-01: Xem danh sach & Sap xep sinh vien
- URL chinh: `/students`
- Sap xep theo ten A-Z: `/students?sortBy=name`
- Sap xep theo GPA giam dan: `/students?sortBy=gpa`
- Bang hien thi:
  - STT (tu dong)
  - Ma SV
  - Ho ten
  - Khoa
  - Nam nhap hoc
  - GPA
  - Trang thai
- Mau trang thai:
  - `Dang hoc`: xanh la
  - `Bao luu`: cam
  - `Tot nghiep`: xanh duong

### UC-02: Xem chi tiet sinh vien
- URL: `/students/detail?id=...`
- Hien thi day du thuoc tinh cua 1 sinh vien.
- Co link "Quay lai danh sach".

### UC-03: Tim kiem/Loc sinh vien qua URL
- Tim theo ten: `/students?search=Nguyen`
- Loc theo khoa: `/students?faculty=CNTT`
- Ho tro ket hop query (vi du co the mo rong: search + sort).
- Hien thi thong bao so ket qua:
  - `Tim thay [N] sinh vien phu hop`

### UC-04: Dashboard tong quan
- URL: `/dashboard`
- So lieu tinh tai Service:
  - Tong so sinh vien
  - Ty le % sinh vien theo tung trang thai
  - GPA trung binh toan nhom
  - Thu khoa (GPA cao nhat)

---

## 6) Luong xu ly nghiep vu (Request Flow)
Vi du voi request `/students?faculty=CNTT&sortBy=gpa`:

1. Trinh duyet gui request den `StudentController`.
2. Controller goi `StudentService#getStudents(search, faculty, sortBy)`.
3. Service lay danh sach goc tu `StudentRepository`.
4. Service loc theo `faculty`, sap xep theo `gpa`.
5. Controller day danh sach vao `Model`.
6. JSP `student-list.jsp` render bang du lieu bang JSTL.

---

## 7) Cau truc thu muc du an
```text
src/
  main/
    java/org/example/btthfinal/
      config/
      controller/
      model/
      repository/
      service/
    webapp/
      WEB-INF/
        web.xml
        views/
          student-list.jsp
          student-detail.jsp
          dashboard.jsp
          error.jsp
      index.jsp
```

---

## 8) Huong dan build va chay voi Tomcat 10

### 8.1 Build WAR
```bash
gradlew clean war
```
Sau khi build thanh cong, file WAR nam trong thu muc:
- `build/libs/`

### 8.2 Deploy len Tomcat 10
Co 2 cach:
- Copy file WAR vao `tomcat/webapps/`
- Hoac deploy truc tiep qua Tomcat Manager

### 8.3 Truy cap ung dung
Gia su ten file war la `btthFinal.war`, context path se la `btthFinal`:
- Danh sach: `http://localhost:8080/btthFinal/students`
- Chi tiet: `http://localhost:8080/btthFinal/students/detail?id=1`
- Dashboard: `http://localhost:8080/btthFinal/dashboard`

---

## 9) Danh sach endpoint nhanh
- `GET /` -> redirect `/students`
- `GET /students`
- `GET /students?sortBy=name`
- `GET /students?sortBy=gpa`
- `GET /students?search=<keyword>`
- `GET /students?faculty=<faculty>`
- `GET /students/detail?id=<id>`
- `GET /dashboard`

---

## 10) Danh gia nhanh (Mini Project Review)
### Diem manh
- Tuan thu dung kien truc 4 tang, de bao tri va mo rong.
- URL query ro rang, de test tung use case.
- Tach logic thong ke ra Service, khong de trong View.
- Build WAR va deploy duoc tren Tomcat 10 dung rang buoc de bai.

### Han che hien tai
- Chua ket noi CSDL (du lieu hardcoded).
- Chua co chuc nang CRUD (them/sua/xoa).
- Chua co test tu dong (unit test/integration test).
- Giao dien o muc co ban, uu tien de hoc luong Spring MVC.

### Huong mo rong de lam do an tiep
- Them persistence voi JDBC/JPA.
- Them form tim kiem tren giao dien (giu query tren URL).
- Them phan trang va validate dau vao.
- Them test cho Service va Controller.
- Chuan hoa UI bang Bootstrap.

---

## 11) Kiem thu de xuat
Checklist test thu cong:
- [ ] Mo `/students` hien thi danh sach day du.
- [ ] Mo `/students?sortBy=name` ket qua sap xep A-Z.
- [ ] Mo `/students?sortBy=gpa` ket qua giam dan theo GPA.
- [ ] Mo `/students?search=Nguyen` tra dung so luong.
- [ ] Mo `/students?faculty=CNTT` loc dung khoa.
- [ ] Mo `/students/detail?id=1` xem dung thong tin.
- [ ] Mo `/dashboard` hien thi dung tong so, GPA TB, thu khoa.

---

## 12) Thong tin bai tap
- Day la bai tap thuc hanh nho cho hoc phan Spring MVC.
- Muc tieu chinh la hieu cach to chuc MVC, dieu huong URL va hien thi du lieu dong.
- Du an uu tien tinh dung yeu cau chuc nang hon la toi uu hoa giao dien.
