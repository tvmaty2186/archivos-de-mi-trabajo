package defpackage;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.c2;
import io.bidmachine.media3.common.b;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ac2 extends yb2 {
    public final boolean e;
    public final pb2 f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f48h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f49i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final boolean p;
    public final int q;
    public final boolean r;
    public final int s;
    public final boolean t;
    public final boolean u;
    public final int v;

    /* JADX WARN: Code duplicated, block: B:124:0x016c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0044  */
    /* JADX WARN: Code duplicated, block: B:42:0x006a  */
    /* JADX WARN: Multi-variable type inference failed */
    public ac2(int i2, uga ugaVar, int i3, pb2 pb2Var, int i4, String str, int i5, boolean z) {
        boolean z2;
        boolean z3;
        int i6;
        int iB;
        int i7;
        int i8;
        b bVar;
        int i9;
        int i10;
        int i11;
        b bVar2;
        int i12;
        int i13;
        int i14;
        super(i2, ugaVar, i3);
        this.f = pb2Var;
        boolean z4 = pb2Var.v;
        ImmutableList immutableList = pb2Var.f3722i;
        ImmutableList immutableList2 = pb2Var.j;
        int i15 = z4 ? 24 : 16;
        int i16 = 0;
        this.r = false;
        if (!z || (((i12 = (bVar2 = this.d).u) != -1 && i12 > pb2Var.a) || ((i13 = bVar2.v) != -1 && i13 > pb2Var.b))) {
            z2 = false;
        } else {
            float f = bVar2.w;
            if ((f == -1.0f || f <= pb2Var.c) && ((i14 = bVar2.j) == -1 || i14 <= pb2Var.d)) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        this.e = z2;
        if (!z || (((i9 = (bVar = this.d).u) != -1 && i9 < 0) || ((i10 = bVar.v) != -1 && i10 < 0))) {
            z3 = false;
        } else {
            float f2 = bVar.w;
            if ((f2 == -1.0f || f2 >= 0.0f) && ((i11 = bVar.j) == -1 || i11 >= 0)) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        this.g = z3;
        this.f48h = tg0.j(i4, false);
        b bVar3 = this.d;
        float f3 = bVar3.w;
        this.f49i = f3 != -1.0f && f3 >= 10.0f;
        this.j = bVar3.j;
        int i17 = bVar3.u;
        this.k = (i17 == -1 || (i8 = bVar3.v) == -1) ? -1 : i17 * i8;
        int i18 = 0;
        while (true) {
            i6 = Integer.MAX_VALUE;
            if (i18 >= immutableList2.size()) {
                iB = 0;
                i18 = Integer.MAX_VALUE;
                break;
            } else {
                iB = cc2.b(this.d, (String) immutableList2.get(i18), false);
                if (iB > 0) {
                    break;
                } else {
                    i18++;
                }
            }
        }
        this.m = i18;
        this.n = iB;
        int i19 = this.d.f;
        c2 c2Var = cc2.f424i;
        this.o = (i19 == 0 || i19 != 0) ? Integer.bitCount(0) : Integer.MAX_VALUE;
        int i20 = this.d.f;
        this.p = i20 == 0 || (i20 & 1) != 0;
        this.q = cc2.b(this.d, str, cc2.e(str) == null);
        for (int i21 = 0; i21 < immutableList.size(); i21++) {
            String str2 = this.d.n;
            if (str2 != null && str2.equals(immutableList.get(i21))) {
                i6 = i21;
                break;
            }
        }
        this.l = i6;
        this.t = (i4 & 384) == 128;
        this.u = (i4 & 64) == 64;
        b bVar4 = this.d;
        String str3 = bVar4.n;
        if (str3 != null) {
            i7 = 4;
            switch (str3) {
                case "video/dolby-vision":
                    i7 = 5;
                    break;
                case "video/av01":
                    break;
                case "video/hevc":
                    i7 = 3;
                    break;
                case "video/avc":
                    i7 = 1;
                    break;
                case "video/x-vnd.on2.vp9":
                    i7 = 2;
                    break;
                default:
                    i7 = 0;
                    break;
            }
        } else {
            i7 = 0;
        }
        this.v = i7;
        boolean z5 = this.e;
        pb2 pb2Var2 = this.f;
        if ((bVar4.f & 16384) == 0 && tg0.j(i4, pb2Var2.z) && (z5 || pb2Var2.u)) {
            i16 = (tg0.j(i4, false) && this.g && z5 && bVar4.j != -1 && (i15 & i4) != 0) ? 2 : 1;
        }
        this.s = i16;
    }

    public static int d(ac2 ac2Var, ac2 ac2Var2) {
        ri1 ri1VarD = ri1.a.e(ac2Var.f48h, ac2Var2.f48h).d(Integer.valueOf(ac2Var.m), Integer.valueOf(ac2Var2.m), c2.natural().reverse()).a(ac2Var.n, ac2Var2.n).a(ac2Var.o, ac2Var2.o).e(ac2Var.p, ac2Var2.p).a(ac2Var.q, ac2Var2.q).e(ac2Var.f49i, ac2Var2.f49i).e(ac2Var.e, ac2Var2.e).e(ac2Var.g, ac2Var2.g).d(Integer.valueOf(ac2Var.l), Integer.valueOf(ac2Var2.l), c2.natural().reverse());
        boolean z = ac2Var.t;
        ri1 ri1VarE = ri1VarD.e(z, ac2Var2.t);
        boolean z2 = ac2Var.u;
        ri1 ri1VarE2 = ri1VarE.e(z2, ac2Var2.u);
        if (z && z2) {
            ri1VarE2 = ri1VarE2.a(ac2Var.v, ac2Var2.v);
        }
        return ri1VarE2.g();
    }

    @Override // defpackage.yb2
    public final int a() {
        return this.s;
    }

    @Override // defpackage.yb2
    public final boolean b(yb2 yb2Var) {
        ac2 ac2Var = (ac2) yb2Var;
        if (!this.r && !Objects.equals(this.d.n, ac2Var.d.n)) {
            return false;
        }
        this.f.getClass();
        return this.t == ac2Var.t && this.u == ac2Var.u;
    }
}
