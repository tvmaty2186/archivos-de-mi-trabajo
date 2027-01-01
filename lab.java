package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class lab {
    public static final HashMap a = new HashMap();
    public static final HashMap b = new HashMap();

    public static final void a() {
        wab.a.clear();
        wab.b.clear();
        a.clear();
        b.clear();
    }

    public static Object b(Class cls) {
        String name = cls.getName();
        try {
            return Class.forName(name.concat("$$PropsSetter")).newInstance();
        } catch (ClassNotFoundException unused) {
            xi3.o("ViewManagerPropertyUpdater", "Could not find generated setter for " + cls);
            return null;
        } catch (IllegalAccessException e) {
            x7c.o("Unable to instantiate methods getter for ".concat(name), e);
            return null;
        } catch (InstantiationException e2) {
            x7c.o("Unable to instantiate methods getter for ".concat(name), e2);
            return null;
        }
    }

    public static kab c(Class cls) {
        HashMap map = a;
        kab kabVar = (kab) map.get(cls);
        if (kabVar == null) {
            kabVar = (kab) b(cls);
            if (kabVar == null) {
                kabVar = new kab(cls);
            }
            map.put(cls, kabVar);
        }
        return kabVar;
    }

    public static jab d(Class cls) {
        HashMap map = b;
        jab jabVar = (jab) map.get(cls);
        if (jabVar == null) {
            jabVar = (jab) b(cls);
            if (jabVar == null) {
                jabVar = new jab(cls);
            }
            map.put(cls, jabVar);
        }
        return jabVar;
    }
}
