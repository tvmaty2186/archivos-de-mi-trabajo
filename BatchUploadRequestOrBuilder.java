package com.crazymaple.eventtracking.apm;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public interface BatchUploadRequestOrBuilder extends MessageLiteOrBuilder {
    EventEnvelope getEvents(int i2);

    int getEventsCount();

    List<EventEnvelope> getEventsList();
}
