def call() {
  dir('backend') {
    sh 'npm install'
    sh 'npm run build'
  }

  dir('frontend') {
    sh 'npm install'
    sh 'npm run build'
  }
}
