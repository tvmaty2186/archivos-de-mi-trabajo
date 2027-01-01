package io.adjoe.logging.backend.dto;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.j2b;
import io.adjoe.foundation.AbstractC3009b;
import io.adjoe.joshi.Joshi;
import io.adjoe.joshi.JsonAdapter;
import io.adjoe.joshi.JsonReader;
import io.adjoe.joshi.JsonWriter;
import io.adjoe.joshi.internal.Util;
import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/adjoe/logging/backend/dto/BatchSDKLogsRequestJsonAdapter;", "Lio/adjoe/joshi/JsonAdapter;", "Lio/adjoe/logging/backend/dto/BatchSDKLogsRequest;", "Lio/adjoe/joshi/Joshi;", "joshi", "<init>", "(Lio/adjoe/joshi/Joshi;)V", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BatchSDKLogsRequestJsonAdapter extends JsonAdapter<BatchSDKLogsRequest> {
    public final JsonReader.Options a;
    public final JsonAdapter b;
    public final JsonAdapter c;

    public BatchSDKLogsRequestJsonAdapter(@NotNull Joshi joshi) {
        joshi.getClass();
        this.a = JsonReader.Options.INSTANCE.of("Metadata", "Logs");
        this.b = joshi.adapter(SDKMetaDataRequest.class, TtmlNode.TAG_METADATA);
        this.c = joshi.adapter(SDKLogRequest.class, "logs");
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final BatchSDKLogsRequest fromJson(JsonReader jsonReader) throws IOException {
        jsonReader.getClass();
        jsonReader.beginObject();
        SDKMetaDataRequest sDKMetaDataRequest = null;
        SDKLogRequest sDKLogRequest = null;
        while (jsonReader.hasNext()) {
            int iSelectName = jsonReader.selectName(this.a);
            if (iSelectName == -1) {
                jsonReader.skipName();
                jsonReader.skipValue();
            } else if (iSelectName == 0) {
                sDKMetaDataRequest = (SDKMetaDataRequest) this.b.fromJson(jsonReader);
                if (sDKMetaDataRequest == null) {
                    throw Util.unexpectedNull(TtmlNode.TAG_METADATA, "Metadata", jsonReader);
                }
            } else if (iSelectName == 1 && (sDKLogRequest = (SDKLogRequest) this.c.fromJson(jsonReader)) == null) {
                throw Util.unexpectedNull("logs", "Logs", jsonReader);
            }
        }
        jsonReader.endObject();
        if (sDKMetaDataRequest == null) {
            throw Util.missingProperty(TtmlNode.TAG_METADATA, "Metadata", jsonReader);
        }
        if (sDKLogRequest != null) {
            return new BatchSDKLogsRequest(sDKMetaDataRequest, sDKLogRequest);
        }
        throw Util.missingProperty("logs", "Logs", jsonReader);
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final void toJson(JsonWriter jsonWriter, BatchSDKLogsRequest batchSDKLogsRequest) throws IOException {
        BatchSDKLogsRequest batchSDKLogsRequest2 = batchSDKLogsRequest;
        jsonWriter.getClass();
        if (batchSDKLogsRequest2 == null) {
            j2b.o("value was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        jsonWriter.beginObject();
        jsonWriter.name("Metadata");
        this.b.toJson(jsonWriter, batchSDKLogsRequest2.a);
        jsonWriter.name("Logs");
        this.c.toJson(jsonWriter, batchSDKLogsRequest2.b);
        jsonWriter.endObject();
    }

    public final String toString() {
        return AbstractC3009b.a("GeneratedJsonAdapter(BatchSDKLogsRequest)", 41, "toString(...)");
    }
}
