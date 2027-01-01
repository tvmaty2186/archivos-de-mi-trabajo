package defpackage;

import dalvik.system.PathClassLoader;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class bs1 extends PathClassLoader {
    @Override // java.lang.ClassLoader
    public final Class loadClass(String str) {
        if (Object.class.getName().equals(str)) {
            return Object.class;
        }
        try {
            return findClass(str);
        } catch (ClassNotFoundException unused) {
            if (qh1.a().getName().equals(str)) {
                return ni4.class;
            }
            if (qh1.g().getName().equals(str)) {
                return pi4.class;
            }
            return Class.class.getName().equals(str) ? mi4.class : super.loadClass(str);
        }
    }
}
