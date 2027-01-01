package com.newleaf.app.android.victor.cmsrn.manifest;

import com.crazymaple.common.base.AppConfig;
import com.google.gson.Gson;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.dd1;
import defpackage.dv9;
import defpackage.f6c;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.l8c;
import defpackage.m55;
import defpackage.px8;
import defpackage.rv;
import defpackage.t76;
import defpackage.tm3;
import defpackage.y02;
import defpackage.yz0;
import defpackage.z46;
import defpackage.zy5;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.Charsets;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b {
    public static final b a = new b();
    public static final Gson b = new Gson();
    public static volatile Map c = kotlin.collections.b.d();
    public static final kotlinx.coroutines.sync.a d = rv.a();
    public static volatile boolean e;

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(b bVar, ContinuationImpl continuationImpl) {
        ManifestCache$ensureHydrated$1 manifestCache$ensureHydrated$1;
        Mutex mutex;
        bVar.getClass();
        if (continuationImpl instanceof ManifestCache$ensureHydrated$1) {
            manifestCache$ensureHydrated$1 = (ManifestCache$ensureHydrated$1) continuationImpl;
            int i2 = manifestCache$ensureHydrated$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                manifestCache$ensureHydrated$1.label = i2 - Integer.MIN_VALUE;
            } else {
                manifestCache$ensureHydrated$1 = new ManifestCache$ensureHydrated$1(bVar, continuationImpl);
            }
        } else {
            manifestCache$ensureHydrated$1 = new ManifestCache$ensureHydrated$1(bVar, continuationImpl);
        }
        Object obj = manifestCache$ensureHydrated$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = manifestCache$ensureHydrated$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            if (e) {
                return Unit.a;
            }
            kotlinx.coroutines.sync.a aVar = d;
            manifestCache$ensureHydrated$1.L$0 = aVar;
            manifestCache$ensureHydrated$1.I$0 = 0;
            manifestCache$ensureHydrated$1.label = 1;
            if (aVar.a(manifestCache$ensureHydrated$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = aVar;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mutex = (Mutex) manifestCache$ensureHydrated$1.L$0;
            kotlin.b.b(obj);
        }
        try {
            c();
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            mutex.b(null);
        }
    }

    public static final void b(Map map) {
        Object objH;
        File file = new File(new File(AppConfig.INSTANCE.getApplication().getFilesDir(), "cmsrn"), "manifest_cache.json");
        File file2 = new File(file.getParentFile(), yz0.h(".", file.getName(), ".tmp"));
        try {
            px8 px8Var = Result.Companion;
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream, Charsets.UTF_8);
                outputStreamWriter.write(b.toJson(CollectionsKt.q0(map.values())));
                outputStreamWriter.flush();
                fileOutputStream.getFD().sync();
                Unit unit = Unit.a;
                fileOutputStream.close();
                if (!file2.renameTo(file)) {
                    throw new IllegalStateException(("atomic rename failed: " + file2 + " -> " + file).toString());
                }
                objH = Result.m806constructorimpl(Unit.a);
                Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
                if (thM809exceptionOrNullimpl != null) {
                    file2.delete();
                    zy5.a.e("CMSRN-ManifestCache", jl5.h("flush mirror failed: ", thM809exceptionOrNullimpl.getMessage()));
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th3);
        }
    }

    public static void c() {
        Object objH;
        Map mapD;
        if (e) {
            return;
        }
        File file = new File(new File(AppConfig.INSTANCE.getApplication().getFilesDir(), "cmsrn"), "manifest_cache.json");
        if (file.exists()) {
            try {
                px8 px8Var = Result.Companion;
                List<ManifestEntry> list = (List) b.fromJson(tm3.e(file, Charsets.UTF_8), new z46().getType());
                if (list == null) {
                    list = EmptyList.INSTANCE;
                }
                ArrayList arrayList = new ArrayList(list.size());
                ArrayList arrayList2 = new ArrayList();
                for (ManifestEntry manifestEntry : list) {
                    String strInvalidCoreReason = manifestEntry.invalidCoreReason();
                    if (strInvalidCoreReason == null) {
                        arrayList.add(manifestEntry);
                    } else {
                        arrayList2.add(new Pair(manifestEntry, strInvalidCoreReason));
                    }
                }
                if (!arrayList2.isEmpty()) {
                    d("readMirror", arrayList2);
                }
                int iB = t76.b(dd1.o(arrayList, 10));
                if (iB < 16) {
                    iB = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iB);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    linkedHashMap.put(((ManifestEntry) obj).getName(), obj);
                }
                objH = Result.m806constructorimpl(linkedHashMap);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
            if (thM809exceptionOrNullimpl != null) {
                zy5.a.e("CMSRN-ManifestCache", jl5.h("readMirror failed: ", thM809exceptionOrNullimpl.getMessage()));
                objH = kotlin.collections.b.d();
            }
            mapD = (Map) objH;
        } else {
            mapD = kotlin.collections.b.d();
        }
        if (!mapD.isEmpty()) {
            HashMap map = new HashMap(mapD);
            map.putAll(c);
            c = map;
            zy5.a.f("CMSRN-ManifestCache", dv9.h("hydrate from mirror loaded=", mapD.size()));
        }
        e = true;
    }

    public static void d(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            ManifestEntry manifestEntry = (ManifestEntry) pair.component1();
            String str2 = (String) pair.component2();
            String name = manifestEntry.getName();
            String version = manifestEntry.getVersion();
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" reject invalid entry name=");
            sb.append(name);
            sb.append(" version=");
            sb.append(version);
            zy5.a.h("CMSRN-ManifestCache", dv9.l(sb, " reason=", str2));
        }
        Pair pair2 = (Pair) CollectionsKt.P(list);
        f6c.M("MANIFEST_ENTRY_INVALID", kotlin.collections.b.h(new Pair(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, str), new Pair("count", Integer.valueOf(list.size())), new Pair("name", ((ManifestEntry) pair2.component1()).getName()), new Pair("reason", (String) pair2.component2())));
    }
}
