pipeline {
    agent any

    options {
        timestamps()
        timeout(time: 30, unit: 'MINUTES')
        buildDiscarder(logRotator(numToKeepStr: '20'))
    }

    tools {
        jdk 'jdk-21'
        maven 'maven-3.9'
    }

    parameters {
        string(name: 'CUCUMBER_TAGS', defaultValue: '', description: 'Cucumber tag expression, for example @smoke, @REQ-004 or @BRV-003 or @CUJ-002. Leave empty to run every scenario.')
        choice(name: 'BROWSER', choices: ['chrome', 'firefox'], description: 'Browser to run the tests in')
    }

    stages {
        stage('Tests') {
            steps {
                script {
                    String tags = params.CUCUMBER_TAGS?.trim() ? "-Dcucumber.filter.tags=\"${params.CUCUMBER_TAGS.trim()}\"" : ''
                    runMaven("clean verify -Denvironment=ci -Dwebdriver.driver=${params.BROWSER} ${tags}")
                }
            }
        }
    }

    post {
        always {
            junit testResults: 'target/failsafe-reports/*.xml', allowEmptyResults: true
            archiveArtifacts artifacts: 'target/site/serenity/**', allowEmptyArchive: true
            publishHTML(target: [
                reportName: 'Serenity Report',
                reportDir: 'target/site/serenity',
                reportFiles: 'index.html',
                keepAll: true,
                alwaysLinkToLastBuild: true,
                allowMissing: true
            ])
        }
    }
}

def runMaven(String arguments) {
    if (isUnix()) {
        sh "mvn -B ${arguments}"
    } else {
        bat "mvn -B ${arguments}"
    }
}
