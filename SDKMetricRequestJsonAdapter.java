package io.adjoe.monitoring.dto;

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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/adjoe/monitoring/dto/SDKMetricRequestJsonAdapter;", "Lio/adjoe/joshi/JsonAdapter;", "Lio/adjoe/monitoring/dto/SDKMetricRequest;", "Lio/adjoe/joshi/Joshi;", "joshi", "<init>", "(Lio/adjoe/joshi/Joshi;)V", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SDKMetricRequestJsonAdapter extends JsonAdapter<SDKMetricRequest> {
    public final JsonReader.Options a;
    public final JsonAdapter b;
    public final JsonAdapter c;
    public final JsonAdapter d;
    public final JsonAdapter e;

    public SDKMetricRequestJsonAdapter(@NotNull Joshi joshi) {
        joshi.getClass();
        this.a = JsonReader.Options.INSTANCE.of("Labels", "IsError", "Name", "Duration");
        this.b = joshi.adapter(Label.class, "labels");
        this.c = joshi.adapter(Boolean.TYPE, "isError");
        this.d = joshi.adapter(String.class, "metricName");
        this.e = joshi.adapter(Long.TYPE, "duration");
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final SDKMetricRequest fromJson(JsonReader jsonReader) throws IOException {
        jsonReader.getClass();
        jsonReader.beginObject();
        Boolean bool = null;
        Long l = null;
        Label label = null;
        String str = null;
        while (jsonReader.hasNext()) {
            int iSelectName = jsonReader.selectName(this.a);
            if (iSelectName == -1) {
                jsonReader.skipName();
                jsonReader.skipValue();
            } else if (iSelectName == 0) {
                label = (Label) this.b.fromJson(jsonReader);
                if (label == null) {
                    throw Util.unexpectedNull("labels", "Labels", jsonReader);
                }
            } else if (iSelectName == 1) {
                bool = (Boolean) this.c.fromJson(jsonReader);
                if (bool == null) {
                    throw Util.unexpectedNull("isError", "IsError", jsonReader);
                }
            } else if (iSelectName == 2) {
                str = (String) this.d.fromJson(jsonReader);
                if (str == null) {
                    throw Util.unexpectedNull("metricName", "Name", jsonReader);
                }
            } else if (iSelectName == 3 && (l = (Long) this.e.fromJson(jsonReader)) == null) {
                throw Util.unexpectedNull("duration", "Duration", jsonReader);
            }
        }
        jsonReader.endObject();
        Long l2 = l;
        if (label == null) {
            throw Util.missingProperty("labels", "Labels", jsonReader);
        }
        if (bool == null) {
            throw Util.missingProperty("isError", "IsError", jsonReader);
        }
        boolean zBooleanValue = bool.booleanValue();
        if (str == null) {
            throw Util.missingProperty("metricName", "Name", jsonReader);
        }
        if (l2 != null) {
            return new SDKMetricRequest(label, zBooleanValue, str, l2.longValue());
        }
        throw Util.missingProperty("duration", "Duration", jsonReader);
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final void toJson(JsonWriter jsonWriter, SDKMetricRequest sDKMetricRequest) throws IOException {
        SDKMetricRequest sDKMetricRequest2 = sDKMetricRequest;
        jsonWriter.getClass();
        if (sDKMetricRequest2 == null) {
            j2b.o("value was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        jsonWriter.beginObject();
        jsonWriter.name("Labels");
        this.b.toJson(jsonWriter, sDKMetricRequest2.a);
        jsonWriter.name("IsError");
        this.c.toJson(jsonWriter, Boolean.valueOf(sDKMetricRequest2.b));
        jsonWriter.name("Name");
        this.d.toJson(jsonWriter, sDKMetricRequest2.c);
        jsonWriter.name("Duration");
        this.e.toJson(jsonWriter, Long.valueOf(sDKMetricRequest2.d));
        jsonWriter.endObject();
    }

    public final String toString() {
        return AbstractC3009b.a("GeneratedJsonAdapter(SDKMetricRequest)", 38, "toString(...)");
    }
}
