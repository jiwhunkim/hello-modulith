plugins {
	id("buildlogic.spring-boot-conventions")
//    id("buildlogic.spring-modulith-conventions")
}



dependencies {
    intTestImplementation("org.testcontainers:testcontainers-bom:2.0.3")
    intTestImplementation("org.testcontainers:testcontainers-junit-jupiter")
}
