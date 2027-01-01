package io.adjoe.storage;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.ads.RequestConfiguration;
import com.tapjoy.TJKeyValueStorageKt;
import com.unity3d.ads.BuildConfig;
import io.adjoe.joshi.Joshi;
import io.adjoe.joshi.JsonAdapter;
import io.adjoe.joshi.Types;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogConfig;
import java.lang.reflect.ParameterizedType;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0019\n\u0002\u0010\u0011\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0011H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0012J \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0013H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0014J \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0015H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0016J \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0017H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0018J&\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0019H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u001aJ;\u0010\u001f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00028\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010 J;\u0010\u001f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00028\u00002\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!2\b\b\u0002\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010#J1\u0010$\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00028\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c¢\u0006\u0004\b$\u0010%J1\u0010$\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00028\u00002\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!¢\u0006\u0004\b$\u0010&JA\u0010)\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b)\u0010*J7\u0010+\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c¢\u0006\u0004\b+\u0010,J;\u0010.\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010'\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\b\b\u0002\u0010-\u001a\u00020\u0013¢\u0006\u0004\b.\u0010/J=\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000'\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000'¢\u0006\u0004\b.\u00101JG\u00104\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u0000022\f\u00103\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b4\u00105J=\u00106\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u0000022\f\u00103\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c¢\u0006\u0004\b6\u00107JA\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u0000\u0018\u000102\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\f\u00103\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\b\b\u0002\u0010-\u001a\u00020\u0013¢\u0006\u0004\b8\u00109JI\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u000002\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\f\u00103\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u000002¢\u0006\u0004\b8\u0010:J\u001a\u0010;\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b;\u0010<J \u0010;\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b;\u0010>J \u0010;\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u0011H\u0086\u0002¢\u0006\u0004\b;\u0010?J \u0010;\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u0013H\u0086\u0002¢\u0006\u0004\b;\u0010@J \u0010;\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u0015H\u0086\u0002¢\u0006\u0004\b;\u0010AJ \u0010;\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u0017H\u0086\u0002¢\u0006\u0004\b;\u0010BJ,\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00040\u00192\u0006\u0010\f\u001a\u00020\u00042\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00040\u0019H\u0086\u0002¢\u0006\u0004\b;\u0010CJ5\u0010D\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!2\b\b\u0002\u0010-\u001a\u00020\u0013¢\u0006\u0004\bD\u0010EJ1\u0010D\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!2\u0006\u00100\u001a\u00028\u0000¢\u0006\u0004\bD\u0010FJ5\u0010D\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\f\u0010G\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\b\b\u0002\u0010-\u001a\u00020\u0013¢\u0006\u0004\bD\u0010HJ1\u0010D\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\f\u0010G\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0006\u00100\u001a\u00028\u0000¢\u0006\u0004\bD\u0010IJ\u0015\u0010J\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\bJ\u0010KJ!\u0010N\u001a\u00020\u000e2\u0012\u0010M\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040L\"\u00020\u0004¢\u0006\u0004\bN\u0010OJ\u0013\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00040\u0019¢\u0006\u0004\bP\u0010QJ\u0015\u0010R\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\bR\u0010S¨\u0006T"}, d2 = {"Lio/adjoe/storage/Storage;", "", "Landroid/content/Context;", "context", "", "name", "Lio/adjoe/logger/LogConfig;", "logConfig", "Lio/adjoe/joshi/Joshi;", "joshi", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lio/adjoe/logger/LogConfig;Lio/adjoe/joshi/Joshi;)V", TJKeyValueStorageKt.KEY, "value", "", "set", "(Ljava/lang/String;Ljava/lang/String;)V", "", "(Ljava/lang/String;I)V", "", "(Ljava/lang/String;Z)V", "", "(Ljava/lang/String;F)V", "", "(Ljava/lang/String;J)V", "", "(Ljava/lang/String;Ljava/util/Set;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Ljava/lang/Class;", "type", "logErrors", "trySetObject", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;Z)V", "Lio/adjoe/joshi/JsonAdapter;", "jsonAdapter", "(Ljava/lang/String;Ljava/lang/Object;Lio/adjoe/joshi/JsonAdapter;Z)V", "setObject", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;)V", "(Ljava/lang/String;Ljava/lang/Object;Lio/adjoe/joshi/JsonAdapter;)V", "", "elementClass", "trySetObjectList", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Class;Z)V", "setObjectList", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Class;)V", "report", "getObjectList", "(Ljava/lang/String;Ljava/lang/Class;Z)Ljava/util/List;", BuildConfig.FLAVOR, "(Ljava/lang/String;Ljava/lang/Class;Ljava/util/List;)Ljava/util/List;", "", "valueClass", "trySetObjectMap", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/Class;Z)V", "setObjectMap", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/Class;)V", "getObjectMap", "(Ljava/lang/String;Ljava/lang/Class;Z)Ljava/util/Map;", "(Ljava/lang/String;Ljava/lang/Class;Ljava/util/Map;)Ljava/util/Map;", "get", "(Ljava/lang/String;)Ljava/lang/String;", "defaultValue", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "(Ljava/lang/String;I)I", "(Ljava/lang/String;Z)Z", "(Ljava/lang/String;F)F", "(Ljava/lang/String;J)J", "(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;", "getObject", "(Ljava/lang/String;Lio/adjoe/joshi/JsonAdapter;Z)Ljava/lang/Object;", "(Ljava/lang/String;Lio/adjoe/joshi/JsonAdapter;Ljava/lang/Object;)Ljava/lang/Object;", "objectClass", "(Ljava/lang/String;Ljava/lang/Class;Z)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;", "remove", "(Ljava/lang/String;)V", "", "keys", "removeKeys", "([Ljava/lang/String;)V", "getAllKeys", "()Ljava/util/Set;", "has", "(Ljava/lang/String;)Z", "storage_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Storage {
    public final Context a;
    public final String b;
    public final LogConfig c;
    public final Joshi d;
    public final Lazy e;

    public Storage(Context context, String str, LogConfig logConfig, Joshi joshi) {
        context.getClass();
        str.getClass();
        joshi.getClass();
        this.a = context;
        this.b = str;
        this.c = logConfig;
        this.d = joshi;
        this.e = kotlin.a.b(new a(this));
    }

    public static /* synthetic */ Object getObject$default(Storage storage, String str, JsonAdapter jsonAdapter, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        return storage.getObject(str, jsonAdapter, z);
    }

    public static /* synthetic */ List getObjectList$default(Storage storage, String str, Class cls, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        return storage.getObjectList(str, cls, z);
    }

    public static /* synthetic */ Map getObjectMap$default(Storage storage, String str, Class cls, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        return storage.getObjectMap(str, cls, z);
    }

    public static /* synthetic */ void trySetObject$default(Storage storage, String str, Object obj, Class cls, boolean z, int i2, Object obj2) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        storage.trySetObject(str, obj, (Class<Object>) cls, z);
    }

    public static /* synthetic */ void trySetObjectList$default(Storage storage, String str, List list, Class cls, boolean z, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        storage.trySetObjectList(str, list, cls, z);
    }

    public static /* synthetic */ void trySetObjectMap$default(Storage storage, String str, Map map, Class cls, boolean z, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        storage.trySetObjectMap(str, map, cls, z);
    }

    public final void a(String str, Pair pair, Exception exc) {
        LogConfig logConfig = this.c;
        if (logConfig == null) {
            return;
        }
        JoeLogger.Log logError = logConfig.getLogger().error(str);
        logError.withTag(this.c.getLogTag());
        logError.withData(pair);
        logError.withError(exc);
        logError.log();
    }

    public final Set<String> get(String key, Set<String> defaultValue) {
        key.getClass();
        defaultValue.getClass();
        Set<String> stringSet = ((SharedPreferences) this.e.getValue()).getStringSet(key, CollectionsKt.t0(defaultValue));
        return stringSet == null ? defaultValue : stringSet;
    }

    public final Set<String> getAllKeys() {
        return ((SharedPreferences) this.e.getValue()).getAll().keySet();
    }

    public final <T> T getObject(String key, Class<T> objectClass, T t) {
        T tFromJson;
        key.getClass();
        objectClass.getClass();
        try {
            String string = ((SharedPreferences) this.e.getValue()).getString(key, null);
            return (string == null || (tFromJson = new JsonAdapter.C30601(this.d.adapter((Class) objectClass)).fromJson(string)) == null) ? t : tFromJson;
        } catch (Exception e) {
            a("Cached object deserialization error", new Pair("Key", key), e);
            return t;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> List<T> getObjectList(String key, Class<T> elementClass, List<? extends T> list) {
        key.getClass();
        elementClass.getClass();
        list.getClass();
        try {
            String string = ((SharedPreferences) this.e.getValue()).getString(key, null);
            if (string != null) {
                ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(List.class, elementClass);
                Joshi joshi = this.d;
                joshi.getClass();
                List<T> list2 = (List) new JsonAdapter.C30601(joshi.adapter(parameterizedTypeNewParameterizedType, null)).fromJson(string);
                if (list2 != null) {
                    return list2;
                }
            }
            return list;
        } catch (Exception e) {
            a("Cached list deserialization error", new Pair("Key", key), e);
            return list;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> Map<String, T> getObjectMap(String key, Class<T> valueClass, Map<String, ? extends T> map) {
        key.getClass();
        valueClass.getClass();
        map.getClass();
        try {
            String string = ((SharedPreferences) this.e.getValue()).getString(key, null);
            if (string != null) {
                ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(Map.class, String.class, valueClass);
                Joshi joshi = this.d;
                joshi.getClass();
                Map<String, T> map2 = (Map) new JsonAdapter.C30601(joshi.adapter(parameterizedTypeNewParameterizedType, null)).fromJson(string);
                if (map2 != null) {
                    return map2;
                }
            }
            return map;
        } catch (Exception e) {
            a("Cached map deserialization error", new Pair("Key", key), e);
            return map;
        }
    }

    public final boolean has(String key) {
        key.getClass();
        return ((SharedPreferences) this.e.getValue()).contains(key);
    }

    public final void remove(String key) {
        key.getClass();
        ((SharedPreferences) this.e.getValue()).edit().remove(key).apply();
    }

    public final void removeKeys(String... keys) {
        keys.getClass();
        SharedPreferences.Editor editorEdit = ((SharedPreferences) this.e.getValue()).edit();
        for (String str : keys) {
            editorEdit.remove(str);
        }
        if (editorEdit.commit()) {
            return;
        }
        Pair pair = new Pair("Keys", keys);
        LogConfig logConfig = this.c;
        if (logConfig == null) {
            return;
        }
        JoeLogger.Log logWarn = logConfig.getLogger().warn("Error trying to remove stored data");
        logWarn.withTag(this.c.getLogTag());
        logWarn.withData(pair);
        logWarn.log();
    }

    public final void set(String key, Set<String> value) {
        key.getClass();
        value.getClass();
        ((SharedPreferences) this.e.getValue()).edit().putStringSet(key, CollectionsKt.t0(value)).apply();
    }

    public final <T> void setObject(String key, T value, Class<T> type) {
        key.getClass();
        type.getClass();
        set(key, this.d.adapter((Class) type).toJson(value));
    }

    public final <T> void setObjectList(String key, List<? extends T> value, Class<T> elementClass) {
        key.getClass();
        value.getClass();
        elementClass.getClass();
        ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(List.class, elementClass);
        Joshi joshi = this.d;
        joshi.getClass();
        set(key, joshi.adapter(parameterizedTypeNewParameterizedType, null).toJson(value));
    }

    public final <T> void setObjectMap(String key, Map<String, ? extends T> value, Class<T> valueClass) {
        key.getClass();
        value.getClass();
        valueClass.getClass();
        ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(Map.class, String.class, valueClass);
        Joshi joshi = this.d;
        joshi.getClass();
        set(key, joshi.adapter(parameterizedTypeNewParameterizedType, null).toJson(value));
    }

    public final <T> void trySetObject(String key, T value, Class<T> type, boolean logErrors) {
        key.getClass();
        type.getClass();
        try {
            set(key, this.d.adapter((Class) type).toJson(value));
        } catch (Exception e) {
            if (logErrors) {
                a("Object serialization error", new Pair("Key", key), e);
            }
        }
    }

    public final <T> void trySetObjectList(String key, List<? extends T> value, Class<T> elementClass, boolean logErrors) {
        key.getClass();
        value.getClass();
        elementClass.getClass();
        ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(List.class, elementClass);
        Joshi joshi = this.d;
        joshi.getClass();
        try {
            set(key, joshi.adapter(parameterizedTypeNewParameterizedType, null).toJson(value));
        } catch (Exception e) {
            if (logErrors) {
                a("List serialization error", new Pair("Key", key), e);
            }
        }
    }

    public final <T> void trySetObjectMap(String key, Map<String, ? extends T> value, Class<T> valueClass, boolean logErrors) {
        key.getClass();
        value.getClass();
        valueClass.getClass();
        ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(Map.class, String.class, valueClass);
        Joshi joshi = this.d;
        joshi.getClass();
        try {
            set(key, joshi.adapter(parameterizedTypeNewParameterizedType, null).toJson(value));
        } catch (Exception e) {
            if (logErrors) {
                a("Map serialization error", new Pair("Key", key), e);
            }
        }
    }

    public static /* synthetic */ void trySetObject$default(Storage storage, String str, Object obj, JsonAdapter jsonAdapter, boolean z, int i2, Object obj2) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        storage.trySetObject(str, obj, (JsonAdapter<Object>) jsonAdapter, z);
    }

    public static /* synthetic */ Object getObject$default(Storage storage, String str, Class cls, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        return storage.getObject(str, cls, z);
    }

    public final <T> void setObject(String key, T value, JsonAdapter<T> jsonAdapter) {
        key.getClass();
        jsonAdapter.getClass();
        set(key, jsonAdapter.toJson(value));
    }

    public final int get(String key, int defaultValue) {
        key.getClass();
        return ((SharedPreferences) this.e.getValue()).getInt(key, defaultValue);
    }

    public final long get(String key, long defaultValue) {
        key.getClass();
        return ((SharedPreferences) this.e.getValue()).getLong(key, defaultValue);
    }

    public final String get(String key) {
        key.getClass();
        return ((SharedPreferences) this.e.getValue()).getString(key, null);
    }

    public final void set(String key, int value) {
        key.getClass();
        ((SharedPreferences) this.e.getValue()).edit().putInt(key, value).apply();
    }

    public final String get(String key, String defaultValue) {
        key.getClass();
        defaultValue.getClass();
        String string = ((SharedPreferences) this.e.getValue()).getString(key, defaultValue);
        return string == null ? defaultValue : string;
    }

    public final void set(String key, long value) {
        key.getClass();
        ((SharedPreferences) this.e.getValue()).edit().putLong(key, value).apply();
    }

    public final float get(String key, float defaultValue) {
        key.getClass();
        return ((SharedPreferences) this.e.getValue()).getFloat(key, defaultValue);
    }

    public final void set(String key, String value) {
        key.getClass();
        value.getClass();
        ((SharedPreferences) this.e.getValue()).edit().putString(key, value).apply();
    }

    public final boolean get(String key, boolean defaultValue) {
        key.getClass();
        return ((SharedPreferences) this.e.getValue()).getBoolean(key, defaultValue);
    }

    public final void set(String key, float value) {
        key.getClass();
        ((SharedPreferences) this.e.getValue()).edit().putFloat(key, value).apply();
    }

    public final <T> void trySetObject(String key, T value, JsonAdapter<T> jsonAdapter, boolean logErrors) {
        key.getClass();
        jsonAdapter.getClass();
        try {
            set(key, jsonAdapter.toJson(value));
        } catch (Exception e) {
            if (logErrors) {
                a("Object serialization error", new Pair("Key", key), e);
            }
        }
    }

    public final void set(String key, boolean value) {
        key.getClass();
        ((SharedPreferences) this.e.getValue()).edit().putBoolean(key, value).apply();
    }

    public final <T> T getObject(String key, JsonAdapter<T> jsonAdapter, boolean report) {
        key.getClass();
        jsonAdapter.getClass();
        try {
            String string = ((SharedPreferences) this.e.getValue()).getString(key, null);
            if (string == null) {
                return null;
            }
            return jsonAdapter.fromJson(string);
        } catch (Exception e) {
            if (report) {
                a("Cached object deserialization error", new Pair("Key", key), e);
            }
            return null;
        }
    }

    public final <T> T getObject(String key, JsonAdapter<T> jsonAdapter, T t) {
        T tFromJson;
        key.getClass();
        jsonAdapter.getClass();
        try {
            String string = ((SharedPreferences) this.e.getValue()).getString(key, null);
            return (string == null || (tFromJson = jsonAdapter.fromJson(string)) == null) ? t : tFromJson;
        } catch (Exception e) {
            a("Cached object deserialization error", new Pair("Key", key), e);
            return t;
        }
    }

    public final <T> T getObject(String key, Class<T> objectClass, boolean report) {
        key.getClass();
        objectClass.getClass();
        try {
            String string = ((SharedPreferences) this.e.getValue()).getString(key, null);
            if (string == null) {
                return null;
            }
            return new JsonAdapter.C30601(this.d.adapter((Class) objectClass)).fromJson(string);
        } catch (Exception e) {
            if (report) {
                a("Cached object deserialization error", new Pair("Key", key), e);
            }
            return null;
        }
    }

    public final <T> List<T> getObjectList(String key, Class<T> elementClass, boolean report) {
        key.getClass();
        elementClass.getClass();
        try {
            String string = ((SharedPreferences) this.e.getValue()).getString(key, null);
            if (string == null) {
                return null;
            }
            ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(List.class, elementClass);
            Joshi joshi = this.d;
            joshi.getClass();
            return (List) new JsonAdapter.C30601(joshi.adapter(parameterizedTypeNewParameterizedType, null)).fromJson(string);
        } catch (Exception e) {
            if (report) {
                a("Cached list deserialization error", new Pair("Key", key), e);
            }
            return null;
        }
    }

    public final <T> Map<String, T> getObjectMap(String key, Class<T> valueClass, boolean report) {
        key.getClass();
        valueClass.getClass();
        try {
            String string = ((SharedPreferences) this.e.getValue()).getString(key, null);
            if (string == null) {
                return null;
            }
            ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(Map.class, String.class, valueClass);
            Joshi joshi = this.d;
            joshi.getClass();
            return (Map) new JsonAdapter.C30601(joshi.adapter(parameterizedTypeNewParameterizedType, null)).fromJson(string);
        } catch (Exception e) {
            if (report) {
                a("Cached map deserialization error", new Pair("Key", key), e);
            }
            return null;
        }
    }
}
