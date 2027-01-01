package com.newleaf.app.android.victor.cmsrn.manifest;

import android.os.SystemClock;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import com.newleaf.app.android.victor.cmsrn.bundle.i;
import defpackage.au0;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.m55;
import defpackage.n39;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.px8;
import defpackage.t76;
import defpackage.u82;
import defpackage.y02;
import defpackage.yzb;
import defpackage.zt0;
import defpackage.zy5;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c {
    public static final c a = new c();
    public static volatile d b = new d();
    public static final ConcurrentHashMap.KeySetView c = ConcurrentHashMap.newKeySet();

    /* JADX WARN: Code duplicated, block: B:101:0x0220  */
    /* JADX WARN: Code duplicated, block: B:102:0x022a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0101  */
    /* JADX WARN: Code duplicated, block: B:43:0x0105  */
    /* JADX WARN: Code duplicated, block: B:44:0x0117  */
    /* JADX WARN: Code duplicated, block: B:47:0x011e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0120  */
    /* JADX WARN: Code duplicated, block: B:64:0x0156  */
    /* JADX WARN: Code duplicated, block: B:66:0x0159  */
    /* JADX WARN: Code duplicated, block: B:69:0x0181  */
    /* JADX WARN: Code duplicated, block: B:72:0x0187  */
    /* JADX WARN: Code duplicated, block: B:74:0x0191 A[PHI: r0 r1 r4 r6 r9 r12 r13 r15
      0x0191: PHI (r0v21 java.lang.String) = (r0v15 java.lang.String), (r0v33 java.lang.String) binds: [B:65:0x0157, B:73:0x018c] A[DONT_GENERATE, DONT_INLINE]
      0x0191: PHI (r1v8 long) = (r1v6 long), (r1v13 long) binds: [B:65:0x0157, B:73:0x018c] A[DONT_GENERATE, DONT_INLINE]
      0x0191: PHI (r4v12 java.lang.String) = (r4v9 java.lang.String), (r4v21 java.lang.String) binds: [B:65:0x0157, B:73:0x018c] A[DONT_GENERATE, DONT_INLINE]
      0x0191: PHI (r6v8 java.lang.Object) = (r6v6 java.lang.Object), (r6v11 java.lang.Object) binds: [B:65:0x0157, B:73:0x018c] A[DONT_GENERATE, DONT_INLINE]
      0x0191: PHI (r9v7 com.newleaf.app.android.victor.cmsrn.manifest.ManifestFetch) = 
      (r9v4 com.newleaf.app.android.victor.cmsrn.manifest.ManifestFetch)
      (r9v9 com.newleaf.app.android.victor.cmsrn.manifest.ManifestFetch)
     binds: [B:65:0x0157, B:73:0x018c] A[DONT_GENERATE, DONT_INLINE]
      0x0191: PHI (r12v7 com.newleaf.app.android.victor.cmsrn.manifest.ManifestEntry) = 
      (r12v5 com.newleaf.app.android.victor.cmsrn.manifest.ManifestEntry)
      (r12v9 com.newleaf.app.android.victor.cmsrn.manifest.ManifestEntry)
     binds: [B:65:0x0157, B:73:0x018c] A[DONT_GENERATE, DONT_INLINE]
      0x0191: PHI (r13v6 java.lang.String) = (r13v3 java.lang.String), (r13v9 java.lang.String) binds: [B:65:0x0157, B:73:0x018c] A[DONT_GENERATE, DONT_INLINE]
      0x0191: PHI (r15v11 com.newleaf.app.android.victor.cmsrn.manifest.ManifestEntry) = 
      (r15v2 com.newleaf.app.android.victor.cmsrn.manifest.ManifestEntry)
      (r15v12 com.newleaf.app.android.victor.cmsrn.manifest.ManifestEntry)
     binds: [B:65:0x0157, B:73:0x018c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x0193  */
    /* JADX WARN: Code duplicated, block: B:77:0x019f  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:87:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.newleaf.app.android.victor.cmsrn.manifest.ManifestEntry] */
    /* JADX WARN: Type inference failed for: r5v5 */
    public static final Object a(c cVar, String str, String str2, ManifestEntry manifestEntry, ContinuationImpl continuationImpl) throws Throwable {
        ManifestClient$fetchAndCache$1 manifestClient$fetchAndCache$1;
        c cVar2;
        long jElapsedRealtime;
        ManifestEntry manifestEntry2;
        String str3;
        String str4;
        String str5;
        long j;
        Object objH;
        String str6;
        ManifestEntry manifestEntry3;
        Throwable thM809exceptionOrNullimpl;
        Object obj;
        ManifestFetch manifestFetch;
        ManifestEntry manifestEntry4;
        Object objS;
        String str7;
        ManifestFetch manifestFetch2;
        String str8;
        ManifestEntry manifestEntry5;
        String str9;
        List<ManifestEntry> entries;
        Object next;
        String str10;
        int i2;
        int i3;
        LinkedHashMap linkedHashMapI;
        Set<String> set;
        String str11 = str;
        String str12 = str2;
        cVar.getClass();
        if (continuationImpl instanceof ManifestClient$fetchAndCache$1) {
            manifestClient$fetchAndCache$1 = (ManifestClient$fetchAndCache$1) continuationImpl;
            int i4 = manifestClient$fetchAndCache$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                manifestClient$fetchAndCache$1.label = i4 - Integer.MIN_VALUE;
                cVar2 = cVar;
            } else {
                cVar2 = cVar;
                manifestClient$fetchAndCache$1 = new ManifestClient$fetchAndCache$1(cVar2, continuationImpl);
            }
        } else {
            cVar2 = cVar;
            manifestClient$fetchAndCache$1 = new ManifestClient$fetchAndCache$1(cVar2, continuationImpl);
        }
        Object objS2 = manifestClient$fetchAndCache$1.result;
        ManifestEntry coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i5 = manifestClient$fetchAndCache$1.label;
        try {
            if (i5 == 0) {
                kotlin.b.b(objS2);
                jElapsedRealtime = SystemClock.elapsedRealtime();
                Regex regex = au0.d;
                yzb.F("rn_manifest_fetch_count", t76.c(new Pair("bundleName", n39.u(str, str2))));
                String strU = n39.u(str, str2);
                try {
                    px8 px8Var = Result.Companion;
                    d dVar = b;
                    manifestClient$fetchAndCache$1.L$0 = str11;
                    manifestClient$fetchAndCache$1.L$1 = str12;
                    manifestEntry2 = manifestEntry;
                    try {
                        manifestClient$fetchAndCache$1.L$2 = manifestEntry2;
                        manifestClient$fetchAndCache$1.L$3 = strU;
                        manifestClient$fetchAndCache$1.L$4 = SpillingKt.nullOutSpilledVariable(cVar2);
                        manifestClient$fetchAndCache$1.J$0 = jElapsedRealtime;
                        manifestClient$fetchAndCache$1.I$0 = 0;
                        manifestClient$fetchAndCache$1.label = 1;
                        dVar.getClass();
                        pa2 pa2Var = ow2.a;
                        objS2 = ki1.S(u82.b, new NetworkManifestSource$fetch$2(str11, str12, dVar, null), manifestClient$fetchAndCache$1);
                        if (objS2 != coroutine_suspended) {
                            str3 = strU;
                            str4 = str11;
                            str5 = str12;
                            j = jElapsedRealtime;
                        }
                    } catch (Throwable th) {
                        th = th;
                        str3 = strU;
                        px8 px8Var2 = Result.Companion;
                        objH = y02.h(th);
                        str6 = str12;
                        str4 = str11;
                        j = jElapsedRealtime;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    manifestEntry2 = manifestEntry;
                }
                return coroutine_suspended;
            }
            if (i5 == 1) {
                j = manifestClient$fetchAndCache$1.J$0;
                str3 = (String) manifestClient$fetchAndCache$1.L$3;
                ManifestEntry manifestEntry6 = (ManifestEntry) manifestClient$fetchAndCache$1.L$2;
                str5 = (String) manifestClient$fetchAndCache$1.L$1;
                str4 = (String) manifestClient$fetchAndCache$1.L$0;
                try {
                    kotlin.b.b(objS2);
                    manifestEntry2 = manifestEntry6;
                } catch (Throwable th3) {
                    th = th3;
                    manifestEntry2 = manifestEntry6;
                    long j2 = j;
                    str12 = str5;
                    str11 = str4;
                    jElapsedRealtime = j2;
                    px8 px8Var3 = Result.Companion;
                    objH = y02.h(th);
                    str6 = str12;
                    str4 = str11;
                    j = jElapsedRealtime;
                    manifestEntry3 = manifestEntry2;
                    thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
                    if (thM809exceptionOrNullimpl != null) {
                        if (!(thM809exceptionOrNullimpl instanceof CancellationException)) {
                            throw thM809exceptionOrNullimpl;
                        }
                        zy5.a.e("CMSRN-ManifestClient", jl5.h("fetch failed: ", thM809exceptionOrNullimpl.getMessage()));
                    }
                    if (Result.m812isFailureimpl(objH)) {
                        obj = null;
                    } else {
                        obj = objH;
                    }
                    manifestFetch = (ManifestFetch) obj;
                    if (manifestFetch != null) {
                        manifestEntry4 = null;
                    } else {
                        manifestEntry4 = null;
                    }
                    if (manifestEntry4 != null) {
                        b bVar = b.a;
                        manifestClient$fetchAndCache$1.L$0 = str4;
                        manifestClient$fetchAndCache$1.L$1 = str6;
                        manifestClient$fetchAndCache$1.L$2 = manifestEntry3;
                        manifestClient$fetchAndCache$1.L$3 = str3;
                        manifestClient$fetchAndCache$1.L$4 = objH;
                        manifestClient$fetchAndCache$1.L$5 = manifestFetch;
                        manifestClient$fetchAndCache$1.L$6 = manifestEntry4;
                        manifestClient$fetchAndCache$1.J$0 = j;
                        manifestClient$fetchAndCache$1.label = 2;
                        pa2 pa2Var2 = ow2.a;
                        objS = ki1.S(u82.b, new ManifestCache$upsert$2(manifestEntry4, null), manifestClient$fetchAndCache$1);
                        if (objS != m55.getCOROUTINE_SUSPENDED()) {
                            objS = Unit.a;
                        }
                        if (objS != coroutine_suspended) {
                            str7 = str3;
                            manifestFetch2 = manifestFetch;
                            str8 = str4;
                            manifestEntry5 = manifestEntry4;
                            str9 = str6;
                            manifestEntry4 = manifestEntry5;
                            manifestFetch = manifestFetch2;
                            str3 = str7;
                            str6 = str9;
                            str4 = str8;
                            if (manifestFetch != null) {
                                set = manifestFetch.getToDelete().get(str3);
                                if (set == null) {
                                    set = EmptySet.INSTANCE;
                                }
                                if (!set.isEmpty()) {
                                    Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                                    com.newleaf.app.android.victor.util.c.a(new ManifestClient$purgeAsync$1(str4, str6, set, null));
                                }
                            }
                            if (manifestEntry4 == null) {
                                coroutine_suspended = manifestEntry3;
                            } else {
                                coroutine_suspended = manifestEntry4;
                            }
                            boolean zM813isSuccessimpl = Result.m813isSuccessimpl(objH);
                            if (manifestEntry4 != null) {
                                str10 = "network";
                            } else if (coroutine_suspended != 0) {
                                str10 = "cache";
                            } else {
                                str10 = "none";
                            }
                            Regex regex2 = au0.d;
                            Pair pair = new Pair("bundleName", n39.u(str4, str6));
                            if (manifestEntry4 != null) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            Pair pair2 = new Pair("success", Boxing.boxInt(i2));
                            Pair pair3 = new Pair("networkSuccess", Boxing.boxInt(zM813isSuccessimpl ? 1 : 0));
                            if (coroutine_suspended != 0) {
                                i3 = 1;
                            } else {
                                i3 = 0;
                            }
                            linkedHashMapI = kotlin.collections.b.i(pair, pair2, pair3, new Pair("available", Boxing.boxInt(i3)), new Pair("entryFrom", str10), new Pair("cost", Boxing.boxLong(SystemClock.elapsedRealtime() - j)));
                            if (coroutine_suspended != 0) {
                                linkedHashMapI.put("bundleVersion", coroutine_suspended.getVersion());
                            } else {
                                linkedHashMapI.put(ErrorResponseData.JSON_ERROR_CODE, "MANIFEST_FETCH_FAILED");
                            }
                            yzb.F("rn_manifest_fetch", linkedHashMapI);
                        }
                    } else {
                        if (manifestFetch != null) {
                            set = manifestFetch.getToDelete().get(str3);
                            if (set == null) {
                                set = EmptySet.INSTANCE;
                            }
                            if (!set.isEmpty()) {
                                Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
                                com.newleaf.app.android.victor.util.c.a(new ManifestClient$purgeAsync$1(str4, str6, set, null));
                            }
                        }
                        if (manifestEntry4 == null) {
                            coroutine_suspended = manifestEntry3;
                        } else {
                            coroutine_suspended = manifestEntry4;
                        }
                        boolean zM813isSuccessimpl2 = Result.m813isSuccessimpl(objH);
                        if (manifestEntry4 != null) {
                            str10 = "network";
                        } else if (coroutine_suspended != 0) {
                            str10 = "cache";
                        } else {
                            str10 = "none";
                        }
                        Regex regex3 = au0.d;
                        Pair pair4 = new Pair("bundleName", n39.u(str4, str6));
                        if (manifestEntry4 != null) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        Pair pair5 = new Pair("success", Boxing.boxInt(i2));
                        Pair pair6 = new Pair("networkSuccess", Boxing.boxInt(zM813isSuccessimpl2 ? 1 : 0));
                        if (coroutine_suspended != 0) {
                            i3 = 1;
                        } else {
                            i3 = 0;
                        }
                        linkedHashMapI = kotlin.collections.b.i(pair4, pair5, pair6, new Pair("available", Boxing.boxInt(i3)), new Pair("entryFrom", str10), new Pair("cost", Boxing.boxLong(SystemClock.elapsedRealtime() - j)));
                        if (coroutine_suspended != 0) {
                            linkedHashMapI.put("bundleVersion", coroutine_suspended.getVersion());
                        } else {
                            linkedHashMapI.put(ErrorResponseData.JSON_ERROR_CODE, "MANIFEST_FETCH_FAILED");
                        }
                        yzb.F("rn_manifest_fetch", linkedHashMapI);
                    }
                    return coroutine_suspended;
                }
            } else {
                if (i5 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = manifestClient$fetchAndCache$1.J$0;
                manifestEntry5 = (ManifestEntry) manifestClient$fetchAndCache$1.L$6;
                manifestFetch2 = (ManifestFetch) manifestClient$fetchAndCache$1.L$5;
                objH = manifestClient$fetchAndCache$1.L$4;
                str7 = (String) manifestClient$fetchAndCache$1.L$3;
                manifestEntry3 = (ManifestEntry) manifestClient$fetchAndCache$1.L$2;
                str9 = (String) manifestClient$fetchAndCache$1.L$1;
                str8 = (String) manifestClient$fetchAndCache$1.L$0;
                kotlin.b.b(objS2);
            }
            manifestEntry4 = manifestEntry5;
            manifestFetch = manifestFetch2;
            str3 = str7;
            str6 = str9;
            str4 = str8;
            if (manifestFetch != null) {
                set = manifestFetch.getToDelete().get(str3);
                if (set == null) {
                    set = EmptySet.INSTANCE;
                }
                if (!set.isEmpty()) {
                    Lazy lazy3 = com.newleaf.app.android.victor.util.c.a;
                    com.newleaf.app.android.victor.util.c.a(new ManifestClient$purgeAsync$1(str4, str6, set, null));
                }
            }
            if (manifestEntry4 == null) {
                coroutine_suspended = manifestEntry3;
            } else {
                coroutine_suspended = manifestEntry4;
            }
            boolean zM813isSuccessimpl3 = Result.m813isSuccessimpl(objH);
            if (manifestEntry4 != null) {
                str10 = "network";
            } else if (coroutine_suspended != 0) {
                str10 = "cache";
            } else {
                str10 = "none";
            }
            Regex regex4 = au0.d;
            Pair pair7 = new Pair("bundleName", n39.u(str4, str6));
            if (manifestEntry4 != null) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            Pair pair8 = new Pair("success", Boxing.boxInt(i2));
            Pair pair9 = new Pair("networkSuccess", Boxing.boxInt(zM813isSuccessimpl3 ? 1 : 0));
            if (coroutine_suspended != 0) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            linkedHashMapI = kotlin.collections.b.i(pair7, pair8, pair9, new Pair("available", Boxing.boxInt(i3)), new Pair("entryFrom", str10), new Pair("cost", Boxing.boxLong(SystemClock.elapsedRealtime() - j)));
            if (coroutine_suspended != 0) {
                linkedHashMapI.put("bundleVersion", coroutine_suspended.getVersion());
            } else {
                linkedHashMapI.put(ErrorResponseData.JSON_ERROR_CODE, "MANIFEST_FETCH_FAILED");
            }
            yzb.F("rn_manifest_fetch", linkedHashMapI);
            return coroutine_suspended;
            objH = Result.m806constructorimpl((ManifestFetch) objS2);
            str6 = str5;
        } catch (Throwable th4) {
            th = th4;
            long j3 = j;
            str12 = str5;
            str11 = str4;
            jElapsedRealtime = j3;
            px8 px8Var4 = Result.Companion;
            objH = y02.h(th);
            str6 = str12;
            str4 = str11;
            j = jElapsedRealtime;
        }
        manifestEntry3 = manifestEntry2;
        thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            if (!(thM809exceptionOrNullimpl instanceof CancellationException)) {
                throw thM809exceptionOrNullimpl;
            }
            zy5.a.e("CMSRN-ManifestClient", jl5.h("fetch failed: ", thM809exceptionOrNullimpl.getMessage()));
        }
        if (Result.m812isFailureimpl(objH)) {
            obj = null;
        } else {
            obj = objH;
        }
        manifestFetch = (ManifestFetch) obj;
        if (manifestFetch != null || (entries = manifestFetch.getEntries()) == null) {
            manifestEntry4 = null;
        } else {
            Iterator<T> it = entries.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ManifestEntry manifestEntry7 = (ManifestEntry) next;
                if (Intrinsics.b(manifestEntry7.getName(), str3) && manifestEntry7.invalidCoreReason() == null) {
                    break;
                }
            }
            manifestEntry4 = (ManifestEntry) next;
        }
        if (manifestEntry4 != null) {
            b bVar2 = b.a;
            manifestClient$fetchAndCache$1.L$0 = str4;
            manifestClient$fetchAndCache$1.L$1 = str6;
            manifestClient$fetchAndCache$1.L$2 = manifestEntry3;
            manifestClient$fetchAndCache$1.L$3 = str3;
            manifestClient$fetchAndCache$1.L$4 = objH;
            manifestClient$fetchAndCache$1.L$5 = manifestFetch;
            manifestClient$fetchAndCache$1.L$6 = manifestEntry4;
            manifestClient$fetchAndCache$1.J$0 = j;
            manifestClient$fetchAndCache$1.label = 2;
            pa2 pa2Var3 = ow2.a;
            objS = ki1.S(u82.b, new ManifestCache$upsert$2(manifestEntry4, null), manifestClient$fetchAndCache$1);
            if (objS != m55.getCOROUTINE_SUSPENDED()) {
                objS = Unit.a;
            }
            if (objS != coroutine_suspended) {
                str7 = str3;
                manifestFetch2 = manifestFetch;
                str8 = str4;
                manifestEntry5 = manifestEntry4;
                str9 = str6;
                manifestEntry4 = manifestEntry5;
                manifestFetch = manifestFetch2;
                str3 = str7;
                str6 = str9;
                str4 = str8;
                if (manifestFetch != null) {
                    set = manifestFetch.getToDelete().get(str3);
                    if (set == null) {
                        set = EmptySet.INSTANCE;
                    }
                    if (!set.isEmpty()) {
                        Lazy lazy4 = com.newleaf.app.android.victor.util.c.a;
                        com.newleaf.app.android.victor.util.c.a(new ManifestClient$purgeAsync$1(str4, str6, set, null));
                    }
                }
                if (manifestEntry4 == null) {
                    coroutine_suspended = manifestEntry3;
                } else {
                    coroutine_suspended = manifestEntry4;
                }
                boolean zM813isSuccessimpl4 = Result.m813isSuccessimpl(objH);
                if (manifestEntry4 != null) {
                    str10 = "network";
                } else if (coroutine_suspended != 0) {
                    str10 = "cache";
                } else {
                    str10 = "none";
                }
                Regex regex5 = au0.d;
                Pair pair10 = new Pair("bundleName", n39.u(str4, str6));
                if (manifestEntry4 != null) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                Pair pair11 = new Pair("success", Boxing.boxInt(i2));
                Pair pair12 = new Pair("networkSuccess", Boxing.boxInt(zM813isSuccessimpl4 ? 1 : 0));
                if (coroutine_suspended != 0) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                linkedHashMapI = kotlin.collections.b.i(pair10, pair11, pair12, new Pair("available", Boxing.boxInt(i3)), new Pair("entryFrom", str10), new Pair("cost", Boxing.boxLong(SystemClock.elapsedRealtime() - j)));
                if (coroutine_suspended != 0) {
                    linkedHashMapI.put("bundleVersion", coroutine_suspended.getVersion());
                } else {
                    linkedHashMapI.put(ErrorResponseData.JSON_ERROR_CODE, "MANIFEST_FETCH_FAILED");
                }
                yzb.F("rn_manifest_fetch", linkedHashMapI);
            }
        } else {
            if (manifestFetch != null) {
                set = manifestFetch.getToDelete().get(str3);
                if (set == null) {
                    set = EmptySet.INSTANCE;
                }
                if (!set.isEmpty()) {
                    Lazy lazy5 = com.newleaf.app.android.victor.util.c.a;
                    com.newleaf.app.android.victor.util.c.a(new ManifestClient$purgeAsync$1(str4, str6, set, null));
                }
            }
            if (manifestEntry4 == null) {
                coroutine_suspended = manifestEntry3;
            } else {
                coroutine_suspended = manifestEntry4;
            }
            boolean zM813isSuccessimpl5 = Result.m813isSuccessimpl(objH);
            if (manifestEntry4 != null) {
                str10 = "network";
            } else if (coroutine_suspended != 0) {
                str10 = "cache";
            } else {
                str10 = "none";
            }
            Regex regex6 = au0.d;
            Pair pair13 = new Pair("bundleName", n39.u(str4, str6));
            if (manifestEntry4 != null) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            Pair pair14 = new Pair("success", Boxing.boxInt(i2));
            Pair pair15 = new Pair("networkSuccess", Boxing.boxInt(zM813isSuccessimpl5 ? 1 : 0));
            if (coroutine_suspended != 0) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            linkedHashMapI = kotlin.collections.b.i(pair13, pair14, pair15, new Pair("available", Boxing.boxInt(i3)), new Pair("entryFrom", str10), new Pair("cost", Boxing.boxLong(SystemClock.elapsedRealtime() - j)));
            if (coroutine_suspended != 0) {
                linkedHashMapI.put("bundleVersion", coroutine_suspended.getVersion());
            } else {
                linkedHashMapI.put(ErrorResponseData.JSON_ERROR_CODE, "MANIFEST_FETCH_FAILED");
            }
            yzb.F("rn_manifest_fetch", linkedHashMapI);
        }
        return coroutine_suspended;
    }

    public static Object b(Continuation continuation) throws Throwable {
        EmptyList emptyList = EmptyList.INSTANCE;
        pa2 pa2Var = ow2.a;
        Object objS = ki1.S(u82.b, new ManifestClient$fetchAll$2(emptyList, null), continuation);
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }

    public static Object c(String str, String str2, Continuation continuation) {
        pa2 pa2Var = ow2.a;
        return ki1.S(u82.b, new ManifestClient$get$2(str, str2, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(Set set, ContinuationImpl continuationImpl) throws Throwable {
        ManifestClient$preDownloadByTags$1 manifestClient$preDownloadByTags$1;
        if (continuationImpl instanceof ManifestClient$preDownloadByTags$1) {
            manifestClient$preDownloadByTags$1 = (ManifestClient$preDownloadByTags$1) continuationImpl;
            int i2 = manifestClient$preDownloadByTags$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                manifestClient$preDownloadByTags$1.label = i2 - Integer.MIN_VALUE;
            } else {
                manifestClient$preDownloadByTags$1 = new ManifestClient$preDownloadByTags$1(this, continuationImpl);
            }
        } else {
            manifestClient$preDownloadByTags$1 = new ManifestClient$preDownloadByTags$1(this, continuationImpl);
        }
        Object objS = manifestClient$preDownloadByTags$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = manifestClient$preDownloadByTags$1.label;
        if (i3 == 0) {
            kotlin.b.b(objS);
            b bVar = b.a;
            manifestClient$preDownloadByTags$1.L$0 = set;
            manifestClient$preDownloadByTags$1.label = 1;
            pa2 pa2Var = ow2.a;
            objS = ki1.S(u82.b, new ManifestCache$all$2(null), manifestClient$preDownloadByTags$1);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            set = (Set) manifestClient$preDownloadByTags$1.L$0;
            kotlin.b.b(objS);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) objS) {
            List<String> tagList = ((ManifestEntry) obj).getTagList();
            if (!(tagList instanceof Collection) || !tagList.isEmpty()) {
                Iterator<T> it = tagList.iterator();
                while (it.hasNext()) {
                    if (set.contains((String) it.next())) {
                        arrayList.add(obj);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            Object obj2 = arrayList.get(i5);
            i5++;
            ManifestEntry manifestEntry = (ManifestEntry) obj2;
            Pair<String, String> pairBizEntry = manifestEntry.bizEntry();
            if (pairBizEntry != null) {
                String strComponent1 = pairBizEntry.component1();
                String strComponent2 = pairBizEntry.component2();
                i iVar = i.a;
                List listJ = i.j(strComponent1, strComponent2);
                if (!(listJ instanceof Collection) || !listJ.isEmpty()) {
                    Iterator it2 = listJ.iterator();
                    do {
                        if (it2.hasNext()) {
                        }
                    } while (!Intrinsics.b(((zt0) it2.next()).getVersion(), manifestEntry.getVersion()));
                }
            }
            arrayList2.add(obj2);
        }
        int size2 = arrayList2.size();
        while (i4 < size2) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            ManifestEntry manifestEntry2 = (ManifestEntry) obj3;
            au0 key = manifestEntry2.toKey();
            if (key != null) {
                com.newleaf.app.android.victor.cmsrn.bundle.c cVar = com.newleaf.app.android.victor.cmsrn.bundle.c.a;
                String url = manifestEntry2.getUrl();
                String zipMd5 = manifestEntry2.getZipMd5();
                if (StringsKt.V(zipMd5)) {
                    zipMd5 = null;
                }
                cVar.e(key, url, zipMd5, manifestEntry2.getJsMd5());
            }
        }
        return Unit.a;
    }
}
