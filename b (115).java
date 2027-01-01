package androidx.compose.animation;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.platform.h;
import androidx.compose.ui.platform.i;
import androidx.compose.ui.unit.LayoutDirection;
import com.cicada.player.utils.webVtt.VttCssStyle;
import defpackage.ah6;
import defpackage.al1;
import defpackage.av9;
import defpackage.bm6;
import defpackage.bo3;
import defpackage.bp8;
import defpackage.c05;
import defpackage.ck6;
import defpackage.d12;
import defpackage.d41;
import defpackage.d94;
import defpackage.fja;
import defpackage.hd1;
import defpackage.hw6;
import defpackage.hy8;
import defpackage.hya;
import defpackage.j05;
import defpackage.j7b;
import defpackage.jj4;
import defpackage.jja;
import defpackage.jna;
import defpackage.js1;
import defpackage.kj;
import defpackage.l2c;
import defpackage.la6;
import defpackage.lja;
import defpackage.mk3;
import defpackage.nn;
import defpackage.oja;
import defpackage.oq3;
import defpackage.pb4;
import defpackage.pib;
import defpackage.sia;
import defpackage.sm9;
import defpackage.to8;
import defpackage.u44;
import defpackage.uj0;
import defpackage.uq1;
import defpackage.v93;
import defpackage.w34;
import defpackage.w93;
import defpackage.x93;
import defpackage.xe2;
import defpackage.xk1;
import defpackage.ye3;
import defpackage.yj3;
import defpackage.yz0;
import defpackage.ze3;
import defpackage.zk1;
import defpackage.zl6;
import defpackage.zr6;
import defpackage.zs9;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    /* JADX WARN: Code duplicated, block: B:120:0x02da  */
    /* JADX WARN: Code duplicated, block: B:122:0x02de  */
    /* JADX WARN: Code duplicated, block: B:134:0x030e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0312  */
    public static final void a(final androidx.compose.animation.core.e eVar, final Function1 function1, final bm6 bm6Var, final w93 w93Var, final ye3 ye3Var, final u44 u44Var, al1 al1Var, final int i2) {
        int i3;
        androidx.compose.animation.core.e eVar2;
        int i4;
        nn nnVar;
        ck6 ck6Var;
        boolean z;
        final av9 av9VarD;
        boolean z2;
        float f;
        boolean z3;
        float f2;
        ck6 ck6Var2 = ck6.e;
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(808253933);
        if ((i2 & 14) == 0) {
            i3 = (dVar.e(eVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= dVar.e(function1) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= dVar.e(bm6Var) ? 256 : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= dVar.e(w93Var) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024;
        }
        if ((57344 & i2) == 0) {
            i3 |= dVar.e(ye3Var) ? 16384 : 8192;
        }
        if ((458752 & i2) == 0) {
            i3 |= dVar.e(u44Var) ? 131072 : 65536;
        }
        if ((374491 & i3) == 74898 && dVar.x()) {
            dVar.J();
        } else {
            int i5 = i3 & 14;
            dVar.O(1157296644);
            boolean zE = dVar.e(eVar);
            Object objF = dVar.F();
            ck6 ck6Var3 = zk1.a;
            if (zE || objF == ck6Var3) {
                objF = androidx.compose.runtime.e.f(function1.invoke(eVar.b()), ck6Var2);
                dVar.V(objF);
            }
            dVar.p(false);
            zr6 zr6Var = (zr6) objF;
            if (((Boolean) function1.invoke(eVar.c.getValue())).booleanValue() || ((Boolean) zr6Var.getValue()).booleanValue() || eVar.d()) {
                dVar.O(1215497572);
                int i6 = (i5 | 48) & 14;
                dVar.O(1157296644);
                boolean zE2 = dVar.e(eVar);
                Object objF2 = dVar.F();
                if (zE2 || objF2 == ck6Var3) {
                    objF2 = eVar.b();
                    dVar.V(objF2);
                }
                dVar.p(false);
                if (eVar.d()) {
                    objF2 = eVar.b();
                }
                dVar.O(-1220581778);
                EnterExitState enterExitStateF = f(eVar, function1, objF2, dVar);
                dVar.p(false);
                Object value = eVar.c.getValue();
                dVar.O(-1220581778);
                EnterExitState enterExitStateF2 = f(eVar, function1, value, dVar);
                dVar.p(false);
                final androidx.compose.animation.core.e eVarB = androidx.compose.animation.core.d.b(eVar, enterExitStateF, enterExitStateF2, dVar, i6 | 3072);
                dVar.p(false);
                dVar.O(511388516);
                boolean zE3 = dVar.e(eVarB) | dVar.e(zr6Var);
                Object objF3 = dVar.F();
                if (zE3 || objF3 == ck6Var3) {
                    objF3 = new AnimatedVisibilityKt$AnimatedEnterExitImpl$1$1(eVarB, zr6Var, null);
                    dVar.V(objF3);
                }
                dVar.p(false);
                hya.c(dVar, eVarB, (Function2) objF3);
                int i7 = (i3 >> 3) & 65520;
                dVar.O(-1967270694);
                Object objB = eVarB.b();
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = eVarB.c;
                EnterExitState enterExitState = EnterExitState.Visible;
                if (objB == enterExitState || parcelableSnapshotMutableState.getValue() == enterExitState) {
                    dVar.O(1157296644);
                    boolean zE4 = dVar.e(eVarB);
                    Object objF4 = dVar.F();
                    if (zE4 || objF4 == ck6Var3) {
                        objF4 = new nn(eVarB);
                        dVar.V(objF4);
                    }
                    dVar.p(false);
                    nn nnVar2 = (nn) objF4;
                    ah6 ah6Var = c.a;
                    Float fValueOf = Float.valueOf(1.0f);
                    w93Var.getClass();
                    ye3Var.getClass();
                    dVar.O(914000546);
                    oja ojaVar = ((x93) w93Var).a;
                    final zr6 zr6VarH = androidx.compose.runtime.e.h(null, dVar);
                    oja ojaVar2 = ((ze3) ye3Var).a;
                    final zr6 zr6VarH2 = androidx.compose.runtime.e.h(null, dVar);
                    final String str = "Built-in";
                    u44 u44Var2 = new u44() { // from class: androidx.compose.animation.EnterExitTransitionKt$slideInOut$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @NotNull
                        public final bm6 invoke(@NotNull bm6 bm6Var2, @Nullable al1 al1Var2, int i8) {
                            bm6Var2.getClass();
                            androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var2;
                            dVar2.O(158379472);
                            androidx.compose.animation.core.e eVar3 = eVarB;
                            dVar2.O(1157296644);
                            boolean zE5 = dVar2.e(eVar3);
                            Object objF5 = dVar2.F();
                            ck6 ck6Var4 = zk1.a;
                            if (zE5 || objF5 == ck6Var4) {
                                objF5 = androidx.compose.runtime.e.f(Boolean.FALSE, ck6.e);
                                dVar2.V(objF5);
                            }
                            dVar2.p(false);
                            zr6 zr6Var2 = (zr6) objF5;
                            if (eVarB.b() == eVarB.c.getValue() && !eVarB.d()) {
                                zr6Var2.setValue(Boolean.FALSE);
                            } else if (zr6VarH.getValue() != null || zr6VarH2.getValue() != null) {
                                zr6Var2.setValue(Boolean.TRUE);
                            }
                            if (((Boolean) zr6Var2.getValue()).booleanValue()) {
                                androidx.compose.animation.core.e eVar4 = eVarB;
                                int i9 = c05.c;
                                ah6 ah6Var2 = androidx.compose.animation.core.f.g;
                                String str2 = str;
                                dVar2.O(-492369756);
                                Object objF6 = dVar2.F();
                                if (objF6 == ck6Var4) {
                                    objF6 = str2 + " slide";
                                    dVar2.V(objF6);
                                }
                                dVar2.p(false);
                                fja fjaVarC = androidx.compose.animation.core.d.c(eVar4, ah6Var2, (String) objF6, dVar2);
                                androidx.compose.animation.core.e eVar5 = eVarB;
                                av9 av9Var = zr6VarH;
                                av9 av9Var2 = zr6VarH2;
                                dVar2.O(1157296644);
                                boolean zE6 = dVar2.e(eVar5);
                                Object objF7 = dVar2.F();
                                if (zE6 || objF7 == ck6Var4) {
                                    objF7 = new f(fjaVarC, av9Var, av9Var2);
                                    dVar2.V(objF7);
                                }
                                dVar2.p(false);
                                bm6Var2 = bm6Var2.w((f) objF7);
                            }
                            dVar2.p(false);
                            return bm6Var2;
                        }

                        @Override // defpackage.u44
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            return invoke((bm6) obj, (al1) obj2, ((Number) obj3).intValue());
                        }
                    };
                    u44 u44Var3 = androidx.compose.ui.b.a;
                    Function1 function2 = i.a;
                    bm6 bm6VarA = androidx.compose.ui.b.a(zl6.a, function2, u44Var2);
                    d41 d41Var = ojaVar.b;
                    yj3 yj3Var = ojaVar.a;
                    final zr6 zr6VarH3 = androidx.compose.runtime.e.h(d41Var, dVar);
                    d41 d41Var2 = ojaVar2.b;
                    yj3 yj3Var2 = ojaVar2.a;
                    final zr6 zr6VarH4 = androidx.compose.runtime.e.h(d41Var2, dVar);
                    bm6 bm6VarA2 = androidx.compose.ui.b.a(bm6VarA, function2, new u44() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkExpand$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX WARN: Code duplicated, block: B:26:0x009a  */
                        @NotNull
                        public final bm6 invoke(@NotNull bm6 bm6Var2, @Nullable al1 al1Var2, int i8) {
                            kj kjVar;
                            bm6Var2.getClass();
                            androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var2;
                            dVar2.O(-140634085);
                            androidx.compose.animation.core.e eVar3 = eVarB;
                            dVar2.O(1157296644);
                            boolean zE5 = dVar2.e(eVar3);
                            Object objF5 = dVar2.F();
                            ck6 ck6Var4 = zk1.a;
                            if (zE5 || objF5 == ck6Var4) {
                                objF5 = androidx.compose.runtime.e.f(Boolean.FALSE, ck6.e);
                                dVar2.V(objF5);
                            }
                            dVar2.p(false);
                            zr6 zr6Var2 = (zr6) objF5;
                            if (eVarB.b() == eVarB.c.getValue() && !eVarB.d()) {
                                zr6Var2.setValue(Boolean.FALSE);
                            } else if (zr6VarH3.getValue() != null || zr6VarH4.getValue() != null) {
                                zr6Var2.setValue(Boolean.TRUE);
                            }
                            if (((Boolean) zr6Var2.getValue()).booleanValue()) {
                                boolean zA = eVarB.c().a(EnterExitState.PreEnter, EnterExitState.Visible);
                                av9 av9Var = zr6VarH3;
                                av9 av9Var2 = zr6VarH4;
                                if (zA) {
                                    d41 d41Var3 = (d41) av9Var.getValue();
                                    if (d41Var3 == null && (d41Var3 = (d41) av9Var2.getValue()) == null) {
                                        kjVar = null;
                                    } else {
                                        kjVar = d41Var3.a;
                                    }
                                } else {
                                    d41 d41Var4 = (d41) av9Var2.getValue();
                                    if (d41Var4 == null && (d41Var4 = (d41) av9Var.getValue()) == null) {
                                        kjVar = null;
                                    } else {
                                        kjVar = d41Var4.a;
                                    }
                                }
                                zr6 zr6VarH5 = androidx.compose.runtime.e.h(kjVar, dVar2);
                                androidx.compose.animation.core.e eVar4 = eVarB;
                                ah6 ah6Var2 = androidx.compose.animation.core.f.f111h;
                                String str2 = str;
                                dVar2.O(-492369756);
                                Object objF6 = dVar2.F();
                                if (objF6 == ck6Var4) {
                                    objF6 = str2 + " shrink/expand";
                                    dVar2.V(objF6);
                                }
                                dVar2.p(false);
                                fja fjaVarC = androidx.compose.animation.core.d.c(eVar4, ah6Var2, (String) objF6, dVar2);
                                dVar2.K(-1553214637, Boolean.valueOf(eVarB.b() == eVarB.c.getValue()), 0, null);
                                androidx.compose.animation.core.e eVar5 = eVarB;
                                int i9 = c05.c;
                                ah6 ah6Var3 = androidx.compose.animation.core.f.g;
                                String str3 = str;
                                dVar2.O(-492369756);
                                Object objF7 = dVar2.F();
                                if (objF7 == ck6Var4) {
                                    objF7 = str3 + " InterruptionHandlingOffset";
                                    dVar2.V(objF7);
                                }
                                dVar2.p(false);
                                fja fjaVarC2 = androidx.compose.animation.core.d.c(eVar5, ah6Var3, (String) objF7, dVar2);
                                dVar2.p(false);
                                androidx.compose.animation.core.e eVar6 = eVarB;
                                av9 av9Var3 = zr6VarH3;
                                av9 av9Var4 = zr6VarH4;
                                dVar2.O(1157296644);
                                boolean zE6 = dVar2.e(eVar6);
                                Object objF8 = dVar2.F();
                                if (zE6 || objF8 == ck6Var4) {
                                    d dVar3 = new d(fjaVarC, fjaVarC2, av9Var3, av9Var4, zr6VarH5);
                                    dVar2.V(dVar3);
                                    objF8 = dVar3;
                                }
                                dVar2.p(false);
                                d dVar4 = (d) objF8;
                                if (eVarB.b() == eVarB.c.getValue()) {
                                    dVar4.f = null;
                                } else if (dVar4.f == null) {
                                    kj kjVar2 = (kj) zr6VarH5.getValue();
                                    if (kjVar2 == null) {
                                        kjVar2 = mk3.f3646h;
                                    }
                                    dVar4.f = kjVar2;
                                }
                                bm6Var2 = bm6Var2.w(jna.F(zl6.a, null, 61439)).w(dVar4);
                            }
                            dVar2.p(false);
                            return bm6Var2;
                        }

                        @Override // defpackage.u44
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            return invoke((bm6) obj, (al1) obj2, ((Number) obj3).intValue());
                        }
                    });
                    dVar.O(1157296644);
                    boolean zE5 = dVar.e(eVarB);
                    Object objF5 = dVar.F();
                    if (zE5 || objF5 == ck6Var3) {
                        objF5 = androidx.compose.runtime.e.f(Boolean.FALSE, ck6Var2);
                        dVar.V(objF5);
                    }
                    dVar.p(false);
                    zr6 zr6Var2 = (zr6) objF5;
                    dVar.O(1157296644);
                    boolean zE6 = dVar.e(eVarB);
                    Object objF6 = dVar.F();
                    if (zE6 || objF6 == ck6Var3) {
                        objF6 = androidx.compose.runtime.e.f(Boolean.FALSE, ck6Var2);
                        dVar.V(objF6);
                    }
                    dVar.p(false);
                    zr6 zr6Var3 = (zr6) objF6;
                    if (eVarB.b() == parcelableSnapshotMutableState.getValue() && !eVarB.d()) {
                        Boolean bool = Boolean.FALSE;
                        zr6Var2.setValue(bool);
                        zr6Var3.setValue(bool);
                    } else if (yj3Var != null || yj3Var2 != null) {
                        zr6Var2.setValue(Boolean.TRUE);
                    }
                    dVar.O(1657240548);
                    if (((Boolean) zr6Var2.getValue()).booleanValue()) {
                        u44 u44Var4 = new u44() { // from class: androidx.compose.animation.EnterExitTransitionKt$createModifier$alpha$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @NotNull
                            public final bo3 invoke(@NotNull jja jjaVar, @Nullable al1 al1Var2, int i8) {
                                bo3 bo3Var;
                                yj3 yj3Var3;
                                jjaVar.getClass();
                                androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var2;
                                dVar2.O(-57153604);
                                EnterExitState enterExitState2 = EnterExitState.PreEnter;
                                EnterExitState enterExitState3 = EnterExitState.Visible;
                                if (jjaVar.a(enterExitState2, enterExitState3)) {
                                    yj3 yj3Var4 = ((x93) w93Var).a.a;
                                    bo3Var = yj3Var4 != null ? yj3Var4.a : c.c;
                                } else {
                                    bo3Var = (!jjaVar.a(enterExitState3, EnterExitState.PostExit) || (yj3Var3 = ((ze3) ye3Var).a.a) == null) ? c.c : yj3Var3.a;
                                }
                                dVar2.p(false);
                                return bo3Var;
                            }

                            @Override // defpackage.u44
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                return invoke((jja) obj, (al1) obj2, ((Number) obj3).intValue());
                            }
                        };
                        dVar.O(-492369756);
                        Object objF7 = dVar.F();
                        if (objF7 == ck6Var3) {
                            objF7 = "Built-in alpha";
                            dVar.V("Built-in alpha");
                        }
                        dVar.p(false);
                        String str2 = (String) objF7;
                        dVar.O(-1338768149);
                        oq3.a.getClass();
                        ah6 ah6Var2 = androidx.compose.animation.core.f.a;
                        dVar.O(-142660079);
                        EnterExitState enterExitState2 = (EnterExitState) eVarB.b();
                        dVar.O(755689166);
                        int[] iArr = v93.$EnumSwitchMapping$0;
                        int i8 = iArr[enterExitState2.ordinal()];
                        if (i8 == 1) {
                            f = 1.0f;
                        } else if (i8 != 2) {
                            if (i8 != 3) {
                                l2c.g();
                                return;
                            } else if (yj3Var2 != null) {
                                f = 0.0f;
                            } else {
                                f = 1.0f;
                            }
                        } else if (yj3Var != null) {
                            f = 0.0f;
                        } else {
                            f = 1.0f;
                        }
                        dVar.p(false);
                        Float fValueOf2 = Float.valueOf(f);
                        EnterExitState enterExitState3 = (EnterExitState) parcelableSnapshotMutableState.getValue();
                        dVar.O(755689166);
                        int i9 = iArr[enterExitState3.ordinal()];
                        if (i9 == 1) {
                            z3 = false;
                            f2 = 1.0f;
                        } else if (i9 != 2) {
                            if (i9 != 3) {
                                l2c.g();
                                return;
                            } else if (yj3Var2 != null) {
                                f2 = 0.0f;
                                z3 = false;
                            } else {
                                z3 = false;
                                f2 = 1.0f;
                            }
                        } else if (yj3Var != null) {
                            f2 = 0.0f;
                            z3 = false;
                        } else {
                            z3 = false;
                            f2 = 1.0f;
                        }
                        dVar.p(z3);
                        Float fValueOf3 = Float.valueOf(f2);
                        bo3 bo3Var = (bo3) u44Var4.invoke(eVarB.c(), dVar, 0);
                        nnVar = nnVar2;
                        ck6Var = ck6Var3;
                        i4 = -492369756;
                        av9VarD = androidx.compose.animation.core.d.d(eVarB, fValueOf2, fValueOf3, bo3Var, ah6Var2, str2, dVar);
                        eVar2 = eVarB;
                        dVar = dVar;
                        z = false;
                        dVar.p(false);
                        dVar.p(false);
                    } else {
                        eVar2 = eVarB;
                        i4 = -492369756;
                        nnVar = nnVar2;
                        ck6Var = ck6Var3;
                        z = false;
                        av9VarD = c.b;
                    }
                    dVar.p(z);
                    if (((Boolean) zr6Var3.getValue()).booleanValue()) {
                        u44 u44Var5 = new u44() { // from class: androidx.compose.animation.EnterExitTransitionKt$createModifier$scale$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @NotNull
                            public final bo3 invoke(@NotNull jja jjaVar, @Nullable al1 al1Var2, int i10) {
                                zs9 zs9Var;
                                jjaVar.getClass();
                                androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var2;
                                dVar2.O(-53984035);
                                EnterExitState enterExitState4 = EnterExitState.PreEnter;
                                EnterExitState enterExitState5 = EnterExitState.Visible;
                                if (jjaVar.a(enterExitState4, enterExitState5)) {
                                    oja ojaVar3 = ((x93) w93Var).a;
                                    zs9Var = c.c;
                                } else if (jjaVar.a(enterExitState5, EnterExitState.PostExit)) {
                                    oja ojaVar4 = ((ze3) ye3Var).a;
                                    zs9Var = c.c;
                                } else {
                                    zs9Var = c.c;
                                }
                                dVar2.p(false);
                                return zs9Var;
                            }

                            @Override // defpackage.u44
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                return invoke((jja) obj, (al1) obj2, ((Number) obj3).intValue());
                            }
                        };
                        dVar.O(i4);
                        Object objF8 = dVar.F();
                        if (objF8 == ck6Var) {
                            objF8 = "Built-in scale";
                            dVar.V("Built-in scale");
                        }
                        dVar.p(false);
                        String str3 = (String) objF8;
                        dVar.O(-1338768149);
                        oq3.a.getClass();
                        ah6 ah6Var3 = androidx.compose.animation.core.f.a;
                        dVar.O(-142660079);
                        EnterExitState enterExitState4 = (EnterExitState) eVar2.b();
                        dVar.O(-596129937);
                        int[] iArr2 = v93.$EnumSwitchMapping$0;
                        int i10 = iArr2[enterExitState4.ordinal()];
                        if (i10 != 1 && i10 != 2 && i10 != 3) {
                            l2c.g();
                            return;
                        }
                        dVar.p(false);
                        EnterExitState enterExitState5 = (EnterExitState) parcelableSnapshotMutableState.getValue();
                        dVar.O(-596129937);
                        int i11 = iArr2[enterExitState5.ordinal()];
                        if (i11 != 1 && i11 != 2 && i11 != 3) {
                            l2c.g();
                            return;
                        }
                        dVar.p(false);
                        bo3 bo3Var2 = (bo3) u44Var5.invoke(eVar2.c(), dVar, 0);
                        androidx.compose.runtime.d dVar2 = dVar;
                        androidx.compose.animation.core.e eVar3 = eVar2;
                        final av9 av9Var = av9VarD;
                        final lja ljaVarD = androidx.compose.animation.core.d.d(eVar3, fValueOf, fValueOf, bo3Var2, ah6Var3, str3, dVar2);
                        dVar2.p(false);
                        dVar2.p(false);
                        eVar3.b();
                        ah6 ah6Var4 = c.a;
                        dVar2.O(-142660079);
                        EnterExitTransitionKt$createModifier$$inlined$animateValue$1 enterExitTransitionKt$createModifier$$inlined$animateValue$1 = new u44() { // from class: androidx.compose.animation.EnterExitTransitionKt$createModifier$$inlined$animateValue$1
                            @NotNull
                            public final zs9 invoke(@NotNull jja jjaVar, @Nullable al1 al1Var2, int i12) {
                                jjaVar.getClass();
                                androidx.compose.runtime.d dVar3 = (androidx.compose.runtime.d) al1Var2;
                                dVar3.O(-895531546);
                                zs9 zs9VarR = d12.R(7, null);
                                dVar3.p(false);
                                return zs9VarR;
                            }

                            @Override // defpackage.u44
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                return invoke((jja) obj, (al1) obj2, ((Number) obj3).intValue());
                            }
                        };
                        EnterExitState enterExitState6 = (EnterExitState) eVar3.b();
                        dVar2.O(-288165413);
                        int i12 = iArr2[enterExitState6.ordinal()];
                        if (i12 != 1 && i12 != 2 && i12 != 3) {
                            l2c.g();
                            return;
                        }
                        long j = sia.b;
                        dVar2.p(false);
                        sia siaVar = new sia(j);
                        EnterExitState enterExitState7 = (EnterExitState) parcelableSnapshotMutableState.getValue();
                        dVar2.O(-288165413);
                        int i13 = iArr2[enterExitState7.ordinal()];
                        if (i13 != 1 && i13 != 2 && i13 != 3) {
                            l2c.g();
                            return;
                        }
                        dVar2.p(false);
                        final lja ljaVarD2 = androidx.compose.animation.core.d.d(eVar3, siaVar, new sia(j), (bo3) enterExitTransitionKt$createModifier$$inlined$animateValue$1.invoke((Object) eVar3.c(), (Object) dVar2, (Object) 0), ah6Var4, "TransformOriginInterruptionHandling", dVar2);
                        dVar = dVar2;
                        dVar.p(false);
                        bm6VarA2 = jna.E(bm6VarA2, new Function1<pb4, Unit>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createModifier$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(@NotNull pb4 pb4Var) {
                                pb4Var.getClass();
                                av9 av9Var2 = av9Var;
                                ah6 ah6Var5 = c.a;
                                hy8 hy8Var = (hy8) pb4Var;
                                hy8Var.c = ((Number) av9Var2.getValue()).floatValue();
                                hy8Var.a = ((Number) ljaVarD.getValue()).floatValue();
                                hy8Var.b = ((Number) ljaVarD.getValue()).floatValue();
                                hy8Var.f2972h = ((sia) ljaVarD2.getValue()).a;
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((pb4) obj);
                                return Unit.a;
                            }
                        });
                    } else if (((Boolean) zr6Var2.getValue()).booleanValue()) {
                        bm6VarA2 = jna.E(bm6VarA2, new Function1<pb4, Unit>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createModifier$2
                            {
                                super(1);
                            }

                            public final void invoke(@NotNull pb4 pb4Var) {
                                pb4Var.getClass();
                                av9 av9Var2 = av9VarD;
                                ah6 ah6Var5 = c.a;
                                ((hy8) pb4Var).c = ((Number) av9Var2.getValue()).floatValue();
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((pb4) obj);
                                return Unit.a;
                            }
                        });
                    }
                    dVar.p(false);
                    bm6 bm6VarW = bm6Var.w(bm6VarA2);
                    dVar.O(-492369756);
                    Object objF9 = dVar.F();
                    if (objF9 == ck6Var) {
                        objF9 = new a(nnVar);
                        dVar.V(objF9);
                    }
                    dVar.p(false);
                    la6 la6Var = (la6) objF9;
                    dVar.O(-1323940314);
                    xe2 xe2Var = (xe2) dVar.j(h.e);
                    LayoutDirection layoutDirection = (LayoutDirection) dVar.j(h.k);
                    j7b j7bVar = (j7b) dVar.j(h.o);
                    xk1.Y8.getClass();
                    Function0 function0 = androidx.compose.ui.node.a.b;
                    androidx.compose.runtime.internal.a aVarA = androidx.compose.ui.layout.c.a(bm6VarW);
                    dVar.Q();
                    if (dVar.O) {
                        dVar.k(function0);
                    } else {
                        dVar.Y();
                    }
                    dVar.x = false;
                    d94.O(dVar, la6Var, androidx.compose.ui.node.a.e);
                    d94.O(dVar, xe2Var, androidx.compose.ui.node.a.d);
                    d94.O(dVar, layoutDirection, androidx.compose.ui.node.a.f);
                    aVarA.invoke(js1.e(dVar, j7bVar, androidx.compose.ui.node.a.g, dVar), dVar, 0);
                    dVar.O(2058660585);
                    dVar.O(1797450476);
                    u44Var.invoke(nnVar, dVar, Integer.valueOf(((i7 >> 9) & 112) | 8));
                    z2 = false;
                    dVar.p(false);
                    dVar.p(false);
                    dVar.p(true);
                    dVar.p(false);
                } else {
                    z2 = false;
                }
                dVar.p(z2);
            }
        }
        to8 to8VarR = dVar.r();
        if (to8VarR == null) {
            return;
        }
        to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public final void invoke(@Nullable al1 al1Var2, int i14) {
                b.a(eVar, function1, bm6Var, w93Var, ye3Var, u44Var, al1Var2, i2 | 1);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((al1) obj, ((Number) obj2).intValue());
                return Unit.a;
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0170  */
    /* JADX WARN: Code duplicated, block: B:102:0x0173  */
    /* JADX WARN: Code duplicated, block: B:103:0x0176  */
    /* JADX WARN: Code duplicated, block: B:107:0x01aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:108:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:33:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x008c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x009b  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:83:0x011d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0124  */
    /* JADX WARN: Code duplicated, block: B:89:0x012e  */
    /* JADX WARN: Code duplicated, block: B:91:0x014c  */
    /* JADX WARN: Code duplicated, block: B:94:0x015f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0167  */
    public static final void b(final boolean z, bm6 bm6Var, w93 w93Var, ye3 ye3Var, String str, final u44 u44Var, al1 al1Var, final int i2, final int i3) {
        int i4;
        bm6 bm6Var2;
        int i5;
        w93 x93Var;
        int i6;
        int i7;
        ye3 ye3Var2;
        int i8;
        int i9;
        final String str2;
        int i10;
        int i11;
        ye3 ze3Var;
        String str3;
        final bm6 bm6Var3;
        final ye3 ye3Var3;
        d41 d41Var;
        yj3 yj3Var;
        yj3 yj3Var2;
        d41 d41Var2;
        final w93 w93Var2;
        to8 to8VarR;
        uj0 uj0Var = mk3.p;
        u44Var.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(2088733774);
        long jA = w34.a(1, 1);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i4 = (dVar.f(z) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i12 = i3 & 2;
        if (i12 == 0) {
            if ((i2 & 112) == 0) {
                bm6Var2 = bm6Var;
                i4 |= dVar.e(bm6Var2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 896) == 0) {
                    x93Var = w93Var;
                    if (dVar.e(x93Var)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 8;
                if (i7 != 0) {
                    if ((i2 & 7168) == 0) {
                        ye3Var2 = ye3Var;
                        if (dVar.e(ye3Var2)) {
                            i8 = VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
                        } else {
                            i8 = 1024;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 16;
                    if (i9 != 0) {
                        i4 |= 24576;
                        str2 = str;
                    } else {
                        str2 = str;
                        if ((i2 & 57344) == 0) {
                            if (dVar.e(str2)) {
                                i10 = 16384;
                            } else {
                                i10 = 8192;
                            }
                            i4 |= i10;
                        }
                    }
                    if ((i3 & 32) != 0) {
                        if ((i2 & 458752) == 0) {
                            if (dVar.e(u44Var)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i4 |= i11;
                        }
                        if ((i4 & 374491) == 74898 || !dVar.x()) {
                            if (i12 != 0) {
                                bm6Var2 = zl6.a;
                            }
                            if (i5 != 0) {
                                ah6 ah6Var = c.a;
                                yj3Var2 = new yj3(d12.R(5, null));
                                if ((14 & 1) != 0) {
                                    yj3Var2 = null;
                                }
                                bp8 bp8Var = pib.a;
                                zs9 zs9VarR = d12.R(1, new j05(jA));
                                EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$1 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* synthetic */ Object invoke(Object obj) {
                                        return new j05(m13invokemzRDjE0(((j05) obj).a));
                                    }

                                    /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                                    public final long m13invokemzRDjE0(long j) {
                                        return w34.a(0, 0);
                                    }
                                };
                                enterExitTransitionKt$expandIn$1.getClass();
                                d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$1, zs9VarR);
                                if ((11 & 4) != 0) {
                                    d41Var2 = null;
                                }
                                if (yj3Var2 == null) {
                                    yj3Var2 = null;
                                }
                                x93Var = new x93(new oja(yj3Var2, d41Var2));
                            }
                            if (i7 != 0) {
                                ah6 ah6Var2 = c.a;
                                bp8 bp8Var2 = pib.a;
                                zs9 zs9VarR2 = d12.R(1, new j05(jA));
                                EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$1 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* synthetic */ Object invoke(Object obj) {
                                        return new j05(m14invokemzRDjE0(((j05) obj).a));
                                    }

                                    /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                                    public final long m14invokemzRDjE0(long j) {
                                        return w34.a(0, 0);
                                    }
                                };
                                enterExitTransitionKt$shrinkOut$1.getClass();
                                d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$1, zs9VarR2);
                                if ((11 & 4) != 0) {
                                    d41Var = null;
                                }
                                yj3Var = new yj3(d12.R(5, null));
                                if ((14 & 1) != 0) {
                                    yj3Var = null;
                                }
                                ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                            } else {
                                ze3Var = ye3Var2;
                            }
                            if (i9 != 0) {
                                str3 = "AnimatedVisibility";
                            } else {
                                str3 = str2;
                            }
                            bm6 bm6Var4 = bm6Var2;
                            int i13 = i4 << 3;
                            a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return invoke(((Boolean) obj).booleanValue());
                                }

                                @NotNull
                                public final Boolean invoke(boolean z2) {
                                    return Boolean.valueOf(z2);
                                }
                            }, bm6Var4, x93Var, ze3Var, u44Var, dVar, (i13 & 57344) | (i13 & 896) | 48 | (i13 & 7168) | (i4 & 458752));
                            str2 = str3;
                            bm6Var3 = bm6Var4;
                            ye3Var3 = ze3Var;
                        } else {
                            dVar.J();
                            bm6Var3 = bm6Var2;
                            ye3Var3 = ye3Var2;
                        }
                        w93Var2 = x93Var;
                        to8VarR = dVar.r();
                        if (to8VarR == null) {
                            return;
                        }
                        to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public final void invoke(@Nullable al1 al1Var2, int i14) {
                                b.b(z, bm6Var3, w93Var2, ye3Var3, str2, u44Var, al1Var2, i2 | 1, i3);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((al1) obj, ((Number) obj2).intValue());
                                return Unit.a;
                            }
                        };
                    }
                    i4 |= 196608;
                    if ((i4 & 374491) == 74898) {
                        if (i12 != 0) {
                            bm6Var2 = zl6.a;
                        }
                        if (i5 != 0) {
                            ah6 ah6Var3 = c.a;
                            yj3Var2 = new yj3(d12.R(5, null));
                            if ((14 & 1) != 0) {
                                yj3Var2 = null;
                            }
                            bp8 bp8Var3 = pib.a;
                            zs9 zs9VarR3 = d12.R(1, new j05(jA));
                            EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$2 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    return new j05(m13invokemzRDjE0(((j05) obj).a));
                                }

                                /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                                public final long m13invokemzRDjE0(long j) {
                                    return w34.a(0, 0);
                                }
                            };
                            enterExitTransitionKt$expandIn$2.getClass();
                            d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$2, zs9VarR3);
                            if ((11 & 4) != 0) {
                                d41Var2 = null;
                            }
                            if (yj3Var2 == null) {
                                yj3Var2 = null;
                            }
                            x93Var = new x93(new oja(yj3Var2, d41Var2));
                        }
                        if (i7 != 0) {
                            ah6 ah6Var4 = c.a;
                            bp8 bp8Var4 = pib.a;
                            zs9 zs9VarR4 = d12.R(1, new j05(jA));
                            EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$2 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    return new j05(m14invokemzRDjE0(((j05) obj).a));
                                }

                                /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                                public final long m14invokemzRDjE0(long j) {
                                    return w34.a(0, 0);
                                }
                            };
                            enterExitTransitionKt$shrinkOut$2.getClass();
                            d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$2, zs9VarR4);
                            if ((11 & 4) != 0) {
                                d41Var = null;
                            }
                            yj3Var = new yj3(d12.R(5, null));
                            if ((14 & 1) != 0) {
                                yj3Var = null;
                            }
                            ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                        } else {
                            ze3Var = ye3Var2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        bm6 bm6Var5 = bm6Var2;
                        int i14 = i4 << 3;
                        a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return invoke(((Boolean) obj).booleanValue());
                            }

                            @NotNull
                            public final Boolean invoke(boolean z2) {
                                return Boolean.valueOf(z2);
                            }
                        }, bm6Var5, x93Var, ze3Var, u44Var, dVar, (i14 & 57344) | (i14 & 896) | 48 | (i14 & 7168) | (i4 & 458752));
                        str2 = str3;
                        bm6Var3 = bm6Var5;
                        ye3Var3 = ze3Var;
                    } else {
                        if (i12 != 0) {
                            bm6Var2 = zl6.a;
                        }
                        if (i5 != 0) {
                            ah6 ah6Var5 = c.a;
                            yj3Var2 = new yj3(d12.R(5, null));
                            if ((14 & 1) != 0) {
                                yj3Var2 = null;
                            }
                            bp8 bp8Var5 = pib.a;
                            zs9 zs9VarR5 = d12.R(1, new j05(jA));
                            EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$3 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    return new j05(m13invokemzRDjE0(((j05) obj).a));
                                }

                                /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                                public final long m13invokemzRDjE0(long j) {
                                    return w34.a(0, 0);
                                }
                            };
                            enterExitTransitionKt$expandIn$3.getClass();
                            d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$3, zs9VarR5);
                            if ((11 & 4) != 0) {
                                d41Var2 = null;
                            }
                            if (yj3Var2 == null) {
                                yj3Var2 = null;
                            }
                            x93Var = new x93(new oja(yj3Var2, d41Var2));
                        }
                        if (i7 != 0) {
                            ah6 ah6Var6 = c.a;
                            bp8 bp8Var6 = pib.a;
                            zs9 zs9VarR6 = d12.R(1, new j05(jA));
                            EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$3 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    return new j05(m14invokemzRDjE0(((j05) obj).a));
                                }

                                /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                                public final long m14invokemzRDjE0(long j) {
                                    return w34.a(0, 0);
                                }
                            };
                            enterExitTransitionKt$shrinkOut$3.getClass();
                            d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$3, zs9VarR6);
                            if ((11 & 4) != 0) {
                                d41Var = null;
                            }
                            yj3Var = new yj3(d12.R(5, null));
                            if ((14 & 1) != 0) {
                                yj3Var = null;
                            }
                            ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                        } else {
                            ze3Var = ye3Var2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        bm6 bm6Var6 = bm6Var2;
                        int i15 = i4 << 3;
                        a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return invoke(((Boolean) obj).booleanValue());
                            }

                            @NotNull
                            public final Boolean invoke(boolean z2) {
                                return Boolean.valueOf(z2);
                            }
                        }, bm6Var6, x93Var, ze3Var, u44Var, dVar, (i15 & 57344) | (i15 & 896) | 48 | (i15 & 7168) | (i4 & 458752));
                        str2 = str3;
                        bm6Var3 = bm6Var6;
                        ye3Var3 = ze3Var;
                    }
                    w93Var2 = x93Var;
                    to8VarR = dVar.r();
                    if (to8VarR == null) {
                        return;
                    }
                    to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public final void invoke(@Nullable al1 al1Var2, int i16) {
                            b.b(z, bm6Var3, w93Var2, ye3Var3, str2, u44Var, al1Var2, i2 | 1, i3);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((al1) obj, ((Number) obj2).intValue());
                            return Unit.a;
                        }
                    };
                }
                i4 |= 3072;
                ye3Var2 = ye3Var;
                i9 = i3 & 16;
                if (i9 != 0) {
                    i4 |= 24576;
                    str2 = str;
                } else {
                    str2 = str;
                    if ((i2 & 57344) == 0) {
                        if (dVar.e(str2)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                }
                if ((i3 & 32) != 0) {
                    if ((i2 & 458752) == 0) {
                        if (dVar.e(u44Var)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i4 |= i11;
                    }
                    if ((i4 & 374491) == 74898) {
                        if (i12 != 0) {
                            bm6Var2 = zl6.a;
                        }
                        if (i5 != 0) {
                            ah6 ah6Var7 = c.a;
                            yj3Var2 = new yj3(d12.R(5, null));
                            if ((14 & 1) != 0) {
                                yj3Var2 = null;
                            }
                            bp8 bp8Var7 = pib.a;
                            zs9 zs9VarR7 = d12.R(1, new j05(jA));
                            EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$4 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    return new j05(m13invokemzRDjE0(((j05) obj).a));
                                }

                                /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                                public final long m13invokemzRDjE0(long j) {
                                    return w34.a(0, 0);
                                }
                            };
                            enterExitTransitionKt$expandIn$4.getClass();
                            d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$4, zs9VarR7);
                            if ((11 & 4) != 0) {
                                d41Var2 = null;
                            }
                            if (yj3Var2 == null) {
                                yj3Var2 = null;
                            }
                            x93Var = new x93(new oja(yj3Var2, d41Var2));
                        }
                        if (i7 != 0) {
                            ah6 ah6Var8 = c.a;
                            bp8 bp8Var8 = pib.a;
                            zs9 zs9VarR8 = d12.R(1, new j05(jA));
                            EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$4 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    return new j05(m14invokemzRDjE0(((j05) obj).a));
                                }

                                /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                                public final long m14invokemzRDjE0(long j) {
                                    return w34.a(0, 0);
                                }
                            };
                            enterExitTransitionKt$shrinkOut$4.getClass();
                            d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$4, zs9VarR8);
                            if ((11 & 4) != 0) {
                                d41Var = null;
                            }
                            yj3Var = new yj3(d12.R(5, null));
                            if ((14 & 1) != 0) {
                                yj3Var = null;
                            }
                            ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                        } else {
                            ze3Var = ye3Var2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        bm6 bm6Var7 = bm6Var2;
                        int i16 = i4 << 3;
                        a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return invoke(((Boolean) obj).booleanValue());
                            }

                            @NotNull
                            public final Boolean invoke(boolean z2) {
                                return Boolean.valueOf(z2);
                            }
                        }, bm6Var7, x93Var, ze3Var, u44Var, dVar, (i16 & 57344) | (i16 & 896) | 48 | (i16 & 7168) | (i4 & 458752));
                        str2 = str3;
                        bm6Var3 = bm6Var7;
                        ye3Var3 = ze3Var;
                    } else {
                        if (i12 != 0) {
                            bm6Var2 = zl6.a;
                        }
                        if (i5 != 0) {
                            ah6 ah6Var9 = c.a;
                            yj3Var2 = new yj3(d12.R(5, null));
                            if ((14 & 1) != 0) {
                                yj3Var2 = null;
                            }
                            bp8 bp8Var9 = pib.a;
                            zs9 zs9VarR9 = d12.R(1, new j05(jA));
                            EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$5 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    return new j05(m13invokemzRDjE0(((j05) obj).a));
                                }

                                /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                                public final long m13invokemzRDjE0(long j) {
                                    return w34.a(0, 0);
                                }
                            };
                            enterExitTransitionKt$expandIn$5.getClass();
                            d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$5, zs9VarR9);
                            if ((11 & 4) != 0) {
                                d41Var2 = null;
                            }
                            if (yj3Var2 == null) {
                                yj3Var2 = null;
                            }
                            x93Var = new x93(new oja(yj3Var2, d41Var2));
                        }
                        if (i7 != 0) {
                            ah6 ah6Var10 = c.a;
                            bp8 bp8Var10 = pib.a;
                            zs9 zs9VarR10 = d12.R(1, new j05(jA));
                            EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$5 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    return new j05(m14invokemzRDjE0(((j05) obj).a));
                                }

                                /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                                public final long m14invokemzRDjE0(long j) {
                                    return w34.a(0, 0);
                                }
                            };
                            enterExitTransitionKt$shrinkOut$5.getClass();
                            d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$5, zs9VarR10);
                            if ((11 & 4) != 0) {
                                d41Var = null;
                            }
                            yj3Var = new yj3(d12.R(5, null));
                            if ((14 & 1) != 0) {
                                yj3Var = null;
                            }
                            ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                        } else {
                            ze3Var = ye3Var2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        bm6 bm6Var8 = bm6Var2;
                        int i17 = i4 << 3;
                        a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return invoke(((Boolean) obj).booleanValue());
                            }

                            @NotNull
                            public final Boolean invoke(boolean z2) {
                                return Boolean.valueOf(z2);
                            }
                        }, bm6Var8, x93Var, ze3Var, u44Var, dVar, (i17 & 57344) | (i17 & 896) | 48 | (i17 & 7168) | (i4 & 458752));
                        str2 = str3;
                        bm6Var3 = bm6Var8;
                        ye3Var3 = ze3Var;
                    }
                    w93Var2 = x93Var;
                    to8VarR = dVar.r();
                    if (to8VarR == null) {
                        return;
                    }
                    to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public final void invoke(@Nullable al1 al1Var2, int i18) {
                            b.b(z, bm6Var3, w93Var2, ye3Var3, str2, u44Var, al1Var2, i2 | 1, i3);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((al1) obj, ((Number) obj2).intValue());
                            return Unit.a;
                        }
                    };
                }
                i4 |= 196608;
                if ((i4 & 374491) == 74898) {
                    if (i12 != 0) {
                        bm6Var2 = zl6.a;
                    }
                    if (i5 != 0) {
                        ah6 ah6Var11 = c.a;
                        yj3Var2 = new yj3(d12.R(5, null));
                        if ((14 & 1) != 0) {
                            yj3Var2 = null;
                        }
                        bp8 bp8Var11 = pib.a;
                        zs9 zs9VarR11 = d12.R(1, new j05(jA));
                        EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$6 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new j05(m13invokemzRDjE0(((j05) obj).a));
                            }

                            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                            public final long m13invokemzRDjE0(long j) {
                                return w34.a(0, 0);
                            }
                        };
                        enterExitTransitionKt$expandIn$6.getClass();
                        d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$6, zs9VarR11);
                        if ((11 & 4) != 0) {
                            d41Var2 = null;
                        }
                        if (yj3Var2 == null) {
                            yj3Var2 = null;
                        }
                        x93Var = new x93(new oja(yj3Var2, d41Var2));
                    }
                    if (i7 != 0) {
                        ah6 ah6Var12 = c.a;
                        bp8 bp8Var12 = pib.a;
                        zs9 zs9VarR12 = d12.R(1, new j05(jA));
                        EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$6 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new j05(m14invokemzRDjE0(((j05) obj).a));
                            }

                            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                            public final long m14invokemzRDjE0(long j) {
                                return w34.a(0, 0);
                            }
                        };
                        enterExitTransitionKt$shrinkOut$6.getClass();
                        d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$6, zs9VarR12);
                        if ((11 & 4) != 0) {
                            d41Var = null;
                        }
                        yj3Var = new yj3(d12.R(5, null));
                        if ((14 & 1) != 0) {
                            yj3Var = null;
                        }
                        ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                    } else {
                        ze3Var = ye3Var2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    bm6 bm6Var9 = bm6Var2;
                    int i18 = i4 << 3;
                    a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return invoke(((Boolean) obj).booleanValue());
                        }

                        @NotNull
                        public final Boolean invoke(boolean z2) {
                            return Boolean.valueOf(z2);
                        }
                    }, bm6Var9, x93Var, ze3Var, u44Var, dVar, (i18 & 57344) | (i18 & 896) | 48 | (i18 & 7168) | (i4 & 458752));
                    str2 = str3;
                    bm6Var3 = bm6Var9;
                    ye3Var3 = ze3Var;
                } else {
                    if (i12 != 0) {
                        bm6Var2 = zl6.a;
                    }
                    if (i5 != 0) {
                        ah6 ah6Var13 = c.a;
                        yj3Var2 = new yj3(d12.R(5, null));
                        if ((14 & 1) != 0) {
                            yj3Var2 = null;
                        }
                        bp8 bp8Var13 = pib.a;
                        zs9 zs9VarR13 = d12.R(1, new j05(jA));
                        EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$7 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new j05(m13invokemzRDjE0(((j05) obj).a));
                            }

                            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                            public final long m13invokemzRDjE0(long j) {
                                return w34.a(0, 0);
                            }
                        };
                        enterExitTransitionKt$expandIn$7.getClass();
                        d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$7, zs9VarR13);
                        if ((11 & 4) != 0) {
                            d41Var2 = null;
                        }
                        if (yj3Var2 == null) {
                            yj3Var2 = null;
                        }
                        x93Var = new x93(new oja(yj3Var2, d41Var2));
                    }
                    if (i7 != 0) {
                        ah6 ah6Var14 = c.a;
                        bp8 bp8Var14 = pib.a;
                        zs9 zs9VarR14 = d12.R(1, new j05(jA));
                        EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$7 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new j05(m14invokemzRDjE0(((j05) obj).a));
                            }

                            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                            public final long m14invokemzRDjE0(long j) {
                                return w34.a(0, 0);
                            }
                        };
                        enterExitTransitionKt$shrinkOut$7.getClass();
                        d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$7, zs9VarR14);
                        if ((11 & 4) != 0) {
                            d41Var = null;
                        }
                        yj3Var = new yj3(d12.R(5, null));
                        if ((14 & 1) != 0) {
                            yj3Var = null;
                        }
                        ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                    } else {
                        ze3Var = ye3Var2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    bm6 bm6Var10 = bm6Var2;
                    int i19 = i4 << 3;
                    a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return invoke(((Boolean) obj).booleanValue());
                        }

                        @NotNull
                        public final Boolean invoke(boolean z2) {
                            return Boolean.valueOf(z2);
                        }
                    }, bm6Var10, x93Var, ze3Var, u44Var, dVar, (i19 & 57344) | (i19 & 896) | 48 | (i19 & 7168) | (i4 & 458752));
                    str2 = str3;
                    bm6Var3 = bm6Var10;
                    ye3Var3 = ze3Var;
                }
                w93Var2 = x93Var;
                to8VarR = dVar.r();
                if (to8VarR == null) {
                    return;
                }
                to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public final void invoke(@Nullable al1 al1Var2, int i110) {
                        b.b(z, bm6Var3, w93Var2, ye3Var3, str2, u44Var, al1Var2, i2 | 1, i3);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((al1) obj, ((Number) obj2).intValue());
                        return Unit.a;
                    }
                };
            }
            i4 |= 384;
            x93Var = w93Var;
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & 7168) == 0) {
                    ye3Var2 = ye3Var;
                    if (dVar.e(ye3Var2)) {
                        i8 = VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    i4 |= 24576;
                    str2 = str;
                } else {
                    str2 = str;
                    if ((i2 & 57344) == 0) {
                        if (dVar.e(str2)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                }
                if ((i3 & 32) != 0) {
                    if ((i2 & 458752) == 0) {
                        if (dVar.e(u44Var)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i4 |= i11;
                    }
                    if ((i4 & 374491) == 74898) {
                        if (i12 != 0) {
                            bm6Var2 = zl6.a;
                        }
                        if (i5 != 0) {
                            ah6 ah6Var15 = c.a;
                            yj3Var2 = new yj3(d12.R(5, null));
                            if ((14 & 1) != 0) {
                                yj3Var2 = null;
                            }
                            bp8 bp8Var15 = pib.a;
                            zs9 zs9VarR15 = d12.R(1, new j05(jA));
                            EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$8 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    return new j05(m13invokemzRDjE0(((j05) obj).a));
                                }

                                /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                                public final long m13invokemzRDjE0(long j) {
                                    return w34.a(0, 0);
                                }
                            };
                            enterExitTransitionKt$expandIn$8.getClass();
                            d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$8, zs9VarR15);
                            if ((11 & 4) != 0) {
                                d41Var2 = null;
                            }
                            if (yj3Var2 == null) {
                                yj3Var2 = null;
                            }
                            x93Var = new x93(new oja(yj3Var2, d41Var2));
                        }
                        if (i7 != 0) {
                            ah6 ah6Var16 = c.a;
                            bp8 bp8Var16 = pib.a;
                            zs9 zs9VarR16 = d12.R(1, new j05(jA));
                            EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$8 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    return new j05(m14invokemzRDjE0(((j05) obj).a));
                                }

                                /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                                public final long m14invokemzRDjE0(long j) {
                                    return w34.a(0, 0);
                                }
                            };
                            enterExitTransitionKt$shrinkOut$8.getClass();
                            d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$8, zs9VarR16);
                            if ((11 & 4) != 0) {
                                d41Var = null;
                            }
                            yj3Var = new yj3(d12.R(5, null));
                            if ((14 & 1) != 0) {
                                yj3Var = null;
                            }
                            ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                        } else {
                            ze3Var = ye3Var2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        bm6 bm6Var11 = bm6Var2;
                        int i110 = i4 << 3;
                        a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return invoke(((Boolean) obj).booleanValue());
                            }

                            @NotNull
                            public final Boolean invoke(boolean z2) {
                                return Boolean.valueOf(z2);
                            }
                        }, bm6Var11, x93Var, ze3Var, u44Var, dVar, (i110 & 57344) | (i110 & 896) | 48 | (i110 & 7168) | (i4 & 458752));
                        str2 = str3;
                        bm6Var3 = bm6Var11;
                        ye3Var3 = ze3Var;
                    } else {
                        if (i12 != 0) {
                            bm6Var2 = zl6.a;
                        }
                        if (i5 != 0) {
                            ah6 ah6Var17 = c.a;
                            yj3Var2 = new yj3(d12.R(5, null));
                            if ((14 & 1) != 0) {
                                yj3Var2 = null;
                            }
                            bp8 bp8Var17 = pib.a;
                            zs9 zs9VarR17 = d12.R(1, new j05(jA));
                            EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$9 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    return new j05(m13invokemzRDjE0(((j05) obj).a));
                                }

                                /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                                public final long m13invokemzRDjE0(long j) {
                                    return w34.a(0, 0);
                                }
                            };
                            enterExitTransitionKt$expandIn$9.getClass();
                            d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$9, zs9VarR17);
                            if ((11 & 4) != 0) {
                                d41Var2 = null;
                            }
                            if (yj3Var2 == null) {
                                yj3Var2 = null;
                            }
                            x93Var = new x93(new oja(yj3Var2, d41Var2));
                        }
                        if (i7 != 0) {
                            ah6 ah6Var18 = c.a;
                            bp8 bp8Var18 = pib.a;
                            zs9 zs9VarR18 = d12.R(1, new j05(jA));
                            EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$9 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    return new j05(m14invokemzRDjE0(((j05) obj).a));
                                }

                                /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                                public final long m14invokemzRDjE0(long j) {
                                    return w34.a(0, 0);
                                }
                            };
                            enterExitTransitionKt$shrinkOut$9.getClass();
                            d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$9, zs9VarR18);
                            if ((11 & 4) != 0) {
                                d41Var = null;
                            }
                            yj3Var = new yj3(d12.R(5, null));
                            if ((14 & 1) != 0) {
                                yj3Var = null;
                            }
                            ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                        } else {
                            ze3Var = ye3Var2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        bm6 bm6Var12 = bm6Var2;
                        int i111 = i4 << 3;
                        a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return invoke(((Boolean) obj).booleanValue());
                            }

                            @NotNull
                            public final Boolean invoke(boolean z2) {
                                return Boolean.valueOf(z2);
                            }
                        }, bm6Var12, x93Var, ze3Var, u44Var, dVar, (i111 & 57344) | (i111 & 896) | 48 | (i111 & 7168) | (i4 & 458752));
                        str2 = str3;
                        bm6Var3 = bm6Var12;
                        ye3Var3 = ze3Var;
                    }
                    w93Var2 = x93Var;
                    to8VarR = dVar.r();
                    if (to8VarR == null) {
                        return;
                    }
                    to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public final void invoke(@Nullable al1 al1Var2, int i112) {
                            b.b(z, bm6Var3, w93Var2, ye3Var3, str2, u44Var, al1Var2, i2 | 1, i3);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((al1) obj, ((Number) obj2).intValue());
                            return Unit.a;
                        }
                    };
                }
                i4 |= 196608;
                if ((i4 & 374491) == 74898) {
                    if (i12 != 0) {
                        bm6Var2 = zl6.a;
                    }
                    if (i5 != 0) {
                        ah6 ah6Var19 = c.a;
                        yj3Var2 = new yj3(d12.R(5, null));
                        if ((14 & 1) != 0) {
                            yj3Var2 = null;
                        }
                        bp8 bp8Var19 = pib.a;
                        zs9 zs9VarR19 = d12.R(1, new j05(jA));
                        EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$10 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new j05(m13invokemzRDjE0(((j05) obj).a));
                            }

                            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                            public final long m13invokemzRDjE0(long j) {
                                return w34.a(0, 0);
                            }
                        };
                        enterExitTransitionKt$expandIn$10.getClass();
                        d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$10, zs9VarR19);
                        if ((11 & 4) != 0) {
                            d41Var2 = null;
                        }
                        if (yj3Var2 == null) {
                            yj3Var2 = null;
                        }
                        x93Var = new x93(new oja(yj3Var2, d41Var2));
                    }
                    if (i7 != 0) {
                        ah6 ah6Var110 = c.a;
                        bp8 bp8Var110 = pib.a;
                        zs9 zs9VarR110 = d12.R(1, new j05(jA));
                        EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$10 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new j05(m14invokemzRDjE0(((j05) obj).a));
                            }

                            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                            public final long m14invokemzRDjE0(long j) {
                                return w34.a(0, 0);
                            }
                        };
                        enterExitTransitionKt$shrinkOut$10.getClass();
                        d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$10, zs9VarR110);
                        if ((11 & 4) != 0) {
                            d41Var = null;
                        }
                        yj3Var = new yj3(d12.R(5, null));
                        if ((14 & 1) != 0) {
                            yj3Var = null;
                        }
                        ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                    } else {
                        ze3Var = ye3Var2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    bm6 bm6Var13 = bm6Var2;
                    int i112 = i4 << 3;
                    a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return invoke(((Boolean) obj).booleanValue());
                        }

                        @NotNull
                        public final Boolean invoke(boolean z2) {
                            return Boolean.valueOf(z2);
                        }
                    }, bm6Var13, x93Var, ze3Var, u44Var, dVar, (i112 & 57344) | (i112 & 896) | 48 | (i112 & 7168) | (i4 & 458752));
                    str2 = str3;
                    bm6Var3 = bm6Var13;
                    ye3Var3 = ze3Var;
                } else {
                    if (i12 != 0) {
                        bm6Var2 = zl6.a;
                    }
                    if (i5 != 0) {
                        ah6 ah6Var111 = c.a;
                        yj3Var2 = new yj3(d12.R(5, null));
                        if ((14 & 1) != 0) {
                            yj3Var2 = null;
                        }
                        bp8 bp8Var111 = pib.a;
                        zs9 zs9VarR111 = d12.R(1, new j05(jA));
                        EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$11 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new j05(m13invokemzRDjE0(((j05) obj).a));
                            }

                            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                            public final long m13invokemzRDjE0(long j) {
                                return w34.a(0, 0);
                            }
                        };
                        enterExitTransitionKt$expandIn$11.getClass();
                        d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$11, zs9VarR111);
                        if ((11 & 4) != 0) {
                            d41Var2 = null;
                        }
                        if (yj3Var2 == null) {
                            yj3Var2 = null;
                        }
                        x93Var = new x93(new oja(yj3Var2, d41Var2));
                    }
                    if (i7 != 0) {
                        ah6 ah6Var112 = c.a;
                        bp8 bp8Var112 = pib.a;
                        zs9 zs9VarR112 = d12.R(1, new j05(jA));
                        EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$11 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new j05(m14invokemzRDjE0(((j05) obj).a));
                            }

                            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                            public final long m14invokemzRDjE0(long j) {
                                return w34.a(0, 0);
                            }
                        };
                        enterExitTransitionKt$shrinkOut$11.getClass();
                        d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$11, zs9VarR112);
                        if ((11 & 4) != 0) {
                            d41Var = null;
                        }
                        yj3Var = new yj3(d12.R(5, null));
                        if ((14 & 1) != 0) {
                            yj3Var = null;
                        }
                        ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                    } else {
                        ze3Var = ye3Var2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    bm6 bm6Var14 = bm6Var2;
                    int i113 = i4 << 3;
                    a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return invoke(((Boolean) obj).booleanValue());
                        }

                        @NotNull
                        public final Boolean invoke(boolean z2) {
                            return Boolean.valueOf(z2);
                        }
                    }, bm6Var14, x93Var, ze3Var, u44Var, dVar, (i113 & 57344) | (i113 & 896) | 48 | (i113 & 7168) | (i4 & 458752));
                    str2 = str3;
                    bm6Var3 = bm6Var14;
                    ye3Var3 = ze3Var;
                }
                w93Var2 = x93Var;
                to8VarR = dVar.r();
                if (to8VarR == null) {
                    return;
                }
                to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public final void invoke(@Nullable al1 al1Var2, int i114) {
                        b.b(z, bm6Var3, w93Var2, ye3Var3, str2, u44Var, al1Var2, i2 | 1, i3);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((al1) obj, ((Number) obj2).intValue());
                        return Unit.a;
                    }
                };
            }
            i4 |= 3072;
            ye3Var2 = ye3Var;
            i9 = i3 & 16;
            if (i9 != 0) {
                i4 |= 24576;
                str2 = str;
            } else {
                str2 = str;
                if ((i2 & 57344) == 0) {
                    if (dVar.e(str2)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
            }
            if ((i3 & 32) != 0) {
                if ((i2 & 458752) == 0) {
                    if (dVar.e(u44Var)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                if ((i4 & 374491) == 74898) {
                    if (i12 != 0) {
                        bm6Var2 = zl6.a;
                    }
                    if (i5 != 0) {
                        ah6 ah6Var113 = c.a;
                        yj3Var2 = new yj3(d12.R(5, null));
                        if ((14 & 1) != 0) {
                            yj3Var2 = null;
                        }
                        bp8 bp8Var113 = pib.a;
                        zs9 zs9VarR113 = d12.R(1, new j05(jA));
                        EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$12 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new j05(m13invokemzRDjE0(((j05) obj).a));
                            }

                            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                            public final long m13invokemzRDjE0(long j) {
                                return w34.a(0, 0);
                            }
                        };
                        enterExitTransitionKt$expandIn$12.getClass();
                        d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$12, zs9VarR113);
                        if ((11 & 4) != 0) {
                            d41Var2 = null;
                        }
                        if (yj3Var2 == null) {
                            yj3Var2 = null;
                        }
                        x93Var = new x93(new oja(yj3Var2, d41Var2));
                    }
                    if (i7 != 0) {
                        ah6 ah6Var114 = c.a;
                        bp8 bp8Var114 = pib.a;
                        zs9 zs9VarR114 = d12.R(1, new j05(jA));
                        EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$12 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new j05(m14invokemzRDjE0(((j05) obj).a));
                            }

                            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                            public final long m14invokemzRDjE0(long j) {
                                return w34.a(0, 0);
                            }
                        };
                        enterExitTransitionKt$shrinkOut$12.getClass();
                        d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$12, zs9VarR114);
                        if ((11 & 4) != 0) {
                            d41Var = null;
                        }
                        yj3Var = new yj3(d12.R(5, null));
                        if ((14 & 1) != 0) {
                            yj3Var = null;
                        }
                        ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                    } else {
                        ze3Var = ye3Var2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    bm6 bm6Var15 = bm6Var2;
                    int i114 = i4 << 3;
                    a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return invoke(((Boolean) obj).booleanValue());
                        }

                        @NotNull
                        public final Boolean invoke(boolean z2) {
                            return Boolean.valueOf(z2);
                        }
                    }, bm6Var15, x93Var, ze3Var, u44Var, dVar, (i114 & 57344) | (i114 & 896) | 48 | (i114 & 7168) | (i4 & 458752));
                    str2 = str3;
                    bm6Var3 = bm6Var15;
                    ye3Var3 = ze3Var;
                } else {
                    if (i12 != 0) {
                        bm6Var2 = zl6.a;
                    }
                    if (i5 != 0) {
                        ah6 ah6Var115 = c.a;
                        yj3Var2 = new yj3(d12.R(5, null));
                        if ((14 & 1) != 0) {
                            yj3Var2 = null;
                        }
                        bp8 bp8Var115 = pib.a;
                        zs9 zs9VarR115 = d12.R(1, new j05(jA));
                        EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$13 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new j05(m13invokemzRDjE0(((j05) obj).a));
                            }

                            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                            public final long m13invokemzRDjE0(long j) {
                                return w34.a(0, 0);
                            }
                        };
                        enterExitTransitionKt$expandIn$13.getClass();
                        d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$13, zs9VarR115);
                        if ((11 & 4) != 0) {
                            d41Var2 = null;
                        }
                        if (yj3Var2 == null) {
                            yj3Var2 = null;
                        }
                        x93Var = new x93(new oja(yj3Var2, d41Var2));
                    }
                    if (i7 != 0) {
                        ah6 ah6Var116 = c.a;
                        bp8 bp8Var116 = pib.a;
                        zs9 zs9VarR116 = d12.R(1, new j05(jA));
                        EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$13 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new j05(m14invokemzRDjE0(((j05) obj).a));
                            }

                            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                            public final long m14invokemzRDjE0(long j) {
                                return w34.a(0, 0);
                            }
                        };
                        enterExitTransitionKt$shrinkOut$13.getClass();
                        d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$13, zs9VarR116);
                        if ((11 & 4) != 0) {
                            d41Var = null;
                        }
                        yj3Var = new yj3(d12.R(5, null));
                        if ((14 & 1) != 0) {
                            yj3Var = null;
                        }
                        ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                    } else {
                        ze3Var = ye3Var2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    bm6 bm6Var16 = bm6Var2;
                    int i115 = i4 << 3;
                    a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return invoke(((Boolean) obj).booleanValue());
                        }

                        @NotNull
                        public final Boolean invoke(boolean z2) {
                            return Boolean.valueOf(z2);
                        }
                    }, bm6Var16, x93Var, ze3Var, u44Var, dVar, (i115 & 57344) | (i115 & 896) | 48 | (i115 & 7168) | (i4 & 458752));
                    str2 = str3;
                    bm6Var3 = bm6Var16;
                    ye3Var3 = ze3Var;
                }
                w93Var2 = x93Var;
                to8VarR = dVar.r();
                if (to8VarR == null) {
                    return;
                }
                to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public final void invoke(@Nullable al1 al1Var2, int i116) {
                        b.b(z, bm6Var3, w93Var2, ye3Var3, str2, u44Var, al1Var2, i2 | 1, i3);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((al1) obj, ((Number) obj2).intValue());
                        return Unit.a;
                    }
                };
            }
            i4 |= 196608;
            if ((i4 & 374491) == 74898) {
                if (i12 != 0) {
                    bm6Var2 = zl6.a;
                }
                if (i5 != 0) {
                    ah6 ah6Var117 = c.a;
                    yj3Var2 = new yj3(d12.R(5, null));
                    if ((14 & 1) != 0) {
                        yj3Var2 = null;
                    }
                    bp8 bp8Var117 = pib.a;
                    zs9 zs9VarR117 = d12.R(1, new j05(jA));
                    EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$14 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            return new j05(m13invokemzRDjE0(((j05) obj).a));
                        }

                        /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                        public final long m13invokemzRDjE0(long j) {
                            return w34.a(0, 0);
                        }
                    };
                    enterExitTransitionKt$expandIn$14.getClass();
                    d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$14, zs9VarR117);
                    if ((11 & 4) != 0) {
                        d41Var2 = null;
                    }
                    if (yj3Var2 == null) {
                        yj3Var2 = null;
                    }
                    x93Var = new x93(new oja(yj3Var2, d41Var2));
                }
                if (i7 != 0) {
                    ah6 ah6Var118 = c.a;
                    bp8 bp8Var118 = pib.a;
                    zs9 zs9VarR118 = d12.R(1, new j05(jA));
                    EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$14 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            return new j05(m14invokemzRDjE0(((j05) obj).a));
                        }

                        /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                        public final long m14invokemzRDjE0(long j) {
                            return w34.a(0, 0);
                        }
                    };
                    enterExitTransitionKt$shrinkOut$14.getClass();
                    d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$14, zs9VarR118);
                    if ((11 & 4) != 0) {
                        d41Var = null;
                    }
                    yj3Var = new yj3(d12.R(5, null));
                    if ((14 & 1) != 0) {
                        yj3Var = null;
                    }
                    ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                } else {
                    ze3Var = ye3Var2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                bm6 bm6Var17 = bm6Var2;
                int i116 = i4 << 3;
                a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke(((Boolean) obj).booleanValue());
                    }

                    @NotNull
                    public final Boolean invoke(boolean z2) {
                        return Boolean.valueOf(z2);
                    }
                }, bm6Var17, x93Var, ze3Var, u44Var, dVar, (i116 & 57344) | (i116 & 896) | 48 | (i116 & 7168) | (i4 & 458752));
                str2 = str3;
                bm6Var3 = bm6Var17;
                ye3Var3 = ze3Var;
            } else {
                if (i12 != 0) {
                    bm6Var2 = zl6.a;
                }
                if (i5 != 0) {
                    ah6 ah6Var119 = c.a;
                    yj3Var2 = new yj3(d12.R(5, null));
                    if ((14 & 1) != 0) {
                        yj3Var2 = null;
                    }
                    bp8 bp8Var119 = pib.a;
                    zs9 zs9VarR119 = d12.R(1, new j05(jA));
                    EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$15 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            return new j05(m13invokemzRDjE0(((j05) obj).a));
                        }

                        /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                        public final long m13invokemzRDjE0(long j) {
                            return w34.a(0, 0);
                        }
                    };
                    enterExitTransitionKt$expandIn$15.getClass();
                    d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$15, zs9VarR119);
                    if ((11 & 4) != 0) {
                        d41Var2 = null;
                    }
                    if (yj3Var2 == null) {
                        yj3Var2 = null;
                    }
                    x93Var = new x93(new oja(yj3Var2, d41Var2));
                }
                if (i7 != 0) {
                    ah6 ah6Var1110 = c.a;
                    bp8 bp8Var1110 = pib.a;
                    zs9 zs9VarR1110 = d12.R(1, new j05(jA));
                    EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$15 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            return new j05(m14invokemzRDjE0(((j05) obj).a));
                        }

                        /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                        public final long m14invokemzRDjE0(long j) {
                            return w34.a(0, 0);
                        }
                    };
                    enterExitTransitionKt$shrinkOut$15.getClass();
                    d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$15, zs9VarR1110);
                    if ((11 & 4) != 0) {
                        d41Var = null;
                    }
                    yj3Var = new yj3(d12.R(5, null));
                    if ((14 & 1) != 0) {
                        yj3Var = null;
                    }
                    ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                } else {
                    ze3Var = ye3Var2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                bm6 bm6Var18 = bm6Var2;
                int i117 = i4 << 3;
                a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke(((Boolean) obj).booleanValue());
                    }

                    @NotNull
                    public final Boolean invoke(boolean z2) {
                        return Boolean.valueOf(z2);
                    }
                }, bm6Var18, x93Var, ze3Var, u44Var, dVar, (i117 & 57344) | (i117 & 896) | 48 | (i117 & 7168) | (i4 & 458752));
                str2 = str3;
                bm6Var3 = bm6Var18;
                ye3Var3 = ze3Var;
            }
            w93Var2 = x93Var;
            to8VarR = dVar.r();
            if (to8VarR == null) {
                return;
            }
            to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final void invoke(@Nullable al1 al1Var2, int i118) {
                    b.b(z, bm6Var3, w93Var2, ye3Var3, str2, u44Var, al1Var2, i2 | 1, i3);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((al1) obj, ((Number) obj2).intValue());
                    return Unit.a;
                }
            };
        }
        i4 |= 48;
        bm6Var2 = bm6Var;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 896) == 0) {
                x93Var = w93Var;
                if (dVar.e(x93Var)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & 7168) == 0) {
                    ye3Var2 = ye3Var;
                    if (dVar.e(ye3Var2)) {
                        i8 = VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    i4 |= 24576;
                    str2 = str;
                } else {
                    str2 = str;
                    if ((i2 & 57344) == 0) {
                        if (dVar.e(str2)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                }
                if ((i3 & 32) != 0) {
                    if ((i2 & 458752) == 0) {
                        if (dVar.e(u44Var)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i4 |= i11;
                    }
                    if ((i4 & 374491) == 74898) {
                        if (i12 != 0) {
                            bm6Var2 = zl6.a;
                        }
                        if (i5 != 0) {
                            ah6 ah6Var1111 = c.a;
                            yj3Var2 = new yj3(d12.R(5, null));
                            if ((14 & 1) != 0) {
                                yj3Var2 = null;
                            }
                            bp8 bp8Var1111 = pib.a;
                            zs9 zs9VarR1111 = d12.R(1, new j05(jA));
                            EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$16 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    return new j05(m13invokemzRDjE0(((j05) obj).a));
                                }

                                /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                                public final long m13invokemzRDjE0(long j) {
                                    return w34.a(0, 0);
                                }
                            };
                            enterExitTransitionKt$expandIn$16.getClass();
                            d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$16, zs9VarR1111);
                            if ((11 & 4) != 0) {
                                d41Var2 = null;
                            }
                            if (yj3Var2 == null) {
                                yj3Var2 = null;
                            }
                            x93Var = new x93(new oja(yj3Var2, d41Var2));
                        }
                        if (i7 != 0) {
                            ah6 ah6Var1112 = c.a;
                            bp8 bp8Var1112 = pib.a;
                            zs9 zs9VarR1112 = d12.R(1, new j05(jA));
                            EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$16 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    return new j05(m14invokemzRDjE0(((j05) obj).a));
                                }

                                /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                                public final long m14invokemzRDjE0(long j) {
                                    return w34.a(0, 0);
                                }
                            };
                            enterExitTransitionKt$shrinkOut$16.getClass();
                            d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$16, zs9VarR1112);
                            if ((11 & 4) != 0) {
                                d41Var = null;
                            }
                            yj3Var = new yj3(d12.R(5, null));
                            if ((14 & 1) != 0) {
                                yj3Var = null;
                            }
                            ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                        } else {
                            ze3Var = ye3Var2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        bm6 bm6Var19 = bm6Var2;
                        int i118 = i4 << 3;
                        a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return invoke(((Boolean) obj).booleanValue());
                            }

                            @NotNull
                            public final Boolean invoke(boolean z2) {
                                return Boolean.valueOf(z2);
                            }
                        }, bm6Var19, x93Var, ze3Var, u44Var, dVar, (i118 & 57344) | (i118 & 896) | 48 | (i118 & 7168) | (i4 & 458752));
                        str2 = str3;
                        bm6Var3 = bm6Var19;
                        ye3Var3 = ze3Var;
                    } else {
                        if (i12 != 0) {
                            bm6Var2 = zl6.a;
                        }
                        if (i5 != 0) {
                            ah6 ah6Var1113 = c.a;
                            yj3Var2 = new yj3(d12.R(5, null));
                            if ((14 & 1) != 0) {
                                yj3Var2 = null;
                            }
                            bp8 bp8Var1113 = pib.a;
                            zs9 zs9VarR1113 = d12.R(1, new j05(jA));
                            EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$17 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    return new j05(m13invokemzRDjE0(((j05) obj).a));
                                }

                                /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                                public final long m13invokemzRDjE0(long j) {
                                    return w34.a(0, 0);
                                }
                            };
                            enterExitTransitionKt$expandIn$17.getClass();
                            d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$17, zs9VarR1113);
                            if ((11 & 4) != 0) {
                                d41Var2 = null;
                            }
                            if (yj3Var2 == null) {
                                yj3Var2 = null;
                            }
                            x93Var = new x93(new oja(yj3Var2, d41Var2));
                        }
                        if (i7 != 0) {
                            ah6 ah6Var1114 = c.a;
                            bp8 bp8Var1114 = pib.a;
                            zs9 zs9VarR1114 = d12.R(1, new j05(jA));
                            EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$17 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    return new j05(m14invokemzRDjE0(((j05) obj).a));
                                }

                                /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                                public final long m14invokemzRDjE0(long j) {
                                    return w34.a(0, 0);
                                }
                            };
                            enterExitTransitionKt$shrinkOut$17.getClass();
                            d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$17, zs9VarR1114);
                            if ((11 & 4) != 0) {
                                d41Var = null;
                            }
                            yj3Var = new yj3(d12.R(5, null));
                            if ((14 & 1) != 0) {
                                yj3Var = null;
                            }
                            ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                        } else {
                            ze3Var = ye3Var2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        bm6 bm6Var110 = bm6Var2;
                        int i119 = i4 << 3;
                        a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return invoke(((Boolean) obj).booleanValue());
                            }

                            @NotNull
                            public final Boolean invoke(boolean z2) {
                                return Boolean.valueOf(z2);
                            }
                        }, bm6Var110, x93Var, ze3Var, u44Var, dVar, (i119 & 57344) | (i119 & 896) | 48 | (i119 & 7168) | (i4 & 458752));
                        str2 = str3;
                        bm6Var3 = bm6Var110;
                        ye3Var3 = ze3Var;
                    }
                    w93Var2 = x93Var;
                    to8VarR = dVar.r();
                    if (to8VarR == null) {
                        return;
                    }
                    to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public final void invoke(@Nullable al1 al1Var2, int i1110) {
                            b.b(z, bm6Var3, w93Var2, ye3Var3, str2, u44Var, al1Var2, i2 | 1, i3);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((al1) obj, ((Number) obj2).intValue());
                            return Unit.a;
                        }
                    };
                }
                i4 |= 196608;
                if ((i4 & 374491) == 74898) {
                    if (i12 != 0) {
                        bm6Var2 = zl6.a;
                    }
                    if (i5 != 0) {
                        ah6 ah6Var1115 = c.a;
                        yj3Var2 = new yj3(d12.R(5, null));
                        if ((14 & 1) != 0) {
                            yj3Var2 = null;
                        }
                        bp8 bp8Var1115 = pib.a;
                        zs9 zs9VarR1115 = d12.R(1, new j05(jA));
                        EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$18 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new j05(m13invokemzRDjE0(((j05) obj).a));
                            }

                            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                            public final long m13invokemzRDjE0(long j) {
                                return w34.a(0, 0);
                            }
                        };
                        enterExitTransitionKt$expandIn$18.getClass();
                        d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$18, zs9VarR1115);
                        if ((11 & 4) != 0) {
                            d41Var2 = null;
                        }
                        if (yj3Var2 == null) {
                            yj3Var2 = null;
                        }
                        x93Var = new x93(new oja(yj3Var2, d41Var2));
                    }
                    if (i7 != 0) {
                        ah6 ah6Var1116 = c.a;
                        bp8 bp8Var1116 = pib.a;
                        zs9 zs9VarR1116 = d12.R(1, new j05(jA));
                        EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$18 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new j05(m14invokemzRDjE0(((j05) obj).a));
                            }

                            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                            public final long m14invokemzRDjE0(long j) {
                                return w34.a(0, 0);
                            }
                        };
                        enterExitTransitionKt$shrinkOut$18.getClass();
                        d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$18, zs9VarR1116);
                        if ((11 & 4) != 0) {
                            d41Var = null;
                        }
                        yj3Var = new yj3(d12.R(5, null));
                        if ((14 & 1) != 0) {
                            yj3Var = null;
                        }
                        ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                    } else {
                        ze3Var = ye3Var2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    bm6 bm6Var111 = bm6Var2;
                    int i1110 = i4 << 3;
                    a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return invoke(((Boolean) obj).booleanValue());
                        }

                        @NotNull
                        public final Boolean invoke(boolean z2) {
                            return Boolean.valueOf(z2);
                        }
                    }, bm6Var111, x93Var, ze3Var, u44Var, dVar, (i1110 & 57344) | (i1110 & 896) | 48 | (i1110 & 7168) | (i4 & 458752));
                    str2 = str3;
                    bm6Var3 = bm6Var111;
                    ye3Var3 = ze3Var;
                } else {
                    if (i12 != 0) {
                        bm6Var2 = zl6.a;
                    }
                    if (i5 != 0) {
                        ah6 ah6Var1117 = c.a;
                        yj3Var2 = new yj3(d12.R(5, null));
                        if ((14 & 1) != 0) {
                            yj3Var2 = null;
                        }
                        bp8 bp8Var1117 = pib.a;
                        zs9 zs9VarR1117 = d12.R(1, new j05(jA));
                        EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$19 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new j05(m13invokemzRDjE0(((j05) obj).a));
                            }

                            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                            public final long m13invokemzRDjE0(long j) {
                                return w34.a(0, 0);
                            }
                        };
                        enterExitTransitionKt$expandIn$19.getClass();
                        d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$19, zs9VarR1117);
                        if ((11 & 4) != 0) {
                            d41Var2 = null;
                        }
                        if (yj3Var2 == null) {
                            yj3Var2 = null;
                        }
                        x93Var = new x93(new oja(yj3Var2, d41Var2));
                    }
                    if (i7 != 0) {
                        ah6 ah6Var1118 = c.a;
                        bp8 bp8Var1118 = pib.a;
                        zs9 zs9VarR1118 = d12.R(1, new j05(jA));
                        EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$19 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new j05(m14invokemzRDjE0(((j05) obj).a));
                            }

                            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                            public final long m14invokemzRDjE0(long j) {
                                return w34.a(0, 0);
                            }
                        };
                        enterExitTransitionKt$shrinkOut$19.getClass();
                        d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$19, zs9VarR1118);
                        if ((11 & 4) != 0) {
                            d41Var = null;
                        }
                        yj3Var = new yj3(d12.R(5, null));
                        if ((14 & 1) != 0) {
                            yj3Var = null;
                        }
                        ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                    } else {
                        ze3Var = ye3Var2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    bm6 bm6Var112 = bm6Var2;
                    int i1111 = i4 << 3;
                    a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return invoke(((Boolean) obj).booleanValue());
                        }

                        @NotNull
                        public final Boolean invoke(boolean z2) {
                            return Boolean.valueOf(z2);
                        }
                    }, bm6Var112, x93Var, ze3Var, u44Var, dVar, (i1111 & 57344) | (i1111 & 896) | 48 | (i1111 & 7168) | (i4 & 458752));
                    str2 = str3;
                    bm6Var3 = bm6Var112;
                    ye3Var3 = ze3Var;
                }
                w93Var2 = x93Var;
                to8VarR = dVar.r();
                if (to8VarR == null) {
                    return;
                }
                to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public final void invoke(@Nullable al1 al1Var2, int i1112) {
                        b.b(z, bm6Var3, w93Var2, ye3Var3, str2, u44Var, al1Var2, i2 | 1, i3);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((al1) obj, ((Number) obj2).intValue());
                        return Unit.a;
                    }
                };
            }
            i4 |= 3072;
            ye3Var2 = ye3Var;
            i9 = i3 & 16;
            if (i9 != 0) {
                i4 |= 24576;
                str2 = str;
            } else {
                str2 = str;
                if ((i2 & 57344) == 0) {
                    if (dVar.e(str2)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
            }
            if ((i3 & 32) != 0) {
                if ((i2 & 458752) == 0) {
                    if (dVar.e(u44Var)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                if ((i4 & 374491) == 74898) {
                    if (i12 != 0) {
                        bm6Var2 = zl6.a;
                    }
                    if (i5 != 0) {
                        ah6 ah6Var1119 = c.a;
                        yj3Var2 = new yj3(d12.R(5, null));
                        if ((14 & 1) != 0) {
                            yj3Var2 = null;
                        }
                        bp8 bp8Var1119 = pib.a;
                        zs9 zs9VarR1119 = d12.R(1, new j05(jA));
                        EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$110 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new j05(m13invokemzRDjE0(((j05) obj).a));
                            }

                            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                            public final long m13invokemzRDjE0(long j) {
                                return w34.a(0, 0);
                            }
                        };
                        enterExitTransitionKt$expandIn$110.getClass();
                        d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$110, zs9VarR1119);
                        if ((11 & 4) != 0) {
                            d41Var2 = null;
                        }
                        if (yj3Var2 == null) {
                            yj3Var2 = null;
                        }
                        x93Var = new x93(new oja(yj3Var2, d41Var2));
                    }
                    if (i7 != 0) {
                        ah6 ah6Var11110 = c.a;
                        bp8 bp8Var11110 = pib.a;
                        zs9 zs9VarR11110 = d12.R(1, new j05(jA));
                        EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$110 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new j05(m14invokemzRDjE0(((j05) obj).a));
                            }

                            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                            public final long m14invokemzRDjE0(long j) {
                                return w34.a(0, 0);
                            }
                        };
                        enterExitTransitionKt$shrinkOut$110.getClass();
                        d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$110, zs9VarR11110);
                        if ((11 & 4) != 0) {
                            d41Var = null;
                        }
                        yj3Var = new yj3(d12.R(5, null));
                        if ((14 & 1) != 0) {
                            yj3Var = null;
                        }
                        ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                    } else {
                        ze3Var = ye3Var2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    bm6 bm6Var113 = bm6Var2;
                    int i1112 = i4 << 3;
                    a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return invoke(((Boolean) obj).booleanValue());
                        }

                        @NotNull
                        public final Boolean invoke(boolean z2) {
                            return Boolean.valueOf(z2);
                        }
                    }, bm6Var113, x93Var, ze3Var, u44Var, dVar, (i1112 & 57344) | (i1112 & 896) | 48 | (i1112 & 7168) | (i4 & 458752));
                    str2 = str3;
                    bm6Var3 = bm6Var113;
                    ye3Var3 = ze3Var;
                } else {
                    if (i12 != 0) {
                        bm6Var2 = zl6.a;
                    }
                    if (i5 != 0) {
                        ah6 ah6Var11111 = c.a;
                        yj3Var2 = new yj3(d12.R(5, null));
                        if ((14 & 1) != 0) {
                            yj3Var2 = null;
                        }
                        bp8 bp8Var11111 = pib.a;
                        zs9 zs9VarR11111 = d12.R(1, new j05(jA));
                        EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$111 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new j05(m13invokemzRDjE0(((j05) obj).a));
                            }

                            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                            public final long m13invokemzRDjE0(long j) {
                                return w34.a(0, 0);
                            }
                        };
                        enterExitTransitionKt$expandIn$111.getClass();
                        d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$111, zs9VarR11111);
                        if ((11 & 4) != 0) {
                            d41Var2 = null;
                        }
                        if (yj3Var2 == null) {
                            yj3Var2 = null;
                        }
                        x93Var = new x93(new oja(yj3Var2, d41Var2));
                    }
                    if (i7 != 0) {
                        ah6 ah6Var11112 = c.a;
                        bp8 bp8Var11112 = pib.a;
                        zs9 zs9VarR11112 = d12.R(1, new j05(jA));
                        EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$111 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new j05(m14invokemzRDjE0(((j05) obj).a));
                            }

                            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                            public final long m14invokemzRDjE0(long j) {
                                return w34.a(0, 0);
                            }
                        };
                        enterExitTransitionKt$shrinkOut$111.getClass();
                        d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$111, zs9VarR11112);
                        if ((11 & 4) != 0) {
                            d41Var = null;
                        }
                        yj3Var = new yj3(d12.R(5, null));
                        if ((14 & 1) != 0) {
                            yj3Var = null;
                        }
                        ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                    } else {
                        ze3Var = ye3Var2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    bm6 bm6Var114 = bm6Var2;
                    int i1113 = i4 << 3;
                    a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return invoke(((Boolean) obj).booleanValue());
                        }

                        @NotNull
                        public final Boolean invoke(boolean z2) {
                            return Boolean.valueOf(z2);
                        }
                    }, bm6Var114, x93Var, ze3Var, u44Var, dVar, (i1113 & 57344) | (i1113 & 896) | 48 | (i1113 & 7168) | (i4 & 458752));
                    str2 = str3;
                    bm6Var3 = bm6Var114;
                    ye3Var3 = ze3Var;
                }
                w93Var2 = x93Var;
                to8VarR = dVar.r();
                if (to8VarR == null) {
                    return;
                }
                to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public final void invoke(@Nullable al1 al1Var2, int i1114) {
                        b.b(z, bm6Var3, w93Var2, ye3Var3, str2, u44Var, al1Var2, i2 | 1, i3);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((al1) obj, ((Number) obj2).intValue());
                        return Unit.a;
                    }
                };
            }
            i4 |= 196608;
            if ((i4 & 374491) == 74898) {
                if (i12 != 0) {
                    bm6Var2 = zl6.a;
                }
                if (i5 != 0) {
                    ah6 ah6Var11113 = c.a;
                    yj3Var2 = new yj3(d12.R(5, null));
                    if ((14 & 1) != 0) {
                        yj3Var2 = null;
                    }
                    bp8 bp8Var11113 = pib.a;
                    zs9 zs9VarR11113 = d12.R(1, new j05(jA));
                    EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$112 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            return new j05(m13invokemzRDjE0(((j05) obj).a));
                        }

                        /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                        public final long m13invokemzRDjE0(long j) {
                            return w34.a(0, 0);
                        }
                    };
                    enterExitTransitionKt$expandIn$112.getClass();
                    d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$112, zs9VarR11113);
                    if ((11 & 4) != 0) {
                        d41Var2 = null;
                    }
                    if (yj3Var2 == null) {
                        yj3Var2 = null;
                    }
                    x93Var = new x93(new oja(yj3Var2, d41Var2));
                }
                if (i7 != 0) {
                    ah6 ah6Var11114 = c.a;
                    bp8 bp8Var11114 = pib.a;
                    zs9 zs9VarR11114 = d12.R(1, new j05(jA));
                    EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$112 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            return new j05(m14invokemzRDjE0(((j05) obj).a));
                        }

                        /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                        public final long m14invokemzRDjE0(long j) {
                            return w34.a(0, 0);
                        }
                    };
                    enterExitTransitionKt$shrinkOut$112.getClass();
                    d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$112, zs9VarR11114);
                    if ((11 & 4) != 0) {
                        d41Var = null;
                    }
                    yj3Var = new yj3(d12.R(5, null));
                    if ((14 & 1) != 0) {
                        yj3Var = null;
                    }
                    ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                } else {
                    ze3Var = ye3Var2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                bm6 bm6Var115 = bm6Var2;
                int i1114 = i4 << 3;
                a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke(((Boolean) obj).booleanValue());
                    }

                    @NotNull
                    public final Boolean invoke(boolean z2) {
                        return Boolean.valueOf(z2);
                    }
                }, bm6Var115, x93Var, ze3Var, u44Var, dVar, (i1114 & 57344) | (i1114 & 896) | 48 | (i1114 & 7168) | (i4 & 458752));
                str2 = str3;
                bm6Var3 = bm6Var115;
                ye3Var3 = ze3Var;
            } else {
                if (i12 != 0) {
                    bm6Var2 = zl6.a;
                }
                if (i5 != 0) {
                    ah6 ah6Var11115 = c.a;
                    yj3Var2 = new yj3(d12.R(5, null));
                    if ((14 & 1) != 0) {
                        yj3Var2 = null;
                    }
                    bp8 bp8Var11115 = pib.a;
                    zs9 zs9VarR11115 = d12.R(1, new j05(jA));
                    EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$113 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            return new j05(m13invokemzRDjE0(((j05) obj).a));
                        }

                        /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                        public final long m13invokemzRDjE0(long j) {
                            return w34.a(0, 0);
                        }
                    };
                    enterExitTransitionKt$expandIn$113.getClass();
                    d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$113, zs9VarR11115);
                    if ((11 & 4) != 0) {
                        d41Var2 = null;
                    }
                    if (yj3Var2 == null) {
                        yj3Var2 = null;
                    }
                    x93Var = new x93(new oja(yj3Var2, d41Var2));
                }
                if (i7 != 0) {
                    ah6 ah6Var11116 = c.a;
                    bp8 bp8Var11116 = pib.a;
                    zs9 zs9VarR11116 = d12.R(1, new j05(jA));
                    EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$113 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            return new j05(m14invokemzRDjE0(((j05) obj).a));
                        }

                        /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                        public final long m14invokemzRDjE0(long j) {
                            return w34.a(0, 0);
                        }
                    };
                    enterExitTransitionKt$shrinkOut$113.getClass();
                    d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$113, zs9VarR11116);
                    if ((11 & 4) != 0) {
                        d41Var = null;
                    }
                    yj3Var = new yj3(d12.R(5, null));
                    if ((14 & 1) != 0) {
                        yj3Var = null;
                    }
                    ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                } else {
                    ze3Var = ye3Var2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                bm6 bm6Var116 = bm6Var2;
                int i1115 = i4 << 3;
                a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke(((Boolean) obj).booleanValue());
                    }

                    @NotNull
                    public final Boolean invoke(boolean z2) {
                        return Boolean.valueOf(z2);
                    }
                }, bm6Var116, x93Var, ze3Var, u44Var, dVar, (i1115 & 57344) | (i1115 & 896) | 48 | (i1115 & 7168) | (i4 & 458752));
                str2 = str3;
                bm6Var3 = bm6Var116;
                ye3Var3 = ze3Var;
            }
            w93Var2 = x93Var;
            to8VarR = dVar.r();
            if (to8VarR == null) {
                return;
            }
            to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final void invoke(@Nullable al1 al1Var2, int i1116) {
                    b.b(z, bm6Var3, w93Var2, ye3Var3, str2, u44Var, al1Var2, i2 | 1, i3);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((al1) obj, ((Number) obj2).intValue());
                    return Unit.a;
                }
            };
        }
        i4 |= 384;
        x93Var = w93Var;
        i7 = i3 & 8;
        if (i7 != 0) {
            if ((i2 & 7168) == 0) {
                ye3Var2 = ye3Var;
                if (dVar.e(ye3Var2)) {
                    i8 = VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
                } else {
                    i8 = 1024;
                }
                i4 |= i8;
            }
            i9 = i3 & 16;
            if (i9 != 0) {
                i4 |= 24576;
                str2 = str;
            } else {
                str2 = str;
                if ((i2 & 57344) == 0) {
                    if (dVar.e(str2)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
            }
            if ((i3 & 32) != 0) {
                if ((i2 & 458752) == 0) {
                    if (dVar.e(u44Var)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                if ((i4 & 374491) == 74898) {
                    if (i12 != 0) {
                        bm6Var2 = zl6.a;
                    }
                    if (i5 != 0) {
                        ah6 ah6Var11117 = c.a;
                        yj3Var2 = new yj3(d12.R(5, null));
                        if ((14 & 1) != 0) {
                            yj3Var2 = null;
                        }
                        bp8 bp8Var11117 = pib.a;
                        zs9 zs9VarR11117 = d12.R(1, new j05(jA));
                        EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$114 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new j05(m13invokemzRDjE0(((j05) obj).a));
                            }

                            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                            public final long m13invokemzRDjE0(long j) {
                                return w34.a(0, 0);
                            }
                        };
                        enterExitTransitionKt$expandIn$114.getClass();
                        d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$114, zs9VarR11117);
                        if ((11 & 4) != 0) {
                            d41Var2 = null;
                        }
                        if (yj3Var2 == null) {
                            yj3Var2 = null;
                        }
                        x93Var = new x93(new oja(yj3Var2, d41Var2));
                    }
                    if (i7 != 0) {
                        ah6 ah6Var11118 = c.a;
                        bp8 bp8Var11118 = pib.a;
                        zs9 zs9VarR11118 = d12.R(1, new j05(jA));
                        EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$114 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new j05(m14invokemzRDjE0(((j05) obj).a));
                            }

                            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                            public final long m14invokemzRDjE0(long j) {
                                return w34.a(0, 0);
                            }
                        };
                        enterExitTransitionKt$shrinkOut$114.getClass();
                        d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$114, zs9VarR11118);
                        if ((11 & 4) != 0) {
                            d41Var = null;
                        }
                        yj3Var = new yj3(d12.R(5, null));
                        if ((14 & 1) != 0) {
                            yj3Var = null;
                        }
                        ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                    } else {
                        ze3Var = ye3Var2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    bm6 bm6Var117 = bm6Var2;
                    int i1116 = i4 << 3;
                    a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return invoke(((Boolean) obj).booleanValue());
                        }

                        @NotNull
                        public final Boolean invoke(boolean z2) {
                            return Boolean.valueOf(z2);
                        }
                    }, bm6Var117, x93Var, ze3Var, u44Var, dVar, (i1116 & 57344) | (i1116 & 896) | 48 | (i1116 & 7168) | (i4 & 458752));
                    str2 = str3;
                    bm6Var3 = bm6Var117;
                    ye3Var3 = ze3Var;
                } else {
                    if (i12 != 0) {
                        bm6Var2 = zl6.a;
                    }
                    if (i5 != 0) {
                        ah6 ah6Var11119 = c.a;
                        yj3Var2 = new yj3(d12.R(5, null));
                        if ((14 & 1) != 0) {
                            yj3Var2 = null;
                        }
                        bp8 bp8Var11119 = pib.a;
                        zs9 zs9VarR11119 = d12.R(1, new j05(jA));
                        EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$115 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new j05(m13invokemzRDjE0(((j05) obj).a));
                            }

                            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                            public final long m13invokemzRDjE0(long j) {
                                return w34.a(0, 0);
                            }
                        };
                        enterExitTransitionKt$expandIn$115.getClass();
                        d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$115, zs9VarR11119);
                        if ((11 & 4) != 0) {
                            d41Var2 = null;
                        }
                        if (yj3Var2 == null) {
                            yj3Var2 = null;
                        }
                        x93Var = new x93(new oja(yj3Var2, d41Var2));
                    }
                    if (i7 != 0) {
                        ah6 ah6Var111110 = c.a;
                        bp8 bp8Var111110 = pib.a;
                        zs9 zs9VarR111110 = d12.R(1, new j05(jA));
                        EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$115 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new j05(m14invokemzRDjE0(((j05) obj).a));
                            }

                            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                            public final long m14invokemzRDjE0(long j) {
                                return w34.a(0, 0);
                            }
                        };
                        enterExitTransitionKt$shrinkOut$115.getClass();
                        d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$115, zs9VarR111110);
                        if ((11 & 4) != 0) {
                            d41Var = null;
                        }
                        yj3Var = new yj3(d12.R(5, null));
                        if ((14 & 1) != 0) {
                            yj3Var = null;
                        }
                        ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                    } else {
                        ze3Var = ye3Var2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    bm6 bm6Var118 = bm6Var2;
                    int i1117 = i4 << 3;
                    a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return invoke(((Boolean) obj).booleanValue());
                        }

                        @NotNull
                        public final Boolean invoke(boolean z2) {
                            return Boolean.valueOf(z2);
                        }
                    }, bm6Var118, x93Var, ze3Var, u44Var, dVar, (i1117 & 57344) | (i1117 & 896) | 48 | (i1117 & 7168) | (i4 & 458752));
                    str2 = str3;
                    bm6Var3 = bm6Var118;
                    ye3Var3 = ze3Var;
                }
                w93Var2 = x93Var;
                to8VarR = dVar.r();
                if (to8VarR == null) {
                    return;
                }
                to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public final void invoke(@Nullable al1 al1Var2, int i1118) {
                        b.b(z, bm6Var3, w93Var2, ye3Var3, str2, u44Var, al1Var2, i2 | 1, i3);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((al1) obj, ((Number) obj2).intValue());
                        return Unit.a;
                    }
                };
            }
            i4 |= 196608;
            if ((i4 & 374491) == 74898) {
                if (i12 != 0) {
                    bm6Var2 = zl6.a;
                }
                if (i5 != 0) {
                    ah6 ah6Var111111 = c.a;
                    yj3Var2 = new yj3(d12.R(5, null));
                    if ((14 & 1) != 0) {
                        yj3Var2 = null;
                    }
                    bp8 bp8Var111111 = pib.a;
                    zs9 zs9VarR111111 = d12.R(1, new j05(jA));
                    EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$116 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            return new j05(m13invokemzRDjE0(((j05) obj).a));
                        }

                        /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                        public final long m13invokemzRDjE0(long j) {
                            return w34.a(0, 0);
                        }
                    };
                    enterExitTransitionKt$expandIn$116.getClass();
                    d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$116, zs9VarR111111);
                    if ((11 & 4) != 0) {
                        d41Var2 = null;
                    }
                    if (yj3Var2 == null) {
                        yj3Var2 = null;
                    }
                    x93Var = new x93(new oja(yj3Var2, d41Var2));
                }
                if (i7 != 0) {
                    ah6 ah6Var111112 = c.a;
                    bp8 bp8Var111112 = pib.a;
                    zs9 zs9VarR111112 = d12.R(1, new j05(jA));
                    EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$116 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            return new j05(m14invokemzRDjE0(((j05) obj).a));
                        }

                        /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                        public final long m14invokemzRDjE0(long j) {
                            return w34.a(0, 0);
                        }
                    };
                    enterExitTransitionKt$shrinkOut$116.getClass();
                    d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$116, zs9VarR111112);
                    if ((11 & 4) != 0) {
                        d41Var = null;
                    }
                    yj3Var = new yj3(d12.R(5, null));
                    if ((14 & 1) != 0) {
                        yj3Var = null;
                    }
                    ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                } else {
                    ze3Var = ye3Var2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                bm6 bm6Var119 = bm6Var2;
                int i1118 = i4 << 3;
                a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke(((Boolean) obj).booleanValue());
                    }

                    @NotNull
                    public final Boolean invoke(boolean z2) {
                        return Boolean.valueOf(z2);
                    }
                }, bm6Var119, x93Var, ze3Var, u44Var, dVar, (i1118 & 57344) | (i1118 & 896) | 48 | (i1118 & 7168) | (i4 & 458752));
                str2 = str3;
                bm6Var3 = bm6Var119;
                ye3Var3 = ze3Var;
            } else {
                if (i12 != 0) {
                    bm6Var2 = zl6.a;
                }
                if (i5 != 0) {
                    ah6 ah6Var111113 = c.a;
                    yj3Var2 = new yj3(d12.R(5, null));
                    if ((14 & 1) != 0) {
                        yj3Var2 = null;
                    }
                    bp8 bp8Var111113 = pib.a;
                    zs9 zs9VarR111113 = d12.R(1, new j05(jA));
                    EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$117 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            return new j05(m13invokemzRDjE0(((j05) obj).a));
                        }

                        /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                        public final long m13invokemzRDjE0(long j) {
                            return w34.a(0, 0);
                        }
                    };
                    enterExitTransitionKt$expandIn$117.getClass();
                    d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$117, zs9VarR111113);
                    if ((11 & 4) != 0) {
                        d41Var2 = null;
                    }
                    if (yj3Var2 == null) {
                        yj3Var2 = null;
                    }
                    x93Var = new x93(new oja(yj3Var2, d41Var2));
                }
                if (i7 != 0) {
                    ah6 ah6Var111114 = c.a;
                    bp8 bp8Var111114 = pib.a;
                    zs9 zs9VarR111114 = d12.R(1, new j05(jA));
                    EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$117 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            return new j05(m14invokemzRDjE0(((j05) obj).a));
                        }

                        /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                        public final long m14invokemzRDjE0(long j) {
                            return w34.a(0, 0);
                        }
                    };
                    enterExitTransitionKt$shrinkOut$117.getClass();
                    d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$117, zs9VarR111114);
                    if ((11 & 4) != 0) {
                        d41Var = null;
                    }
                    yj3Var = new yj3(d12.R(5, null));
                    if ((14 & 1) != 0) {
                        yj3Var = null;
                    }
                    ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                } else {
                    ze3Var = ye3Var2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                bm6 bm6Var1110 = bm6Var2;
                int i1119 = i4 << 3;
                a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke(((Boolean) obj).booleanValue());
                    }

                    @NotNull
                    public final Boolean invoke(boolean z2) {
                        return Boolean.valueOf(z2);
                    }
                }, bm6Var1110, x93Var, ze3Var, u44Var, dVar, (i1119 & 57344) | (i1119 & 896) | 48 | (i1119 & 7168) | (i4 & 458752));
                str2 = str3;
                bm6Var3 = bm6Var1110;
                ye3Var3 = ze3Var;
            }
            w93Var2 = x93Var;
            to8VarR = dVar.r();
            if (to8VarR == null) {
                return;
            }
            to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final void invoke(@Nullable al1 al1Var2, int i11110) {
                    b.b(z, bm6Var3, w93Var2, ye3Var3, str2, u44Var, al1Var2, i2 | 1, i3);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((al1) obj, ((Number) obj2).intValue());
                    return Unit.a;
                }
            };
        }
        i4 |= 3072;
        ye3Var2 = ye3Var;
        i9 = i3 & 16;
        if (i9 != 0) {
            i4 |= 24576;
            str2 = str;
        } else {
            str2 = str;
            if ((i2 & 57344) == 0) {
                if (dVar.e(str2)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i4 |= i10;
            }
        }
        if ((i3 & 32) != 0) {
            if ((i2 & 458752) == 0) {
                if (dVar.e(u44Var)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i4 |= i11;
            }
            if ((i4 & 374491) == 74898) {
                if (i12 != 0) {
                    bm6Var2 = zl6.a;
                }
                if (i5 != 0) {
                    ah6 ah6Var111115 = c.a;
                    yj3Var2 = new yj3(d12.R(5, null));
                    if ((14 & 1) != 0) {
                        yj3Var2 = null;
                    }
                    bp8 bp8Var111115 = pib.a;
                    zs9 zs9VarR111115 = d12.R(1, new j05(jA));
                    EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$118 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            return new j05(m13invokemzRDjE0(((j05) obj).a));
                        }

                        /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                        public final long m13invokemzRDjE0(long j) {
                            return w34.a(0, 0);
                        }
                    };
                    enterExitTransitionKt$expandIn$118.getClass();
                    d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$118, zs9VarR111115);
                    if ((11 & 4) != 0) {
                        d41Var2 = null;
                    }
                    if (yj3Var2 == null) {
                        yj3Var2 = null;
                    }
                    x93Var = new x93(new oja(yj3Var2, d41Var2));
                }
                if (i7 != 0) {
                    ah6 ah6Var111116 = c.a;
                    bp8 bp8Var111116 = pib.a;
                    zs9 zs9VarR111116 = d12.R(1, new j05(jA));
                    EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$118 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            return new j05(m14invokemzRDjE0(((j05) obj).a));
                        }

                        /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                        public final long m14invokemzRDjE0(long j) {
                            return w34.a(0, 0);
                        }
                    };
                    enterExitTransitionKt$shrinkOut$118.getClass();
                    d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$118, zs9VarR111116);
                    if ((11 & 4) != 0) {
                        d41Var = null;
                    }
                    yj3Var = new yj3(d12.R(5, null));
                    if ((14 & 1) != 0) {
                        yj3Var = null;
                    }
                    ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                } else {
                    ze3Var = ye3Var2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                bm6 bm6Var1111 = bm6Var2;
                int i11110 = i4 << 3;
                a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke(((Boolean) obj).booleanValue());
                    }

                    @NotNull
                    public final Boolean invoke(boolean z2) {
                        return Boolean.valueOf(z2);
                    }
                }, bm6Var1111, x93Var, ze3Var, u44Var, dVar, (i11110 & 57344) | (i11110 & 896) | 48 | (i11110 & 7168) | (i4 & 458752));
                str2 = str3;
                bm6Var3 = bm6Var1111;
                ye3Var3 = ze3Var;
            } else {
                if (i12 != 0) {
                    bm6Var2 = zl6.a;
                }
                if (i5 != 0) {
                    ah6 ah6Var111117 = c.a;
                    yj3Var2 = new yj3(d12.R(5, null));
                    if ((14 & 1) != 0) {
                        yj3Var2 = null;
                    }
                    bp8 bp8Var111117 = pib.a;
                    zs9 zs9VarR111117 = d12.R(1, new j05(jA));
                    EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$119 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            return new j05(m13invokemzRDjE0(((j05) obj).a));
                        }

                        /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                        public final long m13invokemzRDjE0(long j) {
                            return w34.a(0, 0);
                        }
                    };
                    enterExitTransitionKt$expandIn$119.getClass();
                    d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$119, zs9VarR111117);
                    if ((11 & 4) != 0) {
                        d41Var2 = null;
                    }
                    if (yj3Var2 == null) {
                        yj3Var2 = null;
                    }
                    x93Var = new x93(new oja(yj3Var2, d41Var2));
                }
                if (i7 != 0) {
                    ah6 ah6Var111118 = c.a;
                    bp8 bp8Var111118 = pib.a;
                    zs9 zs9VarR111118 = d12.R(1, new j05(jA));
                    EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$119 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            return new j05(m14invokemzRDjE0(((j05) obj).a));
                        }

                        /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                        public final long m14invokemzRDjE0(long j) {
                            return w34.a(0, 0);
                        }
                    };
                    enterExitTransitionKt$shrinkOut$119.getClass();
                    d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$119, zs9VarR111118);
                    if ((11 & 4) != 0) {
                        d41Var = null;
                    }
                    yj3Var = new yj3(d12.R(5, null));
                    if ((14 & 1) != 0) {
                        yj3Var = null;
                    }
                    ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
                } else {
                    ze3Var = ye3Var2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                bm6 bm6Var1112 = bm6Var2;
                int i11111 = i4 << 3;
                a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke(((Boolean) obj).booleanValue());
                    }

                    @NotNull
                    public final Boolean invoke(boolean z2) {
                        return Boolean.valueOf(z2);
                    }
                }, bm6Var1112, x93Var, ze3Var, u44Var, dVar, (i11111 & 57344) | (i11111 & 896) | 48 | (i11111 & 7168) | (i4 & 458752));
                str2 = str3;
                bm6Var3 = bm6Var1112;
                ye3Var3 = ze3Var;
            }
            w93Var2 = x93Var;
            to8VarR = dVar.r();
            if (to8VarR == null) {
                return;
            }
            to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final void invoke(@Nullable al1 al1Var2, int i11112) {
                    b.b(z, bm6Var3, w93Var2, ye3Var3, str2, u44Var, al1Var2, i2 | 1, i3);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((al1) obj, ((Number) obj2).intValue());
                    return Unit.a;
                }
            };
        }
        i4 |= 196608;
        if ((i4 & 374491) == 74898) {
            if (i12 != 0) {
                bm6Var2 = zl6.a;
            }
            if (i5 != 0) {
                ah6 ah6Var111119 = c.a;
                yj3Var2 = new yj3(d12.R(5, null));
                if ((14 & 1) != 0) {
                    yj3Var2 = null;
                }
                bp8 bp8Var111119 = pib.a;
                zs9 zs9VarR111119 = d12.R(1, new j05(jA));
                EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$1110 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* synthetic */ Object invoke(Object obj) {
                        return new j05(m13invokemzRDjE0(((j05) obj).a));
                    }

                    /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                    public final long m13invokemzRDjE0(long j) {
                        return w34.a(0, 0);
                    }
                };
                enterExitTransitionKt$expandIn$1110.getClass();
                d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$1110, zs9VarR111119);
                if ((11 & 4) != 0) {
                    d41Var2 = null;
                }
                if (yj3Var2 == null) {
                    yj3Var2 = null;
                }
                x93Var = new x93(new oja(yj3Var2, d41Var2));
            }
            if (i7 != 0) {
                ah6 ah6Var1111110 = c.a;
                bp8 bp8Var1111110 = pib.a;
                zs9 zs9VarR1111110 = d12.R(1, new j05(jA));
                EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$1110 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* synthetic */ Object invoke(Object obj) {
                        return new j05(m14invokemzRDjE0(((j05) obj).a));
                    }

                    /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                    public final long m14invokemzRDjE0(long j) {
                        return w34.a(0, 0);
                    }
                };
                enterExitTransitionKt$shrinkOut$1110.getClass();
                d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$1110, zs9VarR1111110);
                if ((11 & 4) != 0) {
                    d41Var = null;
                }
                yj3Var = new yj3(d12.R(5, null));
                if ((14 & 1) != 0) {
                    yj3Var = null;
                }
                ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
            } else {
                ze3Var = ye3Var2;
            }
            if (i9 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            bm6 bm6Var1113 = bm6Var2;
            int i11112 = i4 << 3;
            a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke(((Boolean) obj).booleanValue());
                }

                @NotNull
                public final Boolean invoke(boolean z2) {
                    return Boolean.valueOf(z2);
                }
            }, bm6Var1113, x93Var, ze3Var, u44Var, dVar, (i11112 & 57344) | (i11112 & 896) | 48 | (i11112 & 7168) | (i4 & 458752));
            str2 = str3;
            bm6Var3 = bm6Var1113;
            ye3Var3 = ze3Var;
        } else {
            if (i12 != 0) {
                bm6Var2 = zl6.a;
            }
            if (i5 != 0) {
                ah6 ah6Var1111111 = c.a;
                yj3Var2 = new yj3(d12.R(5, null));
                if ((14 & 1) != 0) {
                    yj3Var2 = null;
                }
                bp8 bp8Var1111111 = pib.a;
                zs9 zs9VarR1111111 = d12.R(1, new j05(jA));
                EnterExitTransitionKt$expandIn$1 enterExitTransitionKt$expandIn$1111 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* synthetic */ Object invoke(Object obj) {
                        return new j05(m13invokemzRDjE0(((j05) obj).a));
                    }

                    /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                    public final long m13invokemzRDjE0(long j) {
                        return w34.a(0, 0);
                    }
                };
                enterExitTransitionKt$expandIn$1111.getClass();
                d41Var2 = new d41(uj0Var, enterExitTransitionKt$expandIn$1111, zs9VarR1111111);
                if ((11 & 4) != 0) {
                    d41Var2 = null;
                }
                if (yj3Var2 == null) {
                    yj3Var2 = null;
                }
                x93Var = new x93(new oja(yj3Var2, d41Var2));
            }
            if (i7 != 0) {
                ah6 ah6Var1111112 = c.a;
                bp8 bp8Var1111112 = pib.a;
                zs9 zs9VarR1111112 = d12.R(1, new j05(jA));
                EnterExitTransitionKt$shrinkOut$1 enterExitTransitionKt$shrinkOut$1111 = new Function1<j05, j05>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* synthetic */ Object invoke(Object obj) {
                        return new j05(m14invokemzRDjE0(((j05) obj).a));
                    }

                    /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
                    public final long m14invokemzRDjE0(long j) {
                        return w34.a(0, 0);
                    }
                };
                enterExitTransitionKt$shrinkOut$1111.getClass();
                d41Var = new d41(uj0Var, enterExitTransitionKt$shrinkOut$1111, zs9VarR1111112);
                if ((11 & 4) != 0) {
                    d41Var = null;
                }
                yj3Var = new yj3(d12.R(5, null));
                if ((14 & 1) != 0) {
                    yj3Var = null;
                }
                ze3Var = new ze3(new oja(yj3Var, d41Var != null ? d41Var : null));
            } else {
                ze3Var = ye3Var2;
            }
            if (i9 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            bm6 bm6Var1114 = bm6Var2;
            int i11113 = i4 << 3;
            a(androidx.compose.animation.core.d.h(Boolean.valueOf(z), str3, dVar, (i4 & 14) | ((i4 >> 9) & 112), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke(((Boolean) obj).booleanValue());
                }

                @NotNull
                public final Boolean invoke(boolean z2) {
                    return Boolean.valueOf(z2);
                }
            }, bm6Var1114, x93Var, ze3Var, u44Var, dVar, (i11113 & 57344) | (i11113 & 896) | 48 | (i11113 & 7168) | (i4 & 458752));
            str2 = str3;
            bm6Var3 = bm6Var1114;
            ye3Var3 = ze3Var;
        }
        w93Var2 = x93Var;
        to8VarR = dVar.r();
        if (to8VarR == null) {
            return;
        }
        to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public final void invoke(@Nullable al1 al1Var2, int i11114) {
                b.b(z, bm6Var3, w93Var2, ye3Var3, str2, u44Var, al1Var2, i2 | 1, i3);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((al1) obj, ((Number) obj2).intValue());
                return Unit.a;
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:103:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:106:0x022d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0246  */
    /* JADX WARN: Code duplicated, block: B:114:0x0265 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:115:0x0266  */
    /* JADX WARN: Code duplicated, block: B:117:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x017a A[EDGE_INSN: B:118:0x017a->B:90:0x017a BREAK  A[LOOP:0: B:86:0x015b->B:91:0x017c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x024b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    /* JADX WARN: Code duplicated, block: B:47:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:74:0x0110  */
    /* JADX WARN: Code duplicated, block: B:80:0x0134 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:81:0x0136  */
    /* JADX WARN: Code duplicated, block: B:85:0x0156  */
    /* JADX WARN: Code duplicated, block: B:88:0x0164  */
    /* JADX WARN: Code duplicated, block: B:91:0x017c A[LOOP:0: B:86:0x015b->B:91:0x017c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:94:0x0184  */
    /* JADX WARN: Code duplicated, block: B:95:0x018c  */
    /* JADX WARN: Code duplicated, block: B:98:0x019d A[LOOP:1: B:97:0x019b->B:98:0x019d, LOOP_END] */
    public static final void c(final androidx.compose.animation.core.e eVar, bm6 bm6Var, bo3 bo3Var, Function1 function1, final u44 u44Var, al1 al1Var, final int i2, final int i3) {
        int i4;
        bm6 bm6Var2;
        int i5;
        int i6;
        Function1 function2;
        int i7;
        u44 u44Var2;
        int i8;
        bm6 bm6Var3;
        final bo3 bo3VarS;
        Object objF;
        ck6 ck6Var;
        Object obj;
        androidx.compose.runtime.snapshots.d dVar;
        Object objF2;
        Map map;
        Object objB;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState;
        Function0 function0;
        int size;
        int i9;
        final bm6 bm6Var4;
        Function2 function3;
        ListIterator listIterator;
        int i10;
        jj4 jj4Var;
        int size2;
        int i11;
        boolean zE;
        Object objF3;
        final Function1 function4;
        to8 to8VarR;
        final androidx.compose.animation.core.e eVar2 = eVar;
        eVar2.getClass();
        u44Var.getClass();
        androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
        dVar2.P(679005231);
        if ((i3 & Integer.MIN_VALUE) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i4 = (dVar2.e(eVar2) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i12 = i3 & 1;
        if (i12 == 0) {
            if ((i2 & 112) == 0) {
                bm6Var2 = bm6Var;
                i4 |= dVar2.e(bm6Var2) ? 32 : 16;
            }
            i5 = i3 & 2;
            if (i5 != 0) {
                i4 |= 128;
            }
            i6 = i3 & 4;
            if (i6 != 0) {
                if ((i2 & 7168) == 0) {
                    function2 = function1;
                    if (dVar2.e(function2)) {
                        i7 = VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
                    } else {
                        i7 = 1024;
                    }
                    i4 |= i7;
                }
                if ((i3 & 8) != 0) {
                    if ((57344 & i2) == 0) {
                        u44Var2 = u44Var;
                        if (dVar2.e(u44Var2)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    if (i5 != 2 && (46811 & i4) == 9362 && dVar2.x()) {
                        dVar2.J();
                        bo3VarS = bo3Var;
                        bm6Var4 = bm6Var2;
                    } else {
                        if (i12 != 0) {
                            bm6Var3 = zl6.a;
                        } else {
                            bm6Var3 = bm6Var2;
                        }
                        if (i5 != 0) {
                            bo3VarS = d12.S(0, null, 7);
                        } else {
                            bo3VarS = bo3Var;
                        }
                        if (i6 != 0) {
                            function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return obj2;
                                }
                            };
                        }
                        dVar2.O(-492369756);
                        objF = dVar2.F();
                        ck6Var = zk1.a;
                        obj = objF;
                        if (objF == ck6Var) {
                            androidx.compose.runtime.snapshots.d dVarE = androidx.compose.runtime.e.e();
                            dVarE.add(eVar2.b());
                            Unit unit = Unit.a;
                            dVar2.V(dVarE);
                            obj = dVarE;
                        }
                        dVar2.p(false);
                        dVar = (androidx.compose.runtime.snapshots.d) obj;
                        dVar2.O(-492369756);
                        objF2 = dVar2.F();
                        if (objF2 == ck6Var) {
                            objF2 = new LinkedHashMap();
                            dVar2.V(objF2);
                        }
                        dVar2.p(false);
                        map = (Map) objF2;
                        dVar2.O(-1621449801);
                        objB = eVar2.b();
                        parcelableSnapshotMutableState = eVar2.c;
                        if (Intrinsics.b(objB, parcelableSnapshotMutableState.getValue()) && (dVar.size() != 1 || !Intrinsics.b(dVar.get(0), parcelableSnapshotMutableState.getValue()))) {
                            dVar2.O(1157296644);
                            zE = dVar2.e(eVar2);
                            objF3 = dVar2.F();
                            if (zE || objF3 == ck6Var) {
                                objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    @NotNull
                                    public final Boolean invoke(Object obj2) {
                                        return Boolean.valueOf(!Intrinsics.b(obj2, eVar2.c.getValue()));
                                    }
                                };
                                dVar2.V(objF3);
                            }
                            dVar2.p(false);
                            hd1.w((Function1) objF3, dVar);
                            map.clear();
                        }
                        dVar2.p(false);
                        if (!map.containsKey(parcelableSnapshotMutableState.getValue())) {
                            listIterator = dVar.listIterator();
                            i10 = 0;
                            while (true) {
                                jj4Var = (jj4) listIterator;
                                if (!jj4Var.hasNext()) {
                                    i10 = -1;
                                    break;
                                } else if (Intrinsics.b(function2.invoke(jj4Var.next()), function2.invoke(parcelableSnapshotMutableState.getValue()))) {
                                    break;
                                } else {
                                    i10++;
                                }
                            }
                            if (i10 == -1) {
                                dVar.add(parcelableSnapshotMutableState.getValue());
                            } else {
                                dVar.set(i10, parcelableSnapshotMutableState.getValue());
                            }
                            map.clear();
                            size2 = dVar.size();
                            i11 = 0;
                            while (i11 < size2) {
                                Object obj2 = dVar.get(i11);
                                int i13 = i4;
                                map.put(obj2, hw6.S(dVar2, -1426421288, new CrossfadeKt$Crossfade$4$1(eVar2, i13, bo3VarS, obj2, u44Var2)));
                                i11++;
                                eVar2 = eVar;
                                u44Var2 = u44Var;
                                i4 = i13;
                            }
                        }
                        dVar2.O(-1990474327);
                        la6 la6VarC = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar2);
                        dVar2.O(1376089335);
                        xe2 xe2Var = (xe2) dVar2.j(h.e);
                        LayoutDirection layoutDirection = (LayoutDirection) dVar2.j(h.k);
                        xk1.Y8.getClass();
                        function0 = androidx.compose.ui.node.a.b;
                        androidx.compose.runtime.internal.a aVarA = androidx.compose.ui.layout.c.a(bm6Var3);
                        dVar2.Q();
                        if (dVar2.O) {
                            dVar2.k(function0);
                        } else {
                            dVar2.Y();
                        }
                        dVar2.x = false;
                        d94.O(dVar2, la6VarC, androidx.compose.ui.node.a.e);
                        d94.O(dVar2, xe2Var, androidx.compose.ui.node.a.d);
                        d94.O(dVar2, layoutDirection, androidx.compose.ui.node.a.f);
                        dVar2.o();
                        aVarA.invoke(new sm9(dVar2), dVar2, 0);
                        dVar2.O(2058660585);
                        dVar2.O(-1253629305);
                        dVar2.O(1930908853);
                        size = dVar.size();
                        for (i9 = 0; i9 < size; i9++) {
                            Object obj3 = dVar.get(i9);
                            dVar2.K(-450541954, function2.invoke(obj3), 0, null);
                            function3 = (Function2) map.get(obj3);
                            if (function3 != null) {
                                function3.invoke(dVar2, 0);
                                Unit unit2 = Unit.a;
                            }
                            dVar2.p(false);
                        }
                        yz0.m(dVar2, false, false, false, true);
                        dVar2.p(false);
                        dVar2.p(false);
                        bm6Var4 = bm6Var3;
                    }
                    function4 = function2;
                    to8VarR = dVar2.r();
                    if (to8VarR == null) {
                        return;
                    }
                    to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public final void invoke(@Nullable al1 al1Var2, int i14) {
                            b.c(eVar, bm6Var4, bo3VarS, function4, u44Var, al1Var2, i2 | 1, i3);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5) {
                            invoke((al1) obj4, ((Number) obj5).intValue());
                            return Unit.a;
                        }
                    };
                }
                i4 |= 24576;
                u44Var2 = u44Var;
                if (i5 != 2) {
                    if (i12 != 0) {
                        bm6Var3 = zl6.a;
                    } else {
                        bm6Var3 = bm6Var2;
                    }
                    if (i5 != 0) {
                        bo3VarS = d12.S(0, null, 7);
                    } else {
                        bo3VarS = bo3Var;
                    }
                    if (i6 != 0) {
                        function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                return obj4;
                            }
                        };
                    }
                    dVar2.O(-492369756);
                    objF = dVar2.F();
                    ck6Var = zk1.a;
                    obj = objF;
                    if (objF == ck6Var) {
                        androidx.compose.runtime.snapshots.d dVarE2 = androidx.compose.runtime.e.e();
                        dVarE2.add(eVar2.b());
                        Unit unit3 = Unit.a;
                        dVar2.V(dVarE2);
                        obj = dVarE2;
                    }
                    dVar2.p(false);
                    dVar = (androidx.compose.runtime.snapshots.d) obj;
                    dVar2.O(-492369756);
                    objF2 = dVar2.F();
                    if (objF2 == ck6Var) {
                        objF2 = new LinkedHashMap();
                        dVar2.V(objF2);
                    }
                    dVar2.p(false);
                    map = (Map) objF2;
                    dVar2.O(-1621449801);
                    objB = eVar2.b();
                    parcelableSnapshotMutableState = eVar2.c;
                    if (Intrinsics.b(objB, parcelableSnapshotMutableState.getValue())) {
                        dVar2.O(1157296644);
                        zE = dVar2.e(eVar2);
                        objF3 = dVar2.F();
                        if (zE) {
                            objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                @NotNull
                                public final Boolean invoke(Object obj4) {
                                    return Boolean.valueOf(!Intrinsics.b(obj4, eVar2.c.getValue()));
                                }
                            };
                            dVar2.V(objF3);
                        } else {
                            objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                @NotNull
                                public final Boolean invoke(Object obj4) {
                                    return Boolean.valueOf(!Intrinsics.b(obj4, eVar2.c.getValue()));
                                }
                            };
                            dVar2.V(objF3);
                        }
                        dVar2.p(false);
                        hd1.w((Function1) objF3, dVar);
                        map.clear();
                    }
                    dVar2.p(false);
                    if (!map.containsKey(parcelableSnapshotMutableState.getValue())) {
                        listIterator = dVar.listIterator();
                        i10 = 0;
                        while (true) {
                            jj4Var = (jj4) listIterator;
                            if (!jj4Var.hasNext()) {
                                i10 = -1;
                                break;
                            } else {
                                if (Intrinsics.b(function2.invoke(jj4Var.next()), function2.invoke(parcelableSnapshotMutableState.getValue()))) {
                                    break;
                                    break;
                                }
                                i10++;
                            }
                        }
                        if (i10 == -1) {
                            dVar.add(parcelableSnapshotMutableState.getValue());
                        } else {
                            dVar.set(i10, parcelableSnapshotMutableState.getValue());
                        }
                        map.clear();
                        size2 = dVar.size();
                        i11 = 0;
                        while (i11 < size2) {
                            Object obj4 = dVar.get(i11);
                            int i14 = i4;
                            map.put(obj4, hw6.S(dVar2, -1426421288, new CrossfadeKt$Crossfade$4$1(eVar2, i14, bo3VarS, obj4, u44Var2)));
                            i11++;
                            eVar2 = eVar;
                            u44Var2 = u44Var;
                            i4 = i14;
                        }
                    }
                    dVar2.O(-1990474327);
                    la6 la6VarC2 = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar2);
                    dVar2.O(1376089335);
                    xe2 xe2Var2 = (xe2) dVar2.j(h.e);
                    LayoutDirection layoutDirection2 = (LayoutDirection) dVar2.j(h.k);
                    xk1.Y8.getClass();
                    function0 = androidx.compose.ui.node.a.b;
                    androidx.compose.runtime.internal.a aVarA2 = androidx.compose.ui.layout.c.a(bm6Var3);
                    dVar2.Q();
                    if (dVar2.O) {
                        dVar2.k(function0);
                    } else {
                        dVar2.Y();
                    }
                    dVar2.x = false;
                    d94.O(dVar2, la6VarC2, androidx.compose.ui.node.a.e);
                    d94.O(dVar2, xe2Var2, androidx.compose.ui.node.a.d);
                    d94.O(dVar2, layoutDirection2, androidx.compose.ui.node.a.f);
                    dVar2.o();
                    aVarA2.invoke(new sm9(dVar2), dVar2, 0);
                    dVar2.O(2058660585);
                    dVar2.O(-1253629305);
                    dVar2.O(1930908853);
                    size = dVar.size();
                    while (i9 < size) {
                        Object obj5 = dVar.get(i9);
                        dVar2.K(-450541954, function2.invoke(obj5), 0, null);
                        function3 = (Function2) map.get(obj5);
                        if (function3 != null) {
                            function3.invoke(dVar2, 0);
                            Unit unit4 = Unit.a;
                        }
                        dVar2.p(false);
                    }
                    yz0.m(dVar2, false, false, false, true);
                    dVar2.p(false);
                    dVar2.p(false);
                    bm6Var4 = bm6Var3;
                } else {
                    if (i12 != 0) {
                        bm6Var3 = zl6.a;
                    } else {
                        bm6Var3 = bm6Var2;
                    }
                    if (i5 != 0) {
                        bo3VarS = d12.S(0, null, 7);
                    } else {
                        bo3VarS = bo3Var;
                    }
                    if (i6 != 0) {
                        function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj6) {
                                return obj6;
                            }
                        };
                    }
                    dVar2.O(-492369756);
                    objF = dVar2.F();
                    ck6Var = zk1.a;
                    obj = objF;
                    if (objF == ck6Var) {
                        androidx.compose.runtime.snapshots.d dVarE3 = androidx.compose.runtime.e.e();
                        dVarE3.add(eVar2.b());
                        Unit unit5 = Unit.a;
                        dVar2.V(dVarE3);
                        obj = dVarE3;
                    }
                    dVar2.p(false);
                    dVar = (androidx.compose.runtime.snapshots.d) obj;
                    dVar2.O(-492369756);
                    objF2 = dVar2.F();
                    if (objF2 == ck6Var) {
                        objF2 = new LinkedHashMap();
                        dVar2.V(objF2);
                    }
                    dVar2.p(false);
                    map = (Map) objF2;
                    dVar2.O(-1621449801);
                    objB = eVar2.b();
                    parcelableSnapshotMutableState = eVar2.c;
                    if (Intrinsics.b(objB, parcelableSnapshotMutableState.getValue())) {
                        dVar2.O(1157296644);
                        zE = dVar2.e(eVar2);
                        objF3 = dVar2.F();
                        if (zE) {
                            objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                @NotNull
                                public final Boolean invoke(Object obj6) {
                                    return Boolean.valueOf(!Intrinsics.b(obj6, eVar2.c.getValue()));
                                }
                            };
                            dVar2.V(objF3);
                        } else {
                            objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                @NotNull
                                public final Boolean invoke(Object obj6) {
                                    return Boolean.valueOf(!Intrinsics.b(obj6, eVar2.c.getValue()));
                                }
                            };
                            dVar2.V(objF3);
                        }
                        dVar2.p(false);
                        hd1.w((Function1) objF3, dVar);
                        map.clear();
                    }
                    dVar2.p(false);
                    if (!map.containsKey(parcelableSnapshotMutableState.getValue())) {
                        listIterator = dVar.listIterator();
                        i10 = 0;
                        while (true) {
                            jj4Var = (jj4) listIterator;
                            if (!jj4Var.hasNext()) {
                                i10 = -1;
                                break;
                            } else {
                                if (Intrinsics.b(function2.invoke(jj4Var.next()), function2.invoke(parcelableSnapshotMutableState.getValue()))) {
                                    break;
                                    break;
                                }
                                i10++;
                            }
                        }
                        if (i10 == -1) {
                            dVar.add(parcelableSnapshotMutableState.getValue());
                        } else {
                            dVar.set(i10, parcelableSnapshotMutableState.getValue());
                        }
                        map.clear();
                        size2 = dVar.size();
                        i11 = 0;
                        while (i11 < size2) {
                            Object obj6 = dVar.get(i11);
                            int i15 = i4;
                            map.put(obj6, hw6.S(dVar2, -1426421288, new CrossfadeKt$Crossfade$4$1(eVar2, i15, bo3VarS, obj6, u44Var2)));
                            i11++;
                            eVar2 = eVar;
                            u44Var2 = u44Var;
                            i4 = i15;
                        }
                    }
                    dVar2.O(-1990474327);
                    la6 la6VarC3 = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar2);
                    dVar2.O(1376089335);
                    xe2 xe2Var3 = (xe2) dVar2.j(h.e);
                    LayoutDirection layoutDirection3 = (LayoutDirection) dVar2.j(h.k);
                    xk1.Y8.getClass();
                    function0 = androidx.compose.ui.node.a.b;
                    androidx.compose.runtime.internal.a aVarA3 = androidx.compose.ui.layout.c.a(bm6Var3);
                    dVar2.Q();
                    if (dVar2.O) {
                        dVar2.k(function0);
                    } else {
                        dVar2.Y();
                    }
                    dVar2.x = false;
                    d94.O(dVar2, la6VarC3, androidx.compose.ui.node.a.e);
                    d94.O(dVar2, xe2Var3, androidx.compose.ui.node.a.d);
                    d94.O(dVar2, layoutDirection3, androidx.compose.ui.node.a.f);
                    dVar2.o();
                    aVarA3.invoke(new sm9(dVar2), dVar2, 0);
                    dVar2.O(2058660585);
                    dVar2.O(-1253629305);
                    dVar2.O(1930908853);
                    size = dVar.size();
                    while (i9 < size) {
                        Object obj7 = dVar.get(i9);
                        dVar2.K(-450541954, function2.invoke(obj7), 0, null);
                        function3 = (Function2) map.get(obj7);
                        if (function3 != null) {
                            function3.invoke(dVar2, 0);
                            Unit unit6 = Unit.a;
                        }
                        dVar2.p(false);
                    }
                    yz0.m(dVar2, false, false, false, true);
                    dVar2.p(false);
                    dVar2.p(false);
                    bm6Var4 = bm6Var3;
                }
                function4 = function2;
                to8VarR = dVar2.r();
                if (to8VarR == null) {
                    return;
                }
                to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public final void invoke(@Nullable al1 al1Var2, int i16) {
                        b.c(eVar, bm6Var4, bo3VarS, function4, u44Var, al1Var2, i2 | 1, i3);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj8, Object obj9) {
                        invoke((al1) obj8, ((Number) obj9).intValue());
                        return Unit.a;
                    }
                };
            }
            i4 |= 3072;
            function2 = function1;
            if ((i3 & 8) != 0) {
                if ((57344 & i2) == 0) {
                    u44Var2 = u44Var;
                    if (dVar2.e(u44Var2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if (i5 != 2) {
                    if (i12 != 0) {
                        bm6Var3 = zl6.a;
                    } else {
                        bm6Var3 = bm6Var2;
                    }
                    if (i5 != 0) {
                        bo3VarS = d12.S(0, null, 7);
                    } else {
                        bo3VarS = bo3Var;
                    }
                    if (i6 != 0) {
                        function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj8) {
                                return obj8;
                            }
                        };
                    }
                    dVar2.O(-492369756);
                    objF = dVar2.F();
                    ck6Var = zk1.a;
                    obj = objF;
                    if (objF == ck6Var) {
                        androidx.compose.runtime.snapshots.d dVarE4 = androidx.compose.runtime.e.e();
                        dVarE4.add(eVar2.b());
                        Unit unit7 = Unit.a;
                        dVar2.V(dVarE4);
                        obj = dVarE4;
                    }
                    dVar2.p(false);
                    dVar = (androidx.compose.runtime.snapshots.d) obj;
                    dVar2.O(-492369756);
                    objF2 = dVar2.F();
                    if (objF2 == ck6Var) {
                        objF2 = new LinkedHashMap();
                        dVar2.V(objF2);
                    }
                    dVar2.p(false);
                    map = (Map) objF2;
                    dVar2.O(-1621449801);
                    objB = eVar2.b();
                    parcelableSnapshotMutableState = eVar2.c;
                    if (Intrinsics.b(objB, parcelableSnapshotMutableState.getValue())) {
                        dVar2.O(1157296644);
                        zE = dVar2.e(eVar2);
                        objF3 = dVar2.F();
                        if (zE) {
                            objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                @NotNull
                                public final Boolean invoke(Object obj8) {
                                    return Boolean.valueOf(!Intrinsics.b(obj8, eVar2.c.getValue()));
                                }
                            };
                            dVar2.V(objF3);
                        } else {
                            objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                @NotNull
                                public final Boolean invoke(Object obj8) {
                                    return Boolean.valueOf(!Intrinsics.b(obj8, eVar2.c.getValue()));
                                }
                            };
                            dVar2.V(objF3);
                        }
                        dVar2.p(false);
                        hd1.w((Function1) objF3, dVar);
                        map.clear();
                    }
                    dVar2.p(false);
                    if (!map.containsKey(parcelableSnapshotMutableState.getValue())) {
                        listIterator = dVar.listIterator();
                        i10 = 0;
                        while (true) {
                            jj4Var = (jj4) listIterator;
                            if (!jj4Var.hasNext()) {
                                i10 = -1;
                                break;
                            } else {
                                if (Intrinsics.b(function2.invoke(jj4Var.next()), function2.invoke(parcelableSnapshotMutableState.getValue()))) {
                                    break;
                                    break;
                                }
                                i10++;
                            }
                        }
                        if (i10 == -1) {
                            dVar.add(parcelableSnapshotMutableState.getValue());
                        } else {
                            dVar.set(i10, parcelableSnapshotMutableState.getValue());
                        }
                        map.clear();
                        size2 = dVar.size();
                        i11 = 0;
                        while (i11 < size2) {
                            Object obj8 = dVar.get(i11);
                            int i16 = i4;
                            map.put(obj8, hw6.S(dVar2, -1426421288, new CrossfadeKt$Crossfade$4$1(eVar2, i16, bo3VarS, obj8, u44Var2)));
                            i11++;
                            eVar2 = eVar;
                            u44Var2 = u44Var;
                            i4 = i16;
                        }
                    }
                    dVar2.O(-1990474327);
                    la6 la6VarC4 = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar2);
                    dVar2.O(1376089335);
                    xe2 xe2Var4 = (xe2) dVar2.j(h.e);
                    LayoutDirection layoutDirection4 = (LayoutDirection) dVar2.j(h.k);
                    xk1.Y8.getClass();
                    function0 = androidx.compose.ui.node.a.b;
                    androidx.compose.runtime.internal.a aVarA4 = androidx.compose.ui.layout.c.a(bm6Var3);
                    dVar2.Q();
                    if (dVar2.O) {
                        dVar2.k(function0);
                    } else {
                        dVar2.Y();
                    }
                    dVar2.x = false;
                    d94.O(dVar2, la6VarC4, androidx.compose.ui.node.a.e);
                    d94.O(dVar2, xe2Var4, androidx.compose.ui.node.a.d);
                    d94.O(dVar2, layoutDirection4, androidx.compose.ui.node.a.f);
                    dVar2.o();
                    aVarA4.invoke(new sm9(dVar2), dVar2, 0);
                    dVar2.O(2058660585);
                    dVar2.O(-1253629305);
                    dVar2.O(1930908853);
                    size = dVar.size();
                    while (i9 < size) {
                        Object obj9 = dVar.get(i9);
                        dVar2.K(-450541954, function2.invoke(obj9), 0, null);
                        function3 = (Function2) map.get(obj9);
                        if (function3 != null) {
                            function3.invoke(dVar2, 0);
                            Unit unit8 = Unit.a;
                        }
                        dVar2.p(false);
                    }
                    yz0.m(dVar2, false, false, false, true);
                    dVar2.p(false);
                    dVar2.p(false);
                    bm6Var4 = bm6Var3;
                } else {
                    if (i12 != 0) {
                        bm6Var3 = zl6.a;
                    } else {
                        bm6Var3 = bm6Var2;
                    }
                    if (i5 != 0) {
                        bo3VarS = d12.S(0, null, 7);
                    } else {
                        bo3VarS = bo3Var;
                    }
                    if (i6 != 0) {
                        function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj10) {
                                return obj10;
                            }
                        };
                    }
                    dVar2.O(-492369756);
                    objF = dVar2.F();
                    ck6Var = zk1.a;
                    obj = objF;
                    if (objF == ck6Var) {
                        androidx.compose.runtime.snapshots.d dVarE5 = androidx.compose.runtime.e.e();
                        dVarE5.add(eVar2.b());
                        Unit unit9 = Unit.a;
                        dVar2.V(dVarE5);
                        obj = dVarE5;
                    }
                    dVar2.p(false);
                    dVar = (androidx.compose.runtime.snapshots.d) obj;
                    dVar2.O(-492369756);
                    objF2 = dVar2.F();
                    if (objF2 == ck6Var) {
                        objF2 = new LinkedHashMap();
                        dVar2.V(objF2);
                    }
                    dVar2.p(false);
                    map = (Map) objF2;
                    dVar2.O(-1621449801);
                    objB = eVar2.b();
                    parcelableSnapshotMutableState = eVar2.c;
                    if (Intrinsics.b(objB, parcelableSnapshotMutableState.getValue())) {
                        dVar2.O(1157296644);
                        zE = dVar2.e(eVar2);
                        objF3 = dVar2.F();
                        if (zE) {
                            objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                @NotNull
                                public final Boolean invoke(Object obj10) {
                                    return Boolean.valueOf(!Intrinsics.b(obj10, eVar2.c.getValue()));
                                }
                            };
                            dVar2.V(objF3);
                        } else {
                            objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                @NotNull
                                public final Boolean invoke(Object obj10) {
                                    return Boolean.valueOf(!Intrinsics.b(obj10, eVar2.c.getValue()));
                                }
                            };
                            dVar2.V(objF3);
                        }
                        dVar2.p(false);
                        hd1.w((Function1) objF3, dVar);
                        map.clear();
                    }
                    dVar2.p(false);
                    if (!map.containsKey(parcelableSnapshotMutableState.getValue())) {
                        listIterator = dVar.listIterator();
                        i10 = 0;
                        while (true) {
                            jj4Var = (jj4) listIterator;
                            if (!jj4Var.hasNext()) {
                                i10 = -1;
                                break;
                            } else {
                                if (Intrinsics.b(function2.invoke(jj4Var.next()), function2.invoke(parcelableSnapshotMutableState.getValue()))) {
                                    break;
                                    break;
                                }
                                i10++;
                            }
                        }
                        if (i10 == -1) {
                            dVar.add(parcelableSnapshotMutableState.getValue());
                        } else {
                            dVar.set(i10, parcelableSnapshotMutableState.getValue());
                        }
                        map.clear();
                        size2 = dVar.size();
                        i11 = 0;
                        while (i11 < size2) {
                            Object obj10 = dVar.get(i11);
                            int i17 = i4;
                            map.put(obj10, hw6.S(dVar2, -1426421288, new CrossfadeKt$Crossfade$4$1(eVar2, i17, bo3VarS, obj10, u44Var2)));
                            i11++;
                            eVar2 = eVar;
                            u44Var2 = u44Var;
                            i4 = i17;
                        }
                    }
                    dVar2.O(-1990474327);
                    la6 la6VarC5 = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar2);
                    dVar2.O(1376089335);
                    xe2 xe2Var5 = (xe2) dVar2.j(h.e);
                    LayoutDirection layoutDirection5 = (LayoutDirection) dVar2.j(h.k);
                    xk1.Y8.getClass();
                    function0 = androidx.compose.ui.node.a.b;
                    androidx.compose.runtime.internal.a aVarA5 = androidx.compose.ui.layout.c.a(bm6Var3);
                    dVar2.Q();
                    if (dVar2.O) {
                        dVar2.k(function0);
                    } else {
                        dVar2.Y();
                    }
                    dVar2.x = false;
                    d94.O(dVar2, la6VarC5, androidx.compose.ui.node.a.e);
                    d94.O(dVar2, xe2Var5, androidx.compose.ui.node.a.d);
                    d94.O(dVar2, layoutDirection5, androidx.compose.ui.node.a.f);
                    dVar2.o();
                    aVarA5.invoke(new sm9(dVar2), dVar2, 0);
                    dVar2.O(2058660585);
                    dVar2.O(-1253629305);
                    dVar2.O(1930908853);
                    size = dVar.size();
                    while (i9 < size) {
                        Object obj11 = dVar.get(i9);
                        dVar2.K(-450541954, function2.invoke(obj11), 0, null);
                        function3 = (Function2) map.get(obj11);
                        if (function3 != null) {
                            function3.invoke(dVar2, 0);
                            Unit unit10 = Unit.a;
                        }
                        dVar2.p(false);
                    }
                    yz0.m(dVar2, false, false, false, true);
                    dVar2.p(false);
                    dVar2.p(false);
                    bm6Var4 = bm6Var3;
                }
                function4 = function2;
                to8VarR = dVar2.r();
                if (to8VarR == null) {
                    return;
                }
                to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public final void invoke(@Nullable al1 al1Var2, int i18) {
                        b.c(eVar, bm6Var4, bo3VarS, function4, u44Var, al1Var2, i2 | 1, i3);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj12, Object obj13) {
                        invoke((al1) obj12, ((Number) obj13).intValue());
                        return Unit.a;
                    }
                };
            }
            i4 |= 24576;
            u44Var2 = u44Var;
            if (i5 != 2) {
                if (i12 != 0) {
                    bm6Var3 = zl6.a;
                } else {
                    bm6Var3 = bm6Var2;
                }
                if (i5 != 0) {
                    bo3VarS = d12.S(0, null, 7);
                } else {
                    bo3VarS = bo3Var;
                }
                if (i6 != 0) {
                    function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj12) {
                            return obj12;
                        }
                    };
                }
                dVar2.O(-492369756);
                objF = dVar2.F();
                ck6Var = zk1.a;
                obj = objF;
                if (objF == ck6Var) {
                    androidx.compose.runtime.snapshots.d dVarE6 = androidx.compose.runtime.e.e();
                    dVarE6.add(eVar2.b());
                    Unit unit11 = Unit.a;
                    dVar2.V(dVarE6);
                    obj = dVarE6;
                }
                dVar2.p(false);
                dVar = (androidx.compose.runtime.snapshots.d) obj;
                dVar2.O(-492369756);
                objF2 = dVar2.F();
                if (objF2 == ck6Var) {
                    objF2 = new LinkedHashMap();
                    dVar2.V(objF2);
                }
                dVar2.p(false);
                map = (Map) objF2;
                dVar2.O(-1621449801);
                objB = eVar2.b();
                parcelableSnapshotMutableState = eVar2.c;
                if (Intrinsics.b(objB, parcelableSnapshotMutableState.getValue())) {
                    dVar2.O(1157296644);
                    zE = dVar2.e(eVar2);
                    objF3 = dVar2.F();
                    if (zE) {
                        objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            @NotNull
                            public final Boolean invoke(Object obj12) {
                                return Boolean.valueOf(!Intrinsics.b(obj12, eVar2.c.getValue()));
                            }
                        };
                        dVar2.V(objF3);
                    } else {
                        objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            @NotNull
                            public final Boolean invoke(Object obj12) {
                                return Boolean.valueOf(!Intrinsics.b(obj12, eVar2.c.getValue()));
                            }
                        };
                        dVar2.V(objF3);
                    }
                    dVar2.p(false);
                    hd1.w((Function1) objF3, dVar);
                    map.clear();
                }
                dVar2.p(false);
                if (!map.containsKey(parcelableSnapshotMutableState.getValue())) {
                    listIterator = dVar.listIterator();
                    i10 = 0;
                    while (true) {
                        jj4Var = (jj4) listIterator;
                        if (!jj4Var.hasNext()) {
                            i10 = -1;
                            break;
                        } else {
                            if (Intrinsics.b(function2.invoke(jj4Var.next()), function2.invoke(parcelableSnapshotMutableState.getValue()))) {
                                break;
                                break;
                            }
                            i10++;
                        }
                    }
                    if (i10 == -1) {
                        dVar.add(parcelableSnapshotMutableState.getValue());
                    } else {
                        dVar.set(i10, parcelableSnapshotMutableState.getValue());
                    }
                    map.clear();
                    size2 = dVar.size();
                    i11 = 0;
                    while (i11 < size2) {
                        Object obj12 = dVar.get(i11);
                        int i18 = i4;
                        map.put(obj12, hw6.S(dVar2, -1426421288, new CrossfadeKt$Crossfade$4$1(eVar2, i18, bo3VarS, obj12, u44Var2)));
                        i11++;
                        eVar2 = eVar;
                        u44Var2 = u44Var;
                        i4 = i18;
                    }
                }
                dVar2.O(-1990474327);
                la6 la6VarC6 = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar2);
                dVar2.O(1376089335);
                xe2 xe2Var6 = (xe2) dVar2.j(h.e);
                LayoutDirection layoutDirection6 = (LayoutDirection) dVar2.j(h.k);
                xk1.Y8.getClass();
                function0 = androidx.compose.ui.node.a.b;
                androidx.compose.runtime.internal.a aVarA6 = androidx.compose.ui.layout.c.a(bm6Var3);
                dVar2.Q();
                if (dVar2.O) {
                    dVar2.k(function0);
                } else {
                    dVar2.Y();
                }
                dVar2.x = false;
                d94.O(dVar2, la6VarC6, androidx.compose.ui.node.a.e);
                d94.O(dVar2, xe2Var6, androidx.compose.ui.node.a.d);
                d94.O(dVar2, layoutDirection6, androidx.compose.ui.node.a.f);
                dVar2.o();
                aVarA6.invoke(new sm9(dVar2), dVar2, 0);
                dVar2.O(2058660585);
                dVar2.O(-1253629305);
                dVar2.O(1930908853);
                size = dVar.size();
                while (i9 < size) {
                    Object obj13 = dVar.get(i9);
                    dVar2.K(-450541954, function2.invoke(obj13), 0, null);
                    function3 = (Function2) map.get(obj13);
                    if (function3 != null) {
                        function3.invoke(dVar2, 0);
                        Unit unit12 = Unit.a;
                    }
                    dVar2.p(false);
                }
                yz0.m(dVar2, false, false, false, true);
                dVar2.p(false);
                dVar2.p(false);
                bm6Var4 = bm6Var3;
            } else {
                if (i12 != 0) {
                    bm6Var3 = zl6.a;
                } else {
                    bm6Var3 = bm6Var2;
                }
                if (i5 != 0) {
                    bo3VarS = d12.S(0, null, 7);
                } else {
                    bo3VarS = bo3Var;
                }
                if (i6 != 0) {
                    function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj14) {
                            return obj14;
                        }
                    };
                }
                dVar2.O(-492369756);
                objF = dVar2.F();
                ck6Var = zk1.a;
                obj = objF;
                if (objF == ck6Var) {
                    androidx.compose.runtime.snapshots.d dVarE7 = androidx.compose.runtime.e.e();
                    dVarE7.add(eVar2.b());
                    Unit unit13 = Unit.a;
                    dVar2.V(dVarE7);
                    obj = dVarE7;
                }
                dVar2.p(false);
                dVar = (androidx.compose.runtime.snapshots.d) obj;
                dVar2.O(-492369756);
                objF2 = dVar2.F();
                if (objF2 == ck6Var) {
                    objF2 = new LinkedHashMap();
                    dVar2.V(objF2);
                }
                dVar2.p(false);
                map = (Map) objF2;
                dVar2.O(-1621449801);
                objB = eVar2.b();
                parcelableSnapshotMutableState = eVar2.c;
                if (Intrinsics.b(objB, parcelableSnapshotMutableState.getValue())) {
                    dVar2.O(1157296644);
                    zE = dVar2.e(eVar2);
                    objF3 = dVar2.F();
                    if (zE) {
                        objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            @NotNull
                            public final Boolean invoke(Object obj14) {
                                return Boolean.valueOf(!Intrinsics.b(obj14, eVar2.c.getValue()));
                            }
                        };
                        dVar2.V(objF3);
                    } else {
                        objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            @NotNull
                            public final Boolean invoke(Object obj14) {
                                return Boolean.valueOf(!Intrinsics.b(obj14, eVar2.c.getValue()));
                            }
                        };
                        dVar2.V(objF3);
                    }
                    dVar2.p(false);
                    hd1.w((Function1) objF3, dVar);
                    map.clear();
                }
                dVar2.p(false);
                if (!map.containsKey(parcelableSnapshotMutableState.getValue())) {
                    listIterator = dVar.listIterator();
                    i10 = 0;
                    while (true) {
                        jj4Var = (jj4) listIterator;
                        if (!jj4Var.hasNext()) {
                            i10 = -1;
                            break;
                        } else {
                            if (Intrinsics.b(function2.invoke(jj4Var.next()), function2.invoke(parcelableSnapshotMutableState.getValue()))) {
                                break;
                                break;
                            }
                            i10++;
                        }
                    }
                    if (i10 == -1) {
                        dVar.add(parcelableSnapshotMutableState.getValue());
                    } else {
                        dVar.set(i10, parcelableSnapshotMutableState.getValue());
                    }
                    map.clear();
                    size2 = dVar.size();
                    i11 = 0;
                    while (i11 < size2) {
                        Object obj14 = dVar.get(i11);
                        int i19 = i4;
                        map.put(obj14, hw6.S(dVar2, -1426421288, new CrossfadeKt$Crossfade$4$1(eVar2, i19, bo3VarS, obj14, u44Var2)));
                        i11++;
                        eVar2 = eVar;
                        u44Var2 = u44Var;
                        i4 = i19;
                    }
                }
                dVar2.O(-1990474327);
                la6 la6VarC7 = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar2);
                dVar2.O(1376089335);
                xe2 xe2Var7 = (xe2) dVar2.j(h.e);
                LayoutDirection layoutDirection7 = (LayoutDirection) dVar2.j(h.k);
                xk1.Y8.getClass();
                function0 = androidx.compose.ui.node.a.b;
                androidx.compose.runtime.internal.a aVarA7 = androidx.compose.ui.layout.c.a(bm6Var3);
                dVar2.Q();
                if (dVar2.O) {
                    dVar2.k(function0);
                } else {
                    dVar2.Y();
                }
                dVar2.x = false;
                d94.O(dVar2, la6VarC7, androidx.compose.ui.node.a.e);
                d94.O(dVar2, xe2Var7, androidx.compose.ui.node.a.d);
                d94.O(dVar2, layoutDirection7, androidx.compose.ui.node.a.f);
                dVar2.o();
                aVarA7.invoke(new sm9(dVar2), dVar2, 0);
                dVar2.O(2058660585);
                dVar2.O(-1253629305);
                dVar2.O(1930908853);
                size = dVar.size();
                while (i9 < size) {
                    Object obj15 = dVar.get(i9);
                    dVar2.K(-450541954, function2.invoke(obj15), 0, null);
                    function3 = (Function2) map.get(obj15);
                    if (function3 != null) {
                        function3.invoke(dVar2, 0);
                        Unit unit14 = Unit.a;
                    }
                    dVar2.p(false);
                }
                yz0.m(dVar2, false, false, false, true);
                dVar2.p(false);
                dVar2.p(false);
                bm6Var4 = bm6Var3;
            }
            function4 = function2;
            to8VarR = dVar2.r();
            if (to8VarR == null) {
                return;
            }
            to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final void invoke(@Nullable al1 al1Var2, int i110) {
                    b.c(eVar, bm6Var4, bo3VarS, function4, u44Var, al1Var2, i2 | 1, i3);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj16, Object obj17) {
                    invoke((al1) obj16, ((Number) obj17).intValue());
                    return Unit.a;
                }
            };
        }
        i4 |= 48;
        bm6Var2 = bm6Var;
        i5 = i3 & 2;
        if (i5 != 0) {
            i4 |= 128;
        }
        i6 = i3 & 4;
        if (i6 != 0) {
            if ((i2 & 7168) == 0) {
                function2 = function1;
                if (dVar2.e(function2)) {
                    i7 = VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
                } else {
                    i7 = 1024;
                }
                i4 |= i7;
            }
            if ((i3 & 8) != 0) {
                if ((57344 & i2) == 0) {
                    u44Var2 = u44Var;
                    if (dVar2.e(u44Var2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if (i5 != 2) {
                    if (i12 != 0) {
                        bm6Var3 = zl6.a;
                    } else {
                        bm6Var3 = bm6Var2;
                    }
                    if (i5 != 0) {
                        bo3VarS = d12.S(0, null, 7);
                    } else {
                        bo3VarS = bo3Var;
                    }
                    if (i6 != 0) {
                        function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj16) {
                                return obj16;
                            }
                        };
                    }
                    dVar2.O(-492369756);
                    objF = dVar2.F();
                    ck6Var = zk1.a;
                    obj = objF;
                    if (objF == ck6Var) {
                        androidx.compose.runtime.snapshots.d dVarE8 = androidx.compose.runtime.e.e();
                        dVarE8.add(eVar2.b());
                        Unit unit15 = Unit.a;
                        dVar2.V(dVarE8);
                        obj = dVarE8;
                    }
                    dVar2.p(false);
                    dVar = (androidx.compose.runtime.snapshots.d) obj;
                    dVar2.O(-492369756);
                    objF2 = dVar2.F();
                    if (objF2 == ck6Var) {
                        objF2 = new LinkedHashMap();
                        dVar2.V(objF2);
                    }
                    dVar2.p(false);
                    map = (Map) objF2;
                    dVar2.O(-1621449801);
                    objB = eVar2.b();
                    parcelableSnapshotMutableState = eVar2.c;
                    if (Intrinsics.b(objB, parcelableSnapshotMutableState.getValue())) {
                        dVar2.O(1157296644);
                        zE = dVar2.e(eVar2);
                        objF3 = dVar2.F();
                        if (zE) {
                            objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                @NotNull
                                public final Boolean invoke(Object obj16) {
                                    return Boolean.valueOf(!Intrinsics.b(obj16, eVar2.c.getValue()));
                                }
                            };
                            dVar2.V(objF3);
                        } else {
                            objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                @NotNull
                                public final Boolean invoke(Object obj16) {
                                    return Boolean.valueOf(!Intrinsics.b(obj16, eVar2.c.getValue()));
                                }
                            };
                            dVar2.V(objF3);
                        }
                        dVar2.p(false);
                        hd1.w((Function1) objF3, dVar);
                        map.clear();
                    }
                    dVar2.p(false);
                    if (!map.containsKey(parcelableSnapshotMutableState.getValue())) {
                        listIterator = dVar.listIterator();
                        i10 = 0;
                        while (true) {
                            jj4Var = (jj4) listIterator;
                            if (!jj4Var.hasNext()) {
                                i10 = -1;
                                break;
                            } else {
                                if (Intrinsics.b(function2.invoke(jj4Var.next()), function2.invoke(parcelableSnapshotMutableState.getValue()))) {
                                    break;
                                    break;
                                }
                                i10++;
                            }
                        }
                        if (i10 == -1) {
                            dVar.add(parcelableSnapshotMutableState.getValue());
                        } else {
                            dVar.set(i10, parcelableSnapshotMutableState.getValue());
                        }
                        map.clear();
                        size2 = dVar.size();
                        i11 = 0;
                        while (i11 < size2) {
                            Object obj16 = dVar.get(i11);
                            int i110 = i4;
                            map.put(obj16, hw6.S(dVar2, -1426421288, new CrossfadeKt$Crossfade$4$1(eVar2, i110, bo3VarS, obj16, u44Var2)));
                            i11++;
                            eVar2 = eVar;
                            u44Var2 = u44Var;
                            i4 = i110;
                        }
                    }
                    dVar2.O(-1990474327);
                    la6 la6VarC8 = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar2);
                    dVar2.O(1376089335);
                    xe2 xe2Var8 = (xe2) dVar2.j(h.e);
                    LayoutDirection layoutDirection8 = (LayoutDirection) dVar2.j(h.k);
                    xk1.Y8.getClass();
                    function0 = androidx.compose.ui.node.a.b;
                    androidx.compose.runtime.internal.a aVarA8 = androidx.compose.ui.layout.c.a(bm6Var3);
                    dVar2.Q();
                    if (dVar2.O) {
                        dVar2.k(function0);
                    } else {
                        dVar2.Y();
                    }
                    dVar2.x = false;
                    d94.O(dVar2, la6VarC8, androidx.compose.ui.node.a.e);
                    d94.O(dVar2, xe2Var8, androidx.compose.ui.node.a.d);
                    d94.O(dVar2, layoutDirection8, androidx.compose.ui.node.a.f);
                    dVar2.o();
                    aVarA8.invoke(new sm9(dVar2), dVar2, 0);
                    dVar2.O(2058660585);
                    dVar2.O(-1253629305);
                    dVar2.O(1930908853);
                    size = dVar.size();
                    while (i9 < size) {
                        Object obj17 = dVar.get(i9);
                        dVar2.K(-450541954, function2.invoke(obj17), 0, null);
                        function3 = (Function2) map.get(obj17);
                        if (function3 != null) {
                            function3.invoke(dVar2, 0);
                            Unit unit16 = Unit.a;
                        }
                        dVar2.p(false);
                    }
                    yz0.m(dVar2, false, false, false, true);
                    dVar2.p(false);
                    dVar2.p(false);
                    bm6Var4 = bm6Var3;
                } else {
                    if (i12 != 0) {
                        bm6Var3 = zl6.a;
                    } else {
                        bm6Var3 = bm6Var2;
                    }
                    if (i5 != 0) {
                        bo3VarS = d12.S(0, null, 7);
                    } else {
                        bo3VarS = bo3Var;
                    }
                    if (i6 != 0) {
                        function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj18) {
                                return obj18;
                            }
                        };
                    }
                    dVar2.O(-492369756);
                    objF = dVar2.F();
                    ck6Var = zk1.a;
                    obj = objF;
                    if (objF == ck6Var) {
                        androidx.compose.runtime.snapshots.d dVarE9 = androidx.compose.runtime.e.e();
                        dVarE9.add(eVar2.b());
                        Unit unit17 = Unit.a;
                        dVar2.V(dVarE9);
                        obj = dVarE9;
                    }
                    dVar2.p(false);
                    dVar = (androidx.compose.runtime.snapshots.d) obj;
                    dVar2.O(-492369756);
                    objF2 = dVar2.F();
                    if (objF2 == ck6Var) {
                        objF2 = new LinkedHashMap();
                        dVar2.V(objF2);
                    }
                    dVar2.p(false);
                    map = (Map) objF2;
                    dVar2.O(-1621449801);
                    objB = eVar2.b();
                    parcelableSnapshotMutableState = eVar2.c;
                    if (Intrinsics.b(objB, parcelableSnapshotMutableState.getValue())) {
                        dVar2.O(1157296644);
                        zE = dVar2.e(eVar2);
                        objF3 = dVar2.F();
                        if (zE) {
                            objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                @NotNull
                                public final Boolean invoke(Object obj18) {
                                    return Boolean.valueOf(!Intrinsics.b(obj18, eVar2.c.getValue()));
                                }
                            };
                            dVar2.V(objF3);
                        } else {
                            objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                @NotNull
                                public final Boolean invoke(Object obj18) {
                                    return Boolean.valueOf(!Intrinsics.b(obj18, eVar2.c.getValue()));
                                }
                            };
                            dVar2.V(objF3);
                        }
                        dVar2.p(false);
                        hd1.w((Function1) objF3, dVar);
                        map.clear();
                    }
                    dVar2.p(false);
                    if (!map.containsKey(parcelableSnapshotMutableState.getValue())) {
                        listIterator = dVar.listIterator();
                        i10 = 0;
                        while (true) {
                            jj4Var = (jj4) listIterator;
                            if (!jj4Var.hasNext()) {
                                i10 = -1;
                                break;
                            } else {
                                if (Intrinsics.b(function2.invoke(jj4Var.next()), function2.invoke(parcelableSnapshotMutableState.getValue()))) {
                                    break;
                                    break;
                                }
                                i10++;
                            }
                        }
                        if (i10 == -1) {
                            dVar.add(parcelableSnapshotMutableState.getValue());
                        } else {
                            dVar.set(i10, parcelableSnapshotMutableState.getValue());
                        }
                        map.clear();
                        size2 = dVar.size();
                        i11 = 0;
                        while (i11 < size2) {
                            Object obj18 = dVar.get(i11);
                            int i111 = i4;
                            map.put(obj18, hw6.S(dVar2, -1426421288, new CrossfadeKt$Crossfade$4$1(eVar2, i111, bo3VarS, obj18, u44Var2)));
                            i11++;
                            eVar2 = eVar;
                            u44Var2 = u44Var;
                            i4 = i111;
                        }
                    }
                    dVar2.O(-1990474327);
                    la6 la6VarC9 = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar2);
                    dVar2.O(1376089335);
                    xe2 xe2Var9 = (xe2) dVar2.j(h.e);
                    LayoutDirection layoutDirection9 = (LayoutDirection) dVar2.j(h.k);
                    xk1.Y8.getClass();
                    function0 = androidx.compose.ui.node.a.b;
                    androidx.compose.runtime.internal.a aVarA9 = androidx.compose.ui.layout.c.a(bm6Var3);
                    dVar2.Q();
                    if (dVar2.O) {
                        dVar2.k(function0);
                    } else {
                        dVar2.Y();
                    }
                    dVar2.x = false;
                    d94.O(dVar2, la6VarC9, androidx.compose.ui.node.a.e);
                    d94.O(dVar2, xe2Var9, androidx.compose.ui.node.a.d);
                    d94.O(dVar2, layoutDirection9, androidx.compose.ui.node.a.f);
                    dVar2.o();
                    aVarA9.invoke(new sm9(dVar2), dVar2, 0);
                    dVar2.O(2058660585);
                    dVar2.O(-1253629305);
                    dVar2.O(1930908853);
                    size = dVar.size();
                    while (i9 < size) {
                        Object obj19 = dVar.get(i9);
                        dVar2.K(-450541954, function2.invoke(obj19), 0, null);
                        function3 = (Function2) map.get(obj19);
                        if (function3 != null) {
                            function3.invoke(dVar2, 0);
                            Unit unit18 = Unit.a;
                        }
                        dVar2.p(false);
                    }
                    yz0.m(dVar2, false, false, false, true);
                    dVar2.p(false);
                    dVar2.p(false);
                    bm6Var4 = bm6Var3;
                }
                function4 = function2;
                to8VarR = dVar2.r();
                if (to8VarR == null) {
                    return;
                }
                to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public final void invoke(@Nullable al1 al1Var2, int i112) {
                        b.c(eVar, bm6Var4, bo3VarS, function4, u44Var, al1Var2, i2 | 1, i3);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj110, Object obj111) {
                        invoke((al1) obj110, ((Number) obj111).intValue());
                        return Unit.a;
                    }
                };
            }
            i4 |= 24576;
            u44Var2 = u44Var;
            if (i5 != 2) {
                if (i12 != 0) {
                    bm6Var3 = zl6.a;
                } else {
                    bm6Var3 = bm6Var2;
                }
                if (i5 != 0) {
                    bo3VarS = d12.S(0, null, 7);
                } else {
                    bo3VarS = bo3Var;
                }
                if (i6 != 0) {
                    function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj110) {
                            return obj110;
                        }
                    };
                }
                dVar2.O(-492369756);
                objF = dVar2.F();
                ck6Var = zk1.a;
                obj = objF;
                if (objF == ck6Var) {
                    androidx.compose.runtime.snapshots.d dVarE10 = androidx.compose.runtime.e.e();
                    dVarE10.add(eVar2.b());
                    Unit unit19 = Unit.a;
                    dVar2.V(dVarE10);
                    obj = dVarE10;
                }
                dVar2.p(false);
                dVar = (androidx.compose.runtime.snapshots.d) obj;
                dVar2.O(-492369756);
                objF2 = dVar2.F();
                if (objF2 == ck6Var) {
                    objF2 = new LinkedHashMap();
                    dVar2.V(objF2);
                }
                dVar2.p(false);
                map = (Map) objF2;
                dVar2.O(-1621449801);
                objB = eVar2.b();
                parcelableSnapshotMutableState = eVar2.c;
                if (Intrinsics.b(objB, parcelableSnapshotMutableState.getValue())) {
                    dVar2.O(1157296644);
                    zE = dVar2.e(eVar2);
                    objF3 = dVar2.F();
                    if (zE) {
                        objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            @NotNull
                            public final Boolean invoke(Object obj110) {
                                return Boolean.valueOf(!Intrinsics.b(obj110, eVar2.c.getValue()));
                            }
                        };
                        dVar2.V(objF3);
                    } else {
                        objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            @NotNull
                            public final Boolean invoke(Object obj110) {
                                return Boolean.valueOf(!Intrinsics.b(obj110, eVar2.c.getValue()));
                            }
                        };
                        dVar2.V(objF3);
                    }
                    dVar2.p(false);
                    hd1.w((Function1) objF3, dVar);
                    map.clear();
                }
                dVar2.p(false);
                if (!map.containsKey(parcelableSnapshotMutableState.getValue())) {
                    listIterator = dVar.listIterator();
                    i10 = 0;
                    while (true) {
                        jj4Var = (jj4) listIterator;
                        if (!jj4Var.hasNext()) {
                            i10 = -1;
                            break;
                        } else {
                            if (Intrinsics.b(function2.invoke(jj4Var.next()), function2.invoke(parcelableSnapshotMutableState.getValue()))) {
                                break;
                                break;
                            }
                            i10++;
                        }
                    }
                    if (i10 == -1) {
                        dVar.add(parcelableSnapshotMutableState.getValue());
                    } else {
                        dVar.set(i10, parcelableSnapshotMutableState.getValue());
                    }
                    map.clear();
                    size2 = dVar.size();
                    i11 = 0;
                    while (i11 < size2) {
                        Object obj110 = dVar.get(i11);
                        int i112 = i4;
                        map.put(obj110, hw6.S(dVar2, -1426421288, new CrossfadeKt$Crossfade$4$1(eVar2, i112, bo3VarS, obj110, u44Var2)));
                        i11++;
                        eVar2 = eVar;
                        u44Var2 = u44Var;
                        i4 = i112;
                    }
                }
                dVar2.O(-1990474327);
                la6 la6VarC10 = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar2);
                dVar2.O(1376089335);
                xe2 xe2Var10 = (xe2) dVar2.j(h.e);
                LayoutDirection layoutDirection10 = (LayoutDirection) dVar2.j(h.k);
                xk1.Y8.getClass();
                function0 = androidx.compose.ui.node.a.b;
                androidx.compose.runtime.internal.a aVarA10 = androidx.compose.ui.layout.c.a(bm6Var3);
                dVar2.Q();
                if (dVar2.O) {
                    dVar2.k(function0);
                } else {
                    dVar2.Y();
                }
                dVar2.x = false;
                d94.O(dVar2, la6VarC10, androidx.compose.ui.node.a.e);
                d94.O(dVar2, xe2Var10, androidx.compose.ui.node.a.d);
                d94.O(dVar2, layoutDirection10, androidx.compose.ui.node.a.f);
                dVar2.o();
                aVarA10.invoke(new sm9(dVar2), dVar2, 0);
                dVar2.O(2058660585);
                dVar2.O(-1253629305);
                dVar2.O(1930908853);
                size = dVar.size();
                while (i9 < size) {
                    Object obj111 = dVar.get(i9);
                    dVar2.K(-450541954, function2.invoke(obj111), 0, null);
                    function3 = (Function2) map.get(obj111);
                    if (function3 != null) {
                        function3.invoke(dVar2, 0);
                        Unit unit110 = Unit.a;
                    }
                    dVar2.p(false);
                }
                yz0.m(dVar2, false, false, false, true);
                dVar2.p(false);
                dVar2.p(false);
                bm6Var4 = bm6Var3;
            } else {
                if (i12 != 0) {
                    bm6Var3 = zl6.a;
                } else {
                    bm6Var3 = bm6Var2;
                }
                if (i5 != 0) {
                    bo3VarS = d12.S(0, null, 7);
                } else {
                    bo3VarS = bo3Var;
                }
                if (i6 != 0) {
                    function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj112) {
                            return obj112;
                        }
                    };
                }
                dVar2.O(-492369756);
                objF = dVar2.F();
                ck6Var = zk1.a;
                obj = objF;
                if (objF == ck6Var) {
                    androidx.compose.runtime.snapshots.d dVarE11 = androidx.compose.runtime.e.e();
                    dVarE11.add(eVar2.b());
                    Unit unit111 = Unit.a;
                    dVar2.V(dVarE11);
                    obj = dVarE11;
                }
                dVar2.p(false);
                dVar = (androidx.compose.runtime.snapshots.d) obj;
                dVar2.O(-492369756);
                objF2 = dVar2.F();
                if (objF2 == ck6Var) {
                    objF2 = new LinkedHashMap();
                    dVar2.V(objF2);
                }
                dVar2.p(false);
                map = (Map) objF2;
                dVar2.O(-1621449801);
                objB = eVar2.b();
                parcelableSnapshotMutableState = eVar2.c;
                if (Intrinsics.b(objB, parcelableSnapshotMutableState.getValue())) {
                    dVar2.O(1157296644);
                    zE = dVar2.e(eVar2);
                    objF3 = dVar2.F();
                    if (zE) {
                        objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            @NotNull
                            public final Boolean invoke(Object obj112) {
                                return Boolean.valueOf(!Intrinsics.b(obj112, eVar2.c.getValue()));
                            }
                        };
                        dVar2.V(objF3);
                    } else {
                        objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            @NotNull
                            public final Boolean invoke(Object obj112) {
                                return Boolean.valueOf(!Intrinsics.b(obj112, eVar2.c.getValue()));
                            }
                        };
                        dVar2.V(objF3);
                    }
                    dVar2.p(false);
                    hd1.w((Function1) objF3, dVar);
                    map.clear();
                }
                dVar2.p(false);
                if (!map.containsKey(parcelableSnapshotMutableState.getValue())) {
                    listIterator = dVar.listIterator();
                    i10 = 0;
                    while (true) {
                        jj4Var = (jj4) listIterator;
                        if (!jj4Var.hasNext()) {
                            i10 = -1;
                            break;
                        } else {
                            if (Intrinsics.b(function2.invoke(jj4Var.next()), function2.invoke(parcelableSnapshotMutableState.getValue()))) {
                                break;
                                break;
                            }
                            i10++;
                        }
                    }
                    if (i10 == -1) {
                        dVar.add(parcelableSnapshotMutableState.getValue());
                    } else {
                        dVar.set(i10, parcelableSnapshotMutableState.getValue());
                    }
                    map.clear();
                    size2 = dVar.size();
                    i11 = 0;
                    while (i11 < size2) {
                        Object obj112 = dVar.get(i11);
                        int i113 = i4;
                        map.put(obj112, hw6.S(dVar2, -1426421288, new CrossfadeKt$Crossfade$4$1(eVar2, i113, bo3VarS, obj112, u44Var2)));
                        i11++;
                        eVar2 = eVar;
                        u44Var2 = u44Var;
                        i4 = i113;
                    }
                }
                dVar2.O(-1990474327);
                la6 la6VarC11 = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar2);
                dVar2.O(1376089335);
                xe2 xe2Var11 = (xe2) dVar2.j(h.e);
                LayoutDirection layoutDirection11 = (LayoutDirection) dVar2.j(h.k);
                xk1.Y8.getClass();
                function0 = androidx.compose.ui.node.a.b;
                androidx.compose.runtime.internal.a aVarA11 = androidx.compose.ui.layout.c.a(bm6Var3);
                dVar2.Q();
                if (dVar2.O) {
                    dVar2.k(function0);
                } else {
                    dVar2.Y();
                }
                dVar2.x = false;
                d94.O(dVar2, la6VarC11, androidx.compose.ui.node.a.e);
                d94.O(dVar2, xe2Var11, androidx.compose.ui.node.a.d);
                d94.O(dVar2, layoutDirection11, androidx.compose.ui.node.a.f);
                dVar2.o();
                aVarA11.invoke(new sm9(dVar2), dVar2, 0);
                dVar2.O(2058660585);
                dVar2.O(-1253629305);
                dVar2.O(1930908853);
                size = dVar.size();
                while (i9 < size) {
                    Object obj113 = dVar.get(i9);
                    dVar2.K(-450541954, function2.invoke(obj113), 0, null);
                    function3 = (Function2) map.get(obj113);
                    if (function3 != null) {
                        function3.invoke(dVar2, 0);
                        Unit unit112 = Unit.a;
                    }
                    dVar2.p(false);
                }
                yz0.m(dVar2, false, false, false, true);
                dVar2.p(false);
                dVar2.p(false);
                bm6Var4 = bm6Var3;
            }
            function4 = function2;
            to8VarR = dVar2.r();
            if (to8VarR == null) {
                return;
            }
            to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final void invoke(@Nullable al1 al1Var2, int i114) {
                    b.c(eVar, bm6Var4, bo3VarS, function4, u44Var, al1Var2, i2 | 1, i3);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj114, Object obj115) {
                    invoke((al1) obj114, ((Number) obj115).intValue());
                    return Unit.a;
                }
            };
        }
        i4 |= 3072;
        function2 = function1;
        if ((i3 & 8) != 0) {
            if ((57344 & i2) == 0) {
                u44Var2 = u44Var;
                if (dVar2.e(u44Var2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            if (i5 != 2) {
                if (i12 != 0) {
                    bm6Var3 = zl6.a;
                } else {
                    bm6Var3 = bm6Var2;
                }
                if (i5 != 0) {
                    bo3VarS = d12.S(0, null, 7);
                } else {
                    bo3VarS = bo3Var;
                }
                if (i6 != 0) {
                    function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj114) {
                            return obj114;
                        }
                    };
                }
                dVar2.O(-492369756);
                objF = dVar2.F();
                ck6Var = zk1.a;
                obj = objF;
                if (objF == ck6Var) {
                    androidx.compose.runtime.snapshots.d dVarE12 = androidx.compose.runtime.e.e();
                    dVarE12.add(eVar2.b());
                    Unit unit113 = Unit.a;
                    dVar2.V(dVarE12);
                    obj = dVarE12;
                }
                dVar2.p(false);
                dVar = (androidx.compose.runtime.snapshots.d) obj;
                dVar2.O(-492369756);
                objF2 = dVar2.F();
                if (objF2 == ck6Var) {
                    objF2 = new LinkedHashMap();
                    dVar2.V(objF2);
                }
                dVar2.p(false);
                map = (Map) objF2;
                dVar2.O(-1621449801);
                objB = eVar2.b();
                parcelableSnapshotMutableState = eVar2.c;
                if (Intrinsics.b(objB, parcelableSnapshotMutableState.getValue())) {
                    dVar2.O(1157296644);
                    zE = dVar2.e(eVar2);
                    objF3 = dVar2.F();
                    if (zE) {
                        objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            @NotNull
                            public final Boolean invoke(Object obj114) {
                                return Boolean.valueOf(!Intrinsics.b(obj114, eVar2.c.getValue()));
                            }
                        };
                        dVar2.V(objF3);
                    } else {
                        objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            @NotNull
                            public final Boolean invoke(Object obj114) {
                                return Boolean.valueOf(!Intrinsics.b(obj114, eVar2.c.getValue()));
                            }
                        };
                        dVar2.V(objF3);
                    }
                    dVar2.p(false);
                    hd1.w((Function1) objF3, dVar);
                    map.clear();
                }
                dVar2.p(false);
                if (!map.containsKey(parcelableSnapshotMutableState.getValue())) {
                    listIterator = dVar.listIterator();
                    i10 = 0;
                    while (true) {
                        jj4Var = (jj4) listIterator;
                        if (!jj4Var.hasNext()) {
                            i10 = -1;
                            break;
                        } else {
                            if (Intrinsics.b(function2.invoke(jj4Var.next()), function2.invoke(parcelableSnapshotMutableState.getValue()))) {
                                break;
                                break;
                            }
                            i10++;
                        }
                    }
                    if (i10 == -1) {
                        dVar.add(parcelableSnapshotMutableState.getValue());
                    } else {
                        dVar.set(i10, parcelableSnapshotMutableState.getValue());
                    }
                    map.clear();
                    size2 = dVar.size();
                    i11 = 0;
                    while (i11 < size2) {
                        Object obj114 = dVar.get(i11);
                        int i114 = i4;
                        map.put(obj114, hw6.S(dVar2, -1426421288, new CrossfadeKt$Crossfade$4$1(eVar2, i114, bo3VarS, obj114, u44Var2)));
                        i11++;
                        eVar2 = eVar;
                        u44Var2 = u44Var;
                        i4 = i114;
                    }
                }
                dVar2.O(-1990474327);
                la6 la6VarC12 = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar2);
                dVar2.O(1376089335);
                xe2 xe2Var12 = (xe2) dVar2.j(h.e);
                LayoutDirection layoutDirection12 = (LayoutDirection) dVar2.j(h.k);
                xk1.Y8.getClass();
                function0 = androidx.compose.ui.node.a.b;
                androidx.compose.runtime.internal.a aVarA12 = androidx.compose.ui.layout.c.a(bm6Var3);
                dVar2.Q();
                if (dVar2.O) {
                    dVar2.k(function0);
                } else {
                    dVar2.Y();
                }
                dVar2.x = false;
                d94.O(dVar2, la6VarC12, androidx.compose.ui.node.a.e);
                d94.O(dVar2, xe2Var12, androidx.compose.ui.node.a.d);
                d94.O(dVar2, layoutDirection12, androidx.compose.ui.node.a.f);
                dVar2.o();
                aVarA12.invoke(new sm9(dVar2), dVar2, 0);
                dVar2.O(2058660585);
                dVar2.O(-1253629305);
                dVar2.O(1930908853);
                size = dVar.size();
                while (i9 < size) {
                    Object obj115 = dVar.get(i9);
                    dVar2.K(-450541954, function2.invoke(obj115), 0, null);
                    function3 = (Function2) map.get(obj115);
                    if (function3 != null) {
                        function3.invoke(dVar2, 0);
                        Unit unit114 = Unit.a;
                    }
                    dVar2.p(false);
                }
                yz0.m(dVar2, false, false, false, true);
                dVar2.p(false);
                dVar2.p(false);
                bm6Var4 = bm6Var3;
            } else {
                if (i12 != 0) {
                    bm6Var3 = zl6.a;
                } else {
                    bm6Var3 = bm6Var2;
                }
                if (i5 != 0) {
                    bo3VarS = d12.S(0, null, 7);
                } else {
                    bo3VarS = bo3Var;
                }
                if (i6 != 0) {
                    function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj116) {
                            return obj116;
                        }
                    };
                }
                dVar2.O(-492369756);
                objF = dVar2.F();
                ck6Var = zk1.a;
                obj = objF;
                if (objF == ck6Var) {
                    androidx.compose.runtime.snapshots.d dVarE13 = androidx.compose.runtime.e.e();
                    dVarE13.add(eVar2.b());
                    Unit unit115 = Unit.a;
                    dVar2.V(dVarE13);
                    obj = dVarE13;
                }
                dVar2.p(false);
                dVar = (androidx.compose.runtime.snapshots.d) obj;
                dVar2.O(-492369756);
                objF2 = dVar2.F();
                if (objF2 == ck6Var) {
                    objF2 = new LinkedHashMap();
                    dVar2.V(objF2);
                }
                dVar2.p(false);
                map = (Map) objF2;
                dVar2.O(-1621449801);
                objB = eVar2.b();
                parcelableSnapshotMutableState = eVar2.c;
                if (Intrinsics.b(objB, parcelableSnapshotMutableState.getValue())) {
                    dVar2.O(1157296644);
                    zE = dVar2.e(eVar2);
                    objF3 = dVar2.F();
                    if (zE) {
                        objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            @NotNull
                            public final Boolean invoke(Object obj116) {
                                return Boolean.valueOf(!Intrinsics.b(obj116, eVar2.c.getValue()));
                            }
                        };
                        dVar2.V(objF3);
                    } else {
                        objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            @NotNull
                            public final Boolean invoke(Object obj116) {
                                return Boolean.valueOf(!Intrinsics.b(obj116, eVar2.c.getValue()));
                            }
                        };
                        dVar2.V(objF3);
                    }
                    dVar2.p(false);
                    hd1.w((Function1) objF3, dVar);
                    map.clear();
                }
                dVar2.p(false);
                if (!map.containsKey(parcelableSnapshotMutableState.getValue())) {
                    listIterator = dVar.listIterator();
                    i10 = 0;
                    while (true) {
                        jj4Var = (jj4) listIterator;
                        if (!jj4Var.hasNext()) {
                            i10 = -1;
                            break;
                        } else {
                            if (Intrinsics.b(function2.invoke(jj4Var.next()), function2.invoke(parcelableSnapshotMutableState.getValue()))) {
                                break;
                                break;
                            }
                            i10++;
                        }
                    }
                    if (i10 == -1) {
                        dVar.add(parcelableSnapshotMutableState.getValue());
                    } else {
                        dVar.set(i10, parcelableSnapshotMutableState.getValue());
                    }
                    map.clear();
                    size2 = dVar.size();
                    i11 = 0;
                    while (i11 < size2) {
                        Object obj116 = dVar.get(i11);
                        int i115 = i4;
                        map.put(obj116, hw6.S(dVar2, -1426421288, new CrossfadeKt$Crossfade$4$1(eVar2, i115, bo3VarS, obj116, u44Var2)));
                        i11++;
                        eVar2 = eVar;
                        u44Var2 = u44Var;
                        i4 = i115;
                    }
                }
                dVar2.O(-1990474327);
                la6 la6VarC13 = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar2);
                dVar2.O(1376089335);
                xe2 xe2Var13 = (xe2) dVar2.j(h.e);
                LayoutDirection layoutDirection13 = (LayoutDirection) dVar2.j(h.k);
                xk1.Y8.getClass();
                function0 = androidx.compose.ui.node.a.b;
                androidx.compose.runtime.internal.a aVarA13 = androidx.compose.ui.layout.c.a(bm6Var3);
                dVar2.Q();
                if (dVar2.O) {
                    dVar2.k(function0);
                } else {
                    dVar2.Y();
                }
                dVar2.x = false;
                d94.O(dVar2, la6VarC13, androidx.compose.ui.node.a.e);
                d94.O(dVar2, xe2Var13, androidx.compose.ui.node.a.d);
                d94.O(dVar2, layoutDirection13, androidx.compose.ui.node.a.f);
                dVar2.o();
                aVarA13.invoke(new sm9(dVar2), dVar2, 0);
                dVar2.O(2058660585);
                dVar2.O(-1253629305);
                dVar2.O(1930908853);
                size = dVar.size();
                while (i9 < size) {
                    Object obj117 = dVar.get(i9);
                    dVar2.K(-450541954, function2.invoke(obj117), 0, null);
                    function3 = (Function2) map.get(obj117);
                    if (function3 != null) {
                        function3.invoke(dVar2, 0);
                        Unit unit116 = Unit.a;
                    }
                    dVar2.p(false);
                }
                yz0.m(dVar2, false, false, false, true);
                dVar2.p(false);
                dVar2.p(false);
                bm6Var4 = bm6Var3;
            }
            function4 = function2;
            to8VarR = dVar2.r();
            if (to8VarR == null) {
                return;
            }
            to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final void invoke(@Nullable al1 al1Var2, int i116) {
                    b.c(eVar, bm6Var4, bo3VarS, function4, u44Var, al1Var2, i2 | 1, i3);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj118, Object obj119) {
                    invoke((al1) obj118, ((Number) obj119).intValue());
                    return Unit.a;
                }
            };
        }
        i4 |= 24576;
        u44Var2 = u44Var;
        if (i5 != 2) {
            if (i12 != 0) {
                bm6Var3 = zl6.a;
            } else {
                bm6Var3 = bm6Var2;
            }
            if (i5 != 0) {
                bo3VarS = d12.S(0, null, 7);
            } else {
                bo3VarS = bo3Var;
            }
            if (i6 != 0) {
                function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj118) {
                        return obj118;
                    }
                };
            }
            dVar2.O(-492369756);
            objF = dVar2.F();
            ck6Var = zk1.a;
            obj = objF;
            if (objF == ck6Var) {
                androidx.compose.runtime.snapshots.d dVarE14 = androidx.compose.runtime.e.e();
                dVarE14.add(eVar2.b());
                Unit unit117 = Unit.a;
                dVar2.V(dVarE14);
                obj = dVarE14;
            }
            dVar2.p(false);
            dVar = (androidx.compose.runtime.snapshots.d) obj;
            dVar2.O(-492369756);
            objF2 = dVar2.F();
            if (objF2 == ck6Var) {
                objF2 = new LinkedHashMap();
                dVar2.V(objF2);
            }
            dVar2.p(false);
            map = (Map) objF2;
            dVar2.O(-1621449801);
            objB = eVar2.b();
            parcelableSnapshotMutableState = eVar2.c;
            if (Intrinsics.b(objB, parcelableSnapshotMutableState.getValue())) {
                dVar2.O(1157296644);
                zE = dVar2.e(eVar2);
                objF3 = dVar2.F();
                if (zE) {
                    objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        @NotNull
                        public final Boolean invoke(Object obj118) {
                            return Boolean.valueOf(!Intrinsics.b(obj118, eVar2.c.getValue()));
                        }
                    };
                    dVar2.V(objF3);
                } else {
                    objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        @NotNull
                        public final Boolean invoke(Object obj118) {
                            return Boolean.valueOf(!Intrinsics.b(obj118, eVar2.c.getValue()));
                        }
                    };
                    dVar2.V(objF3);
                }
                dVar2.p(false);
                hd1.w((Function1) objF3, dVar);
                map.clear();
            }
            dVar2.p(false);
            if (!map.containsKey(parcelableSnapshotMutableState.getValue())) {
                listIterator = dVar.listIterator();
                i10 = 0;
                while (true) {
                    jj4Var = (jj4) listIterator;
                    if (!jj4Var.hasNext()) {
                        i10 = -1;
                        break;
                    } else {
                        if (Intrinsics.b(function2.invoke(jj4Var.next()), function2.invoke(parcelableSnapshotMutableState.getValue()))) {
                            break;
                            break;
                        }
                        i10++;
                    }
                }
                if (i10 == -1) {
                    dVar.add(parcelableSnapshotMutableState.getValue());
                } else {
                    dVar.set(i10, parcelableSnapshotMutableState.getValue());
                }
                map.clear();
                size2 = dVar.size();
                i11 = 0;
                while (i11 < size2) {
                    Object obj118 = dVar.get(i11);
                    int i116 = i4;
                    map.put(obj118, hw6.S(dVar2, -1426421288, new CrossfadeKt$Crossfade$4$1(eVar2, i116, bo3VarS, obj118, u44Var2)));
                    i11++;
                    eVar2 = eVar;
                    u44Var2 = u44Var;
                    i4 = i116;
                }
            }
            dVar2.O(-1990474327);
            la6 la6VarC14 = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar2);
            dVar2.O(1376089335);
            xe2 xe2Var14 = (xe2) dVar2.j(h.e);
            LayoutDirection layoutDirection14 = (LayoutDirection) dVar2.j(h.k);
            xk1.Y8.getClass();
            function0 = androidx.compose.ui.node.a.b;
            androidx.compose.runtime.internal.a aVarA14 = androidx.compose.ui.layout.c.a(bm6Var3);
            dVar2.Q();
            if (dVar2.O) {
                dVar2.k(function0);
            } else {
                dVar2.Y();
            }
            dVar2.x = false;
            d94.O(dVar2, la6VarC14, androidx.compose.ui.node.a.e);
            d94.O(dVar2, xe2Var14, androidx.compose.ui.node.a.d);
            d94.O(dVar2, layoutDirection14, androidx.compose.ui.node.a.f);
            dVar2.o();
            aVarA14.invoke(new sm9(dVar2), dVar2, 0);
            dVar2.O(2058660585);
            dVar2.O(-1253629305);
            dVar2.O(1930908853);
            size = dVar.size();
            while (i9 < size) {
                Object obj119 = dVar.get(i9);
                dVar2.K(-450541954, function2.invoke(obj119), 0, null);
                function3 = (Function2) map.get(obj119);
                if (function3 != null) {
                    function3.invoke(dVar2, 0);
                    Unit unit118 = Unit.a;
                }
                dVar2.p(false);
            }
            yz0.m(dVar2, false, false, false, true);
            dVar2.p(false);
            dVar2.p(false);
            bm6Var4 = bm6Var3;
        } else {
            if (i12 != 0) {
                bm6Var3 = zl6.a;
            } else {
                bm6Var3 = bm6Var2;
            }
            if (i5 != 0) {
                bo3VarS = d12.S(0, null, 7);
            } else {
                bo3VarS = bo3Var;
            }
            if (i6 != 0) {
                function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj1110) {
                        return obj1110;
                    }
                };
            }
            dVar2.O(-492369756);
            objF = dVar2.F();
            ck6Var = zk1.a;
            obj = objF;
            if (objF == ck6Var) {
                androidx.compose.runtime.snapshots.d dVarE15 = androidx.compose.runtime.e.e();
                dVarE15.add(eVar2.b());
                Unit unit119 = Unit.a;
                dVar2.V(dVarE15);
                obj = dVarE15;
            }
            dVar2.p(false);
            dVar = (androidx.compose.runtime.snapshots.d) obj;
            dVar2.O(-492369756);
            objF2 = dVar2.F();
            if (objF2 == ck6Var) {
                objF2 = new LinkedHashMap();
                dVar2.V(objF2);
            }
            dVar2.p(false);
            map = (Map) objF2;
            dVar2.O(-1621449801);
            objB = eVar2.b();
            parcelableSnapshotMutableState = eVar2.c;
            if (Intrinsics.b(objB, parcelableSnapshotMutableState.getValue())) {
                dVar2.O(1157296644);
                zE = dVar2.e(eVar2);
                objF3 = dVar2.F();
                if (zE) {
                    objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        @NotNull
                        public final Boolean invoke(Object obj1110) {
                            return Boolean.valueOf(!Intrinsics.b(obj1110, eVar2.c.getValue()));
                        }
                    };
                    dVar2.V(objF3);
                } else {
                    objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        @NotNull
                        public final Boolean invoke(Object obj1110) {
                            return Boolean.valueOf(!Intrinsics.b(obj1110, eVar2.c.getValue()));
                        }
                    };
                    dVar2.V(objF3);
                }
                dVar2.p(false);
                hd1.w((Function1) objF3, dVar);
                map.clear();
            }
            dVar2.p(false);
            if (!map.containsKey(parcelableSnapshotMutableState.getValue())) {
                listIterator = dVar.listIterator();
                i10 = 0;
                while (true) {
                    jj4Var = (jj4) listIterator;
                    if (!jj4Var.hasNext()) {
                        i10 = -1;
                        break;
                    } else {
                        if (Intrinsics.b(function2.invoke(jj4Var.next()), function2.invoke(parcelableSnapshotMutableState.getValue()))) {
                            break;
                            break;
                        }
                        i10++;
                    }
                }
                if (i10 == -1) {
                    dVar.add(parcelableSnapshotMutableState.getValue());
                } else {
                    dVar.set(i10, parcelableSnapshotMutableState.getValue());
                }
                map.clear();
                size2 = dVar.size();
                i11 = 0;
                while (i11 < size2) {
                    Object obj1110 = dVar.get(i11);
                    int i117 = i4;
                    map.put(obj1110, hw6.S(dVar2, -1426421288, new CrossfadeKt$Crossfade$4$1(eVar2, i117, bo3VarS, obj1110, u44Var2)));
                    i11++;
                    eVar2 = eVar;
                    u44Var2 = u44Var;
                    i4 = i117;
                }
            }
            dVar2.O(-1990474327);
            la6 la6VarC15 = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar2);
            dVar2.O(1376089335);
            xe2 xe2Var15 = (xe2) dVar2.j(h.e);
            LayoutDirection layoutDirection15 = (LayoutDirection) dVar2.j(h.k);
            xk1.Y8.getClass();
            function0 = androidx.compose.ui.node.a.b;
            androidx.compose.runtime.internal.a aVarA15 = androidx.compose.ui.layout.c.a(bm6Var3);
            dVar2.Q();
            if (dVar2.O) {
                dVar2.k(function0);
            } else {
                dVar2.Y();
            }
            dVar2.x = false;
            d94.O(dVar2, la6VarC15, androidx.compose.ui.node.a.e);
            d94.O(dVar2, xe2Var15, androidx.compose.ui.node.a.d);
            d94.O(dVar2, layoutDirection15, androidx.compose.ui.node.a.f);
            dVar2.o();
            aVarA15.invoke(new sm9(dVar2), dVar2, 0);
            dVar2.O(2058660585);
            dVar2.O(-1253629305);
            dVar2.O(1930908853);
            size = dVar.size();
            while (i9 < size) {
                Object obj1111 = dVar.get(i9);
                dVar2.K(-450541954, function2.invoke(obj1111), 0, null);
                function3 = (Function2) map.get(obj1111);
                if (function3 != null) {
                    function3.invoke(dVar2, 0);
                    Unit unit1110 = Unit.a;
                }
                dVar2.p(false);
            }
            yz0.m(dVar2, false, false, false, true);
            dVar2.p(false);
            dVar2.p(false);
            bm6Var4 = bm6Var3;
        }
        function4 = function2;
        to8VarR = dVar2.r();
        if (to8VarR == null) {
            return;
        }
        to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public final void invoke(@Nullable al1 al1Var2, int i118) {
                b.c(eVar, bm6Var4, bo3VarS, function4, u44Var, al1Var2, i2 | 1, i3);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj1112, Object obj1113) {
                invoke((al1) obj1112, ((Number) obj1113).intValue());
                return Unit.a;
            }
        };
    }

    public static final void d(final Object obj, bm6 bm6Var, bo3 bo3Var, u44 u44Var, al1 al1Var, final int i2, final int i3) {
        int i4;
        final u44 u44Var2;
        final bm6 bm6Var2;
        final bo3 bo3Var2;
        u44Var.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(523603005);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i4 = (dVar.e(obj) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 |= 48;
        } else if ((i2 & 112) == 0) {
            i4 |= dVar.e(bm6Var) ? 32 : 16;
        }
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 |= 128;
        }
        if ((i3 & 8) != 0) {
            i4 |= 3072;
        } else if ((i2 & 7168) == 0) {
            i4 |= dVar.e(u44Var) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024;
        }
        if (i6 == 4 && (i4 & 5851) == 1170 && dVar.x()) {
            dVar.J();
            u44Var2 = u44Var;
            bo3Var2 = bo3Var;
            bm6Var2 = bm6Var;
        } else {
            if (i5 != 0) {
                bm6Var = zl6.a;
            }
            bm6 bm6Var3 = bm6Var;
            if (i6 != 0) {
                bo3Var = d12.S(0, null, 7);
            }
            bo3 bo3Var3 = bo3Var;
            c(androidx.compose.animation.core.d.h(obj, null, dVar, i4 & 14, 2), bm6Var3, bo3Var3, null, u44Var, dVar, (i4 & 112) | 512 | ((i4 << 3) & 57344), 4);
            u44Var2 = u44Var;
            bm6Var2 = bm6Var3;
            bo3Var2 = bo3Var3;
        }
        to8 to8VarR = dVar.r();
        if (to8VarR == null) {
            return;
        }
        to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public final void invoke(@Nullable al1 al1Var2, int i7) {
                b.d(obj, bm6Var2, bo3Var2, u44Var2, al1Var2, i2 | 1, i3);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                invoke((al1) obj2, ((Number) obj3).intValue());
                return Unit.a;
            }
        };
    }

    public static bm6 e(bm6 bm6Var) {
        final Function2 function2 = null;
        final zs9 zs9VarR = d12.R(7, null);
        bm6Var.getClass();
        return androidx.compose.ui.b.a(bm6Var, i.a, new u44() { // from class: androidx.compose.animation.AnimationModifierKt$animateContentSize$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            @NotNull
            public final bm6 invoke(@NotNull bm6 bm6Var2, @Nullable al1 al1Var, int i2) {
                bm6Var2.getClass();
                androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
                dVar.O(-843180607);
                dVar.O(773894976);
                dVar.O(-492369756);
                Object objF = dVar.F();
                ck6 ck6Var = zk1.a;
                if (objF == ck6Var) {
                    androidx.compose.runtime.f fVar = new androidx.compose.runtime.f(hya.x(EmptyCoroutineContext.INSTANCE, dVar));
                    dVar.V(fVar);
                    objF = fVar;
                }
                dVar.p(false);
                uq1 uq1Var = ((androidx.compose.runtime.f) objF).a;
                dVar.p(false);
                bo3 bo3Var = zs9VarR;
                dVar.O(1157296644);
                boolean zE = dVar.e(uq1Var);
                Object objF2 = dVar.F();
                if (zE || objF2 == ck6Var) {
                    objF2 = new e(bo3Var, uq1Var);
                    dVar.V(objF2);
                }
                dVar.p(false);
                e eVar = (e) objF2;
                eVar.c = function2;
                bm6 bm6VarW = jna.F(bm6Var2, null, 61439).w(eVar);
                dVar.p(false);
                return bm6VarW;
            }

            @Override // defpackage.u44
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((bm6) obj, (al1) obj2, ((Number) obj3).intValue());
            }
        });
    }

    public static final EnterExitState f(androidx.compose.animation.core.e eVar, Function1 function1, Object obj, al1 al1Var) {
        EnterExitState enterExitState;
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.O(361571134);
        dVar.K(-721837481, eVar, 0, null);
        if (!eVar.d()) {
            dVar.O(-492369756);
            Object objF = dVar.F();
            if (objF == zk1.a) {
                objF = androidx.compose.runtime.e.f(Boolean.FALSE, ck6.e);
                dVar.V(objF);
            }
            dVar.p(false);
            zr6 zr6Var = (zr6) objF;
            if (((Boolean) function1.invoke(eVar.b())).booleanValue()) {
                zr6Var.setValue(Boolean.TRUE);
            }
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                enterExitState = EnterExitState.Visible;
            } else {
                enterExitState = ((Boolean) zr6Var.getValue()).booleanValue() ? EnterExitState.PostExit : EnterExitState.PreEnter;
            }
        } else if (((Boolean) function1.invoke(obj)).booleanValue()) {
            enterExitState = EnterExitState.Visible;
        } else {
            enterExitState = ((Boolean) function1.invoke(eVar.b())).booleanValue() ? EnterExitState.PostExit : EnterExitState.PreEnter;
        }
        dVar.p(false);
        dVar.p(false);
        return enterExitState;
    }
}
