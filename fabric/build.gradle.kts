plugins {
    id("com.refinedmods.refinedarchitect.fabric")
}

repositories {
    maven {
        name = "JEI"
        url = uri("https://maven.blamejared.com/")
        content {
            includeGroup("mezz.jei")
        }
    }
    maven {
        name = "Refined Storage"
        url = uri("https://maven.creeperhost.net")
        content {
            includeGroup("com.refinedmods.refinedstorage")
        }
    }
    maven {
        name = "ModMenu"
        url = uri("https://maven.terraformersmc.com/")
    }
    maven {
        name = "Cloth Config"
        url = uri("https://maven.shedaniel.me/")
    }
}

val modVersion = providers.gradleProperty("modVersion").get()

refinedarchitect {
    modId = "universalgrid"
    version = modVersion
    fabric()
    publishing {
        maven = true
    }
}

base {
    archivesName.set("universalgrid-fabric")
}

val minecraftVersion = providers.gradleProperty("minecraftVersion").get()
val refinedstorageVersion = providers.gradleProperty("refinedstorageVersion").get()
val refinedstorageQuartzArsenalVersion = providers.gradleProperty("refinedstorageQuartzArsenalVersion").get()
val jeiVersion = providers.gradleProperty("jeiVersion").get()

val commonJava = configurations.named("commonJava")
val commonResources = configurations.named("commonResources")

dependencies {
    compileOnly(project(":common"))
    commonJava(project(path = ":common", configuration = "commonJava"))
    commonResources(project(path = ":common", configuration = "commonResources"))

    api("com.refinedmods.refinedstorage:refinedstorage-fabric:${refinedstorageVersion}")
    api("com.refinedmods.refinedstorage:refinedstorage-quartz-arsenal-fabric:${refinedstorageQuartzArsenalVersion}")
    compileOnly("mezz.jei:jei-${minecraftVersion}-common-api:${jeiVersion}")
}
