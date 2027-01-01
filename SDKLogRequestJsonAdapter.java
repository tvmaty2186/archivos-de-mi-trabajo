package io.adjoe.logging.backend.dto;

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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/adjoe/logging/backend/dto/SDKLogRequestJsonAdapter;", "Lio/adjoe/joshi/JsonAdapter;", "Lio/adjoe/logging/backend/dto/SDKLogRequest;", "Lio/adjoe/joshi/Joshi;", "joshi", "<init>", "(Lio/adjoe/joshi/Joshi;)V", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SDKLogRequestJsonAdapter extends JsonAdapter<SDKLogRequest> {
    public final JsonReader.Options a;
    public final JsonAdapter b;

    public SDKLogRequestJsonAdapter(@NotNull Joshi joshi) {
        joshi.getClass();
        this.a = JsonReader.Options.INSTANCE.of("Algorithm", "Data");
        this.b = joshi.adapter(String.class, "algorithm");
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final SDKLogRequest fromJson(JsonReader jsonReader) throws IOException {
        jsonReader.getClass();
        jsonReader.beginObject();
        String str = null;
        String str2 = null;
        while (jsonReader.hasNext()) {
            int iSelectName = jsonReader.selectName(this.a);
            if (iSelectName == -1) {
                jsonReader.skipName();
                jsonReader.skipValue();
            } else if (iSelectName == 0) {
                str = (String) this.b.fromJson(jsonReader);
                if (str == null) {
                    throw Util.unexpectedNull("algorithm", "Algorithm", jsonReader);
                }
            } else if (iSelectName == 1 && (str2 = (String) this.b.fromJson(jsonReader)) == null) {
                throw Util.unexpectedNull("logs", "Data", jsonReader);
            }
        }
        jsonReader.endObject();
        if (str == null) {
            throw Util.missingProperty("algorithm", "Algorithm", jsonReader);
        }
        if (str2 != null) {
            return new SDKLogRequest(str, str2);
        }
        throw Util.missingProperty("logs", "Data", jsonReader);
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final void toJson(JsonWriter jsonWriter, SDKLogRequest sDKLogRequest) throws IOException {
        SDKLogRequest sDKLogRequest2 = sDKLogRequest;
        jsonWriter.getClass();
        if (sDKLogRequest2 == null) {
            j2b.o("value was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        jsonWriter.beginObject();
        jsonWriter.name("Algorithm");
        this.b.toJson(jsonWriter, sDKLogRequest2.a);
        jsonWriter.name("Data");
        this.b.toJson(jsonWriter, sDKLogRequest2.b);
        jsonWriter.endObject();
    }

    public final String toString() {
        return AbstractC3009b.a("GeneratedJsonAdapter(SDKLogRequest)", 35, "toString(...)");
    }
}
