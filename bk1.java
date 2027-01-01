package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class bk1 {
    public final String a;
    public final Set b;
    public final Set c;
    public final int d;
    public final int e;
    public final sk1 f;
    public final Set g;

    public bk1(String str, Set set, Set set2, int i2, int i3, sk1 sk1Var, Set set3) {
        this.a = str;
        this.b = Collections.unmodifiableSet(set);
        this.c = Collections.unmodifiableSet(set2);
        this.d = i2;
        this.e = i3;
        this.f = sk1Var;
        this.g = Collections.unmodifiableSet(set3);
    }

    public static ak1 a(xd8 xd8Var) {
        return new ak1(xd8Var, new xd8[0]);
    }

    public static ak1 b(Class cls) {
        return new ak1(cls, new Class[0]);
    }

    public static bk1 c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(xd8.a(cls));
        for (Class cls2 : clsArr) {
            l8c.a(cls2, "Null interface");
            hashSet.add(xd8.a(cls2));
        }
        return new bk1(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new zj1(obj, 1), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + this.d + ", type=" + this.e + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
