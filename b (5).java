package coil.compose;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.j;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.al1;
import defpackage.bm6;
import defpackage.ck6;
import defpackage.d94;
import defpackage.ds8;
import defpackage.f6c;
import defpackage.j7b;
import defpackage.jm9;
import defpackage.ju4;
import defpackage.jx6;
import defpackage.kj;
import defpackage.mk3;
import defpackage.mn8;
import defpackage.od1;
import defpackage.rm9;
import defpackage.to8;
import defpackage.tt4;
import defpackage.uya;
import defpackage.vs4;
import defpackage.vt4;
import defpackage.wl;
import defpackage.wp1;
import defpackage.xe2;
import defpackage.xk1;
import defpackage.xp1;
import defpackage.ya9;
import defpackage.za9;
import defpackage.zg0;
import defpackage.zk1;
import defpackage.zl6;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static final void a(final Object obj, final String str, bm6 bm6Var, Function1 function1, Function1 function2, kj kjVar, xp1 xp1Var, float f, od1 od1Var, int i2, al1 al1Var, int i3, final int i4) {
        final int i5;
        final Function1 function3;
        int i6;
        int i7;
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(-941517612);
        final bm6 bm6Var2 = (i4 & 4) != 0 ? zl6.a : bm6Var;
        if ((i4 & 8) != 0) {
            i5 = i3;
            i6 = i5 & (-7169);
            function3 = e.v;
        } else {
            i5 = i3;
            function3 = function1;
            i6 = i5;
        }
        Function1 function4 = (i4 & 16) != 0 ? null : function2;
        kj kjVar2 = (i4 & 32) != 0 ? mk3.l : kjVar;
        xp1 xp1Var2 = (i4 & 64) != 0 ? wp1.b : xp1Var;
        float f2 = (i4 & 128) != 0 ? 1.0f : f;
        od1 od1Var2 = (i4 & 256) != 0 ? null : od1Var;
        if ((i4 & 512) != 0) {
            i6 &= -1879048193;
            i7 = 1;
        } else {
            i7 = i2;
        }
        vs4 vs4VarL = (vs4) dVar.j(i.a);
        if (vs4VarL == null) {
            vs4VarL = ds8.l((Context) dVar.j(AndroidCompositionLocals_androidKt.b));
        }
        int i8 = i6 << 3;
        b(obj, str, vs4VarL, bm6Var2, function3, function4, kjVar2, xp1Var2, f2, od1Var2, i7, dVar, (i6 & 112) | 520 | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8) | (234881024 & i8) | (i8 & 1879048192), (i6 >> 27) & 14, 0);
        final Function1 function5 = function4;
        to8 to8VarR = dVar.r();
        if (to8VarR == null) {
            return;
        }
        final kj kjVar3 = kjVar2;
        final xp1 xp1Var3 = xp1Var2;
        final float f3 = f2;
        final od1 od1Var3 = od1Var2;
        final int i9 = i7;
        to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: coil.compose.SingletonAsyncImageKt$AsyncImage$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            public final void invoke(@Nullable al1 al1Var2, int i10) {
                b.a(obj, str, bm6Var2, function3, function5, kjVar3, xp1Var3, f3, od1Var3, i9, al1Var2, i5 | 1, i4);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                invoke((al1) obj2, ((Number) obj3).intValue());
                return Unit.a;
            }
        };
    }

    public static final void b(final Object obj, final String str, final vs4 vs4Var, bm6 bm6Var, Function1 function1, Function1 function2, kj kjVar, xp1 xp1Var, float f, od1 od1Var, int i2, al1 al1Var, final int i3, final int i4, final int i5) {
        vt4 vt4VarA;
        rm9 mn8Var;
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(-2030202961);
        final bm6 bm6Var2 = (i5 & 8) != 0 ? zl6.a : bm6Var;
        final Function1 function3 = (i5 & 16) != 0 ? e.v : function1;
        Function1 function4 = (i5 & 32) != 0 ? null : function2;
        final kj kjVar2 = (i5 & 64) != 0 ? mk3.l : kjVar;
        final xp1 xp1Var2 = (i5 & 128) != 0 ? wp1.b : xp1Var;
        final float f2 = (i5 & 256) != 0 ? 1.0f : f;
        final od1 od1Var2 = (i5 & 512) != 0 ? null : od1Var;
        final int i6 = (i5 & 1024) != 0 ? 1 : i2;
        int i7 = uya.b;
        if (obj instanceof vt4) {
            vt4VarA = (vt4) obj;
        } else {
            tt4 tt4Var = new tt4((Context) dVar.j(AndroidCompositionLocals_androidKt.b));
            tt4Var.c = obj;
            vt4VarA = tt4Var.a();
        }
        dVar.O(402368983);
        rm9 rm9Var = vt4VarA.y.a;
        ck6 ck6Var = zk1.a;
        if (rm9Var == null) {
            if (Intrinsics.b(xp1Var2, wp1.d)) {
                jm9 jm9Var = jm9.c;
                mn8Var = new mn8();
            } else {
                dVar.O(-492369756);
                Object objF = dVar.F();
                if (objF == ck6Var) {
                    objF = new g();
                    dVar.V(objF);
                }
                dVar.p(false);
                mn8Var = (rm9) objF;
            }
            tt4 tt4VarA = vt4.a(vt4VarA);
            tt4VarA.m = mn8Var;
            tt4VarA.o = null;
            tt4VarA.p = null;
            tt4VarA.q = null;
            vt4VarA = tt4VarA.a();
        }
        dVar.p(false);
        int i8 = i3 >> 9;
        int i9 = i8 & 57344;
        dVar.O(-2020614074);
        Object obj2 = vt4VarA.b;
        if (obj2 instanceof tt4) {
            zg0.p("Unsupported type: ImageRequest.Builder. Did you forget to call ImageRequest.Builder.build()?");
            return;
        }
        if (obj2 instanceof wl) {
            f6c.O("ImageBitmap");
            throw null;
        }
        if (obj2 instanceof ju4) {
            f6c.O("ImageVector");
            throw null;
        }
        if (obj2 instanceof androidx.compose.ui.graphics.painter.a) {
            f6c.O("Painter");
            throw null;
        }
        if (vt4VarA.c != null) {
            zg0.p("request.target must be null.");
            return;
        }
        dVar.O(-492369756);
        Object objF2 = dVar.F();
        if (objF2 == ck6Var) {
            objF2 = new e(vt4VarA, vs4Var);
            dVar.V(objF2);
        }
        dVar.p(false);
        e eVar = (e) objF2;
        eVar.n = function3;
        eVar.o = function4;
        eVar.p = xp1Var2;
        eVar.q = i6;
        eVar.r = ((Boolean) dVar.j(j.a)).booleanValue();
        eVar.u.setValue(vs4Var);
        eVar.t.setValue(vt4VarA);
        eVar.a();
        dVar.p(false);
        rm9 rm9Var2 = vt4VarA.v;
        c(rm9Var2 instanceof g ? bm6Var2.w((bm6) rm9Var2) : bm6Var2, eVar, str, kjVar2, xp1Var2, f2, od1Var2, dVar, ((i3 << 3) & 896) | (i8 & 7168) | i9 | (458752 & i8) | (i8 & 3670016));
        to8 to8VarR = dVar.r();
        if (to8VarR == null) {
            return;
        }
        final Function1 function5 = function4;
        to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: coil.compose.AsyncImageKt$AsyncImage$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            public final void invoke(@Nullable al1 al1Var2, int i10) {
                b.b(obj, str, vs4Var, bm6Var2, function3, function5, kjVar2, xp1Var2, f2, od1Var2, i6, al1Var2, i3 | 1, i4, i5);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                invoke((al1) obj3, ((Number) obj4).intValue());
                return Unit.a;
            }
        };
    }

    public static final void c(final bm6 bm6Var, final androidx.compose.ui.graphics.painter.a aVar, final String str, final kj kjVar, final xp1 xp1Var, final float f, final od1 od1Var, al1 al1Var, final int i2) {
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(10290533);
        bm6 bm6VarW = jx6.j(str != null ? androidx.compose.ui.semantics.b.b(bm6Var, false, new Function1<za9, Unit>() { // from class: coil.compose.AsyncImageKt$contentDescription$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(@NotNull za9 za9Var) {
                ya9.a(za9Var, str);
                ya9.b(za9Var, 5);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((za9) obj);
                return Unit.a;
            }
        }) : bm6Var).w(new h(aVar, kjVar, xp1Var, f, od1Var));
        dVar.O(544976794);
        xe2 xe2Var = (xe2) dVar.j(androidx.compose.ui.platform.h.e);
        LayoutDirection layoutDirection = (LayoutDirection) dVar.j(androidx.compose.ui.platform.h.k);
        j7b j7bVar = (j7b) dVar.j(androidx.compose.ui.platform.h.o);
        bm6 bm6VarB = androidx.compose.ui.b.b(dVar, bm6VarW);
        xk1.Y8.getClass();
        final Function0 function0 = androidx.compose.ui.node.a.b;
        dVar.O(1405779621);
        dVar.Q();
        if (dVar.O) {
            dVar.k(new Function0<xk1>() { // from class: coil.compose.AsyncImageKt$Content$$inlined$Layout$1
                {
                    super(0);
                }

                /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, xk1] */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final xk1 invoke() {
                    return function0.invoke();
                }
            });
        } else {
            dVar.Y();
        }
        dVar.x = false;
        d94.O(dVar, a.a, androidx.compose.ui.node.a.e);
        d94.O(dVar, xe2Var, androidx.compose.ui.node.a.d);
        d94.O(dVar, layoutDirection, androidx.compose.ui.node.a.f);
        d94.O(dVar, j7bVar, androidx.compose.ui.node.a.g);
        d94.O(dVar, bm6VarB, androidx.compose.ui.node.a.c);
        dVar.o();
        dVar.p(true);
        dVar.p(false);
        dVar.p(false);
        to8 to8VarR = dVar.r();
        if (to8VarR == null) {
            return;
        }
        to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: coil.compose.AsyncImageKt$Content$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public final void invoke(@Nullable al1 al1Var2, int i3) {
                b.c(bm6Var, aVar, str, kjVar, xp1Var, f, od1Var, al1Var2, i2 | 1);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((al1) obj, ((Number) obj2).intValue());
                return Unit.a;
            }
        };
    }
}
