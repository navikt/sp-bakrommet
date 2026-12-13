plugins {
    id("no.nav.sykepenger.gradle-plugins.kotlin")
    `java-test-fixtures`
}

dependencies {
    implementation(libs.sykepenger.okonomi)

    testFixturesApi(kotlin("test"))
}
