# CloudVora ☁️ (pure Java, no Spring)

**90 Days of AWS, DevOps & AI**: learning website in **plain Java + JSP**, packaged as a **WAR** for **Tomcat**.
No Spring Boot. Works on **Tomcat 9, 10 and 11** (needs Java 17+ on the Tomcat server).

## Why the old build failed (and how this fixes it)
Jenkins log said: no Java files in `src/main/java`, no main class → `BUILD FAILURE`.
That means GitHub did not have the `src` folder in the right place.

✅ The GitHub repo ROOT must look exactly like this (not inside another folder):
```
cloudvora/            <- repo root
├── pom.xml
├── Jenkinsfile
├── Dockerfile
├── README.md
└── src/
    ├── main/
    │   ├── java/com/cloudvora/
    │   │   ├── model/            Topic, Question, Status
    │   │   ├── data/             CourseRepository (all lessons + quizzes)
    │   │   ├── service/          QuizService, ProgressService
    │   │   └── web/              Api (JSON API logic), Json
    │   └── webapp/               index.html, app.js, style.css, api.jsp, health.jsp
    └── test/java/com/cloudvora/  CourseRepositoryTest, QuizServiceTest, ApiTest
```
Check before pushing: `ls` in the repo folder must show `pom.xml` and `src`.

## Push to GitHub (fresh repo)
```bash
cd cloudvora                 # the folder that has pom.xml
git init
git add .
git commit -m "CloudVora pure Java WAR"
git branch -M main
git remote add origin <your-repo-url>
git push -u origin main
```
Then open the repo on GitHub and confirm you see `pom.xml` and `src/` at the top level.

## Build
```bash
mvn clean install        # compiles, runs 13 tests, makes target/cloudvora.war
```

## Jenkins Freestyle job (same as our class)
1. **Source Code Management** → Git → your repo URL, branch `*/main`
2. **Build Steps** → *Invoke top-level Maven targets* → Maven: your Maven tool → Goals: `clean install`
3. **Post-build Actions** → *Deploy war/ear to a container*
   - WAR/EAR files: `**/*.war`
   - Context path: `cloudvora`
   - Containers: *Tomcat 9.x Remote* → Credentials: your Tomcat manager user (saved in Jenkins credentials) → Tomcat URL: `http://<tomcat-ip>:8080`
4. Save → **Build Now**
5. Open `http://<tomcat-ip>:8080/cloudvora/` 🎉

Or use the **Jenkinsfile** (Pipeline job → Pipeline script from SCM). It also checks the repo structure first.

## Run with Docker (optional)
```bash
docker build -t cloudvora .
docker run -d -p 8080:8080 cloudvora
# http://localhost:8080/cloudvora/
```

## API (used by app.js)
| Method | URL | What it does |
|---|---|---|
| GET | `health.jsp` | `{"status":"UP"}` |
| GET | `api.jsp?action=stats` | days, topics, learned, coming |
| GET | `api.jsp?action=topics&q=&status=LEARNED` | list / search |
| GET | `api.jsp?action=topic&id=maven` | one lesson |
| POST | `api.jsp?action=quiz&id=maven&answers=0,2` | score + explanations |
| GET | `api.jsp?action=progress` | my completed topics |
| POST | `api.jsp?action=toggle&id=maven` | mark / unmark complete |

## Notes
- Progress is saved per browser session (in memory). Restarting Tomcat clears it.
- Add a topic: copy one `add(new Topic(...))` block in `CourseRepository.java`.

---
Follow **@cloudvora1** · WhatsApp channel · topmate.io/cloudvora
