package io.adjoe.monitoring.model;

import defpackage.j2b;
import io.adjoe.foundation.AbstractC3009b;
import io.adjoe.joshi.Joshi;
import io.adjoe.joshi.JsonAdapter;
import io.adjoe.joshi.JsonReader;
import io.adjoe.joshi.JsonWriter;
import io.adjoe.joshi.internal.Util;
import io.adjoe.utils.Time;
import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/adjoe/monitoring/model/MetricRecordJsonAdapter;", "Lio/adjoe/joshi/JsonAdapter;", "Lio/adjoe/monitoring/model/MetricRecord;", "Lio/adjoe/joshi/Joshi;", "joshi", "<init>", "(Lio/adjoe/joshi/Joshi;)V", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MetricRecordJsonAdapter extends JsonAdapter<MetricRecord> {
    public final JsonReader.Options a;
    public final JsonAdapter b;
    public final JsonAdapter c;
    public final JsonAdapter d;
    public final JsonAdapter e;

    public MetricRecordJsonAdapter(@NotNull Joshi joshi) {
        joshi.getClass();
        this.a = JsonReader.Options.INSTANCE.of("id", "name", "durationNanos", "isError", "timestamp");
        this.b = joshi.adapter(String.class, "id");
        this.c = joshi.adapter(Long.TYPE, "durationNanos");
        this.d = joshi.adapter(Boolean.TYPE, "isError");
        this.e = joshi.adapter(Time.class, "timestamp");
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final MetricRecord fromJson(JsonReader jsonReader) throws IOException {
        jsonReader.getClass();
        jsonReader.beginObject();
        Long l = null;
        Boolean bool = null;
        String str = null;
        String str2 = null;
        Time time = null;
        while (jsonReader.hasNext()) {
            int iSelectName = jsonReader.selectName(this.a);
            if (iSelectName == -1) {
                jsonReader.skipName();
                jsonReader.skipValue();
            } else if (iSelectName == 0) {
                str = (String) this.b.fromJson(jsonReader);
                if (str == null) {
                    throw Util.unexpectedNull("id", "id", jsonReader);
                }
            } else if (iSelectName == 1) {
                str2 = (String) this.b.fromJson(jsonReader);
                if (str2 == null) {
                    throw Util.unexpectedNull("name", "name", jsonReader);
                }
            } else if (iSelectName == 2) {
                l = (Long) this.c.fromJson(jsonReader);
                if (l == null) {
                    throw Util.unexpectedNull("durationNanos", "durationNanos", jsonReader);
                }
            } else if (iSelectName == 3) {
                bool = (Boolean) this.d.fromJson(jsonReader);
                if (bool == null) {
                    throw Util.unexpectedNull("isError", "isError", jsonReader);
                }
            } else if (iSelectName == 4 && (time = (Time) this.e.fromJson(jsonReader)) == null) {
                throw Util.unexpectedNull("timestamp", "timestamp", jsonReader);
            }
        }
        jsonReader.endObject();
        Boolean bool2 = bool;
        if (str == null) {
            throw Util.missingProperty("id", "id", jsonReader);
        }
        if (str2 == null) {
            throw Util.missingProperty("name", "name", jsonReader);
        }
        if (l == null) {
            throw Util.missingProperty("durationNanos", "durationNanos", jsonReader);
        }
        long jLongValue = l.longValue();
        if (bool2 == null) {
            throw Util.missingProperty("isError", "isError", jsonReader);
        }
        boolean zBooleanValue = bool2.booleanValue();
        if (time != null) {
            return new MetricRecord(str, str2, jLongValue, zBooleanValue, time);
        }
        throw Util.missingProperty("timestamp", "timestamp", jsonReader);
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final void toJson(JsonWriter jsonWriter, MetricRecord metricRecord) throws IOException {
        MetricRecord metricRecord2 = metricRecord;
        jsonWriter.getClass();
        if (metricRecord2 == null) {
            j2b.o("value was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        jsonWriter.beginObject();
        jsonWriter.name("id");
        this.b.toJson(jsonWriter, metricRecord2.a);
        jsonWriter.name("name");
        this.b.toJson(jsonWriter, metricRecord2.b);
        jsonWriter.name("durationNanos");
        this.c.toJson(jsonWriter, Long.valueOf(metricRecord2.c));
        jsonWriter.name("isError");
        this.d.toJson(jsonWriter, Boolean.valueOf(metricRecord2.d));
        jsonWriter.name("timestamp");
        this.e.toJson(jsonWriter, metricRecord2.e);
        jsonWriter.endObject();
    }

    public final String toString() {
        return AbstractC3009b.a("GeneratedJsonAdapter(MetricRecord)", 34, "toString(...)");
    }
}
