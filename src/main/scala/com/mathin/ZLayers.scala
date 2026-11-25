package com.mathin

import com.mathin.server.{Routes, ZioHttp4sServer}
import zio.ZLayer

object ZLayers {
  val serviceLayers: ZLayer[Any, Throwable, ZioHttp4sServer] =
    ZLayer.make[ZioHttp4sServer](
      Routes.layer,
      ZioHttp4sServer.layer
    )
}
