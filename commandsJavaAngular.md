java -version
mvn -version


mvn spring-boot:run

-- 1. Create the database
CREATE DATABASE projects;

-- 2. Create the user account with a secure password
CREATE USER 'projects'@'10.10.3.32' IDENTIFIED BY '123456';

-- 3. Grant global administrative (root) privileges
GRANT ALL PRIVILEGES ON *.* TO 'projects'@'10.10.3.32' WITH GRANT OPTION;

-- 4. Apply changes
FLUSH PRIVILEGES;




mvn clean compile dependency:copy-dependencies
java -cp target/classes;target/dependency/* com.example.student_crud_api.StudentCrudApiApplication



:: 1. Target folder force clean 
mvn clean

:: 2. Target files compile 
mvn compile dependency:copy-dependencies

:: 3. Application package explicitly trigger 
java -cp target/classes;target/dependency/* com.example.student_crud_api.StudentCrudApiApplication



Agular Run Command

Node.js v22.14.0

$env:NODE_OPTIONS="--openssl-legacy-provider"
  npx ng serve



# Generate the authentication service
npx ng g service auth

# Generate all 5 views/pages
npx ng g component home
npx ng g component login
npx ng g component dashboard
npx ng g component profile
npx ng g component change-password



npx ng g c home
npx ng g c login
npx ng g c dashboard
npx ng g c profile
npx ng g c change-password





# 1. Create a root directory for your entire HRMS project and enter it
mkdir hrms-project
cd hrms-project

# 2. Generate the Angular Frontend project
# (Ensure you have Node.js and the Angular CLI installed: npm install -g @angular/cli)
ng new hrms-frontend --routing --style=css


npm install -g @angular/cli
Set-ExecutionPolicy -Scope Process -ExecutionPolicy Bypass

ng new hrms-frontend --routing --style=css
npx @angular/cli new hrms-frontend --routing --style=css

# 3. Create a directory for your Spring Boot Backend
mkdir hrms-backend


Option B: Web Browser Setup

If you prefer using a graphical interface:
1. Open your browser and go to start.spring.io.
2. Choose Maven, Java, and Spring Boot 3.x.x.
3. Add these essential dependencies:
	• Spring Web (for building REST APIs)
	• Spring Data JPA (for database interaction)
	• MySQL Driver (or PostgreSQL, depending on your database preference)
	• Lombok (to reduce boilerplate Java code)
4. Click Generate, download the .zip file, and extract its contents into your hrms-backend folder.
Now that your project baselines are created, would you like to proceed to Step 2: Designing the Database Schema (like Employee, Department, and Attendance tables), or should we focus on Setting up the REST API endpoints in Spring Boot first?




mvn spring-boot:run
java -cp target/classes;target/dependency/* com.example.student_crud_api.StudentCrudApiApplication


Remove-Item -Recurse -Force src/app/home, src/app/login, src/app/dashboard, src/app/profile, src/app/change-password

# Stop server (Ctrl + C) and wipe deployment build trees
Remove-Item -Recurse -Force .angular, dist
npm run build
npx ng serve

Remove-Item -Recurse -Force .angular



npx ng g c home --type="component"
npx ng g c login --type="component"
npx ng g c dashboard --type="component"
npx ng g c profile --type="component"
npx ng g c change-password --type="component"
npx ng g c register --type="component"



npx ng g c core/layout/header --type="component"
npx ng g c core/layout/sidebar --type="component"
npx ng g c core/layout/footer --type="component"
npx ng g c core/layout/master-layout --type="component"


ALTER TABLE web_company_import_profile
MODIFY COLUMN account_no VARCHAR(255);

ALTER TABLE users
ADD COLUMN first_name VARCHAR(255) AFTER username,
ADD COLUMN last_name VARCHAR(255) AFTER first_name;


ALTER TABLE users
ADD COLUMN    status VARCHAR(50) DEFAULT 'Active' AFTER phone,
ADD COLUMN    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP AFTER status,
ADD COLUMN    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP AFTER phone;


ALTER TABLE users
ADD COLUMN designation VARCHAR(255) AFTER phone;