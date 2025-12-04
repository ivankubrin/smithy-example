import cats.effect.*
import cats.implicits.*
import example.{MonitoringObjectTypeId, *}

import java.util.UUID

object MonitoringObjectTypeServiceImpl extends MonitoringObjectTypeService[IO] {
  
  val monitoringObjectType1: MonitoringObjectType = MonitoringObjectType(
    MonitoringObjectTypeId(UUID.randomUUID()),
    MonitoringObjectTypeName("test1")
  )
  
  val monitoringObjectType2: MonitoringObjectType = MonitoringObjectType(
    MonitoringObjectTypeId(UUID.randomUUID()),
    MonitoringObjectTypeName("test3")
  )
  
  def getMonitoringObjectTypes(): IO[GetMonitoringObjectTypesOutput] =
    GetMonitoringObjectTypesOutput(
      List(monitoringObjectType1, monitoringObjectType2)
    ).pure[IO]
}
