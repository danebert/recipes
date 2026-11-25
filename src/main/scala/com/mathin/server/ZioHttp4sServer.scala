package com.mathin.server

import com.comcast.ip4s.*
import org.http4s.HttpRoutes
import org.http4s.ember.server.EmberServerBuilder
import org.http4s.server.Server
import zio.interop.catz.*
import zio.{Task, *}

case class ZioHttp4sServer(routes: HttpRoutes[Task]) {

  private val server = EmberServerBuilder
    .default[Task]
    .withHost(ipv4"0.0.0.0")
    .withPort(port"8080")
    .withHttpApp(routes.orNotFound)
    .build

  def runEmberServer: ZIO[Scope, Throwable, Server] =
    server.toScopedZIO // Converts Cats Effect Resource[Task, Server] to ZIO[Scope, Throwable, Server]
}

object ZioHttp4sServer {
  val layer: URLayer[HttpRoutes[Task], ZioHttp4sServer] =
    ZLayer.fromFunction(ZioHttp4sServer.apply)
}

