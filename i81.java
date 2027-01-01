package defpackage;

import androidx.lifecycle.Lifecycle$Event;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class i81 {
    public static final i81 c = new i81();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void c(HashMap map, h81 h81Var, Lifecycle$Event lifecycle$Event, Class cls) {
        Lifecycle$Event lifecycle$Event2 = (Lifecycle$Event) map.get(h81Var);
        if (lifecycle$Event2 == null || lifecycle$Event == lifecycle$Event2) {
            if (lifecycle$Event2 == null) {
                map.put(h81Var, lifecycle$Event);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + h81Var.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + lifecycle$Event2 + ", new value " + lifecycle$Event);
    }

    public final g81 a(Class cls, Method[] methodArr) {
        int i2;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.a;
        if (superclass != null) {
            g81 g81VarA = (g81) map2.get(superclass);
            if (g81VarA == null) {
                g81VarA = a(superclass, null);
            }
            map.putAll(g81VarA.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            g81 g81VarA2 = (g81) map2.get(cls2);
            if (g81VarA2 == null) {
                g81VarA2 = a(cls2, null);
            }
            for (Map.Entry entry : g81VarA2.b.entrySet()) {
                c(map, (h81) entry.getKey(), (Lifecycle$Event) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                l2c.l("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
                return null;
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            me7 me7Var = (me7) method.getAnnotation(me7.class);
            if (me7Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i2 = 0;
                } else {
                    if (!ds5.class.isAssignableFrom(parameterTypes[0])) {
                        zg0.p("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i2 = 1;
                }
                Lifecycle$Event lifecycle$EventValue = me7Var.value();
                if (parameterTypes.length > 1) {
                    if (!Lifecycle$Event.class.isAssignableFrom(parameterTypes[1])) {
                        zg0.p("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (lifecycle$EventValue != Lifecycle$Event.ON_ANY) {
                        zg0.p("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i2 = 2;
                }
                if (parameterTypes.length > 2) {
                    zg0.p("cannot have more than 2 params");
                    return null;
                }
                c(map, new h81(method, i2), lifecycle$EventValue, cls);
                z = true;
            }
        }
        g81 g81Var = new g81(map);
        map2.put(cls, g81Var);
        this.b.put(cls, Boolean.valueOf(z));
        return g81Var;
    }

    public final boolean b(Class cls) {
        HashMap map = this.b;
        Boolean bool = (Boolean) map.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Method[] declaredMethods = cls.getDeclaredMethods();
            for (Method method : declaredMethods) {
                if (((me7) method.getAnnotation(me7.class)) != null) {
                    a(cls, declaredMethods);
                    return true;
                }
            }
            map.put(cls, Boolean.FALSE);
            return false;
        } catch (NoClassDefFoundError e) {
            l2c.l("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            return false;
        }
    }
}
