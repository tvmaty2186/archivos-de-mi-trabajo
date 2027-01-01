package defpackage;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.m0;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.AccessControlException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class nna implements InvocationHandler {
    public static final ImmutableMap b;
    public final mna a;

    static {
        m0 m0VarBuilder = ImmutableMap.builder();
        for (Method method : mna.class.getMethods()) {
            if (method.getDeclaringClass().equals(mna.class)) {
                try {
                    method.setAccessible(true);
                } catch (AccessControlException unused) {
                }
                m0VarBuilder.f(method.getName(), method);
            }
        }
        b = m0VarBuilder.b();
    }

    public nna(mna mnaVar) {
        this.a = mnaVar;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        String name = method.getName();
        Method method2 = (Method) b.get(name);
        if (method2 == null) {
            zg0.v(name);
            return null;
        }
        try {
            return method2.invoke(this.a, objArr);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}
