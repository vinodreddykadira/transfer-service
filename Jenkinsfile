pipeline {
    agent any
    stages {
            stage('Debug') {
                steps {
                    sh 'git log -1 --oneline'
                    sh 'grep -n "Disabled" src/test/java/com/vinod/transferservice/TransferserviceApplicationTests.java || echo "Disabled NOT found"'
                    sh 'ls src/test/java/com/vinod/transferservice'
                }
            }
        stage('Build and test') {
            steps {
                sh 'chmod +x mvnw'
                sh './mvnw -B clean test'          // blank 1: the Maven phase that compiles AND runs the unit tests
            }
        }
        stage('Package') {
            steps {
                sh './mvnw -B package -DskipTests'    // blank 2: the Maven phase that builds the JAR
            }
        }
        stage('Archive') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }
    }
    post {
        always {
            junit 'target/surefire-reports/*.xml'
        }
    }
}