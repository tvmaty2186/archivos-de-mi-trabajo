package io.adjoe.johttp;

import defpackage.j2b;
import io.adjoe.joshi.Joshi;
import io.adjoe.joshi.JsonAdapter;
import io.adjoe.joshi.JsonReader;
import io.adjoe.joshi.JsonWriter;
import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: renamed from: io.adjoe.johttp.EmptyResponseJsonAdapter, reason: from toString */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/adjoe/johttp/EmptyResponseJsonAdapter;", "Lio/adjoe/joshi/JsonAdapter;", "Lio/adjoe/johttp/EmptyResponse;", "Lio/adjoe/joshi/Joshi;", "joshi", "<init>", "(Lio/adjoe/joshi/Joshi;)V", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class GeneratedJsonAdapter extends JsonAdapter<EmptyResponse> {
    public final JsonReader.Options a;

    public GeneratedJsonAdapter(Joshi joshi) {
        joshi.getClass();
        this.a = JsonReader.Options.INSTANCE.of(new String[0]);
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final EmptyResponse fromJson(JsonReader jsonReader) throws IOException {
        jsonReader.getClass();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (jsonReader.selectName(this.a) == -1) {
                jsonReader.skipName();
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return new EmptyResponse();
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final void toJson(JsonWriter jsonWriter, EmptyResponse emptyResponse) throws IOException {
        EmptyResponse emptyResponse2 = emptyResponse;
        jsonWriter.getClass();
        if (emptyResponse2 == null) {
            j2b.o("value was null! Wrap in .nullSafe() to write nullable values.");
        } else {
            jsonWriter.beginObject();
            jsonWriter.endObject();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(35);
        sb.append("GeneratedJsonAdapter(EmptyResponse)");
        return sb.toString();
    }
}
