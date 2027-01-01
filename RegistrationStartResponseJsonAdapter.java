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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/adjoe/passkey/api/RegistrationStartResponseJsonAdapter;", "Lio/adjoe/joshi/JsonAdapter;", "Lio/adjoe/passkey/api/RegistrationStartResponse;", "Lio/adjoe/joshi/Joshi;", "joshi", "<init>", "(Lio/adjoe/joshi/Joshi;)V", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RegistrationStartResponseJsonAdapter extends JsonAdapter<RegistrationStartResponse> {
    public final JsonReader.Options a;
    public final JsonAdapter b;
    public final JsonAdapter c;
    public final JsonAdapter d;

    public RegistrationStartResponseJsonAdapter(@NotNull Joshi joshi) {
        joshi.getClass();
        this.a = JsonReader.Options.INSTANCE.of("IsAlreadyRegistered", "Options", "RewardsConnectUUID", "SdkAppName", "SessionUUID");
        this.b = joshi.adapter(Boolean.TYPE, "isAlreadyRegistered");
        this.c = joshi.adapter(RequestOptions.class, "options");
        this.d = joshi.adapter(String.class, "rewardsConnectId");
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final RegistrationStartResponse fromJson(JsonReader jsonReader) throws IOException {
        jsonReader.getClass();
        jsonReader.beginObject();
        Boolean bool = null;
        RequestOptions requestOptions = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        while (true) {
            Boolean bool2 = bool;
            if (!jsonReader.hasNext()) {
                RequestOptions requestOptions2 = requestOptions;
                String str4 = str;
                jsonReader.endObject();
                if (bool2 == null) {
                    throw Util.missingProperty("isAlreadyRegistered", "IsAlreadyRegistered", jsonReader);
                }
                boolean zBooleanValue = bool2.booleanValue();
                if (requestOptions2 == null) {
                    throw Util.missingProperty("options_", "Options", jsonReader);
                }
                if (str4 == null) {
                    throw Util.missingProperty("rewardsConnectId", "RewardsConnectUUID", jsonReader);
                }
                if (str2 == null) {
                    throw Util.missingProperty("sdkAppName", "SdkAppName", jsonReader);
                }
                if (str3 != null) {
                    return new RegistrationStartResponse(zBooleanValue, requestOptions2, str4, str2, str3);
                }
                throw Util.missingProperty("sessionId", "SessionUUID", jsonReader);
            }
            RequestOptions requestOptions3 = requestOptions;
            int iSelectName = jsonReader.selectName(this.a);
            String str5 = str;
            if (iSelectName == -1) {
                jsonReader.skipName();
                jsonReader.skipValue();
            } else if (iSelectName == 0) {
                bool = (Boolean) this.b.fromJson(jsonReader);
                if (bool == null) {
                    throw Util.unexpectedNull("isAlreadyRegistered", "IsAlreadyRegistered", jsonReader);
                }
                requestOptions = requestOptions3;
                str = str5;
            } else if (iSelectName == 1) {
                requestOptions = (RequestOptions) this.c.fromJson(jsonReader);
                if (requestOptions == null) {
                    throw Util.unexpectedNull("options_", "Options", jsonReader);
                }
                bool = bool2;
                str = str5;
            } else if (iSelectName == 2) {
                str = (String) this.d.fromJson(jsonReader);
                if (str == null) {
                    throw Util.unexpectedNull("rewardsConnectId", "RewardsConnectUUID", jsonReader);
                }
                bool = bool2;
                requestOptions = requestOptions3;
            } else if (iSelectName == 3) {
                str2 = (String) this.d.fromJson(jsonReader);
                if (str2 == null) {
                    throw Util.unexpectedNull("sdkAppName", "SdkAppName", jsonReader);
                }
            } else if (iSelectName == 4 && (str3 = (String) this.d.fromJson(jsonReader)) == null) {
                throw Util.unexpectedNull("sessionId", "SessionUUID", jsonReader);
            }
            bool = bool2;
            requestOptions = requestOptions3;
            str = str5;
        }
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final void toJson(JsonWriter jsonWriter, RegistrationStartResponse registrationStartResponse) throws IOException {
        RegistrationStartResponse registrationStartResponse2 = registrationStartResponse;
        jsonWriter.getClass();
        if (registrationStartResponse2 == null) {
            j2b.o("value was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        jsonWriter.beginObject();
        jsonWriter.name("IsAlreadyRegistered");
        this.b.toJson(jsonWriter, Boolean.valueOf(registrationStartResponse2.a));
        jsonWriter.name("Options");
        this.c.toJson(jsonWriter, registrationStartResponse2.b);
        jsonWriter.name("RewardsConnectUUID");
        this.d.toJson(jsonWriter, registrationStartResponse2.c);
        jsonWriter.name("SdkAppName");
        this.d.toJson(jsonWriter, registrationStartResponse2.d);
        jsonWriter.name("SessionUUID");
        this.d.toJson(jsonWriter, registrationStartResponse2.e);
        jsonWriter.endObject();
    }

    public final String toString() {
        return AbstractC3009b.a("GeneratedJsonAdapter(RegistrationStartResponse)", 47, "toString(...)");
    }
}
