package androidx.compose.animation;

import androidx.compose.ui.unit.LayoutDirection;
import defpackage.av9;
import defpackage.bo3;
import defpackage.c05;
import defpackage.d41;
import defpackage.fja;
import defpackage.ia6;
import defpackage.j05;
import defpackage.jg3;
import defpackage.jja;
import defpackage.kj;
import defpackage.l2c;
import defpackage.ma6;
import defpackage.r34;
import defpackage.uj0;
import defpackage.uq7;
import defpackage.vq7;
import defpackage.w34;
import defpackage.xo5;
import defpackage.y73;
import defpackage.zr6;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends xo5 {
    public final fja a;
    public final fja b;
    public final av9 c;
    public final av9 d;
    public final zr6 e;
    public kj f;
    public final Function1 g;

    public d(fja fjaVar, fja fjaVar2, av9 av9Var, av9 av9Var2, zr6 zr6Var) {
        fjaVar.getClass();
        fjaVar2.getClass();
        av9Var.getClass();
        av9Var2.getClass();
        this.a = fjaVar;
        this.b = fjaVar2;
        this.c = av9Var;
        this.d = av9Var2;
        this.e = zr6Var;
        this.g = new Function1<jja, bo3>() { // from class: androidx.compose.animation.ExpandShrinkModifier$sizeTransitionSpec$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final bo3 invoke(@NotNull jja jjaVar) {
                jjaVar.getClass();
                EnterExitState enterExitState = EnterExitState.PreEnter;
                EnterExitState enterExitState2 = EnterExitState.Visible;
                bo3 bo3Var = null;
                if (jjaVar.a(enterExitState, enterExitState2)) {
                    d41 d41Var = (d41) this.this$0.c.getValue();
                    if (d41Var != null) {
                        bo3Var = d41Var.c;
                    }
                } else if (jjaVar.a(enterExitState2, EnterExitState.PostExit)) {
                    d41 d41Var2 = (d41) this.this$0.d.getValue();
                    if (d41Var2 != null) {
                        bo3Var = d41Var2.c;
                    }
                } else {
                    bo3Var = c.e;
                }
                return bo3Var == null ? c.e : bo3Var;
            }
        };
    }

    @Override // defpackage.wo5
    public final y73 l(ma6 ma6Var, ia6 ia6Var, long j) {
        final long jA;
        ma6Var.getClass();
        ia6Var.getClass();
        final vq7 vq7VarB = ia6Var.b(j);
        final long jA2 = w34.a(vq7VarB.a, vq7VarB.b);
        long j2 = ((j05) this.a.a(this.g, new Function1<EnterExitState, j05>() { // from class: androidx.compose.animation.ExpandShrinkModifier$measure$currentSize$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return new j05(m15invokeYEO4UFw((EnterExitState) obj));
            }

            /* JADX INFO: renamed from: invoke-YEO4UFw, reason: not valid java name */
            public final long m15invokeYEO4UFw(@NotNull EnterExitState enterExitState) {
                enterExitState.getClass();
                d dVar = this.this$0;
                long j3 = jA2;
                dVar.getClass();
                d41 d41Var = (d41) dVar.c.getValue();
                long j4 = d41Var != null ? ((j05) d41Var.b.invoke(new j05(j3))).a : j3;
                d41 d41Var2 = (d41) dVar.d.getValue();
                long j5 = d41Var2 != null ? ((j05) d41Var2.b.invoke(new j05(j3))).a : j3;
                int i2 = jg3.$EnumSwitchMapping$0[enterExitState.ordinal()];
                if (i2 == 1) {
                    return j3;
                }
                if (i2 == 2) {
                    return j4;
                }
                if (i2 == 3) {
                    return j5;
                }
                l2c.g();
                return 0L;
            }
        }).getValue()).a;
        final long j3 = ((c05) this.b.a(new Function1<jja, bo3>() { // from class: androidx.compose.animation.ExpandShrinkModifier$measure$offsetDelta$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final bo3 invoke(@NotNull jja jjaVar) {
                jjaVar.getClass();
                return c.d;
            }
        }, new Function1<EnterExitState, c05>() { // from class: androidx.compose.animation.ExpandShrinkModifier$measure$offsetDelta$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return new c05(m16invokeBjo55l4((EnterExitState) obj));
            }

            /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
            public final long m16invokeBjo55l4(@NotNull EnterExitState enterExitState) {
                enterExitState.getClass();
                d dVar = this.this$0;
                long j4 = jA2;
                zr6 zr6Var = dVar.e;
                if (dVar.f == null) {
                    return c05.b;
                }
                if (zr6Var.getValue() == null) {
                    return c05.b;
                }
                if (Intrinsics.b(dVar.f, zr6Var.getValue())) {
                    return c05.b;
                }
                int i2 = jg3.$EnumSwitchMapping$0[enterExitState.ordinal()];
                if (i2 == 1) {
                    return c05.b;
                }
                if (i2 == 2) {
                    return c05.b;
                }
                if (i2 != 3) {
                    l2c.g();
                    return 0L;
                }
                d41 d41Var = (d41) dVar.d.getValue();
                if (d41Var == null) {
                    return c05.b;
                }
                long j5 = ((j05) d41Var.b.invoke(new j05(j4))).a;
                Object value = zr6Var.getValue();
                value.getClass();
                LayoutDirection layoutDirection = LayoutDirection.Ltr;
                long jA3 = ((uj0) ((kj) value)).a(j4, j5, layoutDirection);
                kj kjVar = dVar.f;
                kjVar.getClass();
                long jA4 = ((uj0) kjVar).a(j4, j5, layoutDirection);
                int i3 = c05.c;
                return r34.d(((int) (jA3 >> 32)) - ((int) (jA4 >> 32)), ((int) (jA3 & 4294967295L)) - ((int) (jA4 & 4294967295L)));
            }
        }).getValue()).a;
        kj kjVar = this.f;
        if (kjVar != null) {
            jA = ((uj0) kjVar).a(jA2, j2, LayoutDirection.Ltr);
        } else {
            jA = c05.b;
        }
        return ma6.n(ma6Var, (int) (j2 >> 32), (int) (j2 & 4294967295L), new Function1<uq7, Unit>() { // from class: androidx.compose.animation.ExpandShrinkModifier$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(@NotNull uq7 uq7Var) {
                uq7Var.getClass();
                vq7 vq7Var = vq7VarB;
                long j4 = jA;
                int i2 = c05.c;
                long j5 = j3;
                uq7.a(vq7Var, ((int) (j4 >> 32)) + ((int) (j5 >> 32)), ((int) (j4 & 4294967295L)) + ((int) (j5 & 4294967295L)), 0.0f);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((uq7) obj);
                return Unit.a;
            }
        });
    }
}
