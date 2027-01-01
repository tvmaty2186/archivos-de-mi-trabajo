package com.vungle.ads.internal.downloader;

import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.u;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.js1;
import defpackage.px8;
import defpackage.qub;
import defpackage.y02;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class t {
    public final com.vungle.ads.internal.executor.a a;
    public final PathProvider b;
    public final ReentrantLock c;
    public final AtomicBoolean d;
    public volatile boolean e;
    public final LinkedHashSet f;
    public volatile i g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile i f2509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f2510i;

    public t(com.vungle.ads.internal.executor.a aVar, PathProvider pathProvider) {
        aVar.getClass();
        pathProvider.getClass();
        this.a = aVar;
        this.b = pathProvider;
        this.c = new ReentrantLock();
        this.d = new AtomicBoolean(false);
        this.f = new LinkedHashSet();
        this.f2510i = new HashMap();
    }

    public final void a(String str, String str2, k kVar, Function0 function0, Function1 function1) {
        boolean z = u.a;
        com.vungle.ads.internal.util.t.a("TemplateDownloadManager", "Requesting template: " + str);
        if (this.e) {
            px8 px8Var = Result.Companion;
            function1.invoke(Result.m805boximpl(Result.m806constructorimpl(new Result.Failure(new Exception("TemplateDownloadManager is stopped")))));
            return;
        }
        File file = new File(str2);
        String name = file.getName();
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            boolean z2 = true;
            boolean z3 = false;
            if (this.e) {
                z3 = false;
            } else {
                LinkedHashSet linkedHashSet = this.f;
                name.getClass();
                linkedHashSet.add(name);
                if (file.exists()) {
                    z3 = true;
                } else {
                    List list = (List) this.f2510i.get(str);
                    if (list != null) {
                        list.add(function1);
                    } else {
                        this.f2510i.put(str, cd1.k(function1));
                        z3 = true;
                        z2 = false;
                    }
                }
                z2 = false;
            }
            if (z2) {
                px8 px8Var2 = Result.Companion;
                function1.invoke(Result.m805boximpl(Result.m806constructorimpl(new Result.Failure(new Exception("TemplateDownloadManager is stopped")))));
                return;
            }
            if (z3) {
                AnalyticsClient.a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.VM_TEMPLATE_CACHE_HIT, 1L, null, str, 4);
                com.vungle.ads.internal.util.t.a("TemplateDownloadManager", "Template cache hit: " + str);
                function1.invoke(Result.m805boximpl(Result.m806constructorimpl(file)));
                return;
            }
            if (z3) {
                com.vungle.ads.internal.util.t.a("TemplateDownloadManager", "Starting template download: " + str);
                i iVar = (i) function0.invoke();
                if (iVar == null) {
                    ReentrantLock reentrantLock2 = this.c;
                    reentrantLock2.lock();
                    try {
                        Object obj = (List) this.f2510i.remove(str);
                        if (obj == null) {
                            obj = EmptyList.INSTANCE;
                        }
                        Pair pair = new Pair(obj, Boolean.valueOf(this.e));
                        reentrantLock2.unlock();
                        List list2 = (List) pair.component1();
                        px8 px8Var3 = Result.Companion;
                        Object objD = qub.d(new Exception("TemplateDownloadManager is stopped"));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            ((Function1) it.next()).invoke(Result.m805boximpl(objD));
                        }
                        return;
                    } catch (Throwable th) {
                        reentrantLock2.unlock();
                        throw th;
                    }
                }
                File file2 = new File(com.iab.omid.library.vungle.d.a(str2, ".tmp"));
                try {
                    String absolutePath = file2.getAbsolutePath();
                    absolutePath.getClass();
                    iVar.a(new l(kVar, new com.vungle.ads.internal.model.b(str, absolutePath)), new s(str, this, file2, str2));
                } catch (Exception e) {
                    ReentrantLock reentrantLock3 = this.c;
                    reentrantLock3.lock();
                    try {
                        Object obj2 = (List) this.f2510i.remove(str);
                        if (obj2 == null) {
                            obj2 = EmptyList.INSTANCE;
                        }
                        Pair pair2 = new Pair(obj2, Boolean.valueOf(this.e));
                        reentrantLock3.unlock();
                        List list3 = (List) pair2.component1();
                        boolean zBooleanValue = ((Boolean) pair2.component2()).booleanValue();
                        boolean z4 = u.a;
                        StringBuilder sbO = js1.o("Failed to start template download: ", str, ", error: ");
                        sbO.append(e.getMessage());
                        com.vungle.ads.internal.util.t.b("TemplateDownloadManager", sbO.toString());
                        if (zBooleanValue) {
                            return;
                        }
                        px8 px8Var4 = Result.Companion;
                        Object objD2 = qub.d(e);
                        Iterator it2 = list3.iterator();
                        while (it2.hasNext()) {
                            ((Function1) it2.next()).invoke(Result.m805boximpl(objD2));
                        }
                    } catch (Throwable th2) {
                        reentrantLock3.unlock();
                        throw th2;
                    }
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void b(Map map) throws IOException {
        String canonicalPath;
        File file;
        String canonicalPath2;
        map.getClass();
        if (map.isEmpty() || this.e) {
            return;
        }
        File vmDir = this.b.getVmDir();
        try {
            canonicalPath = vmDir.getCanonicalPath();
        } catch (IOException unused) {
            canonicalPath = null;
        }
        Iterator it = CollectionsKt.l0(CollectionsKt.i0(map.entrySet(), new q()), 10).iterator();
        while (it.hasNext()) {
            String str = (String) ((Map.Entry) it.next()).getKey();
            if (this.e) {
                return;
            }
            str.getClass();
            vmDir.getClass();
            String strA = a(str);
            if (strA == null) {
                file = null;
            } else {
                file = new File(vmDir, strA);
                if (canonicalPath == null) {
                    try {
                        canonicalPath2 = vmDir.getCanonicalPath();
                    } catch (IOException e) {
                        boolean z = u.a;
                        StringBuilder sbO = js1.o("Failed to resolve canonical path for template: ", strA, ", error: ");
                        sbO.append(e.getMessage());
                        com.vungle.ads.internal.util.t.b("TemplateDownloadManager", sbO.toString());
                    }
                } else {
                    canonicalPath2 = canonicalPath;
                }
                String canonicalPath3 = file.getCanonicalPath();
                canonicalPath3.getClass();
                canonicalPath2.getClass();
                if (!kotlin.text.d.y(canonicalPath3, canonicalPath2, false)) {
                    boolean z2 = u.a;
                    com.vungle.ads.internal.util.t.b("TemplateDownloadManager", "Template file path escapes vmDir: " + strA);
                    file = null;
                }
            }
            if (file != null) {
                boolean z3 = u.a;
                com.vungle.ads.internal.util.t.a("TemplateDownloadManager", "Pre-downloading template: ".concat(str));
                String absolutePath = file.getAbsolutePath();
                absolutePath.getClass();
                a(str, absolutePath, k.LOWEST, new o(this), new r(str));
            }
        }
    }

    public static String a(String str) {
        Object objH;
        str.getClass();
        try {
            px8 px8Var = Result.Companion;
            String path = new URI(str).getPath();
            path.getClass();
            List listD0 = StringsKt.d0(StringsKt.y0(path, '/'), new char[]{'/'}, 6);
            objH = Result.m806constructorimpl(listD0.size() >= 2 ? CollectionsKt.U(CollectionsKt.m0(listD0), "_", null, null, null, 62) : null);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        return (String) (Result.m812isFailureimpl(objH) ? null : objH);
    }

    public final void a(Set set) {
        set.getClass();
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.f.addAll(set);
        } finally {
            reentrantLock.unlock();
        }
    }

    public static void a(t tVar, String str, String str2, com.vungle.ads.internal.load.d dVar) {
        k kVar = k.CRITICAL;
        tVar.getClass();
        str.getClass();
        str2.getClass();
        kVar.getClass();
        dVar.getClass();
        tVar.a(str, str2, kVar, new p(tVar), dVar);
    }

    public final void a(Map map) {
        if (map == null || map.isEmpty() || this.e) {
            return;
        }
        if (!this.d.compareAndSet(false, true)) {
            boolean z = u.a;
            com.vungle.ads.internal.util.t.a("TemplateDownloadManager", "Initial template cleanup already performed this session, skipping");
            return;
        }
        File[] fileArrListFiles = this.b.getVmDir().listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (this.e) {
                return;
            }
            String name = file.getName();
            name.getClass();
            if (kotlin.text.d.o(name, ".html", false) && StringsKt.N(name, '_') && file.isFile()) {
                ReentrantLock reentrantLock = this.c;
                reentrantLock.lock();
                try {
                    if (!this.f.contains(file.getName())) {
                        try {
                            if (file.delete()) {
                                boolean z2 = u.a;
                                com.vungle.ads.internal.util.t.a("TemplateDownloadManager", "Removed expired template: " + file.getName());
                            } else {
                                boolean z3 = u.a;
                                com.vungle.ads.internal.util.t.b("TemplateDownloadManager", "Failed to delete expired template: " + file.getName());
                            }
                        } catch (Exception e) {
                            boolean z4 = u.a;
                            com.vungle.ads.internal.util.t.b("TemplateDownloadManager", "Error deleting expired template: " + file.getName() + ", error: " + e.getMessage());
                        }
                    }
                    Unit unit = Unit.a;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
        }
    }

    public final void a() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            i iVar = this.g;
            if (iVar != null) {
                iVar.a();
            }
            i iVar2 = this.f2509h;
            if (iVar2 != null) {
                iVar2.a();
            }
            this.g = null;
            this.f2509h = null;
            Collection collectionValues = this.f2510i.values();
            collectionValues.getClass();
            ArrayList arrayListP = dd1.p(collectionValues);
            this.f2510i.clear();
            this.f.clear();
            this.e = true;
            Unit unit = Unit.a;
            reentrantLock.unlock();
            px8 px8Var = Result.Companion;
            Object objD = qub.d(new Exception("TemplateDownloadManager is stopped"));
            int size = arrayListP.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListP.get(i2);
                i2++;
                ((Function1) obj).invoke(Result.m805boximpl(objD));
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
