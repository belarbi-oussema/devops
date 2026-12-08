pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Deploy with docker compose') {
            steps {
                sh 'docker compose up -d --build'
                sh 'docker ps'
            }
        }

        stage('Verify') {
            steps {
                sh 'sleep 30'
                sh 'docker logs autoloc-backend --tail 50'
            }
        }
    }
}