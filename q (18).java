package androidx.fragment.app;

import defpackage.hl9;
import defpackage.yz0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q {
    public static final hl9 a = new hl9(0);

    public static Class a(ClassLoader classLoader, String str) throws ClassNotFoundException {
        hl9 hl9Var = a;
        hl9 hl9Var2 = (hl9) hl9Var.get(classLoader);
        if (hl9Var2 == null) {
            hl9Var2 = new hl9(0);
            hl9Var.put(classLoader, hl9Var2);
        }
        Class cls = (Class) hl9Var2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        hl9Var2.put(str, cls2);
        return cls2;
    }

    public static Class b(ClassLoader classLoader, String str) {
        try {
            return a(classLoader, str);
        } catch (ClassCastException e) {
            throw new Fragment.InstantiationException(yz0.h("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new Fragment.InstantiationException(yz0.h("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }
}
