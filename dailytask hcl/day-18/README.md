@'
# Day 18 - Relational Database Concepts

## Daily Hands-on Task: Normalisation Workshop

### Objective
Normalize a flat college registration table into Third Normal Form (3NF) and represent the final database structure using an ER diagram.

### Original Table
The original `college_registrations` table contains student, course, faculty, semester, and fee details in a single table.

### Normalization Steps

#### 1NF - First Normal Form
- Ensure every column contains atomic values.
- Remove repeating groups.
- Use a composite primary key: `Student_ID` and `Course_ID`.

#### 2NF - Second Normal Form
- Remove partial dependencies.
- Separate student details, course details, and registration details into different tables.

#### 3NF - Third Normal Form
- Remove transitive dependencies.
- Separate faculty details from course details.

### Final Database Tables

1. **Students** - Stores student information.
2. **Faculty** - Stores faculty information.
3. **Courses** - Stores course information and references faculty.
4. **Registrations** - Connects students and courses.

### ER Diagram Relationships

- One student can have many registrations.
- One course can have many registrations.
- One faculty member can handle many courses.
- Students and courses have a many-to-many relationship through Registrations.

### Deliverables

| File | Description |
|---|---|
| `normalisation-workshop.md` | Step-by-step normalization from 1NF to 3NF |
| `normalisation.sql` | SQL script to create tables, insert records, and execute a JOIN query |
| `output.txt` | Actual SQL execution output |
| `er-diagram.txt` | Text-based ER diagram |
| `README.md` | Task overview and documentation |

### Execution
The SQL script was executed successfully using MySQL 8.0.40.

The database tables were created, sample records were inserted, and the JOIN query returned the expected results.

### Status
Completed.
'@ | Set-Content -Encoding UTF8 "dailytask hcl/day-18/README.md"