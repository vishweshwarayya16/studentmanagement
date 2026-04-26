# 🎓 College Student Management System
### Hibernate CRUD — MySQL | Java 17 | Maven

---

## 📁 Project Structure

```
StudentManagementSystem/
├── pom.xml                                          ← Maven dependencies
├── setup.sql                                        ← MySQL schema script
└── src/main/
    ├── java/com/college/
    │   ├── entity/
    │   │   └── Student.java          ← @Entity — maps to `students` table
    │   ├── dao/
    │   │   ├── StudentDAO.java        ← Interface (CRUD contract)
    │   │   └── StudentDAOImpl.java    ← Hibernate implementation
    │   ├── util/
    │   │   └── HibernateUtil.java     ← Singleton SessionFactory
    │   └── main/
    │       └── MainApp.java           ← Entry point, all CRUD calls
    └── resources/
        └── hibernate.cfg.xml          ← DB connection + Hibernate settings
```

---

## ⚙️ Prerequisites

| Tool | Version |
|------|---------|
| Java | 17+ |
| Maven | 3.8+ |
| MySQL | 8.0+ |

---

## 🚀 Quick Start

### Step 1 — Configure MySQL credentials

Edit `src/main/resources/hibernate.cfg.xml`:
```xml
<property name="hibernate.connection.url">
    jdbc:mysql://localhost:3306/test?useSSL=false&amp;serverTimezone=UTC
</property>
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">YOUR_PASSWORD_HERE</property>
```

### Step 2 — Create the database

```bash
mysql -u root -p < setup.sql
```

### Step 3 — Build & Run

```bash
cd StudentManagementSystem
mvn clean compile
mvn exec:java
```

---

## 📋 CRUD Operations Explained

### 1. INSERT — `insertStudent()`
```java
dao.insertStudent(new Student("Yash", "yash@college.edu", "Java"));
```
→ `INSERT INTO students (name, email, course) VALUES (?, ?, ?)`

### 2. SELECT ALL — `getAllStudents()`
```java
List<Student> list = dao.getAllStudents();
```
→ `SELECT * FROM students ORDER BY id`

### 3. SELECT BY ID — `getStudentById(int id)`
```java
Student s = dao.getStudentById(1);
```
→ `SELECT * FROM students WHERE id = 1`

### 4. UPDATE — `updateStudent(Student s)`
```java
student.setName("Yashaswini");
student.setCourse("Hibernate");
dao.updateStudent(student);
```
→ `UPDATE students SET name=?, course=? WHERE id=?`

### 5. DELETE — `deleteStudent(int id)`
```java
dao.deleteStudent(2);
```
→ `DELETE FROM students WHERE id = 2`

---

## 🖥️ Expected Console Output

```
╔════════════════════════════════════════╗
║   COLLEGE STUDENT MANAGEMENT SYSTEM   ║
╚════════════════════════════════════════╝

┌─ 1. INSERT — Enrolling students ──────┐
✅  Inserted: Student { id=1  | name=Yash            | ... | course=Java }
✅  Inserted: Student { id=2  | name=Ravi            | ... | course=Python }
...

┌─ 2. SELECT ALL — Full student roster ─┐
  ID    NAME               EMAIL                            COURSE
  ───────────────────────────────────────────────────────────────────────────
  1     Yash               yash@college.edu                 Java
  2     Ravi               ravi@college.edu                 Python
  3     Sneha              sneha@college.edu                Data Science
  ...

┌─ 4. UPDATE — Changing Yash's name & course ─┐
  Before: Student { id=1 | name=Yash      | course=Java }
  After : Student { id=1 | name=Yashaswini | course=Hibernate }

┌─ 6. DELETE — Ravi withdraws (ID = 2) ─┐
🗑️   Deleted student with ID: 2

┌─ 7. FINAL ROSTER — After deletion ────┐
  ID    NAME               EMAIL                            COURSE
  1     Yashaswini         yash@college.edu                 Hibernate
  3     Sneha              sneha@college.edu                Data Science
  ...
```

---

## 🔑 Key Hibernate Concepts Used

| Concept | Where Used |
|---------|-----------|
| `@Entity` / `@Table` | `Student.java` |
| `@Id` / `@GeneratedValue` | Auto-increment PK |
| `SessionFactory` | `HibernateUtil.java` (Singleton) |
| `session.persist()` | INSERT |
| `session.get()` | SELECT by PK |
| HQL `FROM Student` | SELECT all |
| `session.merge()` | UPDATE |
| `session.remove()` | DELETE |
| `hbm2ddl.auto=update` | Auto DDL management |
| `show_sql=true` | SQL logging |
