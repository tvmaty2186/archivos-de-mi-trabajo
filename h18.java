package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class h18 extends kda {
    public final int b;
    public final pk9 c;
    public final int d;
    public final int e;
    public final int[] f;
    public final int[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kda[] f2904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object[] f2905i;
    public final HashMap j;

    public h18(ArrayList arrayList, pk9 pk9Var) {
        this.c = pk9Var;
        this.b = pk9Var.b.length;
        int size = arrayList.size();
        this.f = new int[size];
        this.g = new int[size];
        this.f2904h = new kda[size];
        this.f2905i = new Object[size];
        this.j = new HashMap();
        int size2 = arrayList.size();
        int iO = 0;
        int iH = 0;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size2) {
            Object obj = arrayList.get(i3);
            i3++;
            nf6 nf6Var = (nf6) obj;
            this.f2904h[i2] = nf6Var.b();
            this.g[i2] = iO;
            this.f[i2] = iH;
            iO += this.f2904h[i2].o();
            iH += this.f2904h[i2].h();
            this.f2905i[i2] = nf6Var.a();
            this.j.put(this.f2905i[i2], Integer.valueOf(i2));
            i2++;
        }
        this.d = iO;
        this.e = iH;
    }

    @Override // defpackage.kda
    public final int a(boolean z) {
        if (this.b != 0) {
            int iQ = 0;
            if (z) {
                int[] iArr = this.c.b;
                iQ = iArr.length > 0 ? iArr[0] : -1;
            }
            do {
                kda[] kdaVarArr = this.f2904h;
                if (!kdaVarArr[iQ].p()) {
                    return kdaVarArr[iQ].a(z) + this.g[iQ];
                }
                iQ = q(iQ, z);
            } while (iQ != -1);
        }
        return -1;
    }

    @Override // defpackage.kda
    public final int b(Object obj) {
        int iB;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            Integer num = (Integer) this.j.get(obj2);
            int iIntValue = num == null ? -1 : num.intValue();
            if (iIntValue != -1 && (iB = this.f2904h[iIntValue].b(obj3)) != -1) {
                return this.f[iIntValue] + iB;
            }
        }
        return -1;
    }

    @Override // defpackage.kda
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
                kda[] kdaVarArr = this.f2904h;
                if (!kdaVarArr[iR].p()) {
                    return kdaVarArr[iR].c(z) + this.g[iR];
                }
                iR = r(iR, z);
            } while (iR != -1);
        }
        return -1;
    }

    @Override // defpackage.kda
    public final int e(int i2, int i3, boolean z) {
        int[] iArr = this.g;
        int iD = iya.d(iArr, i2 + 1, false, false);
        int i4 = iArr[iD];
        kda[] kdaVarArr = this.f2904h;
        int iE = kdaVarArr[iD].e(i2 - i4, i3 != 2 ? i3 : 0, z);
        if (iE != -1) {
            return i4 + iE;
        }
        int iQ = q(iD, z);
        while (iQ != -1 && kdaVarArr[iQ].p()) {
            iQ = q(iQ, z);
        }
        if (iQ != -1) {
            return kdaVarArr[iQ].a(z) + iArr[iQ];
        }
        if (i3 == 2) {
            return a(z);
        }
        return -1;
    }

    @Override // defpackage.kda
    public final hda f(int i2, hda hdaVar, boolean z) {
        int[] iArr = this.f;
        int iD = iya.d(iArr, i2 + 1, false, false);
        int i3 = this.g[iD];
        this.f2904h[iD].f(i2 - iArr[iD], hdaVar, z);
        hdaVar.c += i3;
        if (z) {
            Object obj = this.f2905i[iD];
            Object obj2 = hdaVar.b;
            obj2.getClass();
            hdaVar.b = Pair.create(obj, obj2);
        }
        return hdaVar;
    }

    @Override // defpackage.kda
    public final hda g(Object obj, hda hdaVar) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.j.get(obj2);
        int iIntValue = num == null ? -1 : num.intValue();
        int i2 = this.g[iIntValue];
        this.f2904h[iIntValue].g(obj3, hdaVar);
        hdaVar.c += i2;
        hdaVar.b = obj;
        return hdaVar;
    }

    @Override // defpackage.kda
    public final int h() {
        return this.e;
    }

    @Override // defpackage.kda
    public final int k(int i2, int i3, boolean z) {
        int[] iArr = this.g;
        int iD = iya.d(iArr, i2 + 1, false, false);
        int i4 = iArr[iD];
        kda[] kdaVarArr = this.f2904h;
        int iK = kdaVarArr[iD].k(i2 - i4, i3 != 2 ? i3 : 0, z);
        if (iK != -1) {
            return i4 + iK;
        }
        int iR = r(iD, z);
        while (iR != -1 && kdaVarArr[iR].p()) {
            iR = r(iR, z);
        }
        if (iR != -1) {
            return kdaVarArr[iR].c(z) + iArr[iR];
        }
        if (i3 == 2) {
            return c(z);
        }
        return -1;
    }

    @Override // defpackage.kda
    public final Object l(int i2) {
        int[] iArr = this.f;
        int iD = iya.d(iArr, i2 + 1, false, false);
        return Pair.create(this.f2905i[iD], this.f2904h[iD].l(i2 - iArr[iD]));
    }

    @Override // defpackage.kda
    public final jda m(int i2, jda jdaVar, long j) {
        int[] iArr = this.g;
        int iD = iya.d(iArr, i2 + 1, false, false);
        int i3 = iArr[iD];
        int i4 = this.f[iD];
        this.f2904h[iD].m(i2 - i3, jdaVar, j);
        Object objCreate = this.f2905i[iD];
        Object obj = jda.q;
        Object obj2 = jdaVar.a;
        if (obj != obj2) {
            objCreate = Pair.create(objCreate, obj2);
        }
        jdaVar.a = objCreate;
        jdaVar.n += i4;
        jdaVar.o += i4;
        return jdaVar;
    }

    @Override // defpackage.kda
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
        pk9 pk9Var = this.c;
        int i3 = pk9Var.c[i2] + 1;
        int[] iArr = pk9Var.b;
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
        pk9 pk9Var = this.c;
        int i3 = pk9Var.c[i2] - 1;
        if (i3 >= 0) {
            return pk9Var.b[i3];
        }
        return -1;
    }
}
