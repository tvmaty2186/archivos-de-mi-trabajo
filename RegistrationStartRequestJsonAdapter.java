package io.adjoe.passkey.api;

import defpackage.j2b;
import io.adjoe.foundation.AbstractC3009b;
import io.adjoe.joshi.Joshi;
import io.adjoe.joshi.JsonAdapter;
import io.adjoe.joshi.JsonReader;
import io.adjoe.joshi.JsonWriter;
import io.adjoe.joshi.internal.Util;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/adjoe/passkey/api/RegistrationStartRequestJsonAdapter;", "Lio/adjoe/joshi/JsonAdapter;", "Lio/adjoe/passkey/api/RegistrationStartRequest;", "Lio/adjoe/joshi/Joshi;", "joshi", "<init>", "(Lio/adjoe/joshi/Joshi;)V", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RegistrationStartRequestJsonAdapter extends JsonAdapter<RegistrationStartRequest> {
    public final JsonReader.Options a;
    public final JsonAdapter b;
    public volatile Constructor c;

    public RegistrationStartRequestJsonAdapter(@NotNull Joshi joshi) {
        joshi.getClass();
        this.a = JsonReader.Options.INSTANCE.of("UserUUID", "ExternalUserID", "RewardsConnectUUID");
        this.b = joshi.adapter(String.class, "userId");
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final RegistrationStartRequest fromJson(JsonReader jsonReader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, IOException, InvocationTargetException {
        jsonReader.getClass();
        jsonReader.beginObject();
        String str = null;
        String str2 = null;
        String str3 = null;
        int i2 = -1;
        while (jsonReader.hasNext()) {
            int iSelectName = jsonReader.selectName(this.a);
            if (iSelectName == -1) {
                jsonReader.skipName();
                jsonReader.skipValue();
            } else if (iSelectName == 0) {
                str = (String) this.b.fromJson(jsonReader);
            } else if (iSelectName == 1) {
                str2 = (String) this.b.fromJson(jsonReader);
            } else if (iSelectName == 2) {
                str3 = (String) this.b.fromJson(jsonReader);
                i2 = -5;
            }
        }
        jsonReader.endObject();
        if (i2 == -5) {
            return new RegistrationStartRequest(str, str2, str3);
        }
        Constructor declaredConstructor = this.c;
        if (declaredConstructor == null) {
            Class cls = Integer.TYPE;
            cls.getClass();
            Class<?> cls2 = Util.DEFAULT_CONSTRUCTOR_MARKER;
            cls2.getClass();
            declaredConstructor = RegistrationStartRequest.class.getDeclaredConstructor(String.class, String.class, String.class, cls, cls2);
            this.c = declaredConstructor;
            declaredConstructor.getClass();
        }
        Object objNewInstance = declaredConstructor.newInstance(str, str2, str3, Integer.valueOf(i2), null);
        objNewInstance.getClass();
        return (RegistrationStartRequest) objNewInstance;
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final void toJson(JsonWriter jsonWriter, RegistrationStartRequest registrationStartRequest) throws IOException {
        RegistrationStartRequest registrationStartRequest2 = registrationStartRequest;
        jsonWriter.getClass();
        if (registrationStartRequest2 == null) {
            j2b.o("value was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        jsonWriter.beginObject();
        jsonWriter.name("UserUUID");
        this.b.toJson(jsonWriter, registrationStartRequest2.a);
        jsonWriter.name("ExternalUserID");
        this.b.toJson(jsonWriter, registrationStartRequest2.b);
        jsonWriter.name("RewardsConnectUUID");
        this.b.toJson(jsonWriter, registrationStartRequest2.c);
        jsonWriter.endObject();
    }

    public final String toString() {
        return AbstractC3009b.a("GeneratedJsonAdapter(RegistrationStartRequest)", 46, "toString(...)");
    }
}
