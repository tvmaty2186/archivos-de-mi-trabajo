package androidx.compose.foundation.layout;

import defpackage.ia6;
import defpackage.jg8;
import defpackage.js1;
import defpackage.ma6;
import defpackage.po1;
import defpackage.sa2;
import defpackage.uq7;
import defpackage.ve;
import defpackage.vq7;
import defpackage.wo5;
import defpackage.y73;
import defpackage.yz2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class n extends ve implements wo5 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final boolean g;

    public /* synthetic */ n(float f, float f2, float f3, float f4, Function1 function1, int i2) {
        this((i2 & 1) != 0 ? Float.NaN : f, (i2 & 2) != 0 ? Float.NaN : f2, (i2 & 4) != 0 ? Float.NaN : f3, (i2 & 8) != 0 ? Float.NaN : f4, true, function1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return yz2.a(this.c, nVar.c) && yz2.a(this.d, nVar.d) && yz2.a(this.e, nVar.e) && yz2.a(this.f, nVar.f) && this.g == nVar.g;
    }

    public final int hashCode() {
        return js1.a(this.f, js1.a(this.e, js1.a(this.d, Float.hashCode(this.c) * 31, 31), 31), 31);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    @Override // defpackage.wo5
    public final y73 l(ma6 ma6Var, ia6 ia6Var, long j) {
        int iB;
        int iB2;
        int iB3;
        int iG;
        int iE;
        int iF;
        int iD;
        long jA;
        ma6Var.getClass();
        ia6Var.getClass();
        float f = this.e;
        if (yz2.a(f, Float.NaN)) {
            iB = Integer.MAX_VALUE;
        } else {
            yz2 yz2Var = new yz2(f);
            yz2 yz2Var2 = new yz2(0.0f);
            if (yz2Var.compareTo(yz2Var2) < 0) {
                yz2Var = yz2Var2;
            }
            iB = ma6Var.B(yz2Var.a);
        }
        float f2 = this.f;
        if (yz2.a(f2, Float.NaN)) {
            iB2 = Integer.MAX_VALUE;
        } else {
            yz2 yz2Var3 = new yz2(f2);
            yz2 yz2Var4 = new yz2(0.0f);
            if (yz2Var3.compareTo(yz2Var4) < 0) {
                yz2Var3 = yz2Var4;
            }
            iB2 = ma6Var.B(yz2Var3.a);
        }
        float f3 = this.c;
        int i2 = 0;
        if (yz2.a(f3, Float.NaN)) {
            iB3 = 0;
        } else {
            iB3 = ma6Var.B(f3);
            if (iB3 > iB) {
                iB3 = iB;
            }
            if (iB3 < 0) {
                iB3 = 0;
            }
            if (iB3 == Integer.MAX_VALUE) {
                iB3 = 0;
            }
        }
        float f4 = this.d;
        if (!yz2.a(f4, Float.NaN)) {
            int iB4 = ma6Var.B(f4);
            if (iB4 > iB2) {
                iB4 = iB2;
            }
            if (iB4 < 0) {
                iB4 = 0;
            }
            if (iB4 != Integer.MAX_VALUE) {
                i2 = iB4;
            }
        }
        long jA2 = sa2.a(iB3, iB, i2, iB2);
        if (this.g) {
            jA = sa2.a(jg8.d(po1.g(jA2), po1.g(j), po1.e(j)), jg8.d(po1.e(jA2), po1.g(j), po1.e(j)), jg8.d(po1.f(jA2), po1.f(j), po1.d(j)), jg8.d(po1.d(jA2), po1.f(j), po1.d(j)));
        } else {
            if (yz2.a(f3, Float.NaN)) {
                iG = po1.g(j);
                int iE2 = po1.e(jA2);
                if (iG > iE2) {
                    iG = iE2;
                }
            } else {
                iG = po1.g(jA2);
            }
            if (yz2.a(f, Float.NaN)) {
                iE = po1.e(j);
                int iG2 = po1.g(jA2);
                if (iE < iG2) {
                    iE = iG2;
                }
            } else {
                iE = po1.e(jA2);
            }
            if (yz2.a(f4, Float.NaN)) {
                iF = po1.f(j);
                int iD2 = po1.d(jA2);
                if (iF > iD2) {
                    iF = iD2;
                }
            } else {
                iF = po1.f(jA2);
            }
            if (yz2.a(f2, Float.NaN)) {
                iD = po1.d(j);
                int iF2 = po1.f(jA2);
                if (iD < iF2) {
                    iD = iF2;
                }
            } else {
                iD = po1.d(jA2);
            }
            jA = sa2.a(iG, iE, iF, iD);
        }
        final vq7 vq7VarB = ia6Var.b(jA);
        return ma6.n(ma6Var, vq7VarB.a, vq7VarB.b, new Function1<uq7, Unit>() { // from class: androidx.compose.foundation.layout.SizeModifier$measure$1
            {
                super(1);
            }

            public final void invoke(@NotNull uq7 uq7Var) {
                uq7Var.getClass();
                uq7.e(uq7Var, vq7VarB, 0, 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((uq7) obj);
                return Unit.a;
            }
        });
    }

    public n(float f, float f2, float f3, float f4, boolean z, Function1 function1) {
        super(function1);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = z;
    }
}
