pipeline {
    agent any

    tools {
        
        maven 'maven-3.9.7'
        jdk 'JDK17'
    }

    options {
        timestamps()              // Muestra hora en cada línea del log
        disableConcurrentBuilds() // Evita ejecuciones en paralelo del mismo job
    }

    
    
    triggers {
        cron('H 2 * * *')
    }

    stages {
        stage('Checkout código') {
            steps {
                // Clona el repo desde GitHub
                git branch: 'main',
                    url: 'https://github.com/rodrigo220979/CtaCorriente.git'
            }
        }

        stage('Compilar y ejecutar pruebas') {
            steps {
                
                bat 'mvn -B clean test'
            }
        }

        stage('Publicar reportes JUnit') {
            steps {
                
                junit 'target/surefire-reports/*.xml'
            }
        }
    }

    post {
        success {
            echo '✅ Pipeline ejecutada correctamente. Build y pruebas OK.'
        }
        unstable {
            echo '⚠️ Pipeline inestable: revisar pruebas omitidas o warnings.'
        }
        failure {
            echo '❌ Falló la pipeline. Revisar detalles en la consola de Jenkins.'
        }
        always {
            echo 'Pipeline finalizada (bloque post siempre se ejecuta).'
        }
    }
}
