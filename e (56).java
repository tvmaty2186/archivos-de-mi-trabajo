package androidx.compose.runtime;

import android.util.SparseArray;
import defpackage.al1;
import defpackage.bh7;
import defpackage.ck6;
import defpackage.cv9;
import defpackage.es6;
import defpackage.gl1;
import defpackage.gp9;
import defpackage.hp9;
import defpackage.hya;
import defpackage.ip9;
import defpackage.iw6;
import defpackage.l43;
import defpackage.lb0;
import defpackage.ln9;
import defpackage.m10;
import defpackage.on9;
import defpackage.qhc;
import defpackage.rb8;
import defpackage.rl7;
import defpackage.rn9;
import defpackage.to8;
import defpackage.x39;
import defpackage.xo7;
import defpackage.yo7;
import defpackage.zk1;
import defpackage.zn;
import defpackage.zr6;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e {
    /* JADX WARN: Code duplicated, block: B:39:0x00c2 A[DONT_INVERT, LOOP:1: B:39:0x00c2->B:52:0x00f9, LOOP_START, PHI: r7
      0x00c2: PHI (r7v13 int) = (r7v11 int), (r7v16 int) binds: [B:38:0x00c0, B:52:0x00f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:53:0x0102  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:84:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:90:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(final rb8[] rb8VarArr, final Function2 function2, al1 al1Var, final int i2) {
        yo7 yo7VarI;
        boolean z;
        boolean z2;
        to8 to8VarR;
        zn znVar;
        int[] iArr;
        int i3;
        yo7 yo7Var;
        Object obj;
        Object obj2;
        int i4;
        Object obj3 = iw6.e;
        Object obj4 = iw6.d;
        d dVar = (d) al1Var;
        dVar.P(-1390796515);
        m10 m10Var = dVar.w;
        yo7 yo7Var2 = dVar.J;
        if (yo7Var2 == null) {
            int i5 = dVar.F.f3579i;
            if (dVar.O && dVar.I) {
                int iW = dVar.H.u;
                while (true) {
                    if (iW > 0) {
                        on9 on9Var = dVar.H;
                        if (on9Var.b[on9Var.p(iW) * 5] == 202) {
                            on9 on9Var2 = dVar.H;
                            int iP = on9Var2.p(iW);
                            int i6 = 3;
                            if (qhc.e(iP, on9Var2.b)) {
                                Object[] objArr = on9Var2.c;
                                int[] iArr2 = on9Var2.b;
                                int i7 = iP * 5;
                                int i8 = iArr2[i7 + 4];
                                switch (iArr2[i7 + 1] >> 30) {
                                    case 0:
                                        i4 = 0;
                                        break;
                                    case 1:
                                    case 2:
                                    case 4:
                                        i4 = 1;
                                        break;
                                    case 3:
                                    case 5:
                                    case 6:
                                        i4 = 2;
                                        break;
                                    default:
                                        i4 = 3;
                                        break;
                                }
                                obj = objArr[i4 + i8];
                            } else {
                                obj = null;
                            }
                            if (Intrinsics.b(obj, obj4)) {
                                on9 on9Var3 = dVar.H;
                                int iP2 = on9Var3.p(iW);
                                if (qhc.d(iP2, on9Var3.b)) {
                                    Object[] objArr2 = on9Var3.c;
                                    int[] iArr3 = on9Var3.b;
                                    int iF = on9Var3.f(iP2, iArr3);
                                    switch (iArr3[(iP2 * 5) + 1] >> 29) {
                                        case 0:
                                            i6 = 0;
                                            break;
                                        case 1:
                                        case 2:
                                        case 4:
                                            i6 = 1;
                                            break;
                                        case 3:
                                        case 5:
                                        case 6:
                                            i6 = 2;
                                            break;
                                    }
                                    obj2 = objArr2[i6 + iF];
                                } else {
                                    obj2 = zk1.a;
                                }
                                obj2.getClass();
                                yo7Var2 = (yo7) obj2;
                                dVar.J = yo7Var2;
                            }
                        }
                        on9 on9Var4 = dVar.H;
                        iW = on9Var4.w(iW, on9Var4.b);
                    } else if (dVar.F.c > 0) {
                        while (true) {
                            if (i5 > 0) {
                                ln9 ln9Var = dVar.F;
                                iArr = ln9Var.b;
                                i3 = i5 * 5;
                                if (iArr[i3] != 202) {
                                }
                                i5 = dVar.F.b[i3 + 2];
                            } else {
                                yo7Var2 = dVar.t;
                                dVar.J = yo7Var2;
                            }
                        }
                    } else {
                        yo7Var2 = dVar.t;
                        dVar.J = yo7Var2;
                    }
                }
            } else if (dVar.F.c > 0) {
                while (true) {
                    if (i5 > 0) {
                        ln9 ln9Var2 = dVar.F;
                        iArr = ln9Var2.b;
                        i3 = i5 * 5;
                        if (iArr[i3] != 202 && Intrinsics.b(ln9Var2.j(i5, iArr), obj4)) {
                            zn znVar2 = dVar.u;
                            if (znVar2 == null || (yo7Var = (yo7) znVar2.a.get(i5)) == null) {
                                ln9 ln9Var3 = dVar.F;
                                Object objB = ln9Var3.b(i5, ln9Var3.b);
                                objB.getClass();
                                yo7Var2 = (yo7) objB;
                            } else {
                                yo7Var2 = yo7Var;
                            }
                            dVar.J = yo7Var2;
                            break;
                        }
                        i5 = dVar.F.b[i3 + 2];
                    } else {
                        yo7Var2 = dVar.t;
                        dVar.J = yo7Var2;
                    }
                }
            } else {
                yo7Var2 = dVar.t;
                dVar.J = yo7Var2;
            }
        }
        dVar.K(201, iw6.c, 0, null);
        if (!dVar.O) {
            ln9 ln9Var4 = dVar.F;
            Object objG = ln9Var4.g(ln9Var4.g, 0);
            objG.getClass();
            yo7 yo7Var3 = (yo7) objG;
            ln9 ln9Var5 = dVar.F;
            Object objG2 = ln9Var5.g(ln9Var5.g, 1);
            objG2.getClass();
            yo7 yo7Var4 = (yo7) objG2;
            yo7 yo7VarG0 = lb0.g0(rb8VarArr, yo7Var2, yo7Var4);
            if (dVar.x() && !dVar.x && yo7Var4.equals(yo7VarG0)) {
                dVar.k = dVar.F.l() + dVar.k;
                z = false;
                yo7VarI = yo7Var3;
            } else {
                yo7Var2.getClass();
                xo7 xo7Var = new xo7(yo7Var2);
                xo7Var.g = yo7Var2;
                xo7Var.putAll(yo7VarG0);
                yo7VarI = xo7Var.i();
                dVar.K(204, obj3, 0, null);
                dVar.z();
                dVar.W(yo7VarI);
                dVar.z();
                dVar.W(yo7VarG0);
                dVar.p(false);
                if (dVar.x || !Intrinsics.b(yo7VarI, yo7Var3)) {
                    z = true;
                }
            }
            if (z && !dVar.O) {
                znVar = dVar.u;
                if (znVar == null) {
                    SparseArray sparseArray = new SparseArray(10);
                    znVar = new zn();
                    znVar.a = sparseArray;
                    dVar.u = znVar;
                }
                znVar.a.put(dVar.F.g, yo7VarI);
            }
            m10Var.s(dVar.v ? 1 : 0);
            dVar.v = z;
            dVar.J = yo7VarI;
            dVar.K(202, obj4, 0, yo7VarI);
            function2.invoke(dVar, Integer.valueOf((i2 >> 3) & 14));
            dVar.p(false);
            dVar.p(false);
            if (m10Var.r() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            dVar.v = z2;
            dVar.J = null;
            to8VarR = dVar.r();
            if (to8VarR != null) {
                to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.runtime.CompositionLocalKt$CompositionLocalProvider$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public final void invoke(@Nullable al1 al1Var2, int i9) {
                        rb8[] rb8VarArr2 = rb8VarArr;
                        e.a((rb8[]) Arrays.copyOf(rb8VarArr2, rb8VarArr2.length), function2, al1Var2, bh7.T(i2 | 1));
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj5, Object obj6) {
                        invoke((al1) obj5, ((Number) obj6).intValue());
                        return Unit.a;
                    }
                };
            }
        }
        yo7 yo7VarG1 = lb0.g0(rb8VarArr, yo7Var2, yo7.g);
        yo7Var2.getClass();
        xo7 xo7Var2 = new xo7(yo7Var2);
        xo7Var2.g = yo7Var2;
        xo7Var2.putAll(yo7VarG1);
        yo7VarI = xo7Var2.i();
        dVar.K(204, obj3, 0, null);
        dVar.z();
        dVar.W(yo7VarI);
        dVar.z();
        dVar.W(yo7VarG1);
        dVar.p(false);
        dVar.I = true;
        z = false;
        if (z) {
            znVar = dVar.u;
            if (znVar == null) {
                SparseArray sparseArray2 = new SparseArray(10);
                znVar = new zn();
                znVar.a = sparseArray2;
                dVar.u = znVar;
            }
            znVar.a.put(dVar.F.g, yo7VarI);
        }
        m10Var.s(dVar.v ? 1 : 0);
        dVar.v = z;
        dVar.J = yo7VarI;
        dVar.K(202, obj4, 0, yo7VarI);
        function2.invoke(dVar, Integer.valueOf((i2 >> 3) & 14));
        dVar.p(false);
        dVar.p(false);
        if (m10Var.r() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        dVar.v = z2;
        dVar.J = null;
        to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.runtime.CompositionLocalKt$CompositionLocalProvider$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public final void invoke(@Nullable al1 al1Var2, int i9) {
                    rb8[] rb8VarArr2 = rb8VarArr;
                    e.a((rb8[]) Arrays.copyOf(rb8VarArr2, rb8VarArr2.length), function2, al1Var2, bh7.T(i2 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj5, Object obj6) {
                    invoke((al1) obj5, ((Number) obj6).intValue());
                    return Unit.a;
                }
            };
        }
    }

    public static final zr6 b(cv9 cv9Var, al1 al1Var, int i2) {
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        Object value = cv9Var.getValue();
        d dVar = (d) al1Var;
        boolean zG = dVar.g(emptyCoroutineContext) | dVar.g(cv9Var);
        Object objF = dVar.F();
        ck6 ck6Var = zk1.a;
        if (zG || objF == ck6Var) {
            objF = new SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1(emptyCoroutineContext, cv9Var, null);
            dVar.V(objF);
        }
        Function2 function2 = (Function2) objF;
        Object objF2 = dVar.F();
        if (objF2 == ck6Var) {
            objF2 = f(value, ck6.e);
            dVar.V(objF2);
        }
        zr6 zr6Var = (zr6) objF2;
        boolean zG2 = dVar.g(function2);
        Object objF3 = dVar.F();
        if (zG2 || objF3 == ck6Var) {
            objF3 = new SnapshotStateKt__ProduceStateKt$produceState$3$1(function2, zr6Var, null);
            dVar.V(objF3);
        }
        hya.e(cv9Var, emptyCoroutineContext, (Function2) objF3, dVar);
        return zr6Var;
    }

    public static l43 c(Function0 function0) {
        return new l43(ck6.e, function0);
    }

    public static final es6 d() {
        rl7 rl7Var = hp9.b;
        es6 es6Var = (es6) rl7Var.Y();
        if (es6Var != null) {
            return es6Var;
        }
        es6 es6Var2 = new es6(new gl1[0]);
        rl7Var.f0(es6Var2);
        return es6Var2;
    }

    public static final androidx.compose.runtime.snapshots.d e() {
        androidx.compose.runtime.snapshots.d dVar = new androidx.compose.runtime.snapshots.d();
        rn9 rn9Var = rn9.b;
        ip9 ip9Var = new ip9(rn9Var);
        if (androidx.compose.runtime.snapshots.c.b.Y() != null) {
            ip9 ip9Var2 = new ip9(rn9Var);
            ip9Var2.a = 1;
            ip9Var.b = ip9Var2;
        }
        dVar.a = ip9Var;
        return dVar;
    }

    public static final ParcelableSnapshotMutableState f(Object obj, gp9 gp9Var) {
        Lazy lazy = a.a;
        return new ParcelableSnapshotMutableState(obj, gp9Var);
    }

    public static final zr6 g(Object obj, Object[] objArr, Function2 function2, al1 al1Var) {
        d dVar = (d) al1Var;
        Object objF = dVar.F();
        ck6 ck6Var = zk1.a;
        if (objF == ck6Var) {
            objF = f(obj, ck6.e);
            dVar.V(objF);
        }
        zr6 zr6Var = (zr6) objF;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        boolean zG = dVar.g(function2);
        Object objF2 = dVar.F();
        if (zG || objF2 == ck6Var) {
            objF2 = new SnapshotStateKt__ProduceStateKt$produceState$5$1(function2, zr6Var, null);
            dVar.V(objF2);
        }
        Function2 function3 = (Function2) objF2;
        CoroutineContext coroutineContextH = dVar.b.h();
        boolean zE = false;
        for (Object obj2 : Arrays.copyOf(objArrCopyOf, objArrCopyOf.length)) {
            zE |= dVar.e(obj2);
        }
        Object objF3 = dVar.F();
        if (!zE && objF3 != ck6Var) {
            return zr6Var;
        }
        dVar.V(new i(coroutineContextH, function3));
        return zr6Var;
    }

    public static final zr6 h(Object obj, al1 al1Var) {
        d dVar = (d) al1Var;
        Object objF = dVar.F();
        if (objF == zk1.a) {
            objF = f(obj, ck6.e);
            dVar.V(objF);
        }
        zr6 zr6Var = (zr6) objF;
        zr6Var.setValue(obj);
        return zr6Var;
    }

    public static final x39 i(Function0 function0) {
        return new x39(new SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1(function0, null));
    }
}
