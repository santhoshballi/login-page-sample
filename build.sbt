name := "play-scala3-sample"

version := "1.0"

scalaVersion := "3.3.1"

lazy val root = (project in file("."))
  .enablePlugins(PlayScala)
  .settings(

    libraryDependencies ++= Seq(
      "org.playframework" %% "play-guice" % "3.0.1",
      "org.playframework" %% "play-json" % "3.0.1",
      "org.playframework" %% "play-slick" % "6.1.0",
      "org.playframework" %% "play-slick-evolutions" % "6.1.1",
      "com.typesafe.slick" %% "slick" % "3.5.0",
      "com.typesafe.slick" %% "slick-hikaricp" % "3.5.0",
      "org.mariadb.jdbc" % "mariadb-java-client" % "3.3.3",
      "com.github.jwt-scala" %% "jwt-play-json" % "9.4.5",
      "org.mindrot" % "jbcrypt" % "0.4",
      "org.scalatestplus.play" %% "scalatestplus-play" % "6.0.0" % Test
    ),


    scalacOptions := {
      val default = scalacOptions.value.toSet
      val custom = Set("-feature", "-deprecation", "-Xfatal-warnings")
      (default ++ custom).toSeq
    }
  )
