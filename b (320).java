package com.facebook.appevents.iap;

import android.content.Context;
import com.facebook.internal.FeatureManager$Feature;
import com.facebook.internal.w;
import com.facebook.j0;
import defpackage.aw4;
import defpackage.be;
import defpackage.cw4;
import defpackage.gc1;
import defpackage.st1;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static final b a = new b();
    public static final AtomicBoolean b = new AtomicBoolean(false);

    /* JADX WARN: Code duplicated, block: B:24:0x0038 A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #6 {, blocks: (B:16:0x0026, B:24:0x0038, B:22:0x0033, B:19:0x002f), top: B:93:0x0026, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0061 A[Catch: all -> 0x0066, TRY_LEAVE, TryCatch #4 {, blocks: (B:39:0x004f, B:47:0x0061, B:45:0x005c, B:42:0x0058), top: B:89:0x004f, outer: #2, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0072 A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #2 {all -> 0x0043, blocks: (B:8:0x000f, B:12:0x0019, B:14:0x0023, B:15:0x0025, B:28:0x003f, B:29:0x0040, B:56:0x006e, B:58:0x0072, B:61:0x0078, B:63:0x0081, B:71:0x0097, B:73:0x009b, B:69:0x0091, B:74:0x00ac, B:34:0x0047, B:35:0x0048, B:37:0x004c, B:38:0x004e, B:51:0x0068, B:52:0x0069, B:55:0x006d, B:66:0x008d, B:39:0x004f, B:47:0x0061, B:45:0x005c, B:16:0x0026, B:24:0x0038, B:22:0x0033), top: B:87:0x000f, outer: #3, inners: #0, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0078 A[Catch: all -> 0x0043, TRY_ENTER, TryCatch #2 {all -> 0x0043, blocks: (B:8:0x000f, B:12:0x0019, B:14:0x0023, B:15:0x0025, B:28:0x003f, B:29:0x0040, B:56:0x006e, B:58:0x0072, B:61:0x0078, B:63:0x0081, B:71:0x0097, B:73:0x009b, B:69:0x0091, B:74:0x00ac, B:34:0x0047, B:35:0x0048, B:37:0x004c, B:38:0x004e, B:51:0x0068, B:52:0x0069, B:55:0x006d, B:66:0x008d, B:39:0x004f, B:47:0x0061, B:45:0x005c, B:16:0x0026, B:24:0x0038, B:22:0x0033), top: B:87:0x000f, outer: #3, inners: #0, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0081 A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #2 {all -> 0x0043, blocks: (B:8:0x000f, B:12:0x0019, B:14:0x0023, B:15:0x0025, B:28:0x003f, B:29:0x0040, B:56:0x006e, B:58:0x0072, B:61:0x0078, B:63:0x0081, B:71:0x0097, B:73:0x009b, B:69:0x0091, B:74:0x00ac, B:34:0x0047, B:35:0x0048, B:37:0x004c, B:38:0x004e, B:51:0x0068, B:52:0x0069, B:55:0x006d, B:66:0x008d, B:39:0x004f, B:47:0x0061, B:45:0x005c, B:16:0x0026, B:24:0x0038, B:22:0x0033), top: B:87:0x000f, outer: #3, inners: #0, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x008b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0097 A[Catch: all -> 0x0043, TryCatch #2 {all -> 0x0043, blocks: (B:8:0x000f, B:12:0x0019, B:14:0x0023, B:15:0x0025, B:28:0x003f, B:29:0x0040, B:56:0x006e, B:58:0x0072, B:61:0x0078, B:63:0x0081, B:71:0x0097, B:73:0x009b, B:69:0x0091, B:74:0x00ac, B:34:0x0047, B:35:0x0048, B:37:0x004c, B:38:0x004e, B:51:0x0068, B:52:0x0069, B:55:0x006d, B:66:0x008d, B:39:0x004f, B:47:0x0061, B:45:0x005c, B:16:0x0026, B:24:0x0038, B:22:0x0033), top: B:87:0x000f, outer: #3, inners: #0, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ac A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #2 {all -> 0x0043, blocks: (B:8:0x000f, B:12:0x0019, B:14:0x0023, B:15:0x0025, B:28:0x003f, B:29:0x0040, B:56:0x006e, B:58:0x0072, B:61:0x0078, B:63:0x0081, B:71:0x0097, B:73:0x009b, B:69:0x0091, B:74:0x00ac, B:34:0x0047, B:35:0x0048, B:37:0x004c, B:38:0x004e, B:51:0x0068, B:52:0x0069, B:55:0x006d, B:66:0x008d, B:39:0x004f, B:47:0x0061, B:45:0x005c, B:16:0x0026, B:24:0x0038, B:22:0x0033), top: B:87:0x000f, outer: #3, inners: #0, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x008d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v10, types: [T] */
    /* JADX WARN: Type inference failed for: r5v11, types: [com.facebook.appevents.iap.e] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [T] */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.facebook.appevents.iap.f] */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static final synchronized void b(Context context, InAppPurchaseUtils.BillingClientVersion billingClientVersion) {
        boolean z;
        Set set = st1.a;
        if (set.contains(b.class)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = b;
            if (atomicBoolean.get()) {
                return;
            }
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ?? A = 0;
            A = 0;
            B = 0;
            ?? B = 0;
            if (billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V2_V4) {
                synchronized (e.l) {
                    if (!set.contains(e.class)) {
                        try {
                            B = e.m;
                        } catch (Throwable th) {
                            st1.a(e.class, th);
                        }
                        if (B == 0) {
                            B = gc1.b(context);
                        }
                    } else if (B == 0) {
                        B = gc1.b(context);
                    }
                }
                ref$ObjectRef.element = B;
                if (ref$ObjectRef.element == null) {
                    atomicBoolean.set(true);
                    return;
                }
                if (w.b(FeatureManager$Feature.AndroidIAPSubscriptionAutoLogging)) {
                    com.facebook.appevents.integrity.a aVar = com.facebook.appevents.integrity.a.a;
                    if (set.contains(com.facebook.appevents.integrity.a.class)) {
                        z = false;
                    } else {
                        try {
                            z = com.facebook.appevents.integrity.a.b;
                        } catch (Throwable th2) {
                            st1.a(com.facebook.appevents.integrity.a.class, th2);
                            z = false;
                        }
                    }
                    if (z || billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V2_V4) {
                        ((c) ref$ObjectRef.element).a(InAppPurchaseUtils.IAPProductType.INAPP, new be(ref$ObjectRef, 29, billingClientVersion, context));
                    } else {
                        ((c) ref$ObjectRef.element).a(InAppPurchaseUtils.IAPProductType.INAPP, new aw4(billingClientVersion, context, 0));
                    }
                } else {
                    ((c) ref$ObjectRef.element).a(InAppPurchaseUtils.IAPProductType.INAPP, new aw4(billingClientVersion, context, 0));
                }
                return;
            }
            if (billingClientVersion != InAppPurchaseUtils.BillingClientVersion.V5_V7) {
                if (ref$ObjectRef.element == null) {
                    atomicBoolean.set(true);
                    return;
                }
                if (w.b(FeatureManager$Feature.AndroidIAPSubscriptionAutoLogging)) {
                    com.facebook.appevents.integrity.a aVar2 = com.facebook.appevents.integrity.a.a;
                    if (set.contains(com.facebook.appevents.integrity.a.class)) {
                        z = false;
                    } else {
                        z = com.facebook.appevents.integrity.a.b;
                    }
                    if (z) {
                    }
                    ((c) ref$ObjectRef.element).a(InAppPurchaseUtils.IAPProductType.INAPP, new be(ref$ObjectRef, 29, billingClientVersion, context));
                } else {
                    ((c) ref$ObjectRef.element).a(InAppPurchaseUtils.IAPProductType.INAPP, new aw4(billingClientVersion, context, 0));
                }
                return;
            }
            cw4 cw4Var = f.G;
            synchronized (cw4Var) {
                if (!set.contains(f.class)) {
                    try {
                        A = f.I;
                    } catch (Throwable th3) {
                        st1.a(f.class, th3);
                    }
                    if (A == 0) {
                        A = cw4Var.a(context);
                    }
                } else if (A == 0) {
                    A = cw4Var.a(context);
                }
            }
            ref$ObjectRef.element = A;
            if (ref$ObjectRef.element == null) {
                atomicBoolean.set(true);
                return;
            }
            if (w.b(FeatureManager$Feature.AndroidIAPSubscriptionAutoLogging)) {
                com.facebook.appevents.integrity.a aVar3 = com.facebook.appevents.integrity.a.a;
                if (set.contains(com.facebook.appevents.integrity.a.class)) {
                    z = false;
                } else {
                    z = com.facebook.appevents.integrity.a.b;
                }
                if (z) {
                }
                ((c) ref$ObjectRef.element).a(InAppPurchaseUtils.IAPProductType.INAPP, new be(ref$ObjectRef, 29, billingClientVersion, context));
            } else {
                ((c) ref$ObjectRef.element).a(InAppPurchaseUtils.IAPProductType.INAPP, new aw4(billingClientVersion, context, 0));
            }
            return;
            throw th;
        } catch (Throwable th4) {
            st1.a(b.class, th4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008a  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void a(InAppPurchaseUtils.BillingClientVersion billingClientVersion, String str) {
        ConcurrentHashMap concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2;
        ConcurrentHashMap concurrentHashMap3;
        ConcurrentHashMap concurrentHashMap4;
        ConcurrentHashMap concurrentHashMap5;
        Set set = st1.a;
        if (set.contains(this)) {
            return;
        }
        try {
            boolean z = false;
            if (!set.contains(g.class)) {
                try {
                    z = !j0.a().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0).contains("APP_HAS_BEEN_LAUNCHED_KEY");
                } catch (Throwable th) {
                    st1.a(g.class, th);
                }
            }
            boolean z2 = z;
            if (z2) {
                g.e();
            }
            if (billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V2_V4) {
                gc1 gc1Var = e.l;
                g.d(gc1.e(), gc1.h(), false, str, billingClientVersion, z2);
                g.d(gc1.i(), gc1.h(), true, str, billingClientVersion, z2);
                gc1.e().clear();
                gc1.i().clear();
            } else {
                cw4 cw4Var = f.G;
                ConcurrentHashMap concurrentHashMap6 = null;
                if (st1.a.contains(f.class)) {
                    concurrentHashMap = null;
                    if (st1.a.contains(f.class)) {
                        concurrentHashMap2 = null;
                        g.d(concurrentHashMap, concurrentHashMap2, false, str, billingClientVersion, z2);
                        if (st1.a.contains(f.class)) {
                            concurrentHashMap3 = null;
                            if (st1.a.contains(f.class)) {
                                concurrentHashMap4 = null;
                                g.d(concurrentHashMap3, concurrentHashMap4, true, str, billingClientVersion, z2);
                                if (st1.a.contains(f.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        try {
                                            concurrentHashMap6 = f.K;
                                        } catch (Throwable th2) {
                                            st1.a(f.class, th2);
                                        }
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    try {
                                        concurrentHashMap5 = f.J;
                                    } catch (Throwable th3) {
                                        st1.a(f.class, th3);
                                        concurrentHashMap5 = null;
                                    }
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            } else {
                                try {
                                    concurrentHashMap4 = f.L;
                                } catch (Throwable th4) {
                                    st1.a(f.class, th4);
                                    concurrentHashMap4 = null;
                                }
                                g.d(concurrentHashMap3, concurrentHashMap4, true, str, billingClientVersion, z2);
                                if (st1.a.contains(f.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = f.J;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            }
                        } else {
                            try {
                                concurrentHashMap3 = f.K;
                            } catch (Throwable th5) {
                                st1.a(f.class, th5);
                                concurrentHashMap3 = null;
                            }
                            if (st1.a.contains(f.class)) {
                                concurrentHashMap4 = null;
                                g.d(concurrentHashMap3, concurrentHashMap4, true, str, billingClientVersion, z2);
                                if (st1.a.contains(f.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = f.J;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            } else {
                                concurrentHashMap4 = f.L;
                                g.d(concurrentHashMap3, concurrentHashMap4, true, str, billingClientVersion, z2);
                                if (st1.a.contains(f.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = f.J;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            }
                        }
                    } else {
                        try {
                            concurrentHashMap2 = f.L;
                        } catch (Throwable th6) {
                            st1.a(f.class, th6);
                            concurrentHashMap2 = null;
                        }
                        g.d(concurrentHashMap, concurrentHashMap2, false, str, billingClientVersion, z2);
                        if (st1.a.contains(f.class)) {
                            concurrentHashMap3 = null;
                            if (st1.a.contains(f.class)) {
                                concurrentHashMap4 = null;
                                g.d(concurrentHashMap3, concurrentHashMap4, true, str, billingClientVersion, z2);
                                if (st1.a.contains(f.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = f.J;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            } else {
                                concurrentHashMap4 = f.L;
                                g.d(concurrentHashMap3, concurrentHashMap4, true, str, billingClientVersion, z2);
                                if (st1.a.contains(f.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = f.J;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            }
                        } else {
                            concurrentHashMap3 = f.K;
                            if (st1.a.contains(f.class)) {
                                concurrentHashMap4 = null;
                                g.d(concurrentHashMap3, concurrentHashMap4, true, str, billingClientVersion, z2);
                                if (st1.a.contains(f.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = f.J;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            } else {
                                concurrentHashMap4 = f.L;
                                g.d(concurrentHashMap3, concurrentHashMap4, true, str, billingClientVersion, z2);
                                if (st1.a.contains(f.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = f.J;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            }
                        }
                    }
                } else {
                    try {
                        concurrentHashMap = f.J;
                    } catch (Throwable th7) {
                        st1.a(f.class, th7);
                        concurrentHashMap = null;
                    }
                    if (st1.a.contains(f.class)) {
                        concurrentHashMap2 = null;
                        g.d(concurrentHashMap, concurrentHashMap2, false, str, billingClientVersion, z2);
                        if (st1.a.contains(f.class)) {
                            concurrentHashMap3 = null;
                            if (st1.a.contains(f.class)) {
                                concurrentHashMap4 = null;
                                g.d(concurrentHashMap3, concurrentHashMap4, true, str, billingClientVersion, z2);
                                if (st1.a.contains(f.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = f.J;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            } else {
                                concurrentHashMap4 = f.L;
                                g.d(concurrentHashMap3, concurrentHashMap4, true, str, billingClientVersion, z2);
                                if (st1.a.contains(f.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = f.J;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            }
                        } else {
                            concurrentHashMap3 = f.K;
                            if (st1.a.contains(f.class)) {
                                concurrentHashMap4 = null;
                                g.d(concurrentHashMap3, concurrentHashMap4, true, str, billingClientVersion, z2);
                                if (st1.a.contains(f.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = f.J;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            } else {
                                concurrentHashMap4 = f.L;
                                g.d(concurrentHashMap3, concurrentHashMap4, true, str, billingClientVersion, z2);
                                if (st1.a.contains(f.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = f.J;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            }
                        }
                    } else {
                        concurrentHashMap2 = f.L;
                        g.d(concurrentHashMap, concurrentHashMap2, false, str, billingClientVersion, z2);
                        if (st1.a.contains(f.class)) {
                            concurrentHashMap3 = null;
                            if (st1.a.contains(f.class)) {
                                concurrentHashMap4 = null;
                                g.d(concurrentHashMap3, concurrentHashMap4, true, str, billingClientVersion, z2);
                                if (st1.a.contains(f.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = f.J;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            } else {
                                concurrentHashMap4 = f.L;
                                g.d(concurrentHashMap3, concurrentHashMap4, true, str, billingClientVersion, z2);
                                if (st1.a.contains(f.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = f.J;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            }
                        } else {
                            concurrentHashMap3 = f.K;
                            if (st1.a.contains(f.class)) {
                                concurrentHashMap4 = null;
                                g.d(concurrentHashMap3, concurrentHashMap4, true, str, billingClientVersion, z2);
                                if (st1.a.contains(f.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = f.J;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            } else {
                                concurrentHashMap4 = f.L;
                                g.d(concurrentHashMap3, concurrentHashMap4, true, str, billingClientVersion, z2);
                                if (st1.a.contains(f.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = f.J;
                                    concurrentHashMap5.clear();
                                    if (!st1.a.contains(f.class)) {
                                        concurrentHashMap6 = f.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            }
                        }
                    }
                }
            }
            if (z2) {
                g.f();
            }
        } catch (Throwable th8) {
            st1.a(this, th8);
        }
    }
}
