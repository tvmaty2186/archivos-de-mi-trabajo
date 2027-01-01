package androidx.compose.foundation.layout;

import defpackage.ia6;
import defpackage.js1;
import defpackage.ma6;
import defpackage.sa2;
import defpackage.uq7;
import defpackage.ve;
import defpackage.vq7;
import defpackage.wo5;
import defpackage.y73;
import defpackage.yz2;
import defpackage.zg0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends ve implements wo5 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final boolean g;

    public i(float f, float f2, float f3, float f4, Function1 function1) {
        super(function1);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = true;
        if ((f >= 0.0f || yz2.a(f, Float.NaN)) && ((f2 >= 0.0f || yz2.a(f2, Float.NaN)) && ((f3 >= 0.0f || yz2.a(f3, Float.NaN)) && (f4 >= 0.0f || yz2.a(f4, Float.NaN))))) {
            return;
        }
        zg0.p("Padding must be non-negative");
        throw null;
    }

    public final boolean equals(Object obj) {
        i iVar = obj instanceof i ? (i) obj : null;
        return iVar != null && yz2.a(this.c, iVar.c) && yz2.a(this.d, iVar.d) && yz2.a(this.e, iVar.e) && yz2.a(this.f, iVar.f) && this.g == iVar.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + js1.a(this.f, js1.a(this.e, js1.a(this.d, Float.hashCode(this.c) * 31, 31), 31), 31);
    }

    @Override // defpackage.wo5
    public final y73 l(final ma6 ma6Var, ia6 ia6Var, long j) {
        ma6Var.getClass();
        ia6Var.getClass();
        int iB = ma6Var.B(this.e) + ma6Var.B(this.c);
        int iB2 = ma6Var.B(this.f) + ma6Var.B(this.d);
        final vq7 vq7VarB = ia6Var.b(sa2.L(-iB, -iB2, j));
        return ma6.n(ma6Var, sa2.i(vq7VarB.a + iB, j), sa2.h(vq7VarB.b + iB2, j), new Function1<uq7, Unit>() { // from class: androidx.compose.foundation.layout.PaddingModifier$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(@NotNull uq7 uq7Var) {
                uq7Var.getClass();
                i iVar = this.this$0;
                boolean z = iVar.g;
                float f = iVar.c;
                vq7 vq7Var = vq7VarB;
                ma6 ma6Var2 = ma6Var;
                if (z) {
                    uq7.e(uq7Var, vq7Var, ma6Var2.B(f), ma6Var.B(this.this$0.d));
                } else {
                    uq7.a(vq7Var, ma6Var2.B(f), ma6Var.B(this.this$0.d), 0.0f);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((uq7) obj);
                return Unit.a;
            }
        });
    }
}
