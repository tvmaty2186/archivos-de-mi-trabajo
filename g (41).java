package androidx.compose.ui.node;

import android.graphics.Paint;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.b17;
import defpackage.cp5;
import defpackage.d01;
import defpackage.fp5;
import defpackage.ju1;
import defpackage.kd1;
import defpackage.li7;
import defpackage.lj;
import defpackage.ma6;
import defpackage.ml9;
import defpackage.qk4;
import defpackage.re7;
import defpackage.tq7;
import defpackage.tv;
import defpackage.uq7;
import defpackage.vq7;
import defpackage.wo5;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends f {
    public static final b17 E;
    public f B;
    public wo5 C;
    public boolean D;

    static {
        b17 b17VarA = tv.a();
        b17VarA.h(kd1.f);
        Paint paint = (Paint) b17VarA.c;
        paint.getClass();
        paint.setStrokeWidth(1.0f);
        b17VarA.j(1);
        E = b17VarA;
    }

    @Override // androidx.compose.ui.node.f
    public final int E(lj ljVar) {
        ljVar.getClass();
        if (((Map) P().e).containsKey(ljVar)) {
            Integer num = (Integer) ((Map) P().e).get(ljVar);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int iO = this.B.O(ljVar);
            if (iO != Integer.MIN_VALUE) {
                this.q = true;
                j(this.o, this.p, this.f147h);
                this.q = false;
                boolean z = ljVar instanceof qk4;
                f fVar = this.B;
                return iO + ((int) (z ? fVar.o & 4294967295L : fVar.o >> 32));
            }
        }
        return Integer.MIN_VALUE;
    }

    @Override // androidx.compose.ui.node.f
    public final ma6 Q() {
        return this.B.Q();
    }

    @Override // androidx.compose.ui.node.f
    public final f U() {
        return this.B;
    }

    @Override // defpackage.ia6
    public final vq7 b(long j) {
        q(j);
        i0(this.C.l(this.B.Q(), this.B, j));
        li7 li7Var = this.v;
        if (li7Var != null) {
            li7Var.f(this.c);
        }
        f0();
        return this;
    }

    @Override // androidx.compose.ui.node.f
    public final void g0(d01 d01Var) {
        d01Var.getClass();
        this.B.K(d01Var);
        if (ju1.X(this.e).getShowLayoutBounds()) {
            L(d01Var, E);
        }
    }

    @Override // androidx.compose.ui.node.f, defpackage.vq7
    public final void j(long j, float f, Function1 function1) {
        super.j(j, f, function1);
        f fVar = this.f;
        if (fVar == null || !fVar.q) {
            for (fp5 fp5Var = this.s[4]; fp5Var != null; fp5Var = fp5Var.c) {
                ((re7) ((ml9) fp5Var).b).j(this);
            }
            tq7 tq7Var = uq7.a;
            int i2 = (int) (this.c >> 32);
            LayoutDirection layoutDirection = ((cp5) this.B.Q()).a.q;
            int i3 = uq7.c;
            LayoutDirection layoutDirection2 = uq7.b;
            uq7.c = i2;
            uq7.b = layoutDirection;
            P().b();
            uq7.c = i3;
            uq7.b = layoutDirection2;
        }
    }
}
