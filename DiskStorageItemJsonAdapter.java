package io.adjoe.logging.dto;

import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import defpackage.j2b;
import io.adjoe.foundation.AbstractC3009b;
import io.adjoe.joshi.Joshi;
import io.adjoe.joshi.JsonAdapter;
import io.adjoe.joshi.JsonReader;
import io.adjoe.joshi.JsonWriter;
import io.adjoe.joshi.Types;
import io.adjoe.joshi.internal.Util;
import io.adjoe.utils.Time;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/adjoe/logging/dto/DiskStorageItemJsonAdapter;", "Lio/adjoe/joshi/JsonAdapter;", "Lio/adjoe/logging/dto/DiskStorageItem;", "Lio/adjoe/joshi/Joshi;", "joshi", "<init>", "(Lio/adjoe/joshi/Joshi;)V", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DiskStorageItemJsonAdapter extends JsonAdapter<DiskStorageItem> {
    public final JsonReader.Options a;
    public final JsonAdapter b;
    public final JsonAdapter c;
    public final JsonAdapter d;
    public final JsonAdapter e;
    public final JsonAdapter f;
    public volatile Constructor g;

    public DiskStorageItemJsonAdapter(@NotNull Joshi joshi) {
        joshi.getClass();
        this.a = JsonReader.Options.INSTANCE.of("timestamp", AppLovinEventTypes.USER_COMPLETED_LEVEL, "message", "tags", "data", ErrorResponseData.JSON_ERROR_MESSAGE, "errorStackTrace");
        this.b = joshi.adapter(Time.class, "timestamp");
        this.c = joshi.adapter(Integer.TYPE, AppLovinEventTypes.USER_COMPLETED_LEVEL);
        this.d = joshi.adapter(String.class, "message");
        this.e = joshi.adapter(Types.newParameterizedType(List.class, String.class), "tags");
        this.f = joshi.adapter(String.class, "data");
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final DiskStorageItem fromJson(JsonReader jsonReader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, IOException, InvocationTargetException {
        jsonReader.getClass();
        jsonReader.beginObject();
        int i2 = -1;
        Time time = null;
        Integer num = null;
        String str = null;
        List list = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        while (jsonReader.hasNext()) {
            switch (jsonReader.selectName(this.a)) {
                case -1:
                    jsonReader.skipName();
                    jsonReader.skipValue();
                    break;
                case 0:
                    time = (Time) this.b.fromJson(jsonReader);
                    if (time == null) {
                        throw Util.unexpectedNull("timestamp", "timestamp", jsonReader);
                    }
                    i2 &= -2;
                    break;
                    break;
                case 1:
                    num = (Integer) this.c.fromJson(jsonReader);
                    if (num == null) {
                        throw Util.unexpectedNull(AppLovinEventTypes.USER_COMPLETED_LEVEL, AppLovinEventTypes.USER_COMPLETED_LEVEL, jsonReader);
                    }
                    break;
                    break;
                case 2:
                    str = (String) this.d.fromJson(jsonReader);
                    if (str == null) {
                        throw Util.unexpectedNull("message", "message", jsonReader);
                    }
                    break;
                    break;
                case 3:
                    list = (List) this.e.fromJson(jsonReader);
                    if (list == null) {
                        throw Util.unexpectedNull("tags", "tags", jsonReader);
                    }
                    i2 &= -9;
                    break;
                    break;
                case 4:
                    str2 = (String) this.f.fromJson(jsonReader);
                    i2 &= -17;
                    break;
                case 5:
                    str3 = (String) this.f.fromJson(jsonReader);
                    i2 &= -33;
                    break;
                case 6:
                    str4 = (String) this.f.fromJson(jsonReader);
                    i2 &= -65;
                    break;
            }
        }
        jsonReader.endObject();
        if (i2 == -122) {
            String str5 = str3;
            String str6 = str;
            time.getClass();
            if (num == null) {
                throw Util.missingProperty(AppLovinEventTypes.USER_COMPLETED_LEVEL, AppLovinEventTypes.USER_COMPLETED_LEVEL, jsonReader);
            }
            String str7 = str2;
            int iIntValue = num.intValue();
            if (str6 == null) {
                throw Util.missingProperty("message", "message", jsonReader);
            }
            list.getClass();
            return new DiskStorageItem(time, iIntValue, str6, list, str7, str5, str4);
        }
        String str8 = str2;
        String str9 = str3;
        String str10 = str;
        Constructor declaredConstructor = this.g;
        if (declaredConstructor == null) {
            Class cls = Integer.TYPE;
            cls.getClass();
            Class<?> cls2 = Util.DEFAULT_CONSTRUCTOR_MARKER;
            cls2.getClass();
            declaredConstructor = DiskStorageItem.class.getDeclaredConstructor(Time.class, cls, String.class, List.class, String.class, String.class, String.class, cls, cls2);
            this.g = declaredConstructor;
            declaredConstructor.getClass();
        }
        Constructor constructor = declaredConstructor;
        if (num == null) {
            throw Util.missingProperty(AppLovinEventTypes.USER_COMPLETED_LEVEL, AppLovinEventTypes.USER_COMPLETED_LEVEL, jsonReader);
        }
        if (str10 == null) {
            throw Util.missingProperty("message", "message", jsonReader);
        }
        Object objNewInstance = constructor.newInstance(time, num, str10, list, str8, str9, str4, Integer.valueOf(i2), null);
        objNewInstance.getClass();
        return (DiskStorageItem) objNewInstance;
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final void toJson(JsonWriter jsonWriter, DiskStorageItem diskStorageItem) throws IOException {
        DiskStorageItem diskStorageItem2 = diskStorageItem;
        jsonWriter.getClass();
        if (diskStorageItem2 == null) {
            j2b.o("value was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        jsonWriter.beginObject();
        jsonWriter.name("timestamp");
        this.b.toJson(jsonWriter, diskStorageItem2.a);
        jsonWriter.name(AppLovinEventTypes.USER_COMPLETED_LEVEL);
        this.c.toJson(jsonWriter, Integer.valueOf(diskStorageItem2.b));
        jsonWriter.name("message");
        this.d.toJson(jsonWriter, diskStorageItem2.c);
        jsonWriter.name("tags");
        this.e.toJson(jsonWriter, diskStorageItem2.d);
        jsonWriter.name("data");
        this.f.toJson(jsonWriter, diskStorageItem2.e);
        jsonWriter.name(ErrorResponseData.JSON_ERROR_MESSAGE);
        this.f.toJson(jsonWriter, diskStorageItem2.f);
        jsonWriter.name("errorStackTrace");
        this.f.toJson(jsonWriter, diskStorageItem2.g);
        jsonWriter.endObject();
    }

    public final String toString() {
        return AbstractC3009b.a("GeneratedJsonAdapter(DiskStorageItem)", 37, "toString(...)");
    }
}
