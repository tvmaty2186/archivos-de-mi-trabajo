package io.adjoe.logging.backend.dto;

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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/adjoe/logging/backend/dto/SDKMetaDataRequestJsonAdapter;", "Lio/adjoe/joshi/JsonAdapter;", "Lio/adjoe/logging/backend/dto/SDKMetaDataRequest;", "Lio/adjoe/joshi/Joshi;", "joshi", "<init>", "(Lio/adjoe/joshi/Joshi;)V", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SDKMetaDataRequestJsonAdapter extends JsonAdapter<SDKMetaDataRequest> {
    public final JsonReader.Options a;
    public final JsonAdapter b;
    public final JsonAdapter c;

    public SDKMetaDataRequestJsonAdapter(@NotNull Joshi joshi) {
        joshi.getClass();
        this.a = JsonReader.Options.INSTANCE.of("SDKHash", "Wrapper", "SDKVersion", "OSVersion", "Platform", "AppID", "DeviceModel", "UserUUID", "ExternalUserUUID", "RewardsConnectUUID", "DeviceID");
        this.b = joshi.adapter(String.class, "sdkHash");
        this.c = joshi.adapter(String.class, "userUUID");
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final SDKMetaDataRequest fromJson(JsonReader jsonReader) throws IOException {
        jsonReader.getClass();
        jsonReader.beginObject();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        while (true) {
            String str12 = str;
            String str13 = str2;
            String str14 = str3;
            String str15 = str4;
            String str16 = str5;
            String str17 = str6;
            String str18 = str7;
            String str19 = str8;
            String str20 = str9;
            String str21 = str10;
            String str22 = str11;
            if (!jsonReader.hasNext()) {
                jsonReader.endObject();
                if (str12 == null) {
                    throw Util.missingProperty("sdkHash", "SDKHash", jsonReader);
                }
                if (str13 == null) {
                    throw Util.missingProperty("wrapper", "Wrapper", jsonReader);
                }
                if (str14 == null) {
                    throw Util.missingProperty("sdkVersion", "SDKVersion", jsonReader);
                }
                if (str15 == null) {
                    throw Util.missingProperty("osVersion", "OSVersion", jsonReader);
                }
                if (str16 == null) {
                    throw Util.missingProperty("platform", "Platform", jsonReader);
                }
                if (str17 == null) {
                    throw Util.missingProperty("appID", "AppID", jsonReader);
                }
                if (str18 != null) {
                    return new SDKMetaDataRequest(str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22);
                }
                throw Util.missingProperty("deviceModel", "DeviceModel", jsonReader);
            }
            switch (jsonReader.selectName(this.a)) {
                case -1:
                    jsonReader.skipName();
                    jsonReader.skipValue();
                    str = str12;
                    str2 = str13;
                    str3 = str14;
                    str4 = str15;
                    str5 = str16;
                    str6 = str17;
                    str7 = str18;
                    str8 = str19;
                    str9 = str20;
                    str10 = str21;
                    str11 = str22;
                    break;
                case 0:
                    str = (String) this.b.fromJson(jsonReader);
                    if (str == null) {
                        throw Util.unexpectedNull("sdkHash", "SDKHash", jsonReader);
                    }
                    str2 = str13;
                    str3 = str14;
                    str4 = str15;
                    str5 = str16;
                    str6 = str17;
                    str7 = str18;
                    str8 = str19;
                    str9 = str20;
                    str10 = str21;
                    str11 = str22;
                    break;
                case 1:
                    str2 = (String) this.b.fromJson(jsonReader);
                    if (str2 == null) {
                        throw Util.unexpectedNull("wrapper", "Wrapper", jsonReader);
                    }
                    str = str12;
                    str3 = str14;
                    str4 = str15;
                    str5 = str16;
                    str6 = str17;
                    str7 = str18;
                    str8 = str19;
                    str9 = str20;
                    str10 = str21;
                    str11 = str22;
                    break;
                    break;
                case 2:
                    String str23 = (String) this.b.fromJson(jsonReader);
                    if (str23 == null) {
                        throw Util.unexpectedNull("sdkVersion", "SDKVersion", jsonReader);
                    }
                    str3 = str23;
                    str = str12;
                    str2 = str13;
                    str4 = str15;
                    str5 = str16;
                    str6 = str17;
                    str7 = str18;
                    str8 = str19;
                    str9 = str20;
                    str10 = str21;
                    str11 = str22;
                    break;
                    break;
                case 3:
                    String str24 = (String) this.b.fromJson(jsonReader);
                    if (str24 == null) {
                        throw Util.unexpectedNull("osVersion", "OSVersion", jsonReader);
                    }
                    str4 = str24;
                    str = str12;
                    str2 = str13;
                    str3 = str14;
                    str5 = str16;
                    str6 = str17;
                    str7 = str18;
                    str8 = str19;
                    str9 = str20;
                    str10 = str21;
                    str11 = str22;
                    break;
                    break;
                case 4:
                    str5 = (String) this.b.fromJson(jsonReader);
                    if (str5 == null) {
                        throw Util.unexpectedNull("platform", "Platform", jsonReader);
                    }
                    str = str12;
                    str2 = str13;
                    str3 = str14;
                    str4 = str15;
                    str6 = str17;
                    str7 = str18;
                    str8 = str19;
                    str9 = str20;
                    str10 = str21;
                    str11 = str22;
                    break;
                    break;
                case 5:
                    str6 = (String) this.b.fromJson(jsonReader);
                    if (str6 == null) {
                        throw Util.unexpectedNull("appID", "AppID", jsonReader);
                    }
                    str = str12;
                    str2 = str13;
                    str3 = str14;
                    str4 = str15;
                    str5 = str16;
                    str7 = str18;
                    str8 = str19;
                    str9 = str20;
                    str10 = str21;
                    str11 = str22;
                    break;
                    break;
                case 6:
                    str7 = (String) this.b.fromJson(jsonReader);
                    if (str7 == null) {
                        throw Util.unexpectedNull("deviceModel", "DeviceModel", jsonReader);
                    }
                    str = str12;
                    str2 = str13;
                    str3 = str14;
                    str4 = str15;
                    str5 = str16;
                    str6 = str17;
                    str8 = str19;
                    str9 = str20;
                    str10 = str21;
                    str11 = str22;
                    break;
                    break;
                case 7:
                    str8 = (String) this.c.fromJson(jsonReader);
                    str = str12;
                    str2 = str13;
                    str3 = str14;
                    str4 = str15;
                    str5 = str16;
                    str6 = str17;
                    str7 = str18;
                    str9 = str20;
                    str10 = str21;
                    str11 = str22;
                    break;
                case 8:
                    str9 = (String) this.c.fromJson(jsonReader);
                    str = str12;
                    str2 = str13;
                    str3 = str14;
                    str4 = str15;
                    str5 = str16;
                    str6 = str17;
                    str7 = str18;
                    str8 = str19;
                    str10 = str21;
                    str11 = str22;
                    break;
                case 9:
                    str10 = (String) this.c.fromJson(jsonReader);
                    str = str12;
                    str2 = str13;
                    str3 = str14;
                    str4 = str15;
                    str5 = str16;
                    str6 = str17;
                    str7 = str18;
                    str8 = str19;
                    str9 = str20;
                    str11 = str22;
                    break;
                case 10:
                    str11 = (String) this.c.fromJson(jsonReader);
                    str = str12;
                    str2 = str13;
                    str3 = str14;
                    str4 = str15;
                    str5 = str16;
                    str6 = str17;
                    str7 = str18;
                    str8 = str19;
                    str9 = str20;
                    str10 = str21;
                    break;
                default:
                    str = str12;
                    str2 = str13;
                    str3 = str14;
                    str4 = str15;
                    str5 = str16;
                    str6 = str17;
                    str7 = str18;
                    str8 = str19;
                    str9 = str20;
                    str10 = str21;
                    str11 = str22;
                    break;
            }
        }
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final void toJson(JsonWriter jsonWriter, SDKMetaDataRequest sDKMetaDataRequest) throws IOException {
        SDKMetaDataRequest sDKMetaDataRequest2 = sDKMetaDataRequest;
        jsonWriter.getClass();
        if (sDKMetaDataRequest2 == null) {
            j2b.o("value was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        jsonWriter.beginObject();
        jsonWriter.name("SDKHash");
        this.b.toJson(jsonWriter, sDKMetaDataRequest2.a);
        jsonWriter.name("Wrapper");
        this.b.toJson(jsonWriter, sDKMetaDataRequest2.b);
        jsonWriter.name("SDKVersion");
        this.b.toJson(jsonWriter, sDKMetaDataRequest2.c);
        jsonWriter.name("OSVersion");
        this.b.toJson(jsonWriter, sDKMetaDataRequest2.d);
        jsonWriter.name("Platform");
        this.b.toJson(jsonWriter, sDKMetaDataRequest2.e);
        jsonWriter.name("AppID");
        this.b.toJson(jsonWriter, sDKMetaDataRequest2.f);
        jsonWriter.name("DeviceModel");
        this.b.toJson(jsonWriter, sDKMetaDataRequest2.g);
        jsonWriter.name("UserUUID");
        this.c.toJson(jsonWriter, sDKMetaDataRequest2.f3081h);
        jsonWriter.name("ExternalUserUUID");
        this.c.toJson(jsonWriter, sDKMetaDataRequest2.f3082i);
        jsonWriter.name("RewardsConnectUUID");
        this.c.toJson(jsonWriter, sDKMetaDataRequest2.j);
        jsonWriter.name("DeviceID");
        this.c.toJson(jsonWriter, sDKMetaDataRequest2.k);
        jsonWriter.endObject();
    }

    public final String toString() {
        return AbstractC3009b.a("GeneratedJsonAdapter(SDKMetaDataRequest)", 40, "toString(...)");
    }
}
