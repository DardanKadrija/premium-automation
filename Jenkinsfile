// Jenkins declarative pipeline — the same automation in Jenkins (the CI server
// from my CV). Configure a JDK named "JDK17" and Maven named "Maven" under
// Manage Jenkins → Tools, or remove the tools{} block if they're on PATH.
// On a Windows agent, replace the `sh` steps with `bat`.

pipeline {
    agent any

    tools {
        jdk 'JDK17'
        maven 'Maven'
    }

    options {
        timestamps()
        timeout(time: 20, unit: 'MINUTES')
    }

    triggers {
        // Poll SCM, or wire a webhook. Also run health checks nightly.
        cron('H 2 * * *')
    }

    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Compile') {
            steps { sh 'mvn -B -ntp clean test-compile' }
        }
        stage('UI + API tests') {
            steps { sh 'mvn -B -ntp test -Dheadless=true' }
        }
    }

    post {
        always {
            junit testResults: 'target/surefire-reports/*.xml', allowEmptyResults: true
            archiveArtifacts artifacts: 'target/surefire-reports/**', allowEmptyArchive: true
        }
    }
}
