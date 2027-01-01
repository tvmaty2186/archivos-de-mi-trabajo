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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/adjoe/monitoring/dto/LabelJsonAdapter;", "Lio/adjoe/joshi/JsonAdapter;", "Lio/adjoe/monitoring/dto/Label;", "Lio/adjoe/joshi/Joshi;", "joshi", "<init>", "(Lio/adjoe/joshi/Joshi;)V", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LabelJsonAdapter extends JsonAdapter<Label> {
    public final JsonReader.Options a;
    public final JsonAdapter b;

    public LabelJsonAdapter(@NotNull Joshi joshi) {
        joshi.getClass();
        this.a = JsonReader.Options.INSTANCE.of("SDKHash", "Wrapper", "SDKVersion", "OSVersion", "Platform");
        this.b = joshi.adapter(String.class, "sdkHash");
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final Label fromJson(JsonReader jsonReader) throws IOException {
        jsonReader.getClass();
        jsonReader.beginObject();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        while (true) {
            String str6 = str;
            if (!jsonReader.hasNext()) {
                String str7 = str2;
                String str8 = str3;
                jsonReader.endObject();
                if (str6 == null) {
                    throw Util.missingProperty("sdkHash", "SDKHash", jsonReader);
                }
                if (str7 == null) {
                    throw Util.missingProperty("wrapper", "Wrapper", jsonReader);
                }
                if (str8 == null) {
                    throw Util.missingProperty("sdkVersion", "SDKVersion", jsonReader);
                }
                if (str4 == null) {
                    throw Util.missingProperty("osVersion", "OSVersion", jsonReader);
                }
                if (str5 != null) {
                    return new Label(str6, str7, str8, str4, str5);
                }
                throw Util.missingProperty("platform", "Platform", jsonReader);
            }
            String str9 = str2;
            int iSelectName = jsonReader.selectName(this.a);
            String str10 = str3;
            if (iSelectName == -1) {
                jsonReader.skipName();
                jsonReader.skipValue();
            } else if (iSelectName == 0) {
                str = (String) this.b.fromJson(jsonReader);
                if (str == null) {
                    throw Util.unexpectedNull("sdkHash", "SDKHash", jsonReader);
                }
                str2 = str9;
                str3 = str10;
            } else if (iSelectName == 1) {
                str2 = (String) this.b.fromJson(jsonReader);
                if (str2 == null) {
                    throw Util.unexpectedNull("wrapper", "Wrapper", jsonReader);
                }
                str = str6;
                str3 = str10;
            } else if (iSelectName == 2) {
                str3 = (String) this.b.fromJson(jsonReader);
                if (str3 == null) {
                    throw Util.unexpectedNull("sdkVersion", "SDKVersion", jsonReader);
                }
                str2 = str9;
                str = str6;
            } else if (iSelectName == 3) {
                str4 = (String) this.b.fromJson(jsonReader);
                if (str4 == null) {
                    throw Util.unexpectedNull("osVersion", "OSVersion", jsonReader);
                }
            } else if (iSelectName == 4 && (str5 = (String) this.b.fromJson(jsonReader)) == null) {
                throw Util.unexpectedNull("platform", "Platform", jsonReader);
            }
            str2 = str9;
            str = str6;
            str3 = str10;
        }
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final void toJson(JsonWriter jsonWriter, Label label) throws IOException {
        Label label2 = label;
        jsonWriter.getClass();
        if (label2 == null) {
            j2b.o("value was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        jsonWriter.beginObject();
        jsonWriter.name("SDKHash");
        this.b.toJson(jsonWriter, label2.a);
        jsonWriter.name("Wrapper");
        this.b.toJson(jsonWriter, label2.b);
        jsonWriter.name("SDKVersion");
        this.b.toJson(jsonWriter, label2.c);
        jsonWriter.name("OSVersion");
        this.b.toJson(jsonWriter, label2.d);
        jsonWriter.name("Platform");
        this.b.toJson(jsonWriter, label2.e);
        jsonWriter.endObject();
    }

    public final String toString() {
        return AbstractC3009b.a("GeneratedJsonAdapter(Label)", 27, "toString(...)");
    }
}
