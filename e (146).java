package com.facebook.appevents.iap;

import defpackage.bw4;
import defpackage.gc1;
import defpackage.ir0;
import defpackage.st1;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements c {
    public static e m;
    public final Object a;
    public final Class b;
    public final Class c;
    public final Class d;
    public final Class e;
    public final Class f;
    public final Method g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Method f890h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Method f891i;
    public final Method j;
    public final j k;
    public static final gc1 l = new gc1(12);
    public static final AtomicBoolean n = new AtomicBoolean(false);
    public static final ConcurrentHashMap o = new ConcurrentHashMap();
    public static final ConcurrentHashMap p = new ConcurrentHashMap();
    public static final ConcurrentHashMap q = new ConcurrentHashMap();

    public e(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Method method, Method method2, Method method3, Method method4, j jVar) {
        this.a = obj;
        this.b = cls;
        this.c = cls2;
        this.d = cls3;
        this.e = cls4;
        this.f = cls5;
        this.g = method;
        this.f890h = method2;
        this.f891i = method3;
        this.j = method4;
        this.k = jVar;
    }

    public static final void b() {
        st1.a.contains(e.class);
    }

    @Override // com.facebook.appevents.iap.c
    public final void a(InAppPurchaseUtils.IAPProductType iAPProductType, Runnable runnable) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            iAPProductType.getClass();
            c(new bw4(this, 0, iAPProductType, runnable));
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final void c(Runnable runnable) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            if (n.get()) {
                runnable.run();
            } else {
                e(runnable);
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

    public final void e(Runnable runnable) {
        Method methodD;
        Class cls = this.b;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            Class<?> clsA = InAppPurchaseUtils.a("com.android.billingclient.api.BillingClientStateListener");
            if (clsA == null || (methodD = InAppPurchaseUtils.d(cls, "startConnection", clsA)) == null) {
                return;
            }
            InAppPurchaseUtils.e(cls, methodD, d(), Proxy.newProxyInstance(clsA.getClassLoader(), new Class[]{clsA}, new ir0(runnable, 2)));
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }
}
