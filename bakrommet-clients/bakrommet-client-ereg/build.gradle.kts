plugins {
    id("no.nav.sykepenger.gradle-plugins.kotlin")
    `java-test-fixtures`
}

dependencies {
    api(project(":bakrommet-clients:bakrommet-client-common"))

    testFixturesImplementation(project(":bakrommet-clients:bakrommet-client-common"))
    testFixturesImplementation(libs.datafaker)
    testFixturesImplementation(testFixtures(project(":bakrommet-clients:bakrommet-client-common")))
}
