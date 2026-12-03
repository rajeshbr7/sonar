pipeline {
agent any
tools {
jdk &#39;JDK 25&#39;
maven &#39;Maven-3.10&#39;
}
stages {
stage(&#39;SCM Synchronization&#39;) {
steps {
echo &#39;Fetching source code from GitHub&#39;
checkout scm
}
}
stage(&#39;Static Verification&#39;) {
steps {
echo &#39;Validating Maven project&#39;
bat &#39;mvn validate&#39;
}
}
stage(&#39;Compilation &amp; Automated Testing&#39;) {
steps {
echo &#39;Compiling and executing JUnit tests&#39;
bat &#39;mvn clean package&#39;
}
post {
always {
junit &#39;**/target/surefire-reports/*.xml&#39;
}
}
}
stage(&#39;SonarQube Analysis&#39;) {

DEVOPS LABORATORY | EXPERIMENT 9

Experiment 9 – SonarQube Static Code Analysis

steps {
echo &#39;Starting SonarQube analysis&#39;
withSonarQubeEnv(&#39;SonarQube-Local&#39;) {
bat &#39;mvn sonar:sonar&#39;
}
}
}
}
post {
success {
echo &#39;Build and SonarQube analysis completed!&#39;
}
failure {
echo &#39;Pipeline failed. Check Console Output.&#39;
}
}
}
