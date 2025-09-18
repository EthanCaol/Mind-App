plugins {
	java
	id("org.springframework.boot") version "3.5.5"
	id("io.spring.dependency-management") version "1.1.7"
}

group = "com.backend"


java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(21)
	}
}

configurations {
	compileOnly {
		extendsFrom(configurations.annotationProcessor.get())
	}
}

repositories {
	// 阿里云镜像
    maven("https://maven.aliyun.com/repository/public")
	mavenCentral()
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-security")
    implementation("org.springframework.boot:spring-boot-starter-validation")

    // JWT
    implementation("io.jsonwebtoken:jjwt-api:0.12.6")
    runtimeOnly("io.jsonwebtoken:jjwt-impl:0.12.6")
    runtimeOnly("io.jsonwebtoken:jjwt-jackson:0.12.6")

	// Lombok
	annotationProcessor("org.projectlombok:lombok")
	compileOnly("org.projectlombok:lombok")

	// MySQL
    runtimeOnly("com.mysql:mysql-connector-j")

	// MongoDB
    implementation("org.springframework.boot:spring-boot-starter-data-mongodb")

	// Redis
    implementation("org.springframework.boot:spring-boot-starter-data-redis")

	// Mail
    implementation("org.springframework.boot:spring-boot-starter-mail")

	// RabbitMQ
    implementation("org.springframework.boot:spring-boot-starter-amqp")

	// WebSocket
    implementation("org.springframework.boot:spring-boot-starter-websocket")
}

