package com.mathin

import cats.effect.*
import com.comcast.ip4s.*
import org.http4s.HttpRoutes
import org.http4s.dsl.io.*
import org.http4s.implicits.*
import org.http4s.ember.server.*
import zio.interop.catz.*
import cats.implicits._
import zio._
import cats.effect._
import com.comcast.ip4s._
import org.http4s._
import org.http4s.dsl.Http4sDsl
import org.http4s.ember.server.EmberServerBuilder
import org.http4s.implicits._
import zio.Task
import zio.interop.catz._

object Main extends ZIOAppDefault {

  private val dsl = Http4sDsl[Task]

  import dsl._

  private val routes = HttpRoutes.of[Task] {
    case GET -> Root / "hello" / name =>
      Ok(s"Hello, $name.")
  }

  override def run: ZIO[Any, Throwable, Unit] = {
    ZIO.scoped {
      EmberServerBuilder
        .default[Task]
        .withHost(ipv4"0.0.0.0")
        .withPort(port"8080")
        .withHttpApp(routes.orNotFound)
        .build
        .toScopedZIO // Converts Cats Effect Resource[Task, Server] to ZIO[Scope, Throwable, Server]
        .flatMap { server =>
          Console.printLine(s"Server started at ${server.baseUri}") *> ZIO.never
        }
    }
  }
}