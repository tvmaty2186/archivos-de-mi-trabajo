package defpackage;

import com.facebook.appevents.iap.InAppPurchaseUtils;
import com.facebook.appevents.iap.c;
import com.facebook.appevents.iap.e;
import com.facebook.appevents.iap.f;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.unity3d.services.store.gpbl.proxies.ProductDetailsResponseListenerProxy;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClasses;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class bp1 implements InvocationHandler {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public bp1(c81 c81Var, Function1 function1) {
        this.a = 0;
        this.b = c81Var;
        this.c = function1;
    }

    public void a(Object obj, Method method, Object[] objArr) {
        Class cls;
        Method method2;
        e eVar = (e) this.c;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            obj.getClass();
            method.getClass();
            if (Intrinsics.b(method.getName(), "onSkuDetailsResponse")) {
                Object objB = objArr != null ? oz.B(1, objArr) : null;
                if (objB != null && (objB instanceof List)) {
                    for (Object obj2 : (List) objB) {
                        try {
                            if (st1.a.contains(e.class)) {
                                cls = null;
                            } else {
                                try {
                                    cls = eVar.c;
                                } catch (Throwable th) {
                                    st1.a(e.class, th);
                                    cls = null;
                                }
                            }
                            if (st1.a.contains(e.class)) {
                                method2 = null;
                            } else {
                                try {
                                    method2 = eVar.g;
                                } catch (Throwable th2) {
                                    st1.a(e.class, th2);
                                    method2 = null;
                                }
                            }
                            Object objE = InAppPurchaseUtils.e(cls, method2, obj2, new Object[0]);
                            String str = objE instanceof String ? (String) objE : null;
                            if (str != null) {
                                JSONObject jSONObject = new JSONObject(str);
                                if (jSONObject.has(InAppPurchaseMetaData.KEY_PRODUCT_ID)) {
                                    String string = jSONObject.getString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
                                    gc1 gc1Var = e.l;
                                    ConcurrentHashMap concurrentHashMapH = gc1.h();
                                    string.getClass();
                                    concurrentHashMapH.put(string, jSONObject);
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                    ((Runnable) this.b).run();
                }
            }
        } catch (Throwable th3) {
            st1.a(this, th3);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        int i2 = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                Function1 function1 = (Function1) obj2;
                obj.getClass();
                method.getClass();
                if (Intrinsics.b(method.getName(), "accept") && objArr != null && objArr.length == 1) {
                    Object objCast = KClasses.cast((c81) obj3, objArr[0]);
                    objCast.getClass();
                    function1.invoke(objCast);
                    return Unit.a;
                }
                if (Intrinsics.b(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) {
                    return Boolean.valueOf(obj == objArr[0]);
                }
                if (Intrinsics.b(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
                    return Integer.valueOf(function1.hashCode());
                }
                if (Intrinsics.b(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
                    return function1.toString();
                }
                throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
            case 1:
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
            default:
                Object[] objArr2 = (Object[]) obj3;
                f fVar = (f) obj2;
                obj.getClass();
                method.getClass();
                String name = method.getName();
                if (name != null) {
                    switch (name.hashCode()) {
                        case -1642587947:
                            if (name.equals("onPurchaseHistoryResponse") && !st1.a.contains(f.class)) {
                                try {
                                    fVar.j(objArr2, objArr);
                                } catch (Throwable th2) {
                                    st1.a(f.class, th2);
                                }
                            }
                            break;
                        case -1599362358:
                            if (name.equals("onQueryPurchasesResponse") && !st1.a.contains(f.class)) {
                                try {
                                    fVar.k(objArr2, objArr);
                                } catch (Throwable th3) {
                                    st1.a(f.class, th3);
                                }
                            }
                            break;
                        case -79406125:
                            if (name.equals("onBillingSetupFinished") && !st1.a.contains(f.class)) {
                                try {
                                    fVar.h(objArr2, objArr);
                                } catch (Throwable th4) {
                                    st1.a(f.class, th4);
                                }
                            }
                            break;
                        case 1227540564:
                            if (name.equals("onBillingServiceDisconnected")) {
                                Set set = st1.a;
                                if (!set.contains(f.class)) {
                                    try {
                                        if (!set.contains(fVar)) {
                                            try {
                                                f.H.set(false);
                                            } catch (Throwable th5) {
                                                st1.a(fVar, th5);
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        st1.a(f.class, th6);
                                    }
                                }
                            }
                            break;
                        case 1940131955:
                            if (name.equals(ProductDetailsResponseListenerProxy.onProductDetailsResponseMethodName) && !st1.a.contains(f.class)) {
                                try {
                                    fVar.i(objArr2, objArr);
                                } catch (Throwable th7) {
                                    st1.a(f.class, th7);
                                }
                            }
                            break;
                    }
                }
                return null;
        }
    }

    public /* synthetic */ bp1(c cVar, Object obj, int i2) {
        this.a = i2;
        this.c = cVar;
        this.b = obj;
    }
}
