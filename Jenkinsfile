pipeline {
    agent any
    tools {
        maven 'Maven3' // Must match the name you configured in Manage Jenkins > Tools
    }

    environment {
        DOCKER_IMAGE = 'rajesh1907/jenkins-java-app'
        DOCKER_CREDENTIALS = 'dockerhub-credentials'
    }

    stages {
        stage('Build Docker Image') {
    steps {
        bat "\"C:\\Program Files\\Docker\\Docker\\resources\\bin\\docker.exe\" build -t rajesh1907/jenkins-java-app:${env.BUILD_NUMBER} ."
    }
}

stage('Push Docker Image') {
    steps {
        withCredentials([usernamePassword(credentialsId: 'dockerhub-creds', usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
            bat '"C:\\Program Files\\Docker\\Docker\\resources\\bin\\docker.exe" login -u %DOCKER_USER% -p %DOCKER_PASS%'
            bat "\"C:\\Program Files\\Docker\\Docker\\resources\\bin\\docker.exe\" push rajesh1907/jenkins-java-app:${env.BUILD_NUMBER}"
        }
    }
}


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
                script {
                    docker.build("${DOCKER_IMAGE}:${BUILD_NUMBER}")
                }
            }
        }

        stage('Push Docker Image') {
            steps {
                script {
                    docker.withRegistry(
                        'https://index.docker.io/v1/',
                        DOCKER_CREDENTIALS
                    ) {
                        docker.image(
                            "${DOCKER_IMAGE}:${BUILD_NUMBER}"
                        ).push()

                        docker.image(
                            "${DOCKER_IMAGE}:${BUILD_NUMBER}"
                        ).push('latest')
                    }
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
