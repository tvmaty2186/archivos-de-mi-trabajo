package io.adjoe.sdk.connect.bridge;

import defpackage.j2b;
import io.adjoe.joshi.Joshi;
import io.adjoe.joshi.JsonAdapter;
import io.adjoe.joshi.JsonReader;
import io.adjoe.joshi.JsonWriter;
import io.adjoe.joshi.internal.Util;
import io.adjoe.utils.Time;
import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.adjoe.sdk.connect.bridge.ApplicationClickInfoJsonAdapter, reason: from toString */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/adjoe/sdk/connect/bridge/ApplicationClickInfoJsonAdapter;", "Lio/adjoe/joshi/JsonAdapter;", "Lio/adjoe/sdk/connect/bridge/ApplicationClickInfo;", "Lio/adjoe/joshi/Joshi;", "joshi", "<init>", "(Lio/adjoe/joshi/Joshi;)V", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class GeneratedJsonAdapter extends JsonAdapter<ApplicationClickInfo> {
    public final JsonReader.Options a;
    public final JsonAdapter b;

    public GeneratedJsonAdapter(@NotNull Joshi joshi) {
        joshi.getClass();
        this.a = JsonReader.Options.INSTANCE.of("clickTime");
        this.b = joshi.adapter(Time.class, "clickTime");
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final ApplicationClickInfo fromJson(JsonReader jsonReader) throws IOException {
        jsonReader.getClass();
        jsonReader.beginObject();
        Time time = null;
        while (jsonReader.hasNext()) {
            int iSelectName = jsonReader.selectName(this.a);
            if (iSelectName == -1) {
                jsonReader.skipName();
                jsonReader.skipValue();
            } else if (iSelectName == 0 && (time = (Time) this.b.fromJson(jsonReader)) == null) {
                throw Util.unexpectedNull("clickTime", "clickTime", jsonReader);
            }
        }
        jsonReader.endObject();
        if (time != null) {
            return new ApplicationClickInfo(time);
        }
        throw Util.missingProperty("clickTime", "clickTime", jsonReader);
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final void toJson(JsonWriter jsonWriter, ApplicationClickInfo applicationClickInfo) throws IOException {
        ApplicationClickInfo applicationClickInfo2 = applicationClickInfo;
        jsonWriter.getClass();
        if (applicationClickInfo2 == null) {
            j2b.o("value was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        jsonWriter.beginObject();
        jsonWriter.name("clickTime");
        this.b.toJson(jsonWriter, applicationClickInfo2.a);
        jsonWriter.endObject();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(42);
        sb.append("GeneratedJsonAdapter(ApplicationClickInfo)");
        return sb.toString();
    }
}
