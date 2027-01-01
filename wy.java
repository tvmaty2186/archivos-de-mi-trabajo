package defpackage;

import androidx.constraintlayout.core.SolverVariable$Type;
import com.mbridge.msdk.MBridgeConstans;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class wy {
    public final ky d;
    public tp9 a = null;
    public float b = 0.0f;
    public final ArrayList c = new ArrayList();
    public boolean e = false;

    public wy(mna mnaVar) {
        this.d = new ky(this, mnaVar);
    }

    public final void a(et5 et5Var, int i2) {
        tp9 tp9VarJ = et5Var.j(i2);
        ky kyVar = this.d;
        kyVar.g(tp9VarJ, 1.0f);
        kyVar.g(et5Var.j(i2), -1.0f);
    }

    public final void b(tp9 tp9Var, tp9 tp9Var2, tp9 tp9Var3, int i2) {
        boolean z = false;
        if (i2 != 0) {
            if (i2 < 0) {
                i2 *= -1;
                z = true;
            }
            this.b = i2;
        }
        ky kyVar = this.d;
        if (z) {
            kyVar.g(tp9Var, 1.0f);
            kyVar.g(tp9Var2, -1.0f);
            kyVar.g(tp9Var3, -1.0f);
        } else {
            kyVar.g(tp9Var, -1.0f);
            kyVar.g(tp9Var2, 1.0f);
            kyVar.g(tp9Var3, 1.0f);
        }
    }

    public final void c(tp9 tp9Var, tp9 tp9Var2, tp9 tp9Var3, int i2) {
        boolean z = false;
        if (i2 != 0) {
            if (i2 < 0) {
                i2 *= -1;
                z = true;
            }
            this.b = i2;
        }
        ky kyVar = this.d;
        if (z) {
            kyVar.g(tp9Var, 1.0f);
            kyVar.g(tp9Var2, -1.0f);
            kyVar.g(tp9Var3, 1.0f);
        } else {
            kyVar.g(tp9Var, -1.0f);
            kyVar.g(tp9Var2, 1.0f);
            kyVar.g(tp9Var3, -1.0f);
        }
    }

    public tp9 d(boolean[] zArr) {
        return f(zArr, null);
    }

    public boolean e() {
        return this.a == null && this.b == 0.0f && this.d.d() == 0;
    }

    public final tp9 f(boolean[] zArr, tp9 tp9Var) {
        SolverVariable$Type solverVariable$Type;
        ky kyVar = this.d;
        int iD = kyVar.d();
        tp9 tp9Var2 = null;
        float f = 0.0f;
        for (int i2 = 0; i2 < iD; i2++) {
            float f2 = kyVar.f(i2);
            if (f2 < 0.0f) {
                tp9 tp9VarE = kyVar.e(i2);
                if ((zArr == null || !zArr[tp9VarE.b]) && tp9VarE != tp9Var && (((solverVariable$Type = tp9VarE.f4224i) == SolverVariable$Type.SLACK || solverVariable$Type == SolverVariable$Type.ERROR) && f2 < f)) {
                    f = f2;
                    tp9Var2 = tp9VarE;
                }
            }
        }
        return tp9Var2;
    }

    public final void g(tp9 tp9Var) {
        tp9 tp9Var2 = this.a;
        ky kyVar = this.d;
        if (tp9Var2 != null) {
            kyVar.g(tp9Var2, -1.0f);
            this.a.c = -1;
            this.a = null;
        }
        float fH = kyVar.h(tp9Var, true) * (-1.0f);
        this.a = tp9Var;
        if (fH == 1.0f) {
            return;
        }
        this.b /= fH;
        int i2 = kyVar.f3533h;
        for (int i3 = 0; i2 != -1 && i3 < kyVar.a; i3++) {
            float[] fArr = kyVar.g;
            fArr[i2] = fArr[i2] / fH;
            i2 = kyVar.f[i2];
        }
    }

    public final void h(et5 et5Var, tp9 tp9Var, boolean z) {
        if (tp9Var.f) {
            ky kyVar = this.d;
            float fC = kyVar.c(tp9Var);
            this.b = (tp9Var.e * fC) + this.b;
            kyVar.h(tp9Var, z);
            if (z) {
                tp9Var.b(this);
            }
            if (kyVar.d() == 0) {
                this.e = true;
                et5Var.a = true;
            }
        }
    }

    public void i(et5 et5Var, wy wyVar, boolean z) {
        ky kyVar = this.d;
        kyVar.getClass();
        float fC = kyVar.c(wyVar.a);
        kyVar.h(wyVar.a, z);
        ky kyVar2 = wyVar.d;
        int iD = kyVar2.d();
        for (int i2 = 0; i2 < iD; i2++) {
            tp9 tp9VarE = kyVar2.e(i2);
            kyVar.a(tp9VarE, kyVar2.c(tp9VarE) * fC, z);
        }
        this.b = (wyVar.b * fC) + this.b;
        if (z) {
            wyVar.a.b(this);
        }
        if (this.a == null || kyVar.d() != 0) {
            return;
        }
        this.e = true;
        et5Var.a = true;
    }

    public String toString() {
        boolean z;
        String strConcat = (this.a == null ? MBridgeConstans.ENDCARD_URL_TYPE_PL : "" + this.a).concat(" = ");
        if (this.b != 0.0f) {
            StringBuilder sbN = js1.n(strConcat);
            sbN.append(this.b);
            strConcat = sbN.toString();
            z = true;
        } else {
            z = false;
        }
        ky kyVar = this.d;
        int iD = kyVar.d();
        for (int i2 = 0; i2 < iD; i2++) {
            tp9 tp9VarE = kyVar.e(i2);
            if (tp9VarE != null) {
                float f = kyVar.f(i2);
                if (f != 0.0f) {
                    String string = tp9VarE.toString();
                    if (z) {
                        if (f > 0.0f) {
                            strConcat = strConcat.concat(" + ");
                        } else {
                            strConcat = strConcat.concat(" - ");
                            f *= -1.0f;
                        }
                    } else if (f < 0.0f) {
                        strConcat = strConcat.concat("- ");
                        f *= -1.0f;
                    }
                    strConcat = f == 1.0f ? strConcat.concat(string) : strConcat + f + " " + string;
                    z = true;
                }
            }
        }
        return !z ? strConcat.concat("0.0") : strConcat;
    }
}
