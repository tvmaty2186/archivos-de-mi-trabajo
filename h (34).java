package androidx.compose.foundation.layout;

import defpackage.ia6;
import defpackage.js1;
import defpackage.ma6;
import defpackage.uq7;
import defpackage.v10;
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
public final class h extends ve implements wo5 {
    public final float c;
    public final boolean d;

    public h(Function1 function1) {
        super(function1);
        this.c = -1.0f;
        this.d = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        h hVar = obj instanceof h ? (h) obj : null;
        return hVar != null && yz2.a(0.0f, 0.0f) && yz2.a(this.c, hVar.c) && this.d == hVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + js1.a(this.c, Float.hashCode(0.0f) * 31, 31);
    }

    @Override // defpackage.wo5
    public final y73 l(final ma6 ma6Var, ia6 ia6Var, long j) {
        ma6Var.getClass();
        ia6Var.getClass();
        final vq7 vq7VarB = ia6Var.b(j);
        return ma6.n(ma6Var, vq7VarB.a, vq7VarB.b, new Function1<uq7, Unit>() { // from class: androidx.compose.foundation.layout.OffsetModifier$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(@NotNull uq7 uq7Var) {
                uq7Var.getClass();
                boolean z = this.this$0.d;
                vq7 vq7Var = vq7VarB;
                ma6 ma6Var2 = ma6Var;
                if (z) {
                    uq7.e(uq7Var, vq7Var, ma6Var2.B(0.0f), ma6Var.B(this.this$0.c));
                } else {
                    uq7.a(vq7Var, ma6Var2.B(0.0f), ma6Var.B(this.this$0.c), 0.0f);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((uq7) obj);
                return Unit.a;
            }
        });
    }

    @Override // defpackage.ve
    public final String toString() {
        StringBuilder sb = new StringBuilder("OffsetModifier(x=");
        sb.append((Object) yz2.b(0.0f));
        sb.append(", y=");
        sb.append((Object) yz2.b(this.c));
        sb.append(", rtlAware=");
        return v10.k(sb, this.d, ')');
    }
}
