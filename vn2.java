package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class vn2 {
    public static final vn2 c;
    public static final vn2 d;
    public static final vn2 e;
    public static final vn2 f;
    public static final vn2 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final vn2[] f4396h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final vn2 f4397i;
    public final boolean a;
    public final int b;

    static {
        vn2 vn2Var = new vn2(0, false);
        c = vn2Var;
        vn2 vn2Var2 = new vn2(1, true);
        vn2 vn2Var3 = new vn2(2, false);
        d = vn2Var3;
        vn2 vn2Var4 = new vn2(3, true);
        vn2 vn2Var5 = new vn2(4, false);
        e = vn2Var5;
        vn2 vn2Var6 = new vn2(5, true);
        vn2 vn2Var7 = new vn2(6, false);
        f = vn2Var7;
        vn2 vn2Var8 = new vn2(7, true);
        vn2 vn2Var9 = new vn2(8, false);
        vn2 vn2Var10 = new vn2(9, true);
        g = vn2Var10;
        f4396h = new vn2[]{vn2Var, vn2Var2, vn2Var3, vn2Var4, vn2Var5, vn2Var6, vn2Var7, vn2Var8, vn2Var9, vn2Var10, new vn2(10, false), new vn2(10, true)};
        f4397i = new vn2(false, 0);
    }

    public vn2(int i2, boolean z) {
        this.b = i2;
        this.a = z;
    }

    public boolean a(vn2 vn2Var) {
        int i2 = vn2Var.b;
        int i3 = this.b;
        if (i3 >= i2) {
            return (!this.a || g == this) && i3 == i2;
        }
        return true;
    }

    public vn2(boolean z, int i2) {
        this.a = z;
        this.b = i2;
    }
}
