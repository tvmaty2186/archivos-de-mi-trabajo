package defpackage;

import com.facebook.ads.internal.dynamicloading.b;
import com.facebook.appevents.iap.InAppPurchaseUtils;
import com.facebook.appevents.iap.e;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ir0 implements InvocationHandler {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ ir0(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        AtomicBoolean atomicBoolean;
        Method methodD;
        AtomicBoolean atomicBoolean2;
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                try {
                    return Class.forName(method.getDeclaringClass().getName(), true, opb.class.getClassLoader()).getDeclaredMethod(method.getName(), method.getParameterTypes()).invoke((opb) obj2, objArr);
                } catch (InvocationTargetException e) {
                    throw e.getTargetException();
                } catch (ReflectiveOperationException e2) {
                    gha.l(method, e2, "Reflection failed for method ");
                    return null;
                }
            case 1:
                if (!"toString".equals(method.getName())) {
                    ((b) obj2).a = method;
                }
                return null;
            default:
                Set set = st1.a;
                if (!set.contains(this)) {
                    try {
                        obj.getClass();
                        method.getClass();
                        if (Intrinsics.b(method.getName(), "onBillingSetupFinished")) {
                            Object objB = objArr != null ? oz.B(0, objArr) : null;
                            Class<?> clsA = InAppPurchaseUtils.a("com.android.billingclient.api.BillingResult");
                            if (clsA != null && (methodD = InAppPurchaseUtils.d(clsA, "getResponseCode", new Class[0])) != null && Intrinsics.b(InAppPurchaseUtils.e(clsA, methodD, objB, new Object[0]), 0)) {
                                gc1 gc1Var = e.l;
                                if (set.contains(e.class)) {
                                    atomicBoolean2 = null;
                                } else {
                                    try {
                                        atomicBoolean2 = e.n;
                                    } catch (Throwable th) {
                                        st1.a(e.class, th);
                                        atomicBoolean2 = null;
                                    }
                                }
                                atomicBoolean2.set(true);
                                ((Runnable) obj2).run();
                            }
                        } else {
                            String name = method.getName();
                            name.getClass();
                            if (d.o(name, "onBillingServiceDisconnected", false)) {
                                gc1 gc1Var2 = e.l;
                                if (set.contains(e.class)) {
                                    atomicBoolean = null;
                                } else {
                                    try {
                                        atomicBoolean = e.n;
                                    } catch (Throwable th2) {
                                        st1.a(e.class, th2);
                                        atomicBoolean = null;
                                    }
                                }
                                atomicBoolean.set(false);
                            }
                        }
                    } catch (Throwable th3) {
                        st1.a(this, th3);
                    }
                    break;
                }
                return null;
        }
    }
}
