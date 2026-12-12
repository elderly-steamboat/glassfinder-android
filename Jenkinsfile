// PR gate for GlassFinder Android: unit tests, lint and a debug build on every
// pull request. Multibranch job glassfinder-android reads this file.
pipeline {
    // Any agent labelled android (android-agent today), not a node name, so a
    // second machine with the same label can take PR builds too.
    agent { label 'android' }

    options {
        timestamps()
        timeout(time: 30, unit: 'MINUTES')
        buildDiscarder(logRotator(numToKeepStr: '20'))
        // A new push to a PR aborts that PR's running or queued build
        disableConcurrentBuilds(abortPrevious: true)
    }

    environment {
        // AGP 9 needs JDK 17 or later; the Mac's default java is 11.
        // Homebrew's JDK 21, the same one Jenkins itself runs on.
        JAVA_HOME    = '/opt/homebrew/opt/openjdk@21/libexec/openjdk.jdk/Contents/Home'
        ANDROID_HOME = "${env.HOME}/Library/Android/sdk"
        // ~/.gradle is shared by all jobs: downloaded dependencies and the
        // Gradle build cache (org.gradle.caching=true) survive between builds.
        // Gradle locks it, so parallel builds can share it.
        GRADLE_OPTS  = '-Dorg.gradle.daemon=false'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Tool versions') {
            steps {
                sh '''
                    "$JAVA_HOME/bin/java" -version
                    ./gradlew --version
                '''
            }
        }

        stage('Test and lint') {
            steps {
                sh './gradlew testDebugUnitTest lintDebug assembleDebug'
            }
        }
    }

    post {
        always {
            junit testResults: 'app/build/test-results/**/*.xml', allowEmptyResults: true
            archiveArtifacts artifacts: 'app/build/reports/lint-results-debug.html', allowEmptyArchive: true
        }
    }
}
