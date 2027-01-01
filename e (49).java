package androidx.compose.ui.layout;

import defpackage.ap5;
import defpackage.bs6;
import defpackage.cp5;
import defpackage.es6;
import defpackage.ia6;
import defpackage.ma6;
import defpackage.po1;
import defpackage.sa2;
import defpackage.uq7;
import defpackage.vq7;
import defpackage.y73;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends ap5 {
    public static final e a = new e();

    @Override // defpackage.la6
    public final y73 a(cp5 cp5Var, bs6 bs6Var, long j) {
        cp5Var.getClass();
        es6 es6Var = bs6Var.a;
        if (es6Var.i()) {
            return ma6.n(cp5Var, po1.g(j), po1.f(j), new Function1<uq7, Unit>() { // from class: androidx.compose.ui.layout.RootMeasurePolicy$measure$1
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
        if (es6Var.c == 1) {
            final vq7 vq7VarB = ((ia6) bs6Var.get(0)).b(j);
            return ma6.n(cp5Var, sa2.i(vq7VarB.a, j), sa2.h(vq7VarB.b, j), new Function1<uq7, Unit>() { // from class: androidx.compose.ui.layout.RootMeasurePolicy$measure$2
                {
                    super(1);
                }

                public final void invoke(@NotNull uq7 uq7Var) {
                    uq7Var.getClass();
                    uq7.f(uq7Var, vq7VarB);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((uq7) obj);
                    return Unit.a;
                }
            });
        }
        final ArrayList arrayList = new ArrayList(es6Var.c);
        int i2 = es6Var.c;
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(((ia6) bs6Var.get(i3)).b(j));
        }
        int size = arrayList.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            vq7 vq7Var = (vq7) arrayList.get(i4);
            iMax = Math.max(vq7Var.a, iMax);
            iMax2 = Math.max(vq7Var.b, iMax2);
        }
        return ma6.n(cp5Var, sa2.i(iMax, j), sa2.h(iMax2, j), new Function1<uq7, Unit>() { // from class: androidx.compose.ui.layout.RootMeasurePolicy$measure$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public final void invoke(@NotNull uq7 uq7Var) {
                uq7Var.getClass();
                List<vq7> list = arrayList;
                int size2 = list.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    uq7.f(uq7Var, list.get(i5));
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
