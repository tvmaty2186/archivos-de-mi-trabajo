package androidx.compose.ui.draw;

import androidx.compose.runtime.d;
import androidx.compose.ui.platform.i;
import defpackage.al1;
import defpackage.bm6;
import defpackage.d03;
import defpackage.e03;
import defpackage.h83;
import defpackage.hy8;
import defpackage.jna;
import defpackage.nx0;
import defpackage.pb4;
import defpackage.qb4;
import defpackage.u44;
import defpackage.zg9;
import defpackage.zk1;
import defpackage.zl6;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final bm6 a(bm6 bm6Var, Function1 function1) {
        bm6Var.getClass();
        function1.getClass();
        return bm6Var.w(new d03(function1, i.a));
    }

    public static final bm6 b(final Function1 function1) {
        return androidx.compose.ui.b.a(zl6.a, i.a, new u44() { // from class: androidx.compose.ui.draw.DrawModifierKt$drawWithCache$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            @NotNull
            public final bm6 invoke(@NotNull bm6 bm6Var, @Nullable al1 al1Var, int i2) {
                bm6Var.getClass();
                d dVar = (d) al1Var;
                dVar.O(-1689569019);
                dVar.O(-492369756);
                Object objF = dVar.F();
                Object obj = objF;
                if (objF == zk1.a) {
                    nx0 nx0Var = new nx0();
                    nx0Var.a = h83.a;
                    dVar.V(nx0Var);
                    obj = nx0Var;
                }
                dVar.p(false);
                bm6 bm6VarW = bm6Var.w(new e03((nx0) obj, function1));
                dVar.p(false);
                return bm6VarW;
            }

            @Override // defpackage.u44
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((bm6) obj, (al1) obj2, ((Number) obj3).intValue());
            }
        });
    }

    public static bm6 c(bm6 bm6Var, final float f, final zg9 zg9Var) {
        final long j = qb4.a;
        bm6Var.getClass();
        zg9Var.getClass();
        if (Float.compare(f, 0.0f) <= 0) {
            return bm6Var;
        }
        final boolean z = false;
        return i.a(bm6Var, i.a, jna.E(zl6.a, new Function1<pb4, Unit>() { // from class: androidx.compose.ui.draw.ShadowKt$shadow$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(@NotNull pb4 pb4Var) {
                pb4Var.getClass();
                hy8 hy8Var = (hy8) pb4Var;
                hy8Var.d = hy8Var.k.getDensity() * f;
                zg9 zg9Var2 = zg9Var;
                zg9Var2.getClass();
                hy8Var.f2973i = zg9Var2;
                hy8Var.j = z;
                hy8Var.e = j;
                hy8Var.f = j;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((pb4) obj);
                return Unit.a;
            }
        }));
    }
}
