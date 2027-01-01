package defpackage;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.c2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class bc2 extends zb2 {
    public final boolean e;
    public final qb2 f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f329h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f330i;
    public final int j;
    public final int k;
    public final int l;
    public final boolean m;
    public final boolean n;
    public final int o;
    public final boolean p;
    public final boolean q;
    public final int r;

    /* JADX WARN: Code duplicated, block: B:115:0x013b  */
    /* JADX WARN: Code duplicated, block: B:31:0x004d  */
    /* JADX WARN: Code duplicated, block: B:51:0x007b  */
    public bc2(int i2, vga vgaVar, int i3, qb2 qb2Var, int i4, int i5, boolean z) {
        boolean z2;
        boolean z3;
        int i6;
        int i7;
        ox3 ox3Var;
        int i8;
        int i9;
        int i10;
        ox3 ox3Var2;
        int i11;
        int i12;
        int i13;
        super(i2, vgaVar, i3);
        this.f = qb2Var;
        boolean z4 = qb2Var.C;
        ImmutableList immutableList = qb2Var.l;
        int i14 = z4 ? 24 : 16;
        int i15 = 0;
        this.n = qb2Var.B && (i5 & i14) != 0;
        if (!z || (((i11 = (ox3Var2 = this.d).q) != -1 && i11 > qb2Var.a) || ((i12 = ox3Var2.r) != -1 && i12 > qb2Var.b))) {
            z2 = false;
        } else {
            float f = ox3Var2.s;
            if ((f == -1.0f || f <= qb2Var.c) && ((i13 = ox3Var2.f3847h) == -1 || i13 <= qb2Var.d)) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        this.e = z2;
        if (!z || (((i8 = (ox3Var = this.d).q) != -1 && i8 < qb2Var.e) || ((i9 = ox3Var.r) != -1 && i9 < qb2Var.f))) {
            z3 = false;
        } else {
            float f2 = ox3Var.s;
            if ((f2 == -1.0f || f2 >= qb2Var.g) && ((i10 = ox3Var.f3847h) == -1 || i10 >= qb2Var.f3639h)) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        this.g = z3;
        this.f329h = dc2.d(i4, false);
        ox3 ox3Var3 = this.d;
        this.f330i = ox3Var3.f3847h;
        int i16 = ox3Var3.q;
        this.j = (i16 == -1 || (i7 = ox3Var3.r) == -1) ? -1 : i16 * i7;
        int i17 = ox3Var3.e;
        int i18 = qb2Var.m;
        int i19 = Integer.MAX_VALUE;
        this.l = (i17 == 0 || i17 != i18) ? Integer.bitCount(i17 & i18) : Integer.MAX_VALUE;
        int i20 = this.d.e;
        this.m = i20 == 0 || (i20 & 1) != 0;
        for (int i21 = 0; i21 < immutableList.size(); i21++) {
            String str = this.d.l;
            if (str != null && str.equals(immutableList.get(i21))) {
                i19 = i21;
                break;
            }
        }
        this.k = i19;
        this.p = (i4 & 384) == 128;
        this.q = (i4 & 64) == 64;
        ox3 ox3Var4 = this.d;
        String str2 = ox3Var4.l;
        if (str2 != null) {
            i6 = 4;
            switch (str2) {
                case "video/dolby-vision":
                    i6 = 5;
                    break;
                case "video/av01":
                    break;
                case "video/hevc":
                    i6 = 3;
                    break;
                case "video/avc":
                    i6 = 1;
                    break;
                case "video/x-vnd.on2.vp9":
                    i6 = 2;
                    break;
                default:
                    i6 = 0;
                    break;
            }
        } else {
            i6 = 0;
        }
        this.r = i6;
        boolean z5 = this.e;
        qb2 qb2Var2 = this.f;
        if ((ox3Var4.e & 16384) == 0 && dc2.d(i4, qb2Var2.K) && (z5 || qb2Var2.A)) {
            i15 = (!dc2.d(i4, false) || !this.g || !z5 || ox3Var4.f3847h == -1 || qb2Var2.x || qb2Var2.w || (i14 & i4) == 0) ? 1 : 2;
        }
        this.o = i15;
    }

    public static int d(bc2 bc2Var, bc2 bc2Var2) {
        ri1 ri1VarD = ri1.a.e(bc2Var.f329h, bc2Var2.f329h).a(bc2Var.l, bc2Var2.l).e(bc2Var.m, bc2Var2.m).e(bc2Var.e, bc2Var2.e).e(bc2Var.g, bc2Var2.g).d(Integer.valueOf(bc2Var.k), Integer.valueOf(bc2Var2.k), c2.natural().reverse());
        boolean z = bc2Var.p;
        ri1 ri1VarE = ri1VarD.e(z, bc2Var2.p);
        boolean z2 = bc2Var.q;
        ri1 ri1VarE2 = ri1VarE.e(z2, bc2Var2.q);
        if (z && z2) {
            ri1VarE2 = ri1VarE2.a(bc2Var.r, bc2Var2.r);
        }
        return ri1VarE2.g();
    }

    @Override // defpackage.zb2
    public final int a() {
        return this.o;
    }

    @Override // defpackage.zb2
    public final boolean b(zb2 zb2Var) {
        bc2 bc2Var = (bc2) zb2Var;
        if (!this.n && !iya.a(this.d.l, bc2Var.d.l)) {
            return false;
        }
        if (this.f.D) {
            return true;
        }
        return this.p == bc2Var.p && this.q == bc2Var.q;
    }
}
