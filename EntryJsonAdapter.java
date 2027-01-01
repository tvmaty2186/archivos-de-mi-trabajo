package io.adjoe.logging.backend.dto;

import com.applovin.sdk.AppLovinEventTypes;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/adjoe/logging/backend/dto/EntryJsonAdapter;", "Lio/adjoe/joshi/JsonAdapter;", "Lio/adjoe/logging/backend/dto/Entry;", "Lio/adjoe/joshi/Joshi;", "joshi", "<init>", "(Lio/adjoe/joshi/Joshi;)V", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EntryJsonAdapter extends JsonAdapter<Entry> {
    public final JsonReader.Options a;
    public final JsonAdapter b;
    public final JsonAdapter c;

    public EntryJsonAdapter(@NotNull Joshi joshi) {
        joshi.getClass();
        this.a = JsonReader.Options.INSTANCE.of("Timestamp", "Level", "SDKService", "Message", "File", "Line", "StackTrace");
        this.b = joshi.adapter(String.class, "timestamp");
        this.c = joshi.adapter(String.class, "stackTrace");
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final Entry fromJson(JsonReader jsonReader) throws IOException {
        jsonReader.getClass();
        jsonReader.beginObject();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        while (true) {
            String str8 = str;
            String str9 = str2;
            String str10 = str3;
            String str11 = str4;
            String str12 = str5;
            if (!jsonReader.hasNext()) {
                String str13 = str6;
                jsonReader.endObject();
                if (str8 == null) {
                    throw Util.missingProperty("timestamp", "Timestamp", jsonReader);
                }
                if (str9 == null) {
                    throw Util.missingProperty(AppLovinEventTypes.USER_COMPLETED_LEVEL, "Level", jsonReader);
                }
                if (str10 == null) {
                    throw Util.missingProperty("sdkService", "SDKService", jsonReader);
                }
                if (str11 == null) {
                    throw Util.missingProperty("message", "Message", jsonReader);
                }
                if (str12 == null) {
                    throw Util.missingProperty("file_", "File", jsonReader);
                }
                if (str13 != null) {
                    return new Entry(str8, str9, str10, str11, str12, str13, str7);
                }
                throw Util.missingProperty("line", "Line", jsonReader);
            }
            String str14 = str6;
            switch (jsonReader.selectName(this.a)) {
                case -1:
                    jsonReader.skipName();
                    jsonReader.skipValue();
                    str6 = str14;
                    str = str8;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    break;
                case 0:
                    str = (String) this.b.fromJson(jsonReader);
                    if (str == null) {
                        throw Util.unexpectedNull("timestamp", "Timestamp", jsonReader);
                    }
                    str6 = str14;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    break;
                    break;
                case 1:
                    str2 = (String) this.b.fromJson(jsonReader);
                    if (str2 == null) {
                        throw Util.unexpectedNull(AppLovinEventTypes.USER_COMPLETED_LEVEL, "Level", jsonReader);
                    }
                    str6 = str14;
                    str = str8;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    break;
                    break;
                case 2:
                    str3 = (String) this.b.fromJson(jsonReader);
                    if (str3 == null) {
                        throw Util.unexpectedNull("sdkService", "SDKService", jsonReader);
                    }
                    str6 = str14;
                    str = str8;
                    str2 = str9;
                    str4 = str11;
                    str5 = str12;
                    break;
                    break;
                case 3:
                    str4 = (String) this.b.fromJson(jsonReader);
                    if (str4 == null) {
                        throw Util.unexpectedNull("message", "Message", jsonReader);
                    }
                    str6 = str14;
                    str = str8;
                    str2 = str9;
                    str3 = str10;
                    str5 = str12;
                    break;
                    break;
                case 4:
                    str5 = (String) this.b.fromJson(jsonReader);
                    if (str5 == null) {
                        throw Util.unexpectedNull("file_", "File", jsonReader);
                    }
                    str6 = str14;
                    str = str8;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    break;
                    break;
                case 5:
                    str6 = (String) this.b.fromJson(jsonReader);
                    if (str6 == null) {
                        throw Util.unexpectedNull("line", "Line", jsonReader);
                    }
                    str = str8;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    break;
                case 6:
                    str7 = (String) this.c.fromJson(jsonReader);
                    str6 = str14;
                    str = str8;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    break;
                default:
                    str6 = str14;
                    str = str8;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    break;
            }
        }
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final void toJson(JsonWriter jsonWriter, Entry entry) throws IOException {
        Entry entry2 = entry;
        jsonWriter.getClass();
        if (entry2 == null) {
            j2b.o("value was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        jsonWriter.beginObject();
        jsonWriter.name("Timestamp");
        this.b.toJson(jsonWriter, entry2.a);
        jsonWriter.name("Level");
        this.b.toJson(jsonWriter, entry2.b);
        jsonWriter.name("SDKService");
        this.b.toJson(jsonWriter, entry2.c);
        jsonWriter.name("Message");
        this.b.toJson(jsonWriter, entry2.d);
        jsonWriter.name("File");
        this.b.toJson(jsonWriter, entry2.e);
        jsonWriter.name("Line");
        this.b.toJson(jsonWriter, entry2.f);
        jsonWriter.name("StackTrace");
        this.c.toJson(jsonWriter, entry2.g);
        jsonWriter.endObject();
    }

    public final String toString() {
        return AbstractC3009b.a("GeneratedJsonAdapter(Entry)", 27, "toString(...)");
    }
}
