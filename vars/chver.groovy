def call() {
    dir("backend") {
        env.BACKEND_VERSION = sh(
            script: "node -p \"require('./package.json').version\"",
            returnStdout: true
        ).trim()
    }

    dir("frontend") {
        env.FRONTEND_VERSION = sh(
            script: "node -p \"require('./package.json').version\"",
            returnStdout: true
        ).trim()
    }

    env.GIT_SHA = sh(
        script: "git rev-parse --short HEAD",
        returnStdout: true
    ).trim()
}