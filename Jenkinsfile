pipeline {
    agent any

    tools {
        maven 'Maven'   // Make sure Maven is installed in Jenkins (Manage Jenkins → Global Tool Configuration)
        jdk 'Java17'    // Or the JDK version you installed
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/PadmaNandavarapu/Banking.git'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean install'
            }
        }

        stage('Run Tests') {
            steps {
                sh 'mvn test'
            }
        }
    }

    post {
        always {
            junit 'target/surefire-reports/*.xml'
        }
    }
}
