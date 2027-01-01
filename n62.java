package defpackage;

import android.content.Context;
import android.os.Handler;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class n62 {
    public static final ImmutableList n = ImmutableList.of(4800000L, 3100000L, 2100000L, 1500000L, 800000L);
    public static final ImmutableList o = ImmutableList.of(1500000L, 1000000L, 730000L, 440000L, 170000L);
    public static final ImmutableList p = ImmutableList.of(2200000L, 1400000L, 1100000L, 910000L, 620000L);
    public static final ImmutableList q = ImmutableList.of(3000000L, 1900000L, 1400000L, 1000000L, 660000L);
    public static final ImmutableList r = ImmutableList.of(6000000L, 4100000L, 3200000L, 1800000L, 1000000L);
    public static final ImmutableList s = ImmutableList.of(2800000L, 2400000L, 1600000L, 1100000L, 950000L);
    public static n62 t;
    public final ImmutableMap a;
    public final ec0 b;
    public final kn9 c;
    public final g5a d;
    public final boolean e;
    public int f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f3704h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3705i;
    public long j;
    public long k;
    public long l;
    public long m;

    public n62(Context context, Map map, int i2, g5a g5aVar, boolean z) {
        this.a = ImmutableMap.copyOf(map);
        ec0 ec0Var = new ec0();
        ec0Var.a = new CopyOnWriteArrayList();
        this.b = ec0Var;
        this.c = new kn9(i2);
        this.d = g5aVar;
        this.e = z;
        if (context == null) {
            this.f3705i = 0;
            this.l = a(0);
            return;
        }
        b17 b17VarB = b17.b(context);
        int iC = b17VarB.c();
        this.f3705i = iC;
        this.l = a(iC);
        l62 l62Var = new l62(this);
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = (CopyOnWriteArrayList) b17VarB.d;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            if (weakReference.get() == null) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        copyOnWriteArrayList.add(new WeakReference(l62Var));
        ((Handler) b17VarB.c).post(new oi5(22, b17VarB, l62Var));
    }

    public final long a(int i2) {
        Integer numValueOf = Integer.valueOf(i2);
        ImmutableMap immutableMap = this.a;
        Long l = (Long) immutableMap.get(numValueOf);
        if (l == null) {
            l = (Long) immutableMap.get(0);
        }
        if (l == null) {
            l = 1000000L;
        }
        return l.longValue();
    }

    public final void b(int i2, long j, long j2) {
        int i3;
        long j3;
        long j4;
        if (i2 == 0 && j == 0 && j2 == this.m) {
            return;
        }
        this.m = j2;
        for (dc0 dc0Var : this.b.a) {
            if (dc0Var.c) {
                i3 = i2;
                j3 = j;
                j4 = j2;
            } else {
                i3 = i2;
                j3 = j;
                j4 = j2;
                dc0Var.a.post(new bc0(dc0Var, i3, j3, j4, 1));
            }
            i2 = i3;
            j = j3;
            j2 = j4;
        }
    }
}
