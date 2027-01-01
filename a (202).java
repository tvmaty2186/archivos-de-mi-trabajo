package androidx.compose.ui.graphics.painter;

import androidx.compose.ui.unit.LayoutDirection;
import defpackage.ab6;
import defpackage.b17;
import defpackage.bp8;
import defpackage.bxb;
import defpackage.d01;
import defpackage.gf8;
import defpackage.h03;
import defpackage.mm9;
import defpackage.od1;
import defpackage.tv;
import defpackage.vc7;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public b17 a;
    public boolean b;
    public od1 c;
    public float d = 1.0f;
    public LayoutDirection e = LayoutDirection.Ltr;
    public final Function1 f = new Function1<h03, Unit>() { // from class: androidx.compose.ui.graphics.painter.Painter$drawLambda$1
        {
            super(1);
        }

        public final void invoke(@NotNull h03 h03Var) {
            h03Var.getClass();
            this.this$0.i(h03Var);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((h03) obj);
            return Unit.a;
        }
    };

    public abstract boolean b(float f);

    public abstract boolean e(od1 od1Var);

    public void f(LayoutDirection layoutDirection) {
        layoutDirection.getClass();
    }

    public final void g(h03 h03Var, long j, float f, od1 od1Var) {
        h03Var.getClass();
        if (this.d != f) {
            if (!b(f)) {
                b17 b17VarA = this.a;
                if (f == 1.0f) {
                    if (b17VarA != null) {
                        b17VarA.f(f);
                    }
                    this.b = false;
                } else {
                    if (b17VarA == null) {
                        b17VarA = tv.a();
                        this.a = b17VarA;
                    }
                    b17VarA.f(f);
                    this.b = true;
                }
            }
            this.d = f;
        }
        if (!Intrinsics.b(this.c, od1Var)) {
            if (!e(od1Var)) {
                b17 b17VarA2 = this.a;
                if (od1Var == null) {
                    if (b17VarA2 != null) {
                        b17VarA2.i(null);
                    }
                    this.b = false;
                } else {
                    if (b17VarA2 == null) {
                        b17VarA2 = tv.a();
                        this.a = b17VarA2;
                    }
                    b17VarA2.i(od1Var);
                    this.b = true;
                }
            }
            this.c = od1Var;
        }
        LayoutDirection layoutDirection = h03Var.getLayoutDirection();
        if (this.e != layoutDirection) {
            f(layoutDirection);
            this.e = layoutDirection;
        }
        float fD = mm9.d(h03Var.c()) - mm9.d(j);
        float fB = mm9.b(h03Var.c()) - mm9.b(j);
        ((ab6) h03Var.o().a).I(0.0f, 0.0f, fD, fB);
        if (f > 0.0f && mm9.d(j) > 0.0f && mm9.b(j) > 0.0f) {
            if (this.b) {
                bp8 bp8VarB = gf8.b(vc7.b, bxb.b(mm9.d(j), mm9.b(j)));
                d01 d01VarY = h03Var.o().Y();
                b17 b17VarA3 = this.a;
                if (b17VarA3 == null) {
                    b17VarA3 = tv.a();
                    this.a = b17VarA3;
                }
                try {
                    d01VarY.d(bp8VarB, b17VarA3);
                    i(h03Var);
                    d01VarY.m();
                } catch (Throwable th) {
                    d01VarY.m();
                    throw th;
                }
            } else {
                i(h03Var);
            }
        }
        ((ab6) h03Var.o().a).I(-0.0f, -0.0f, -fD, -fB);
    }

    public abstract long h();

    public abstract void i(h03 h03Var);
}
