
pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                echo 'Starting ParcelFlow CI pipeline'
                checkout scm
            }
        }

        stage('Build Information') {
            steps {
                echo 'Source code successfully checked out'
                sh 'pwd'
                sh 'ls -la'
            }
        }
    }
}
