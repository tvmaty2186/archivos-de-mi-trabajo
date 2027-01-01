package com.tapjoy;

import android.content.SharedPreferences;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/tapjoy/TJPreferencesMigration;", "", "Lcom/tapjoy/TJKeyValueStorage;", "tjKeyValueStorage", "Landroid/content/SharedPreferences;", "migratingPreferences", "", "", "migratingKeysMapping", "", "listOfDoubles", "<init>", "(Lcom/tapjoy/TJKeyValueStorage;Landroid/content/SharedPreferences;Ljava/util/Map;Ljava/util/List;)V", "", "migrateAllKeysIfExists", "()V", "TapjoySDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TJPreferencesMigration {
    public final TJKeyValueStorage a;
    public final SharedPreferences b;
    public final Map c;
    public final List d;

    public TJPreferencesMigration(@NotNull TJKeyValueStorage tJKeyValueStorage, @NotNull SharedPreferences sharedPreferences, @NotNull Map<String, String> map, @NotNull List<String> list) {
        tJKeyValueStorage.getClass();
        sharedPreferences.getClass();
        map.getClass();
        list.getClass();
        this.a = tJKeyValueStorage;
        this.b = sharedPreferences;
        this.c = map;
        this.d = list;
    }

    public final void a(String str, Object obj) {
        Object string;
        if (this.b.contains(str)) {
            if (obj instanceof Boolean) {
                string = Boolean.valueOf(this.b.getBoolean(str, false));
            } else if (obj instanceof Float) {
                string = Float.valueOf(this.b.getFloat(str, 0.0f));
            } else if (obj instanceof Integer) {
                string = Integer.valueOf(this.b.getInt(str, 0));
            } else if (obj instanceof Long) {
                string = Long.valueOf(this.b.getLong(str, 0L));
            } else {
                string = obj instanceof String ? this.b.getString(str, null) : null;
            }
            String str2 = (String) this.c.get(str);
            if (str2 == null) {
                str2 = str;
            }
            if (string != null) {
                try {
                    boolean zContains = this.d.contains(str);
                    TJKeyValueStorage tJKeyValueStorage = this.a;
                    if (zContains) {
                        tJKeyValueStorage.setValue(str2, Double.valueOf(Double.parseDouble(string.toString())));
                    } else {
                        tJKeyValueStorage.setValue(str2, string);
                    }
                } catch (IllegalArgumentException unused) {
                    TapjoyLog.d("Failed to migrate key: " + str);
                }
            }
            this.b.edit().remove(str).apply();
        }
    }

    public final void migrateAllKeysIfExists() {
        Map<String, ?> all = this.b.getAll();
        if (all != null) {
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                if (this.c.containsKey(entry.getKey())) {
                    String key = entry.getKey();
                    key.getClass();
                    a(key, entry.getValue());
                }
            }
        }
    }
}
