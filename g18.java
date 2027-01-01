package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class g18 extends lda {
    public static final /* synthetic */ int k = 0;
    public final int b;
    public final ok9 c;
    public final int d;
    public final int e;
    public final int[] f;
    public final int[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final lda[] f2821h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object[] f2822i;
    public final HashMap j;

    public g18(lda[] ldaVarArr, Object[] objArr, ok9 ok9Var) {
        this.c = ok9Var;
        this.b = ok9Var.b.length;
        int length = ldaVarArr.length;
        this.f2821h = ldaVarArr;
        this.f = new int[length];
        this.g = new int[length];
        this.f2822i = objArr;
        this.j = new HashMap();
        int length2 = ldaVarArr.length;
        int i2 = 0;
        int iO = 0;
        int iH = 0;
        int i3 = 0;
        while (i2 < length2) {
            lda ldaVar = ldaVarArr[i2];
            this.f2821h[i3] = ldaVar;
            this.g[i3] = iO;
            this.f[i3] = iH;
            iO += ldaVar.o();
            iH += this.f2821h[i3].h();
            this.j.put(objArr[i3], Integer.valueOf(i3));
            i2++;
            i3++;
        }
        this.d = iO;
        this.e = iH;
    }

    @Override // defpackage.lda
    public final int a(boolean z) {
        if (this.b != 0) {
            int iQ = 0;
            if (z) {
                int[] iArr = this.c.b;
                iQ = iArr.length > 0 ? iArr[0] : -1;
            }
            do {
                lda[] ldaVarArr = this.f2821h;
                if (!ldaVarArr[iQ].p()) {
                    return ldaVarArr[iQ].a(z) + this.g[iQ];
                }
                iQ = q(iQ, z);
            } while (iQ != -1);
        }
        return -1;
    }

    @Override // defpackage.lda
    public final int b(Object obj) {
        int iB;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            Integer num = (Integer) this.j.get(obj2);
            int iIntValue = num == null ? -1 : num.intValue();
            if (iIntValue != -1 && (iB = this.f2821h[iIntValue].b(obj3)) != -1) {
                return this.f[iIntValue] + iB;
            }
        }
        return -1;
    }

    @Override // defpackage.lda
    public final int c(boolean z) {
        int iR;
        int i2 = this.b;
        if (i2 != 0) {
            if (z) {
                int[] iArr = this.c.b;
                iR = iArr.length > 0 ? iArr[iArr.length - 1] : -1;
            } else {
                iR = i2 - 1;
            }
            do {
                lda[] ldaVarArr = this.f2821h;
                if (!ldaVarArr[iR].p()) {
                    return ldaVarArr[iR].c(z) + this.g[iR];
                }
                iR = r(iR, z);
            } while (iR != -1);
        }
        return -1;
    }

    @Override // defpackage.lda
    public final int e(int i2, int i3, boolean z) {
        int[] iArr = this.g;
        int iD = jya.d(iArr, i2 + 1, false, false);
        int i4 = iArr[iD];
        lda[] ldaVarArr = this.f2821h;
        int iE = ldaVarArr[iD].e(i2 - i4, i3 != 2 ? i3 : 0, z);
        if (iE != -1) {
            return i4 + iE;
        }
        int iQ = q(iD, z);
        while (iQ != -1 && ldaVarArr[iQ].p()) {
            iQ = q(iQ, z);
        }
        if (iQ != -1) {
            return ldaVarArr[iQ].a(z) + iArr[iQ];
        }
        if (i3 == 2) {
            return a(z);
        }
        return -1;
    }

    @Override // defpackage.lda
    public final gda f(int i2, gda gdaVar, boolean z) {
        int[] iArr = this.f;
        int iD = jya.d(iArr, i2 + 1, false, false);
        int i3 = this.g[iD];
        this.f2821h[iD].f(i2 - iArr[iD], gdaVar, z);
        gdaVar.c += i3;
        if (z) {
            Object obj = this.f2822i[iD];
            Object obj2 = gdaVar.b;
            obj2.getClass();
            gdaVar.b = Pair.create(obj, obj2);
        }
        return gdaVar;
    }

    @Override // defpackage.lda
    public final gda g(Object obj, gda gdaVar) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.j.get(obj2);
        int iIntValue = num == null ? -1 : num.intValue();
        int i2 = this.g[iIntValue];
        this.f2821h[iIntValue].g(obj3, gdaVar);
        gdaVar.c += i2;
        gdaVar.b = obj;
        return gdaVar;
    }

    @Override // defpackage.lda
    public final int h() {
        return this.e;
    }

    @Override // defpackage.lda
    public final int k(int i2, int i3, boolean z) {
        int[] iArr = this.g;
        int iD = jya.d(iArr, i2 + 1, false, false);
        int i4 = iArr[iD];
        lda[] ldaVarArr = this.f2821h;
        int iK = ldaVarArr[iD].k(i2 - i4, i3 != 2 ? i3 : 0, z);
        if (iK != -1) {
            return i4 + iK;
        }
        int iR = r(iD, z);
        while (iR != -1 && ldaVarArr[iR].p()) {
            iR = r(iR, z);
        }
        if (iR != -1) {
            return ldaVarArr[iR].c(z) + iArr[iR];
        }
        if (i3 == 2) {
            return c(z);
        }
        return -1;
    }

    @Override // defpackage.lda
    public final Object l(int i2) {
        int[] iArr = this.f;
        int iD = jya.d(iArr, i2 + 1, false, false);
        return Pair.create(this.f2822i[iD], this.f2821h[iD].l(i2 - iArr[iD]));
    }

    @Override // defpackage.lda
    public final ida m(int i2, ida idaVar, long j) {
        int[] iArr = this.g;
        int iD = jya.d(iArr, i2 + 1, false, false);
        int i3 = iArr[iD];
        int i4 = this.f[iD];
        this.f2821h[iD].m(i2 - i3, idaVar, j);
        Object objCreate = this.f2822i[iD];
        Object obj = ida.p;
        Object obj2 = idaVar.a;
        if (obj != obj2) {
            objCreate = Pair.create(objCreate, obj2);
        }
        idaVar.a = objCreate;
        idaVar.m += i4;
        idaVar.n += i4;
        return idaVar;
    }

    @Override // defpackage.lda
    public final int o() {
        return this.d;
    }

    public final int q(int i2, boolean z) {
        if (!z) {
            if (i2 < this.b - 1) {
                return i2 + 1;
            }
            return -1;
        }
        ok9 ok9Var = this.c;
        int i3 = ok9Var.c[i2] + 1;
        int[] iArr = ok9Var.b;
        if (i3 < iArr.length) {
            return iArr[i3];
        }
        return -1;
    }

    public final int r(int i2, boolean z) {
        if (!z) {
            if (i2 > 0) {
                return i2 - 1;
            }
            return -1;
        }
        ok9 ok9Var = this.c;
        int i3 = ok9Var.c[i2] - 1;
        if (i3 >= 0) {
            return ok9Var.b[i3];
        }
        return -1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public g18(ArrayList arrayList, ok9 ok9Var) {
        lda[] ldaVarArr = new lda[arrayList.size()];
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            ldaVarArr[i3] = ((mf6) obj).b();
            i3++;
        }
        Object[] objArr = new Object[arrayList.size()];
        int size2 = arrayList.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList.get(i5);
            i5++;
            objArr[i2] = ((mf6) obj2).a();
            i2++;
        }
        this(ldaVarArr, objArr, ok9Var);
    }
}
