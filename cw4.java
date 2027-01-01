package defpackage;

import android.content.Context;
import com.facebook.appevents.iap.InAppPurchaseUtils;
import com.facebook.appevents.iap.f;
import com.unity3d.services.store.gpbl.bridges.billingclient.v8.BillingClientBridge;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class cw4 implements InvocationHandler {
    public final /* synthetic */ int a;

    /* JADX WARN: Code duplicated, block: B:57:0x021f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0225  */
    /* JADX WARN: Code duplicated, block: B:78:0x026a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x027c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public f a(Context context) {
        Class<?> cls;
        Object objE;
        f fVar;
        Class<?> clsA = InAppPurchaseUtils.a("com.android.billingclient.api.BillingClient");
        Class<?> clsA2 = InAppPurchaseUtils.a("com.android.billingclient.api.Purchase");
        Class<?> clsA3 = InAppPurchaseUtils.a("com.android.billingclient.api.ProductDetails");
        Class<?> clsA4 = InAppPurchaseUtils.a("com.android.billingclient.api.PurchaseHistoryRecord");
        Class<?> clsA5 = InAppPurchaseUtils.a("com.android.billingclient.api.QueryProductDetailsParams$Product");
        Class<?> clsA6 = InAppPurchaseUtils.a("com.android.billingclient.api.BillingResult");
        Class<?> clsA7 = InAppPurchaseUtils.a("com.android.billingclient.api.QueryProductDetailsParams");
        Class<?> clsA8 = InAppPurchaseUtils.a("com.android.billingclient.api.QueryPurchaseHistoryParams");
        Class<?> clsA9 = InAppPurchaseUtils.a("com.android.billingclient.api.QueryPurchasesParams");
        Class<?> clsA10 = InAppPurchaseUtils.a("com.android.billingclient.api.QueryProductDetailsParams$Builder");
        Class<?> clsA11 = InAppPurchaseUtils.a("com.android.billingclient.api.QueryPurchaseHistoryParams$Builder");
        Class<?> clsA12 = InAppPurchaseUtils.a("com.android.billingclient.api.QueryPurchasesParams$Builder");
        Class<?> clsA13 = InAppPurchaseUtils.a("com.android.billingclient.api.QueryProductDetailsParams$Product$Builder");
        Class<?> clsA14 = InAppPurchaseUtils.a("com.android.billingclient.api.BillingClient$Builder");
        Class<?> clsA15 = InAppPurchaseUtils.a("com.android.billingclient.api.PurchasesUpdatedListener");
        Class<?> clsA16 = InAppPurchaseUtils.a("com.android.billingclient.api.BillingClientStateListener");
        Class<?> clsA17 = InAppPurchaseUtils.a("com.android.billingclient.api.ProductDetailsResponseListener");
        Class<?> clsA18 = InAppPurchaseUtils.a("com.android.billingclient.api.PurchasesResponseListener");
        Class<?> clsA19 = InAppPurchaseUtils.a("com.android.billingclient.api.PurchaseHistoryResponseListener");
        if (clsA == null || clsA2 == null || clsA3 == null || clsA4 == null || clsA5 == null || clsA6 == null || clsA7 == null || clsA8 == null || clsA9 == null || clsA10 == null || clsA11 == null || clsA12 == null || clsA13 == null || clsA14 == null || clsA15 == null || clsA16 == null || clsA17 == null || clsA18 == null || clsA19 == null) {
            f.b();
            return null;
        }
        Method methodD = InAppPurchaseUtils.d(clsA, BillingClientBridge.QUERY_PURCHASES_ASYNC_METHOD, clsA9, clsA18);
        Method methodD2 = InAppPurchaseUtils.d(clsA9, "newBuilder", new Class[0]);
        Method methodD3 = InAppPurchaseUtils.d(clsA12, "build", new Class[0]);
        Method methodD4 = InAppPurchaseUtils.d(clsA12, "setProductType", String.class);
        Method methodD5 = InAppPurchaseUtils.d(clsA2, "getOriginalJson", new Class[0]);
        Method methodD6 = InAppPurchaseUtils.d(clsA, "queryPurchaseHistoryAsync", clsA8, clsA19);
        Method methodD7 = InAppPurchaseUtils.d(clsA8, "newBuilder", new Class[0]);
        Method methodD8 = InAppPurchaseUtils.d(clsA11, "build", new Class[0]);
        Method methodD9 = InAppPurchaseUtils.d(clsA11, "setProductType", String.class);
        Method methodD10 = InAppPurchaseUtils.d(clsA4, "getOriginalJson", new Class[0]);
        Method methodD11 = InAppPurchaseUtils.d(clsA, BillingClientBridge.QUERY_PRODUCT_DETAILS_ASYNC_METHOD, clsA7, clsA17);
        Method methodD12 = InAppPurchaseUtils.d(clsA7, "newBuilder", new Class[0]);
        Method methodD13 = InAppPurchaseUtils.d(clsA10, "build", new Class[0]);
        Method methodD14 = InAppPurchaseUtils.d(clsA10, "setProductList", List.class);
        Method methodD15 = InAppPurchaseUtils.d(clsA5, "newBuilder", new Class[0]);
        Method methodD16 = InAppPurchaseUtils.d(clsA13, "build", new Class[0]);
        Method methodD17 = InAppPurchaseUtils.d(clsA13, "setProductId", String.class);
        Method methodD18 = InAppPurchaseUtils.d(clsA13, "setProductType", String.class);
        Method methodD19 = InAppPurchaseUtils.d(clsA3, "toString", new Class[0]);
        Method methodD20 = InAppPurchaseUtils.d(clsA, "startConnection", clsA16);
        Method methodD21 = InAppPurchaseUtils.d(clsA6, "getResponseCode", new Class[0]);
        if (methodD == null || methodD2 == null || methodD3 == null || methodD4 == null || methodD5 == null || methodD6 == null || methodD7 == null || methodD8 == null || methodD9 == null || methodD10 == null || methodD11 == null || methodD12 == null || methodD13 == null || methodD14 == null || methodD15 == null || methodD16 == null || methodD17 == null || methodD18 == null || methodD19 == null || methodD20 == null || methodD21 == null) {
            f.b();
            return null;
        }
        Method methodD22 = InAppPurchaseUtils.d(clsA, "newBuilder", Context.class);
        Method methodD23 = InAppPurchaseUtils.d(clsA14, "setListener", clsA15);
        Method methodD24 = InAppPurchaseUtils.d(clsA14, "enablePendingPurchases", new Class[0]);
        Method methodD25 = InAppPurchaseUtils.d(clsA14, "build", new Class[0]);
        if (methodD25 != null && methodD23 != null && methodD22 != null && methodD24 != null) {
            cls = clsA;
            Object objE2 = InAppPurchaseUtils.e(clsA14, methodD23, InAppPurchaseUtils.e(clsA, methodD22, null, context), Proxy.newProxyInstance(clsA15.getClassLoader(), new Class[]{clsA15}, this));
            if (objE2 != null) {
                objE = InAppPurchaseUtils.e(clsA14, methodD25, InAppPurchaseUtils.e(clsA14, methodD24, objE2, new Object[0]), new Object[0]);
            }
            if (objE == null) {
                f.b();
                return null;
            }
            fVar = new f(objE, cls, clsA2, clsA3, clsA4, clsA5, clsA6, clsA7, clsA8, clsA10, clsA11, clsA13, clsA16, clsA17, clsA19, methodD5, methodD6, methodD7, methodD8, methodD9, methodD10, methodD11, methodD12, methodD13, methodD14, methodD15, methodD16, methodD17, methodD18, methodD19, methodD20, methodD21);
            if (!st1.a.contains(f.class)) {
                try {
                    f.I = fVar;
                } catch (Throwable th) {
                    st1.a(f.class, th);
                }
            }
            if (!st1.a.contains(f.class)) {
                try {
                    return f.I;
                } catch (Throwable th2) {
                    st1.a(f.class, th2);
                }
            }
            return null;
        }
        cls = clsA;
        objE = null;
        if (objE == null) {
            f.b();
            return null;
        }
        fVar = new f(objE, cls, clsA2, clsA3, clsA4, clsA5, clsA6, clsA7, clsA8, clsA10, clsA11, clsA13, clsA16, clsA17, clsA19, methodD5, methodD6, methodD7, methodD8, methodD9, methodD10, methodD11, methodD12, methodD13, methodD14, methodD15, methodD16, methodD17, methodD18, methodD19, methodD20, methodD21);
        if (!st1.a.contains(f.class)) {
            f.I = fVar;
        }
        if (!st1.a.contains(f.class)) {
            return f.I;
        }
        return null;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        switch (this.a) {
            case 0:
                if (!st1.a.contains(this)) {
                    try {
                        obj.getClass();
                        method.getClass();
                    } catch (Throwable th) {
                        st1.a(this, th);
                    }
                }
                break;
            default:
                obj.getClass();
                method.getClass();
                break;
        }
        return null;
        return null;
    }
}
