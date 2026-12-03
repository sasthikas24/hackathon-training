
# Merge Conflict Resolution

## 1. Overview
A merge conflict was deliberately created while working with two Git feature branches.

## 2. Branches Involved

- feature/student-course-update
- feature/student-course-format

## 3. Cause of Conflict

Both branches modified the same line in Student.java.

Branch 1 changed the course output to uppercase:

System.out.println("Course: " + course.toUpperCase());

Branch 2 changed the output label:

System.out.println("Student Course: " + course);

When the branches were merged, Git could not automatically decide which change to keep.

## 4. Conflict Resolution

The conflict was resolved manually by combining both changes:

System.out.println("Student Course: " + course.toUpperCase());

This preserves the updated label and displays the course name in uppercase.

## 5. Verification

The Java application was compiled and executed successfully after resolving the conflict.

Output:

Student ID: 101
Name: Rahul
Age: 21
Student Course: COMPUTER SCIENCE
Email: rahul@gmail.com

## 6. Conclusion

The merge conflict was successfully resolved, staged, and committed using Git.
