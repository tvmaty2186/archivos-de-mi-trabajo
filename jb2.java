package defpackage;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.c2;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class jb2 extends zb2 implements Comparable {
    public final int e;
    public final boolean f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final qb2 f3390h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3391i;
    public final int j;
    public final int k;
    public final int l;
    public final boolean m;
    public final int n;
    public final int o;
    public final boolean p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final boolean u;
    public final boolean v;

    /* JADX WARN: Multi-variable type inference failed */
    public jb2(int i2, vga vgaVar, int i3, qb2 qb2Var, int i4, boolean z, gb2 gb2Var) {
        ImmutableList immutableList;
        int i5;
        int iB;
        String[] strArrSplit;
        int iB2;
        super(i2, vgaVar, i3);
        this.f3390h = qb2Var;
        this.g = dc2.f(this.d.c);
        int i6 = 0;
        this.f3391i = dc2.d(i4, false);
        int i7 = 0;
        while (true) {
            ImmutableList immutableList2 = qb2Var.n;
            immutableList = qb2Var.r;
            i5 = Integer.MAX_VALUE;
            if (i7 >= immutableList2.size()) {
                iB = 0;
                i7 = Integer.MAX_VALUE;
                break;
            } else {
                iB = dc2.b(this.d, (String) qb2Var.n.get(i7), false);
                if (iB > 0) {
                    break;
                } else {
                    i7++;
                }
            }
        }
        this.k = i7;
        this.j = iB;
        int i8 = this.d.e;
        int i9 = qb2Var.o;
        this.l = (i8 == 0 || i8 != i9) ? Integer.bitCount(i8 & i9) : Integer.MAX_VALUE;
        ox3 ox3Var = this.d;
        int i10 = ox3Var.e;
        this.m = i10 == 0 || (i10 & 1) != 0;
        this.p = (ox3Var.d & 1) != 0;
        int i11 = ox3Var.y;
        this.q = i11;
        this.r = ox3Var.z;
        int i12 = ox3Var.f3847h;
        this.s = i12;
        this.f = (i12 == -1 || i12 <= qb2Var.q) && (i11 == -1 || i11 <= qb2Var.p) && gb2Var.apply(ox3Var);
        Configuration configuration = Resources.getSystem().getConfiguration();
        int i13 = iya.a;
        if (i13 >= 24) {
            strArrSplit = configuration.getLocales().toLanguageTags().split(",", -1);
        } else {
            Locale locale = configuration.locale;
            strArrSplit = new String[]{i13 >= 21 ? locale.toLanguageTag() : locale.toString()};
        }
        for (int i14 = 0; i14 < strArrSplit.length; i14++) {
            strArrSplit[i14] = iya.z(strArrSplit[i14]);
        }
        int i15 = 0;
        while (true) {
            if (i15 >= strArrSplit.length) {
                iB2 = 0;
                i15 = Integer.MAX_VALUE;
                break;
            } else {
                iB2 = dc2.b(this.d, strArrSplit[i15], false);
                if (iB2 > 0) {
                    break;
                } else {
                    i15++;
                }
            }
        }
        this.n = i15;
        this.o = iB2;
        for (int i16 = 0; i16 < immutableList.size(); i16++) {
            String str = this.d.l;
            if (str != null && str.equals(immutableList.get(i16))) {
                i5 = i16;
                break;
            }
        }
        this.t = i5;
        this.u = (i4 & 384) == 128;
        this.v = (i4 & 64) == 64;
        boolean z2 = this.f;
        qb2 qb2Var2 = this.f3390h;
        if (dc2.d(i4, qb2Var2.K) && (z2 || qb2Var2.E)) {
            i6 = (!dc2.d(i4, false) || !z2 || this.d.f3847h == -1 || qb2Var2.x || qb2Var2.w || (!qb2Var2.M && z)) ? 1 : 2;
        }
        this.e = i6;
    }

    @Override // defpackage.zb2
    public final int a() {
        return this.e;
    }

    @Override // defpackage.zb2
    public final boolean b(zb2 zb2Var) {
        int i2;
        String str;
        int i3;
        jb2 jb2Var = (jb2) zb2Var;
        ox3 ox3Var = jb2Var.d;
        qb2 qb2Var = this.f3390h;
        boolean z = qb2Var.H;
        ox3 ox3Var2 = this.d;
        if (!z && ((i3 = ox3Var2.y) == -1 || i3 != ox3Var.y)) {
            return false;
        }
        if (!qb2Var.F && ((str = ox3Var2.l) == null || !TextUtils.equals(str, ox3Var.l))) {
            return false;
        }
        if (!qb2Var.G && ((i2 = ox3Var2.z) == -1 || i2 != ox3Var.z)) {
            return false;
        }
        if (qb2Var.I) {
            return true;
        }
        return this.u == jb2Var.u && this.v == jb2Var.v;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final int compareTo(jb2 jb2Var) {
        boolean z = this.f3391i;
        boolean z2 = this.f;
        c2 c2VarReverse = (z2 && z) ? dc2.j : dc2.j.reverse();
        boolean z3 = jb2Var.f3391i;
        int i2 = jb2Var.s;
        ri1 ri1VarD = ri1.a.e(z, z3).d(Integer.valueOf(this.k), Integer.valueOf(jb2Var.k), c2.natural().reverse()).a(this.j, jb2Var.j).a(this.l, jb2Var.l).e(this.p, jb2Var.p).e(this.m, jb2Var.m).d(Integer.valueOf(this.n), Integer.valueOf(jb2Var.n), c2.natural().reverse()).a(this.o, jb2Var.o).e(z2, jb2Var.f).d(Integer.valueOf(this.t), Integer.valueOf(jb2Var.t), c2.natural().reverse());
        int i3 = this.s;
        ri1 ri1VarD2 = ri1VarD.d(Integer.valueOf(i3), Integer.valueOf(i2), this.f3390h.w ? dc2.j.reverse() : dc2.k).e(this.u, jb2Var.u).e(this.v, jb2Var.v).d(Integer.valueOf(this.q), Integer.valueOf(jb2Var.q), c2VarReverse).d(Integer.valueOf(this.r), Integer.valueOf(jb2Var.r), c2VarReverse);
        Integer numValueOf = Integer.valueOf(i3);
        Integer numValueOf2 = Integer.valueOf(i2);
        if (!iya.a(this.g, jb2Var.g)) {
            c2VarReverse = dc2.k;
        }
        return ri1VarD2.d(numValueOf, numValueOf2, c2VarReverse).g();
    }
}
