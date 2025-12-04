import cats.effect.*
import cats.implicits.*
import com.comcast.ip4s.*
import example.MonitoringObjectTypeService
import org.http4s.*
import org.http4s.ember.server.*
import org.http4s.implicits.*
import smithy4s.http4s.SimpleRestJsonBuilder
import smithy4s.http4s.swagger.docs

object Application extends IOApp.Simple {
  def run: IO[Unit] =
    SimpleRestJsonBuilder
      .routes(MonitoringObjectTypeServiceImpl)
      .resource
      .map(_ <+> docs[IO](MonitoringObjectTypeService))
      .flatMap { routes =>
        EmberServerBuilder
          .default[IO]
          .withPort(port"8080")
          .withHost(host"localhost")
          .withHttpApp(routes.orNotFound)
          .build
      }
      .use(_ => IO.never)
}
