package com.vungle.ads.internal.persistence;

import com.tapjoy.TJKeyValueStorageKt;
import com.vungle.ads.internal.executor.j;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.n;
import defpackage.ld2;
import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0005J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/vungle/ads/internal/persistence/FilePreferences;", "", "", TJKeyValueStorageKt.KEY, "getString", "com/vungle/ads/internal/persistence/a", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
public final class FilePreferences {
    public static final a d = new a();
    public static final ConcurrentHashMap e = new ConcurrentHashMap();
    public final Executor a;
    public final File b;
    public final ConcurrentHashMap c;

    public FilePreferences(j jVar, PathProvider pathProvider, String str) throws Throwable {
        this.a = jVar;
        File file = new File(pathProvider.a(), str);
        this.b = file;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.c = concurrentHashMap;
        Object objC = n.c(file);
        if (objC instanceof HashMap) {
            concurrentHashMap.putAll((HashMap) objC);
        }
    }

    public final int a(String str, int i2) {
        str.getClass();
        Object obj = this.c.get(str);
        return obj instanceof Integer ? ((Number) obj).intValue() : i2;
    }

    public final void b() {
        HashMap map = new HashMap(this.c);
        this.a.execute(new ld2(20, this.b, map));
    }

    public final String c() {
        Object obj = this.c.get("previous_tcf_token");
        return obj instanceof String ? (String) obj : "";
    }

    @Nullable
    public final String getString(@NotNull String key) {
        key.getClass();
        Object obj = this.c.get(key);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static final void a(File file, Serializable serializable) {
        file.getClass();
        serializable.getClass();
        n.a(file, serializable);
    }

    public final FilePreferences a(boolean z, String str) {
        str.getClass();
        this.c.put(str, Boolean.valueOf(z));
        return this;
    }

    public final FilePreferences b(String str, int i2) {
        str.getClass();
        this.c.put(str, Integer.valueOf(i2));
        return this;
    }

    public final Boolean a(String str) {
        str.getClass();
        Object obj = this.c.get(str);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        return null;
    }

    public final FilePreferences b(String str, long j) {
        str.getClass();
        this.c.put(str, Long.valueOf(j));
        return this;
    }

    public final FilePreferences a(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.c.put(str, str2);
        return this;
    }

    public final long a(String str, long j) {
        str.getClass();
        Object obj = this.c.get(str);
        return obj instanceof Long ? ((Number) obj).longValue() : j;
    }

    public /* synthetic */ FilePreferences(j jVar, PathProvider pathProvider, String str, int i2) {
        this(jVar, pathProvider, str);
    }
}
