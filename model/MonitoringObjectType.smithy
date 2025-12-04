$version: "2"

namespace example

use alloy#simpleRestJson
use alloy#uuidFormat

@simpleRestJson
service MonitoringObjectTypeService {
    version: "1.0.0"
    operations: [
        GetMonitoringObjectTypes
    ]
}

@readonly
@http(method: "GET", uri: "/monitoring-object-types", code: 200)
operation GetMonitoringObjectTypes {
    output: GetMonitoringObjectTypesOutput
}

@length(min: 1, max: 128)
string MonitoringObjectTypeName

@uuidFormat
string MonitoringObjectTypeId

structure MonitoringObjectType {
    @required
    id: MonitoringObjectTypeId

    @required
    name: MonitoringObjectTypeName
}

list MonitoringObjectTypes {
    member: MonitoringObjectType
}

@output
structure GetMonitoringObjectTypesOutput {
    @required
    values: MonitoringObjectTypes
}
