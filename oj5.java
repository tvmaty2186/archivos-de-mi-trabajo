package defpackage;

import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class oj5 implements v83 {
    public static final mj5 f;
    public static final mj5 g;
    public final HashMap a;
    public final HashMap b;
    public final lj5 c;
    public boolean d;
    public static final lj5 e = new lj5(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final nj5 f3812h = new nj5();

    /* JADX WARN: Type inference failed for: r0v1, types: [mj5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [mj5] */
    static {
        final int i2 = 0;
        f = new jza() { // from class: mj5
            @Override // defpackage.s83
            public final void a(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        ((kza) obj2).a((String) obj);
                        break;
                    default:
                        ((kza) obj2).b(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final int i3 = 1;
        g = new jza() { // from class: mj5
            @Override // defpackage.s83
            public final void a(Object obj, Object obj2) {
                switch (i3) {
                    case 0:
                        ((kza) obj2).a((String) obj);
                        break;
                    default:
                        ((kza) obj2).b(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public oj5() {
        HashMap map = new HashMap();
        this.a = map;
        HashMap map2 = new HashMap();
        this.b = map2;
        this.c = e;
        this.d = false;
        map2.put(String.class, f);
        map.remove(String.class);
        map2.put(Boolean.class, g);
        map.remove(Boolean.class);
        map2.put(Date.class, f3812h);
        map.remove(Date.class);
    }

    public final v83 a(Class cls, qb7 qb7Var) {
        this.a.put(cls, qb7Var);
        this.b.remove(cls);
        return this;
    }
}
