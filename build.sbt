val scala3Version = "3.10.1"
val http4sVersion = "0.23.39"
val circeVersion = "0.14.17"
val doobieVersion = "1.0.0-RC14"

lazy val root = project
  .in(file(""))
  .enablePlugins(JavaAppPackaging)
//  .Compile / mainClass := Some("com.mathin.Main")
  .settings(
    name := "recipes",
    version := "0.1.0-SNAPSHOT",

    scalaVersion := scala3Version,

    libraryDependencies ++= Seq(

      "org.typelevel" %% "doobie-core" % doobieVersion,
      "org.typelevel" %% "doobie-postgres" % doobieVersion,
      //      "org.typelevel" %% "doobie-postgres-circe" % doobieVersion,
      //      "org.typelevel" %% "doobie-specs2"   % doobieVersion,

      "io.circe" %% "circe-core" % circeVersion,
      "io.circe" %% "circe-generic" % circeVersion,
      //      "io.circe" %% "circe-generic-extras" % "0.14.4",
      "io.circe" %% "circe-literal" % circeVersion,
      "io.circe" %% "circe-parser" % circeVersion,

      "org.http4s" %% "http4s-ember-client" % http4sVersion,
      "org.http4s" %% "http4s-ember-server" % http4sVersion,
      "org.http4s" %% "http4s-dsl" % http4sVersion,

      "dev.zio" % "zio_3" % "2.1.27",
      "dev.zio" %% "zio-interop-cats" % "23.1.0.15",

      // Test dependencies
      "org.mockito" %% "mockito-scala-scalatest" % "2.2.4",
      "org.scalactic" %% "scalactic" % "3.2.20",
      "org.scalatest" %% "scalatest" % "3.2.20" % "test"
    )
  )


