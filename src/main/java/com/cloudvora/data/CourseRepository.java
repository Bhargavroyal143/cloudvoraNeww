package com.cloudvora.data;

import com.cloudvora.model.Question;
import com.cloudvora.model.Status;
import com.cloudvora.model.Topic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

/** All course content lives here. Add a new topic = add one line below. */
public final class CourseRepository {

    private final List<Topic> topics = new ArrayList<>();

    public CourseRepository() {
        add(new Topic(1, "cloud", "Cloud", "Rent computers", "#0ea5e9", "Cloud", Status.LEARNED,
                "Cloud ante vere valla computers ni internet lo rent ki teeskodam. Intlo generator konakunda current bill kattinattu: vaadinanthake pay chestham.",
                "Netflix, Swiggy, IRCTC lanti apps anni cloud servers meeda run avthayi. Valla office lo big server room undadu.",
                "Mana CloudVora website ni laptop lo kaakunda cloud lo pedithe, 24x7 andariki open untundi. Laptop off chesina site down avvadu.",
                List.of("Pay-as-you-go", "IaaS · PaaS · SaaS", "Scalability", "High availability"),
                null,
                List.of(new Question("Cloud ante simple ga emiti?", List.of("Vere valla computers ni internet lo rent ki teeskodam", "Aakasam lo mabbulu", "Oka programming language"), 0, "Cloud = internet dwara rent ki computers. Vaadinantha ke pay."), new Question("Cloud lo billing ela untundi?", List.of("Pay-as-you-go: vaadinanthake", "Free forever", "Okkasari pedda amount"), 0, "Current bill laaga, vaadinanthake pay chestham."))));
        add(new Topic(2, "aws", "AWS", "Cloud shop", "#f59e0b", "AWS", Status.LEARNED,
                "AWS ante Amazon vaalla cloud shop. Supermarket lo biyyam, nune, kooragayalu anni okka chota dorikinattu, AWS lo server, storage, database anni dorukuthayi.",
                "Supermarket ki velli kavalsinavi matrame bucket lo vesukuntam. AWS lo kuda kavalsina service matrame teeskuntam.",
                "CloudVora ki EC2 lo server, S3 lo images/PDFs, IAM tho evaru emi cheyyochu ani control.",
                List.of("Region", "Availability Zone", "IAM", "S3", "EC2"),
                null,
                List.of(new Question("AWS evari cloud?", List.of("Microsoft", "Amazon", "Google"), 1, "AWS = Amazon Web Services."), new Question("Files, images store cheyyadaniki AWS lo e service?", List.of("IAM", "S3", "EC2"), 1, "S3 = storage. EC2 = server, IAM = permissions."))));
        add(new Topic(3, "ec2", "EC2", "Rented computer", "#f97316", "EC2", Status.LEARNED,
                "EC2 ante AWS lo rent ki teesukune computer. Rapido bike laaga: kavalsinappudu book chesi, pani ayyaka stop chestham.",
                "Pelli ki function hall rent ki teeskuntam, konamu. EC2 kuda anthe: server konakunda rent.",
                "CloudVora app ni oka EC2 server lo run chestham. Traffic perigithe pedda instance ki maarchukovachu.",
                List.of("Instance type (t2.micro)", "AMI", "Key pair", "Security Group"),
                "ssh -i mykey.pem ec2-user@<server-ip>",
                List.of(new Question("EC2 ante?", List.of("Email service", "AWS lo rent ki teesukune computer", "Database"), 1, "EC2 = Elastic Compute Cloud, rent server."), new Question("EC2 ki login avvadaniki emi kavali?", List.of("Key pair (.pem)", "Aadhaar", "Credit card"), 0, "ssh tho .pem key vaadi login avtham."))));
        add(new Topic(4, "linux", "Linux", "Talk to servers", "#ca8a04", "Linux", Status.LEARNED,
                "Server ki mouse, screen undavu. Daanitho matladali ante commands type cheyyali. Aa language ye Linux terminal.",
                "TV ki remote laaga: button nokkithe channel maarthundi. Linux lo command type chesthe pani jaruguthundi.",
                "CloudVora server lo folders create cheyyadam, Java install cheyyadam, app start cheyyadam anni Linux commands tho.",
                List.of("Terminal", "sudo", "Permissions", "Services"),
                "ls  ·  cd  ·  mkdir app\nsudo yum install java -y\nsystemctl status jenkins",
                List.of(new Question("Folder create cheyyadaniki command?", List.of("ls", "mkdir", "rm"), 1, "mkdir = make directory."), new Question("Admin permission tho command run cheyyali ante mundu emi pedatham?", List.of("cd", "echo", "sudo"), 2, "sudo = super user do."))));
        add(new Topic(5, "git", "Git", "Save points", "#ef4444", "Git", Status.LEARNED,
                "Git ante code ki save points. Video game lo level save chesinattu, code lo prathi change ni save chestham. Tappu aithe paatha save ki vellochu.",
                "Exam notes ki roju xerox teesi pettukunte, eroju notes kavalanna dorukuthayi. Git kuda anthe.",
                "CloudVora website lo kotha button add chesi tappu ayithe, git tho ninnati version ki back.",
                List.of("Repository", "Commit", "Branch", "Merge"),
                "git init\ngit add .\ngit commit -m \"first save\"\ngit log",
                List.of(new Question("Git lo change ni save chese command?", List.of("git delete", "git open", "git commit"), 2, "git add tarvatha git commit tho save point."), new Question("Git ni simple ga emantam?", List.of("Antivirus", "Code ki save points", "Video player"), 1, "Game lo save point laaga."))));
        add(new Topic(6, "github", "GitHub", "Code online", "#334155", "GitHub", Status.LEARNED,
                "GitHub ante code kosam Google Drive. Mana Git save points ni online lo pedatham, team andaru okate code meeda pani chestharu.",
                "Family WhatsApp group lo photos share chesinattu, team GitHub lo code share chesthundi.",
                "CloudVora code GitHub lo untundi. Push cheyyagane Jenkins ki teliyali: ade CI/CD start point.",
                List.of("Clone", "Push · Pull", "Pull Request", "Webhook"),
                "git clone <repo-url>\ngit push origin main\ngit pull",
                List.of(new Question("Local code ni GitHub ki pampadaniki?", List.of("git init", "git push", "git pull"), 1, "push = online ki pampadam, pull = techukovadam."), new Question("Team lo code review kosam GitHub lo emi create chestham?", List.of("Pull Request", "Zip file", "Email"), 0, "PR tho review chesi merge chestham."))));
        add(new Topic(7, "jenkins", "Jenkins", "Build robot", "#2563eb", "Jenkins", Status.LEARNED,
                "Jenkins ante mana build robot. Code vachina prathisari automatic ga build, test, deploy chesthundi. Manam roju button nokkakkarledu.",
                "Alarm laaga: time set chesthe adhe mogutundi. Jenkins lo schedule (cron) pedithe adhe time ki build jaruguthundi.",
                "CloudVora code GitHub lo push cheyyagane Jenkins build start: Maven tho package, tarvatha server ki deploy.",
                List.of("Job", "Pipeline", "Poll SCM", "Build Periodically (cron)"),
                "H/5 * * * *   → prathi 5 nimishalaku check\n45 11 24 12 *  → Dec 24, 11:45 ki build",
                List.of(new Question("Jenkins ni simple ga emantam?", List.of("Build robot", "Database", "Text editor"), 0, "Automatic ga build, test, deploy chese robot."), new Question("'H/5 * * * *' ante emiti?", List.of("Prathi 5 gantalaku", "5 sarlu matrame", "Prathi 5 nimishalaku"), 2, "Cron lo first field minutes."))));
        add(new Topic(8, "maven", "Maven", "Pack a JAR", "#16a34a", "Maven", Status.LEARNED,
                "Maven ante code ni pack chese tool. Biryani ki recipe laaga pom.xml lo emi kavalo rasi pedatham, Maven anni techhi okka JAR/WAR packet chesthundi.",
                "Biryani parcel: biyyam, chicken, masala anni kalipi okka box. Maven kuda code + libraries kalipi okka JAR.",
                "CloudVora Java app ni Maven tho build chesthe target folder lo app.jar vasthundi. Adhe server ki pampistham.",
                List.of("pom.xml", "Dependencies", "Lifecycle", "JAR / WAR"),
                "mvn clean package\nls target/*.jar",
                List.of(new Question("Maven lo dependencies ekkada rastham?", List.of("README.md", "Dockerfile", "pom.xml"), 2, "pom.xml = Maven recipe."), new Question("'mvn clean package' tarvatha JAR ekkada vasthundi?", List.of("Desktop", "target/ folder", "src/ folder"), 1, "Build output target/ lo untundi."))));
        add(new Topic(9, "docker", "Docker", "Tiffin box for apps", "#0ea5e9", "Docker", Status.COMING,
                "Docker ante app ki tiffin box. App, Java, settings anni okka box (container) lo pedatham. Ekkada open chesina same taste.",
                "\"Naa laptop lo work avthundi, server lo avvadu\" ane problem ki Docker answer. Box lo anni unte ekkadaina run avthundi.",
                "CloudVora app ni Docker image chesthe, laptop, test server, AWS anni chotla same ga run avthundi.",
                List.of("Image", "Container", "Dockerfile", "Registry (ECR)"),
                "docker build -t cloudvora .\ndocker run -p 8080:8080 cloudvora\ndocker ps",
                List.of(new Question("Docker ni simple ga emantam?", List.of("Keyboard", "App ki tiffin box", "Server room"), 1, "App + settings anni okka container lo."), new Question("Docker image create chese command?", List.of("docker build", "docker sleep", "docker paint"), 0, "docker build -t name ."))));
        add(new Topic(10, "kubernetes", "Kubernetes", "Runs 1000s of boxes", "#4f46e5", "Kubernetes", Status.COMING,
                "Kubernetes ante vandala Docker boxes ni manage chese captain. Okati padipothe kothadi leputhundi, traffic perigithe inko boxes add chesthundi.",
                "School headmaster laaga: teacher raakapothe vere teacher ni pamputhadu, class aagadu.",
                "CloudVora ki 1 lakh users vachina, Kubernetes automatic ga pods penchi site slow avvakunda chusthundi.",
                List.of("Pod", "Deployment", "Service", "Auto-scaling"),
                "kubectl get pods\nkubectl scale deployment cloudvora --replicas=5",
                List.of(new Question("Pod crash ayithe Kubernetes emi chesthundi?", List.of("Kothadi automatic ga leputhundi", "Emi cheyyadu", "Server delete"), 0, "Self-healing."), new Question("Pods count penchadaniki command?", List.of("kubectl paint", "git push", "kubectl scale"), 2, "kubectl scale deployment ... --replicas=5"))));
        add(new Topic(11, "terraform", "Terraform", "Build cloud with code", "#7c3aed", "Terraform", Status.COMING,
                "Terraform ante cloud ki blueprint. AWS console lo 100 clicks badulu, code rasthe server, network anni create avthayi.",
                "Illu kattadaniki plan (blueprint) undali. Same plan tho inko illu kuda same ga kattochu.",
                "CloudVora ki dev, prod rendu environments same code tho create. Delete cheyyalante okka command.",
                List.of("Provider", "Resource", "State", "Plan · Apply"),
                "terraform init\nterraform plan\nterraform apply\nterraform destroy",
                List.of(new Question("Terraform ni simple ga emantam?", List.of("Photo editor", "Antivirus", "Cloud ki blueprint (code)"), 2, "Infrastructure as Code."), new Question("Changes apply cheyyadaniki mundu emi chusthamu?", List.of("terraform color", "terraform plan", "terraform sleep"), 1, "plan = emi maarutundo preview."))));
        add(new Topic(12, "ansible", "Ansible", "Set up 100 servers", "#db2777", "Ansible", Status.COMING,
                "Ansible ante okka sari cheppi 100 servers lo pani cheyinchadam. Prathi server ki login avvakkarledu.",
                "WhatsApp broadcast laaga: okka message type chesthe 100 mandiki velthundi.",
                "Kotha servers ki Java, Jenkins, Docker install cheyyadam okka playbook tho.",
                List.of("Inventory", "Playbook", "Module", "Idempotent"),
                "ansible all -m ping\nansible-playbook setup.yml",
                List.of(new Question("Ansible lo tasks list ni emantaru?", List.of("Facebook", "Playbook", "Notebook"), 1, "Playbook = YAML lo tasks."), new Question("Ansible ni simple ga emantam?", List.of("Okka sari cheppi 100 servers lo pani", "Video game", "Browser"), 0, "WhatsApp broadcast laaga."))));
        add(new Topic(13, "monitoring", "Monitoring", "Health check for apps", "#ea580c", "Prometheus", Status.COMING,
                "Monitoring ante app ki doctor checkup. CPU, memory, errors chusthu, problem vasthe mundhe alert isthundi.",
                "Bike dashboard laaga: petrol takkuva ayithe light veluguthundi. Prometheus data collect, Grafana dashboard chupisthundi.",
                "CloudVora site slow ayithe, users complain cheyyaka mundhe mana phone ki alert.",
                List.of("Prometheus", "Grafana", "Metrics", "Alerts"),
                null,
                List.of(new Question("Dashboards chupinche tool?", List.of("Grafana", "Maven", "Git"), 0, "Prometheus data collect, Grafana chupisthundi."), new Question("Monitoring main use?", List.of("Code rayadam", "Photos edit", "Problem vasthe mundhe alert"), 2, "App ki doctor checkup."))));
        add(new Topic(14, "security", "Security", "Find bugs early", "#dc2626", "Shield", Status.COMING,
                "DevSecOps ante release mundhe code lo bugs, security holes kanukkovadam. Problem chinnaga unnappude fix.",
                "Airport security check laaga: flight ekkadaniki mundhe bag scan chestharu.",
                "CloudVora pipeline lo SonarQube code check, Trivy Docker image scan. Passwords code lo kaakunda Jenkins credentials lo.",
                List.of("SonarQube", "Trivy", "Secrets", "Quality Gate"),
                "trivy image cloudvora:latest",
                List.of(new Question("Docker image lo vulnerabilities scan chese tool?", List.of("Paint", "Excel", "Trivy"), 2, "trivy image name:tag"), new Question("Passwords ekkada pettali?", List.of("README lo", "Jenkins credentials / Secrets", "Code lo direct ga"), 1, "Secrets eppudu code lo pettakudadu."))));
        add(new Topic(15, "actions", "GitHub Actions", "CI/CD in GitHub", "#334155", "Actions", Status.COMING,
                "GitHub Actions ante Jenkins laanti robot GitHub lone untundi. Separate server avasaram ledu.",
                "Phone lo built-in camera laaga: separate camera konakkarledu.",
                "CloudVora repo lo ci.yml pedithe, prathi push ki test + build automatic.",
                List.of("Workflow", "Job · Step", "Runner", "Secrets"),
                ".github/workflows/ci.yml\non: push → build → test",
                List.of(new Question("GitHub Actions workflow file ekkada untundi?", List.of("target/", ".github/workflows/", "src/main/"), 1, ".github/workflows/ci.yml"), new Question("GitHub Actions ni simple ga emantam?", List.of("GitHub lone CI/CD robot", "Video app", "Database"), 0, "Separate Jenkins server avasaram ledu."))));
        add(new Topic(16, "ai-project", "AI Project", "Day 90 final", "#a21caf", "AI", Status.COMING,
                "Final project: DevOps + AI. Pipeline fail ayithe AI log chadivi, enduku fail ayyindo, ela fix cheyyalo simple ga cheputhundi.",
                "Doctor reports chadivi problem cheppinattu, AI build log chadivi problem cheputhundi.",
                "CloudVora pipeline fail → AI reason + fix Slack ki pamputhundi. Resume lo strong project.",
                List.of("Logs", "AI analysis", "Alerts", "End-to-end pipeline"),
                null,
                List.of(new Question("Final project lo AI emi chesthundi?", List.of("Fail ayina build log chadivi reason + fix cheputhundi", "Code delete", "Server konadam"), 0, "DevOps + AI."), new Question("Day 90 project resume lo enduku strong?", List.of("Colorful ga untundi", "Pedda font", "End-to-end real pipeline + AI"), 2, "Real project = interview lo cheppadaniki story."))));
    }

    private void add(Topic t) { topics.add(t); }

    public List<Topic> all() { return Collections.unmodifiableList(topics); }

    public Optional<Topic> byId(String id) {
        return topics.stream().filter(t -> t.id().equals(id)).findFirst();
    }

    /** Search by name, tagline or key word; status can be null, "LEARNED" or "COMING". */
    public List<Topic> search(String q, String status) {
        String needle = q == null ? "" : q.trim().toLowerCase(Locale.ROOT);
        return topics.stream()
                .filter(t -> status == null || status.isBlank() || t.status().name().equalsIgnoreCase(status))
                .filter(t -> needle.isEmpty()
                        || t.name().toLowerCase(Locale.ROOT).contains(needle)
                        || t.tagline().toLowerCase(Locale.ROOT).contains(needle)
                        || t.keywords().stream().anyMatch(k -> k.toLowerCase(Locale.ROOT).contains(needle)))
                .toList();
    }

    public long count(Status s) { return topics.stream().filter(t -> t.status() == s).count(); }
}
