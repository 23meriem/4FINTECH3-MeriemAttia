pipeline {
  agent any
  stages {
    stage('Checkout') {
      steps { checkout scm }
    }
    stage('Maven Clean') {
      steps { dir('backend') { sh './mvnw clean' } }
    }
    stage('Maven Compile') {
      steps { dir('backend') { sh './mvnw compile' } }
    }
    stage('Tests JUnit') {
      steps { dir('backend') { sh './mvnw test' } }
      post { always { junit 'backend/target/surefire-reports/*.xml' } }
    }
    stage('SonarQube') {
      steps {
        dir('backend') {
          withSonarQubeEnv('sonarqube') {
            sh './mvnw org.sonarsource.scanner.maven:sonar-maven-plugin:3.11.0.3922:sonar -Dsonar.projectKey=4FINTECH3-MeriemAttia'
          }
        }
      }
    }
    stage('Maven Package') {
      steps { dir('backend') { sh './mvnw package -DskipTests' } }
      post { success { archiveArtifacts 'backend/target/*.jar' } }
    }
  }
}
