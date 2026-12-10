name := "falgebra-explorations-scala"
version := "0.1"
scalaVersion := "3.9.0"

scalacOptions ++= Seq(
  "-deprecation",
  "-feature",
  "-unchecked",
  "-language:strictEquality",
  "-Wunused:all",
  "-Wvalue-discard",
  "-Wnonunit-statement",
  "-Yexplicit-nulls",
  "-Wsafe-init"
) ++ Option.when(sys.env.contains("CI"))("-Werror")

libraryDependencies ++= Seq(
  "org.scalameta" %% "munit-scalacheck" % "1.3.6" % Test
)
