package androidx.compose.foundation;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.runtime.e;
import androidx.compose.ui.focus.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.h;
import androidx.compose.ui.platform.i;
import defpackage.ab6;
import defpackage.al1;
import defpackage.au3;
import defpackage.aw9;
import defpackage.ax2;
import defpackage.bm6;
import defpackage.bx2;
import defpackage.bxb;
import defpackage.ck6;
import defpackage.cm;
import defpackage.e91;
import defpackage.e94;
import defpackage.ep5;
import defpackage.f01;
import defpackage.f6c;
import defpackage.f72;
import defpackage.f91;
import defpackage.g03;
import defpackage.gs1;
import defpackage.gx4;
import defpackage.gz9;
import defpackage.h03;
import defpackage.h91;
import defpackage.hx4;
import defpackage.hya;
import defpackage.i03;
import defpackage.ix4;
import defpackage.jp1;
import defpackage.jx6;
import defpackage.kq0;
import defpackage.kr6;
import defpackage.ks7;
import defpackage.ku3;
import defpackage.l2c;
import defpackage.lb0;
import defpackage.lr6;
import defpackage.lu0;
import defpackage.mm9;
import defpackage.mz8;
import defpackage.nx0;
import defpackage.o09;
import defpackage.o3;
import defpackage.oy4;
import defpackage.py4;
import defpackage.pz;
import defpackage.qb8;
import defpackage.qy4;
import defpackage.rl5;
import defpackage.rq0;
import defpackage.sa9;
import defpackage.ss0;
import defpackage.ta9;
import defpackage.te6;
import defpackage.to8;
import defpackage.tq8;
import defpackage.u44;
import defpackage.vc7;
import defpackage.w34;
import defpackage.wl5;
import defpackage.wm3;
import defpackage.ya9;
import defpackage.yh7;
import defpackage.yt3;
import defpackage.yz2;
import defpackage.za9;
import defpackage.zg9;
import defpackage.zh7;
import defpackage.zk1;
import defpackage.zl6;
import defpackage.zr6;
import defpackage.zt3;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final void a(final bm6 bm6Var, final Function1 function1, al1 al1Var, final int i2) {
        int i3;
        bm6Var.getClass();
        function1.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(-932836462);
        if ((i2 & 14) == 0) {
            i3 = (dVar.e(bm6Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= dVar.e(function1) ? 32 : 16;
        }
        if ((i3 & 91) == 18 && dVar.x()) {
            dVar.J();
        } else {
            w34.c(dVar, androidx.compose.ui.draw.a.a(bm6Var, function1));
        }
        to8 to8VarR = dVar.r();
        if (to8VarR == null) {
            return;
        }
        to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.foundation.CanvasKt$Canvas$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((al1) obj, ((Number) obj2).intValue());
                return Unit.a;
            }

            public final void invoke(@Nullable al1 al1Var2, int i4) {
                a.a(bm6Var, function1, al1Var2, i2 | 1);
            }
        };
    }

    public static final void b(final kr6 kr6Var, final zr6 zr6Var, al1 al1Var, final int i2) {
        int i3;
        kr6Var.getClass();
        zr6Var.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(1761107222);
        if ((i2 & 14) == 0) {
            i3 = (dVar.e(kr6Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= dVar.e(zr6Var) ? 32 : 16;
        }
        if ((i3 & 91) == 18 && dVar.x()) {
            dVar.J();
        } else {
            dVar.O(511388516);
            boolean zE = dVar.e(zr6Var) | dVar.e(kr6Var);
            Object objF = dVar.F();
            if (zE || objF == zk1.a) {
                objF = new Function1<bx2, ax2>() { // from class: androidx.compose.foundation.ClickableKt$PressedInteractionSourceDisposableEffect$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final ax2 invoke(@NotNull bx2 bx2Var) {
                        bx2Var.getClass();
                        return new e91(kr6Var, zr6Var, 0);
                    }
                };
                dVar.V(objF);
            }
            dVar.p(false);
            hya.b(kr6Var, (Function1) objF, dVar);
        }
        to8 to8VarR = dVar.r();
        if (to8VarR == null) {
            return;
        }
        to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.foundation.ClickableKt$PressedInteractionSourceDisposableEffect$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((al1) obj, ((Number) obj2).intValue());
                return Unit.a;
            }

            public final void invoke(@Nullable al1 al1Var2, int i4) {
                a.b(kr6Var, zr6Var, al1Var2, i2 | 1);
            }
        };
    }

    public static final bm6 c(rq0 rq0Var, final zg9 zg9Var) {
        rq0Var.getClass();
        zg9Var.getClass();
        final float f = rq0Var.a;
        final ss0 ss0Var = rq0Var.b;
        return androidx.compose.ui.b.a(zl6.a, i.a, new u44() { // from class: androidx.compose.foundation.BorderKt$border$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @NotNull
            public final bm6 invoke(@NotNull bm6 bm6Var, @Nullable al1 al1Var, int i2) {
                bm6Var.getClass();
                androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
                dVar.O(-1498088849);
                dVar.O(-492369756);
                Object objF = dVar.F();
                if (objF == zk1.a) {
                    objF = new tq8();
                    dVar.V(objF);
                }
                dVar.p(false);
                final tq8 tq8Var = (tq8) objF;
                final float f2 = f;
                final zg9 zg9Var2 = zg9Var;
                final ss0 ss0Var2 = ss0Var;
                bm6 bm6VarW = bm6Var.w(androidx.compose.ui.draw.a.b(new Function1<nx0, g03>() { // from class: androidx.compose.foundation.BorderKt$border$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final g03 invoke(@NotNull nx0 nx0Var) {
                        float fCeil;
                        nx0Var.getClass();
                        if (nx0Var.getDensity() * f2 < 0.0f || mm9.c(nx0Var.a.c()) <= 0.0f) {
                            return nx0Var.a(new Function1<jp1, Unit>() { // from class: androidx.compose.foundation.BorderKt$drawContentWithoutBorder$1
                                public final void invoke(@NotNull jp1 jp1Var) {
                                    jp1Var.getClass();
                                    ((ep5) jp1Var).a();
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((jp1) obj);
                                    return Unit.a;
                                }
                            });
                        }
                        if (yz2.a(f2, 0.0f)) {
                            fCeil = 1.0f;
                        } else {
                            fCeil = (float) Math.ceil(nx0Var.getDensity() * f2);
                        }
                        final float fMin = Math.min(fCeil, (float) Math.ceil(mm9.c(nx0Var.a.c()) / 2.0f));
                        final float f3 = fMin / 2.0f;
                        final long jC = lu0.c(f3, f3);
                        final long jB = bxb.b(mm9.d(nx0Var.a.c()) - fMin, mm9.b(nx0Var.a.c()) - fMin);
                        boolean z = 2.0f * fMin > mm9.c(nx0Var.a.c());
                        jx6 jx6VarL = zg9Var2.l(nx0Var.a.c(), nx0Var.a.getLayoutDirection(), nx0Var);
                        if (!(jx6VarL instanceof zh7)) {
                            if (!(jx6VarL instanceof yh7)) {
                                l2c.g();
                                return null;
                            }
                            final ss0 ss0Var3 = ss0Var2;
                            if (z) {
                                jC = vc7.b;
                            }
                            final long j = jC;
                            if (z) {
                                jB = nx0Var.a.c();
                            }
                            final long j2 = jB;
                            final i03 gz9Var = z ? wm3.a : new gz9(0, 0, fMin, 0.0f, 30);
                            return nx0Var.a(new Function1<jp1, Unit>() { // from class: androidx.compose.foundation.BorderKt$drawRectBorder$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(@NotNull jp1 jp1Var) {
                                    jp1Var.getClass();
                                    ep5 ep5Var = (ep5) jp1Var;
                                    ep5Var.a();
                                    h03.D(ep5Var, ss0Var3, j, j2, 0.0f, gz9Var, 104);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((jp1) obj);
                                    return Unit.a;
                                }
                            });
                        }
                        tq8 tq8Var2 = tq8Var;
                        final ss0 ss0Var4 = ss0Var2;
                        o09 o09Var = ((zh7) jx6VarL).e;
                        if (te6.m0(o09Var)) {
                            final long j3 = o09Var.e;
                            final gz9 gz9Var2 = new gz9(0, 0, fMin, 0.0f, 30);
                            final boolean z2 = z;
                            return nx0Var.a(new Function1<jp1, Unit>() { // from class: androidx.compose.foundation.BorderKt$drawRoundRectBorder$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(@NotNull jp1 jp1Var) {
                                    jp1Var.getClass();
                                    ep5 ep5Var = (ep5) jp1Var;
                                    ep5Var.a();
                                    f01 f01Var = ep5Var.a;
                                    if (z2) {
                                        h03.A(ep5Var, ss0Var4, 0L, 0L, j3, null, 246);
                                        return;
                                    }
                                    float fB = gs1.b(j3);
                                    float f4 = f3;
                                    if (fB >= f4) {
                                        h03.A(ep5Var, ss0Var4, jC, jB, a.g(j3, f4), gz9Var2, 208);
                                        return;
                                    }
                                    float f5 = fMin;
                                    float fD = mm9.d(f01Var.c()) - fMin;
                                    float fB2 = mm9.b(f01Var.c()) - fMin;
                                    ss0 ss0Var5 = ss0Var4;
                                    long j4 = j3;
                                    pz pzVar = f01Var.b;
                                    long jA0 = pzVar.a0();
                                    pzVar.Y().o();
                                    ((pz) ((ab6) pzVar.a).b).Y().b(f5, f5, fD, fB2, 0);
                                    h03.A(ep5Var, ss0Var5, 0L, 0L, j4, null, 246);
                                    pzVar.Y().m();
                                    pzVar.o0(jA0);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((jp1) obj);
                                    return Unit.a;
                                }
                            });
                        }
                        kq0 kq0Var = (kq0) tq8Var2.a;
                        if (kq0Var == null) {
                            kq0Var = new kq0();
                            kq0Var.a = null;
                            tq8Var2.a = kq0Var;
                        }
                        cm cmVarA = kq0Var.a;
                        if (cmVarA == null) {
                            cmVarA = lb0.a();
                            kq0Var.a = cmVarA;
                        }
                        final cm cmVar = cmVarA;
                        cmVar.c();
                        cmVar.a(o09Var);
                        if (!z) {
                            cm cmVarA2 = lb0.a();
                            cmVarA2.a(new o09(fMin, fMin, o09Var.b() - fMin, o09Var.a() - fMin, a.g(o09Var.e, fMin), a.g(o09Var.f, fMin), a.g(o09Var.g, fMin), a.g(o09Var.f3772h, fMin)));
                            cmVar.b(cmVar, cmVarA2, 0);
                        }
                        return nx0Var.a(new Function1<jp1, Unit>() { // from class: androidx.compose.foundation.BorderKt$drawRoundRectBorder$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(@NotNull jp1 jp1Var) {
                                jp1Var.getClass();
                                ep5 ep5Var = (ep5) jp1Var;
                                ep5Var.a();
                                h03.h(ep5Var, cmVar, ss0Var4, 0.0f, null, 60);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((jp1) obj);
                                return Unit.a;
                            }
                        });
                    }
                }));
                dVar.p(false);
                return bm6VarW;
            }

            @Override // defpackage.u44
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((bm6) obj, (al1) obj2, ((Number) obj3).intValue());
            }
        });
    }

    public static final bm6 d(bm6 bm6Var, final kr6 kr6Var, final gx4 gx4Var, final boolean z, final String str, final mz8 mz8Var, final Function0 function0) {
        bm6Var.getClass();
        kr6Var.getClass();
        function0.getClass();
        return androidx.compose.ui.b.a(bm6Var, i.a, new u44() { // from class: androidx.compose.foundation.ClickableKt$clickable$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @NotNull
            public final bm6 invoke(@NotNull bm6 bm6Var2, @Nullable al1 al1Var, int i2) {
                ck6 ck6Var = ck6.e;
                bm6Var2.getClass();
                androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
                dVar.O(92076020);
                zr6 zr6VarH = e.h(function0, dVar);
                dVar.O(-492369756);
                Object objF = dVar.F();
                ck6 ck6Var2 = zk1.a;
                if (objF == ck6Var2) {
                    objF = e.f(null, ck6Var);
                    dVar.V(objF);
                }
                dVar.p(false);
                zr6 zr6Var = (zr6) objF;
                dVar.O(1841981204);
                if (z) {
                    a.b(kr6Var, zr6Var, dVar, 48);
                }
                dVar.p(false);
                int i3 = h91.b;
                dVar.O(-1990508712);
                final View view = (View) dVar.j(AndroidCompositionLocals_androidKt.f);
                final Function0<Boolean> function1 = new Function0<Boolean>() { // from class: androidx.compose.foundation.Clickable_androidKt$isComposeRootInScrollableContainer$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final Boolean invoke() {
                        boolean z2;
                        View view2 = view;
                        int i4 = h91.b;
                        ViewParent parent = view2.getParent();
                        while (parent != null && (parent instanceof ViewGroup)) {
                            ViewGroup viewGroup = (ViewGroup) parent;
                            if (viewGroup.shouldDelayChildPressedState()) {
                                z2 = true;
                                return Boolean.valueOf(z2);
                            }
                            parent = viewGroup.getParent();
                        }
                        z2 = false;
                        return Boolean.valueOf(z2);
                    }
                };
                dVar.p(false);
                dVar.O(-492369756);
                Object objF2 = dVar.F();
                if (objF2 == ck6Var2) {
                    objF2 = e.f(Boolean.TRUE, ck6Var);
                    dVar.V(objF2);
                }
                dVar.p(false);
                final zr6 zr6Var2 = (zr6) objF2;
                zr6 zr6VarH2 = e.h(new Function0<Boolean>() { // from class: androidx.compose.foundation.ClickableKt$clickable$4$delayPressInteraction$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final Boolean invoke() {
                        return Boolean.valueOf(((Boolean) zr6Var2.getValue()).booleanValue() || ((Boolean) function1.invoke()).booleanValue());
                    }
                }, dVar);
                bm6 bm6VarA = androidx.compose.ui.input.pointer.d.a(zl6.a, kr6Var, Boolean.valueOf(z), new ClickableKt$clickable$4$gesture$1(z, kr6Var, zr6Var, zr6VarH2, zr6VarH, null));
                dVar.O(-492369756);
                Object objF3 = dVar.F();
                if (objF3 == ck6Var2) {
                    objF3 = new f91(zr6Var2);
                    dVar.V(objF3);
                }
                dVar.p(false);
                bm6 bm6Var3 = (bm6) objF3;
                bm6Var3.getClass();
                final kr6 kr6Var2 = kr6Var;
                final gx4 gx4Var2 = gx4Var;
                final boolean z2 = z;
                final String str2 = str;
                final mz8 mz8Var2 = mz8Var;
                final Function0<Unit> function2 = function0;
                bm6VarA.getClass();
                kr6Var2.getClass();
                function2.getClass();
                final Function0 function3 = null;
                final String str3 = null;
                bm6 bm6VarB = androidx.compose.ui.semantics.b.b(bm6Var3, true, new Function1<za9, Unit>() { // from class: androidx.compose.foundation.ClickableKt$genericClickableWithoutGesture$clickSemantics$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(@NotNull za9 za9Var) {
                        za9Var.getClass();
                        mz8 mz8Var3 = mz8Var2;
                        if (mz8Var3 != null) {
                            ya9.b(za9Var, mz8Var3.a);
                        }
                        String str4 = str2;
                        final Function0<Unit> function4 = function2;
                        Function0<Boolean> function5 = new Function0<Boolean>() { // from class: androidx.compose.foundation.ClickableKt$genericClickableWithoutGesture$clickSemantics$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            @NotNull
                            public final Boolean invoke() {
                                function4.invoke();
                                return Boolean.TRUE;
                            }
                        };
                        KProperty[] kPropertyArr = ya9.a;
                        ta9 ta9Var = (ta9) za9Var;
                        ta9Var.e(sa9.b, new o3(str4, function5));
                        final Function0<Unit> function6 = function3;
                        if (function6 != null) {
                            ta9Var.e(sa9.c, new o3(str3, new Function0<Boolean>() { // from class: androidx.compose.foundation.ClickableKt$genericClickableWithoutGesture$clickSemantics$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                @NotNull
                                public final Boolean invoke() {
                                    function6.invoke();
                                    return Boolean.TRUE;
                                }
                            }));
                        }
                        if (z2) {
                            return;
                        }
                        ta9Var.e(androidx.compose.ui.semantics.d.f166i, Unit.a);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((za9) obj);
                        return Unit.a;
                    }
                });
                Function1<rl5, Boolean> function4 = new Function1<rl5, Boolean>() { // from class: androidx.compose.foundation.ClickableKt$genericClickableWithoutGesture$detectClickFromKey$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* synthetic */ Object invoke(Object obj) {
                        return m34invokeZmokQxo(((rl5) obj).a);
                    }

                    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
                    @NotNull
                    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                    public final Boolean m34invokeZmokQxo(@NotNull KeyEvent keyEvent) {
                        boolean z3;
                        int iC;
                        keyEvent.getClass();
                        if (z2) {
                            int i4 = h91.b;
                            int action = keyEvent.getAction();
                            if (action != 0) {
                                z3 = true;
                                if (action == 1 && ((iC = (int) (f6c.c(keyEvent.getKeyCode()) >> 32)) == 23 || iC == 66 || iC == 160)) {
                                    function2.invoke();
                                } else {
                                    z3 = false;
                                }
                            } else {
                                z3 = false;
                            }
                        } else {
                            z3 = false;
                        }
                        return Boolean.valueOf(z3);
                    }
                };
                qb8 qb8Var = androidx.compose.ui.input.key.a.a;
                bm6VarB.getClass();
                Function1 function5 = i.a;
                bm6 bm6VarA2 = i.a(bm6VarB, function5, new wl5(function4));
                aw9 aw9Var = d.a;
                bm6VarA2.getClass();
                bm6 bm6VarA3 = androidx.compose.ui.b.a(bm6VarA2, function5, new u44() { // from class: androidx.compose.foundation.IndicationKt$indication$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @NotNull
                    public final bm6 invoke(@NotNull bm6 bm6Var4, @Nullable al1 al1Var2, int i4) {
                        bm6Var4.getClass();
                        androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var2;
                        dVar2.O(-353972293);
                        gx4 gx4Var3 = gx4Var2;
                        if (gx4Var3 == null) {
                            gx4Var3 = f72.c;
                        }
                        hx4 hx4VarA = gx4Var3.a(kr6Var2, dVar2);
                        dVar2.O(1157296644);
                        boolean zE = dVar2.e(hx4VarA);
                        Object objF4 = dVar2.F();
                        if (zE || objF4 == zk1.a) {
                            objF4 = new ix4(hx4VarA);
                            dVar2.V(objF4);
                        }
                        dVar2.p(false);
                        ix4 ix4Var = (ix4) objF4;
                        dVar2.p(false);
                        return ix4Var;
                    }

                    @Override // defpackage.u44
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return invoke((bm6) obj, (al1) obj2, ((Number) obj3).intValue());
                    }
                });
                bm6VarA3.getClass();
                bm6 bm6VarA4 = androidx.compose.ui.b.a(bm6VarA3, function5, new HoverableKt$hoverable$2(kr6Var2, z2));
                int i4 = ku3.a;
                bm6VarA4.getClass();
                bm6 bm6VarW = androidx.compose.ui.b.a(bm6VarA4, function5, new u44() { // from class: androidx.compose.foundation.FocusableKt$focusableInNonTouchMode$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @NotNull
                    public final bm6 invoke(@NotNull bm6 bm6Var4, @Nullable al1 al1Var2, int i5) {
                        bm6Var4.getClass();
                        androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var2;
                        dVar2.O(-618949501);
                        final py4 py4Var = (py4) dVar2.j(h.j);
                        Function1<yt3, Unit> function6 = new Function1<yt3, Unit>() { // from class: androidx.compose.foundation.FocusableKt$focusableInNonTouchMode$2.1
                            {
                                super(1);
                            }

                            public final void invoke(@NotNull yt3 yt3Var) {
                                yt3Var.getClass();
                                ((zt3) yt3Var).a = !(((oy4) ((qy4) py4Var).b.getValue()).a == 1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((yt3) obj);
                                return Unit.a;
                            }
                        };
                        qb8 qb8Var2 = f.a;
                        Function1 function7 = i.a;
                        au3 au3Var = new au3(function6, function7);
                        boolean z3 = z2;
                        kr6 kr6Var3 = kr6Var2;
                        int i6 = ku3.a;
                        bm6 bm6VarA5 = androidx.compose.ui.b.a(au3Var, function7, new FocusableKt$focusable$2(kr6Var3, z3));
                        dVar2.p(false);
                        return bm6VarA5;
                    }

                    @Override // defpackage.u44
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return invoke((bm6) obj, (al1) obj2, ((Number) obj3).intValue());
                    }
                }).w(bm6VarA);
                dVar.p(false);
                return bm6VarW;
            }

            @Override // defpackage.u44
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((bm6) obj, (al1) obj2, ((Number) obj3).intValue());
            }
        });
    }

    public static /* synthetic */ bm6 e(bm6 bm6Var, kr6 kr6Var, ks7 ks7Var, boolean z, String str, mz8 mz8Var, Function0 function0, int i2) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i2 & 8) != 0) {
            str = null;
        }
        return d(bm6Var, kr6Var, ks7Var, z2, str, mz8Var, function0);
    }

    public static bm6 f(bm6 bm6Var, final mz8 mz8Var, final Function0 function0, int i2) {
        final String str = (i2 & 2) != 0 ? null : "CTA";
        if ((i2 & 4) != 0) {
            mz8Var = null;
        }
        bm6Var.getClass();
        function0.getClass();
        final boolean z = true;
        return androidx.compose.ui.b.a(bm6Var, i.a, new u44() { // from class: androidx.compose.foundation.ClickableKt$clickable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @NotNull
            public final bm6 invoke(@NotNull bm6 bm6Var2, @Nullable al1 al1Var, int i3) {
                bm6Var2.getClass();
                androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
                dVar.O(-756081143);
                gx4 gx4Var = (gx4) dVar.j(d.a);
                dVar.O(-492369756);
                Object objF = dVar.F();
                if (objF == zk1.a) {
                    objF = new lr6();
                    dVar.V(objF);
                }
                dVar.p(false);
                boolean z2 = z;
                String str2 = str;
                mz8 mz8Var2 = mz8Var;
                Function0<Unit> function1 = function0;
                bm6 bm6VarD = a.d(zl6.a, (kr6) objF, gx4Var, z2, str2, mz8Var2, function1);
                dVar.p(false);
                return bm6VarD;
            }

            @Override // defpackage.u44
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((bm6) obj, (al1) obj2, ((Number) obj3).intValue());
            }
        });
    }

    public static final long g(long j, float f) {
        return e94.b(Math.max(0.0f, gs1.b(j) - f), Math.max(0.0f, gs1.c(j) - f));
    }
}
