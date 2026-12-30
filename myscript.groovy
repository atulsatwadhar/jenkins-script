pipeline {
    agent any

    stages {
         stage('Pull') {
            steps {
                git branch: 'main', url: 'https://github.com/atulsatwadhar/jenkins-script.git'
            }
         }
        stage('Build') {
            steps {
                echo 'Building..'
            }
        }
        stage('Test') {
            steps {
                echo 'Testing..'
            }
        }
        stage('Deploy') {
            steps {
                echo 'Deploying....'
            }
        }
    }
}