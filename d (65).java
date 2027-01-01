package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.e;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.ab6;
import defpackage.al1;
import defpackage.am1;
import defpackage.ax2;
import defpackage.bx2;
import defpackage.ck6;
import defpackage.d01;
import defpackage.dc4;
import defpackage.fl1;
import defpackage.h03;
import defpackage.hl;
import defpackage.hya;
import defpackage.m0b;
import defpackage.mm9;
import defpackage.od1;
import defpackage.pz;
import defpackage.to8;
import defpackage.tv;
import defpackage.vc7;
import defpackage.w44;
import defpackage.xl1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends androidx.compose.ui.graphics.painter.a {
    public final ParcelableSnapshotMutableState g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ParcelableSnapshotMutableState f139h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f140i;
    public xl1 j;
    public final ParcelableSnapshotMutableState k;
    public float l;
    public od1 m;

    public d() {
        mm9 mm9Var = new mm9(mm9.b);
        ck6 ck6Var = ck6.e;
        this.g = e.f(mm9Var, ck6Var);
        this.f139h = e.f(Boolean.FALSE, ck6Var);
        b bVar = new b();
        bVar.e = new Function0<Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorPainter$vector$1$1
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m80invoke() {
                this.this$0.k.setValue(Boolean.TRUE);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m80invoke();
                return Unit.a;
            }
        };
        this.f140i = bVar;
        this.k = e.f(Boolean.TRUE, ck6Var);
        this.l = 1.0f;
    }

    @Override // androidx.compose.ui.graphics.painter.a
    public final boolean b(float f) {
        this.l = f;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.a
    public final boolean e(od1 od1Var) {
        this.m = od1Var;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.a
    public final long h() {
        return ((mm9) this.g.getValue()).a;
    }

    @Override // androidx.compose.ui.graphics.painter.a
    public final void i(h03 h03Var) {
        h03Var.getClass();
        od1 od1Var = this.m;
        b bVar = this.f140i;
        if (od1Var == null) {
            od1Var = (od1) bVar.f.getValue();
        }
        if (((Boolean) this.f139h.getValue()).booleanValue() && h03Var.getLayoutDirection() == LayoutDirection.Rtl) {
            long jS = h03Var.s();
            pz pzVarO = h03Var.o();
            long jA0 = pzVarO.a0();
            pzVarO.Y().o();
            d01 d01VarY = ((pz) ((ab6) pzVarO.a).b).Y();
            d01VarY.c(vc7.b(jS), vc7.c(jS));
            d01VarY.l();
            d01VarY.c(-vc7.b(jS), -vc7.c(jS));
            bVar.e(h03Var, this.l, od1Var);
            pzVarO.Y().m();
            pzVarO.o0(jA0);
        } else {
            bVar.e(h03Var, this.l, od1Var);
        }
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.k;
        if (((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue()) {
            parcelableSnapshotMutableState.setValue(Boolean.FALSE);
        }
    }

    public final void j(final String str, final float f, final float f2, final w44 w44Var, al1 al1Var, final int i2) {
        str.getClass();
        w44Var.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(1264894527);
        b bVar = this.f140i;
        bVar.getClass();
        dc4 dc4Var = bVar.b;
        dc4Var.getClass();
        dc4Var.f2611i = str;
        dc4Var.c();
        if (bVar.g != f) {
            bVar.g = f;
            bVar.c = true;
            bVar.e.invoke();
        }
        if (bVar.f137h != f2) {
            bVar.f137h = f2;
            bVar.c = true;
            bVar.e.invoke();
        }
        fl1 fl1VarX = tv.X(dVar);
        final xl1 am1Var = this.j;
        if (am1Var == null || am1Var.a()) {
            dc4Var.getClass();
            am1Var = new am1(fl1VarX, new m0b(dc4Var));
        }
        this.j = am1Var;
        am1Var.b(new androidx.compose.runtime.internal.a(-1916507005, true, new Function2<al1, Integer, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorPainter$composeVector$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public final void invoke(@Nullable al1 al1Var2, int i3) {
                if ((i3 & 11) == 2) {
                    androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var2;
                    if (dVar2.x()) {
                        dVar2.J();
                        return;
                    }
                }
                w44Var.invoke(Float.valueOf(this.f140i.g), Float.valueOf(this.f140i.f137h), al1Var2, 0);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((al1) obj, ((Number) obj2).intValue());
                return Unit.a;
            }
        }));
        hya.b(am1Var, new Function1<bx2, ax2>() { // from class: androidx.compose.ui.graphics.vector.VectorPainter$RenderVector$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final ax2 invoke(@NotNull bx2 bx2Var) {
                bx2Var.getClass();
                return new hl(am1Var, 4);
            }
        }, dVar);
        to8 to8VarR = dVar.r();
        if (to8VarR == null) {
            return;
        }
        to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorPainter$RenderVector$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public final void invoke(@Nullable al1 al1Var2, int i3) {
                this.$tmp0_rcvr.j(str, f, f2, w44Var, al1Var2, i2 | 1);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((al1) obj, ((Number) obj2).intValue());
                return Unit.a;
            }
        };
    }
}
