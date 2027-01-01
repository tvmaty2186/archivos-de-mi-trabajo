package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class e09 implements x2a, w2a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final TreeMap f2652i = new TreeMap();
    public final int a;
    public volatile String b;
    public final long[] c;
    public final double[] d;
    public final String[] e;
    public final byte[][] f;
    public final int[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2653h;

    public e09(int i2) {
        this.a = i2;
        int i3 = i2 + 1;
        this.g = new int[i3];
        this.c = new long[i3];
        this.d = new double[i3];
        this.e = new String[i3];
        this.f = new byte[i3][];
    }

    public static final e09 a(int i2, String str) {
        TreeMap treeMap = f2652i;
        synchronized (treeMap) {
            Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i2));
            if (entryCeilingEntry != null) {
                treeMap.remove(entryCeilingEntry.getKey());
                e09 e09Var = (e09) entryCeilingEntry.getValue();
                e09Var.b = str;
                e09Var.f2653h = i2;
                return e09Var;
            }
            Unit unit = Unit.a;
            e09 e09Var2 = new e09(i2);
            e09Var2.b = str;
            e09Var2.f2653h = i2;
            return e09Var2;
        }
    }

    @Override // defpackage.w2a
    public final void V(int i2, double d) {
        this.g[i2] = 3;
        this.d[i2] = d;
    }

    @Override // defpackage.x2a
    public final String d() {
        String str = this.b;
        if (str != null) {
            return str;
        }
        j2b.h("Required value was null.");
        return null;
    }

    @Override // defpackage.w2a
    public final void e(int i2, long j) {
        this.g[i2] = 2;
        this.c[i2] = j;
    }

    @Override // defpackage.w2a
    public final void f(int i2, byte[] bArr) {
        this.g[i2] = 5;
        this.f[i2] = bArr;
    }

    @Override // defpackage.w2a
    public final void g(int i2) {
        this.g[i2] = 1;
    }

    @Override // defpackage.x2a
    public final void h(w2a w2aVar) {
        int i2 = this.f2653h;
        if (1 > i2) {
            return;
        }
        int i3 = 1;
        while (true) {
            int i4 = this.g[i3];
            if (i4 == 1) {
                w2aVar.g(i3);
            } else if (i4 == 2) {
                w2aVar.e(i3, this.c[i3]);
            } else if (i4 == 3) {
                w2aVar.V(i3, this.d[i3]);
            } else if (i4 == 4) {
                String str = this.e[i3];
                if (str == null) {
                    zg0.p("Required value was null.");
                    return;
                }
                w2aVar.t(i3, str);
            } else if (i4 == 5) {
                byte[] bArr = this.f[i3];
                if (bArr == null) {
                    zg0.p("Required value was null.");
                    return;
                }
                w2aVar.f(i3, bArr);
            }
            if (i3 == i2) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final void release() {
        TreeMap treeMap = f2652i;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.a), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                it.getClass();
                while (true) {
                    int i2 = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i2;
                }
            }
            Unit unit = Unit.a;
        }
    }

    @Override // defpackage.w2a
    public final void t(int i2, String str) {
        str.getClass();
        this.g[i2] = 4;
        this.e[i2] = str;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
