package com.crazymaple.eventtracking.apm;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public interface BatchUploadResponseOrBuilder extends MessageLiteOrBuilder {
    int getAcceptedCount();

    int getRejectedCount();

    EventResult getResults(int i2);

    int getResultsCount();

    List<EventResult> getResultsList();

    int getValidatedCount();
}
