package androidx.compose.material;

import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import androidx.compose.foundation.layout.m;
import defpackage.al1;
import defpackage.bm6;
import defpackage.in7;
import defpackage.ju4;
import defpackage.kd1;
import defpackage.mk3;
import defpackage.mm9;
import defpackage.nk;
import defpackage.od1;
import defpackage.to8;
import defpackage.uj0;
import defpackage.un0;
import defpackage.wp1;
import defpackage.ya9;
import defpackage.za9;
import defpackage.zk1;
import defpackage.zl6;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f {
    public static final bm6 a = m.c(zl6.a, 24.0f);

    public static final void a(ju4 ju4Var, bm6 bm6Var, long j, al1 al1Var, int i2) {
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.O(-800853103);
        b(androidx.compose.ui.graphics.vector.c.d(ju4Var, dVar), null, bm6Var, j, dVar, (i2 & 112) | 8 | (i2 & 896) | (i2 & 7168), 0);
        dVar.p(false);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c0  */
    public static final void b(final androidx.compose.ui.graphics.painter.a aVar, final String str, bm6 bm6Var, long j, al1 al1Var, final int i2, final int i3) {
        od1 od1Var;
        bm6 bm6VarB;
        aVar.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(-1142959010);
        int i4 = i3 & 4;
        bm6 bm6Var2 = zl6.a;
        bm6 bm6Var3 = i4 != 0 ? bm6Var2 : bm6Var;
        final long jA = (i3 & 8) != 0 ? kd1.a(((kd1) dVar.j(d.a)).a, ((Number) dVar.j(c.a)).floatValue()) : j;
        if (kd1.b(jA, kd1.f3479i)) {
            od1Var = null;
        } else {
            od1Var = new od1(Build.VERSION.SDK_INT >= 29 ? un0.a.a(jA, 5) : new PorterDuffColorFilter(in7.I0(jA), nk.t(5)));
        }
        dVar.O(1547385429);
        if (str != null) {
            dVar.O(1157296644);
            boolean zE = dVar.e(str);
            Object objF = dVar.F();
            if (zE || objF == zk1.a) {
                objF = new Function1<za9, Unit>() { // from class: androidx.compose.material.IconKt$Icon$semantics$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(@NotNull za9 za9Var) {
                        za9Var.getClass();
                        ya9.a(za9Var, str);
                        ya9.b(za9Var, 5);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((za9) obj);
                        return Unit.a;
                    }
                };
                dVar.V(objF);
            }
            dVar.p(false);
            bm6VarB = androidx.compose.ui.semantics.b.b(bm6Var2, false, (Function1) objF);
        } else {
            bm6VarB = bm6Var2;
        }
        dVar.p(false);
        bm6Var3.getClass();
        Function1 function1 = androidx.compose.ui.platform.i.a;
        if (mm9.a(aVar.h(), mm9.c)) {
            bm6Var2 = a;
        } else {
            long jH = aVar.h();
            if (Float.isInfinite(mm9.d(jH)) && Float.isInfinite(mm9.b(jH))) {
                bm6Var2 = a;
            }
        }
        bm6 bm6VarW = bm6Var3.w(bm6Var2);
        uj0 uj0Var = mk3.l;
        bm6VarW.getClass();
        androidx.compose.foundation.layout.d.a(bm6VarW.w(new androidx.compose.ui.draw.b(aVar, uj0Var, wp1.b, od1Var, androidx.compose.ui.platform.i.a)).w(bm6VarB), dVar, 0);
        to8 to8VarR = dVar.r();
        if (to8VarR == null) {
            return;
        }
        final bm6 bm6Var4 = bm6Var3;
        to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.material.IconKt$Icon$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public final void invoke(@Nullable al1 al1Var2, int i5) {
                f.b(aVar, str, bm6Var4, jA, al1Var2, i2 | 1, i3);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((al1) obj, ((Number) obj2).intValue());
                return Unit.a;
            }
        };
    }
}
