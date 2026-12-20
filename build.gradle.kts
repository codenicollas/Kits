plugins {
    java
    
    id("com.gradleup.shadow") version "9.6.1"
}

group = "com.codenicollas.kits"
version = "1.1.4"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}

repositories {
    mavenCentral()
    
    maven {
        name = "spigot"
        url = uri("https://hub.spigotmc.org/nexus/content/groups/public/")
    }   
}

dependencies {
    compileOnly("org.spigotmc:spigot-api:26.4.1-R0.1-SNAPSHOT")

    implementation("com.zaxxer:HikariCP:7.1.0")
    implementation("org.mariadb.jdbc:mariadb-java-client:3.5.11")
}

tasks {
    build {
        dependsOn(shadowJar)
    }

    processResources {
        filesMatching("plugin.yml") {
            expand("version" to version)
        }
    }

    shadowJar {
        archiveBaseName.set("Kits")
        archiveClassifier.set("")

        val libsPackage = "${project.group}.libs"

        relocate("com.zaxxer.hikari", "$libsPackage.hikari")
        relocate("org.mariadb.jdbc", "$libsPackage.mariadb")
        
        relocate("org.slf4j", "$libsPackage.slf4j")
    }

    withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
        options.release.set(11)
    }
}