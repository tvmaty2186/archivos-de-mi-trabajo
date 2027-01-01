package androidx.compose.foundation.layout;

import defpackage.bs6;
import defpackage.cp5;
import defpackage.la6;
import defpackage.ma6;
import defpackage.po1;
import defpackage.uq7;
import defpackage.y73;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements la6 {
    public static final b b = new b(0);
    public static final b c = new b(1);
    public final /* synthetic */ int a;

    public /* synthetic */ b(int i2) {
        this.a = i2;
    }

    @Override // defpackage.la6
    public final y73 a(cp5 cp5Var, bs6 bs6Var, long j) {
        int i2 = this.a;
        cp5Var.getClass();
        switch (i2) {
            case 0:
                return ma6.n(cp5Var, po1.g(j), po1.f(j), new Function1<uq7, Unit>() { // from class: androidx.compose.foundation.layout.BoxKt$EmptyBoxMeasurePolicy$1$measure$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((uq7) obj);
                        return Unit.a;
                    }

                    public final void invoke(@NotNull uq7 uq7Var) {
                        uq7Var.getClass();
                    }
                });
            default:
                return ma6.n(cp5Var, po1.e(j) == po1.g(j) ? po1.e(j) : 0, po1.d(j) == po1.f(j) ? po1.d(j) : 0, new Function1<uq7, Unit>() { // from class: androidx.compose.foundation.layout.SpacerMeasurePolicy$measure$1$1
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
    }
}
