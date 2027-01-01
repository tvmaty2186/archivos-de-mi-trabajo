package com.facebook.appevents.iap;

import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import defpackage.bp1;
import defpackage.bw4;
import defpackage.cw4;
import defpackage.m91;
import defpackage.oz;
import defpackage.st1;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements c {
    public static f I;
    public final Method A;
    public final Method B;
    public final Method C;
    public final Method D;
    public final Method E;
    public final Method F;
    public final Object a;
    public final Class b;
    public final Class c;
    public final Class d;
    public final Class e;
    public final Class f;
    public final Class g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Class f892h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Class f893i;
    public final Class j;
    public final Class k;
    public final Class l;
    public final Class m;
    public final Class n;
    public final Class o;
    public final Method p;
    public final Method q;
    public final Method r;
    public final Method s;
    public final Method t;
    public final Method u;
    public final Method v;
    public final Method w;
    public final Method x;
    public final Method y;
    public final Method z;
    public static final cw4 G = new cw4(1);
    public static final AtomicBoolean H = new AtomicBoolean(false);
    public static final ConcurrentHashMap J = new ConcurrentHashMap();
    public static final ConcurrentHashMap K = new ConcurrentHashMap();
    public static final ConcurrentHashMap L = new ConcurrentHashMap();

    public f(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Class cls8, Class cls9, Class cls10, Class cls11, Class cls12, Class cls13, Class cls14, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, Method method8, Method method9, Method method10, Method method11, Method method12, Method method13, Method method14, Method method15, Method method16, Method method17) {
        this.a = obj;
        this.b = cls;
        this.c = cls2;
        this.d = cls3;
        this.e = cls4;
        this.f = cls5;
        this.g = cls6;
        this.f892h = cls7;
        this.f893i = cls8;
        this.j = cls9;
        this.k = cls10;
        this.l = cls11;
        this.m = cls12;
        this.n = cls13;
        this.o = cls14;
        this.p = method;
        this.q = method2;
        this.r = method3;
        this.s = method4;
        this.t = method5;
        this.u = method6;
        this.v = method7;
        this.w = method8;
        this.x = method9;
        this.y = method10;
        this.z = method11;
        this.A = method12;
        this.B = method13;
        this.C = method14;
        this.D = method15;
        this.E = method16;
        this.F = method17;
    }

    public static final void b() {
        st1.a.contains(f.class);
    }

    @Override // com.facebook.appevents.iap.c
    public final void a(InAppPurchaseUtils.IAPProductType iAPProductType, Runnable runnable) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            iAPProductType.getClass();
            c(new bw4(this, 1, iAPProductType, runnable));
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final void c(Runnable runnable) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            if (H.get()) {
                runnable.run();
            } else {
                l(runnable);
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final Object d() {
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            return this.a;
        } catch (Throwable th) {
            st1.a(this, th);
            return null;
        }
    }

    public final String e(String str) {
        if (!st1.a.contains(this)) {
            try {
                MatchResult matchResultFind$default = Regex.find$default(new Regex("jsonString='(.*?)'"), str, 0, 2, null);
                if (matchResultFind$default != null) {
                    return (String) CollectionsKt.R(1, matchResultFind$default.c());
                }
            } catch (Throwable th) {
                st1.a(this, th);
                return null;
            }
        }
        return null;
    }

    public final Object f(InAppPurchaseUtils.IAPProductType iAPProductType, ArrayList arrayList) {
        Class cls = this.j;
        Class cls2 = this.l;
        if (!st1.a.contains(this)) {
            try {
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        Object objE = InAppPurchaseUtils.e(cls2, this.A, InAppPurchaseUtils.e(cls2, this.C, InAppPurchaseUtils.e(cls2, this.B, InAppPurchaseUtils.e(this.f, this.z, null, new Object[0]), (String) obj), iAPProductType.getType()), new Object[0]);
                        if (objE != null) {
                            arrayList2.add(objE);
                        }
                    }
                    return InAppPurchaseUtils.e(cls, this.x, InAppPurchaseUtils.e(cls, this.y, InAppPurchaseUtils.e(this.f892h, this.w, null, new Object[0]), arrayList2), new Object[0]);
                }
            } catch (Throwable th) {
                st1.a(this, th);
                return null;
            }
        }
        return null;
    }

    public final Object g(InAppPurchaseUtils.IAPProductType iAPProductType) {
        Class cls = this.k;
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            return InAppPurchaseUtils.e(cls, this.s, InAppPurchaseUtils.e(cls, this.t, InAppPurchaseUtils.e(this.f893i, this.r, null, new Object[0]), iAPProductType.getType()), new Object[0]);
        } catch (Throwable th) {
            st1.a(this, th);
            return null;
        }
    }

    public final void h(Object[] objArr, Object[] objArr2) {
        if (st1.a.contains(this) || objArr2 == null) {
            return;
        }
        try {
            if (objArr2.length == 0) {
                return;
            }
            if (Intrinsics.b(InAppPurchaseUtils.e(this.g, this.F, objArr2[0], new Object[0]), 0)) {
                H.set(true);
                if (objArr.length == 0) {
                    return;
                }
                Object obj = objArr[0];
                if (obj instanceof Runnable) {
                    ((Runnable) obj).run();
                }
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final void i(Object[] objArr, Object[] objArr2) {
        String strE;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            Object objB = oz.B(0, objArr);
            Object objB2 = objArr2 != null ? oz.B(1, objArr2) : null;
            if (objB2 != null && (objB2 instanceof List)) {
                Iterator it = ((List) objB2).iterator();
                while (it.hasNext()) {
                    try {
                        Object objE = InAppPurchaseUtils.e(this.d, this.D, it.next(), new Object[0]);
                        String str = objE instanceof String ? (String) objE : null;
                        if (str != null && (strE = e(str)) != null) {
                            JSONObject jSONObject = new JSONObject(strE);
                            if (jSONObject.has(InAppPurchaseMetaData.KEY_PRODUCT_ID)) {
                                String string = jSONObject.getString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
                                ConcurrentHashMap concurrentHashMap = L;
                                string.getClass();
                                concurrentHashMap.put(string, jSONObject);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                if (objB == null || !(objB instanceof Runnable)) {
                    return;
                }
                ((Runnable) objB).run();
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final void j(Object[] objArr, Object[] objArr2) {
        Throwable th;
        Object objB;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            Object objB2 = oz.B(0, objArr);
            if (objB2 != null && (objB2 instanceof InAppPurchaseUtils.IAPProductType)) {
                Object objB3 = oz.B(1, objArr);
                if (objB3 instanceof Runnable) {
                    if (objArr2 != null) {
                        try {
                            objB = oz.B(1, objArr2);
                        } catch (Throwable th2) {
                            th = th2;
                            this = this;
                        }
                    } else {
                        objB = null;
                    }
                    if (objB != null && (objB instanceof List)) {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = ((List) objB).iterator();
                        while (it.hasNext()) {
                            try {
                                Object objE = InAppPurchaseUtils.e(this.e, this.u, it.next(), new Object[0]);
                                String str = objE instanceof String ? (String) objE : null;
                                if (str != null) {
                                    JSONObject jSONObject = new JSONObject(str);
                                    if (jSONObject.has(InAppPurchaseMetaData.KEY_PRODUCT_ID)) {
                                        String string = jSONObject.getString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
                                        if (!L.containsKey(string)) {
                                            string.getClass();
                                            arrayList.add(string);
                                        }
                                        if (objB2 == InAppPurchaseUtils.IAPProductType.INAPP) {
                                            ConcurrentHashMap concurrentHashMap = J;
                                            string.getClass();
                                            concurrentHashMap.put(string, jSONObject);
                                        } else {
                                            ConcurrentHashMap concurrentHashMap2 = K;
                                            string.getClass();
                                            concurrentHashMap2.put(string, jSONObject);
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        if (arrayList.isEmpty()) {
                            try {
                                ((Runnable) objB3).run();
                                return;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            InAppPurchaseUtils.IAPProductType iAPProductType = (InAppPurchaseUtils.IAPProductType) objB2;
                            Runnable runnable = (Runnable) objB3;
                            try {
                                try {
                                    if (st1.a.contains(this)) {
                                        return;
                                    }
                                    try {
                                        this = this;
                                        try {
                                            this.c(new m91(this, runnable, iAPProductType, arrayList, 8));
                                            return;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            try {
                                                st1.a(this, th);
                                                return;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                th = th;
                                                st1.a(this, th);
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        this = this;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    this = this;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                this = this;
                            }
                        }
                    }
                    return;
                }
                return;
                th = th;
                st1.a(this, th);
            }
        } catch (Throwable th9) {
            th = th9;
        }
    }

    public final void k(Object[] objArr, Object[] objArr2) {
        Throwable th;
        Object objB;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            Object objB2 = oz.B(0, objArr);
            if (objB2 != null && (objB2 instanceof InAppPurchaseUtils.IAPProductType)) {
                Object objB3 = oz.B(1, objArr);
                if (objB3 instanceof Runnable) {
                    if (objArr2 != null) {
                        try {
                            objB = oz.B(1, objArr2);
                        } catch (Throwable th2) {
                            th = th2;
                            this = this;
                        }
                    } else {
                        objB = null;
                    }
                    if (objB != null && (objB instanceof List)) {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = ((List) objB).iterator();
                        while (it.hasNext()) {
                            Object objE = InAppPurchaseUtils.e(this.c, this.p, it.next(), new Object[0]);
                            String str = objE instanceof String ? (String) objE : null;
                            if (str != null) {
                                JSONObject jSONObject = new JSONObject(str);
                                if (jSONObject.has(InAppPurchaseMetaData.KEY_PRODUCT_ID)) {
                                    String string = jSONObject.getString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
                                    if (!L.containsKey(string)) {
                                        string.getClass();
                                        arrayList.add(string);
                                    }
                                    if (objB2 == InAppPurchaseUtils.IAPProductType.INAPP) {
                                        ConcurrentHashMap concurrentHashMap = J;
                                        string.getClass();
                                        concurrentHashMap.put(string, jSONObject);
                                    } else {
                                        ConcurrentHashMap concurrentHashMap2 = K;
                                        string.getClass();
                                        concurrentHashMap2.put(string, jSONObject);
                                    }
                                }
                            }
                        }
                        if (arrayList.isEmpty()) {
                            try {
                                ((Runnable) objB3).run();
                                return;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            InAppPurchaseUtils.IAPProductType iAPProductType = (InAppPurchaseUtils.IAPProductType) objB2;
                            Runnable runnable = (Runnable) objB3;
                            try {
                                try {
                                    if (st1.a.contains(this)) {
                                        return;
                                    }
                                    try {
                                        this = this;
                                        try {
                                            this.c(new m91(this, runnable, iAPProductType, arrayList, 8));
                                            return;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            try {
                                                st1.a(this, th);
                                                return;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                th = th;
                                                st1.a(this, th);
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        this = this;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    this = this;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                this = this;
                            }
                        }
                    }
                    return;
                }
                return;
                th = th;
                st1.a(this, th);
            }
        } catch (Throwable th9) {
            th = th9;
        }
    }

    public final void l(Runnable runnable) {
        Class cls = this.m;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            InAppPurchaseUtils.e(this.b, this.E, d(), Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new bp1(this, new Object[]{runnable}, 2)));
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }
}
