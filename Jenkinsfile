
pipeline {
    agent any

    tools {
        jdk 'JDK25'
        maven 'Maven-3.10'
    }

    environment {
        DOCKER_IMAGE = 'rohansharma05/jenkins'
        DOCKER_TAG = 'latest'
    }

    stages {

        // Stage 1: Git Checkout
        stage('Git Checkout') {
            steps {
                checkout scm
            }
        }

        // Stage 2: Maven Build
        stage('Build') {
            steps {
                bat 'mvn clean package -DskipTests'
            }
        }

        // Stage 3: Maven Test
        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }

        // Stage 4: Docker Verification
        stage('Docker Verification') {
            steps {
                bat 'docker --version'
                bat 'docker info'
            }
        }

        // Stage 5: Docker Image Build
        stage('Docker Build') {
            steps {
                bat 'docker build -t %DOCKER_IMAGE%:%DOCKER_TAG% .'
            }
        }

        // Stage 6: Docker Hub Login
        stage('Docker Login') {
            steps {
                withCredentials([
                    usernamePassword(
                        credentialsId: 'dockerhub-creds',
                        usernameVariable: 'DOCKER_USER',
                        passwordVariable: 'DOCKER_PASS'
                    )
                ]) {
                    powershell '''
                        $ErrorActionPreference = "Stop"

                        $env:DOCKER_PASS |
                            docker login `
                            --username $env:DOCKER_USER `
                            --password-stdin

                        if ($LASTEXITCODE -ne 0) {
                            exit $LASTEXITCODE
                        }
                    '''
                }
            }
        }

        // Stage 7: Push Image to Docker Hub
        stage('Docker Push') {
            steps {
                bat 'docker push %DOCKER_IMAGE%:%DOCKER_TAG%'
            }
        }
    }

    post {

        // Always execute cleanup
        always {
            bat 'docker logout'
            echo 'Pipeline execution completed!'
        }

        // Successful execution
        success {
            echo 'SUCCESS: Docker image pushed to Docker Hub!'
            echo 'Image: rohansharma05/jenkins:latest'
        }

        // Failed execution
        failure {
            echo 'FAILURE: Check Jenkins Console Output.'
        }
    }
}
