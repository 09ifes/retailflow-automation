pipeline {
    agent any

    options {
        timestamps()
        timeout(time: 30, unit: 'MINUTES')
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    tools {
        jdk 'java-21'
        maven 'Maven-3.8.1'
    }

    environment {
        MAVEN_OPTS = '-Xmx512m'
        REPORTS_DIR = '/var/lib/jenkins/serenity-reports'
        REPORT_BASE_URL = 'https://samueljenkins.servemp3.com/serenity-reports'
        REPORTS_TO_KEEP = '10'
    }

    parameters {
        string(name: 'CUCUMBER_TAGS', defaultValue: '', description: 'Cucumber tag expression, for example @smoke, @REQ-004 or @BRV-003 or @CUJ-002. Leave empty to run every scenario.')
        choice(name: 'BROWSER', choices: ['chrome', 'firefox'], description: 'Browser to run the tests in')
    }

    stages {
        stage('Tests') {
            steps {
                catchError(buildResult: 'UNSTABLE', stageResult: 'FAILURE') {
                    script {
                        String tags = params.CUCUMBER_TAGS?.trim() ? "-Dcucumber.filter.tags=\"${params.CUCUMBER_TAGS.trim()}\"" : ''
                        runMaven("clean verify -Denvironment=ci -Dwebdriver.driver=${params.BROWSER} ${tags}")
                    }
                }
            }
        }

        stage('Publish Serenity Report') {
            when {
                expression { isUnix() && fileExists('target/site/serenity/index.html') }
            }
            steps {
                sh '''
                    mkdir -p "$REPORTS_DIR/$JOB_BASE_NAME/$BUILD_NUMBER"
                    cp -r target/site/serenity/. "$REPORTS_DIR/$JOB_BASE_NAME/$BUILD_NUMBER/"
                    cd "$REPORTS_DIR/$JOB_BASE_NAME"
                    ls -1dt */ | tail -n +$((REPORTS_TO_KEEP + 1)) | xargs -r rm -rf
                '''
                script {
                    String url = "${env.REPORT_BASE_URL}/${env.JOB_BASE_NAME}/${env.BUILD_NUMBER}/index.html"
                    echo "Serenity report available at: ${url}"
                    currentBuild.description = "Serenity Report: ${url}"
                }
            }
        }
    }

    post {
        always {
            junit testResults: 'target/failsafe-reports/*.xml', allowEmptyResults: true
            archiveArtifacts artifacts: 'target/site/serenity/**', allowEmptyArchive: true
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
