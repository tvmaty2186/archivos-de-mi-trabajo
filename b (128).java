package androidx.compose.ui.draw;

import defpackage.ab6;
import defpackage.bxb;
import defpackage.c05;
import defpackage.ep5;
import defpackage.f01;
import defpackage.f03;
import defpackage.ia6;
import defpackage.js1;
import defpackage.kj;
import defpackage.m96;
import defpackage.ma6;
import defpackage.mm9;
import defpackage.od1;
import defpackage.po1;
import defpackage.qub;
import defpackage.sa2;
import defpackage.uj0;
import defpackage.uq7;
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
public final class b extends ve implements wo5, f03 {
    public final androidx.compose.ui.graphics.painter.a c;
    public final boolean d;
    public final kj e;
    public final xp1 f;
    public final float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final od1 f126h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(androidx.compose.ui.graphics.painter.a aVar, kj kjVar, xp1 xp1Var, od1 od1Var, Function1 function1) {
        super(function1);
        aVar.getClass();
        function1.getClass();
        this.c = aVar;
        this.d = true;
        this.e = kjVar;
        this.f = xp1Var;
        this.g = 1.0f;
        this.f126h = od1Var;
    }

    public static boolean J(long j) {
        if (mm9.a(j, mm9.c)) {
            return false;
        }
        float fB = mm9.b(j);
        return (Float.isInfinite(fB) || Float.isNaN(fB)) ? false : true;
    }

    public static boolean K(long j) {
        if (mm9.a(j, mm9.c)) {
            return false;
        }
        float fD = mm9.d(j);
        return (Float.isInfinite(fD) || Float.isNaN(fD)) ? false : true;
    }

    public final boolean equals(Object obj) {
        b bVar = obj instanceof b ? (b) obj : null;
        return bVar != null && Intrinsics.b(this.c, bVar.c) && this.d == bVar.d && Intrinsics.b(this.e, bVar.e) && Intrinsics.b(this.f, bVar.f) && this.g == bVar.g && Intrinsics.b(this.f126h, bVar.f126h);
    }

    public final int hashCode() {
        int iA = js1.a(this.g, (this.f.hashCode() + ((this.e.hashCode() + qub.a(this.c.hashCode() * 31, 31, this.d)) * 31)) * 31, 31);
        od1 od1Var = this.f126h;
        return iA + (od1Var != null ? od1Var.hashCode() : 0);
    }

    @Override // defpackage.wo5
    public final y73 l(ma6 ma6Var, ia6 ia6Var, long j) {
        long jA;
        ma6Var.getClass();
        ia6Var.getClass();
        boolean z = false;
        boolean z2 = po1.c(j) && po1.b(j);
        if (po1.e(j) == po1.g(j) && po1.d(j) == po1.f(j)) {
            z = true;
        }
        boolean z3 = this.d;
        androidx.compose.ui.graphics.painter.a aVar = this.c;
        if (((!z3 || aVar.h() == mm9.c) && z2) || z) {
            jA = po1.a(po1.e(j), po1.d(j), j);
        } else {
            long jH = aVar.h();
            long jB = bxb.b(sa2.i(K(jH) ? m96.c(mm9.d(jH)) : po1.g(j), j), sa2.h(J(jH) ? m96.c(mm9.b(jH)) : po1.f(j), j));
            if (z3 && aVar.h() != mm9.c) {
                long jB2 = bxb.b(!K(aVar.h()) ? mm9.d(jB) : mm9.d(aVar.h()), !J(aVar.h()) ? mm9.b(jB) : mm9.b(aVar.h()));
                jB = (mm9.d(jB) == 0.0f || mm9.b(jB) == 0.0f) ? mm9.b : bxb.O(jB2, this.f.g(jB2, jB));
            }
            jA = po1.a(sa2.i(m96.c(mm9.d(jB)), j), sa2.h(m96.c(mm9.b(jB)), j), j);
        }
        final vq7 vq7VarB = ia6Var.b(jA);
        return ma6.n(ma6Var, vq7VarB.a, vq7VarB.b, new Function1<uq7, Unit>() { // from class: androidx.compose.ui.draw.PainterModifier$measure$1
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

    @Override // defpackage.f03
    public final void q(ep5 ep5Var) {
        f01 f01Var = ep5Var.a;
        long jH = this.c.h();
        long jB = bxb.b(K(jH) ? mm9.d(jH) : mm9.d(f01Var.c()), J(jH) ? mm9.b(jH) : mm9.b(f01Var.c()));
        long jO = (mm9.d(f01Var.c()) == 0.0f || mm9.b(f01Var.c()) == 0.0f) ? mm9.b : bxb.O(jB, this.f.g(jB, f01Var.c()));
        long jA = ((uj0) this.e).a(w34.a(m96.c(mm9.d(jO)), m96.c(mm9.b(jO))), w34.a(m96.c(mm9.d(f01Var.c())), m96.c(mm9.b(f01Var.c()))), ep5Var.getLayoutDirection());
        int i2 = c05.c;
        float f = (int) (jA >> 32);
        float f2 = (int) (jA & 4294967295L);
        ((ab6) f01Var.b.a).P(f, f2);
        this.c.g(ep5Var, jO, this.g, this.f126h);
        ((ab6) f01Var.b.a).P(-f, -f2);
        ep5Var.a();
    }

    @Override // defpackage.ve
    public final String toString() {
        return "PainterModifier(painter=" + this.c + ", sizeToIntrinsics=" + this.d + ", alignment=" + this.e + ", alpha=" + this.g + ", colorFilter=" + this.f126h + ')';
    }
}
