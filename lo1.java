package defpackage;

import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.core.widgets.analyzer.a;
import androidx.constraintlayout.core.widgets.analyzer.e;
import androidx.constraintlayout.core.widgets.analyzer.g;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lo1 {
    public int A;
    public float B;
    public int[] C;
    public float D;
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public int I;
    public final tn1 J;
    public final tn1 K;
    public final tn1 L;
    public final tn1 M;
    public final tn1 N;
    public final tn1 O;
    public final tn1 P;
    public final tn1 Q;
    public final tn1[] R;
    public final ArrayList S;
    public final boolean[] T;
    public ConstraintWidget$DimensionBehaviour[] U;
    public lo1 V;
    public int W;
    public int X;
    public float Y;
    public int Z;
    public int a0;
    public p31 b;
    public int b0;
    public p31 c;
    public int c0;
    public int d0;
    public int e0;
    public float f0;
    public float g0;
    public Object h0;
    public int i0;
    public String j;
    public boolean j0;
    public boolean k;
    public String k0;
    public boolean l;
    public int l0;
    public boolean m;
    public int m0;
    public boolean n;
    public final float[] n0;
    public int o;
    public final lo1[] o0;
    public int p;
    public final lo1[] p0;
    public int q;
    public lo1 q0;
    public int r;
    public lo1 r0;
    public int s;
    public int s0;
    public final int[] t;
    public int t0;
    public int u;
    public int v;
    public float w;
    public int x;
    public int y;
    public float z;
    public boolean a = false;
    public e d = null;
    public g e = null;
    public final boolean[] f = {true, true};
    public boolean g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3580h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3581i = -1;

    public lo1() {
        new HashMap();
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = -1;
        this.p = -1;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = new int[2];
        this.u = 0;
        this.v = 0;
        this.w = 1.0f;
        this.x = 0;
        this.y = 0;
        this.z = 1.0f;
        this.A = -1;
        this.B = 1.0f;
        this.C = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.D = 0.0f;
        this.E = false;
        this.G = false;
        this.H = 0;
        this.I = 0;
        tn1 tn1Var = new tn1(this, ConstraintAnchor$Type.LEFT);
        this.J = tn1Var;
        tn1 tn1Var2 = new tn1(this, ConstraintAnchor$Type.TOP);
        this.K = tn1Var2;
        tn1 tn1Var3 = new tn1(this, ConstraintAnchor$Type.RIGHT);
        this.L = tn1Var3;
        tn1 tn1Var4 = new tn1(this, ConstraintAnchor$Type.BOTTOM);
        this.M = tn1Var4;
        tn1 tn1Var5 = new tn1(this, ConstraintAnchor$Type.BASELINE);
        this.N = tn1Var5;
        tn1 tn1Var6 = new tn1(this, ConstraintAnchor$Type.CENTER_X);
        this.O = tn1Var6;
        tn1 tn1Var7 = new tn1(this, ConstraintAnchor$Type.CENTER_Y);
        this.P = tn1Var7;
        tn1 tn1Var8 = new tn1(this, ConstraintAnchor$Type.CENTER);
        this.Q = tn1Var8;
        this.R = new tn1[]{tn1Var, tn1Var3, tn1Var2, tn1Var4, tn1Var5, tn1Var8};
        ArrayList arrayList = new ArrayList();
        this.S = arrayList;
        this.T = new boolean[2];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.FIXED;
        this.U = new ConstraintWidget$DimensionBehaviour[]{constraintWidget$DimensionBehaviour, constraintWidget$DimensionBehaviour};
        this.V = null;
        this.W = 0;
        this.X = 0;
        this.Y = 0.0f;
        this.Z = -1;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.f0 = 0.5f;
        this.g0 = 0.5f;
        this.i0 = 0;
        this.j0 = false;
        this.k0 = null;
        this.l0 = 0;
        this.m0 = 0;
        this.n0 = new float[]{-1.0f, -1.0f};
        this.o0 = new lo1[]{null, null};
        this.p0 = new lo1[]{null, null};
        this.q0 = null;
        this.r0 = null;
        this.s0 = -1;
        this.t0 = -1;
        arrayList.add(tn1Var);
        arrayList.add(tn1Var2);
        arrayList.add(tn1Var3);
        arrayList.add(tn1Var4);
        arrayList.add(tn1Var6);
        arrayList.add(tn1Var7);
        arrayList.add(tn1Var8);
        arrayList.add(tn1Var5);
    }

    public static void K(int i2, int i3, String str, StringBuilder sb) {
        if (i2 == i3) {
            return;
        }
        yz0.l(i2, str, " :   ", ",\n", sb);
    }

    public static void L(StringBuilder sb, String str, float f, float f2) {
        if (f == f2) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f);
        sb.append(",\n");
    }

    public static void s(StringBuilder sb, String str, int i2, int i3, int i4, int i5, int i6, float f) {
        sb.append(str);
        sb.append(" :  {\n");
        K(i2, 0, "      size", sb);
        K(i3, 0, "      min", sb);
        K(i4, Integer.MAX_VALUE, "      max", sb);
        K(i5, 0, "      matchMin", sb);
        K(i6, 0, "      matchDef", sb);
        L(sb, "      matchPercent", f, 1.0f);
        sb.append("    },\n");
    }

    public static void t(StringBuilder sb, String str, tn1 tn1Var) {
        if (tn1Var.f == null) {
            return;
        }
        js1.s(sb, "    ", str, " : [ '");
        sb.append(tn1Var.f);
        sb.append("'");
        if (tn1Var.f4214h != Integer.MIN_VALUE || tn1Var.g != 0) {
            sb.append(",");
            sb.append(tn1Var.g);
            if (tn1Var.f4214h != Integer.MIN_VALUE) {
                sb.append(",");
                sb.append(tn1Var.f4214h);
                sb.append(",");
            }
        }
        sb.append(" ] ,\n");
    }

    public final boolean A(int i2) {
        tn1 tn1Var;
        tn1 tn1Var2;
        int i3 = i2 * 2;
        tn1[] tn1VarArr = this.R;
        tn1 tn1Var3 = tn1VarArr[i3];
        tn1 tn1Var4 = tn1Var3.f;
        return (tn1Var4 == null || tn1Var4.f == tn1Var3 || (tn1Var2 = (tn1Var = tn1VarArr[i3 + 1]).f) == null || tn1Var2.f != tn1Var) ? false : true;
    }

    public final boolean B() {
        tn1 tn1Var = this.J;
        tn1 tn1Var2 = tn1Var.f;
        if (tn1Var2 != null && tn1Var2.f == tn1Var) {
            return true;
        }
        tn1 tn1Var3 = this.L;
        tn1 tn1Var4 = tn1Var3.f;
        return tn1Var4 != null && tn1Var4.f == tn1Var3;
    }

    public final boolean C() {
        tn1 tn1Var = this.K;
        tn1 tn1Var2 = tn1Var.f;
        if (tn1Var2 != null && tn1Var2.f == tn1Var) {
            return true;
        }
        tn1 tn1Var3 = this.M;
        tn1 tn1Var4 = tn1Var3.f;
        return tn1Var4 != null && tn1Var4.f == tn1Var3;
    }

    public final boolean D() {
        return this.g && this.i0 != 8;
    }

    public boolean E() {
        if (this.k) {
            return true;
        }
        return this.J.c && this.L.c;
    }

    public boolean F() {
        if (this.l) {
            return true;
        }
        return this.K.c && this.M.c;
    }

    public void G() {
        this.J.j();
        this.K.j();
        this.L.j();
        this.M.j();
        this.N.j();
        this.O.j();
        this.P.j();
        this.Q.j();
        this.V = null;
        this.D = 0.0f;
        this.W = 0;
        this.X = 0;
        this.Y = 0.0f;
        this.Z = -1;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = 0;
        this.e0 = 0;
        this.f0 = 0.5f;
        this.g0 = 0.5f;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = this.U;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.FIXED;
        constraintWidget$DimensionBehaviourArr[0] = constraintWidget$DimensionBehaviour;
        constraintWidget$DimensionBehaviourArr[1] = constraintWidget$DimensionBehaviour;
        this.h0 = null;
        this.i0 = 0;
        this.l0 = 0;
        this.m0 = 0;
        float[] fArr = this.n0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.o = -1;
        this.p = -1;
        int[] iArr = this.C;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.r = 0;
        this.s = 0;
        this.w = 1.0f;
        this.z = 1.0f;
        this.v = Integer.MAX_VALUE;
        this.y = Integer.MAX_VALUE;
        this.u = 0;
        this.x = 0;
        this.A = -1;
        this.B = 1.0f;
        boolean[] zArr = this.f;
        zArr[0] = true;
        zArr[1] = true;
        this.G = false;
        boolean[] zArr2 = this.T;
        zArr2[0] = false;
        zArr2[1] = false;
        this.g = true;
        int[] iArr2 = this.t;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.f3580h = -1;
        this.f3581i = -1;
    }

    public final void H() {
        lo1 lo1Var = this.V;
        if (lo1Var != null && (lo1Var instanceof mo1)) {
            ((mo1) lo1Var).getClass();
        }
        ArrayList arrayList = this.S;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((tn1) arrayList.get(i2)).j();
        }
    }

    public final void I() {
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = false;
        ArrayList arrayList = this.S;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            tn1 tn1Var = (tn1) arrayList.get(i2);
            tn1Var.c = false;
            tn1Var.b = 0;
        }
    }

    public void J(mna mnaVar) {
        this.J.k();
        this.K.k();
        this.L.k();
        this.M.k();
        this.N.k();
        this.Q.k();
        this.O.k();
        this.P.k();
    }

    public final void M(int i2) {
        this.c0 = i2;
        this.E = i2 > 0;
    }

    public final void N(View view) {
        this.h0 = view;
    }

    public final void O(String str) {
        this.k0 = str;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0086 A[PHI: r0
      0x0086: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:46:0x0086, B:36:0x007f, B:24:0x0051, B:26:0x0057, B:28:0x0063, B:30:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0086 -> B:40:0x0087). Please report as a decompilation issue!!! */
    public final void P(String str) {
        float fAbs;
        int i2 = 0;
        if (str == null || str.length() == 0) {
            this.Y = 0.0f;
            return;
        }
        int length = str.length();
        int iIndexOf = str.indexOf(44);
        int i3 = 0;
        int i4 = -1;
        if (iIndexOf > 0 && iIndexOf < length - 1) {
            String strSubstring = str.substring(0, iIndexOf);
            if (!strSubstring.equalsIgnoreCase("W")) {
                i3 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
            }
            i4 = i3;
            i3 = iIndexOf + 1;
        }
        int iIndexOf2 = str.indexOf(58);
        try {
            if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                String strSubstring2 = str.substring(i3);
                if (strSubstring2.length() > 0) {
                    fAbs = Float.parseFloat(strSubstring2);
                } else {
                    fAbs = i2;
                }
            } else {
                String strSubstring3 = str.substring(i3, iIndexOf2);
                String strSubstring4 = str.substring(iIndexOf2 + 1);
                if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                    fAbs = i2;
                } else {
                    float f = Float.parseFloat(strSubstring3);
                    float f2 = Float.parseFloat(strSubstring4);
                    if (f <= 0.0f || f2 <= 0.0f) {
                        fAbs = i2;
                    } else {
                        fAbs = i4 == 1 ? Math.abs(f2 / f) : Math.abs(f / f2);
                    }
                }
            }
        } catch (NumberFormatException unused) {
        }
        i2 = (fAbs > i2 ? 1 : (fAbs == i2 ? 0 : -1));
        if (i2 > 0) {
            this.Y = fAbs;
            this.Z = i4;
        }
    }

    public final void Q(int i2, int i3) {
        if (this.k) {
            return;
        }
        this.J.l(i2);
        this.L.l(i3);
        this.a0 = i2;
        this.W = i3 - i2;
        this.k = true;
    }

    public final void R(int i2, int i3) {
        if (this.l) {
            return;
        }
        this.K.l(i2);
        this.M.l(i3);
        this.b0 = i2;
        this.X = i3 - i2;
        if (this.E) {
            this.N.l(i2 + this.c0);
        }
        this.l = true;
    }

    public final void S() {
        this.E = true;
    }

    public final void T(int i2) {
        this.X = i2;
        int i3 = this.e0;
        if (i2 < i3) {
            this.X = i3;
        }
    }

    public final void U(float f) {
        this.f0 = f;
    }

    public final void V(int i2) {
        this.l0 = i2;
    }

    public final void W(ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour) {
        this.U[0] = constraintWidget$DimensionBehaviour;
    }

    public final void X(int i2, float f, int i3, int i4) {
        this.r = i2;
        this.u = i3;
        if (i4 == Integer.MAX_VALUE) {
            i4 = 0;
        }
        this.v = i4;
        this.w = f;
        if (f <= 0.0f || f >= 1.0f || i2 != 0) {
            return;
        }
        this.r = 2;
    }

    public final void Y(float f) {
        this.n0[0] = f;
    }

    public final void Z() {
        this.F = true;
    }

    public final void a(mo1 mo1Var, et5 et5Var, HashSet hashSet, int i2, boolean z) {
        if (z) {
            if (!hashSet.contains(this)) {
                return;
            }
            bxb.j(mo1Var, et5Var, this);
            hashSet.remove(this);
            b(et5Var, mo1Var.E0(64));
        }
        if (i2 == 0) {
            HashSet hashSet2 = this.J.a;
            if (hashSet2 != null) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    ((tn1) it.next()).d.a(mo1Var, et5Var, hashSet, i2, true);
                }
            }
            HashSet hashSet3 = this.L.a;
            if (hashSet3 != null) {
                Iterator it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    ((tn1) it2.next()).d.a(mo1Var, et5Var, hashSet, i2, true);
                }
                return;
            }
            return;
        }
        HashSet hashSet4 = this.K.a;
        if (hashSet4 != null) {
            Iterator it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                ((tn1) it3.next()).d.a(mo1Var, et5Var, hashSet, i2, true);
            }
        }
        HashSet hashSet5 = this.M.a;
        if (hashSet5 != null) {
            Iterator it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                ((tn1) it4.next()).d.a(mo1Var, et5Var, hashSet, i2, true);
            }
        }
        HashSet hashSet6 = this.N.a;
        if (hashSet6 != null) {
            Iterator it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                ((tn1) it5.next()).d.a(mo1Var, et5Var, hashSet, i2, true);
            }
        }
    }

    public final void a0(int i2) {
        this.C[1] = i2;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x020b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0213  */
    /* JADX WARN: Code duplicated, block: B:131:0x021c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0222  */
    /* JADX WARN: Code duplicated, block: B:134:0x022d  */
    /* JADX WARN: Code duplicated, block: B:137:0x0239  */
    /* JADX WARN: Code duplicated, block: B:138:0x0242  */
    /* JADX WARN: Code duplicated, block: B:148:0x0268  */
    /* JADX WARN: Code duplicated, block: B:160:0x0292  */
    /* JADX WARN: Code duplicated, block: B:164:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:167:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:168:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:171:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:173:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:176:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:178:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:181:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:183:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:186:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:190:0x0305  */
    /* JADX WARN: Code duplicated, block: B:253:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:255:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:262:0x03d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:263:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:275:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:279:0x0417  */
    /* JADX WARN: Code duplicated, block: B:281:0x041c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:283:0x0420  */
    /* JADX WARN: Code duplicated, block: B:286:0x0424  */
    /* JADX WARN: Code duplicated, block: B:290:0x042e  */
    /* JADX WARN: Code duplicated, block: B:293:0x043a  */
    /* JADX WARN: Code duplicated, block: B:296:0x0441  */
    /* JADX WARN: Code duplicated, block: B:298:0x0445  */
    /* JADX WARN: Code duplicated, block: B:301:0x045f  */
    /* JADX WARN: Code duplicated, block: B:320:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:336:0x054e  */
    /* JADX WARN: Code duplicated, block: B:352:0x059f  */
    /* JADX WARN: Code duplicated, block: B:355:0x05af  */
    /* JADX WARN: Code duplicated, block: B:357:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:394:0x0677  */
    /* JADX WARN: Code duplicated, block: B:396:0x067d  */
    /* JADX WARN: Code duplicated, block: B:398:0x0686  */
    /* JADX WARN: Code duplicated, block: B:399:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:402:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:41:0x0099  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00be  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:67:0x0104  */
    /* JADX WARN: Code duplicated, block: B:70:0x0116  */
    /* JADX WARN: Code duplicated, block: B:74:0x0126  */
    /* JADX WARN: Code duplicated, block: B:78:0x0130  */
    /* JADX WARN: Code duplicated, block: B:82:0x0148  */
    /* JADX WARN: Code duplicated, block: B:85:0x0153  */
    /* JADX WARN: Code duplicated, block: B:89:0x016b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0176  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r20v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v6 */
    /* JADX WARN: Type inference failed for: r27v7 */
    /* JADX WARN: Type inference failed for: r27v8 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r4v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v22, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r59v0, types: [lo1] */
    /* JADX WARN: Type inference failed for: r9v15, types: [boolean] */
    public void b(et5 et5Var, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z2;
        HashSet hashSet;
        lo1 lo1Var;
        mo1 mo1Var;
        WeakReference weakReference;
        WeakReference weakReference2;
        lo1 lo1Var2;
        mo1 mo1Var2;
        WeakReference weakReference3;
        WeakReference weakReference4;
        boolean[] zArr;
        tn1 tn1Var;
        boolean[] zArr2;
        ?? r12;
        boolean z3;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        boolean z4;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3;
        boolean z5;
        float f;
        int i14;
        int i15;
        tp9 tp9Var;
        tp9 tp9Var2;
        int i16;
        int i17;
        int i18;
        boolean z6;
        int i19;
        boolean z7;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5;
        boolean z8;
        tn1 tn1Var2;
        tn1 tn1Var3;
        tp9 tp9Var3;
        tp9 tp9Var4;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6;
        ?? r19;
        ?? r3;
        ?? r4;
        int i20;
        tp9 tp9Var5;
        tp9 tp9Var6;
        tp9 tp9Var7;
        int i21;
        int i22;
        int i23;
        int i24;
        tp9 tp9Var8;
        int i25;
        float f2;
        ?? r27;
        g gVar;
        e eVar;
        int i26;
        int i27;
        int i28;
        ?? B;
        boolean zC;
        e eVar2;
        g gVar2;
        boolean z9;
        et5 et5Var2 = et5Var;
        tn1 tn1Var4 = this.J;
        tp9 tp9VarK = et5Var2.k(tn1Var4);
        tn1 tn1Var5 = this.L;
        tp9 tp9VarK2 = et5Var2.k(tn1Var5);
        tn1 tn1Var6 = this.K;
        tp9 tp9VarK3 = et5Var2.k(tn1Var6);
        tn1 tn1Var7 = this.M;
        tp9 tp9VarK4 = et5Var2.k(tn1Var7);
        tn1 tn1Var8 = this.N;
        tp9 tp9VarK5 = et5Var2.k(tn1Var8);
        lo1 lo1Var3 = this.V;
        if (lo1Var3 != null) {
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = lo1Var3.U;
            i3 = 0;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7 = constraintWidget$DimensionBehaviourArr[0];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour8 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            i4 = constraintWidget$DimensionBehaviour7 == constraintWidget$DimensionBehaviour8 ? 1 : 0;
            i5 = constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour8 ? 1 : 0;
            int i29 = this.q;
            if (i29 != 1) {
                i2 = 1;
                if (i29 == 2) {
                    i4 = 0;
                } else if (i29 == 3) {
                }
            } else {
                i2 = 1;
                i5 = 0;
            }
            i6 = this.i0;
            boolean[] zArr3 = this.T;
            i7 = i5;
            if (i6 != 8 && !this.j0) {
                ArrayList arrayList = this.S;
                int size = arrayList.size();
                i8 = i4;
                int i30 = i3;
                while (true) {
                    if (i30 >= size) {
                        if (zArr3[i3] || zArr3[i2]) {
                            break;
                            break;
                        }
                        return;
                    }
                    int i31 = size;
                    HashSet hashSet2 = ((tn1) arrayList.get(i30)).a;
                    if (hashSet2 != null && hashSet2.size() > 0) {
                        break;
                    }
                    i30++;
                    size = i31;
                }
            } else {
                i8 = i4;
            }
            z2 = this.k;
            if (z2 || this.l) {
                if (z2) {
                    et5Var2.d(tp9VarK, this.a0);
                    et5Var2.d(tp9VarK2, this.a0 + this.W);
                    if (i8 != 0 && (lo1Var2 = this.V) != null) {
                        mo1Var2 = (mo1) lo1Var2;
                        weakReference3 = mo1Var2.L0;
                        if (weakReference3 != null || weakReference3.get() == null || tn1Var4.d() > ((tn1) mo1Var2.L0.get()).d()) {
                            mo1Var2.L0 = new WeakReference(tn1Var4);
                        }
                        weakReference4 = mo1Var2.N0;
                        if (weakReference4 != null || weakReference4.get() == null || tn1Var5.d() > ((tn1) mo1Var2.N0.get()).d()) {
                            mo1Var2.N0 = new WeakReference(tn1Var5);
                        }
                    }
                }
                if (this.l) {
                    et5Var2.d(tp9VarK3, this.b0);
                    et5Var2.d(tp9VarK4, this.b0 + this.X);
                    hashSet = tn1Var8.a;
                    if (hashSet != null && hashSet.size() > 0) {
                        et5Var2.d(tp9VarK5, this.b0 + this.c0);
                    }
                    if (i7 != 0 && (lo1Var = this.V) != null) {
                        mo1Var = (mo1) lo1Var;
                        weakReference = mo1Var.K0;
                        if (weakReference != null || weakReference.get() == null || tn1Var6.d() > ((tn1) mo1Var.K0.get()).d()) {
                            mo1Var.K0 = new WeakReference(tn1Var6);
                        }
                        weakReference2 = mo1Var.M0;
                        if (weakReference2 != null || weakReference2.get() == null || tn1Var7.d() > ((tn1) mo1Var.M0.get()).d()) {
                            mo1Var.M0 = new WeakReference(tn1Var7);
                        }
                    }
                }
                if (this.k && this.l) {
                    ?? r13 = i3;
                    this.k = r13;
                    this.l = r13;
                    return;
                }
            }
            zArr = this.f;
            if (z || (eVar2 = this.d) == null || (gVar2 = this.e) == null) {
                tn1Var = tn1Var8;
                zArr2 = zArr;
            } else {
                tn1Var = tn1Var8;
                a aVar = eVar2.f176h;
                zArr2 = zArr;
                if (aVar.j && eVar2.f177i.j && gVar2.f176h.j && gVar2.f177i.j) {
                    et5Var2.d(tp9VarK, aVar.g);
                    et5Var2.d(tp9VarK2, this.d.f177i.g);
                    et5Var2.d(tp9VarK3, this.e.f176h.g);
                    et5Var2.d(tp9VarK4, this.e.f177i.g);
                    et5Var2.d(tp9VarK5, this.e.k.g);
                    if (this.V == null) {
                        z9 = false;
                    } else {
                        if (i8 != 0 && zArr2[0] && !B()) {
                            et5Var2.f(et5Var2.k(this.V.L), tp9VarK2, 0, 8);
                        }
                        if (i7 == 0 || !zArr2[i2] || C()) {
                            z9 = false;
                        } else {
                            z9 = false;
                            et5Var2.f(et5Var2.k(this.V.M), tp9VarK4, 0, 8);
                        }
                    }
                    this.k = z9;
                    this.l = z9;
                    return;
                }
            }
            if (this.V != null) {
                if (A(0)) {
                    ((mo1) this.V).s0(this, 0);
                    int i32 = i2;
                    i28 = i32 == true ? 1 : 0;
                    B = i32;
                } else {
                    i28 = i2;
                    B = B();
                }
                if (A(i28)) {
                    ((mo1) this.V).s0(this, i28);
                    zC = true;
                } else {
                    zC = C();
                }
                if (B != 0 && i8 != 0 && this.i0 != 8 && tn1Var4.f == null && tn1Var5.f == null) {
                    et5Var2.f(et5Var2.k(this.V.L), tp9VarK2, 0, 1);
                }
                if (!zC && i7 != 0 && this.i0 != 8 && tn1Var6.f == null && tn1Var7.f == null && tn1Var == null) {
                    et5Var2.f(et5Var2.k(this.V.M), tp9VarK4, 0, 1);
                }
                z3 = zC;
                r12 = B;
            } else {
                tn1Var4 = tn1Var4;
                r12 = 0;
                z3 = false;
            }
            i9 = this.W;
            i10 = this.d0;
            if (i9 >= i10) {
                i10 = i9;
            }
            i11 = this.X;
            i12 = this.e0;
            if (i11 < i12) {
                i13 = i12;
            } else {
                i13 = i11;
            }
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = this.U;
            constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr2[0];
            constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
            if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2) {
                z4 = true;
            } else {
                z4 = false;
            }
            constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr2[1];
            if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                z5 = true;
            } else {
                z5 = false;
            }
            int i33 = this.Z;
            this.A = i33;
            f = this.Y;
            this.B = f;
            i14 = this.r;
            i15 = this.s;
            if (f > 0.0f) {
                tp9Var = tp9VarK4;
                if (this.i0 != 8) {
                    if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2 || i14 != 0) {
                        i17 = i14;
                    } else {
                        i17 = 3;
                    }
                    if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour2 || i15 != 0) {
                        i27 = i15;
                    } else {
                        i27 = 3;
                    }
                    if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2 && constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour2) {
                        tp9Var2 = tp9VarK5;
                        if (i17 == 3 && i27 == 3) {
                            if (i33 == -1) {
                                if (z4 && !z5) {
                                    this.A = 0;
                                } else if (!z4 && z5) {
                                    this.A = 1;
                                    if (i33 == -1) {
                                        this.B = 1.0f / f;
                                    }
                                }
                            }
                            if (this.A == 0 && (!tn1Var6.h() || !tn1Var7.h())) {
                                this.A = 1;
                            } else if (this.A == 1 && (!tn1Var4.h() || !tn1Var5.h())) {
                                this.A = 0;
                            }
                            if (this.A == -1 && (!tn1Var6.h() || !tn1Var7.h() || !tn1Var4.h() || !tn1Var5.h())) {
                                if (tn1Var6.h() && tn1Var7.h()) {
                                    this.A = 0;
                                } else if (tn1Var4.h() && tn1Var5.h()) {
                                    this.B = 1.0f / this.B;
                                    this.A = 1;
                                }
                            }
                            if (this.A == -1) {
                                int i34 = this.u;
                                if (i34 > 0 && this.x == 0) {
                                    this.A = 0;
                                } else if (i34 == 0 && this.x > 0) {
                                    this.B = 1.0f / this.B;
                                    this.A = 1;
                                }
                            }
                        }
                        tn1Var = tn1Var;
                        i16 = i13;
                        z6 = true;
                        i18 = i27;
                        int[] iArr = this.t;
                        iArr[0] = i17;
                        iArr[1] = i18;
                        if (z6) {
                            int i35 = this.A;
                            i19 = -1;
                            boolean z10 = i35 != 0 || i35 == -1;
                            if (z6 || !((i26 = this.A) == 1 || i26 == i19)) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                            constraintWidget$DimensionBehaviour4 = this.U[0];
                            constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                            if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5 || !(this instanceof mo1)) {
                                z8 = false;
                            } else {
                                z8 = true;
                            }
                            if (z8) {
                                i10 = 0;
                            }
                            tn1Var2 = this.Q;
                            boolean z11 = !tn1Var2.h();
                            boolean z12 = zArr3[0];
                            boolean z13 = zArr3[1];
                            if (this.o != 2 || this.k) {
                                tn1Var3 = tn1Var;
                                tp9Var3 = tp9VarK;
                                tp9Var4 = tp9VarK2;
                                constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                                r19 = r12;
                                r3 = i8;
                                r4 = i7;
                                i20 = i17;
                            } else {
                                if (z && (eVar = this.d) != null) {
                                    a aVar2 = eVar.f176h;
                                    if (aVar2.j && eVar.f177i.j) {
                                        if (z) {
                                            et5Var2.d(tp9VarK, aVar2.g);
                                            et5Var2.d(tp9VarK2, this.d.f177i.g);
                                            if (this.V != null && i8 != 0 && zArr2[0] && !B()) {
                                                et5Var2.f(et5Var2.k(this.V.L), tp9VarK2, 0, 8);
                                            }
                                        }
                                        tn1Var3 = tn1Var;
                                        tp9Var3 = tp9VarK;
                                        tp9Var4 = tp9VarK2;
                                        constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                                        r19 = r12;
                                        r3 = i8;
                                        r4 = i7;
                                        i20 = i17;
                                    }
                                }
                                lo1 lo1Var4 = this.V;
                                tp9 tp9VarK6 = lo1Var4 != null ? et5Var2.k(lo1Var4.L) : null;
                                lo1 lo1Var5 = this.V;
                                tp9 tp9VarK7 = lo1Var5 != null ? et5Var2.k(lo1Var5.J) : null;
                                boolean z14 = zArr2[0];
                                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr3 = this.U;
                                ?? r5 = i8;
                                i20 = i17;
                                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour9 = constraintWidget$DimensionBehaviourArr3[0];
                                ?? r110 = r12;
                                int i36 = this.a0;
                                int i37 = this.d0;
                                int i38 = this.C[0];
                                float f3 = this.f0;
                                boolean z15 = constraintWidget$DimensionBehaviourArr3[1] == constraintWidget$DimensionBehaviour2;
                                tp9Var4 = tp9VarK2;
                                tp9Var3 = tp9VarK;
                                ?? r6 = i7;
                                tn1Var3 = tn1Var;
                                constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                                et5Var2 = et5Var;
                                d(et5Var2, true, r5, r6, z14, tp9VarK7, tp9VarK6, constraintWidget$DimensionBehaviour9, z8, this.J, this.L, i36, i10, i37, i38, f3, z10, z15, r110, z3, z12, i20, i18, this.u, this.v, this.w, z11);
                                r3 = r5;
                                r4 = r6;
                                r19 = r110;
                            }
                            if (z || (gVar = this.e) == null) {
                                tp9Var5 = tp9VarK3;
                                tp9Var6 = tp9Var;
                                tp9Var7 = tp9Var2;
                                i21 = 0;
                                i22 = 8;
                                i23 = 1;
                                i24 = 1;
                            } else {
                                a aVar3 = gVar.f176h;
                                if (aVar3.j && gVar.f177i.j) {
                                    int i39 = aVar3.g;
                                    tp9Var5 = tp9VarK3;
                                    et5Var2.d(tp9Var5, i39);
                                    tp9Var6 = tp9Var;
                                    et5Var2.d(tp9Var6, this.e.f177i.g);
                                    tp9Var7 = tp9Var2;
                                    et5Var2.d(tp9Var7, this.e.k.g);
                                    lo1 lo1Var6 = this.V;
                                    if (lo1Var6 == null || z3 || r4 == 0) {
                                        i21 = 0;
                                        i22 = 8;
                                        i23 = 1;
                                    } else {
                                        i23 = 1;
                                        if (zArr2[1]) {
                                            i21 = 0;
                                            i22 = 8;
                                            et5Var2.f(et5Var2.k(lo1Var6.M), tp9Var6, 0, 8);
                                        } else {
                                            i21 = 0;
                                            i22 = 8;
                                        }
                                    }
                                    i24 = i21;
                                } else {
                                    tp9Var5 = tp9VarK3;
                                    tp9Var6 = tp9Var;
                                    tp9Var7 = tp9Var2;
                                    i21 = 0;
                                    i22 = 8;
                                    i23 = 1;
                                    i24 = 1;
                                }
                            }
                            if (this.p == 2) {
                                i24 = i21;
                            }
                            if (i24 != 0 || this.l) {
                                tp9Var8 = tp9Var5;
                            } else {
                                int i40 = (this.U[i23] == constraintWidget$DimensionBehaviour6 && (this instanceof mo1)) ? i23 : i21;
                                int i41 = i40 != 0 ? i21 : i16;
                                lo1 lo1Var7 = this.V;
                                tp9 tp9VarK8 = lo1Var7 != null ? et5Var2.k(lo1Var7.M) : null;
                                lo1 lo1Var8 = this.V;
                                tp9 tp9VarK9 = lo1Var8 != null ? et5Var2.k(lo1Var8.K) : null;
                                int i42 = this.c0;
                                if (i42 > 0 || this.i0 == i22) {
                                    r27 = z11;
                                    tn1 tn1Var9 = tn1Var3;
                                    if (tn1Var9.f != null) {
                                        et5Var2.e(tp9Var7, tp9Var5, i42, i22);
                                        et5Var2.e(tp9Var7, et5Var2.k(tn1Var9.f), tn1Var9.e(), i22);
                                        if (r4 != 0) {
                                            et5Var2.f(tp9VarK8, et5Var2.k(tn1Var7), i21, 5);
                                        }
                                        r27 = i21;
                                    } else if (this.i0 == i22) {
                                        et5Var2.e(tp9Var7, tp9Var5, tn1Var9.e(), i22);
                                        r27 = z11;
                                    } else {
                                        et5Var2.e(tp9Var7, tp9Var5, i42, i22);
                                        r27 = z11;
                                    }
                                }
                                r27 = z11;
                                boolean z16 = zArr2[i23];
                                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr4 = this.U;
                                int i43 = i21;
                                int i44 = i23;
                                tp9Var8 = tp9Var5;
                                et5Var2 = et5Var;
                                d(et5Var2, false, r4, r3, z16, tp9VarK9, tp9VarK8, constraintWidget$DimensionBehaviourArr4[i23], i40, this.K, this.M, this.b0, i41, this.e0, this.C[i44], this.g0, z7, constraintWidget$DimensionBehaviourArr4[i43] == constraintWidget$DimensionBehaviour2 ? i44 : i43, z3, r19, z13, i18, i20, this.x, this.y, this.z, r27);
                            }
                            if (z6) {
                                i25 = this.A;
                                f2 = this.B;
                                if (i25 == 1) {
                                    wy wyVarL = et5Var2.l();
                                    wyVarL.d.g(tp9Var6, -1.0f);
                                    wyVarL.d.g(tp9Var8, 1.0f);
                                    wyVarL.d.g(tp9Var4, f2);
                                    wyVarL.d.g(tp9Var3, -f2);
                                    et5Var2.c(wyVarL);
                                } else {
                                    wy wyVarL2 = et5Var2.l();
                                    wyVarL2.d.g(tp9Var4, -1.0f);
                                    wyVarL2.d.g(tp9Var3, 1.0f);
                                    wyVarL2.d.g(tp9Var6, f2);
                                    wyVarL2.d.g(tp9Var8, -f2);
                                    et5Var2.c(wyVarL2);
                                }
                            }
                            if (tn1Var2.h()) {
                                lo1 lo1Var9 = tn1Var2.f.d;
                                float radians = (float) Math.toRadians(this.D + 90.0f);
                                int iE = tn1Var2.e();
                                ConstraintAnchor$Type constraintAnchor$Type = ConstraintAnchor$Type.LEFT;
                                tp9 tp9VarK10 = et5Var2.k(k(constraintAnchor$Type));
                                ConstraintAnchor$Type constraintAnchor$Type2 = ConstraintAnchor$Type.TOP;
                                tp9 tp9VarK11 = et5Var2.k(k(constraintAnchor$Type2));
                                ConstraintAnchor$Type constraintAnchor$Type3 = ConstraintAnchor$Type.RIGHT;
                                tp9 tp9VarK12 = et5Var2.k(k(constraintAnchor$Type3));
                                ConstraintAnchor$Type constraintAnchor$Type4 = ConstraintAnchor$Type.BOTTOM;
                                tp9 tp9VarK13 = et5Var2.k(k(constraintAnchor$Type4));
                                tp9 tp9VarK14 = et5Var2.k(lo1Var9.k(constraintAnchor$Type));
                                tp9 tp9VarK15 = et5Var2.k(lo1Var9.k(constraintAnchor$Type2));
                                tp9 tp9VarK16 = et5Var2.k(lo1Var9.k(constraintAnchor$Type3));
                                tp9 tp9VarK17 = et5Var2.k(lo1Var9.k(constraintAnchor$Type4));
                                wy wyVarL3 = et5Var2.l();
                                double d = radians;
                                double dSin = Math.sin(d);
                                double d2 = iE;
                                wyVarL3.d.g(tp9VarK15, 0.5f);
                                wyVarL3.d.g(tp9VarK17, 0.5f);
                                wyVarL3.d.g(tp9VarK11, -0.5f);
                                wyVarL3.d.g(tp9VarK13, -0.5f);
                                wyVarL3.b = -((float) (dSin * d2));
                                et5Var2.c(wyVarL3);
                                wy wyVarL4 = et5Var2.l();
                                float fCos = (float) (Math.cos(d) * d2);
                                wyVarL4.d.g(tp9VarK14, 0.5f);
                                wyVarL4.d.g(tp9VarK16, 0.5f);
                                wyVarL4.d.g(tp9VarK10, -0.5f);
                                wyVarL4.d.g(tp9VarK12, -0.5f);
                                wyVarL4.b = -fCos;
                                et5Var2.c(wyVarL4);
                            }
                            this.k = false;
                            this.l = false;
                        }
                        i19 = -1;
                        if (z6) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        constraintWidget$DimensionBehaviour4 = this.U[0];
                        constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                        if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                            i10 = 0;
                        }
                        tn1Var2 = this.Q;
                        boolean z17 = !tn1Var2.h();
                        boolean z18 = zArr3[0];
                        boolean z19 = zArr3[1];
                        if (this.o != 2) {
                            tn1Var3 = tn1Var;
                            tp9Var3 = tp9VarK;
                            tp9Var4 = tp9VarK2;
                            constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                            r19 = r12;
                            r3 = i8;
                            r4 = i7;
                            i20 = i17;
                        } else {
                            tn1Var3 = tn1Var;
                            tp9Var3 = tp9VarK;
                            tp9Var4 = tp9VarK2;
                            constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                            r19 = r12;
                            r3 = i8;
                            r4 = i7;
                            i20 = i17;
                        }
                        if (z) {
                            tp9Var5 = tp9VarK3;
                            tp9Var6 = tp9Var;
                            tp9Var7 = tp9Var2;
                            i21 = 0;
                            i22 = 8;
                            i23 = 1;
                            i24 = 1;
                        } else {
                            tp9Var5 = tp9VarK3;
                            tp9Var6 = tp9Var;
                            tp9Var7 = tp9Var2;
                            i21 = 0;
                            i22 = 8;
                            i23 = 1;
                            i24 = 1;
                        }
                        if (this.p == 2) {
                            i24 = i21;
                        }
                        if (i24 != 0) {
                            tp9Var8 = tp9Var5;
                        } else {
                            tp9Var8 = tp9Var5;
                        }
                        if (z6) {
                            i25 = this.A;
                            f2 = this.B;
                            if (i25 == 1) {
                                wy wyVarL5 = et5Var2.l();
                                wyVarL5.d.g(tp9Var6, -1.0f);
                                wyVarL5.d.g(tp9Var8, 1.0f);
                                wyVarL5.d.g(tp9Var4, f2);
                                wyVarL5.d.g(tp9Var3, -f2);
                                et5Var2.c(wyVarL5);
                            } else {
                                wy wyVarL6 = et5Var2.l();
                                wyVarL6.d.g(tp9Var4, -1.0f);
                                wyVarL6.d.g(tp9Var3, 1.0f);
                                wyVarL6.d.g(tp9Var6, f2);
                                wyVarL6.d.g(tp9Var8, -f2);
                                et5Var2.c(wyVarL6);
                            }
                        }
                        if (tn1Var2.h()) {
                            lo1 lo1Var10 = tn1Var2.f.d;
                            float radians2 = (float) Math.toRadians(this.D + 90.0f);
                            int iE2 = tn1Var2.e();
                            ConstraintAnchor$Type constraintAnchor$Type5 = ConstraintAnchor$Type.LEFT;
                            tp9 tp9VarK18 = et5Var2.k(k(constraintAnchor$Type5));
                            ConstraintAnchor$Type constraintAnchor$Type6 = ConstraintAnchor$Type.TOP;
                            tp9 tp9VarK19 = et5Var2.k(k(constraintAnchor$Type6));
                            ConstraintAnchor$Type constraintAnchor$Type7 = ConstraintAnchor$Type.RIGHT;
                            tp9 tp9VarK110 = et5Var2.k(k(constraintAnchor$Type7));
                            ConstraintAnchor$Type constraintAnchor$Type8 = ConstraintAnchor$Type.BOTTOM;
                            tp9 tp9VarK111 = et5Var2.k(k(constraintAnchor$Type8));
                            tp9 tp9VarK112 = et5Var2.k(lo1Var10.k(constraintAnchor$Type5));
                            tp9 tp9VarK113 = et5Var2.k(lo1Var10.k(constraintAnchor$Type6));
                            tp9 tp9VarK114 = et5Var2.k(lo1Var10.k(constraintAnchor$Type7));
                            tp9 tp9VarK115 = et5Var2.k(lo1Var10.k(constraintAnchor$Type8));
                            wy wyVarL7 = et5Var2.l();
                            double d3 = radians2;
                            double dSin2 = Math.sin(d3);
                            double d4 = iE2;
                            wyVarL7.d.g(tp9VarK113, 0.5f);
                            wyVarL7.d.g(tp9VarK115, 0.5f);
                            wyVarL7.d.g(tp9VarK19, -0.5f);
                            wyVarL7.d.g(tp9VarK111, -0.5f);
                            wyVarL7.b = -((float) (dSin2 * d4));
                            et5Var2.c(wyVarL7);
                            wy wyVarL8 = et5Var2.l();
                            float fCos2 = (float) (Math.cos(d3) * d4);
                            wyVarL8.d.g(tp9VarK112, 0.5f);
                            wyVarL8.d.g(tp9VarK114, 0.5f);
                            wyVarL8.d.g(tp9VarK18, -0.5f);
                            wyVarL8.d.g(tp9VarK110, -0.5f);
                            wyVarL8.b = -fCos2;
                            et5Var2.c(wyVarL8);
                        }
                        this.k = false;
                        this.l = false;
                    }
                    tp9Var2 = tp9VarK5;
                    if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2 && i17 == 3) {
                        this.A = 0;
                        i10 = (int) (i11 * f);
                        tn1Var = tn1Var;
                        i16 = i13;
                        if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                            i17 = 4;
                            z6 = false;
                        }
                        i18 = i27;
                        int[] iArr2 = this.t;
                        iArr2[0] = i17;
                        iArr2[1] = i18;
                        if (z6) {
                            int i310 = this.A;
                            i19 = -1;
                            if (i310 != 0) {
                            }
                            if (z6) {
                                z7 = false;
                            } else {
                                z7 = false;
                            }
                            constraintWidget$DimensionBehaviour4 = this.U[0];
                            constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                            if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                                z8 = false;
                            } else {
                                z8 = false;
                            }
                            if (z8) {
                                i10 = 0;
                            }
                            tn1Var2 = this.Q;
                            boolean z110 = !tn1Var2.h();
                            boolean z111 = zArr3[0];
                            boolean z112 = zArr3[1];
                            if (this.o != 2) {
                                tn1Var3 = tn1Var;
                                tp9Var3 = tp9VarK;
                                tp9Var4 = tp9VarK2;
                                constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                                r19 = r12;
                                r3 = i8;
                                r4 = i7;
                                i20 = i17;
                            } else {
                                tn1Var3 = tn1Var;
                                tp9Var3 = tp9VarK;
                                tp9Var4 = tp9VarK2;
                                constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                                r19 = r12;
                                r3 = i8;
                                r4 = i7;
                                i20 = i17;
                            }
                            if (z) {
                                tp9Var5 = tp9VarK3;
                                tp9Var6 = tp9Var;
                                tp9Var7 = tp9Var2;
                                i21 = 0;
                                i22 = 8;
                                i23 = 1;
                                i24 = 1;
                            } else {
                                tp9Var5 = tp9VarK3;
                                tp9Var6 = tp9Var;
                                tp9Var7 = tp9Var2;
                                i21 = 0;
                                i22 = 8;
                                i23 = 1;
                                i24 = 1;
                            }
                            if (this.p == 2) {
                                i24 = i21;
                            }
                            if (i24 != 0) {
                                tp9Var8 = tp9Var5;
                            } else {
                                tp9Var8 = tp9Var5;
                            }
                            if (z6) {
                                i25 = this.A;
                                f2 = this.B;
                                if (i25 == 1) {
                                    wy wyVarL9 = et5Var2.l();
                                    wyVarL9.d.g(tp9Var6, -1.0f);
                                    wyVarL9.d.g(tp9Var8, 1.0f);
                                    wyVarL9.d.g(tp9Var4, f2);
                                    wyVarL9.d.g(tp9Var3, -f2);
                                    et5Var2.c(wyVarL9);
                                } else {
                                    wy wyVarL10 = et5Var2.l();
                                    wyVarL10.d.g(tp9Var4, -1.0f);
                                    wyVarL10.d.g(tp9Var3, 1.0f);
                                    wyVarL10.d.g(tp9Var6, f2);
                                    wyVarL10.d.g(tp9Var8, -f2);
                                    et5Var2.c(wyVarL10);
                                }
                            }
                            if (tn1Var2.h()) {
                                lo1 lo1Var11 = tn1Var2.f.d;
                                float radians3 = (float) Math.toRadians(this.D + 90.0f);
                                int iE3 = tn1Var2.e();
                                ConstraintAnchor$Type constraintAnchor$Type9 = ConstraintAnchor$Type.LEFT;
                                tp9 tp9VarK116 = et5Var2.k(k(constraintAnchor$Type9));
                                ConstraintAnchor$Type constraintAnchor$Type10 = ConstraintAnchor$Type.TOP;
                                tp9 tp9VarK117 = et5Var2.k(k(constraintAnchor$Type10));
                                ConstraintAnchor$Type constraintAnchor$Type11 = ConstraintAnchor$Type.RIGHT;
                                tp9 tp9VarK118 = et5Var2.k(k(constraintAnchor$Type11));
                                ConstraintAnchor$Type constraintAnchor$Type12 = ConstraintAnchor$Type.BOTTOM;
                                tp9 tp9VarK119 = et5Var2.k(k(constraintAnchor$Type12));
                                tp9 tp9VarK1110 = et5Var2.k(lo1Var11.k(constraintAnchor$Type9));
                                tp9 tp9VarK1111 = et5Var2.k(lo1Var11.k(constraintAnchor$Type10));
                                tp9 tp9VarK1112 = et5Var2.k(lo1Var11.k(constraintAnchor$Type11));
                                tp9 tp9VarK1113 = et5Var2.k(lo1Var11.k(constraintAnchor$Type12));
                                wy wyVarL11 = et5Var2.l();
                                double d5 = radians3;
                                double dSin3 = Math.sin(d5);
                                double d6 = iE3;
                                wyVarL11.d.g(tp9VarK1111, 0.5f);
                                wyVarL11.d.g(tp9VarK1113, 0.5f);
                                wyVarL11.d.g(tp9VarK117, -0.5f);
                                wyVarL11.d.g(tp9VarK119, -0.5f);
                                wyVarL11.b = -((float) (dSin3 * d6));
                                et5Var2.c(wyVarL11);
                                wy wyVarL12 = et5Var2.l();
                                float fCos3 = (float) (Math.cos(d5) * d6);
                                wyVarL12.d.g(tp9VarK1110, 0.5f);
                                wyVarL12.d.g(tp9VarK1112, 0.5f);
                                wyVarL12.d.g(tp9VarK116, -0.5f);
                                wyVarL12.d.g(tp9VarK118, -0.5f);
                                wyVarL12.b = -fCos3;
                                et5Var2.c(wyVarL12);
                            }
                            this.k = false;
                            this.l = false;
                        }
                        i19 = -1;
                        if (z6) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        constraintWidget$DimensionBehaviour4 = this.U[0];
                        constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                        if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                            i10 = 0;
                        }
                        tn1Var2 = this.Q;
                        boolean z113 = !tn1Var2.h();
                        boolean z114 = zArr3[0];
                        boolean z115 = zArr3[1];
                        if (this.o != 2) {
                            tn1Var3 = tn1Var;
                            tp9Var3 = tp9VarK;
                            tp9Var4 = tp9VarK2;
                            constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                            r19 = r12;
                            r3 = i8;
                            r4 = i7;
                            i20 = i17;
                        } else {
                            tn1Var3 = tn1Var;
                            tp9Var3 = tp9VarK;
                            tp9Var4 = tp9VarK2;
                            constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                            r19 = r12;
                            r3 = i8;
                            r4 = i7;
                            i20 = i17;
                        }
                        if (z) {
                            tp9Var5 = tp9VarK3;
                            tp9Var6 = tp9Var;
                            tp9Var7 = tp9Var2;
                            i21 = 0;
                            i22 = 8;
                            i23 = 1;
                            i24 = 1;
                        } else {
                            tp9Var5 = tp9VarK3;
                            tp9Var6 = tp9Var;
                            tp9Var7 = tp9Var2;
                            i21 = 0;
                            i22 = 8;
                            i23 = 1;
                            i24 = 1;
                        }
                        if (this.p == 2) {
                            i24 = i21;
                        }
                        if (i24 != 0) {
                            tp9Var8 = tp9Var5;
                        } else {
                            tp9Var8 = tp9Var5;
                        }
                        if (z6) {
                            i25 = this.A;
                            f2 = this.B;
                            if (i25 == 1) {
                                wy wyVarL13 = et5Var2.l();
                                wyVarL13.d.g(tp9Var6, -1.0f);
                                wyVarL13.d.g(tp9Var8, 1.0f);
                                wyVarL13.d.g(tp9Var4, f2);
                                wyVarL13.d.g(tp9Var3, -f2);
                                et5Var2.c(wyVarL13);
                            } else {
                                wy wyVarL14 = et5Var2.l();
                                wyVarL14.d.g(tp9Var4, -1.0f);
                                wyVarL14.d.g(tp9Var3, 1.0f);
                                wyVarL14.d.g(tp9Var6, f2);
                                wyVarL14.d.g(tp9Var8, -f2);
                                et5Var2.c(wyVarL14);
                            }
                        }
                        if (tn1Var2.h()) {
                            lo1 lo1Var12 = tn1Var2.f.d;
                            float radians4 = (float) Math.toRadians(this.D + 90.0f);
                            int iE4 = tn1Var2.e();
                            ConstraintAnchor$Type constraintAnchor$Type13 = ConstraintAnchor$Type.LEFT;
                            tp9 tp9VarK1114 = et5Var2.k(k(constraintAnchor$Type13));
                            ConstraintAnchor$Type constraintAnchor$Type14 = ConstraintAnchor$Type.TOP;
                            tp9 tp9VarK1115 = et5Var2.k(k(constraintAnchor$Type14));
                            ConstraintAnchor$Type constraintAnchor$Type15 = ConstraintAnchor$Type.RIGHT;
                            tp9 tp9VarK1116 = et5Var2.k(k(constraintAnchor$Type15));
                            ConstraintAnchor$Type constraintAnchor$Type16 = ConstraintAnchor$Type.BOTTOM;
                            tp9 tp9VarK1117 = et5Var2.k(k(constraintAnchor$Type16));
                            tp9 tp9VarK1118 = et5Var2.k(lo1Var12.k(constraintAnchor$Type13));
                            tp9 tp9VarK1119 = et5Var2.k(lo1Var12.k(constraintAnchor$Type14));
                            tp9 tp9VarK11110 = et5Var2.k(lo1Var12.k(constraintAnchor$Type15));
                            tp9 tp9VarK11111 = et5Var2.k(lo1Var12.k(constraintAnchor$Type16));
                            wy wyVarL15 = et5Var2.l();
                            double d7 = radians4;
                            double dSin4 = Math.sin(d7);
                            double d8 = iE4;
                            wyVarL15.d.g(tp9VarK1119, 0.5f);
                            wyVarL15.d.g(tp9VarK11111, 0.5f);
                            wyVarL15.d.g(tp9VarK1115, -0.5f);
                            wyVarL15.d.g(tp9VarK1117, -0.5f);
                            wyVarL15.b = -((float) (dSin4 * d8));
                            et5Var2.c(wyVarL15);
                            wy wyVarL16 = et5Var2.l();
                            float fCos4 = (float) (Math.cos(d7) * d8);
                            wyVarL16.d.g(tp9VarK1118, 0.5f);
                            wyVarL16.d.g(tp9VarK11110, 0.5f);
                            wyVarL16.d.g(tp9VarK1114, -0.5f);
                            wyVarL16.d.g(tp9VarK1116, -0.5f);
                            wyVarL16.b = -fCos4;
                            et5Var2.c(wyVarL16);
                        }
                        this.k = false;
                        this.l = false;
                    }
                    if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour2 || i27 != 3) {
                        tn1Var = tn1Var;
                        i16 = i13;
                    } else {
                        this.A = 1;
                        if (i33 == -1) {
                            this.B = 1.0f / f;
                        }
                        i16 = (int) (this.B * i9);
                        if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2) {
                            i18 = 4;
                        } else {
                            tn1Var = tn1Var;
                        }
                    }
                    z6 = true;
                    i18 = i27;
                    int[] iArr3 = this.t;
                    iArr3[0] = i17;
                    iArr3[1] = i18;
                    if (z6) {
                        int i311 = this.A;
                        i19 = -1;
                        if (i311 != 0) {
                        }
                        if (z6) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        constraintWidget$DimensionBehaviour4 = this.U[0];
                        constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                        if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                            i10 = 0;
                        }
                        tn1Var2 = this.Q;
                        boolean z116 = !tn1Var2.h();
                        boolean z117 = zArr3[0];
                        boolean z118 = zArr3[1];
                        if (this.o != 2) {
                            tn1Var3 = tn1Var;
                            tp9Var3 = tp9VarK;
                            tp9Var4 = tp9VarK2;
                            constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                            r19 = r12;
                            r3 = i8;
                            r4 = i7;
                            i20 = i17;
                        } else {
                            tn1Var3 = tn1Var;
                            tp9Var3 = tp9VarK;
                            tp9Var4 = tp9VarK2;
                            constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                            r19 = r12;
                            r3 = i8;
                            r4 = i7;
                            i20 = i17;
                        }
                        if (z) {
                            tp9Var5 = tp9VarK3;
                            tp9Var6 = tp9Var;
                            tp9Var7 = tp9Var2;
                            i21 = 0;
                            i22 = 8;
                            i23 = 1;
                            i24 = 1;
                        } else {
                            tp9Var5 = tp9VarK3;
                            tp9Var6 = tp9Var;
                            tp9Var7 = tp9Var2;
                            i21 = 0;
                            i22 = 8;
                            i23 = 1;
                            i24 = 1;
                        }
                        if (this.p == 2) {
                            i24 = i21;
                        }
                        if (i24 != 0) {
                            tp9Var8 = tp9Var5;
                        } else {
                            tp9Var8 = tp9Var5;
                        }
                        if (z6) {
                            i25 = this.A;
                            f2 = this.B;
                            if (i25 == 1) {
                                wy wyVarL17 = et5Var2.l();
                                wyVarL17.d.g(tp9Var6, -1.0f);
                                wyVarL17.d.g(tp9Var8, 1.0f);
                                wyVarL17.d.g(tp9Var4, f2);
                                wyVarL17.d.g(tp9Var3, -f2);
                                et5Var2.c(wyVarL17);
                            } else {
                                wy wyVarL18 = et5Var2.l();
                                wyVarL18.d.g(tp9Var4, -1.0f);
                                wyVarL18.d.g(tp9Var3, 1.0f);
                                wyVarL18.d.g(tp9Var6, f2);
                                wyVarL18.d.g(tp9Var8, -f2);
                                et5Var2.c(wyVarL18);
                            }
                        }
                        if (tn1Var2.h()) {
                            lo1 lo1Var13 = tn1Var2.f.d;
                            float radians5 = (float) Math.toRadians(this.D + 90.0f);
                            int iE5 = tn1Var2.e();
                            ConstraintAnchor$Type constraintAnchor$Type17 = ConstraintAnchor$Type.LEFT;
                            tp9 tp9VarK11112 = et5Var2.k(k(constraintAnchor$Type17));
                            ConstraintAnchor$Type constraintAnchor$Type18 = ConstraintAnchor$Type.TOP;
                            tp9 tp9VarK11113 = et5Var2.k(k(constraintAnchor$Type18));
                            ConstraintAnchor$Type constraintAnchor$Type19 = ConstraintAnchor$Type.RIGHT;
                            tp9 tp9VarK11114 = et5Var2.k(k(constraintAnchor$Type19));
                            ConstraintAnchor$Type constraintAnchor$Type110 = ConstraintAnchor$Type.BOTTOM;
                            tp9 tp9VarK11115 = et5Var2.k(k(constraintAnchor$Type110));
                            tp9 tp9VarK11116 = et5Var2.k(lo1Var13.k(constraintAnchor$Type17));
                            tp9 tp9VarK11117 = et5Var2.k(lo1Var13.k(constraintAnchor$Type18));
                            tp9 tp9VarK11118 = et5Var2.k(lo1Var13.k(constraintAnchor$Type19));
                            tp9 tp9VarK11119 = et5Var2.k(lo1Var13.k(constraintAnchor$Type110));
                            wy wyVarL19 = et5Var2.l();
                            double d9 = radians5;
                            double dSin5 = Math.sin(d9);
                            double d10 = iE5;
                            wyVarL19.d.g(tp9VarK11117, 0.5f);
                            wyVarL19.d.g(tp9VarK11119, 0.5f);
                            wyVarL19.d.g(tp9VarK11113, -0.5f);
                            wyVarL19.d.g(tp9VarK11115, -0.5f);
                            wyVarL19.b = -((float) (dSin5 * d10));
                            et5Var2.c(wyVarL19);
                            wy wyVarL110 = et5Var2.l();
                            float fCos5 = (float) (Math.cos(d9) * d10);
                            wyVarL110.d.g(tp9VarK11116, 0.5f);
                            wyVarL110.d.g(tp9VarK11118, 0.5f);
                            wyVarL110.d.g(tp9VarK11112, -0.5f);
                            wyVarL110.d.g(tp9VarK11114, -0.5f);
                            wyVarL110.b = -fCos5;
                            et5Var2.c(wyVarL110);
                        }
                        this.k = false;
                        this.l = false;
                    }
                    i19 = -1;
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    constraintWidget$DimensionBehaviour4 = this.U[0];
                    constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (z8) {
                        i10 = 0;
                    }
                    tn1Var2 = this.Q;
                    boolean z119 = !tn1Var2.h();
                    boolean z1110 = zArr3[0];
                    boolean z1111 = zArr3[1];
                    if (this.o != 2) {
                        tn1Var3 = tn1Var;
                        tp9Var3 = tp9VarK;
                        tp9Var4 = tp9VarK2;
                        constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                        r19 = r12;
                        r3 = i8;
                        r4 = i7;
                        i20 = i17;
                    } else {
                        tn1Var3 = tn1Var;
                        tp9Var3 = tp9VarK;
                        tp9Var4 = tp9VarK2;
                        constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                        r19 = r12;
                        r3 = i8;
                        r4 = i7;
                        i20 = i17;
                    }
                    if (z) {
                        tp9Var5 = tp9VarK3;
                        tp9Var6 = tp9Var;
                        tp9Var7 = tp9Var2;
                        i21 = 0;
                        i22 = 8;
                        i23 = 1;
                        i24 = 1;
                    } else {
                        tp9Var5 = tp9VarK3;
                        tp9Var6 = tp9Var;
                        tp9Var7 = tp9Var2;
                        i21 = 0;
                        i22 = 8;
                        i23 = 1;
                        i24 = 1;
                    }
                    if (this.p == 2) {
                        i24 = i21;
                    }
                    if (i24 != 0) {
                        tp9Var8 = tp9Var5;
                    } else {
                        tp9Var8 = tp9Var5;
                    }
                    if (z6) {
                        i25 = this.A;
                        f2 = this.B;
                        if (i25 == 1) {
                            wy wyVarL111 = et5Var2.l();
                            wyVarL111.d.g(tp9Var6, -1.0f);
                            wyVarL111.d.g(tp9Var8, 1.0f);
                            wyVarL111.d.g(tp9Var4, f2);
                            wyVarL111.d.g(tp9Var3, -f2);
                            et5Var2.c(wyVarL111);
                        } else {
                            wy wyVarL112 = et5Var2.l();
                            wyVarL112.d.g(tp9Var4, -1.0f);
                            wyVarL112.d.g(tp9Var3, 1.0f);
                            wyVarL112.d.g(tp9Var6, f2);
                            wyVarL112.d.g(tp9Var8, -f2);
                            et5Var2.c(wyVarL112);
                        }
                    }
                    if (tn1Var2.h()) {
                        lo1 lo1Var14 = tn1Var2.f.d;
                        float radians6 = (float) Math.toRadians(this.D + 90.0f);
                        int iE6 = tn1Var2.e();
                        ConstraintAnchor$Type constraintAnchor$Type111 = ConstraintAnchor$Type.LEFT;
                        tp9 tp9VarK111110 = et5Var2.k(k(constraintAnchor$Type111));
                        ConstraintAnchor$Type constraintAnchor$Type112 = ConstraintAnchor$Type.TOP;
                        tp9 tp9VarK111111 = et5Var2.k(k(constraintAnchor$Type112));
                        ConstraintAnchor$Type constraintAnchor$Type113 = ConstraintAnchor$Type.RIGHT;
                        tp9 tp9VarK111112 = et5Var2.k(k(constraintAnchor$Type113));
                        ConstraintAnchor$Type constraintAnchor$Type114 = ConstraintAnchor$Type.BOTTOM;
                        tp9 tp9VarK111113 = et5Var2.k(k(constraintAnchor$Type114));
                        tp9 tp9VarK111114 = et5Var2.k(lo1Var14.k(constraintAnchor$Type111));
                        tp9 tp9VarK111115 = et5Var2.k(lo1Var14.k(constraintAnchor$Type112));
                        tp9 tp9VarK111116 = et5Var2.k(lo1Var14.k(constraintAnchor$Type113));
                        tp9 tp9VarK111117 = et5Var2.k(lo1Var14.k(constraintAnchor$Type114));
                        wy wyVarL113 = et5Var2.l();
                        double d11 = radians6;
                        double dSin6 = Math.sin(d11);
                        double d12 = iE6;
                        wyVarL113.d.g(tp9VarK111115, 0.5f);
                        wyVarL113.d.g(tp9VarK111117, 0.5f);
                        wyVarL113.d.g(tp9VarK111111, -0.5f);
                        wyVarL113.d.g(tp9VarK111113, -0.5f);
                        wyVarL113.b = -((float) (dSin6 * d12));
                        et5Var2.c(wyVarL113);
                        wy wyVarL114 = et5Var2.l();
                        float fCos6 = (float) (Math.cos(d11) * d12);
                        wyVarL114.d.g(tp9VarK111114, 0.5f);
                        wyVarL114.d.g(tp9VarK111116, 0.5f);
                        wyVarL114.d.g(tp9VarK111110, -0.5f);
                        wyVarL114.d.g(tp9VarK111112, -0.5f);
                        wyVarL114.b = -fCos6;
                        et5Var2.c(wyVarL114);
                    }
                    this.k = false;
                    this.l = false;
                }
                z6 = false;
                int[] iArr4 = this.t;
                iArr4[0] = i17;
                iArr4[1] = i18;
                if (z6) {
                    int i312 = this.A;
                    i19 = -1;
                    if (i312 != 0) {
                    }
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    constraintWidget$DimensionBehaviour4 = this.U[0];
                    constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (z8) {
                        i10 = 0;
                    }
                    tn1Var2 = this.Q;
                    boolean z1112 = !tn1Var2.h();
                    boolean z1113 = zArr3[0];
                    boolean z1114 = zArr3[1];
                    if (this.o != 2) {
                        tn1Var3 = tn1Var;
                        tp9Var3 = tp9VarK;
                        tp9Var4 = tp9VarK2;
                        constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                        r19 = r12;
                        r3 = i8;
                        r4 = i7;
                        i20 = i17;
                    } else {
                        tn1Var3 = tn1Var;
                        tp9Var3 = tp9VarK;
                        tp9Var4 = tp9VarK2;
                        constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                        r19 = r12;
                        r3 = i8;
                        r4 = i7;
                        i20 = i17;
                    }
                    if (z) {
                        tp9Var5 = tp9VarK3;
                        tp9Var6 = tp9Var;
                        tp9Var7 = tp9Var2;
                        i21 = 0;
                        i22 = 8;
                        i23 = 1;
                        i24 = 1;
                    } else {
                        tp9Var5 = tp9VarK3;
                        tp9Var6 = tp9Var;
                        tp9Var7 = tp9Var2;
                        i21 = 0;
                        i22 = 8;
                        i23 = 1;
                        i24 = 1;
                    }
                    if (this.p == 2) {
                        i24 = i21;
                    }
                    if (i24 != 0) {
                        tp9Var8 = tp9Var5;
                    } else {
                        tp9Var8 = tp9Var5;
                    }
                    if (z6) {
                        i25 = this.A;
                        f2 = this.B;
                        if (i25 == 1) {
                            wy wyVarL115 = et5Var2.l();
                            wyVarL115.d.g(tp9Var6, -1.0f);
                            wyVarL115.d.g(tp9Var8, 1.0f);
                            wyVarL115.d.g(tp9Var4, f2);
                            wyVarL115.d.g(tp9Var3, -f2);
                            et5Var2.c(wyVarL115);
                        } else {
                            wy wyVarL116 = et5Var2.l();
                            wyVarL116.d.g(tp9Var4, -1.0f);
                            wyVarL116.d.g(tp9Var3, 1.0f);
                            wyVarL116.d.g(tp9Var6, f2);
                            wyVarL116.d.g(tp9Var8, -f2);
                            et5Var2.c(wyVarL116);
                        }
                    }
                    if (tn1Var2.h()) {
                        lo1 lo1Var15 = tn1Var2.f.d;
                        float radians7 = (float) Math.toRadians(this.D + 90.0f);
                        int iE7 = tn1Var2.e();
                        ConstraintAnchor$Type constraintAnchor$Type115 = ConstraintAnchor$Type.LEFT;
                        tp9 tp9VarK111118 = et5Var2.k(k(constraintAnchor$Type115));
                        ConstraintAnchor$Type constraintAnchor$Type116 = ConstraintAnchor$Type.TOP;
                        tp9 tp9VarK111119 = et5Var2.k(k(constraintAnchor$Type116));
                        ConstraintAnchor$Type constraintAnchor$Type117 = ConstraintAnchor$Type.RIGHT;
                        tp9 tp9VarK1111110 = et5Var2.k(k(constraintAnchor$Type117));
                        ConstraintAnchor$Type constraintAnchor$Type118 = ConstraintAnchor$Type.BOTTOM;
                        tp9 tp9VarK1111111 = et5Var2.k(k(constraintAnchor$Type118));
                        tp9 tp9VarK1111112 = et5Var2.k(lo1Var15.k(constraintAnchor$Type115));
                        tp9 tp9VarK1111113 = et5Var2.k(lo1Var15.k(constraintAnchor$Type116));
                        tp9 tp9VarK1111114 = et5Var2.k(lo1Var15.k(constraintAnchor$Type117));
                        tp9 tp9VarK1111115 = et5Var2.k(lo1Var15.k(constraintAnchor$Type118));
                        wy wyVarL117 = et5Var2.l();
                        double d13 = radians7;
                        double dSin7 = Math.sin(d13);
                        double d14 = iE7;
                        wyVarL117.d.g(tp9VarK1111113, 0.5f);
                        wyVarL117.d.g(tp9VarK1111115, 0.5f);
                        wyVarL117.d.g(tp9VarK111119, -0.5f);
                        wyVarL117.d.g(tp9VarK1111111, -0.5f);
                        wyVarL117.b = -((float) (dSin7 * d14));
                        et5Var2.c(wyVarL117);
                        wy wyVarL118 = et5Var2.l();
                        float fCos7 = (float) (Math.cos(d13) * d14);
                        wyVarL118.d.g(tp9VarK1111112, 0.5f);
                        wyVarL118.d.g(tp9VarK1111114, 0.5f);
                        wyVarL118.d.g(tp9VarK111118, -0.5f);
                        wyVarL118.d.g(tp9VarK1111110, -0.5f);
                        wyVarL118.b = -fCos7;
                        et5Var2.c(wyVarL118);
                    }
                    this.k = false;
                    this.l = false;
                }
                i19 = -1;
                if (z6) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                constraintWidget$DimensionBehaviour4 = this.U[0];
                constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (z8) {
                    i10 = 0;
                }
                tn1Var2 = this.Q;
                boolean z1115 = !tn1Var2.h();
                boolean z1116 = zArr3[0];
                boolean z1117 = zArr3[1];
                if (this.o != 2) {
                    tn1Var3 = tn1Var;
                    tp9Var3 = tp9VarK;
                    tp9Var4 = tp9VarK2;
                    constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                    r19 = r12;
                    r3 = i8;
                    r4 = i7;
                    i20 = i17;
                } else {
                    tn1Var3 = tn1Var;
                    tp9Var3 = tp9VarK;
                    tp9Var4 = tp9VarK2;
                    constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                    r19 = r12;
                    r3 = i8;
                    r4 = i7;
                    i20 = i17;
                }
                if (z) {
                    tp9Var5 = tp9VarK3;
                    tp9Var6 = tp9Var;
                    tp9Var7 = tp9Var2;
                    i21 = 0;
                    i22 = 8;
                    i23 = 1;
                    i24 = 1;
                } else {
                    tp9Var5 = tp9VarK3;
                    tp9Var6 = tp9Var;
                    tp9Var7 = tp9Var2;
                    i21 = 0;
                    i22 = 8;
                    i23 = 1;
                    i24 = 1;
                }
                if (this.p == 2) {
                    i24 = i21;
                }
                if (i24 != 0) {
                    tp9Var8 = tp9Var5;
                } else {
                    tp9Var8 = tp9Var5;
                }
                if (z6) {
                    i25 = this.A;
                    f2 = this.B;
                    if (i25 == 1) {
                        wy wyVarL119 = et5Var2.l();
                        wyVarL119.d.g(tp9Var6, -1.0f);
                        wyVarL119.d.g(tp9Var8, 1.0f);
                        wyVarL119.d.g(tp9Var4, f2);
                        wyVarL119.d.g(tp9Var3, -f2);
                        et5Var2.c(wyVarL119);
                    } else {
                        wy wyVarL1110 = et5Var2.l();
                        wyVarL1110.d.g(tp9Var4, -1.0f);
                        wyVarL1110.d.g(tp9Var3, 1.0f);
                        wyVarL1110.d.g(tp9Var6, f2);
                        wyVarL1110.d.g(tp9Var8, -f2);
                        et5Var2.c(wyVarL1110);
                    }
                }
                if (tn1Var2.h()) {
                    lo1 lo1Var16 = tn1Var2.f.d;
                    float radians8 = (float) Math.toRadians(this.D + 90.0f);
                    int iE8 = tn1Var2.e();
                    ConstraintAnchor$Type constraintAnchor$Type119 = ConstraintAnchor$Type.LEFT;
                    tp9 tp9VarK1111116 = et5Var2.k(k(constraintAnchor$Type119));
                    ConstraintAnchor$Type constraintAnchor$Type1110 = ConstraintAnchor$Type.TOP;
                    tp9 tp9VarK1111117 = et5Var2.k(k(constraintAnchor$Type1110));
                    ConstraintAnchor$Type constraintAnchor$Type1111 = ConstraintAnchor$Type.RIGHT;
                    tp9 tp9VarK1111118 = et5Var2.k(k(constraintAnchor$Type1111));
                    ConstraintAnchor$Type constraintAnchor$Type1112 = ConstraintAnchor$Type.BOTTOM;
                    tp9 tp9VarK1111119 = et5Var2.k(k(constraintAnchor$Type1112));
                    tp9 tp9VarK11111110 = et5Var2.k(lo1Var16.k(constraintAnchor$Type119));
                    tp9 tp9VarK11111111 = et5Var2.k(lo1Var16.k(constraintAnchor$Type1110));
                    tp9 tp9VarK11111112 = et5Var2.k(lo1Var16.k(constraintAnchor$Type1111));
                    tp9 tp9VarK11111113 = et5Var2.k(lo1Var16.k(constraintAnchor$Type1112));
                    wy wyVarL1111 = et5Var2.l();
                    double d15 = radians8;
                    double dSin8 = Math.sin(d15);
                    double d16 = iE8;
                    wyVarL1111.d.g(tp9VarK11111111, 0.5f);
                    wyVarL1111.d.g(tp9VarK11111113, 0.5f);
                    wyVarL1111.d.g(tp9VarK1111117, -0.5f);
                    wyVarL1111.d.g(tp9VarK1111119, -0.5f);
                    wyVarL1111.b = -((float) (dSin8 * d16));
                    et5Var2.c(wyVarL1111);
                    wy wyVarL1112 = et5Var2.l();
                    float fCos8 = (float) (Math.cos(d15) * d16);
                    wyVarL1112.d.g(tp9VarK11111110, 0.5f);
                    wyVarL1112.d.g(tp9VarK11111112, 0.5f);
                    wyVarL1112.d.g(tp9VarK1111116, -0.5f);
                    wyVarL1112.d.g(tp9VarK1111118, -0.5f);
                    wyVarL1112.b = -fCos8;
                    et5Var2.c(wyVarL1112);
                }
                this.k = false;
                this.l = false;
            }
            tp9Var = tp9VarK4;
            tp9Var2 = tp9VarK5;
            i16 = i13;
            i17 = i14;
            i18 = i15;
            z6 = false;
            int[] iArr5 = this.t;
            iArr5[0] = i17;
            iArr5[1] = i18;
            if (z6) {
                int i313 = this.A;
                i19 = -1;
                if (i313 != 0) {
                }
                if (z6) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                constraintWidget$DimensionBehaviour4 = this.U[0];
                constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (z8) {
                    i10 = 0;
                }
                tn1Var2 = this.Q;
                boolean z1118 = !tn1Var2.h();
                boolean z1119 = zArr3[0];
                boolean z11110 = zArr3[1];
                if (this.o != 2) {
                    tn1Var3 = tn1Var;
                    tp9Var3 = tp9VarK;
                    tp9Var4 = tp9VarK2;
                    constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                    r19 = r12;
                    r3 = i8;
                    r4 = i7;
                    i20 = i17;
                } else {
                    tn1Var3 = tn1Var;
                    tp9Var3 = tp9VarK;
                    tp9Var4 = tp9VarK2;
                    constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                    r19 = r12;
                    r3 = i8;
                    r4 = i7;
                    i20 = i17;
                }
                if (z) {
                    tp9Var5 = tp9VarK3;
                    tp9Var6 = tp9Var;
                    tp9Var7 = tp9Var2;
                    i21 = 0;
                    i22 = 8;
                    i23 = 1;
                    i24 = 1;
                } else {
                    tp9Var5 = tp9VarK3;
                    tp9Var6 = tp9Var;
                    tp9Var7 = tp9Var2;
                    i21 = 0;
                    i22 = 8;
                    i23 = 1;
                    i24 = 1;
                }
                if (this.p == 2) {
                    i24 = i21;
                }
                if (i24 != 0) {
                    tp9Var8 = tp9Var5;
                } else {
                    tp9Var8 = tp9Var5;
                }
                if (z6) {
                    i25 = this.A;
                    f2 = this.B;
                    if (i25 == 1) {
                        wy wyVarL1113 = et5Var2.l();
                        wyVarL1113.d.g(tp9Var6, -1.0f);
                        wyVarL1113.d.g(tp9Var8, 1.0f);
                        wyVarL1113.d.g(tp9Var4, f2);
                        wyVarL1113.d.g(tp9Var3, -f2);
                        et5Var2.c(wyVarL1113);
                    } else {
                        wy wyVarL1114 = et5Var2.l();
                        wyVarL1114.d.g(tp9Var4, -1.0f);
                        wyVarL1114.d.g(tp9Var3, 1.0f);
                        wyVarL1114.d.g(tp9Var6, f2);
                        wyVarL1114.d.g(tp9Var8, -f2);
                        et5Var2.c(wyVarL1114);
                    }
                }
                if (tn1Var2.h()) {
                    lo1 lo1Var17 = tn1Var2.f.d;
                    float radians9 = (float) Math.toRadians(this.D + 90.0f);
                    int iE9 = tn1Var2.e();
                    ConstraintAnchor$Type constraintAnchor$Type1113 = ConstraintAnchor$Type.LEFT;
                    tp9 tp9VarK11111114 = et5Var2.k(k(constraintAnchor$Type1113));
                    ConstraintAnchor$Type constraintAnchor$Type1114 = ConstraintAnchor$Type.TOP;
                    tp9 tp9VarK11111115 = et5Var2.k(k(constraintAnchor$Type1114));
                    ConstraintAnchor$Type constraintAnchor$Type1115 = ConstraintAnchor$Type.RIGHT;
                    tp9 tp9VarK11111116 = et5Var2.k(k(constraintAnchor$Type1115));
                    ConstraintAnchor$Type constraintAnchor$Type1116 = ConstraintAnchor$Type.BOTTOM;
                    tp9 tp9VarK11111117 = et5Var2.k(k(constraintAnchor$Type1116));
                    tp9 tp9VarK11111118 = et5Var2.k(lo1Var17.k(constraintAnchor$Type1113));
                    tp9 tp9VarK11111119 = et5Var2.k(lo1Var17.k(constraintAnchor$Type1114));
                    tp9 tp9VarK111111110 = et5Var2.k(lo1Var17.k(constraintAnchor$Type1115));
                    tp9 tp9VarK111111111 = et5Var2.k(lo1Var17.k(constraintAnchor$Type1116));
                    wy wyVarL1115 = et5Var2.l();
                    double d17 = radians9;
                    double dSin9 = Math.sin(d17);
                    double d18 = iE9;
                    wyVarL1115.d.g(tp9VarK11111119, 0.5f);
                    wyVarL1115.d.g(tp9VarK111111111, 0.5f);
                    wyVarL1115.d.g(tp9VarK11111115, -0.5f);
                    wyVarL1115.d.g(tp9VarK11111117, -0.5f);
                    wyVarL1115.b = -((float) (dSin9 * d18));
                    et5Var2.c(wyVarL1115);
                    wy wyVarL1116 = et5Var2.l();
                    float fCos9 = (float) (Math.cos(d17) * d18);
                    wyVarL1116.d.g(tp9VarK11111118, 0.5f);
                    wyVarL1116.d.g(tp9VarK111111110, 0.5f);
                    wyVarL1116.d.g(tp9VarK11111114, -0.5f);
                    wyVarL1116.d.g(tp9VarK11111116, -0.5f);
                    wyVarL1116.b = -fCos9;
                    et5Var2.c(wyVarL1116);
                }
                this.k = false;
                this.l = false;
            }
            i19 = -1;
            if (z6) {
                z7 = false;
            } else {
                z7 = false;
            }
            constraintWidget$DimensionBehaviour4 = this.U[0];
            constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                z8 = false;
            } else {
                z8 = false;
            }
            if (z8) {
                i10 = 0;
            }
            tn1Var2 = this.Q;
            boolean z11111 = !tn1Var2.h();
            boolean z11112 = zArr3[0];
            boolean z11113 = zArr3[1];
            if (this.o != 2) {
                tn1Var3 = tn1Var;
                tp9Var3 = tp9VarK;
                tp9Var4 = tp9VarK2;
                constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                r19 = r12;
                r3 = i8;
                r4 = i7;
                i20 = i17;
            } else {
                tn1Var3 = tn1Var;
                tp9Var3 = tp9VarK;
                tp9Var4 = tp9VarK2;
                constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                r19 = r12;
                r3 = i8;
                r4 = i7;
                i20 = i17;
            }
            if (z) {
                tp9Var5 = tp9VarK3;
                tp9Var6 = tp9Var;
                tp9Var7 = tp9Var2;
                i21 = 0;
                i22 = 8;
                i23 = 1;
                i24 = 1;
            } else {
                tp9Var5 = tp9VarK3;
                tp9Var6 = tp9Var;
                tp9Var7 = tp9Var2;
                i21 = 0;
                i22 = 8;
                i23 = 1;
                i24 = 1;
            }
            if (this.p == 2) {
                i24 = i21;
            }
            if (i24 != 0) {
                tp9Var8 = tp9Var5;
            } else {
                tp9Var8 = tp9Var5;
            }
            if (z6) {
                i25 = this.A;
                f2 = this.B;
                if (i25 == 1) {
                    wy wyVarL1117 = et5Var2.l();
                    wyVarL1117.d.g(tp9Var6, -1.0f);
                    wyVarL1117.d.g(tp9Var8, 1.0f);
                    wyVarL1117.d.g(tp9Var4, f2);
                    wyVarL1117.d.g(tp9Var3, -f2);
                    et5Var2.c(wyVarL1117);
                } else {
                    wy wyVarL1118 = et5Var2.l();
                    wyVarL1118.d.g(tp9Var4, -1.0f);
                    wyVarL1118.d.g(tp9Var3, 1.0f);
                    wyVarL1118.d.g(tp9Var6, f2);
                    wyVarL1118.d.g(tp9Var8, -f2);
                    et5Var2.c(wyVarL1118);
                }
            }
            if (tn1Var2.h()) {
                lo1 lo1Var18 = tn1Var2.f.d;
                float radians10 = (float) Math.toRadians(this.D + 90.0f);
                int iE10 = tn1Var2.e();
                ConstraintAnchor$Type constraintAnchor$Type1117 = ConstraintAnchor$Type.LEFT;
                tp9 tp9VarK111111112 = et5Var2.k(k(constraintAnchor$Type1117));
                ConstraintAnchor$Type constraintAnchor$Type1118 = ConstraintAnchor$Type.TOP;
                tp9 tp9VarK111111113 = et5Var2.k(k(constraintAnchor$Type1118));
                ConstraintAnchor$Type constraintAnchor$Type1119 = ConstraintAnchor$Type.RIGHT;
                tp9 tp9VarK111111114 = et5Var2.k(k(constraintAnchor$Type1119));
                ConstraintAnchor$Type constraintAnchor$Type11110 = ConstraintAnchor$Type.BOTTOM;
                tp9 tp9VarK111111115 = et5Var2.k(k(constraintAnchor$Type11110));
                tp9 tp9VarK111111116 = et5Var2.k(lo1Var18.k(constraintAnchor$Type1117));
                tp9 tp9VarK111111117 = et5Var2.k(lo1Var18.k(constraintAnchor$Type1118));
                tp9 tp9VarK111111118 = et5Var2.k(lo1Var18.k(constraintAnchor$Type1119));
                tp9 tp9VarK111111119 = et5Var2.k(lo1Var18.k(constraintAnchor$Type11110));
                wy wyVarL1119 = et5Var2.l();
                double d19 = radians10;
                double dSin10 = Math.sin(d19);
                double d110 = iE10;
                wyVarL1119.d.g(tp9VarK111111117, 0.5f);
                wyVarL1119.d.g(tp9VarK111111119, 0.5f);
                wyVarL1119.d.g(tp9VarK111111113, -0.5f);
                wyVarL1119.d.g(tp9VarK111111115, -0.5f);
                wyVarL1119.b = -((float) (dSin10 * d110));
                et5Var2.c(wyVarL1119);
                wy wyVarL11110 = et5Var2.l();
                float fCos10 = (float) (Math.cos(d19) * d110);
                wyVarL11110.d.g(tp9VarK111111116, 0.5f);
                wyVarL11110.d.g(tp9VarK111111118, 0.5f);
                wyVarL11110.d.g(tp9VarK111111112, -0.5f);
                wyVarL11110.d.g(tp9VarK111111114, -0.5f);
                wyVarL11110.b = -fCos10;
                et5Var2.c(wyVarL11110);
            }
            this.k = false;
            this.l = false;
        }
        i2 = 1;
        i3 = 0;
        i5 = i3;
        i4 = i5;
        i6 = this.i0;
        boolean[] zArr4 = this.T;
        i7 = i5;
        if (i6 != 8) {
            i8 = i4;
        } else {
            i8 = i4;
        }
        z2 = this.k;
        if (z2) {
            if (z2) {
                et5Var2.d(tp9VarK, this.a0);
                et5Var2.d(tp9VarK2, this.a0 + this.W);
                if (i8 != 0) {
                    mo1Var2 = (mo1) lo1Var2;
                    weakReference3 = mo1Var2.L0;
                    if (weakReference3 != null) {
                        mo1Var2.L0 = new WeakReference(tn1Var4);
                    } else {
                        mo1Var2.L0 = new WeakReference(tn1Var4);
                    }
                    weakReference4 = mo1Var2.N0;
                    if (weakReference4 != null) {
                        mo1Var2.N0 = new WeakReference(tn1Var5);
                    } else {
                        mo1Var2.N0 = new WeakReference(tn1Var5);
                    }
                }
            }
            if (this.l) {
                et5Var2.d(tp9VarK3, this.b0);
                et5Var2.d(tp9VarK4, this.b0 + this.X);
                hashSet = tn1Var8.a;
                if (hashSet != null) {
                    et5Var2.d(tp9VarK5, this.b0 + this.c0);
                }
                if (i7 != 0) {
                    mo1Var = (mo1) lo1Var;
                    weakReference = mo1Var.K0;
                    if (weakReference != null) {
                        mo1Var.K0 = new WeakReference(tn1Var6);
                    } else {
                        mo1Var.K0 = new WeakReference(tn1Var6);
                    }
                    weakReference2 = mo1Var.M0;
                    if (weakReference2 != null) {
                        mo1Var.M0 = new WeakReference(tn1Var7);
                    } else {
                        mo1Var.M0 = new WeakReference(tn1Var7);
                    }
                }
            }
            if (this.k) {
                ?? r14 = i3;
                this.k = r14;
                this.l = r14;
                return;
            }
        } else {
            if (z2) {
                et5Var2.d(tp9VarK, this.a0);
                et5Var2.d(tp9VarK2, this.a0 + this.W);
                if (i8 != 0) {
                    mo1Var2 = (mo1) lo1Var2;
                    weakReference3 = mo1Var2.L0;
                    if (weakReference3 != null) {
                        mo1Var2.L0 = new WeakReference(tn1Var4);
                    } else {
                        mo1Var2.L0 = new WeakReference(tn1Var4);
                    }
                    weakReference4 = mo1Var2.N0;
                    if (weakReference4 != null) {
                        mo1Var2.N0 = new WeakReference(tn1Var5);
                    } else {
                        mo1Var2.N0 = new WeakReference(tn1Var5);
                    }
                }
            }
            if (this.l) {
                et5Var2.d(tp9VarK3, this.b0);
                et5Var2.d(tp9VarK4, this.b0 + this.X);
                hashSet = tn1Var8.a;
                if (hashSet != null) {
                    et5Var2.d(tp9VarK5, this.b0 + this.c0);
                }
                if (i7 != 0) {
                    mo1Var = (mo1) lo1Var;
                    weakReference = mo1Var.K0;
                    if (weakReference != null) {
                        mo1Var.K0 = new WeakReference(tn1Var6);
                    } else {
                        mo1Var.K0 = new WeakReference(tn1Var6);
                    }
                    weakReference2 = mo1Var.M0;
                    if (weakReference2 != null) {
                        mo1Var.M0 = new WeakReference(tn1Var7);
                    } else {
                        mo1Var.M0 = new WeakReference(tn1Var7);
                    }
                }
            }
            if (this.k) {
                ?? r15 = i3;
                this.k = r15;
                this.l = r15;
                return;
            }
        }
        zArr = this.f;
        if (z) {
            tn1Var = tn1Var8;
            zArr2 = zArr;
        } else {
            tn1Var = tn1Var8;
            zArr2 = zArr;
        }
        if (this.V != null) {
            if (A(0)) {
                ((mo1) this.V).s0(this, 0);
                int i314 = i2;
                i28 = i314 == true ? 1 : 0;
                B = i314;
            } else {
                i28 = i2;
                B = B();
            }
            if (A(i28)) {
                ((mo1) this.V).s0(this, i28);
                zC = true;
            } else {
                zC = C();
            }
            if (B != 0) {
            }
            if (!zC) {
                et5Var2.f(et5Var2.k(this.V.M), tp9VarK4, 0, 1);
            }
            z3 = zC;
            r12 = B;
        } else {
            tn1Var4 = tn1Var4;
            r12 = 0;
            z3 = false;
        }
        i9 = this.W;
        i10 = this.d0;
        if (i9 >= i10) {
            i10 = i9;
        }
        i11 = this.X;
        i12 = this.e0;
        if (i11 < i12) {
            i13 = i12;
        } else {
            i13 = i11;
        }
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr5 = this.U;
        constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr5[0];
        constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
        if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2) {
            z4 = true;
        } else {
            z4 = false;
        }
        constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr5[1];
        if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
            z5 = true;
        } else {
            z5 = false;
        }
        int i315 = this.Z;
        this.A = i315;
        f = this.Y;
        this.B = f;
        i14 = this.r;
        i15 = this.s;
        if (f > 0.0f) {
            tp9Var = tp9VarK4;
            if (this.i0 != 8) {
                if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2) {
                    i17 = i14;
                } else {
                    i17 = i14;
                }
                if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour2) {
                    i27 = i15;
                } else {
                    i27 = i15;
                }
                if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2) {
                    tp9Var2 = tp9VarK5;
                    if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2) {
                        if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour2) {
                        }
                        z6 = true;
                    } else {
                        if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour2) {
                        }
                        z6 = true;
                    }
                    i18 = i27;
                    int[] iArr6 = this.t;
                    iArr6[0] = i17;
                    iArr6[1] = i18;
                    if (z6) {
                        int i316 = this.A;
                        i19 = -1;
                        if (i316 != 0) {
                        }
                        if (z6) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        constraintWidget$DimensionBehaviour4 = this.U[0];
                        constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                        if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                            i10 = 0;
                        }
                        tn1Var2 = this.Q;
                        boolean z11114 = !tn1Var2.h();
                        boolean z11115 = zArr4[0];
                        boolean z11116 = zArr4[1];
                        if (this.o != 2) {
                            tn1Var3 = tn1Var;
                            tp9Var3 = tp9VarK;
                            tp9Var4 = tp9VarK2;
                            constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                            r19 = r12;
                            r3 = i8;
                            r4 = i7;
                            i20 = i17;
                        } else {
                            tn1Var3 = tn1Var;
                            tp9Var3 = tp9VarK;
                            tp9Var4 = tp9VarK2;
                            constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                            r19 = r12;
                            r3 = i8;
                            r4 = i7;
                            i20 = i17;
                        }
                        if (z) {
                            tp9Var5 = tp9VarK3;
                            tp9Var6 = tp9Var;
                            tp9Var7 = tp9Var2;
                            i21 = 0;
                            i22 = 8;
                            i23 = 1;
                            i24 = 1;
                        } else {
                            tp9Var5 = tp9VarK3;
                            tp9Var6 = tp9Var;
                            tp9Var7 = tp9Var2;
                            i21 = 0;
                            i22 = 8;
                            i23 = 1;
                            i24 = 1;
                        }
                        if (this.p == 2) {
                            i24 = i21;
                        }
                        if (i24 != 0) {
                            tp9Var8 = tp9Var5;
                        } else {
                            tp9Var8 = tp9Var5;
                        }
                        if (z6) {
                            i25 = this.A;
                            f2 = this.B;
                            if (i25 == 1) {
                                wy wyVarL11111 = et5Var2.l();
                                wyVarL11111.d.g(tp9Var6, -1.0f);
                                wyVarL11111.d.g(tp9Var8, 1.0f);
                                wyVarL11111.d.g(tp9Var4, f2);
                                wyVarL11111.d.g(tp9Var3, -f2);
                                et5Var2.c(wyVarL11111);
                            } else {
                                wy wyVarL11112 = et5Var2.l();
                                wyVarL11112.d.g(tp9Var4, -1.0f);
                                wyVarL11112.d.g(tp9Var3, 1.0f);
                                wyVarL11112.d.g(tp9Var6, f2);
                                wyVarL11112.d.g(tp9Var8, -f2);
                                et5Var2.c(wyVarL11112);
                            }
                        }
                        if (tn1Var2.h()) {
                            lo1 lo1Var19 = tn1Var2.f.d;
                            float radians11 = (float) Math.toRadians(this.D + 90.0f);
                            int iE11 = tn1Var2.e();
                            ConstraintAnchor$Type constraintAnchor$Type11111 = ConstraintAnchor$Type.LEFT;
                            tp9 tp9VarK1111111110 = et5Var2.k(k(constraintAnchor$Type11111));
                            ConstraintAnchor$Type constraintAnchor$Type11112 = ConstraintAnchor$Type.TOP;
                            tp9 tp9VarK1111111111 = et5Var2.k(k(constraintAnchor$Type11112));
                            ConstraintAnchor$Type constraintAnchor$Type11113 = ConstraintAnchor$Type.RIGHT;
                            tp9 tp9VarK1111111112 = et5Var2.k(k(constraintAnchor$Type11113));
                            ConstraintAnchor$Type constraintAnchor$Type11114 = ConstraintAnchor$Type.BOTTOM;
                            tp9 tp9VarK1111111113 = et5Var2.k(k(constraintAnchor$Type11114));
                            tp9 tp9VarK1111111114 = et5Var2.k(lo1Var19.k(constraintAnchor$Type11111));
                            tp9 tp9VarK1111111115 = et5Var2.k(lo1Var19.k(constraintAnchor$Type11112));
                            tp9 tp9VarK1111111116 = et5Var2.k(lo1Var19.k(constraintAnchor$Type11113));
                            tp9 tp9VarK1111111117 = et5Var2.k(lo1Var19.k(constraintAnchor$Type11114));
                            wy wyVarL11113 = et5Var2.l();
                            double d111 = radians11;
                            double dSin11 = Math.sin(d111);
                            double d112 = iE11;
                            wyVarL11113.d.g(tp9VarK1111111115, 0.5f);
                            wyVarL11113.d.g(tp9VarK1111111117, 0.5f);
                            wyVarL11113.d.g(tp9VarK1111111111, -0.5f);
                            wyVarL11113.d.g(tp9VarK1111111113, -0.5f);
                            wyVarL11113.b = -((float) (dSin11 * d112));
                            et5Var2.c(wyVarL11113);
                            wy wyVarL11114 = et5Var2.l();
                            float fCos11 = (float) (Math.cos(d111) * d112);
                            wyVarL11114.d.g(tp9VarK1111111114, 0.5f);
                            wyVarL11114.d.g(tp9VarK1111111116, 0.5f);
                            wyVarL11114.d.g(tp9VarK1111111110, -0.5f);
                            wyVarL11114.d.g(tp9VarK1111111112, -0.5f);
                            wyVarL11114.b = -fCos11;
                            et5Var2.c(wyVarL11114);
                        }
                        this.k = false;
                        this.l = false;
                    }
                    i19 = -1;
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    constraintWidget$DimensionBehaviour4 = this.U[0];
                    constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (z8) {
                        i10 = 0;
                    }
                    tn1Var2 = this.Q;
                    boolean z11117 = !tn1Var2.h();
                    boolean z11118 = zArr4[0];
                    boolean z11119 = zArr4[1];
                    if (this.o != 2) {
                        tn1Var3 = tn1Var;
                        tp9Var3 = tp9VarK;
                        tp9Var4 = tp9VarK2;
                        constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                        r19 = r12;
                        r3 = i8;
                        r4 = i7;
                        i20 = i17;
                    } else {
                        tn1Var3 = tn1Var;
                        tp9Var3 = tp9VarK;
                        tp9Var4 = tp9VarK2;
                        constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                        r19 = r12;
                        r3 = i8;
                        r4 = i7;
                        i20 = i17;
                    }
                    if (z) {
                        tp9Var5 = tp9VarK3;
                        tp9Var6 = tp9Var;
                        tp9Var7 = tp9Var2;
                        i21 = 0;
                        i22 = 8;
                        i23 = 1;
                        i24 = 1;
                    } else {
                        tp9Var5 = tp9VarK3;
                        tp9Var6 = tp9Var;
                        tp9Var7 = tp9Var2;
                        i21 = 0;
                        i22 = 8;
                        i23 = 1;
                        i24 = 1;
                    }
                    if (this.p == 2) {
                        i24 = i21;
                    }
                    if (i24 != 0) {
                        tp9Var8 = tp9Var5;
                    } else {
                        tp9Var8 = tp9Var5;
                    }
                    if (z6) {
                        i25 = this.A;
                        f2 = this.B;
                        if (i25 == 1) {
                            wy wyVarL11115 = et5Var2.l();
                            wyVarL11115.d.g(tp9Var6, -1.0f);
                            wyVarL11115.d.g(tp9Var8, 1.0f);
                            wyVarL11115.d.g(tp9Var4, f2);
                            wyVarL11115.d.g(tp9Var3, -f2);
                            et5Var2.c(wyVarL11115);
                        } else {
                            wy wyVarL11116 = et5Var2.l();
                            wyVarL11116.d.g(tp9Var4, -1.0f);
                            wyVarL11116.d.g(tp9Var3, 1.0f);
                            wyVarL11116.d.g(tp9Var6, f2);
                            wyVarL11116.d.g(tp9Var8, -f2);
                            et5Var2.c(wyVarL11116);
                        }
                    }
                    if (tn1Var2.h()) {
                        lo1 lo1Var110 = tn1Var2.f.d;
                        float radians12 = (float) Math.toRadians(this.D + 90.0f);
                        int iE12 = tn1Var2.e();
                        ConstraintAnchor$Type constraintAnchor$Type11115 = ConstraintAnchor$Type.LEFT;
                        tp9 tp9VarK1111111118 = et5Var2.k(k(constraintAnchor$Type11115));
                        ConstraintAnchor$Type constraintAnchor$Type11116 = ConstraintAnchor$Type.TOP;
                        tp9 tp9VarK1111111119 = et5Var2.k(k(constraintAnchor$Type11116));
                        ConstraintAnchor$Type constraintAnchor$Type11117 = ConstraintAnchor$Type.RIGHT;
                        tp9 tp9VarK11111111110 = et5Var2.k(k(constraintAnchor$Type11117));
                        ConstraintAnchor$Type constraintAnchor$Type11118 = ConstraintAnchor$Type.BOTTOM;
                        tp9 tp9VarK11111111111 = et5Var2.k(k(constraintAnchor$Type11118));
                        tp9 tp9VarK11111111112 = et5Var2.k(lo1Var110.k(constraintAnchor$Type11115));
                        tp9 tp9VarK11111111113 = et5Var2.k(lo1Var110.k(constraintAnchor$Type11116));
                        tp9 tp9VarK11111111114 = et5Var2.k(lo1Var110.k(constraintAnchor$Type11117));
                        tp9 tp9VarK11111111115 = et5Var2.k(lo1Var110.k(constraintAnchor$Type11118));
                        wy wyVarL11117 = et5Var2.l();
                        double d113 = radians12;
                        double dSin12 = Math.sin(d113);
                        double d114 = iE12;
                        wyVarL11117.d.g(tp9VarK11111111113, 0.5f);
                        wyVarL11117.d.g(tp9VarK11111111115, 0.5f);
                        wyVarL11117.d.g(tp9VarK1111111119, -0.5f);
                        wyVarL11117.d.g(tp9VarK11111111111, -0.5f);
                        wyVarL11117.b = -((float) (dSin12 * d114));
                        et5Var2.c(wyVarL11117);
                        wy wyVarL11118 = et5Var2.l();
                        float fCos12 = (float) (Math.cos(d113) * d114);
                        wyVarL11118.d.g(tp9VarK11111111112, 0.5f);
                        wyVarL11118.d.g(tp9VarK11111111114, 0.5f);
                        wyVarL11118.d.g(tp9VarK1111111118, -0.5f);
                        wyVarL11118.d.g(tp9VarK11111111110, -0.5f);
                        wyVarL11118.b = -fCos12;
                        et5Var2.c(wyVarL11118);
                    }
                    this.k = false;
                    this.l = false;
                }
                tp9Var2 = tp9VarK5;
                if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2) {
                    if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour2) {
                    }
                    z6 = true;
                } else {
                    if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour2) {
                    }
                    z6 = true;
                }
                i18 = i27;
                int[] iArr7 = this.t;
                iArr7[0] = i17;
                iArr7[1] = i18;
                if (z6) {
                    int i317 = this.A;
                    i19 = -1;
                    if (i317 != 0) {
                    }
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    constraintWidget$DimensionBehaviour4 = this.U[0];
                    constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (z8) {
                        i10 = 0;
                    }
                    tn1Var2 = this.Q;
                    boolean z111110 = !tn1Var2.h();
                    boolean z111111 = zArr4[0];
                    boolean z111112 = zArr4[1];
                    if (this.o != 2) {
                        tn1Var3 = tn1Var;
                        tp9Var3 = tp9VarK;
                        tp9Var4 = tp9VarK2;
                        constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                        r19 = r12;
                        r3 = i8;
                        r4 = i7;
                        i20 = i17;
                    } else {
                        tn1Var3 = tn1Var;
                        tp9Var3 = tp9VarK;
                        tp9Var4 = tp9VarK2;
                        constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                        r19 = r12;
                        r3 = i8;
                        r4 = i7;
                        i20 = i17;
                    }
                    if (z) {
                        tp9Var5 = tp9VarK3;
                        tp9Var6 = tp9Var;
                        tp9Var7 = tp9Var2;
                        i21 = 0;
                        i22 = 8;
                        i23 = 1;
                        i24 = 1;
                    } else {
                        tp9Var5 = tp9VarK3;
                        tp9Var6 = tp9Var;
                        tp9Var7 = tp9Var2;
                        i21 = 0;
                        i22 = 8;
                        i23 = 1;
                        i24 = 1;
                    }
                    if (this.p == 2) {
                        i24 = i21;
                    }
                    if (i24 != 0) {
                        tp9Var8 = tp9Var5;
                    } else {
                        tp9Var8 = tp9Var5;
                    }
                    if (z6) {
                        i25 = this.A;
                        f2 = this.B;
                        if (i25 == 1) {
                            wy wyVarL11119 = et5Var2.l();
                            wyVarL11119.d.g(tp9Var6, -1.0f);
                            wyVarL11119.d.g(tp9Var8, 1.0f);
                            wyVarL11119.d.g(tp9Var4, f2);
                            wyVarL11119.d.g(tp9Var3, -f2);
                            et5Var2.c(wyVarL11119);
                        } else {
                            wy wyVarL111110 = et5Var2.l();
                            wyVarL111110.d.g(tp9Var4, -1.0f);
                            wyVarL111110.d.g(tp9Var3, 1.0f);
                            wyVarL111110.d.g(tp9Var6, f2);
                            wyVarL111110.d.g(tp9Var8, -f2);
                            et5Var2.c(wyVarL111110);
                        }
                    }
                    if (tn1Var2.h()) {
                        lo1 lo1Var111 = tn1Var2.f.d;
                        float radians13 = (float) Math.toRadians(this.D + 90.0f);
                        int iE13 = tn1Var2.e();
                        ConstraintAnchor$Type constraintAnchor$Type11119 = ConstraintAnchor$Type.LEFT;
                        tp9 tp9VarK11111111116 = et5Var2.k(k(constraintAnchor$Type11119));
                        ConstraintAnchor$Type constraintAnchor$Type111110 = ConstraintAnchor$Type.TOP;
                        tp9 tp9VarK11111111117 = et5Var2.k(k(constraintAnchor$Type111110));
                        ConstraintAnchor$Type constraintAnchor$Type111111 = ConstraintAnchor$Type.RIGHT;
                        tp9 tp9VarK11111111118 = et5Var2.k(k(constraintAnchor$Type111111));
                        ConstraintAnchor$Type constraintAnchor$Type111112 = ConstraintAnchor$Type.BOTTOM;
                        tp9 tp9VarK11111111119 = et5Var2.k(k(constraintAnchor$Type111112));
                        tp9 tp9VarK111111111110 = et5Var2.k(lo1Var111.k(constraintAnchor$Type11119));
                        tp9 tp9VarK111111111111 = et5Var2.k(lo1Var111.k(constraintAnchor$Type111110));
                        tp9 tp9VarK111111111112 = et5Var2.k(lo1Var111.k(constraintAnchor$Type111111));
                        tp9 tp9VarK111111111113 = et5Var2.k(lo1Var111.k(constraintAnchor$Type111112));
                        wy wyVarL111111 = et5Var2.l();
                        double d115 = radians13;
                        double dSin13 = Math.sin(d115);
                        double d116 = iE13;
                        wyVarL111111.d.g(tp9VarK111111111111, 0.5f);
                        wyVarL111111.d.g(tp9VarK111111111113, 0.5f);
                        wyVarL111111.d.g(tp9VarK11111111117, -0.5f);
                        wyVarL111111.d.g(tp9VarK11111111119, -0.5f);
                        wyVarL111111.b = -((float) (dSin13 * d116));
                        et5Var2.c(wyVarL111111);
                        wy wyVarL111112 = et5Var2.l();
                        float fCos13 = (float) (Math.cos(d115) * d116);
                        wyVarL111112.d.g(tp9VarK111111111110, 0.5f);
                        wyVarL111112.d.g(tp9VarK111111111112, 0.5f);
                        wyVarL111112.d.g(tp9VarK11111111116, -0.5f);
                        wyVarL111112.d.g(tp9VarK11111111118, -0.5f);
                        wyVarL111112.b = -fCos13;
                        et5Var2.c(wyVarL111112);
                    }
                    this.k = false;
                    this.l = false;
                }
                i19 = -1;
                if (z6) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                constraintWidget$DimensionBehaviour4 = this.U[0];
                constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (z8) {
                    i10 = 0;
                }
                tn1Var2 = this.Q;
                boolean z111113 = !tn1Var2.h();
                boolean z111114 = zArr4[0];
                boolean z111115 = zArr4[1];
                if (this.o != 2) {
                    tn1Var3 = tn1Var;
                    tp9Var3 = tp9VarK;
                    tp9Var4 = tp9VarK2;
                    constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                    r19 = r12;
                    r3 = i8;
                    r4 = i7;
                    i20 = i17;
                } else {
                    tn1Var3 = tn1Var;
                    tp9Var3 = tp9VarK;
                    tp9Var4 = tp9VarK2;
                    constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                    r19 = r12;
                    r3 = i8;
                    r4 = i7;
                    i20 = i17;
                }
                if (z) {
                    tp9Var5 = tp9VarK3;
                    tp9Var6 = tp9Var;
                    tp9Var7 = tp9Var2;
                    i21 = 0;
                    i22 = 8;
                    i23 = 1;
                    i24 = 1;
                } else {
                    tp9Var5 = tp9VarK3;
                    tp9Var6 = tp9Var;
                    tp9Var7 = tp9Var2;
                    i21 = 0;
                    i22 = 8;
                    i23 = 1;
                    i24 = 1;
                }
                if (this.p == 2) {
                    i24 = i21;
                }
                if (i24 != 0) {
                    tp9Var8 = tp9Var5;
                } else {
                    tp9Var8 = tp9Var5;
                }
                if (z6) {
                    i25 = this.A;
                    f2 = this.B;
                    if (i25 == 1) {
                        wy wyVarL111113 = et5Var2.l();
                        wyVarL111113.d.g(tp9Var6, -1.0f);
                        wyVarL111113.d.g(tp9Var8, 1.0f);
                        wyVarL111113.d.g(tp9Var4, f2);
                        wyVarL111113.d.g(tp9Var3, -f2);
                        et5Var2.c(wyVarL111113);
                    } else {
                        wy wyVarL111114 = et5Var2.l();
                        wyVarL111114.d.g(tp9Var4, -1.0f);
                        wyVarL111114.d.g(tp9Var3, 1.0f);
                        wyVarL111114.d.g(tp9Var6, f2);
                        wyVarL111114.d.g(tp9Var8, -f2);
                        et5Var2.c(wyVarL111114);
                    }
                }
                if (tn1Var2.h()) {
                    lo1 lo1Var112 = tn1Var2.f.d;
                    float radians14 = (float) Math.toRadians(this.D + 90.0f);
                    int iE14 = tn1Var2.e();
                    ConstraintAnchor$Type constraintAnchor$Type111113 = ConstraintAnchor$Type.LEFT;
                    tp9 tp9VarK111111111114 = et5Var2.k(k(constraintAnchor$Type111113));
                    ConstraintAnchor$Type constraintAnchor$Type111114 = ConstraintAnchor$Type.TOP;
                    tp9 tp9VarK111111111115 = et5Var2.k(k(constraintAnchor$Type111114));
                    ConstraintAnchor$Type constraintAnchor$Type111115 = ConstraintAnchor$Type.RIGHT;
                    tp9 tp9VarK111111111116 = et5Var2.k(k(constraintAnchor$Type111115));
                    ConstraintAnchor$Type constraintAnchor$Type111116 = ConstraintAnchor$Type.BOTTOM;
                    tp9 tp9VarK111111111117 = et5Var2.k(k(constraintAnchor$Type111116));
                    tp9 tp9VarK111111111118 = et5Var2.k(lo1Var112.k(constraintAnchor$Type111113));
                    tp9 tp9VarK111111111119 = et5Var2.k(lo1Var112.k(constraintAnchor$Type111114));
                    tp9 tp9VarK1111111111110 = et5Var2.k(lo1Var112.k(constraintAnchor$Type111115));
                    tp9 tp9VarK1111111111111 = et5Var2.k(lo1Var112.k(constraintAnchor$Type111116));
                    wy wyVarL111115 = et5Var2.l();
                    double d117 = radians14;
                    double dSin14 = Math.sin(d117);
                    double d118 = iE14;
                    wyVarL111115.d.g(tp9VarK111111111119, 0.5f);
                    wyVarL111115.d.g(tp9VarK1111111111111, 0.5f);
                    wyVarL111115.d.g(tp9VarK111111111115, -0.5f);
                    wyVarL111115.d.g(tp9VarK111111111117, -0.5f);
                    wyVarL111115.b = -((float) (dSin14 * d118));
                    et5Var2.c(wyVarL111115);
                    wy wyVarL111116 = et5Var2.l();
                    float fCos14 = (float) (Math.cos(d117) * d118);
                    wyVarL111116.d.g(tp9VarK111111111118, 0.5f);
                    wyVarL111116.d.g(tp9VarK1111111111110, 0.5f);
                    wyVarL111116.d.g(tp9VarK111111111114, -0.5f);
                    wyVarL111116.d.g(tp9VarK111111111116, -0.5f);
                    wyVarL111116.b = -fCos14;
                    et5Var2.c(wyVarL111116);
                }
                this.k = false;
                this.l = false;
                tn1Var = tn1Var;
                i16 = i13;
                z6 = true;
                i18 = i27;
                int[] iArr8 = this.t;
                iArr8[0] = i17;
                iArr8[1] = i18;
                if (z6) {
                    int i318 = this.A;
                    i19 = -1;
                    if (i318 != 0) {
                    }
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    constraintWidget$DimensionBehaviour4 = this.U[0];
                    constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (z8) {
                        i10 = 0;
                    }
                    tn1Var2 = this.Q;
                    boolean z111116 = !tn1Var2.h();
                    boolean z111117 = zArr4[0];
                    boolean z111118 = zArr4[1];
                    if (this.o != 2) {
                        tn1Var3 = tn1Var;
                        tp9Var3 = tp9VarK;
                        tp9Var4 = tp9VarK2;
                        constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                        r19 = r12;
                        r3 = i8;
                        r4 = i7;
                        i20 = i17;
                    } else {
                        tn1Var3 = tn1Var;
                        tp9Var3 = tp9VarK;
                        tp9Var4 = tp9VarK2;
                        constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                        r19 = r12;
                        r3 = i8;
                        r4 = i7;
                        i20 = i17;
                    }
                    if (z) {
                        tp9Var5 = tp9VarK3;
                        tp9Var6 = tp9Var;
                        tp9Var7 = tp9Var2;
                        i21 = 0;
                        i22 = 8;
                        i23 = 1;
                        i24 = 1;
                    } else {
                        tp9Var5 = tp9VarK3;
                        tp9Var6 = tp9Var;
                        tp9Var7 = tp9Var2;
                        i21 = 0;
                        i22 = 8;
                        i23 = 1;
                        i24 = 1;
                    }
                    if (this.p == 2) {
                        i24 = i21;
                    }
                    if (i24 != 0) {
                        tp9Var8 = tp9Var5;
                    } else {
                        tp9Var8 = tp9Var5;
                    }
                    if (z6) {
                        i25 = this.A;
                        f2 = this.B;
                        if (i25 == 1) {
                            wy wyVarL111117 = et5Var2.l();
                            wyVarL111117.d.g(tp9Var6, -1.0f);
                            wyVarL111117.d.g(tp9Var8, 1.0f);
                            wyVarL111117.d.g(tp9Var4, f2);
                            wyVarL111117.d.g(tp9Var3, -f2);
                            et5Var2.c(wyVarL111117);
                        } else {
                            wy wyVarL111118 = et5Var2.l();
                            wyVarL111118.d.g(tp9Var4, -1.0f);
                            wyVarL111118.d.g(tp9Var3, 1.0f);
                            wyVarL111118.d.g(tp9Var6, f2);
                            wyVarL111118.d.g(tp9Var8, -f2);
                            et5Var2.c(wyVarL111118);
                        }
                    }
                    if (tn1Var2.h()) {
                        lo1 lo1Var113 = tn1Var2.f.d;
                        float radians15 = (float) Math.toRadians(this.D + 90.0f);
                        int iE15 = tn1Var2.e();
                        ConstraintAnchor$Type constraintAnchor$Type111117 = ConstraintAnchor$Type.LEFT;
                        tp9 tp9VarK1111111111112 = et5Var2.k(k(constraintAnchor$Type111117));
                        ConstraintAnchor$Type constraintAnchor$Type111118 = ConstraintAnchor$Type.TOP;
                        tp9 tp9VarK1111111111113 = et5Var2.k(k(constraintAnchor$Type111118));
                        ConstraintAnchor$Type constraintAnchor$Type111119 = ConstraintAnchor$Type.RIGHT;
                        tp9 tp9VarK1111111111114 = et5Var2.k(k(constraintAnchor$Type111119));
                        ConstraintAnchor$Type constraintAnchor$Type1111110 = ConstraintAnchor$Type.BOTTOM;
                        tp9 tp9VarK1111111111115 = et5Var2.k(k(constraintAnchor$Type1111110));
                        tp9 tp9VarK1111111111116 = et5Var2.k(lo1Var113.k(constraintAnchor$Type111117));
                        tp9 tp9VarK1111111111117 = et5Var2.k(lo1Var113.k(constraintAnchor$Type111118));
                        tp9 tp9VarK1111111111118 = et5Var2.k(lo1Var113.k(constraintAnchor$Type111119));
                        tp9 tp9VarK1111111111119 = et5Var2.k(lo1Var113.k(constraintAnchor$Type1111110));
                        wy wyVarL111119 = et5Var2.l();
                        double d119 = radians15;
                        double dSin15 = Math.sin(d119);
                        double d1110 = iE15;
                        wyVarL111119.d.g(tp9VarK1111111111117, 0.5f);
                        wyVarL111119.d.g(tp9VarK1111111111119, 0.5f);
                        wyVarL111119.d.g(tp9VarK1111111111113, -0.5f);
                        wyVarL111119.d.g(tp9VarK1111111111115, -0.5f);
                        wyVarL111119.b = -((float) (dSin15 * d1110));
                        et5Var2.c(wyVarL111119);
                        wy wyVarL1111110 = et5Var2.l();
                        float fCos15 = (float) (Math.cos(d119) * d1110);
                        wyVarL1111110.d.g(tp9VarK1111111111116, 0.5f);
                        wyVarL1111110.d.g(tp9VarK1111111111118, 0.5f);
                        wyVarL1111110.d.g(tp9VarK1111111111112, -0.5f);
                        wyVarL1111110.d.g(tp9VarK1111111111114, -0.5f);
                        wyVarL1111110.b = -fCos15;
                        et5Var2.c(wyVarL1111110);
                    }
                    this.k = false;
                    this.l = false;
                }
                i19 = -1;
                if (z6) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                constraintWidget$DimensionBehaviour4 = this.U[0];
                constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (z8) {
                    i10 = 0;
                }
                tn1Var2 = this.Q;
                boolean z111119 = !tn1Var2.h();
                boolean z1111110 = zArr4[0];
                boolean z1111111 = zArr4[1];
                if (this.o != 2) {
                    tn1Var3 = tn1Var;
                    tp9Var3 = tp9VarK;
                    tp9Var4 = tp9VarK2;
                    constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                    r19 = r12;
                    r3 = i8;
                    r4 = i7;
                    i20 = i17;
                } else {
                    tn1Var3 = tn1Var;
                    tp9Var3 = tp9VarK;
                    tp9Var4 = tp9VarK2;
                    constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                    r19 = r12;
                    r3 = i8;
                    r4 = i7;
                    i20 = i17;
                }
                if (z) {
                    tp9Var5 = tp9VarK3;
                    tp9Var6 = tp9Var;
                    tp9Var7 = tp9Var2;
                    i21 = 0;
                    i22 = 8;
                    i23 = 1;
                    i24 = 1;
                } else {
                    tp9Var5 = tp9VarK3;
                    tp9Var6 = tp9Var;
                    tp9Var7 = tp9Var2;
                    i21 = 0;
                    i22 = 8;
                    i23 = 1;
                    i24 = 1;
                }
                if (this.p == 2) {
                    i24 = i21;
                }
                if (i24 != 0) {
                    tp9Var8 = tp9Var5;
                } else {
                    tp9Var8 = tp9Var5;
                }
                if (z6) {
                    i25 = this.A;
                    f2 = this.B;
                    if (i25 == 1) {
                        wy wyVarL1111111 = et5Var2.l();
                        wyVarL1111111.d.g(tp9Var6, -1.0f);
                        wyVarL1111111.d.g(tp9Var8, 1.0f);
                        wyVarL1111111.d.g(tp9Var4, f2);
                        wyVarL1111111.d.g(tp9Var3, -f2);
                        et5Var2.c(wyVarL1111111);
                    } else {
                        wy wyVarL1111112 = et5Var2.l();
                        wyVarL1111112.d.g(tp9Var4, -1.0f);
                        wyVarL1111112.d.g(tp9Var3, 1.0f);
                        wyVarL1111112.d.g(tp9Var6, f2);
                        wyVarL1111112.d.g(tp9Var8, -f2);
                        et5Var2.c(wyVarL1111112);
                    }
                }
                if (tn1Var2.h()) {
                    lo1 lo1Var114 = tn1Var2.f.d;
                    float radians16 = (float) Math.toRadians(this.D + 90.0f);
                    int iE16 = tn1Var2.e();
                    ConstraintAnchor$Type constraintAnchor$Type1111111 = ConstraintAnchor$Type.LEFT;
                    tp9 tp9VarK11111111111110 = et5Var2.k(k(constraintAnchor$Type1111111));
                    ConstraintAnchor$Type constraintAnchor$Type1111112 = ConstraintAnchor$Type.TOP;
                    tp9 tp9VarK11111111111111 = et5Var2.k(k(constraintAnchor$Type1111112));
                    ConstraintAnchor$Type constraintAnchor$Type1111113 = ConstraintAnchor$Type.RIGHT;
                    tp9 tp9VarK11111111111112 = et5Var2.k(k(constraintAnchor$Type1111113));
                    ConstraintAnchor$Type constraintAnchor$Type1111114 = ConstraintAnchor$Type.BOTTOM;
                    tp9 tp9VarK11111111111113 = et5Var2.k(k(constraintAnchor$Type1111114));
                    tp9 tp9VarK11111111111114 = et5Var2.k(lo1Var114.k(constraintAnchor$Type1111111));
                    tp9 tp9VarK11111111111115 = et5Var2.k(lo1Var114.k(constraintAnchor$Type1111112));
                    tp9 tp9VarK11111111111116 = et5Var2.k(lo1Var114.k(constraintAnchor$Type1111113));
                    tp9 tp9VarK11111111111117 = et5Var2.k(lo1Var114.k(constraintAnchor$Type1111114));
                    wy wyVarL1111113 = et5Var2.l();
                    double d1111 = radians16;
                    double dSin16 = Math.sin(d1111);
                    double d1112 = iE16;
                    wyVarL1111113.d.g(tp9VarK11111111111115, 0.5f);
                    wyVarL1111113.d.g(tp9VarK11111111111117, 0.5f);
                    wyVarL1111113.d.g(tp9VarK11111111111111, -0.5f);
                    wyVarL1111113.d.g(tp9VarK11111111111113, -0.5f);
                    wyVarL1111113.b = -((float) (dSin16 * d1112));
                    et5Var2.c(wyVarL1111113);
                    wy wyVarL1111114 = et5Var2.l();
                    float fCos16 = (float) (Math.cos(d1111) * d1112);
                    wyVarL1111114.d.g(tp9VarK11111111111114, 0.5f);
                    wyVarL1111114.d.g(tp9VarK11111111111116, 0.5f);
                    wyVarL1111114.d.g(tp9VarK11111111111110, -0.5f);
                    wyVarL1111114.d.g(tp9VarK11111111111112, -0.5f);
                    wyVarL1111114.b = -fCos16;
                    et5Var2.c(wyVarL1111114);
                }
                this.k = false;
                this.l = false;
            }
            z6 = false;
            int[] iArr9 = this.t;
            iArr9[0] = i17;
            iArr9[1] = i18;
            if (z6) {
                int i319 = this.A;
                i19 = -1;
                if (i319 != 0) {
                }
                if (z6) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                constraintWidget$DimensionBehaviour4 = this.U[0];
                constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (z8) {
                    i10 = 0;
                }
                tn1Var2 = this.Q;
                boolean z1111112 = !tn1Var2.h();
                boolean z1111113 = zArr4[0];
                boolean z1111114 = zArr4[1];
                if (this.o != 2) {
                    tn1Var3 = tn1Var;
                    tp9Var3 = tp9VarK;
                    tp9Var4 = tp9VarK2;
                    constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                    r19 = r12;
                    r3 = i8;
                    r4 = i7;
                    i20 = i17;
                } else {
                    tn1Var3 = tn1Var;
                    tp9Var3 = tp9VarK;
                    tp9Var4 = tp9VarK2;
                    constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                    r19 = r12;
                    r3 = i8;
                    r4 = i7;
                    i20 = i17;
                }
                if (z) {
                    tp9Var5 = tp9VarK3;
                    tp9Var6 = tp9Var;
                    tp9Var7 = tp9Var2;
                    i21 = 0;
                    i22 = 8;
                    i23 = 1;
                    i24 = 1;
                } else {
                    tp9Var5 = tp9VarK3;
                    tp9Var6 = tp9Var;
                    tp9Var7 = tp9Var2;
                    i21 = 0;
                    i22 = 8;
                    i23 = 1;
                    i24 = 1;
                }
                if (this.p == 2) {
                    i24 = i21;
                }
                if (i24 != 0) {
                    tp9Var8 = tp9Var5;
                } else {
                    tp9Var8 = tp9Var5;
                }
                if (z6) {
                    i25 = this.A;
                    f2 = this.B;
                    if (i25 == 1) {
                        wy wyVarL1111115 = et5Var2.l();
                        wyVarL1111115.d.g(tp9Var6, -1.0f);
                        wyVarL1111115.d.g(tp9Var8, 1.0f);
                        wyVarL1111115.d.g(tp9Var4, f2);
                        wyVarL1111115.d.g(tp9Var3, -f2);
                        et5Var2.c(wyVarL1111115);
                    } else {
                        wy wyVarL1111116 = et5Var2.l();
                        wyVarL1111116.d.g(tp9Var4, -1.0f);
                        wyVarL1111116.d.g(tp9Var3, 1.0f);
                        wyVarL1111116.d.g(tp9Var6, f2);
                        wyVarL1111116.d.g(tp9Var8, -f2);
                        et5Var2.c(wyVarL1111116);
                    }
                }
                if (tn1Var2.h()) {
                    lo1 lo1Var115 = tn1Var2.f.d;
                    float radians17 = (float) Math.toRadians(this.D + 90.0f);
                    int iE17 = tn1Var2.e();
                    ConstraintAnchor$Type constraintAnchor$Type1111115 = ConstraintAnchor$Type.LEFT;
                    tp9 tp9VarK11111111111118 = et5Var2.k(k(constraintAnchor$Type1111115));
                    ConstraintAnchor$Type constraintAnchor$Type1111116 = ConstraintAnchor$Type.TOP;
                    tp9 tp9VarK11111111111119 = et5Var2.k(k(constraintAnchor$Type1111116));
                    ConstraintAnchor$Type constraintAnchor$Type1111117 = ConstraintAnchor$Type.RIGHT;
                    tp9 tp9VarK111111111111110 = et5Var2.k(k(constraintAnchor$Type1111117));
                    ConstraintAnchor$Type constraintAnchor$Type1111118 = ConstraintAnchor$Type.BOTTOM;
                    tp9 tp9VarK111111111111111 = et5Var2.k(k(constraintAnchor$Type1111118));
                    tp9 tp9VarK111111111111112 = et5Var2.k(lo1Var115.k(constraintAnchor$Type1111115));
                    tp9 tp9VarK111111111111113 = et5Var2.k(lo1Var115.k(constraintAnchor$Type1111116));
                    tp9 tp9VarK111111111111114 = et5Var2.k(lo1Var115.k(constraintAnchor$Type1111117));
                    tp9 tp9VarK111111111111115 = et5Var2.k(lo1Var115.k(constraintAnchor$Type1111118));
                    wy wyVarL1111117 = et5Var2.l();
                    double d1113 = radians17;
                    double dSin17 = Math.sin(d1113);
                    double d1114 = iE17;
                    wyVarL1111117.d.g(tp9VarK111111111111113, 0.5f);
                    wyVarL1111117.d.g(tp9VarK111111111111115, 0.5f);
                    wyVarL1111117.d.g(tp9VarK11111111111119, -0.5f);
                    wyVarL1111117.d.g(tp9VarK111111111111111, -0.5f);
                    wyVarL1111117.b = -((float) (dSin17 * d1114));
                    et5Var2.c(wyVarL1111117);
                    wy wyVarL1111118 = et5Var2.l();
                    float fCos17 = (float) (Math.cos(d1113) * d1114);
                    wyVarL1111118.d.g(tp9VarK111111111111112, 0.5f);
                    wyVarL1111118.d.g(tp9VarK111111111111114, 0.5f);
                    wyVarL1111118.d.g(tp9VarK11111111111118, -0.5f);
                    wyVarL1111118.d.g(tp9VarK111111111111110, -0.5f);
                    wyVarL1111118.b = -fCos17;
                    et5Var2.c(wyVarL1111118);
                }
                this.k = false;
                this.l = false;
            }
            i19 = -1;
            if (z6) {
                z7 = false;
            } else {
                z7 = false;
            }
            constraintWidget$DimensionBehaviour4 = this.U[0];
            constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                z8 = false;
            } else {
                z8 = false;
            }
            if (z8) {
                i10 = 0;
            }
            tn1Var2 = this.Q;
            boolean z1111115 = !tn1Var2.h();
            boolean z1111116 = zArr4[0];
            boolean z1111117 = zArr4[1];
            if (this.o != 2) {
                tn1Var3 = tn1Var;
                tp9Var3 = tp9VarK;
                tp9Var4 = tp9VarK2;
                constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                r19 = r12;
                r3 = i8;
                r4 = i7;
                i20 = i17;
            } else {
                tn1Var3 = tn1Var;
                tp9Var3 = tp9VarK;
                tp9Var4 = tp9VarK2;
                constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                r19 = r12;
                r3 = i8;
                r4 = i7;
                i20 = i17;
            }
            if (z) {
                tp9Var5 = tp9VarK3;
                tp9Var6 = tp9Var;
                tp9Var7 = tp9Var2;
                i21 = 0;
                i22 = 8;
                i23 = 1;
                i24 = 1;
            } else {
                tp9Var5 = tp9VarK3;
                tp9Var6 = tp9Var;
                tp9Var7 = tp9Var2;
                i21 = 0;
                i22 = 8;
                i23 = 1;
                i24 = 1;
            }
            if (this.p == 2) {
                i24 = i21;
            }
            if (i24 != 0) {
                tp9Var8 = tp9Var5;
            } else {
                tp9Var8 = tp9Var5;
            }
            if (z6) {
                i25 = this.A;
                f2 = this.B;
                if (i25 == 1) {
                    wy wyVarL1111119 = et5Var2.l();
                    wyVarL1111119.d.g(tp9Var6, -1.0f);
                    wyVarL1111119.d.g(tp9Var8, 1.0f);
                    wyVarL1111119.d.g(tp9Var4, f2);
                    wyVarL1111119.d.g(tp9Var3, -f2);
                    et5Var2.c(wyVarL1111119);
                } else {
                    wy wyVarL11111110 = et5Var2.l();
                    wyVarL11111110.d.g(tp9Var4, -1.0f);
                    wyVarL11111110.d.g(tp9Var3, 1.0f);
                    wyVarL11111110.d.g(tp9Var6, f2);
                    wyVarL11111110.d.g(tp9Var8, -f2);
                    et5Var2.c(wyVarL11111110);
                }
            }
            if (tn1Var2.h()) {
                lo1 lo1Var116 = tn1Var2.f.d;
                float radians18 = (float) Math.toRadians(this.D + 90.0f);
                int iE18 = tn1Var2.e();
                ConstraintAnchor$Type constraintAnchor$Type1111119 = ConstraintAnchor$Type.LEFT;
                tp9 tp9VarK111111111111116 = et5Var2.k(k(constraintAnchor$Type1111119));
                ConstraintAnchor$Type constraintAnchor$Type11111110 = ConstraintAnchor$Type.TOP;
                tp9 tp9VarK111111111111117 = et5Var2.k(k(constraintAnchor$Type11111110));
                ConstraintAnchor$Type constraintAnchor$Type11111111 = ConstraintAnchor$Type.RIGHT;
                tp9 tp9VarK111111111111118 = et5Var2.k(k(constraintAnchor$Type11111111));
                ConstraintAnchor$Type constraintAnchor$Type11111112 = ConstraintAnchor$Type.BOTTOM;
                tp9 tp9VarK111111111111119 = et5Var2.k(k(constraintAnchor$Type11111112));
                tp9 tp9VarK1111111111111110 = et5Var2.k(lo1Var116.k(constraintAnchor$Type1111119));
                tp9 tp9VarK1111111111111111 = et5Var2.k(lo1Var116.k(constraintAnchor$Type11111110));
                tp9 tp9VarK1111111111111112 = et5Var2.k(lo1Var116.k(constraintAnchor$Type11111111));
                tp9 tp9VarK1111111111111113 = et5Var2.k(lo1Var116.k(constraintAnchor$Type11111112));
                wy wyVarL11111111 = et5Var2.l();
                double d1115 = radians18;
                double dSin18 = Math.sin(d1115);
                double d1116 = iE18;
                wyVarL11111111.d.g(tp9VarK1111111111111111, 0.5f);
                wyVarL11111111.d.g(tp9VarK1111111111111113, 0.5f);
                wyVarL11111111.d.g(tp9VarK111111111111117, -0.5f);
                wyVarL11111111.d.g(tp9VarK111111111111119, -0.5f);
                wyVarL11111111.b = -((float) (dSin18 * d1116));
                et5Var2.c(wyVarL11111111);
                wy wyVarL11111112 = et5Var2.l();
                float fCos18 = (float) (Math.cos(d1115) * d1116);
                wyVarL11111112.d.g(tp9VarK1111111111111110, 0.5f);
                wyVarL11111112.d.g(tp9VarK1111111111111112, 0.5f);
                wyVarL11111112.d.g(tp9VarK111111111111116, -0.5f);
                wyVarL11111112.d.g(tp9VarK111111111111118, -0.5f);
                wyVarL11111112.b = -fCos18;
                et5Var2.c(wyVarL11111112);
            }
            this.k = false;
            this.l = false;
        }
        tp9Var = tp9VarK4;
        tp9Var2 = tp9VarK5;
        i16 = i13;
        i17 = i14;
        i18 = i15;
        z6 = false;
        int[] iArr10 = this.t;
        iArr10[0] = i17;
        iArr10[1] = i18;
        if (z6) {
            int i3110 = this.A;
            i19 = -1;
            if (i3110 != 0) {
            }
            if (z6) {
                z7 = false;
            } else {
                z7 = false;
            }
            constraintWidget$DimensionBehaviour4 = this.U[0];
            constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                z8 = false;
            } else {
                z8 = false;
            }
            if (z8) {
                i10 = 0;
            }
            tn1Var2 = this.Q;
            boolean z1111118 = !tn1Var2.h();
            boolean z1111119 = zArr4[0];
            boolean z11111110 = zArr4[1];
            if (this.o != 2) {
                tn1Var3 = tn1Var;
                tp9Var3 = tp9VarK;
                tp9Var4 = tp9VarK2;
                constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                r19 = r12;
                r3 = i8;
                r4 = i7;
                i20 = i17;
            } else {
                tn1Var3 = tn1Var;
                tp9Var3 = tp9VarK;
                tp9Var4 = tp9VarK2;
                constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                r19 = r12;
                r3 = i8;
                r4 = i7;
                i20 = i17;
            }
            if (z) {
                tp9Var5 = tp9VarK3;
                tp9Var6 = tp9Var;
                tp9Var7 = tp9Var2;
                i21 = 0;
                i22 = 8;
                i23 = 1;
                i24 = 1;
            } else {
                tp9Var5 = tp9VarK3;
                tp9Var6 = tp9Var;
                tp9Var7 = tp9Var2;
                i21 = 0;
                i22 = 8;
                i23 = 1;
                i24 = 1;
            }
            if (this.p == 2) {
                i24 = i21;
            }
            if (i24 != 0) {
                tp9Var8 = tp9Var5;
            } else {
                tp9Var8 = tp9Var5;
            }
            if (z6) {
                i25 = this.A;
                f2 = this.B;
                if (i25 == 1) {
                    wy wyVarL11111113 = et5Var2.l();
                    wyVarL11111113.d.g(tp9Var6, -1.0f);
                    wyVarL11111113.d.g(tp9Var8, 1.0f);
                    wyVarL11111113.d.g(tp9Var4, f2);
                    wyVarL11111113.d.g(tp9Var3, -f2);
                    et5Var2.c(wyVarL11111113);
                } else {
                    wy wyVarL11111114 = et5Var2.l();
                    wyVarL11111114.d.g(tp9Var4, -1.0f);
                    wyVarL11111114.d.g(tp9Var3, 1.0f);
                    wyVarL11111114.d.g(tp9Var6, f2);
                    wyVarL11111114.d.g(tp9Var8, -f2);
                    et5Var2.c(wyVarL11111114);
                }
            }
            if (tn1Var2.h()) {
                lo1 lo1Var117 = tn1Var2.f.d;
                float radians19 = (float) Math.toRadians(this.D + 90.0f);
                int iE19 = tn1Var2.e();
                ConstraintAnchor$Type constraintAnchor$Type11111113 = ConstraintAnchor$Type.LEFT;
                tp9 tp9VarK1111111111111114 = et5Var2.k(k(constraintAnchor$Type11111113));
                ConstraintAnchor$Type constraintAnchor$Type11111114 = ConstraintAnchor$Type.TOP;
                tp9 tp9VarK1111111111111115 = et5Var2.k(k(constraintAnchor$Type11111114));
                ConstraintAnchor$Type constraintAnchor$Type11111115 = ConstraintAnchor$Type.RIGHT;
                tp9 tp9VarK1111111111111116 = et5Var2.k(k(constraintAnchor$Type11111115));
                ConstraintAnchor$Type constraintAnchor$Type11111116 = ConstraintAnchor$Type.BOTTOM;
                tp9 tp9VarK1111111111111117 = et5Var2.k(k(constraintAnchor$Type11111116));
                tp9 tp9VarK1111111111111118 = et5Var2.k(lo1Var117.k(constraintAnchor$Type11111113));
                tp9 tp9VarK1111111111111119 = et5Var2.k(lo1Var117.k(constraintAnchor$Type11111114));
                tp9 tp9VarK11111111111111110 = et5Var2.k(lo1Var117.k(constraintAnchor$Type11111115));
                tp9 tp9VarK11111111111111111 = et5Var2.k(lo1Var117.k(constraintAnchor$Type11111116));
                wy wyVarL11111115 = et5Var2.l();
                double d1117 = radians19;
                double dSin19 = Math.sin(d1117);
                double d1118 = iE19;
                wyVarL11111115.d.g(tp9VarK1111111111111119, 0.5f);
                wyVarL11111115.d.g(tp9VarK11111111111111111, 0.5f);
                wyVarL11111115.d.g(tp9VarK1111111111111115, -0.5f);
                wyVarL11111115.d.g(tp9VarK1111111111111117, -0.5f);
                wyVarL11111115.b = -((float) (dSin19 * d1118));
                et5Var2.c(wyVarL11111115);
                wy wyVarL11111116 = et5Var2.l();
                float fCos19 = (float) (Math.cos(d1117) * d1118);
                wyVarL11111116.d.g(tp9VarK1111111111111118, 0.5f);
                wyVarL11111116.d.g(tp9VarK11111111111111110, 0.5f);
                wyVarL11111116.d.g(tp9VarK1111111111111114, -0.5f);
                wyVarL11111116.d.g(tp9VarK1111111111111116, -0.5f);
                wyVarL11111116.b = -fCos19;
                et5Var2.c(wyVarL11111116);
            }
            this.k = false;
            this.l = false;
        }
        i19 = -1;
        if (z6) {
            z7 = false;
        } else {
            z7 = false;
        }
        constraintWidget$DimensionBehaviour4 = this.U[0];
        constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
        if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
            z8 = false;
        } else {
            z8 = false;
        }
        if (z8) {
            i10 = 0;
        }
        tn1Var2 = this.Q;
        boolean z11111111 = !tn1Var2.h();
        boolean z11111112 = zArr4[0];
        boolean z11111113 = zArr4[1];
        if (this.o != 2) {
            tn1Var3 = tn1Var;
            tp9Var3 = tp9VarK;
            tp9Var4 = tp9VarK2;
            constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
            r19 = r12;
            r3 = i8;
            r4 = i7;
            i20 = i17;
        } else {
            tn1Var3 = tn1Var;
            tp9Var3 = tp9VarK;
            tp9Var4 = tp9VarK2;
            constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
            r19 = r12;
            r3 = i8;
            r4 = i7;
            i20 = i17;
        }
        if (z) {
            tp9Var5 = tp9VarK3;
            tp9Var6 = tp9Var;
            tp9Var7 = tp9Var2;
            i21 = 0;
            i22 = 8;
            i23 = 1;
            i24 = 1;
        } else {
            tp9Var5 = tp9VarK3;
            tp9Var6 = tp9Var;
            tp9Var7 = tp9Var2;
            i21 = 0;
            i22 = 8;
            i23 = 1;
            i24 = 1;
        }
        if (this.p == 2) {
            i24 = i21;
        }
        if (i24 != 0) {
            tp9Var8 = tp9Var5;
        } else {
            tp9Var8 = tp9Var5;
        }
        if (z6) {
            i25 = this.A;
            f2 = this.B;
            if (i25 == 1) {
                wy wyVarL11111117 = et5Var2.l();
                wyVarL11111117.d.g(tp9Var6, -1.0f);
                wyVarL11111117.d.g(tp9Var8, 1.0f);
                wyVarL11111117.d.g(tp9Var4, f2);
                wyVarL11111117.d.g(tp9Var3, -f2);
                et5Var2.c(wyVarL11111117);
            } else {
                wy wyVarL11111118 = et5Var2.l();
                wyVarL11111118.d.g(tp9Var4, -1.0f);
                wyVarL11111118.d.g(tp9Var3, 1.0f);
                wyVarL11111118.d.g(tp9Var6, f2);
                wyVarL11111118.d.g(tp9Var8, -f2);
                et5Var2.c(wyVarL11111118);
            }
        }
        if (tn1Var2.h()) {
            lo1 lo1Var118 = tn1Var2.f.d;
            float radians110 = (float) Math.toRadians(this.D + 90.0f);
            int iE110 = tn1Var2.e();
            ConstraintAnchor$Type constraintAnchor$Type11111117 = ConstraintAnchor$Type.LEFT;
            tp9 tp9VarK11111111111111112 = et5Var2.k(k(constraintAnchor$Type11111117));
            ConstraintAnchor$Type constraintAnchor$Type11111118 = ConstraintAnchor$Type.TOP;
            tp9 tp9VarK11111111111111113 = et5Var2.k(k(constraintAnchor$Type11111118));
            ConstraintAnchor$Type constraintAnchor$Type11111119 = ConstraintAnchor$Type.RIGHT;
            tp9 tp9VarK11111111111111114 = et5Var2.k(k(constraintAnchor$Type11111119));
            ConstraintAnchor$Type constraintAnchor$Type111111110 = ConstraintAnchor$Type.BOTTOM;
            tp9 tp9VarK11111111111111115 = et5Var2.k(k(constraintAnchor$Type111111110));
            tp9 tp9VarK11111111111111116 = et5Var2.k(lo1Var118.k(constraintAnchor$Type11111117));
            tp9 tp9VarK11111111111111117 = et5Var2.k(lo1Var118.k(constraintAnchor$Type11111118));
            tp9 tp9VarK11111111111111118 = et5Var2.k(lo1Var118.k(constraintAnchor$Type11111119));
            tp9 tp9VarK11111111111111119 = et5Var2.k(lo1Var118.k(constraintAnchor$Type111111110));
            wy wyVarL11111119 = et5Var2.l();
            double d1119 = radians110;
            double dSin110 = Math.sin(d1119);
            double d11110 = iE110;
            wyVarL11111119.d.g(tp9VarK11111111111111117, 0.5f);
            wyVarL11111119.d.g(tp9VarK11111111111111119, 0.5f);
            wyVarL11111119.d.g(tp9VarK11111111111111113, -0.5f);
            wyVarL11111119.d.g(tp9VarK11111111111111115, -0.5f);
            wyVarL11111119.b = -((float) (dSin110 * d11110));
            et5Var2.c(wyVarL11111119);
            wy wyVarL111111110 = et5Var2.l();
            float fCos110 = (float) (Math.cos(d1119) * d11110);
            wyVarL111111110.d.g(tp9VarK11111111111111116, 0.5f);
            wyVarL111111110.d.g(tp9VarK11111111111111118, 0.5f);
            wyVarL111111110.d.g(tp9VarK11111111111111112, -0.5f);
            wyVarL111111110.d.g(tp9VarK11111111111111114, -0.5f);
            wyVarL111111110.b = -fCos110;
            et5Var2.c(wyVarL111111110);
        }
        this.k = false;
        this.l = false;
    }

    public final void b0(int i2) {
        this.C[0] = i2;
    }

    public boolean c() {
        return this.i0 != 8;
    }

    public final void c0(int i2) {
        if (i2 < 0) {
            this.e0 = 0;
        } else {
            this.e0 = i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x015d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0197  */
    /* JADX WARN: Code duplicated, block: B:106:0x019e  */
    /* JADX WARN: Code duplicated, block: B:108:0x01a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:225:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:227:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:234:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:236:0x040e  */
    /* JADX WARN: Code duplicated, block: B:245:0x042b  */
    /* JADX WARN: Code duplicated, block: B:262:0x045e  */
    /* JADX WARN: Code duplicated, block: B:264:0x0462  */
    /* JADX WARN: Code duplicated, block: B:275:0x0477  */
    /* JADX WARN: Code duplicated, block: B:280:0x0481  */
    /* JADX WARN: Code duplicated, block: B:282:0x0485  */
    /* JADX WARN: Code duplicated, block: B:283:0x0487  */
    /* JADX WARN: Code duplicated, block: B:286:0x048f  */
    /* JADX WARN: Code duplicated, block: B:294:0x04ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:295:0x04af  */
    /* JADX WARN: Code duplicated, block: B:296:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:298:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:307:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:321:0x04f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:33:0x0081  */
    /* JADX WARN: Code duplicated, block: B:340:0x0529  */
    /* JADX WARN: Code duplicated, block: B:351:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:37:0x008f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:47:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:79:0x0106  */
    /* JADX WARN: Code duplicated, block: B:82:0x0110  */
    /* JADX WARN: Code duplicated, block: B:83:0x0112 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x0115  */
    /* JADX WARN: Code duplicated, block: B:88:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0120  */
    /* JADX WARN: Code duplicated, block: B:90:0x0124 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0126  */
    /* JADX WARN: Code duplicated, block: B:92:0x012e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0136  */
    /* JADX WARN: Code duplicated, block: B:95:0x0139  */
    /* JADX WARN: Code duplicated, block: B:97:0x013f  */
    public final void d(et5 et5Var, boolean z, boolean z2, boolean z3, boolean z4, tp9 tp9Var, tp9 tp9Var2, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour, boolean z5, tn1 tn1Var, tn1 tn1Var2, int i2, int i3, int i4, int i5, float f, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i6, int i7, int i8, int i9, float f2, boolean z11) {
        int i10;
        boolean z12;
        int i11;
        int i12;
        int i13;
        int iMin;
        int i14;
        int i15;
        boolean z13;
        ConstraintAnchor$Type constraintAnchor$Type;
        ConstraintAnchor$Type constraintAnchor$Type2;
        tp9 tp9VarK;
        tp9 tp9VarK2;
        tn1 tn1Var3;
        tp9 tp9Var3;
        int i16;
        int i17;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        lo1 lo1Var;
        boolean z18;
        int iMin2;
        int i18;
        int iE;
        int i19;
        HashSet hashSet;
        boolean z19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        boolean z20;
        boolean z21;
        et5Var = et5Var;
        int i26 = i8;
        int i27 = i9;
        tp9 tp9VarK3 = et5Var.k(tn1Var);
        tp9 tp9VarK4 = et5Var.k(tn1Var2);
        tp9 tp9VarK5 = et5Var.k(tn1Var.f);
        tp9 tp9VarK6 = et5Var.k(tn1Var2.f);
        boolean zH = tn1Var.h();
        boolean zH2 = tn1Var2.h();
        boolean zH3 = this.Q.h();
        int i28 = zH2 ? (zH ? 1 : 0) + 1 : zH ? 1 : 0;
        if (zH3) {
            i28++;
        }
        int i29 = i28;
        int i30 = z6 ? 3 : i6;
        int i31 = ko1.b[constraintWidget$DimensionBehaviour.ordinal()];
        if (i31 != 1 && i31 != 2 && i31 != 3 && i31 == 4) {
            i10 = i30;
            z12 = i10 != 4;
            i11 = this.f3580h;
            if (i11 != -1 && z) {
                this.f3580h = -1;
                i3 = i11;
                z12 = false;
            }
            i12 = this.f3581i;
            if (i12 != -1 || z) {
                i12 = i3;
            } else {
                this.f3581i = -1;
                z12 = false;
            }
            i13 = i12;
            if (this.i0 == 8) {
                iMin = 0;
                z12 = false;
            } else {
                iMin = i13;
            }
            if (!z11) {
                if (zH && !zH2 && !zH3) {
                    et5Var.d(tp9VarK3, i2);
                } else if (zH && !zH2) {
                    i14 = 8;
                    et5Var.e(tp9VarK3, tp9VarK5, tn1Var.e(), 8);
                }
                i14 = 8;
            } else {
                i14 = 8;
            }
            if (!z12) {
                if (i29 == 2 && !z6 && (i10 == 1 || i10 == 0)) {
                    int iMax = Math.max(i26, iMin);
                    if (i27 > 0) {
                        iMax = Math.min(i27, iMax);
                    }
                    et5Var.e(tp9VarK4, tp9VarK3, iMax, 8);
                    z13 = z4;
                    i15 = i26;
                    z12 = false;
                } else {
                    if (i26 == -2) {
                        i26 = iMin;
                    }
                    if (i27 == -2) {
                        i27 = iMin;
                    }
                    if (iMin > 0 && i10 != 1) {
                        iMin = 0;
                    }
                    if (i26 > 0) {
                        et5Var.f(tp9VarK4, tp9VarK3, i26, 8);
                        iMin = Math.max(iMin, i26);
                    }
                    if (i27 > 0) {
                        if (z2 || i10 != 1) {
                            et5Var.g(tp9VarK4, tp9VarK3, i27, 8);
                        }
                        iMin = Math.min(iMin, i27);
                    }
                    if (i10 == 1) {
                        if (z2) {
                            et5Var.e(tp9VarK4, tp9VarK3, iMin, 8);
                        } else if (z8) {
                            et5Var.e(tp9VarK4, tp9VarK3, iMin, 5);
                            et5Var.g(tp9VarK4, tp9VarK3, iMin, 8);
                        } else {
                            et5Var.e(tp9VarK4, tp9VarK3, iMin, 5);
                            et5Var.g(tp9VarK4, tp9VarK3, iMin, 8);
                        }
                    } else if (i10 == 2) {
                        constraintAnchor$Type = tn1Var.e;
                        constraintAnchor$Type2 = ConstraintAnchor$Type.TOP;
                        if (constraintAnchor$Type != constraintAnchor$Type2 || constraintAnchor$Type == ConstraintAnchor$Type.BOTTOM) {
                            tp9VarK = et5Var.k(this.V.k(constraintAnchor$Type2));
                            tp9VarK2 = et5Var.k(this.V.k(ConstraintAnchor$Type.BOTTOM));
                        } else {
                            tp9VarK = et5Var.k(this.V.k(ConstraintAnchor$Type.LEFT));
                            tp9VarK2 = et5Var.k(this.V.k(ConstraintAnchor$Type.RIGHT));
                        }
                        wy wyVarL = et5Var.l();
                        int i32 = i26;
                        wyVarL.d.g(tp9VarK4, -1.0f);
                        wyVarL.d.g(tp9VarK3, 1.0f);
                        wyVarL.d.g(tp9VarK2, f2);
                        wyVarL.d.g(tp9VarK, -f2);
                        et5Var.c(wyVarL);
                        if (z2) {
                            z12 = false;
                        }
                        z13 = z4;
                        i15 = i32;
                    } else {
                        i15 = i26;
                        z13 = true;
                    }
                }
                if (z11 || z8) {
                    boolean z22 = z13;
                    if (i29 >= 2 && z2 && z22) {
                        et5Var.f(tp9VarK3, tp9Var, 0, 8);
                        tn1 tn1Var4 = this.N;
                        boolean z23 = z || tn1Var4.f == null;
                        if (!z && (tn1Var3 = tn1Var4.f) != null) {
                            lo1 lo1Var2 = tn1Var3.d;
                            if (lo1Var2.Y != 0.0f) {
                                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = lo1Var2.U;
                                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[0];
                                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                                if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3 && constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour3) {
                                    z23 = true;
                                } else {
                                    z23 = false;
                                }
                            } else {
                                z23 = false;
                            }
                        }
                        if (z23) {
                            et5Var.f(tp9Var2, tp9VarK4, 0, 8);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (zH || zH2 || zH3) {
                    if (zH && !zH2) {
                        z18 = z2;
                        tp9VarK4 = tp9VarK4;
                        z13 = z13;
                        i18 = (z2 && (tn1Var.f.d instanceof rc0)) ? 8 : 5;
                        tp9Var3 = tp9VarK6;
                        tn1Var2 = tn1Var2;
                    } else if (zH || !zH2) {
                        tp9Var3 = tp9VarK6;
                        if (zH && zH2) {
                            lo1 lo1Var3 = tn1Var.f.d;
                            lo1 lo1Var4 = tn1Var2.f.d;
                            z13 = z13;
                            lo1 lo1Var5 = this.V;
                            int i33 = 6;
                            if (z12) {
                                if (i10 == 0) {
                                    if (i27 != 0 || i15 != 0) {
                                        i24 = 5;
                                        i25 = 5;
                                        z20 = true;
                                        z21 = false;
                                        z15 = true;
                                    } else if (tp9VarK5.f && tp9Var3.f) {
                                        et5Var.e(tp9VarK3, tp9VarK5, tn1Var.e(), 8);
                                        et5Var.e(tp9VarK4, tp9Var3, -tn1Var2.e(), 8);
                                        return;
                                    } else {
                                        i24 = 8;
                                        i25 = 8;
                                        z20 = false;
                                        z21 = true;
                                        z15 = false;
                                    }
                                    if ((lo1Var3 instanceof rc0) || (lo1Var4 instanceof rc0)) {
                                        i16 = i24;
                                        tp9VarK5 = tp9VarK5;
                                        et5Var = et5Var;
                                        i10 = i10;
                                        tp9VarK3 = tp9VarK3;
                                        tp9VarK4 = tp9VarK4;
                                        i33 = 6;
                                        z16 = z21;
                                        tp9Var2 = tp9Var2;
                                        z14 = z20;
                                        i17 = 4;
                                    } else {
                                        i16 = i24;
                                        tp9VarK5 = tp9VarK5;
                                        et5Var = et5Var;
                                        tp9VarK3 = tp9VarK3;
                                        tp9VarK4 = tp9VarK4;
                                        i33 = 6;
                                        z16 = z21;
                                        z14 = z20;
                                        i17 = i25;
                                        i10 = i10;
                                        tp9Var2 = tp9Var2;
                                    }
                                } else {
                                    if (i10 == 2) {
                                        if ((lo1Var3 instanceof rc0) || (lo1Var4 instanceof rc0)) {
                                            i16 = 5;
                                        } else {
                                            et5Var = et5Var;
                                            i10 = i10;
                                            tp9VarK3 = tp9VarK3;
                                            tp9VarK4 = tp9VarK4;
                                            tp9VarK5 = tp9VarK5;
                                            i33 = 6;
                                            i16 = 5;
                                            i17 = 5;
                                        }
                                        z14 = true;
                                        z15 = true;
                                        z16 = false;
                                        tp9Var2 = tp9Var2;
                                    } else if (i10 == 1) {
                                        i16 = 8;
                                    } else if (i10 == 3) {
                                        i10 = i10;
                                        if (this.A == -1) {
                                            if (z9) {
                                                et5Var = et5Var;
                                                tp9Var2 = tp9Var2;
                                                tp9VarK3 = tp9VarK3;
                                                tp9VarK4 = tp9VarK4;
                                                tp9VarK5 = tp9VarK5;
                                                i33 = z2 ? 5 : 4;
                                            } else {
                                                et5Var = et5Var;
                                                tp9Var2 = tp9Var2;
                                                tp9VarK3 = tp9VarK3;
                                                tp9VarK4 = tp9VarK4;
                                                tp9VarK5 = tp9VarK5;
                                                i33 = 8;
                                            }
                                            i16 = 8;
                                        } else {
                                            if (z6) {
                                                if (i7 == 2 || i7 == 1) {
                                                    i22 = 5;
                                                    i23 = 4;
                                                } else {
                                                    i22 = 8;
                                                    i23 = 5;
                                                }
                                                i17 = i23;
                                                z14 = true;
                                                z15 = true;
                                                z16 = true;
                                            } else {
                                                if (i27 > 0) {
                                                    et5Var = et5Var;
                                                    tp9Var2 = tp9Var2;
                                                    tp9VarK3 = tp9VarK3;
                                                    tp9VarK4 = tp9VarK4;
                                                    tp9VarK5 = tp9VarK5;
                                                    i33 = 6;
                                                    i16 = 5;
                                                } else if (i27 != 0 || i15 != 0) {
                                                    et5Var = et5Var;
                                                    tp9Var2 = tp9Var2;
                                                    tp9VarK3 = tp9VarK3;
                                                    tp9VarK4 = tp9VarK4;
                                                    tp9VarK5 = tp9VarK5;
                                                    i33 = 6;
                                                    i16 = 5;
                                                    i17 = 4;
                                                } else if (z9) {
                                                    i22 = (lo1Var3 == lo1Var5 || lo1Var4 == lo1Var5) ? 5 : 4;
                                                    i17 = 4;
                                                    z14 = true;
                                                    z15 = true;
                                                    z16 = true;
                                                } else {
                                                    et5Var = et5Var;
                                                    tp9Var2 = tp9Var2;
                                                    tp9VarK3 = tp9VarK3;
                                                    tp9VarK4 = tp9VarK4;
                                                    tp9VarK5 = tp9VarK5;
                                                    i33 = 6;
                                                    i16 = 5;
                                                    i17 = 8;
                                                }
                                                z14 = true;
                                                z15 = true;
                                                z16 = true;
                                            }
                                            i16 = i22;
                                            et5Var = et5Var;
                                        }
                                        i17 = 5;
                                        z14 = true;
                                        z15 = true;
                                        z16 = true;
                                    } else {
                                        i16 = 5;
                                        i17 = 4;
                                        z14 = false;
                                        z15 = false;
                                    }
                                    i17 = 4;
                                    z14 = true;
                                    z15 = true;
                                    z16 = false;
                                    tp9Var2 = tp9Var2;
                                }
                                if (z15 || tp9VarK5 != tp9Var3 || lo1Var3 == lo1Var5) {
                                    z17 = true;
                                } else {
                                    z15 = false;
                                    z17 = false;
                                }
                                if (z14) {
                                    if (z12 && !z7 && !z9 && tp9VarK5 == tp9Var && tp9Var3 == tp9Var2) {
                                        i21 = 8;
                                        z18 = false;
                                        i20 = 8;
                                        z19 = false;
                                    } else {
                                        z18 = z2;
                                        z19 = z17;
                                        i20 = i16;
                                        i21 = i33;
                                    }
                                    tp9 tp9Var4 = tp9VarK5;
                                    lo1Var = lo1Var4;
                                    et5Var.b(tp9VarK3, tp9Var4, tn1Var.e(), f, tp9Var3, tp9VarK4, tn1Var2.e(), i21);
                                    tp9VarK5 = tp9Var4;
                                    i16 = i20;
                                    z17 = z19;
                                } else {
                                    lo1Var = lo1Var4;
                                    z18 = z2;
                                }
                                if (this.i0 != 8 && ((hashSet = tn1Var2.a) == null || hashSet.size() <= 0)) {
                                    return;
                                }
                                if (z15) {
                                    if (z18 && tp9VarK5 != tp9Var3 && !z12 && ((lo1Var3 instanceof rc0) || (lo1Var instanceof rc0))) {
                                        i16 = 6;
                                    }
                                    et5Var.f(tp9VarK3, tp9VarK5, tn1Var.e(), i16);
                                    et5Var.g(tp9VarK4, tp9Var3, -tn1Var2.e(), i16);
                                }
                                if (z18 || !z10 || (lo1Var3 instanceof rc0) || (lo1Var instanceof rc0) || lo1Var == lo1Var5) {
                                    iMin2 = i17;
                                } else {
                                    iMin2 = 6;
                                    i16 = 6;
                                    z17 = true;
                                }
                                if (z17) {
                                    if (z16 && (!z9 || z3)) {
                                        if (lo1Var3 != lo1Var5 && lo1Var != lo1Var5) {
                                            i33 = iMin2;
                                        }
                                        if ((lo1Var3 instanceof tc4) || (lo1Var instanceof tc4)) {
                                            i33 = 5;
                                        }
                                        if ((lo1Var3 instanceof rc0) || (lo1Var instanceof rc0)) {
                                            i33 = 5;
                                        }
                                        if (z9) {
                                            i19 = 5;
                                        } else {
                                            i19 = i33;
                                        }
                                        iMin2 = Math.max(i19, iMin2);
                                    }
                                    if (z18) {
                                        iMin2 = Math.min(i16, iMin2);
                                        if (z6 && !z9 && (lo1Var3 == lo1Var5 || lo1Var == lo1Var5)) {
                                            iMin2 = 4;
                                        }
                                    }
                                    et5Var.e(tp9VarK3, tp9VarK5, tn1Var.e(), iMin2);
                                    et5Var.e(tp9VarK4, tp9Var3, -tn1Var2.e(), iMin2);
                                }
                                if (z18) {
                                    if (tp9Var == tp9VarK5) {
                                        iE = tn1Var.e();
                                    } else {
                                        iE = 0;
                                    }
                                    if (tp9VarK5 != tp9Var) {
                                        et5Var.f(tp9VarK3, tp9Var, iE, 5);
                                    }
                                }
                                if (z18 || !z12 || i4 != 0 || i15 != 0) {
                                    i18 = 5;
                                } else if (z12 && i10 == 3) {
                                    et5Var.f(tp9VarK4, tp9VarK3, 0, 8);
                                    i18 = 5;
                                } else {
                                    i18 = 5;
                                    et5Var.f(tp9VarK4, tp9VarK3, 0, 5);
                                }
                            } else {
                                if (tp9VarK5.f && tp9Var3.f) {
                                    et5Var.b(tp9VarK3, tp9VarK5, tn1Var.e(), f, tp9Var3, tp9VarK4, tn1Var2.e(), 8);
                                    if (z2 && z13) {
                                        int iE2 = tn1Var2.f != null ? tn1Var2.e() : 0;
                                        if (tp9Var3 != tp9Var2) {
                                            et5Var.f(tp9Var2, tp9VarK4, iE2, 5);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                i16 = 5;
                                i17 = 4;
                                z14 = true;
                                z15 = true;
                            }
                            z16 = false;
                            if (z15) {
                                z17 = true;
                            } else {
                                z17 = true;
                            }
                            if (z14) {
                                if (z12) {
                                    z18 = z2;
                                    z19 = z17;
                                    i20 = i16;
                                    i21 = i33;
                                } else {
                                    z18 = z2;
                                    z19 = z17;
                                    i20 = i16;
                                    i21 = i33;
                                }
                                tp9 tp9Var5 = tp9VarK5;
                                lo1Var = lo1Var4;
                                et5Var.b(tp9VarK3, tp9Var5, tn1Var.e(), f, tp9Var3, tp9VarK4, tn1Var2.e(), i21);
                                tp9VarK5 = tp9Var5;
                                i16 = i20;
                                z17 = z19;
                            } else {
                                lo1Var = lo1Var4;
                                z18 = z2;
                            }
                            if (this.i0 != 8) {
                            }
                            if (z15) {
                                if (z18) {
                                    i16 = 6;
                                }
                                et5Var.f(tp9VarK3, tp9VarK5, tn1Var.e(), i16);
                                et5Var.g(tp9VarK4, tp9Var3, -tn1Var2.e(), i16);
                            }
                            if (z18) {
                                iMin2 = i17;
                            } else {
                                iMin2 = i17;
                            }
                            if (z17) {
                                if (z16) {
                                    if (lo1Var3 != lo1Var5) {
                                        i33 = iMin2;
                                    }
                                    if (lo1Var3 instanceof tc4) {
                                        i33 = 5;
                                    } else {
                                        i33 = 5;
                                    }
                                    if (lo1Var3 instanceof rc0) {
                                        i33 = 5;
                                    } else {
                                        i33 = 5;
                                    }
                                    if (z9) {
                                        i19 = 5;
                                    } else {
                                        i19 = i33;
                                    }
                                    iMin2 = Math.max(i19, iMin2);
                                }
                                if (z18) {
                                    iMin2 = Math.min(i16, iMin2);
                                    if (z6) {
                                        iMin2 = 4;
                                    }
                                }
                                et5Var.e(tp9VarK3, tp9VarK5, tn1Var.e(), iMin2);
                                et5Var.e(tp9VarK4, tp9Var3, -tn1Var2.e(), iMin2);
                            }
                            if (z18) {
                                if (tp9Var == tp9VarK5) {
                                    iE = tn1Var.e();
                                } else {
                                    iE = 0;
                                }
                                if (tp9VarK5 != tp9Var) {
                                    et5Var.f(tp9VarK3, tp9Var, iE, 5);
                                }
                            }
                            if (z18) {
                                i18 = 5;
                            } else {
                                i18 = 5;
                            }
                        }
                    } else {
                        tp9Var3 = tp9VarK6;
                        et5Var.e(tp9VarK4, tp9Var3, -tn1Var2.e(), 8);
                        if (z2) {
                            et5Var.f(tp9VarK3, tp9Var, 0, 5);
                            tn1Var2 = tn1Var2;
                            i18 = 5;
                            tp9VarK4 = tp9VarK4;
                            z13 = z13;
                        }
                        z18 = z2;
                    }
                    if (z18 || !z13) {
                        return;
                    }
                    int iE3 = tn1Var2.f != null ? tn1Var2.e() : 0;
                    if (tp9Var3 != tp9Var2) {
                        et5Var.f(tp9Var2, tp9VarK4, iE3, i18);
                        return;
                    }
                    return;
                }
                tp9Var3 = tp9VarK6;
                i18 = 5;
                z18 = z2;
                if (z18) {
                    return;
                } else {
                    return;
                }
            }
            if (z5) {
                et5Var.e(tp9VarK4, tp9VarK3, 0, 3);
                if (i4 > 0) {
                    et5Var.f(tp9VarK4, tp9VarK3, i4, i14);
                }
                if (i5 < Integer.MAX_VALUE) {
                    et5Var.g(tp9VarK4, tp9VarK3, i5, i14);
                }
            } else {
                et5Var.e(tp9VarK4, tp9VarK3, iMin, i14);
            }
            z13 = z4;
            i15 = i26;
            if (z11) {
            }
            boolean z24 = z13;
            if (i29 >= 2) {
            }
        }
        i10 = i30;
        i11 = this.f3580h;
        if (i11 != -1) {
            this.f3580h = -1;
            i3 = i11;
            z12 = false;
        }
        i12 = this.f3581i;
        if (i12 != -1) {
            i12 = i3;
        } else {
            i12 = i3;
        }
        i13 = i12;
        if (this.i0 == 8) {
            iMin = 0;
            z12 = false;
        } else {
            iMin = i13;
        }
        if (!z11) {
            i14 = 8;
        } else if (zH) {
            if (zH) {
                i14 = 8;
            } else {
                i14 = 8;
            }
        } else if (zH) {
            i14 = 8;
        } else {
            i14 = 8;
        }
        if (!z12) {
            if (i29 == 2) {
                if (i26 == -2) {
                    i26 = iMin;
                }
                if (i27 == -2) {
                    i27 = iMin;
                }
                if (iMin > 0) {
                    iMin = 0;
                }
                if (i26 > 0) {
                    et5Var.f(tp9VarK4, tp9VarK3, i26, 8);
                    iMin = Math.max(iMin, i26);
                }
                if (i27 > 0) {
                    if (z2) {
                        et5Var.g(tp9VarK4, tp9VarK3, i27, 8);
                    } else {
                        et5Var.g(tp9VarK4, tp9VarK3, i27, 8);
                    }
                    iMin = Math.min(iMin, i27);
                }
                if (i10 == 1) {
                    if (z2) {
                        et5Var.e(tp9VarK4, tp9VarK3, iMin, 8);
                    } else if (z8) {
                        et5Var.e(tp9VarK4, tp9VarK3, iMin, 5);
                        et5Var.g(tp9VarK4, tp9VarK3, iMin, 8);
                    } else {
                        et5Var.e(tp9VarK4, tp9VarK3, iMin, 5);
                        et5Var.g(tp9VarK4, tp9VarK3, iMin, 8);
                    }
                } else if (i10 == 2) {
                    constraintAnchor$Type = tn1Var.e;
                    constraintAnchor$Type2 = ConstraintAnchor$Type.TOP;
                    if (constraintAnchor$Type != constraintAnchor$Type2) {
                        tp9VarK = et5Var.k(this.V.k(constraintAnchor$Type2));
                        tp9VarK2 = et5Var.k(this.V.k(ConstraintAnchor$Type.BOTTOM));
                    } else {
                        tp9VarK = et5Var.k(this.V.k(constraintAnchor$Type2));
                        tp9VarK2 = et5Var.k(this.V.k(ConstraintAnchor$Type.BOTTOM));
                    }
                    wy wyVarL2 = et5Var.l();
                    int i34 = i26;
                    wyVarL2.d.g(tp9VarK4, -1.0f);
                    wyVarL2.d.g(tp9VarK3, 1.0f);
                    wyVarL2.d.g(tp9VarK2, f2);
                    wyVarL2.d.g(tp9VarK, -f2);
                    et5Var.c(wyVarL2);
                    if (z2) {
                        z12 = false;
                    }
                    z13 = z4;
                    i15 = i34;
                } else {
                    i15 = i26;
                    z13 = true;
                }
            } else {
                if (i26 == -2) {
                    i26 = iMin;
                }
                if (i27 == -2) {
                    i27 = iMin;
                }
                if (iMin > 0) {
                    iMin = 0;
                }
                if (i26 > 0) {
                    et5Var.f(tp9VarK4, tp9VarK3, i26, 8);
                    iMin = Math.max(iMin, i26);
                }
                if (i27 > 0) {
                    if (z2) {
                        et5Var.g(tp9VarK4, tp9VarK3, i27, 8);
                    } else {
                        et5Var.g(tp9VarK4, tp9VarK3, i27, 8);
                    }
                    iMin = Math.min(iMin, i27);
                }
                if (i10 == 1) {
                    if (z2) {
                        et5Var.e(tp9VarK4, tp9VarK3, iMin, 8);
                    } else if (z8) {
                        et5Var.e(tp9VarK4, tp9VarK3, iMin, 5);
                        et5Var.g(tp9VarK4, tp9VarK3, iMin, 8);
                    } else {
                        et5Var.e(tp9VarK4, tp9VarK3, iMin, 5);
                        et5Var.g(tp9VarK4, tp9VarK3, iMin, 8);
                    }
                } else if (i10 == 2) {
                    constraintAnchor$Type = tn1Var.e;
                    constraintAnchor$Type2 = ConstraintAnchor$Type.TOP;
                    if (constraintAnchor$Type != constraintAnchor$Type2) {
                        tp9VarK = et5Var.k(this.V.k(constraintAnchor$Type2));
                        tp9VarK2 = et5Var.k(this.V.k(ConstraintAnchor$Type.BOTTOM));
                    } else {
                        tp9VarK = et5Var.k(this.V.k(constraintAnchor$Type2));
                        tp9VarK2 = et5Var.k(this.V.k(ConstraintAnchor$Type.BOTTOM));
                    }
                    wy wyVarL3 = et5Var.l();
                    int i35 = i26;
                    wyVarL3.d.g(tp9VarK4, -1.0f);
                    wyVarL3.d.g(tp9VarK3, 1.0f);
                    wyVarL3.d.g(tp9VarK2, f2);
                    wyVarL3.d.g(tp9VarK, -f2);
                    et5Var.c(wyVarL3);
                    if (z2) {
                        z12 = false;
                    }
                    z13 = z4;
                    i15 = i35;
                } else {
                    i15 = i26;
                    z13 = true;
                }
            }
            if (z11) {
            }
            boolean z25 = z13;
            if (i29 >= 2) {
            }
        }
        if (z5) {
            et5Var.e(tp9VarK4, tp9VarK3, 0, 3);
            if (i4 > 0) {
                et5Var.f(tp9VarK4, tp9VarK3, i4, i14);
            }
            if (i5 < Integer.MAX_VALUE) {
                et5Var.g(tp9VarK4, tp9VarK3, i5, i14);
            }
        } else {
            et5Var.e(tp9VarK4, tp9VarK3, iMin, i14);
        }
        z13 = z4;
        i15 = i26;
        if (z11) {
        }
        boolean z26 = z13;
        if (i29 >= 2) {
        }
    }

    public final void d0(int i2) {
        if (i2 < 0) {
            this.d0 = 0;
        } else {
            this.d0 = i2;
        }
    }

    public final void e(tn1 tn1Var, tn1 tn1Var2, int i2) {
        if (tn1Var.d == this) {
            f(tn1Var.e, tn1Var2.d, tn1Var2.e, i2);
        }
    }

    public final void e0(int i2, int i3) {
        this.a0 = i2;
        this.b0 = i3;
    }

    public final void f(ConstraintAnchor$Type constraintAnchor$Type, lo1 lo1Var, ConstraintAnchor$Type constraintAnchor$Type2, int i2) {
        ConstraintAnchor$Type constraintAnchor$Type3;
        ConstraintAnchor$Type constraintAnchor$Type4;
        boolean z;
        ConstraintAnchor$Type constraintAnchor$Type5 = ConstraintAnchor$Type.CENTER;
        if (constraintAnchor$Type == constraintAnchor$Type5) {
            if (constraintAnchor$Type2 != constraintAnchor$Type5) {
                ConstraintAnchor$Type constraintAnchor$Type6 = ConstraintAnchor$Type.LEFT;
                if (constraintAnchor$Type2 == constraintAnchor$Type6 || constraintAnchor$Type2 == ConstraintAnchor$Type.RIGHT) {
                    f(constraintAnchor$Type6, lo1Var, constraintAnchor$Type2, 0);
                    f(ConstraintAnchor$Type.RIGHT, lo1Var, constraintAnchor$Type2, 0);
                    k(constraintAnchor$Type5).a(lo1Var.k(constraintAnchor$Type2), 0);
                    return;
                }
                ConstraintAnchor$Type constraintAnchor$Type7 = ConstraintAnchor$Type.TOP;
                if (constraintAnchor$Type2 == constraintAnchor$Type7 || constraintAnchor$Type2 == ConstraintAnchor$Type.BOTTOM) {
                    f(constraintAnchor$Type7, lo1Var, constraintAnchor$Type2, 0);
                    f(ConstraintAnchor$Type.BOTTOM, lo1Var, constraintAnchor$Type2, 0);
                    k(constraintAnchor$Type5).a(lo1Var.k(constraintAnchor$Type2), 0);
                    return;
                }
                return;
            }
            ConstraintAnchor$Type constraintAnchor$Type8 = ConstraintAnchor$Type.LEFT;
            tn1 tn1VarK = k(constraintAnchor$Type8);
            ConstraintAnchor$Type constraintAnchor$Type9 = ConstraintAnchor$Type.RIGHT;
            tn1 tn1VarK2 = k(constraintAnchor$Type9);
            ConstraintAnchor$Type constraintAnchor$Type10 = ConstraintAnchor$Type.TOP;
            tn1 tn1VarK3 = k(constraintAnchor$Type10);
            ConstraintAnchor$Type constraintAnchor$Type11 = ConstraintAnchor$Type.BOTTOM;
            tn1 tn1VarK4 = k(constraintAnchor$Type11);
            boolean z2 = true;
            if ((tn1VarK == null || !tn1VarK.h()) && (tn1VarK2 == null || !tn1VarK2.h())) {
                f(constraintAnchor$Type8, lo1Var, constraintAnchor$Type8, 0);
                f(constraintAnchor$Type9, lo1Var, constraintAnchor$Type9, 0);
                z = true;
            } else {
                z = false;
            }
            if ((tn1VarK3 == null || !tn1VarK3.h()) && (tn1VarK4 == null || !tn1VarK4.h())) {
                f(constraintAnchor$Type10, lo1Var, constraintAnchor$Type10, 0);
                f(constraintAnchor$Type11, lo1Var, constraintAnchor$Type11, 0);
            } else {
                z2 = false;
            }
            if (z && z2) {
                k(constraintAnchor$Type5).a(lo1Var.k(constraintAnchor$Type5), 0);
                return;
            }
            if (z) {
                ConstraintAnchor$Type constraintAnchor$Type12 = ConstraintAnchor$Type.CENTER_X;
                k(constraintAnchor$Type12).a(lo1Var.k(constraintAnchor$Type12), 0);
                return;
            } else {
                if (z2) {
                    ConstraintAnchor$Type constraintAnchor$Type13 = ConstraintAnchor$Type.CENTER_Y;
                    k(constraintAnchor$Type13).a(lo1Var.k(constraintAnchor$Type13), 0);
                    return;
                }
                return;
            }
        }
        ConstraintAnchor$Type constraintAnchor$Type14 = ConstraintAnchor$Type.CENTER_X;
        if (constraintAnchor$Type == constraintAnchor$Type14 && (constraintAnchor$Type2 == (constraintAnchor$Type4 = ConstraintAnchor$Type.LEFT) || constraintAnchor$Type2 == ConstraintAnchor$Type.RIGHT)) {
            tn1 tn1VarK5 = k(constraintAnchor$Type4);
            tn1 tn1VarK6 = lo1Var.k(constraintAnchor$Type2);
            tn1 tn1VarK7 = k(ConstraintAnchor$Type.RIGHT);
            tn1VarK5.a(tn1VarK6, 0);
            tn1VarK7.a(tn1VarK6, 0);
            k(constraintAnchor$Type14).a(tn1VarK6, 0);
            return;
        }
        ConstraintAnchor$Type constraintAnchor$Type15 = ConstraintAnchor$Type.CENTER_Y;
        if (constraintAnchor$Type == constraintAnchor$Type15 && (constraintAnchor$Type2 == (constraintAnchor$Type3 = ConstraintAnchor$Type.TOP) || constraintAnchor$Type2 == ConstraintAnchor$Type.BOTTOM)) {
            tn1 tn1VarK8 = lo1Var.k(constraintAnchor$Type2);
            k(constraintAnchor$Type3).a(tn1VarK8, 0);
            k(ConstraintAnchor$Type.BOTTOM).a(tn1VarK8, 0);
            k(constraintAnchor$Type15).a(tn1VarK8, 0);
            return;
        }
        if (constraintAnchor$Type == constraintAnchor$Type14 && constraintAnchor$Type2 == constraintAnchor$Type14) {
            ConstraintAnchor$Type constraintAnchor$Type16 = ConstraintAnchor$Type.LEFT;
            k(constraintAnchor$Type16).a(lo1Var.k(constraintAnchor$Type16), 0);
            ConstraintAnchor$Type constraintAnchor$Type17 = ConstraintAnchor$Type.RIGHT;
            k(constraintAnchor$Type17).a(lo1Var.k(constraintAnchor$Type17), 0);
            k(constraintAnchor$Type14).a(lo1Var.k(constraintAnchor$Type2), 0);
            return;
        }
        if (constraintAnchor$Type == constraintAnchor$Type15 && constraintAnchor$Type2 == constraintAnchor$Type15) {
            ConstraintAnchor$Type constraintAnchor$Type18 = ConstraintAnchor$Type.TOP;
            k(constraintAnchor$Type18).a(lo1Var.k(constraintAnchor$Type18), 0);
            ConstraintAnchor$Type constraintAnchor$Type19 = ConstraintAnchor$Type.BOTTOM;
            k(constraintAnchor$Type19).a(lo1Var.k(constraintAnchor$Type19), 0);
            k(constraintAnchor$Type15).a(lo1Var.k(constraintAnchor$Type2), 0);
            return;
        }
        tn1 tn1VarK9 = k(constraintAnchor$Type);
        tn1 tn1VarK10 = lo1Var.k(constraintAnchor$Type2);
        if (tn1VarK9.i(tn1VarK10)) {
            ConstraintAnchor$Type constraintAnchor$Type20 = ConstraintAnchor$Type.BASELINE;
            if (constraintAnchor$Type == constraintAnchor$Type20) {
                tn1 tn1VarK11 = k(ConstraintAnchor$Type.TOP);
                tn1 tn1VarK12 = k(ConstraintAnchor$Type.BOTTOM);
                if (tn1VarK11 != null) {
                    tn1VarK11.j();
                }
                if (tn1VarK12 != null) {
                    tn1VarK12.j();
                }
            } else if (constraintAnchor$Type == ConstraintAnchor$Type.TOP || constraintAnchor$Type == ConstraintAnchor$Type.BOTTOM) {
                tn1 tn1VarK13 = k(constraintAnchor$Type20);
                if (tn1VarK13 != null) {
                    tn1VarK13.j();
                }
                tn1 tn1VarK14 = k(constraintAnchor$Type5);
                if (tn1VarK14.f != tn1VarK10) {
                    tn1VarK14.j();
                }
                tn1 tn1VarF = k(constraintAnchor$Type).f();
                tn1 tn1VarK15 = k(constraintAnchor$Type15);
                if (tn1VarK15.h()) {
                    tn1VarF.j();
                    tn1VarK15.j();
                }
            } else if (constraintAnchor$Type == ConstraintAnchor$Type.LEFT || constraintAnchor$Type == ConstraintAnchor$Type.RIGHT) {
                tn1 tn1VarK16 = k(constraintAnchor$Type5);
                if (tn1VarK16.f != tn1VarK10) {
                    tn1VarK16.j();
                }
                tn1 tn1VarF2 = k(constraintAnchor$Type).f();
                tn1 tn1VarK17 = k(constraintAnchor$Type14);
                if (tn1VarK17.h()) {
                    tn1VarF2.j();
                    tn1VarK17.j();
                }
            }
            tn1VarK9.a(tn1VarK10, i2);
        }
    }

    public final void f0(float f) {
        this.g0 = f;
    }

    public final void g(lo1 lo1Var, float f, int i2) {
        ConstraintAnchor$Type constraintAnchor$Type = ConstraintAnchor$Type.CENTER;
        z(constraintAnchor$Type, lo1Var, constraintAnchor$Type, i2, 0);
        this.D = f;
    }

    public final void g0(int i2) {
        this.m0 = i2;
    }

    public void h(lo1 lo1Var, HashMap map) {
        this.o = lo1Var.o;
        this.p = lo1Var.p;
        this.r = lo1Var.r;
        this.s = lo1Var.s;
        int[] iArr = lo1Var.t;
        int i2 = iArr[0];
        int[] iArr2 = this.t;
        iArr2[0] = i2;
        iArr2[1] = iArr[1];
        this.u = lo1Var.u;
        this.v = lo1Var.v;
        this.x = lo1Var.x;
        this.y = lo1Var.y;
        this.z = lo1Var.z;
        this.A = lo1Var.A;
        this.B = lo1Var.B;
        int[] iArr3 = lo1Var.C;
        this.C = Arrays.copyOf(iArr3, iArr3.length);
        this.D = lo1Var.D;
        this.E = lo1Var.E;
        this.F = lo1Var.F;
        this.J.j();
        this.K.j();
        this.L.j();
        this.M.j();
        this.N.j();
        this.O.j();
        this.P.j();
        this.Q.j();
        this.U = (ConstraintWidget$DimensionBehaviour[]) Arrays.copyOf(this.U, 2);
        this.V = this.V == null ? null : (lo1) map.get(lo1Var.V);
        this.W = lo1Var.W;
        this.X = lo1Var.X;
        this.Y = lo1Var.Y;
        this.Z = lo1Var.Z;
        this.a0 = lo1Var.a0;
        this.b0 = lo1Var.b0;
        this.c0 = lo1Var.c0;
        this.d0 = lo1Var.d0;
        this.e0 = lo1Var.e0;
        this.f0 = lo1Var.f0;
        this.g0 = lo1Var.g0;
        this.h0 = lo1Var.h0;
        this.i0 = lo1Var.i0;
        this.j0 = lo1Var.j0;
        this.k0 = lo1Var.k0;
        this.l0 = lo1Var.l0;
        this.m0 = lo1Var.m0;
        float[] fArr = lo1Var.n0;
        float f = fArr[0];
        float[] fArr2 = this.n0;
        fArr2[0] = f;
        fArr2[1] = fArr[1];
        lo1[] lo1VarArr = lo1Var.o0;
        lo1 lo1Var2 = lo1VarArr[0];
        lo1[] lo1VarArr2 = this.o0;
        lo1VarArr2[0] = lo1Var2;
        lo1VarArr2[1] = lo1VarArr[1];
        lo1[] lo1VarArr3 = lo1Var.p0;
        lo1 lo1Var3 = lo1VarArr3[0];
        lo1[] lo1VarArr4 = this.p0;
        lo1VarArr4[0] = lo1Var3;
        lo1VarArr4[1] = lo1VarArr3[1];
        lo1 lo1Var4 = lo1Var.q0;
        this.q0 = lo1Var4 == null ? null : (lo1) map.get(lo1Var4);
        lo1 lo1Var5 = lo1Var.r0;
        this.r0 = lo1Var5 != null ? (lo1) map.get(lo1Var5) : null;
    }

    public final void h0(ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour) {
        this.U[1] = constraintWidget$DimensionBehaviour;
    }

    public final void i(et5 et5Var) {
        et5Var.k(this.J);
        et5Var.k(this.K);
        et5Var.k(this.L);
        et5Var.k(this.M);
        if (this.c0 > 0) {
            et5Var.k(this.N);
        }
    }

    public final void i0(int i2, float f, int i3, int i4) {
        this.s = i2;
        this.x = i3;
        if (i4 == Integer.MAX_VALUE) {
            i4 = 0;
        }
        this.y = i4;
        this.z = f;
        if (f <= 0.0f || f >= 1.0f || i2 != 0) {
            return;
        }
        this.s = 2;
    }

    public final void j() {
        if (this.d == null) {
            this.d = new e(this);
        }
        if (this.e == null) {
            this.e = new g(this);
        }
    }

    public final void j0(float f) {
        this.n0[1] = f;
    }

    public tn1 k(ConstraintAnchor$Type constraintAnchor$Type) {
        switch (ko1.a[constraintAnchor$Type.ordinal()]) {
            case 1:
                return this.J;
            case 2:
                return this.K;
            case 3:
                return this.L;
            case 4:
                return this.M;
            case 5:
                return this.N;
            case 6:
                return this.Q;
            case 7:
                return this.O;
            case 8:
                return this.P;
            default:
                zg0.o(constraintAnchor$Type.name());
            case 9:
                return null;
        }
    }

    public final void k0(int i2) {
        this.i0 = i2;
    }

    public final Object l() {
        return this.h0;
    }

    public final void l0(int i2) {
        this.W = i2;
        int i3 = this.d0;
        if (i2 < i3) {
            this.W = i3;
        }
    }

    public final String m() {
        return this.k0;
    }

    public final void m0(int i2) {
        if (i2 < 0 || i2 > 3) {
            return;
        }
        this.q = i2;
    }

    public final ConstraintWidget$DimensionBehaviour n(int i2) {
        if (i2 == 0) {
            return this.U[0];
        }
        if (i2 == 1) {
            return this.U[1];
        }
        return null;
    }

    public final void n0() {
        this.a0 = 0;
    }

    public final int o() {
        if (this.i0 == 8) {
            return 0;
        }
        return this.X;
    }

    public final void o0() {
        this.b0 = 0;
    }

    public final lo1 p(int i2) {
        tn1 tn1Var;
        tn1 tn1Var2;
        if (i2 != 0) {
            if (i2 == 1 && (tn1Var2 = (tn1Var = this.M).f) != null && tn1Var2.f == tn1Var) {
                return tn1Var2.d;
            }
            return null;
        }
        tn1 tn1Var3 = this.L;
        tn1 tn1Var4 = tn1Var3.f;
        if (tn1Var4 == null || tn1Var4.f != tn1Var3) {
            return null;
        }
        return tn1Var4.d;
    }

    public void p0(boolean z, boolean z2) {
        int i2;
        int i3;
        e eVar = this.d;
        boolean z3 = z & eVar.g;
        g gVar = this.e;
        boolean z4 = z2 & gVar.g;
        int i4 = eVar.f176h.g;
        int i5 = gVar.f176h.g;
        int i6 = eVar.f177i.g;
        int i7 = gVar.f177i.g;
        int i8 = i7 - i5;
        if (i6 - i4 < 0 || i8 < 0 || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE || i7 == Integer.MIN_VALUE || i7 == Integer.MAX_VALUE) {
            i6 = 0;
            i7 = 0;
            i4 = 0;
            i5 = 0;
        }
        int i9 = i6 - i4;
        int i10 = i7 - i5;
        if (z3) {
            this.a0 = i4;
        }
        if (z4) {
            this.b0 = i5;
        }
        if (this.i0 == 8) {
            this.W = 0;
            this.X = 0;
            return;
        }
        if (z3) {
            if (this.U[0] == ConstraintWidget$DimensionBehaviour.FIXED && i9 < (i3 = this.W)) {
                i9 = i3;
            }
            this.W = i9;
            int i11 = this.d0;
            if (i9 < i11) {
                this.W = i11;
            }
        }
        if (z4) {
            if (this.U[1] == ConstraintWidget$DimensionBehaviour.FIXED && i10 < (i2 = this.X)) {
                i10 = i2;
            }
            this.X = i10;
            int i12 = this.e0;
            if (i10 < i12) {
                this.X = i12;
            }
        }
    }

    public final lo1 q(int i2) {
        tn1 tn1Var;
        tn1 tn1Var2;
        if (i2 != 0) {
            if (i2 == 1 && (tn1Var2 = (tn1Var = this.K).f) != null && tn1Var2.f == tn1Var) {
                return tn1Var2.d;
            }
            return null;
        }
        tn1 tn1Var3 = this.J;
        tn1 tn1Var4 = tn1Var3.f;
        if (tn1Var4 == null || tn1Var4.f != tn1Var3) {
            return null;
        }
        return tn1Var4.d;
    }

    public void q0(et5 et5Var, boolean z) {
        int i2;
        int i3;
        g gVar;
        e eVar;
        et5Var.getClass();
        int iN = et5.n(this.J);
        int iN2 = et5.n(this.K);
        int iN3 = et5.n(this.L);
        int iN4 = et5.n(this.M);
        if (z && (eVar = this.d) != null) {
            a aVar = eVar.f176h;
            if (aVar.j) {
                a aVar2 = eVar.f177i;
                if (aVar2.j) {
                    iN = aVar.g;
                    iN3 = aVar2.g;
                }
            }
        }
        if (z && (gVar = this.e) != null) {
            a aVar3 = gVar.f176h;
            if (aVar3.j) {
                a aVar4 = gVar.f177i;
                if (aVar4.j) {
                    iN2 = aVar3.g;
                    iN4 = aVar4.g;
                }
            }
        }
        int i4 = iN4 - iN2;
        if (iN3 - iN < 0 || i4 < 0 || iN == Integer.MIN_VALUE || iN == Integer.MAX_VALUE || iN2 == Integer.MIN_VALUE || iN2 == Integer.MAX_VALUE || iN3 == Integer.MIN_VALUE || iN3 == Integer.MAX_VALUE || iN4 == Integer.MIN_VALUE || iN4 == Integer.MAX_VALUE) {
            iN = 0;
            iN2 = 0;
            iN3 = 0;
            iN4 = 0;
        }
        int i5 = iN3 - iN;
        int i6 = iN4 - iN2;
        this.a0 = iN;
        this.b0 = iN2;
        if (this.i0 == 8) {
            this.W = 0;
            this.X = 0;
            return;
        }
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = this.U;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.FIXED;
        if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2 && i5 < (i3 = this.W)) {
            i5 = i3;
        }
        if (constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour2 && i6 < (i2 = this.X)) {
            i6 = i2;
        }
        this.W = i5;
        this.X = i6;
        int i7 = this.e0;
        if (i6 < i7) {
            this.X = i7;
        }
        int i8 = this.d0;
        if (i5 < i8) {
            this.W = i8;
        }
        int i9 = this.v;
        if (i9 > 0 && constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            this.W = Math.min(this.W, i9);
        }
        int i10 = this.y;
        if (i10 > 0 && this.U[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            this.X = Math.min(this.X, i10);
        }
        int i11 = this.W;
        if (i5 != i11) {
            this.f3580h = i11;
        }
        int i12 = this.X;
        if (i6 != i12) {
            this.f3581i = i12;
        }
    }

    public void r(StringBuilder sb) {
        sb.append("  " + this.j + ":{\n");
        StringBuilder sb2 = new StringBuilder("    actualWidth:");
        sb2.append(this.W);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("    actualHeight:" + this.X);
        sb.append("\n");
        sb.append("    actualLeft:" + this.a0);
        sb.append("\n");
        sb.append("    actualTop:" + this.b0);
        sb.append("\n");
        t(sb, TtmlNode.LEFT, this.J);
        t(sb, "top", this.K);
        t(sb, TtmlNode.RIGHT, this.L);
        t(sb, "bottom", this.M);
        t(sb, "baseline", this.N);
        t(sb, "centerX", this.O);
        t(sb, "centerY", this.P);
        int i2 = this.W;
        int i3 = this.d0;
        int i4 = this.C[0];
        int i5 = this.u;
        int i6 = this.r;
        float f = this.w;
        float[] fArr = this.n0;
        float f2 = fArr[0];
        s(sb, "    width", i2, i3, i4, i5, i6, f);
        int i7 = this.X;
        int i8 = this.e0;
        int i9 = this.C[1];
        int i10 = this.x;
        int i11 = this.s;
        float f3 = this.z;
        float f4 = fArr[1];
        s(sb, "    height", i7, i8, i9, i10, i11, f3);
        float f5 = this.Y;
        int i12 = this.Z;
        if (f5 != 0.0f) {
            sb.append("    dimensionRatio");
            sb.append(" :  [");
            sb.append(f5);
            sb.append(",");
            sb.append(i12);
            sb.append("");
            sb.append("],\n");
        }
        L(sb, "    horizontalBias", this.f0, 0.5f);
        L(sb, "    verticalBias", this.g0, 0.5f);
        K(this.l0, 0, "    horizontalChainStyle", sb);
        K(this.m0, 0, "    verticalChainStyle", sb);
        sb.append("  }");
    }

    public String toString() {
        StringBuilder sbN = js1.n("");
        sbN.append(this.k0 != null ? dv9.l(new StringBuilder("id: "), this.k0, " ") : "");
        sbN.append("(");
        sbN.append(this.a0);
        sbN.append(", ");
        sbN.append(this.b0);
        sbN.append(") - (");
        sbN.append(this.W);
        sbN.append(" x ");
        return js1.k(sbN, ")", this.X);
    }

    public final int u() {
        if (this.i0 == 8) {
            return 0;
        }
        return this.W;
    }

    public final int v() {
        lo1 lo1Var = this.V;
        return (lo1Var == null || !(lo1Var instanceof mo1)) ? this.a0 : ((mo1) lo1Var).B0 + this.a0;
    }

    public final int w() {
        lo1 lo1Var = this.V;
        return (lo1Var == null || !(lo1Var instanceof mo1)) ? this.b0 : ((mo1) lo1Var).C0 + this.b0;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x003a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x003b A[RETURN] */
    public final boolean x(int i2) {
        if (i2 == 0) {
            if ((this.J.f != null ? 1 : 0) + (this.L.f != null ? 1 : 0) < 2) {
                return true;
            }
            return false;
        }
        if ((this.K.f != null ? 1 : 0) + (this.M.f != null ? 1 : 0) + (this.N.f != null ? 1 : 0) < 2) {
            return true;
        }
        return false;
    }

    public final boolean y(int i2, int i3) {
        tn1 tn1Var;
        tn1 tn1Var2;
        tn1 tn1Var3;
        tn1 tn1Var4;
        if (i2 == 0) {
            tn1 tn1Var5 = this.J;
            tn1 tn1Var6 = tn1Var5.f;
            if (tn1Var6 == null || !tn1Var6.c || (tn1Var4 = (tn1Var3 = this.L).f) == null || !tn1Var4.c) {
                return false;
            }
            return (tn1Var4.d() - tn1Var3.e()) - (tn1Var5.e() + tn1Var5.f.d()) >= i3;
        }
        tn1 tn1Var7 = this.K;
        tn1 tn1Var8 = tn1Var7.f;
        if (tn1Var8 == null || !tn1Var8.c || (tn1Var2 = (tn1Var = this.M).f) == null || !tn1Var2.c) {
            return false;
        }
        return (tn1Var2.d() - tn1Var.e()) - (tn1Var7.e() + tn1Var7.f.d()) >= i3;
    }

    public final void z(ConstraintAnchor$Type constraintAnchor$Type, lo1 lo1Var, ConstraintAnchor$Type constraintAnchor$Type2, int i2, int i3) {
        k(constraintAnchor$Type).b(lo1Var.k(constraintAnchor$Type2), i2, i3, true);
    }
}
