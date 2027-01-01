package com.facebook.appevents.iap;

import defpackage.mk3;
import defpackage.st1;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {
    public static final mk3 g = new mk3(12);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static j f894h;
    public final Class a;
    public final Class b;
    public final Method c;
    public final Method d;
    public final Method e;
    public final Method f;

    public j(Class cls, Class cls2, Method method, Method method2, Method method3, Method method4) {
        this.a = cls;
        this.b = cls2;
        this.c = method;
        this.d = method2;
        this.e = method3;
        this.f = method4;
    }

    public final Object a(InAppPurchaseUtils.IAPProductType iAPProductType, ArrayList arrayList) {
        Object objE;
        Object objE2;
        Class cls = this.b;
        if (!st1.a.contains(this)) {
            try {
                iAPProductType.getClass();
                Object objE3 = InAppPurchaseUtils.e(this.a, this.c, null, new Object[0]);
                if (objE3 != null && (objE = InAppPurchaseUtils.e(cls, this.d, objE3, iAPProductType.getType())) != null && (objE2 = InAppPurchaseUtils.e(cls, this.e, objE, arrayList)) != null) {
                    return InAppPurchaseUtils.e(cls, this.f, objE2, new Object[0]);
                }
            } catch (Throwable th) {
                st1.a(this, th);
                return null;
            }
        }
        return null;
    }
}
