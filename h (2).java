package coil.compose;

import defpackage.ab6;
import defpackage.bxb;
import defpackage.c05;
import defpackage.ep5;
import defpackage.f01;
import defpackage.f03;
import defpackage.ia6;
import defpackage.jg8;
import defpackage.js1;
import defpackage.kj;
import defpackage.m96;
import defpackage.ma6;
import defpackage.mm9;
import defpackage.od1;
import defpackage.po1;
import defpackage.sa2;
import defpackage.uj0;
import defpackage.uq7;
import defpackage.uya;
import defpackage.ve;
import defpackage.vq7;
import defpackage.w34;
import defpackage.wo5;
import defpackage.xp1;
import defpackage.y73;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends ve implements wo5, f03 {
    public final androidx.compose.ui.graphics.painter.a c;
    public final kj d;
    public final xp1 e;
    public final float f;
    public final od1 g;

    public h(androidx.compose.ui.graphics.painter.a aVar, kj kjVar, xp1 xp1Var, float f, od1 od1Var) {
        super(androidx.compose.ui.platform.i.a);
        this.c = aVar;
        this.d = kjVar;
        this.e = xp1Var;
        this.f = f;
        this.g = od1Var;
    }

    public final long J(long j) {
        if (mm9.d(j) <= 0.0f || mm9.b(j) <= 0.0f) {
            return mm9.b;
        }
        long jH = this.c.h();
        if (jH == mm9.c) {
            return j;
        }
        float fD = mm9.d(jH);
        if (Float.isInfinite(fD) || Float.isNaN(fD)) {
            fD = mm9.d(j);
        }
        float fB = mm9.b(jH);
        if (Float.isInfinite(fB) || Float.isNaN(fB)) {
            fB = mm9.b(j);
        }
        long jB = bxb.b(fD, fB);
        return bxb.O(jB, this.e.g(jB, j));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.b(this.c, hVar.c) && Intrinsics.b(this.d, hVar.d) && Intrinsics.b(this.e, hVar.e) && Float.valueOf(this.f).equals(Float.valueOf(hVar.f)) && Intrinsics.b(this.g, hVar.g);
    }

    public final int hashCode() {
        int iA = js1.a(this.f, (this.e.hashCode() + ((this.d.hashCode() + (this.c.hashCode() * 31)) * 31)) * 31, 31);
        od1 od1Var = this.g;
        return iA + (od1Var == null ? 0 : od1Var.hashCode());
    }

    @Override // defpackage.wo5
    public final y73 l(ma6 ma6Var, ia6 ia6Var, long j) {
        float fG;
        int iF;
        float fC;
        boolean z = false;
        boolean z2 = po1.e(j) == po1.g(j);
        boolean z3 = po1.d(j) == po1.f(j);
        if (!z2 || !z3) {
            if (po1.c(j) && po1.b(j)) {
                z = true;
            }
            long jH = this.c.h();
            if (jH != mm9.c) {
                if (z && (z2 || z3)) {
                    fG = po1.e(j);
                    iF = po1.d(j);
                } else {
                    float fD = mm9.d(jH);
                    float fB = mm9.b(jH);
                    if (Float.isInfinite(fD) || Float.isNaN(fD)) {
                        fG = po1.g(j);
                    } else {
                        int i2 = uya.b;
                        fG = jg8.c(fD, po1.g(j), po1.e(j));
                    }
                    if (Float.isInfinite(fB) || Float.isNaN(fB)) {
                        iF = po1.f(j);
                    } else {
                        int i3 = uya.b;
                        fC = jg8.c(fB, po1.f(j), po1.d(j));
                    }
                    long J = J(bxb.b(fG, fC));
                    j = po1.a(sa2.i(m96.c(mm9.d(J)), j), sa2.h(m96.c(mm9.b(J)), j), j);
                }
                fC = iF;
                long J2 = J(bxb.b(fG, fC));
                j = po1.a(sa2.i(m96.c(mm9.d(J2)), j), sa2.h(m96.c(mm9.b(J2)), j), j);
            } else if (z) {
                j = po1.a(po1.e(j), po1.d(j), j);
            }
        }
        final vq7 vq7VarB = ia6Var.b(j);
        return ma6.n(ma6Var, vq7VarB.a, vq7VarB.b, new Function1<uq7, Unit>() { // from class: coil.compose.ContentPainterModifier$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((uq7) obj);
                return Unit.a;
            }

            public final void invoke(@NotNull uq7 uq7Var) {
                uq7.e(uq7Var, vq7VarB, 0, 0);
            }
        });
    }

    @Override // defpackage.f03
    public final void q(ep5 ep5Var) {
        f01 f01Var = ep5Var.a;
        long J = J(f01Var.c());
        int i2 = uya.b;
        long jA = w34.a(m96.c(mm9.d(J)), m96.c(mm9.b(J)));
        long jC = f01Var.c();
        long jA2 = ((uj0) this.d).a(jA, w34.a(m96.c(mm9.d(jC)), m96.c(mm9.b(jC))), ep5Var.getLayoutDirection());
        int i3 = c05.c;
        float f = (int) (jA2 >> 32);
        float f2 = (int) (jA2 & 4294967295L);
        ((ab6) f01Var.b.a).P(f, f2);
        this.c.g(ep5Var, J, this.f, this.g);
        ((ab6) f01Var.b.a).P(-f, -f2);
        ep5Var.a();
    }

    @Override // defpackage.ve
    public final String toString() {
        return "ContentPainterModifier(painter=" + this.c + ", alignment=" + this.d + ", contentScale=" + this.e + ", alpha=" + this.f + ", colorFilter=" + this.g + ')';
    }
}
