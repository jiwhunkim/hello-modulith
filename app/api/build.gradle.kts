plugins {
	id("buildlogic.spring-boot-conventions")
	id("buildlogic.spring-modulith-conventions")
}

dependencies {
	implementation("org.springframework.boot:spring-boot-starter-web")
	implementation("com.fasterxml.jackson.module:jackson-module-kotlin")

	implementation("com.helloworld:mysql")
    implementation("com.helloworld:application")

//    implementation("org.springframework.modulith:spring-modulith-events-kafka")
//    implementation("org.springframework.kafka:spring-kafka")
//    testImplementation("org.springframework.kafka:spring-kafka-test")
//    testImplementation("org.testcontainers:mysql")
}
