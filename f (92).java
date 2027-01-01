package com.moloco.sdk.internal.services.init;

import android.content.SharedPreferences;
import com.moloco.sdk.internal.MolocoLogger;
import defpackage.jl5;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f {
    public final SharedPreferences a;
    public final CoroutineContext b;

    public f(SharedPreferences sharedPreferences, CoroutineContext coroutineContext) {
        coroutineContext.getClass();
        this.a = sharedPreferences;
        this.b = coroutineContext;
    }

    public static final void a(f fVar, a aVar, SharedPreferences sharedPreferences) {
        fVar.getClass();
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "InitCacheImpl", "Performing migration for cache key: ".concat(aVar.a()), null, false, 12, null);
        String strA = aVar.a();
        String str = aVar.a;
        MolocoLogger.info$default(molocoLogger, "InitCacheImpl", "Migrating from v0 to v1 for cache key: ".concat(strA), null, false, 12, null);
        MolocoLogger.info$default(molocoLogger, "InitCacheImpl", "Total keys in cache: " + sharedPreferences.getAll().size(), null, false, 12, null);
        Map<String, ?> all = sharedPreferences.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            key.getClass();
            List listSplit$default = StringsKt__StringsKt.split$default(key, new String[]{"___"}, false, 0, 6, null);
            if (Intrinsics.b(CollectionsKt.firstOrNull(listSplit$default), str) && Intrinsics.b(CollectionsKt.W(listSplit$default), "v0")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger2, "InitCacheImpl", "Number of existing V0 keys in cache: " + linkedHashMap.size(), null, false, 12, null);
        if (linkedHashMap.isEmpty()) {
            MolocoLogger.info$default(molocoLogger2, "InitCacheImpl", jl5.h("No v0 cache keys found for migration for appKey: ", str), null, false, 12, null);
            return;
        }
        MolocoLogger.info$default(molocoLogger2, "InitCacheImpl", "Found v0 cache key: " + ((String) CollectionsKt.O(linkedHashMap.keySet())) + ", migrating to new key: " + aVar.a(), null, false, 12, null);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.getClass();
        String strA2 = aVar.a();
        Object objO = CollectionsKt.O(linkedHashMap.values());
        editorEdit.putString(strA2, objO instanceof String ? (String) objO : null);
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            editorEdit.remove((String) ((Map.Entry) it.next()).getKey());
        }
        editorEdit.commit();
    }
}
