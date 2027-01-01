package defpackage;

import androidx.constraintlayout.core.SolverVariable$Type;
import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class tn1 {
    public int b;
    public boolean c;
    public final lo1 d;
    public final ConstraintAnchor$Type e;
    public tn1 f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public tp9 f4215i;
    public HashSet a = null;
    public int g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4214h = Integer.MIN_VALUE;

    public tn1(lo1 lo1Var, ConstraintAnchor$Type constraintAnchor$Type) {
        this.d = lo1Var;
        this.e = constraintAnchor$Type;
    }

    public final void a(tn1 tn1Var, int i2) {
        b(tn1Var, i2, Integer.MIN_VALUE, false);
    }

    public final boolean b(tn1 tn1Var, int i2, int i3, boolean z) {
        if (tn1Var == null) {
            j();
            return true;
        }
        if (!z && !i(tn1Var)) {
            return false;
        }
        this.f = tn1Var;
        if (tn1Var.a == null) {
            tn1Var.a = new HashSet();
        }
        HashSet hashSet = this.f.a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.g = i2;
        this.f4214h = i3;
        return true;
    }

    public final void c(int i2, asb asbVar, ArrayList arrayList) {
        HashSet hashSet = this.a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                bxb.x(((tn1) it.next()).d, i2, arrayList, asbVar);
            }
        }
    }

    public final int d() {
        if (this.c) {
            return this.b;
        }
        return 0;
    }

    public final int e() {
        tn1 tn1Var;
        if (this.d.i0 == 8) {
            return 0;
        }
        int i2 = this.f4214h;
        return (i2 == Integer.MIN_VALUE || (tn1Var = this.f) == null || tn1Var.d.i0 != 8) ? this.g : i2;
    }

    public final tn1 f() {
        int[] iArr = sn1.a;
        ConstraintAnchor$Type constraintAnchor$Type = this.e;
        int i2 = iArr[constraintAnchor$Type.ordinal()];
        lo1 lo1Var = this.d;
        switch (i2) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return lo1Var.L;
            case 3:
                return lo1Var.J;
            case 4:
                return lo1Var.M;
            case 5:
                return lo1Var.K;
            default:
                zg0.o(constraintAnchor$Type.name());
                return null;
        }
    }

    public final boolean g() {
        HashSet hashSet = this.a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((tn1) it.next()).f().h()) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        return this.f != null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:57:0x0076 A[RETURN] */
    public final boolean i(tn1 tn1Var) {
        if (tn1Var != null) {
            lo1 lo1Var = tn1Var.d;
            ConstraintAnchor$Type constraintAnchor$Type = tn1Var.e;
            ConstraintAnchor$Type constraintAnchor$Type2 = this.e;
            if (constraintAnchor$Type != constraintAnchor$Type2) {
                switch (sn1.a[constraintAnchor$Type2.ordinal()]) {
                    case 1:
                        if (constraintAnchor$Type != ConstraintAnchor$Type.BASELINE && constraintAnchor$Type != ConstraintAnchor$Type.CENTER_X && constraintAnchor$Type != ConstraintAnchor$Type.CENTER_Y) {
                            return true;
                        }
                        break;
                    case 2:
                    case 3:
                        boolean z = constraintAnchor$Type == ConstraintAnchor$Type.LEFT || constraintAnchor$Type == ConstraintAnchor$Type.RIGHT;
                        if (!(lo1Var instanceof tc4)) {
                            return z;
                        }
                        if (z || constraintAnchor$Type == ConstraintAnchor$Type.CENTER_X) {
                            return true;
                        }
                        break;
                    case 4:
                    case 5:
                        boolean z2 = constraintAnchor$Type == ConstraintAnchor$Type.TOP || constraintAnchor$Type == ConstraintAnchor$Type.BOTTOM;
                        if (!(lo1Var instanceof tc4)) {
                            return z2;
                        }
                        if (z2 || constraintAnchor$Type == ConstraintAnchor$Type.CENTER_Y) {
                            return true;
                        }
                        break;
                    case 6:
                        if (constraintAnchor$Type != ConstraintAnchor$Type.LEFT && constraintAnchor$Type != ConstraintAnchor$Type.RIGHT) {
                            return true;
                        }
                        break;
                    case 7:
                    case 8:
                    case 9:
                        break;
                    default:
                        zg0.o(constraintAnchor$Type2.name());
                        return false;
                }
            } else if (constraintAnchor$Type2 != ConstraintAnchor$Type.BASELINE || (lo1Var.E && this.d.E)) {
                return true;
            }
        }
        return false;
    }

    public final void j() {
        HashSet hashSet;
        tn1 tn1Var = this.f;
        if (tn1Var != null && (hashSet = tn1Var.a) != null) {
            hashSet.remove(this);
            if (this.f.a.size() == 0) {
                this.f.a = null;
            }
        }
        this.a = null;
        this.f = null;
        this.g = 0;
        this.f4214h = Integer.MIN_VALUE;
        this.c = false;
        this.b = 0;
    }

    public final void k() {
        tp9 tp9Var = this.f4215i;
        if (tp9Var == null) {
            this.f4215i = new tp9(SolverVariable$Type.UNRESTRICTED);
        } else {
            tp9Var.d();
        }
    }

    public final void l(int i2) {
        this.b = i2;
        this.c = true;
    }

    public final String toString() {
        return this.d.k0 + ":" + this.e.toString();
    }
}
