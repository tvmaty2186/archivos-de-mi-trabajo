package androidx.compose.foundation.text;

import defpackage.bm6;
import defpackage.bp8;
import defpackage.bxb;
import defpackage.d01;
import defpackage.eq6;
import defpackage.gf8;
import defpackage.h03;
import defpackage.jna;
import defpackage.l43;
import defpackage.maa;
import defpackage.no5;
import defpackage.raa;
import defpackage.sr8;
import defpackage.vc7;
import defpackage.w34;
import defpackage.wq9;
import defpackage.xaa;
import defpackage.zl6;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements sr8 {
    public final d a;
    public final b b = new b(this);
    public final bm6 c;
    public bm6 d;
    public bm6 e;

    public c(d dVar) {
        this.a = dVar;
        zl6 zl6Var = zl6.a;
        this.c = w34.B(androidx.compose.ui.draw.a.a(jna.F(zl6Var, null, 65535), new Function1<h03, Unit>() { // from class: androidx.compose.foundation.text.TextController$drawTextAndSelectionBehind$1
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x004a  */
            public final void invoke(@NotNull h03 h03Var) {
                boolean z;
                h03Var.getClass();
                d dVar2 = this.this$0.a;
                raa raaVar = dVar2.c;
                if (raaVar != null) {
                    eq6 eq6Var = raaVar.b;
                    dVar2.d.getValue();
                    Unit unit = Unit.a;
                    d01 d01VarY = h03Var.o().Y();
                    d01VarY.getClass();
                    long j = raaVar.c;
                    maa maaVar = raaVar.a;
                    float f = (int) (j >> 32);
                    if (f < eq6Var.d || eq6Var.c || ((int) (j & 4294967295L)) < eq6Var.e) {
                        z = maaVar.f == 1;
                    }
                    boolean z2 = z;
                    if (z2) {
                        bp8 bp8VarB = gf8.b(vc7.b, bxb.b(f, (int) (j & 4294967295L)));
                        d01VarY.o();
                        d01VarY.b(bp8VarB.a, bp8VarB.b, bp8VarB.c, bp8VarB.d, 1);
                    }
                    try {
                        xaa xaaVar = maaVar.b;
                        wq9 wq9Var = xaaVar.a;
                        wq9 wq9Var2 = xaaVar.a;
                        wq9Var.a.getClass();
                        eq6Var.a(d01VarY, wq9Var2.a.a(), wq9Var2.n, wq9Var2.m);
                    } finally {
                        if (z2) {
                            d01VarY.m();
                        }
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((h03) obj);
                return Unit.a;
            }
        }), new Function1<no5, Unit>() { // from class: androidx.compose.foundation.text.TextController$coreModifiers$1
            {
                super(1);
            }

            public final void invoke(@NotNull no5 no5Var) {
                no5Var.getClass();
                d dVar2 = this.this$0.a;
                l43 l43Var = androidx.compose.foundation.text.selection.a.a;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((no5) obj);
                return Unit.a;
            }
        });
        this.d = androidx.compose.ui.semantics.b.b(zl6Var, false, new TextController$createSemanticsModifierFor$1(dVar.a.a, this));
        this.e = zl6Var;
    }

    @Override // defpackage.sr8
    public final void a() {
    }

    @Override // defpackage.sr8
    public final void c() {
    }

    @Override // defpackage.sr8
    public final void d() {
    }
}
