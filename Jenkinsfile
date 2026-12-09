pipeline {
    agent { label 'linux-docker' }

    tools {
        maven 'Maven 3'
    }

    options {
        skipDefaultCheckout()
        disableConcurrentBuilds()
        timeout(time: 25, unit: 'MINUTES')
    }

    parameters {
        booleanParam(name: 'RUN_SONAR', defaultValue: false, description: 'Chạy phân tích SonarQube đã cấu hình.')
    }

    environment {
        NEXUS_URL = 'http://127.0.0.1:8081/repository/maven-snapshots/'
        SONAR_HOST_URL = 'http://127.0.0.1:9000'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Build') {
            steps {
                sh 'mvn -B -ntp -f sample-java-app/pom.xml clean compile'
            }
        }
        stage('Test') {
            steps {
                sh 'mvn -B -ntp -f sample-java-app/pom.xml test'
            }
            post {
                always {
                    junit 'sample-java-app/target/surefire-reports/*.xml'
                }
            }
        }
        stage('SonarQube') {
            when {
                expression { return params.RUN_SONAR }
            }
            steps {
                withCredentials([string(credentialsId: 'lab07-sonar', variable: 'SONAR_TOKEN')]) {
                    sh 'mvn -B -ntp -f sample-java-app/pom.xml sonar:sonar -Dsonar.projectKey=devops-lab07'
                }
            }
        }
        stage('Package and archive') {
            steps {
                sh 'mvn -B -ntp -f sample-java-app/pom.xml package -DskipTests'
                archiveArtifacts artifacts: 'sample-java-app/target/*.jar', fingerprint: true
            }
        }
        stage('Publish to Nexus') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'lab07-nexus', usernameVariable: 'NEXUS_USERNAME', passwordVariable: 'NEXUS_PASSWORD')]) {
                    sh '''
                        mvn -B -ntp -s sample-java-app/nexus-settings.xml \\
                            org.apache.maven.plugins:maven-deploy-plugin:3.1.3:deploy-file \\
                            -DpomFile=sample-java-app/pom.xml \\
                            -Dfile=sample-java-app/target/ci-demo-1.0.0-SNAPSHOT.jar \\
                            -DrepositoryId=lab07-nexus \\
                            -Durl="$NEXUS_URL"
                    '''
                }
            }
        }
    }
}
