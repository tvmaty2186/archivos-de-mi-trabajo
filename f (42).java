package androidx.compose.animation;

import defpackage.av9;
import defpackage.bo3;
import defpackage.c05;
import defpackage.dn9;
import defpackage.fja;
import defpackage.ia6;
import defpackage.j2b;
import defpackage.jja;
import defpackage.l2c;
import defpackage.ma6;
import defpackage.uq7;
import defpackage.vq7;
import defpackage.w34;
import defpackage.xo5;
import defpackage.y73;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends xo5 {
    public final fja a;
    public final av9 b;
    public final av9 c;
    public final Function1 d;

    public f(fja fjaVar, av9 av9Var, av9 av9Var2) {
        fjaVar.getClass();
        av9Var.getClass();
        av9Var2.getClass();
        this.a = fjaVar;
        this.b = av9Var;
        this.c = av9Var2;
        this.d = new Function1<jja, bo3>() { // from class: androidx.compose.animation.SlideModifier$transitionSpec$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final bo3 invoke(@NotNull jja jjaVar) {
                jjaVar.getClass();
                EnterExitState enterExitState = EnterExitState.PreEnter;
                EnterExitState enterExitState2 = EnterExitState.Visible;
                if (jjaVar.a(enterExitState, enterExitState2)) {
                    if (this.this$0.b.getValue() == null) {
                        return c.d;
                    }
                    j2b.c();
                    return null;
                }
                if (!jjaVar.a(enterExitState2, EnterExitState.PostExit)) {
                    return c.d;
                }
                if (this.this$0.c.getValue() == null) {
                    return c.d;
                }
                j2b.c();
                return null;
            }
        };
    }

    @Override // defpackage.wo5
    public final y73 l(ma6 ma6Var, ia6 ia6Var, long j) {
        ma6Var.getClass();
        ia6Var.getClass();
        final vq7 vq7VarB = ia6Var.b(j);
        final long jA = w34.a(vq7VarB.a, vq7VarB.b);
        return ma6.n(ma6Var, vq7VarB.a, vq7VarB.b, new Function1<uq7, Unit>() { // from class: androidx.compose.animation.SlideModifier$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(@NotNull uq7 uq7Var) {
                uq7Var.getClass();
                final f fVar = this.this$0;
                fja fjaVar = fVar.a;
                Function1 function1 = fVar.d;
                final long j2 = jA;
                uq7.h(vq7VarB, ((c05) fjaVar.a(function1, new Function1<EnterExitState, c05>() { // from class: androidx.compose.animation.SlideModifier$measure$1$slideOffset$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* synthetic */ Object invoke(Object obj) {
                        return new c05(m17invokeBjo55l4((EnterExitState) obj));
                    }

                    /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                    public final long m17invokeBjo55l4(@NotNull EnterExitState enterExitState) {
                        enterExitState.getClass();
                        f fVar2 = fVar;
                        fVar2.getClass();
                        if (fVar2.b.getValue() != null) {
                            j2b.c();
                            return 0L;
                        }
                        long j3 = c05.b;
                        if (fVar2.c.getValue() != null) {
                            j2b.c();
                            return 0L;
                        }
                        int i2 = dn9.$EnumSwitchMapping$0[enterExitState.ordinal()];
                        if (i2 == 1 || i2 == 2 || i2 == 3) {
                            return j3;
                        }
                        l2c.g();
                        return 0L;
                    }
                }).getValue()).a, 0.0f, androidx.compose.ui.layout.d.a);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((uq7) obj);
                return Unit.a;
            }
        });
    }
}
