package com.facebook.appevents.iap;

import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import defpackage.gc1;
import defpackage.m91;
import defpackage.oz;
import defpackage.st1;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements InvocationHandler {
    public final InAppPurchaseUtils.IAPProductType a;
    public final Runnable b;
    public final /* synthetic */ e c;

    public d(e eVar, InAppPurchaseUtils.IAPProductType iAPProductType, Runnable runnable) {
        iAPProductType.getClass();
        this.c = eVar;
        this.a = iAPProductType;
        this.b = runnable;
    }

    public final void a(Object obj, Method method, Object[] objArr) {
        InAppPurchaseUtils.IAPProductType iAPProductType;
        e eVar;
        Class cls;
        Method method2;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            obj.getClass();
            method.getClass();
            if (Intrinsics.b(method.getName(), "onPurchaseHistoryResponse")) {
                Object objB = objArr != null ? oz.B(1, objArr) : null;
                if (objB != null && (objB instanceof List)) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = ((List) objB).iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        iAPProductType = this.a;
                        eVar = this.c;
                        if (!zHasNext) {
                            break;
                        }
                        Object next = it.next();
                        try {
                            if (st1.a.contains(e.class)) {
                                cls = null;
                            } else {
                                try {
                                    cls = eVar.d;
                                } catch (Throwable th) {
                                    st1.a(e.class, th);
                                    cls = null;
                                }
                            }
                            if (st1.a.contains(e.class)) {
                                method2 = null;
                            } else {
                                try {
                                    method2 = eVar.f890h;
                                } catch (Throwable th2) {
                                    st1.a(e.class, th2);
                                    method2 = null;
                                }
                            }
                            Object objE = InAppPurchaseUtils.e(cls, method2, next, new Object[0]);
                            String str = objE instanceof String ? (String) objE : null;
                            if (str != null) {
                                JSONObject jSONObject = new JSONObject(str);
                                if (jSONObject.has(InAppPurchaseMetaData.KEY_PRODUCT_ID)) {
                                    String string = jSONObject.getString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
                                    string.getClass();
                                    arrayList.add(string);
                                    if (iAPProductType == InAppPurchaseUtils.IAPProductType.INAPP) {
                                        gc1 gc1Var = e.l;
                                        gc1.e().put(string, jSONObject);
                                    } else {
                                        gc1 gc1Var2 = e.l;
                                        gc1.i().put(string, jSONObject);
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                    boolean zIsEmpty = arrayList.isEmpty();
                    Runnable runnable = this.b;
                    if (zIsEmpty) {
                        runnable.run();
                        return;
                    }
                    Set set = st1.a;
                    if (set.contains(e.class)) {
                        return;
                    }
                    try {
                        if (set.contains(eVar)) {
                            return;
                        }
                        try {
                            eVar.c(new m91(eVar, runnable, iAPProductType, arrayList, 7));
                        } catch (Throwable th3) {
                            st1.a(eVar, th3);
                        }
                    } catch (Throwable th4) {
                        st1.a(e.class, th4);
                    }
                }
            }
        } catch (Throwable th5) {
            st1.a(this, th5);
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            a(obj, method, objArr);
            return Unit.a;
        } catch (Throwable th) {
            st1.a(this, th);
            return null;
        }
    }
}
