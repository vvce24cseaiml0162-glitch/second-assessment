pipeline {
    agent any
    environment {
        IMAGE_NAME = "YOUR_ACTUAL_USERNAME/second-assessment"
    }
    stages {
        stage('Git Checkout') {
            steps { checkout scm }
        }
        stage('Compile and Test') {
            steps {
                bat 'javac src/calc.java src/calctest.java'
                bat 'java -cp src calctest'
            }
        }
        stage('Build Docker Image') {
            steps {
                bat 'docker build -t %%IMAGE_NAME%%:latest .'
            }
        }
        stage('Push to Docker Hub') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-creds', usernameVariable: 'USER', passwordVariable: 'PASS')]) {
                    bat 'docker login -u %%USER%% -p %%PASS%%'
                    bat 'docker push %%IMAGE_NAME%%:latest'
                    bat 'docker logout'
                }
            }
        }
    }
}
