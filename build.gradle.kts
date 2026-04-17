plugins {
	java
	id("org.springframework.boot") version "4.0.5"
}

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(25)
	}
}

allprojects {
	group = "com.sns"
	version = "0.0.1-SNAPSHOT"

	repositories {
		mavenCentral()
	}
}

subprojects {
	apply {
		plugin("java")
		plugin("org.springframework.boot")
		plugin("io.spring.dependency-management")
		plugin("java-library")
	}

	java {
		toolchain {
			languageVersion = JavaLanguageVersion.of(25)
		}
	}

	dependencies {
		testImplementation(platform("org.junit:junit-bom:5.10.0"))
		testImplementation("org.junit.jupiter:junit-jupiter")
		testRuntimeOnly("org.junit.platform:junit-platform-launcher")
	}

	tasks.test {
		useJUnitPlatform()
	}
}