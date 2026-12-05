
# Day 18 – Normalisation Workshop

## 1. Original Flat Table: college_registrations

The original spreadsheet stores student, course, faculty and fee details in one table.

| Student_ID | Student_Name | Student_Email | Course_ID | Course_Name | Faculty_ID | Faculty_Name | Semester | Fee |
|---|---|---|---|---|---|---|---|---|
| S101 | Arun | arun@mail.com | C101 | Java | F01 | Kumar | 1 | 5000 |
| S101 | Arun | arun@mail.com | C102 | Python | F02 | Ravi | 1 | 4500 |
| S102 | Priya | priya@mail.com | C101 | Java | F01 | Kumar | 1 | 5000 |
| S103 | Rahul | rahul@mail.com | C103 | SQL | F03 | Meena | 2 | 4000 |



## 2. First Normal Form (1NF)

A table is in 1NF when:

- Every column contains a single, atomic value.
- There are no repeating groups or multiple values in one cell.
- Each row can be uniquely identified.

### Applying 1NF

The original `college_registrations` table already satisfies 1NF because:

- Each student has a separate row for each course registration.
- Every column contains only one value.
- No column contains multiple courses or faculty members in a single cell.

### Primary Key

The combination of `Student_ID` and `Course_ID` uniquely identifies each registration.

**Composite Primary Key:** `(Student_ID, Course_ID)`

### 1NF Result

The table remains unchanged, but we have identified its composite primary key.

**Remaining problem:** Student and course details are still repeated, which can cause data duplication.



### Problems in the Original Table

1. Student details are repeated for every course registration.
2. Course and faculty details are duplicated across registrations.
3. Updating a student's or faculty's details requires changing multiple rows.
4. Deleting the only registration for a course may accidentally remove course information.
5. Adding a new student or course independently is difficult without a registration.



## 3. Second Normal Form (2NF)

A table is in 2NF when:

- It is already in 1NF.
- Every non-key attribute depends on the whole primary key.
- There are no partial dependencies.

### Identifying Partial Dependencies

Our composite primary key is `(Student_ID, Course_ID)`.

But some columns depend only on part of the key:

- `Student_ID` → Student_Name, Student_Email
- `Course_ID` → Course_Name, Faculty_ID, Faculty_Name, Fee

These are partial dependencies.

### Decomposition into 2NF Tables

#### Students

| Student_ID (PK) | Student_Name | Student_Email |
|---|---|---|
| S101 | Arun | arun@mail.com |
| S102 | Priya | priya@mail.com |
| S103 | Rahul | rahul@mail.com |

#### Courses

| Course_ID (PK) | Course_Name | Faculty_ID | Faculty_Name | Fee |
|---|---|---|---|---|
| C101 | Java | F01 | Kumar | 5000 |
| C102 | Python | F02 | Ravi | 4500 |
| C103 | SQL | F03 | Meena | 4000 |

#### Registrations

| Student_ID (PK, FK) | Course_ID (PK, FK) | Semester |
|---|---|---|
| S101 | C101 | 1 |
| S101 | C102 | 1 |
| S102 | C101 | 1 |
| S103 | C103 | 2 |

### 2NF Result

- Student details are stored separately.
- Course details are stored separately.
- Registrations connect students and courses.
- Partial dependencies have been removed.

**Remaining problem:** `Faculty_Name` depends on `Faculty_ID`, not directly on `Course_ID`. This is a transitive dependency that we will remove in 3NF.


## 4. Third Normal Form (3NF)

A table is in 3NF when:

- It is already in 2NF.
- It has no transitive dependencies.
- Every non-key attribute depends only on the primary key.

### Identifying Transitive Dependency

In the Courses table:

- `Course_ID` → `Faculty_ID`
- `Faculty_ID` → `Faculty_Name`

Therefore:

`Course_ID` → `Faculty_ID` → `Faculty_Name`

Faculty_Name depends indirectly on Course_ID through Faculty_ID. This is a transitive dependency.

### Decomposition into 3NF Tables

#### 1. Students

| Student_ID (PK) | Student_Name | Student_Email |
|---|---|---|
| S101 | Arun | arun@mail.com |
| S102 | Priya | priya@mail.com |
| S103 | Rahul | rahul@mail.com |

#### 2. Faculty

| Faculty_ID (PK) | Faculty_Name |
|---|---|
| F01 | Kumar |
| F02 | Ravi |
| F03 | Meena |

#### 3. Courses

| Course_ID (PK) | Course_Name | Faculty_ID (FK) | Fee |
|---|---|---|---|
| C101 | Java | F01 | 5000 |
| C102 | Python | F02 | 4500 |
| C103 | SQL | F03 | 4000 |

#### 4. Registrations

| Student_ID (PK, FK) | Course_ID (PK, FK) | Semester |
|---|---|---|
| S101 | C101 | 1 |
| S101 | C102 | 1 |
| S102 | C101 | 1 |
| S103 | C103 | 2 |

### 3NF Result

- Faculty information is stored in a separate table.
- Courses reference faculty using Faculty_ID.
- Registrations connect students and courses.
- Partial and transitive dependencies are removed.

The final design contains four tables: Students, Faculty, Courses and Registrations.


## 5. Final ER Diagram (3NF)

```mermaid
erDiagram
    STUDENTS ||--o{ REGISTRATIONS : makes
    COURSES ||--o{ REGISTRATIONS : includes
    FACULTY ||--o{ COURSES : teaches

    STUDENTS {
        string student_id PK
        string student_name
        string student_email
    }

    FACULTY {
        string faculty_id PK
        string faculty_name
    }

    COURSES {
        string course_id PK
        string course_name
        string faculty_id FK
        decimal fee
    }

    REGISTRATIONS {
        string student_id PK, FK
        string course_id PK, FK
        int semester
    }
```

### Relationship Cardinalities

1. **Students to Registrations (1:N):** One student can register for many courses.
2. **Courses to Registrations (1:N):** One course can have many student registrations.
3. **Faculty to Courses (1:N):** One faculty member can teach multiple courses.

Students and Courses have a many-to-many (M:N) relationship, resolved through the Registrations junction table.
