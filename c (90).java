package androidx.compose.foundation.layout;

import defpackage.bs6;
import defpackage.cp5;
import defpackage.d12;
import defpackage.es6;
import defpackage.ia6;
import defpackage.j2b;
import defpackage.kj;
import defpackage.la6;
import defpackage.lr0;
import defpackage.ma6;
import defpackage.po1;
import defpackage.sa2;
import defpackage.uj0;
import defpackage.uq7;
import defpackage.vq7;
import defpackage.y73;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements la6 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ uj0 b;

    public c(boolean z, uj0 uj0Var) {
        this.a = z;
        this.b = uj0Var;
    }

    @Override // defpackage.la6
    public final y73 a(final cp5 cp5Var, final bs6 bs6Var, long j) {
        long j2;
        long jA;
        final int iG;
        final int iF;
        final vq7 vq7VarB;
        cp5Var.getClass();
        es6 es6Var = bs6Var.a;
        if (es6Var.i()) {
            return ma6.n(cp5Var, po1.g(j), po1.f(j), new Function1<uq7, Unit>() { // from class: androidx.compose.foundation.layout.BoxKt$boxMeasurePolicy$1$measure$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((uq7) obj);
                    return Unit.a;
                }

                public final void invoke(@NotNull uq7 uq7Var) {
                    uq7Var.getClass();
                }
            });
        }
        if (this.a) {
            j2 = j;
            jA = j2;
        } else {
            j2 = j;
            jA = po1.a(0, 0, j2);
        }
        int i2 = es6Var.c;
        final uj0 uj0Var = this.b;
        if (i2 == 1) {
            final ia6 ia6Var = (ia6) bs6Var.get(0);
            Object objA = ia6Var.a();
            lr0 lr0Var = objA instanceof lr0 ? (lr0) objA : null;
            if (lr0Var != null ? lr0Var.d : false) {
                iG = po1.g(j2);
                iF = po1.f(j2);
                vq7VarB = ia6Var.b(d12.w(po1.g(j2), po1.f(j2)));
            } else {
                vq7VarB = ia6Var.b(jA);
                iG = Math.max(po1.g(j2), vq7VarB.a);
                iF = Math.max(po1.f(j2), vq7VarB.b);
            }
            return ma6.n(cp5Var, iG, iF, new Function1<uq7, Unit>() { // from class: androidx.compose.foundation.layout.BoxKt$boxMeasurePolicy$1$measure$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void invoke(@NotNull uq7 uq7Var) {
                    uq7Var.getClass();
                    d.b(uq7Var, vq7VarB, ia6Var, ((cp5) cp5Var).a.q, iG, iF, uj0Var);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((uq7) obj);
                    return Unit.a;
                }
            });
        }
        final vq7[] vq7VarArr = new vq7[i2];
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = po1.g(j);
        final Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        ref$IntRef2.element = po1.f(j);
        int i3 = es6Var.c;
        boolean z = false;
        for (int i4 = 0; i4 < i3; i4++) {
            ia6 ia6Var2 = (ia6) bs6Var.get(i4);
            Object objA2 = ia6Var2.a();
            lr0 lr0Var2 = objA2 instanceof lr0 ? (lr0) objA2 : null;
            if (lr0Var2 != null ? lr0Var2.d : false) {
                z = true;
            } else {
                vq7 vq7VarB2 = ia6Var2.b(jA);
                vq7VarArr[i4] = vq7VarB2;
                ref$IntRef.element = Math.max(ref$IntRef.element, vq7VarB2.a);
                ref$IntRef2.element = Math.max(ref$IntRef2.element, vq7VarB2.b);
            }
        }
        if (z) {
            int i5 = ref$IntRef.element;
            int i6 = i5 != Integer.MAX_VALUE ? i5 : 0;
            int i7 = ref$IntRef2.element;
            long jA2 = sa2.a(i6, i5, i7 != Integer.MAX_VALUE ? i7 : 0, i7);
            int i8 = es6Var.c;
            for (int i9 = 0; i9 < i8; i9++) {
                ia6 ia6Var3 = (ia6) bs6Var.get(i9);
                Object objA3 = ia6Var3.a();
                lr0 lr0Var3 = objA3 instanceof lr0 ? (lr0) objA3 : null;
                if (lr0Var3 != null ? lr0Var3.d : false) {
                    vq7VarArr[i9] = ia6Var3.b(jA2);
                }
            }
        }
        return ma6.n(cp5Var, ref$IntRef.element, ref$IntRef2.element, new Function1<uq7, Unit>() { // from class: androidx.compose.foundation.layout.BoxKt$boxMeasurePolicy$1$measure$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public final void invoke(@NotNull uq7 uq7Var) {
                uq7Var.getClass();
                vq7[] vq7VarArr2 = vq7VarArr;
                List<ia6> list = bs6Var;
                ma6 ma6Var = cp5Var;
                Ref$IntRef ref$IntRef3 = ref$IntRef;
                Ref$IntRef ref$IntRef4 = ref$IntRef2;
                kj kjVar = uj0Var;
                int length = vq7VarArr2.length;
                int i10 = 0;
                int i11 = 0;
                while (i11 < length) {
                    vq7 vq7Var = vq7VarArr2[i11];
                    int i12 = i10 + 1;
                    if (vq7Var == null) {
                        j2b.o("null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
                        return;
                    } else {
                        d.b(uq7Var, vq7Var, list.get(i10), ((cp5) ma6Var).a.q, ref$IntRef3.element, ref$IntRef4.element, kjVar);
                        i11++;
                        i10 = i12;
                    }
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
