pipeline {
    agent any

    triggers {
        pollSCM('H/5 * * * *')
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                sh '''
                    rm -rf build/classes
                    mkdir -p build/classes
                    javac -d build/classes $(find src -name "*.java")
                '''
            }
        }

        stage('Test') {
            steps {
                sh 'java -cp build/classes partie1.TestsPartie1'
            }
        }
    }
}
