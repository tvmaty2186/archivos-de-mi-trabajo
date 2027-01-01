package defpackage;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.c2;
import io.bidmachine.media3.common.b;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ib2 extends yb2 implements Comparable {
    public final int e;
    public final boolean f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final pb2 f3002h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3003i;
    public final int j;
    public final int k;
    public final int l;
    public final boolean m;
    public final boolean n;
    public final int o;
    public final int p;
    public final boolean q;
    public final int r;
    public final int s;
    public final int t;
    public final int u;
    public final boolean v;
    public final boolean w;
    public final boolean x;

    /* JADX WARN: Code duplicated, block: B:49:0x00a9  */
    /* JADX WARN: Multi-variable type inference failed */
    public ib2(int i2, uga ugaVar, int i3, pb2 pb2Var, int i4, boolean z, hb2 hb2Var, int i5) {
        int i6;
        int iB;
        boolean z2;
        int iB2;
        super(i2, ugaVar, i3);
        this.f3002h = pb2Var;
        boolean z3 = pb2Var.x;
        ImmutableList immutableList = pb2Var.n;
        ImmutableList immutableList2 = pb2Var.k;
        int i7 = z3 ? 24 : 16;
        int i8 = 0;
        this.m = false;
        this.g = cc2.e(this.d.d);
        this.f3003i = tg0.j(i4, false);
        int i9 = 0;
        while (true) {
            i6 = Integer.MAX_VALUE;
            if (i9 >= immutableList2.size()) {
                iB = 0;
                i9 = Integer.MAX_VALUE;
                break;
            } else {
                iB = cc2.b(this.d, (String) immutableList2.get(i9), false);
                if (iB > 0) {
                    break;
                } else {
                    i9++;
                }
            }
        }
        this.k = i9;
        this.j = iB;
        int i10 = this.d.f;
        this.l = (i10 == 0 || i10 != 0) ? Integer.bitCount(0) : Integer.MAX_VALUE;
        b bVar = this.d;
        int i11 = bVar.f;
        this.n = i11 == 0 || (i11 & 1) != 0;
        this.q = (bVar.e & 1) != 0;
        String str = bVar.n;
        if (str != null) {
            switch (str) {
                case "audio/eac3-joc":
                case "audio/ac4":
                case "audio/iamf":
                    z2 = true;
                    break;
                default:
                    z2 = false;
                    break;
            }
        } else {
            z2 = false;
        }
        this.x = z2;
        int i12 = bVar.D;
        this.r = i12;
        this.s = bVar.E;
        int i13 = bVar.j;
        this.t = i13;
        this.f = (i13 == -1 || i13 <= pb2Var.m) && (i12 == -1 || i12 <= pb2Var.l) && hb2Var.apply(bVar);
        Configuration configuration = Resources.getSystem().getConfiguration();
        String[] strArrSplit = jya.a >= 24 ? configuration.getLocales().toLanguageTags().split(",", -1) : new String[]{configuration.locale.toLanguageTag()};
        for (int i14 = 0; i14 < strArrSplit.length; i14++) {
            strArrSplit[i14] = jya.P(strArrSplit[i14]);
        }
        int i15 = 0;
        while (true) {
            if (i15 >= strArrSplit.length) {
                iB2 = 0;
                i15 = Integer.MAX_VALUE;
                break;
            } else {
                iB2 = cc2.b(this.d, strArrSplit[i15], false);
                if (iB2 > 0) {
                    break;
                } else {
                    i15++;
                }
            }
        }
        this.o = i15;
        this.p = iB2;
        for (int i16 = 0; i16 < immutableList.size(); i16++) {
            String str2 = this.d.n;
            if (str2 != null && str2.equals(immutableList.get(i16))) {
                i6 = i16;
                break;
            }
        }
        this.u = i6;
        this.v = (i4 & 384) == 128;
        this.w = (i4 & 64) == 64;
        boolean z4 = this.f;
        pb2 pb2Var2 = this.f3002h;
        boolean z5 = pb2Var2.z;
        jha jhaVar = pb2Var2.o;
        if (tg0.j(i4, z5) && (z4 || pb2Var2.w)) {
            jhaVar.getClass();
            i8 = (!tg0.j(i4, false) || !z4 || this.d.j == -1 || (!pb2Var2.A && z) || (i7 & i4) == 0) ? 1 : 2;
        }
        this.e = i8;
    }

    @Override // defpackage.yb2
    public final int a() {
        return this.e;
    }

    @Override // defpackage.yb2
    public final boolean b(yb2 yb2Var) {
        int i2;
        String str;
        ib2 ib2Var = (ib2) yb2Var;
        b bVar = ib2Var.d;
        this.f3002h.getClass();
        b bVar2 = this.d;
        int i3 = bVar2.D;
        if (i3 == -1 || i3 != bVar.D) {
            return false;
        }
        return (this.m || ((str = bVar2.n) != null && TextUtils.equals(str, bVar.n))) && (i2 = bVar2.E) != -1 && i2 == bVar.E && this.v == ib2Var.v && this.w == ib2Var.w;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ib2 ib2Var) {
        boolean z = this.f3003i;
        boolean z2 = this.f;
        c2 c2VarReverse = (z2 && z) ? cc2.f424i : cc2.f424i.reverse();
        boolean z3 = ib2Var.f3003i;
        int i2 = ib2Var.t;
        ri1 ri1VarD = ri1.a.e(z, z3).d(Integer.valueOf(this.k), Integer.valueOf(ib2Var.k), c2.natural().reverse()).a(this.j, ib2Var.j).a(this.l, ib2Var.l).e(this.q, ib2Var.q).e(this.n, ib2Var.n).d(Integer.valueOf(this.o), Integer.valueOf(ib2Var.o), c2.natural().reverse()).a(this.p, ib2Var.p).e(z2, ib2Var.f).d(Integer.valueOf(this.u), Integer.valueOf(ib2Var.u), c2.natural().reverse());
        this.f3002h.getClass();
        ri1 ri1VarD2 = ri1VarD.e(this.v, ib2Var.v).e(this.w, ib2Var.w).e(this.x, ib2Var.x).d(Integer.valueOf(this.r), Integer.valueOf(ib2Var.r), c2VarReverse).d(Integer.valueOf(this.s), Integer.valueOf(ib2Var.s), c2VarReverse);
        if (Objects.equals(this.g, ib2Var.g)) {
            ri1VarD2 = ri1VarD2.d(Integer.valueOf(this.t), Integer.valueOf(i2), c2VarReverse);
        }
        return ri1VarD2.g();
    }
}
