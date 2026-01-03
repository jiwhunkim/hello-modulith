plugins {
	id("buildlogic.spring-boot-conventions")
	id("buildlogic.spring-modulith-conventions")
}



dependencies {
	implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-flyway")

    implementation("org.springframework.modulith:spring-modulith-starter-jpa")

	runtimeOnly("com.mysql:mysql-connector-j")
	runtimeOnly("com.h2database:h2")

    testImplementation("org.springframework.boot:spring-boot-starter-flyway-test")

    intTestImplementation("org.testcontainers:testcontainers-bom:2.0.3")
    intTestImplementation("org.testcontainers:testcontainers-junit-jupiter")
    intTestImplementation("org.testcontainers:testcontainers-mysql")

	implementation("org.flywaydb:flyway-core")
	implementation("org.flywaydb:flyway-mysql")

    implementation("com.helloworld:domain")
    implementation("com.helloworld:application")
}
