package com.mathin.server

import org.http4s.HttpRoutes
import org.http4s.dsl.Http4sDsl
import zio.{Task, URLayer, ZEnvironment, ZLayer}
import zio.interop.catz._

case class Routes() extends Http4sDsl[Task] {

  val routes: HttpRoutes[Task] = HttpRoutes.of[Task] {
    case GET -> Root / "hello" / name =>
      Ok(s"Hello, $name.")
  }
}

object Routes {
  val layer: URLayer[Any , HttpRoutes[Task]] =
    ZLayer.fromFunction(Routes.apply _).map(env => ZEnvironment(env.get.routes))

}