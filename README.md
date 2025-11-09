# 🧩 How to Add MySQL JDBC Driver to Your Project

1. Right-click on your project name directory in IntelliJ  
2. Open Module Settings  

<img width="400" height="800" alt="{FC35005E-4E48-4930-B55C-9D3ABD0C35FC}" src="https://github.com/user-attachments/assets/cd6f6212-0b0a-4fe6-b063-76a25e07579a" />

4. Go to **Modules → Dependencies**  
5. Click on the **+** sign and then select **Library**  

<img width="800" height="600" alt="{F5D46322-8338-426C-A61D-1180CEA5F3DB}" src="https://github.com/user-attachments/assets/df3afd25-4ad0-4b60-a6e8-6a6ad02e96c3" />

7. Select **Maven** and then in the search box, type:  (or other connector you need depending on your database, for example  
`org.xerial:sqlite-jdbc:3.42.0.1` for SQLite)

8. Select the version you want (e.g., **8.4.0**) → **OK**

