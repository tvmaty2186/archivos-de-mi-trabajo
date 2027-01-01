package defpackage;

import android.net.Uri;
import android.util.SparseArray;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.f1;
import com.google.common.primitives.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.b;
import java.io.IOException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class sj4 implements je6, ik4 {
    public final j82 a;
    public final m82 b;
    public final h9c c;
    public final m62 d;
    public final b23 e;
    public final u13 f;
    public final mf9 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final u13 f4130h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e52 f4131i;
    public final IdentityHashMap j;
    public final si5 k;
    public final k05 l;
    public final boolean m;
    public final int n;
    public final zx7 o;
    public final gz6 p = new gz6(this, 25);
    public he6 q;
    public int r;
    public wga s;
    public nk4[] t;
    public nk4[] u;
    public int v;
    public wl1 w;

    public sj4(j82 j82Var, m82 m82Var, h9c h9cVar, m62 m62Var, b23 b23Var, u13 u13Var, mf9 mf9Var, u13 u13Var2, e52 e52Var, k05 k05Var, boolean z, int i2, zx7 zx7Var) {
        this.a = j82Var;
        this.b = m82Var;
        this.c = h9cVar;
        this.d = m62Var;
        this.e = b23Var;
        this.f = u13Var;
        this.g = mf9Var;
        this.f4130h = u13Var2;
        this.f4131i = e52Var;
        this.l = k05Var;
        this.m = z;
        this.n = i2;
        this.o = zx7Var;
        k05Var.getClass();
        this.w = new wl1(ImmutableList.of(), ImmutableList.of());
        this.j = new IdentityHashMap();
        this.k = new si5(24);
        this.t = new nk4[0];
        this.u = new nk4[0];
    }

    public static b h(b bVar, b bVar2, boolean z) {
        uj6 uj6Var;
        int i2;
        String str;
        String str2;
        ImmutableList immutableList;
        int i3;
        int i4;
        String str3;
        ImmutableList immutableListOf = ImmutableList.of();
        if (bVar2 != null) {
            str2 = bVar2.k;
            uj6Var = bVar2.l;
            i3 = bVar2.D;
            i2 = bVar2.e;
            i4 = bVar2.f;
            str = bVar2.d;
            str3 = bVar2.b;
            immutableList = bVar2.c;
        } else {
            String strV = jya.v(bVar.k, 1);
            uj6Var = bVar.l;
            if (z) {
                i3 = bVar.D;
                i2 = bVar.e;
                i4 = bVar.f;
                str = bVar.d;
                str3 = bVar.b;
                str2 = strV;
                immutableList = bVar.c;
            } else {
                i2 = 0;
                str = null;
                str2 = strV;
                immutableList = immutableListOf;
                i3 = -1;
                i4 = 0;
                str3 = null;
            }
        }
        String strE = rk6.e(str2);
        int i5 = z ? bVar.f3204h : -1;
        int i6 = z ? bVar.f3205i : -1;
        mx3 mx3Var = new mx3();
        mx3Var.a = bVar.a;
        mx3Var.b = str3;
        mx3Var.c = ImmutableList.copyOf((Collection) immutableList);
        mx3Var.l = rk6.p(bVar.m);
        mx3Var.m = rk6.p(strE);
        mx3Var.j = str2;
        mx3Var.k = uj6Var;
        mx3Var.f3678h = i5;
        mx3Var.f3679i = i6;
        mx3Var.C = i3;
        mx3Var.e = i2;
        mx3Var.f = i4;
        mx3Var.d = str;
        return new b(mx3Var);
    }

    @Override // defpackage.ik4
    public final void a() {
        for (nk4 nk4Var : this.t) {
            mna mnaVar = nk4Var.j;
            ArrayList arrayList = nk4Var.n;
            if (!arrayList.isEmpty()) {
                rj4 rj4Var = (rj4) l55.E(arrayList);
                int iB = nk4Var.d.b(rj4Var);
                if (iB == 1) {
                    rj4Var.K = true;
                } else if (iB == 0) {
                    nk4Var.r.post(new ld2(25, nk4Var, rj4Var));
                } else if (iB == 2 && !nk4Var.T && mnaVar.A()) {
                    mnaVar.n();
                }
            }
        }
        this.q.h(this);
    }

    @Override // defpackage.je6
    public final void b(long j) throws Throwable {
        for (nk4 nk4Var : this.u) {
            if (nk4Var.C && !nk4Var.r()) {
                int length = nk4Var.v.length;
                for (int i2 = 0; i2 < length; i2++) {
                    nk4Var.v[i2].g(j, nk4Var.N[i2]);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.je6
    public final long c(long j, o99 o99Var) {
        for (nk4 nk4Var : this.u) {
            if (nk4Var.A == 2) {
                qj4 qj4Var = nk4Var.d;
                m82 m82Var = qj4Var.g;
                int selectedIndex = qj4Var.q.getSelectedIndex();
                Uri[] uriArr = qj4Var.e;
                ak4 ak4VarA = (selectedIndex >= uriArr.length || selectedIndex == -1) ? null : m82Var.a(true, uriArr[qj4Var.q.getSelectedIndexInTrackGroup()]);
                if (ak4VarA == null) {
                    break;
                }
                ImmutableList immutableList = ak4VarA.r;
                if (immutableList.isEmpty()) {
                    break;
                }
                long j2 = ak4VarA.f74h - m82Var.n;
                long j3 = j - j2;
                int iC = jya.c(immutableList, Long.valueOf(j3), true);
                long j4 = ((xj4) immutableList.get(iC)).e;
                return o99Var.a(j3, j4, (!ak4VarA.c || iC == immutableList.size() - 1) ? j4 : ((xj4) immutableList.get(iC + 1)).e) + j2;
            }
        }
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x027f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0287  */
    /* JADX WARN: Code duplicated, block: B:124:0x028b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0291  */
    /* JADX WARN: Code duplicated, block: B:156:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:195:0x028d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0199  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r30v3, types: [int] */
    /* JADX WARN: Type inference failed for: r30v5 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // defpackage.je6
    public final long d(fg3[] fg3VarArr, boolean[] zArr, w49[] w49VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        Object[] objArr;
        int[] iArr;
        boolean z;
        qj4 qj4Var;
        int i2;
        int i3;
        Object[] objArr2;
        int i4;
        int[] iArr2;
        nk4[] nk4VarArr;
        nk4 nk4Var;
        boolean z2;
        boolean z3;
        Object[] objArr3;
        int i5;
        int i6;
        Object[] objArr4;
        Object[] objArr5;
        int i7;
        ?? r30;
        int[] iArr3 = new int[fg3VarArr.length];
        int[] iArr4 = new int[fg3VarArr.length];
        int i8 = 0;
        while (true) {
            int length = fg3VarArr.length;
            identityHashMap = this.j;
            if (i8 >= length) {
                break;
            }
            w49 w49Var = w49VarArr[i8];
            iArr3[i8] = w49Var == null ? -1 : ((Integer) identityHashMap.get(w49Var)).intValue();
            iArr4[i8] = -1;
            fg3 fg3Var = fg3VarArr[i8];
            if (fg3Var != null) {
                uga trackGroup = fg3Var.getTrackGroup();
                int i9 = 0;
                while (true) {
                    nk4[] nk4VarArr2 = this.t;
                    if (i9 >= nk4VarArr2.length) {
                        break;
                    }
                    nk4 nk4Var2 = nk4VarArr2[i9];
                    nk4Var2.e();
                    if (nk4Var2.I.b(trackGroup) != -1) {
                        iArr4[i8] = i9;
                        break;
                    }
                    i9++;
                }
            }
            i8++;
        }
        identityHashMap.clear();
        int length2 = fg3VarArr.length;
        int length3 = fg3VarArr.length;
        w49[] w49VarArr2 = new w49[length3];
        int length4 = fg3VarArr.length;
        fg3[] fg3VarArr2 = new fg3[length4];
        boolean z4 = false;
        nk4[] nk4VarArr3 = new nk4[this.t.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z5 = false;
        Object[] objArr6 = new w49[length2];
        Object[] objArr7 = w49VarArr2;
        while (i11 < this.t.length) {
            int i13 = length2;
            ?? r7 = z4;
            Object[] objArr8 = objArr6;
            while (true) {
                objArr = objArr8;
                if (r7 >= fg3VarArr.length) {
                    break;
                }
                objArr7[r7] = iArr3[r7] == i11 ? w49VarArr[r7] : null;
                fg3VarArr2[r7] = iArr4[r7] == i11 ? fg3VarArr[r7] : null;
                objArr8 = objArr;
                r7++;
            }
            nk4 nk4Var3 = this.t[i11];
            mna mnaVar = nk4Var3.j;
            int i14 = i11;
            qj4 qj4Var2 = nk4Var3.d;
            Uri[] uriArr = qj4Var2.e;
            m82 m82Var = qj4Var2.g;
            ArrayList arrayList = nk4Var3.n;
            nk4Var3.e();
            int i15 = nk4Var3.E;
            Object[] objArr9 = objArr7;
            ?? r8 = z4;
            while (r8 < length4) {
                jk4 jk4Var = (jk4) objArr9[r8];
                if (jk4Var == null || (fg3VarArr2[r8] != null && zArr[r8])) {
                    r30 = r8;
                } else {
                    r30 = r8;
                    nk4Var3.E--;
                    if (jk4Var.c != -1) {
                        nk4 nk4Var4 = jk4Var.b;
                        int i16 = jk4Var.a;
                        nk4Var4.e();
                        nk4Var4.K.getClass();
                        int i17 = nk4Var4.K[i16];
                        bxb.m(nk4Var4.N[i17]);
                        nk4Var4.N[i17] = z4;
                        jk4Var.c = -1;
                    }
                    objArr9[r30 == true ? 1 : 0] = null;
                }
                fg3VarArr2 = fg3VarArr2;
                r8 = r30 + 1;
            }
            fg3[] fg3VarArr3 = fg3VarArr2;
            boolean z6 = true;
            if (z5) {
                iArr = iArr3;
                z = true;
            } else {
                if (nk4Var3.S) {
                    if (i15 != 0) {
                        iArr = iArr3;
                    }
                    iArr = iArr3;
                    z = true;
                } else {
                    iArr = iArr3;
                    if (j != nk4Var3.P) {
                        z = true;
                    }
                }
                z = z4;
            }
            fg3 fg3Var2 = qj4Var2.q;
            boolean z7 = z;
            fg3 fg3Var3 = fg3Var2;
            ?? r9 = z4;
            while (r9 < length4) {
                ?? r31 = r9;
                fg3 fg3Var4 = fg3VarArr3[r31 == true ? 1 : 0];
                if (fg3Var4 == null) {
                    i7 = length4;
                } else {
                    i7 = length4;
                    boolean z8 = z7;
                    int iB = nk4Var3.I.b(fg3Var4.getTrackGroup());
                    if (iB == nk4Var3.L) {
                        l82 l82Var = (l82) m82Var.d.get(uriArr[qj4Var2.q.getSelectedIndexInTrackGroup()]);
                        if (l82Var != null) {
                            l82Var.k = z4;
                        }
                        qj4Var2.q = fg3Var4;
                        fg3Var3 = fg3Var4;
                    }
                    if (objArr9[r31 == true ? 1 : 0] == null) {
                        nk4Var3.E++;
                        jk4 jk4Var2 = new jk4(nk4Var3, iB);
                        objArr9[r31 == true ? 1 : 0] = jk4Var2;
                        zArr2[r31 == true ? 1 : 0] = z6;
                        if (nk4Var3.K != null) {
                            jk4Var2.b();
                            if (z8) {
                                z7 = z8;
                            } else {
                                mk4 mk4Var = nk4Var3.v[nk4Var3.K[iB]];
                                z7 = (mk4Var.p() == 0 || mk4Var.B(j, z6)) ? false : true;
                            }
                        } else {
                            z7 = z8;
                        }
                    } else {
                        z7 = z8;
                    }
                }
                length4 = i7;
                z4 = false;
                z6 = true;
                r9 = (r31 == true ? 1 : 0) + 1;
            }
            int i18 = length4;
            boolean z9 = z7;
            if (nk4Var3.E == 0) {
                l82 l82Var2 = (l82) m82Var.d.get(uriArr[qj4Var2.q.getSelectedIndexInTrackGroup()]);
                if (l82Var2 != null) {
                    l82Var2.k = false;
                }
                qj4Var2.n = null;
                nk4Var3.G = null;
                nk4Var3.R = true;
                arrayList.clear();
                if (mnaVar.A()) {
                    if (nk4Var3.C) {
                        for (mk4 mk4Var2 : nk4Var3.v) {
                            mk4Var2.h();
                        }
                    }
                    mnaVar.n();
                } else {
                    nk4Var3.w();
                }
                qj4Var = qj4Var2;
                i5 = i10;
                i3 = i13;
                objArr3 = objArr;
                i4 = i14;
                z3 = z9;
                iArr2 = iArr4;
                nk4VarArr = nk4VarArr3;
                nk4Var = nk4Var3;
            } else {
                boolean z10 = true;
                if (arrayList.isEmpty() || Objects.equals(fg3Var3, fg3Var2)) {
                    qj4Var = qj4Var2;
                    i2 = i10;
                    i3 = i13;
                    objArr2 = objArr;
                    i4 = i14;
                    iArr2 = iArr4;
                    nk4VarArr = nk4VarArr3;
                    nk4Var = nk4Var3;
                } else {
                    if (nk4Var3.S) {
                        qj4Var = qj4Var2;
                        i2 = i10;
                        i3 = i13;
                        objArr4 = objArr;
                        i4 = i14;
                        iArr2 = iArr4;
                        nk4VarArr = nk4VarArr3;
                        nk4Var = nk4Var3;
                    } else {
                        long j2 = j < 0 ? -j : 0L;
                        rj4 rj4VarP = nk4Var3.p();
                        long j3 = j2;
                        lb6[] lb6VarArrA = qj4Var2.a(rj4VarP, j);
                        qj4Var = qj4Var2;
                        List list = nk4Var3.o;
                        i2 = i10;
                        i3 = i13;
                        Object[] objArr10 = objArr;
                        i4 = i14;
                        iArr2 = iArr4;
                        nk4VarArr = nk4VarArr3;
                        nk4Var = nk4Var3;
                        fg3 fg3Var5 = fg3Var3;
                        fg3Var5.h(j, j3, C.TIME_UNSET, list, lb6VarArrA);
                        if (fg3Var5.getSelectedIndexInTrackGroup() != qj4Var.f3974h.a(rj4VarP.d)) {
                            z10 = true;
                            objArr4 = objArr10;
                        } else {
                            z10 = true;
                            objArr2 = objArr10;
                        }
                    }
                    nk4Var.R = z10;
                    z2 = z10;
                    z3 = z2;
                    objArr3 = objArr4;
                    if (z3) {
                        nk4Var.x(j, z2);
                        i5 = i2;
                        i6 = 0;
                        while (i6 < i5) {
                            if (objArr9[i6] != null) {
                                zArr2[i6] = z10;
                            }
                            i6++;
                            z10 = true;
                        }
                    } else {
                        i5 = i2;
                    }
                }
                z2 = z5;
                z3 = z9;
                objArr3 = objArr2;
                if (z3) {
                    nk4Var.x(j, z2);
                    i5 = i2;
                    i6 = 0;
                    while (i6 < i5) {
                        if (objArr9[i6] != null) {
                            zArr2[i6] = z10;
                        }
                        i6++;
                        z10 = true;
                    }
                } else {
                    i5 = i2;
                }
            }
            ArrayList arrayList2 = nk4Var.s;
            arrayList2.clear();
            for (int i19 = 0; i19 < i5; i19++) {
                Object obj = objArr9[i19];
                if (obj != null) {
                    arrayList2.add((jk4) obj);
                }
            }
            nk4Var.S = true;
            int i20 = 0;
            boolean z11 = false;
            Object[] objArr11 = objArr3;
            while (i20 < fg3VarArr.length) {
                Object obj2 = objArr9[i20];
                int i21 = i4;
                if (iArr2[i20] == i21) {
                    obj2.getClass();
                    objArr5 = objArr11;
                    objArr5[i20] = obj2;
                    identityHashMap.put(obj2, Integer.valueOf(i21));
                    z11 = true;
                } else {
                    objArr5 = objArr11;
                    if (iArr[i20] == i21) {
                        bxb.m(obj2 == null);
                    }
                }
                i20++;
                objArr11 = objArr5;
                i4 = i21;
            }
            Object[] objArr12 = objArr11;
            int i22 = i4;
            int i23 = i12;
            if (z11) {
                nk4VarArr[i23] = nk4Var;
                i12 = i23 + 1;
                if (i23 == 0) {
                    qj4Var.l = true;
                    if (z3) {
                        ((SparseArray) this.k.b).clear();
                        z5 = true;
                    } else {
                        nk4[] nk4VarArr4 = this.u;
                        if (nk4VarArr4.length == 0 || nk4Var != nk4VarArr4[0]) {
                            ((SparseArray) this.k.b).clear();
                            z5 = true;
                        }
                    }
                } else {
                    qj4Var.l = i22 < this.v;
                }
            }
            i11 = i22 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            nk4VarArr3 = nk4VarArr;
            objArr7 = objArr9;
            fg3VarArr2 = fg3VarArr3;
            length2 = i3;
            z4 = false;
            i10 = i5;
            objArr6 = objArr12;
            length4 = i18;
        }
        boolean z12 = z4;
        System.arraycopy(objArr6, z12 ? 1 : 0, w49VarArr, z12 ? 1 : 0, length2);
        nk4[] nk4VarArr5 = (nk4[]) jya.Q(nk4VarArr3, i12);
        this.u = nk4VarArr5;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(nk4VarArr5);
        AbstractList abstractListC = f1.c(immutableListCopyOf, new kd4(3));
        this.l.getClass();
        this.w = new wl1(immutableListCopyOf, abstractListC);
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0053 A[LOOP:1: B:17:0x0046->B:22:0x0053, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0072  */
    /* JADX WARN: Code duplicated, block: B:33:0x007a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0086  */
    /* JADX WARN: Code duplicated, block: B:36:0x008d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0090  */
    /* JADX WARN: Code duplicated, block: B:40:0x0094  */
    /* JADX WARN: Code duplicated, block: B:41:0x0097  */
    /* JADX WARN: Code duplicated, block: B:49:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0057 A[EDGE_INSN: B:50:0x0057->B:24:0x0057 BREAK  A[LOOP:1: B:17:0x0046->B:22:0x0053], SYNTHETIC] */
    @Override // defpackage.ik4
    public final boolean e(Uri uri, m10 m10Var, boolean z) {
        long j;
        int i2;
        boolean z2;
        int iIndexOf;
        l82 l82Var;
        boolean z3;
        boolean z4 = true;
        for (nk4 nk4Var : this.t) {
            qj4 qj4Var = nk4Var.d;
            Uri[] uriArr = qj4Var.e;
            if (jya.k(uriArr, uri)) {
                if (!z) {
                    mf9 mf9Var = nk4Var.f3730i;
                    cw5 cw5VarK = jx6.k(qj4Var.q);
                    mf9Var.getClass();
                    dw5 dw5VarD = mf9.d(cw5VarK, m10Var);
                    if (dw5VarD != null && dw5VarD.a == 2) {
                        j = dw5VarD.b;
                    }
                    i2 = 0;
                    while (true) {
                        if (i2 < uriArr.length) {
                            i2 = -1;
                            break;
                        }
                        if (uriArr[i2].equals(uri)) {
                            break;
                        }
                        i2++;
                    }
                    if (i2 != -1 && (iIndexOf = qj4Var.q.indexOf(i2)) != -1) {
                        qj4Var.s |= uri.equals(qj4Var.o);
                        if (j == C.TIME_UNSET) {
                            if (qj4Var.q.g(iIndexOf, j)) {
                                l82Var = (l82) qj4Var.g.d.get(uri);
                                if (l82Var != null) {
                                    z3 = !l82.a(l82Var, j);
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    if (j != C.TIME_UNSET) {
                                        z2 = true;
                                    }
                                }
                            }
                            z2 = false;
                        } else if (j != C.TIME_UNSET) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else if (j != C.TIME_UNSET) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                j = -9223372036854775807L;
                i2 = 0;
                while (true) {
                    if (i2 < uriArr.length) {
                        i2 = -1;
                        break;
                    }
                    if (uriArr[i2].equals(uri)) {
                        break;
                        break;
                    }
                    i2++;
                }
                if (i2 != -1) {
                    qj4Var.s |= uri.equals(qj4Var.o);
                    if (j == C.TIME_UNSET) {
                        if (qj4Var.q.g(iIndexOf, j)) {
                            l82Var = (l82) qj4Var.g.d.get(uri);
                            if (l82Var != null) {
                                z3 = !l82.a(l82Var, j);
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                if (j != C.TIME_UNSET) {
                                    z2 = true;
                                }
                            }
                        }
                        z2 = false;
                    } else if (j != C.TIME_UNSET) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else if (j != C.TIME_UNSET) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = true;
            }
            z4 &= z2;
        }
        this.q.h(this);
        return z4;
    }

    public final nk4 f(String str, int i2, Uri[] uriArr, b[] bVarArr, b bVar, List list, Map map, long j) {
        return new nk4(str, i2, this.p, new qj4(this.a, this.b, uriArr, bVarArr, this.c, this.d, this.k, list, this.o), map, this.f4131i, j, bVar, this.e, this.f, this.g, this.f4130h, this.n);
    }

    @Override // defpackage.je6
    public final void g(he6 he6Var, long j) {
        j82 j82Var;
        boolean z;
        List list;
        List list2;
        nk4[] nk4VarArr;
        HashSet hashSet;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        Uri[] uriArr;
        this.q = he6Var;
        m82 m82Var = this.b;
        m82Var.getClass();
        m82Var.e.add(this);
        ek4 ek4Var = m82Var.j;
        ek4Var.getClass();
        List list3 = ek4Var.g;
        List list4 = ek4Var.e;
        Map map = Collections.EMPTY_MAP;
        boolean zIsEmpty = list4.isEmpty();
        List list5 = ek4Var.f2690h;
        int i4 = 0;
        this.r = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        j82 j82Var2 = this.a;
        boolean z4 = this.m;
        if (zIsEmpty) {
            j82Var = j82Var2;
            z = z4;
            list = list3;
            list2 = list5;
        } else {
            b bVar = ek4Var.j;
            int size = list4.size();
            int[] iArr = new int[size];
            int i5 = 0;
            int i6 = 0;
            while (true) {
                list2 = list5;
                if (i5 >= list4.size()) {
                    break;
                }
                b bVar2 = ((dk4) list4.get(i5)).b;
                int i7 = bVar2.v;
                String str = bVar2.k;
                if (i7 > 0 || jya.v(str, 2) != null) {
                    iArr[i5] = 2;
                    i6++;
                } else if (jya.v(str, 1) != null) {
                    iArr[i5] = 1;
                    i4++;
                } else {
                    iArr[i5] = -1;
                }
                i5++;
                list5 = list2;
            }
            if (i6 > 0) {
                z3 = false;
                i3 = i6;
                z2 = true;
            } else if (i4 < size) {
                z2 = false;
                i3 = size - i4;
                z3 = true;
            } else {
                z2 = false;
                i3 = size;
                z3 = false;
            }
            Uri[] uriArr2 = new Uri[i3];
            b[] bVarArr = new b[i3];
            int[] iArr2 = new int[i3];
            int i8 = 0;
            int i9 = 0;
            while (i8 < list4.size()) {
                if (z2) {
                    uriArr = uriArr2;
                    if (iArr[i8] == 2) {
                    }
                    i8++;
                    uriArr2 = uriArr;
                } else {
                    uriArr = uriArr2;
                }
                if (!z3 || iArr[i8] != 1) {
                    dk4 dk4Var = (dk4) list4.get(i8);
                    uriArr[i9] = dk4Var.a;
                    bVarArr[i9] = dk4Var.b;
                    iArr2[i9] = i8;
                    i9++;
                }
                i8++;
                uriArr2 = uriArr;
            }
            Uri[] uriArr3 = uriArr2;
            String str2 = bVarArr[0].k;
            int iU = jya.u(2, str2);
            int iU2 = jya.u(1, str2);
            boolean z5 = (iU2 == 1 || (iU2 == 0 && list3.isEmpty())) && iU <= 1 && iU2 + iU > 0;
            j82Var = j82Var2;
            list = list3;
            z = z4;
            nk4 nk4VarF = f("main", (z2 || iU2 <= 0) ? 0 : 1, uriArr3, bVarArr, ek4Var.j, ek4Var.k, map, j);
            arrayList.add(nk4VarF);
            arrayList2.add(iArr2);
            if (z && z5) {
                ArrayList arrayList3 = new ArrayList();
                if (iU > 0) {
                    b[] bVarArr2 = new b[i3];
                    int i10 = 0;
                    while (i10 < i3) {
                        b bVar3 = bVarArr[i10];
                        String strV = jya.v(bVar3.k, 2);
                        String strE = rk6.e(strV);
                        mx3 mx3Var = new mx3();
                        mx3Var.a = bVar3.a;
                        mx3Var.b = bVar3.b;
                        mx3Var.c = ImmutableList.copyOf((Collection) bVar3.c);
                        mx3Var.l = rk6.p(bVar3.m);
                        mx3Var.m = rk6.p(strE);
                        mx3Var.j = strV;
                        mx3Var.k = bVar3.l;
                        mx3Var.f3678h = bVar3.f3204h;
                        mx3Var.f3679i = bVar3.f3205i;
                        mx3Var.t = bVar3.u;
                        mx3Var.u = bVar3.v;
                        mx3Var.v = bVar3.w;
                        mx3Var.e = bVar3.e;
                        mx3Var.f = bVar3.f;
                        bVarArr2[i10] = new b(mx3Var);
                        i10++;
                        bVarArr = bVarArr;
                    }
                    b[] bVarArr3 = bVarArr;
                    arrayList3.add(new uga("main", bVarArr2));
                    if (iU2 > 0 && (bVar != null || list.isEmpty())) {
                        arrayList3.add(new uga("main:audio", h(bVarArr3[0], bVar, false)));
                    }
                    List list6 = ek4Var.k;
                    if (list6 != null) {
                        for (int i11 = 0; i11 < list6.size(); i11++) {
                            arrayList3.add(new uga(dv9.h("main:cc:", i11), j82Var.b((b) list6.get(i11))));
                        }
                    }
                } else {
                    b[] bVarArr4 = new b[i3];
                    for (int i12 = 0; i12 < i3; i12++) {
                        bVarArr4[i12] = h(bVarArr[i12], bVar, true);
                    }
                    arrayList3.add(new uga("main", bVarArr4));
                }
                mx3 mx3Var2 = new mx3();
                mx3Var2.a = "ID3";
                mx3Var2.m = rk6.p(MimeTypes.APPLICATION_ID3);
                uga ugaVar = new uga("main:id3", new b(mx3Var2));
                arrayList3.add(ugaVar);
                nk4VarF.v((uga[]) arrayList3.toArray(new uga[0]), arrayList3.indexOf(ugaVar));
            } else {
                j82Var = j82Var;
            }
        }
        ArrayList arrayList4 = new ArrayList(list.size());
        ArrayList arrayList5 = new ArrayList(list.size());
        ArrayList arrayList6 = new ArrayList(list.size());
        HashSet hashSet2 = new HashSet();
        int i13 = 0;
        while (i13 < list.size()) {
            List list7 = list;
            String str3 = ((ck4) list7.get(i13)).c;
            if (hashSet2.add(str3)) {
                arrayList4.clear();
                arrayList5.clear();
                arrayList6.clear();
                boolean z6 = true;
                for (int i14 = 0; i14 < list7.size(); i14++) {
                    if (str3.equals(((ck4) list7.get(i14)).c)) {
                        ck4 ck4Var = (ck4) list7.get(i14);
                        arrayList6.add(Integer.valueOf(i14));
                        Uri uri = ck4Var.a;
                        b bVar4 = ck4Var.b;
                        arrayList4.add(uri);
                        arrayList5.add(bVar4);
                        z6 &= jya.u(1, bVar4.k) == 1;
                    }
                }
                String strConcat = "audio:".concat(str3);
                int i15 = jya.a;
                list = list7;
                hashSet = hashSet2;
                i2 = i13;
                nk4 nk4VarF2 = f(strConcat, 1, (Uri[]) arrayList4.toArray(new Uri[0]), (b[]) arrayList5.toArray(new b[0]), null, Collections.EMPTY_LIST, map, j);
                arrayList2.add(a.f(arrayList6));
                arrayList.add(nk4VarF2);
                if (z && z6) {
                    nk4VarF2.v(new uga[]{new uga(strConcat, (b[]) arrayList5.toArray(new b[0]))}, new int[0]);
                }
            } else {
                hashSet = hashSet2;
                i2 = i13;
                list = list7;
            }
            i13 = i2 + 1;
            hashSet2 = hashSet;
        }
        this.v = arrayList.size();
        for (int i16 = 0; i16 < list2.size(); i16++) {
            ck4 ck4Var2 = (ck4) list2.get(i16);
            StringBuilder sbM = js1.m(i16, "subtitle:", ":");
            sbM.append(ck4Var2.c);
            String string = sbM.toString();
            b bVar5 = ck4Var2.b;
            nk4 nk4VarF3 = f(string, 3, new Uri[]{ck4Var2.a}, new b[]{bVar5}, null, Collections.EMPTY_LIST, map, j);
            arrayList2.add(new int[]{i16});
            arrayList.add(nk4VarF3);
            nk4VarF3.v(new uga[]{new uga(string, j82Var.b(bVar5))}, new int[0]);
        }
        this.t = (nk4[]) arrayList.toArray(new nk4[0]);
        this.r = this.t.length;
        int i17 = 0;
        while (true) {
            int i18 = this.v;
            nk4VarArr = this.t;
            if (i17 >= i18) {
                break;
            }
            nk4VarArr[i17].d.l = true;
            i17++;
        }
        for (nk4 nk4Var : nk4VarArr) {
            if (!nk4Var.D) {
                yw5 yw5Var = new yw5();
                yw5Var.a = nk4Var.P;
                nk4Var.i(new zw5(yw5Var));
            }
        }
        this.u = this.t;
    }

    @Override // defpackage.pb9
    public final long getBufferedPositionUs() {
        return this.w.getBufferedPositionUs();
    }

    @Override // defpackage.pb9
    public final long getNextLoadPositionUs() {
        return this.w.getNextLoadPositionUs();
    }

    @Override // defpackage.je6
    public final wga getTrackGroups() {
        wga wgaVar = this.s;
        wgaVar.getClass();
        return wgaVar;
    }

    @Override // defpackage.pb9
    public final boolean i(zw5 zw5Var) {
        if (this.s != null) {
            return this.w.i(zw5Var);
        }
        for (nk4 nk4Var : this.t) {
            if (!nk4Var.D) {
                yw5 yw5Var = new yw5();
                yw5Var.a = nk4Var.P;
                nk4Var.i(new zw5(yw5Var));
            }
        }
        return false;
    }

    @Override // defpackage.pb9
    public final boolean isLoading() {
        return this.w.isLoading();
    }

    @Override // defpackage.je6
    public final void maybeThrowPrepareError() throws IOException {
        for (nk4 nk4Var : this.t) {
            nk4Var.t();
            if (nk4Var.T && !nk4Var.D) {
                throw ParserException.createForMalformedContainer("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // defpackage.je6
    public final long readDiscontinuity() {
        return C.TIME_UNSET;
    }

    @Override // defpackage.pb9
    public final void reevaluateBuffer(long j) {
        this.w.reevaluateBuffer(j);
    }

    @Override // defpackage.je6
    public final long seekToUs(long j) {
        nk4[] nk4VarArr = this.u;
        if (nk4VarArr.length > 0) {
            boolean zX = nk4VarArr[0].x(j, false);
            int i2 = 1;
            while (true) {
                nk4[] nk4VarArr2 = this.u;
                if (i2 >= nk4VarArr2.length) {
                    break;
                }
                nk4VarArr2[i2].x(j, zX);
                i2++;
            }
            if (zX) {
                ((SparseArray) this.k.b).clear();
            }
        }
        return j;
    }
}
