package io.adjoe.passkey.api;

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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/adjoe/passkey/api/LoginStartResponseJsonAdapter;", "Lio/adjoe/joshi/JsonAdapter;", "Lio/adjoe/passkey/api/LoginStartResponse;", "Lio/adjoe/joshi/Joshi;", "joshi", "<init>", "(Lio/adjoe/joshi/Joshi;)V", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LoginStartResponseJsonAdapter extends JsonAdapter<LoginStartResponse> {
    public final JsonReader.Options a;
    public final JsonAdapter b;
    public final JsonAdapter c;

    public LoginStartResponseJsonAdapter(@NotNull Joshi joshi) {
        joshi.getClass();
        this.a = JsonReader.Options.INSTANCE.of("Options", "SessionUUID");
        this.b = joshi.adapter(RequestOptions.class, "options");
        this.c = joshi.adapter(String.class, "sessionId");
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final LoginStartResponse fromJson(JsonReader jsonReader) throws IOException {
        jsonReader.getClass();
        jsonReader.beginObject();
        RequestOptions requestOptions = null;
        String str = null;
        while (jsonReader.hasNext()) {
            int iSelectName = jsonReader.selectName(this.a);
            if (iSelectName == -1) {
                jsonReader.skipName();
                jsonReader.skipValue();
            } else if (iSelectName == 0) {
                requestOptions = (RequestOptions) this.b.fromJson(jsonReader);
                if (requestOptions == null) {
                    throw Util.unexpectedNull("options_", "Options", jsonReader);
                }
            } else if (iSelectName == 1 && (str = (String) this.c.fromJson(jsonReader)) == null) {
                throw Util.unexpectedNull("sessionId", "SessionUUID", jsonReader);
            }
        }
        jsonReader.endObject();
        if (requestOptions == null) {
            throw Util.missingProperty("options_", "Options", jsonReader);
        }
        if (str != null) {
            return new LoginStartResponse(requestOptions, str);
        }
        throw Util.missingProperty("sessionId", "SessionUUID", jsonReader);
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final void toJson(JsonWriter jsonWriter, LoginStartResponse loginStartResponse) throws IOException {
        LoginStartResponse loginStartResponse2 = loginStartResponse;
        jsonWriter.getClass();
        if (loginStartResponse2 == null) {
            j2b.o("value was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        jsonWriter.beginObject();
        jsonWriter.name("Options");
        this.b.toJson(jsonWriter, loginStartResponse2.a);
        jsonWriter.name("SessionUUID");
        this.c.toJson(jsonWriter, loginStartResponse2.b);
        jsonWriter.endObject();
    }

    public final String toString() {
        return AbstractC3009b.a("GeneratedJsonAdapter(LoginStartResponse)", 40, "toString(...)");
    }
}
