package io.adjoe.sdk;

import defpackage.j2b;
import io.adjoe.joshi.Joshi;
import io.adjoe.joshi.JsonAdapter;
import io.adjoe.joshi.JsonReader;
import io.adjoe.joshi.JsonWriter;
import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.adjoe.sdk.TelemetryConfigJsonAdapter, reason: from toString */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/adjoe/sdk/TelemetryConfigJsonAdapter;", "Lio/adjoe/joshi/JsonAdapter;", "Lio/adjoe/sdk/TelemetryConfig;", "Lio/adjoe/joshi/Joshi;", "joshi", "<init>", "(Lio/adjoe/joshi/Joshi;)V", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class GeneratedJsonAdapter extends JsonAdapter<TelemetryConfig> {
    public final JsonReader.Options a;
    public final JsonAdapter b;
    public final JsonAdapter c;
    public final JsonAdapter d;

    public GeneratedJsonAdapter(@NotNull Joshi joshi) {
        joshi.getClass();
        this.a = JsonReader.Options.INSTANCE.of("enableSDKMetrics", "enableSDKLogs", "enableSoftwareLogging", "enableForceSendLogsEscalation", "stackTraceMaxDepth", "minimalLogsLevel", "minimalEscalationLogsLevel", "logsPublicKey");
        this.b = joshi.adapter(Boolean.class, "enableSDKMetrics");
        this.c = joshi.adapter(Integer.class, "stackTraceMaxDepth");
        this.d = joshi.adapter(String.class, "minimalLogsLevel");
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final TelemetryConfig fromJson(JsonReader jsonReader) throws IOException {
        jsonReader.getClass();
        jsonReader.beginObject();
        Boolean bool = null;
        Boolean bool2 = null;
        Boolean bool3 = null;
        Boolean bool4 = null;
        Integer num = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        while (jsonReader.hasNext()) {
            switch (jsonReader.selectName(this.a)) {
                case -1:
                    jsonReader.skipName();
                    jsonReader.skipValue();
                    break;
                case 0:
                    bool = (Boolean) this.b.fromJson(jsonReader);
                    break;
                case 1:
                    bool2 = (Boolean) this.b.fromJson(jsonReader);
                    break;
                case 2:
                    bool3 = (Boolean) this.b.fromJson(jsonReader);
                    break;
                case 3:
                    bool4 = (Boolean) this.b.fromJson(jsonReader);
                    break;
                case 4:
                    num = (Integer) this.c.fromJson(jsonReader);
                    break;
                case 5:
                    str = (String) this.d.fromJson(jsonReader);
                    break;
                case 6:
                    str2 = (String) this.d.fromJson(jsonReader);
                    break;
                case 7:
                    str3 = (String) this.d.fromJson(jsonReader);
                    break;
            }
        }
        jsonReader.endObject();
        return new TelemetryConfig(bool, bool2, bool3, bool4, num, str, str2, str3);
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final void toJson(JsonWriter jsonWriter, TelemetryConfig telemetryConfig) throws IOException {
        TelemetryConfig telemetryConfig2 = telemetryConfig;
        jsonWriter.getClass();
        if (telemetryConfig2 == null) {
            j2b.o("value was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        jsonWriter.beginObject();
        jsonWriter.name("enableSDKMetrics");
        this.b.toJson(jsonWriter, telemetryConfig2.a);
        jsonWriter.name("enableSDKLogs");
        this.b.toJson(jsonWriter, telemetryConfig2.b);
        jsonWriter.name("enableSoftwareLogging");
        this.b.toJson(jsonWriter, telemetryConfig2.c);
        jsonWriter.name("enableForceSendLogsEscalation");
        this.b.toJson(jsonWriter, telemetryConfig2.d);
        jsonWriter.name("stackTraceMaxDepth");
        this.c.toJson(jsonWriter, telemetryConfig2.e);
        jsonWriter.name("minimalLogsLevel");
        this.d.toJson(jsonWriter, telemetryConfig2.f);
        jsonWriter.name("minimalEscalationLogsLevel");
        this.d.toJson(jsonWriter, telemetryConfig2.g);
        jsonWriter.name("logsPublicKey");
        this.d.toJson(jsonWriter, telemetryConfig2.f3088h);
        jsonWriter.endObject();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(37);
        sb.append("GeneratedJsonAdapter(TelemetryConfig)");
        return sb.toString();
    }
}
