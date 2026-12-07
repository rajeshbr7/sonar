pipeline {
    agent any
    tools {
        maven 'Maven3' // Must match the name configured in Manage Jenkins > Tools
    }

    environment {
        DOCKER_IMAGE = 'rajesh1907/jenkins-java-app'
        DOCKER_CREDENTIALS = 'dockerhub-credentials'
        DOCKER_EXE = '"C:\\Users\\Student-A\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe"'
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/rajeshbr7/sonar.git'
            }
        }

        stage('Build Application') {
            steps {
                bat 'mvn clean package'
            }
        }

        stage('Build Docker Image') {
            steps {
                bat "${DOCKER_EXE} build -t ${DOCKER_IMAGE}:${BUILD_NUMBER} -t ${DOCKER_IMAGE}:latest ."
            }
        }

        stage('Push Docker Image') {
            steps {
                withCredentials([usernamePassword(credentialsId: "${DOCKER_CREDENTIALS}", usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
                    bat "${DOCKER_EXE} login -u %DOCKER_USER% -p %DOCKER_PASS%"
                    bat "${DOCKER_EXE} push ${DOCKER_IMAGE}:${BUILD_NUMBER}"
                    bat "${DOCKER_EXE} push ${DOCKER_IMAGE}:latest"
                }
            }
        }
    }

    post {
        success {
            echo 'Docker image successfully pushed to Docker Hub!'
        }

        failure {
            echo 'Pipeline execution failed!'
        }
    }
}
