// CloudVora (pure Java) pipeline: GitHub -> Maven build + test -> WAR -> Tomcat
// Needs: "Deploy to container" plugin, Maven tool "Maven3", JDK tool "JDK21",
//        Jenkins credential (Username with password) with ID "tomcat-creds".
pipeline {
    agent any

    tools {
        maven 'Maven3'
        jdk   'JDK21'
    }

    environment {
        TOMCAT_URL = 'http://<tomcat-server-ip>:8080'   // change this
    }

    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Check repo structure') {
            steps {
                // Fails early with a clear message if pom.xml or src/main/java is missing in GitHub
                sh '''
                  test -f pom.xml || { echo "pom.xml missing in repo root"; exit 1; }
                  test -d src/main/java || { echo "src/main/java missing - push the src folder"; exit 1; }
                '''
            }
        }
        stage('Build & Test') {
            steps { sh 'mvn -B clean install' }
            post {
                always { junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml' }
            }
        }
        stage('Archive WAR') {
            steps { archiveArtifacts artifacts: 'target/cloudvora.war', fingerprint: true }
        }
        stage('Deploy to Tomcat') {
            steps {
                deploy adapters: [tomcat9(credentialsId: 'tomcat-creds', url: "${TOMCAT_URL}")],
                       contextPath: 'cloudvora',
                       war: 'target/*.war'
            }
        }
        stage('Smoke Test') {
            steps {
                sh '''
                  for i in $(seq 1 15); do
                    curl -fs "$TOMCAT_URL/cloudvora/health.jsp" && exit 0
                    sleep 3
                  done
                  echo "App did not come up on Tomcat"; exit 1
                '''
            }
        }
    }
}
