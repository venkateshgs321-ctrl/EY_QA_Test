pipeline {
    agent any

    parameters {
        choice(
            name: 'RUN_TYPE',
            choices: ['all', 'smoke', 'regression', 'custom'],
            description: 'Select execution scope (choose "custom" to run a single class or test method)'
        )
        string(
            name: 'TEST_TARGET',
            defaultValue: '',
            description: 'Used only when RUN_TYPE=custom (e.g., FundTransferTest or FundTransferTest#verifyEndToEndFundTransfer)'
        )
    }

    tools {
        // Must match the Maven name configured in Jenkins > Manage Jenkins > Tools
        maven 'Maven-3'
        jdk 'JDK-21'
    }

    stages {
        stage('Checkout Code') {
            steps {
                checkout scm
            }
        }

        stage('Run UI & API Tests') {
            steps {
                script {
                    def mvnCmd = 'mvn clean test -Dheadless=true -Dmaven.test.failure.ignore=true'

                    if (params.RUN_TYPE == 'smoke' || params.RUN_TYPE == 'regression') {
                        mvnCmd += " -Dgroups=${params.RUN_TYPE}"
                    } else if (params.RUN_TYPE == 'custom' && params.TEST_TARGET?.trim()) {
                        mvnCmd += " -Dtest=${params.TEST_TARGET.trim()} -Dsurefire.suiteXmlFiles="
                    }

                    // Runs TestNG suite in headless Chrome mode; ignores test failures so Allure still generates
                    bat "${mvnCmd}"
                }
            }
        }
    }

    post {
        always {
            // Publishes interactive Allure Report directly inside the Jenkins build page
            allure([
                includeProperties: false,
                jdk: '',
                properties: [],
                reportBuildPolicy: 'ALWAYS',
                results: [[path: 'allure-results']]
            ])
        }
    }
}
