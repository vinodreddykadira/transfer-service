pipeline {
    agent any
    stages {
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