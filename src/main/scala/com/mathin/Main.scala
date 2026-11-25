package com.mathin

import com.mathin.server.ZioHttp4sServer
import zio._

object Main extends ZIOAppDefault {

  private val startup: ZIO[Scope & ZioHttp4sServer, Throwable, Unit] =
    for {
      server <- ZIO.service[ZioHttp4sServer]
      _ <- ZIO.logInfo("ZIO App Starting")
      _ <- server.runEmberServer
      _ <- ZIO.never
    } yield ()

  override def run: ZIO[Scope, Throwable, Unit] =
    startup.provideSome[Scope](ZLayers.serviceLayers)
}