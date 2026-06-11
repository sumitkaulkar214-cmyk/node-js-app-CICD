pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/iamtruptimane/ChatBot-Deployment.git'
            }
        }

        stage('Build') {
            steps {
                echo 'Building your application...'
                // Add your build commands here (e.g., sh 'npm run build' or sh './mvnw clean package')
            }
        }

        stage('Test') {
            steps {
                echo 'Running tests...'
                // Add your testing commands here (e.g., sh 'npm test')
            }
        }
    }
}