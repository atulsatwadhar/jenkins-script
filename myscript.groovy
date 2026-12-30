pipeline {
    agent any

    stages {
         stage('Pull') {
            steps {
                https://github.com/atulsatwadhar/job_pull_repo2.git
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