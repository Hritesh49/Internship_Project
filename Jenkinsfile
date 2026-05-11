pipeline {

    agent any

    stages {

        stage('Build') {

            steps {

                bat 'mvn clean test'
            }
        }

        stage('Allure Report') {

            steps {

                allure(

                    includeProperties: false,

                    jdk: '',

                    results: [[path: 'target/allure-results']]
                )
            }
        }
    }
}