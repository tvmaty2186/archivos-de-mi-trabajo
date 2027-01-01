package androidx.compose.ui.node;

import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.am6;
import defpackage.bm6;
import defpackage.bp5;
import defpackage.bs6;
import defpackage.cm6;
import defpackage.cp5;
import defpackage.d01;
import defpackage.dm6;
import defpackage.dp5;
import defpackage.e28;
import defpackage.em6;
import defpackage.es6;
import defpackage.f03;
import defpackage.fp5;
import defpackage.h28;
import defpackage.ia6;
import defpackage.ie7;
import defpackage.j2b;
import defpackage.j7b;
import defpackage.jl5;
import defpackage.jna;
import defpackage.ju1;
import defpackage.ka6;
import defpackage.kd4;
import defpackage.la6;
import defpackage.li7;
import defpackage.lj;
import defpackage.lj4;
import defpackage.lr0;
import defpackage.lu0;
import defpackage.mi7;
import defpackage.ml9;
import defpackage.ni7;
import defpackage.po1;
import defpackage.qb8;
import defpackage.qhc;
import defpackage.re7;
import defpackage.sa2;
import defpackage.ua9;
import defpackage.v54;
import defpackage.va9;
import defpackage.vq7;
import defpackage.vt3;
import defpackage.wo5;
import defpackage.x7c;
import defpackage.xe2;
import defpackage.xh7;
import defpackage.xk1;
import defpackage.ye2;
import defpackage.ye7;
import defpackage.yo5;
import defpackage.yy5;
import defpackage.zg0;
import defpackage.zl6;
import defpackage.zo5;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements ia6, ni7, xk1 {
    public static final zo5 R = new zo5();
    public static final Function0 S = new Function0<e>() { // from class: androidx.compose.ui.node.LayoutNode$Companion$Constructor$1
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final e invoke() {
            return new e(false);
        }
    };
    public static final yo5 T = new yo5();
    public static final qb8 U = qhc.I(new Function0() { // from class: androidx.compose.ui.node.LayoutNode$Companion$ModifierLocalNothing$1
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Void invoke() {
            throw new IllegalStateException("default value for sentinel shouldn't be read");
        }
    });
    public static final vt3 V = new vt3(3);
    public boolean A;
    public final d B;
    public final i C;
    public float D;
    public f E;
    public boolean F;
    public final em6 G;
    public em6 H;
    public bm6 I;
    public Function1 J;
    public Function1 K;
    public es6 L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public final v54 Q;
    public final boolean a;
    public int b;
    public es6 d;
    public boolean e;
    public e f;
    public mi7 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f145h;
    public boolean t;
    public int w;
    public LayoutNode$UsageByParent x;
    public LayoutNode$UsageByParent y;
    public LayoutNode$UsageByParent z;
    public final es6 c = new es6(new e[16]);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LayoutNode$LayoutState f146i = LayoutNode$LayoutState.Idle;
    public final es6 j = new es6(new g[16]);
    public final es6 k = new es6(new e[16]);
    public boolean l = true;
    public la6 m = R;
    public final yy5 n = new yy5(12);
    public xe2 o = new ye2(1.0f, 1.0f);
    public final cp5 p = new cp5(this);
    public LayoutDirection q = LayoutDirection.Ltr;
    public j7b r = T;
    public final dp5 s = new dp5(this);
    public int u = Integer.MAX_VALUE;
    public int v = Integer.MAX_VALUE;

    public e(boolean z) {
        this.a = z;
        LayoutNode$UsageByParent layoutNode$UsageByParent = LayoutNode$UsageByParent.NotUsed;
        this.x = layoutNode$UsageByParent;
        this.y = layoutNode$UsageByParent;
        this.z = layoutNode$UsageByParent;
        d dVar = new d(this);
        this.B = dVar;
        this.C = new i(this, dVar);
        this.F = true;
        em6 em6Var = new em6(this, V);
        this.G = em6Var;
        this.H = em6Var;
        this.I = zl6.a;
        this.Q = new v54(3);
    }

    public final void A(xe2 xe2Var) {
        xe2Var.getClass();
        if (Intrinsics.b(this.o, xe2Var)) {
            return;
        }
        this.o = xe2Var;
        y(false);
        e eVarJ = j();
        if (eVarJ != null) {
            eVarJ.n();
        }
        o();
    }

    public final void B(la6 la6Var) {
        la6Var.getClass();
        if (Intrinsics.b(this.m, la6Var)) {
            return;
        }
        this.m = la6Var;
        this.n.getClass();
        y(false);
    }

    public final void C(bm6 bm6Var) {
        d dVar;
        es6 es6Var;
        boolean z;
        e eVarJ;
        e eVarJ2;
        mi7 mi7Var;
        bm6Var.getClass();
        if (bm6Var.equals(this.I)) {
            return;
        }
        if (!Intrinsics.b(this.I, zl6.a) && this.a) {
            zg0.p("Modifiers are not supported on virtual LayoutNodes");
            return;
        }
        this.I = bm6Var;
        boolean zD = D();
        i iVar = this.C;
        f fVar = iVar.f;
        while (true) {
            dVar = this.B;
            boolean zB = Intrinsics.b(fVar, dVar);
            es6Var = this.j;
            if (zB) {
                break;
            }
            g gVar = (g) fVar;
            es6Var.b(gVar);
            fVar = gVar.B;
        }
        f fVarU = iVar.f;
        dVar.getClass();
        while (true) {
            if (Intrinsics.b(fVarU, null) || fVarU == null) {
                break;
            }
            fp5[] fp5VarArr = fVarU.s;
            for (fp5 fp5Var : fp5VarArr) {
                for (; fp5Var != null; fp5Var = fp5Var.c) {
                    if (fp5Var.d) {
                        fp5Var.b();
                    }
                }
            }
            int length = fp5VarArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                fp5VarArr[i2] = null;
            }
            fVarU = fVarU.U();
        }
        int i3 = es6Var.c;
        boolean z2 = true;
        if (i3 > 0) {
            Object[] objArr = es6Var.a;
            int i4 = 0;
            do {
                ((g) objArr[i4]).D = false;
                i4++;
            } while (i4 < i3);
        }
        bm6Var.a(Unit.a, new Function2<Unit, am6, Unit>() { // from class: androidx.compose.ui.node.LayoutNode$markReusedModifiers$2
            {
                super(2);
            }

            public final void invoke(@NotNull Unit unit, @NotNull am6 am6Var) {
                Object obj;
                unit.getClass();
                am6Var.getClass();
                es6 es6Var2 = this.this$0.j;
                int i5 = es6Var2.c;
                if (i5 <= 0) {
                    obj = null;
                    break;
                }
                int i6 = i5 - 1;
                Object[] objArr2 = es6Var2.a;
                while (true) {
                    obj = objArr2[i6];
                    g gVar2 = (g) obj;
                    if (gVar2.C == am6Var && !gVar2.D) {
                        break;
                    }
                    i6--;
                    if (i6 < 0) {
                        obj = null;
                        break;
                    }
                }
                g gVar3 = (g) obj;
                if (gVar3 == null) {
                    return;
                }
                gVar3.D = true;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Unit) obj, (am6) obj2);
                return Unit.a;
            }
        });
        f fVar2 = iVar.f;
        if (sa2.C(this) != null && q()) {
            mi7 mi7Var2 = this.g;
            mi7Var2.getClass();
            ((AndroidComposeView) mi7Var2).o();
        }
        final es6 es6Var2 = this.L;
        boolean zBooleanValue = ((Boolean) this.I.d(Boolean.FALSE, new Function2<am6, Boolean, Boolean>() { // from class: androidx.compose.ui.node.LayoutNode$hasNewPositioningCallback$1
            {
                super(2);
            }

            /* JADX WARN: Code duplicated, block: B:18:0x002f  */
            @NotNull
            public final Boolean invoke(@NotNull am6 am6Var, boolean z3) {
                boolean z4;
                am6Var.getClass();
                if (z3) {
                    z4 = true;
                } else {
                    z4 = false;
                    if (am6Var instanceof ie7) {
                        es6 es6Var3 = es6Var2;
                        Object obj = null;
                        if (es6Var3 != null) {
                            int i5 = es6Var3.c;
                            if (i5 > 0) {
                                Object[] objArr2 = es6Var3.a;
                                int i6 = 0;
                                do {
                                    Object obj2 = objArr2[i6];
                                    if (am6Var.equals(((Pair) obj2).getSecond())) {
                                        obj = obj2;
                                        break;
                                    }
                                    i6++;
                                } while (i6 < i5);
                            }
                            obj = (Pair) obj;
                        }
                        if (obj == null) {
                            z4 = true;
                        }
                    }
                }
                return Boolean.valueOf(z4);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke((am6) obj, ((Boolean) obj2).booleanValue());
            }
        })).booleanValue();
        es6 es6Var3 = this.L;
        if (es6Var3 != null) {
            es6Var3.e();
        }
        li7 li7Var = dVar.v;
        if (li7Var != null) {
            li7Var.invalidate();
        }
        f fVar3 = (f) this.I.d(dVar, new Function2<am6, f, f>() { // from class: androidx.compose.ui.node.LayoutNode$modifier$outerWrapper$1
            {
                super(2);
            }

            /* JADX WARN: Code duplicated, block: B:47:0x00a8  */
            @Override // kotlin.jvm.functions.Function2
            @NotNull
            public final f invoke(@NotNull am6 am6Var, @NotNull f fVar4) {
                g gVar2;
                int i5;
                am6Var.getClass();
                fVar4.getClass();
                fp5[] fp5VarArr2 = fVar4.s;
                if (am6Var instanceof f03) {
                    lu0.e(fp5VarArr2, new c(fVar4, (f03) am6Var), 0);
                }
                if (am6Var instanceof h28) {
                    lu0.e(fp5VarArr2, new e28(fVar4, (h28) am6Var), 1);
                }
                if (am6Var instanceof va9) {
                    lu0.e(fp5VarArr2, new ua9(fVar4, (va9) am6Var), 2);
                }
                if (am6Var instanceof lr0) {
                    lu0.e(fp5VarArr2, new ml9(fVar4, am6Var), 3);
                }
                if (am6Var instanceof ie7) {
                    e eVar = this.this$0;
                    es6 es6Var4 = eVar.L;
                    if (es6Var4 == null) {
                        es6Var4 = new es6(new Pair[16]);
                        eVar.L = es6Var4;
                    }
                    es6Var4.b(new Pair(fVar4, am6Var));
                }
                f fVar5 = fVar4;
                if (am6Var instanceof wo5) {
                    wo5 wo5Var = (wo5) am6Var;
                    es6 es6Var5 = this.this$0.j;
                    if (es6Var5.i()) {
                        gVar2 = null;
                    } else {
                        int i6 = es6Var5.c;
                        int i7 = -1;
                        if (i6 <= 0) {
                            i5 = -1;
                            break;
                        }
                        i5 = i6 - 1;
                        Object[] objArr2 = es6Var5.a;
                        while (true) {
                            g gVar3 = (g) objArr2[i5];
                            if (gVar3.D && gVar3.C == wo5Var) {
                                break;
                            }
                            i5--;
                            if (i5 < 0) {
                                i5 = -1;
                                break;
                            }
                        }
                        if (i5 < 0) {
                            int i8 = es6Var5.c;
                            if (i8 > 0) {
                                int i9 = i8 - 1;
                                Object[] objArr3 = es6Var5.a;
                                do {
                                    if (!((g) objArr3[i9]).D) {
                                        i7 = i9;
                                        break;
                                    }
                                    i9--;
                                } while (i9 >= 0);
                            }
                            i5 = i7;
                        }
                        if (i5 < 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = (g) es6Var5.m(i5);
                            gVar2.getClass();
                            gVar2.C = wo5Var;
                            gVar2.B = fVar4;
                        }
                    }
                    if (gVar2 == null) {
                        gVar2 = new g(fVar4.e);
                        gVar2.B = fVar4;
                        gVar2.C = wo5Var;
                    }
                    g gVar4 = gVar2;
                    li7 li7Var2 = gVar4.v;
                    if (li7Var2 != null) {
                        li7Var2.invalidate();
                    }
                    gVar4.B.f = gVar4;
                    fVar5 = gVar4;
                }
                fp5[] fp5VarArr3 = fVar5.s;
                if (am6Var instanceof re7) {
                    lu0.e(fp5VarArr3, new ml9(fVar5, am6Var), 4);
                }
                if (am6Var instanceof ye7) {
                    lu0.e(fp5VarArr3, new ml9(fVar5, am6Var), 5);
                }
                return fVar5;
            }
        });
        final es6 es6Var4 = new es6(new h[16]);
        em6 em6Var = this.G;
        em6 em6Var2 = em6Var;
        while (em6Var2 != null) {
            es6 es6Var5 = em6Var2.f;
            es6Var4.c(es6Var4.c, es6Var5);
            es6Var5.e();
            em6Var2 = em6Var2.c;
            z2 = z2;
        }
        boolean z3 = z2;
        em6 em6Var3 = (em6) bm6Var.a(em6Var, new Function2<em6, am6, em6>() { // from class: androidx.compose.ui.node.LayoutNode$setModifierLocals$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            @NotNull
            public final em6 invoke(@NotNull em6 em6Var4, @NotNull am6 am6Var) {
                int i5;
                h hVar;
                em6Var4.getClass();
                am6Var.getClass();
                if (am6Var instanceof cm6) {
                    e eVar = this.this$0;
                    cm6 cm6Var = (cm6) am6Var;
                    es6 es6Var6 = es6Var4;
                    zo5 zo5Var = e.R;
                    eVar.getClass();
                    int i6 = es6Var6.c;
                    if (i6 <= 0) {
                        i5 = -1;
                        break;
                    }
                    Object[] objArr2 = es6Var6.a;
                    i5 = 0;
                    while (((h) objArr2[i5]).b != cm6Var) {
                        i5++;
                        if (i5 >= i6) {
                            i5 = -1;
                            break;
                        }
                    }
                    if (i5 < 0) {
                        hVar = new h(em6Var4, cm6Var);
                    } else {
                        hVar = (h) es6Var6.m(i5);
                        hVar.getClass();
                        hVar.a = em6Var4;
                    }
                    em6Var4.f.b(hVar);
                }
                if (!(am6Var instanceof dm6)) {
                    return em6Var4;
                }
                e eVar2 = this.this$0;
                dm6 dm6Var = (dm6) am6Var;
                zo5 zo5Var2 = e.R;
                eVar2.getClass();
                em6 em6Var5 = em6Var4.c;
                while (em6Var5 != null && em6Var5.b != dm6Var) {
                    em6Var5 = em6Var5.c;
                }
                if (em6Var5 == null) {
                    em6Var5 = new em6(eVar2, dm6Var);
                } else {
                    em6 em6Var6 = em6Var5.d;
                    if (em6Var6 != null) {
                        em6Var6.c = em6Var5.c;
                    }
                    em6 em6Var7 = em6Var5.c;
                    if (em6Var7 != null) {
                        em6Var7.d = em6Var6;
                    }
                }
                em6Var5.c = em6Var4.c;
                em6 em6Var8 = em6Var4.c;
                if (em6Var8 != null) {
                    em6Var8.d = em6Var5;
                }
                em6Var4.c = em6Var5;
                em6Var5.d = em6Var4;
                return em6Var5;
            }
        });
        this.H = em6Var3;
        em6Var3.c = null;
        if (q()) {
            int i5 = es6Var4.c;
            if (i5 > 0) {
                Object[] objArr2 = es6Var4.a;
                int i6 = 0;
                while (true) {
                    h hVar = (h) objArr2[i6];
                    z = zD;
                    hVar.b.u(h.f);
                    hVar.d = false;
                    i6++;
                    if (i6 >= i5) {
                        break;
                    } else {
                        zD = z;
                    }
                }
            } else {
                z = zD;
            }
            for (em6 em6Var4 = em6Var3.c; em6Var4 != null; em6Var4 = em6Var4.c) {
                em6Var4.a();
            }
            while (em6Var != null) {
                em6Var.e = z3;
                mi7 mi7Var3 = em6Var.a.g;
                if (mi7Var3 != null) {
                    es6 es6Var6 = ((AndroidComposeView) mi7Var3).h0;
                    if (!es6Var6.f(em6Var)) {
                        es6Var6.b(em6Var);
                    }
                }
                es6 es6Var7 = em6Var.f;
                int i7 = es6Var7.c;
                if (i7 > 0) {
                    Object[] objArr3 = es6Var7.a;
                    int i8 = 0;
                    do {
                        h hVar2 = (h) objArr3[i8];
                        hVar2.d = true;
                        mi7 mi7Var4 = hVar2.a.a.g;
                        if (mi7Var4 != null) {
                            es6 es6Var8 = ((AndroidComposeView) mi7Var4).h0;
                            if (!es6Var8.f(hVar2)) {
                                es6Var8.b(hVar2);
                            }
                        }
                        i8++;
                    } while (i8 < i7);
                }
                em6Var = em6Var.c;
                z3 = true;
            }
        } else {
            z = zD;
        }
        e eVarJ3 = j();
        fVar3.f = eVarJ3 != null ? eVarJ3.B : null;
        iVar.f = fVar3;
        if (q()) {
            int i9 = es6Var.c;
            if (i9 > 0) {
                Object[] objArr4 = es6Var.a;
                int i10 = 0;
                do {
                    ((g) objArr4[i10]).I();
                    i10++;
                } while (i10 < i9);
            }
            for (f fVarU2 = iVar.f; !Intrinsics.b(fVarU2, null) && fVarU2 != null; fVarU2 = fVarU2.U()) {
                if (fVarU2.Z()) {
                    for (fp5 fp5Var2 : fVarU2.s) {
                        for (; fp5Var2 != null; fp5Var2 = fp5Var2.c) {
                            fp5Var2.a();
                        }
                    }
                } else {
                    fVarU2.x();
                }
            }
        }
        es6Var.e();
        for (f fVarU3 = iVar.f; !Intrinsics.b(fVarU3, null) && fVarU3 != null; fVarU3 = fVarU3.U()) {
            li7 li7Var2 = fVarU3.v;
            if (li7Var2 != null) {
                li7Var2.invalidate();
            }
        }
        if (!Intrinsics.b(fVar2, dVar) || !fVar3.equals(dVar)) {
            y(false);
        } else if (this.f146i == LayoutNode$LayoutState.Idle && !this.O && zBooleanValue) {
            y(false);
        } else if (lu0.I(dVar.s, 4) && (mi7Var = this.g) != null) {
            AndroidComposeView androidComposeView = (AndroidComposeView) mi7Var;
            ka6 ka6Var = androidComposeView.D;
            ka6Var.getClass();
            ka6Var.e.b(this);
            androidComposeView.q(null);
        }
        Object obj = iVar.l;
        Object objA = iVar.f.a();
        iVar.l = objA;
        if (!Intrinsics.b(obj, objA) && (eVarJ2 = j()) != null) {
            eVarJ2.y(false);
        }
        if ((z || D()) && (eVarJ = j()) != null) {
            eVarJ.n();
        }
    }

    public final boolean D() {
        this.B.getClass();
        for (f fVarU = this.C.f; !Intrinsics.b(fVarU, null) && fVarU != null; fVarU = fVarU.U()) {
            if (fVarU.v != null) {
                return false;
            }
            if (lu0.I(fVarU.s, 0)) {
                return true;
            }
        }
        return true;
    }

    @Override // defpackage.ia6
    public final Object a() {
        return this.C.l;
    }

    @Override // defpackage.ia6
    public final vq7 b(long j) {
        if (this.y == LayoutNode$UsageByParent.NotUsed) {
            d();
        }
        i iVar = this.C;
        iVar.b(j);
        return iVar;
    }

    public final void c(mi7 mi7Var) {
        mi7Var.getClass();
        if (this.g != null) {
            StringBuilder sb = new StringBuilder("Cannot attach ");
            sb.append(this);
            kd4.r(sb, " as it already is attached.  Tree: ", f(0));
            return;
        }
        e eVar = this.f;
        if (eVar != null && !Intrinsics.b(eVar.g, mi7Var)) {
            StringBuilder sb2 = new StringBuilder("Attaching to a different owner(");
            sb2.append(mi7Var);
            sb2.append(") than the parent's owner(");
            e eVarJ = j();
            sb2.append(eVarJ != null ? eVarJ.g : null);
            sb2.append("). This tree: ");
            sb2.append(f(0));
            sb2.append(" Parent tree: ");
            e eVar2 = this.f;
            sb2.append(eVar2 != null ? eVar2.f(0) : null);
            throw new IllegalStateException(sb2.toString().toString());
        }
        e eVarJ2 = j();
        if (eVarJ2 == null) {
            this.t = true;
        }
        this.g = mi7Var;
        this.f145h = (eVarJ2 != null ? eVarJ2.f145h : -1) + 1;
        if (sa2.C(this) != null) {
            ((AndroidComposeView) mi7Var).o();
        }
        es6 es6Var = this.c;
        int i2 = es6Var.c;
        if (i2 > 0) {
            Object[] objArr = es6Var.a;
            int i3 = 0;
            do {
                ((e) objArr[i3]).c(mi7Var);
                i3++;
            } while (i3 < i2);
        }
        y(false);
        if (eVarJ2 != null) {
            eVarJ2.y(false);
        }
        this.B.getClass();
        for (f fVarU = this.C.f; !Intrinsics.b(fVarU, null) && fVarU != null; fVarU = fVarU.U()) {
            fVarU.x();
        }
        for (em6 em6Var = this.G; em6Var != null; em6Var = em6Var.c) {
            em6Var.e = true;
            em6Var.c(em6Var.b.getKey(), false);
            es6 es6Var2 = em6Var.f;
            int i4 = es6Var2.c;
            if (i4 > 0) {
                Object[] objArr2 = es6Var2.a;
                int i5 = 0;
                do {
                    h hVar = (h) objArr2[i5];
                    hVar.d = true;
                    hVar.a();
                    i5++;
                } while (i5 < i4);
            }
        }
        Function1 function1 = this.J;
        if (function1 != null) {
            function1.invoke(mi7Var);
        }
    }

    public final void d() {
        this.z = this.y;
        this.y = LayoutNode$UsageByParent.NotUsed;
        es6 es6VarL = l();
        int i2 = es6VarL.c;
        if (i2 > 0) {
            Object[] objArr = es6VarL.a;
            int i3 = 0;
            do {
                e eVar = (e) objArr[i3];
                if (eVar.y != LayoutNode$UsageByParent.NotUsed) {
                    eVar.d();
                }
                i3++;
            } while (i3 < i2);
        }
    }

    public final void e() {
        this.z = this.y;
        this.y = LayoutNode$UsageByParent.NotUsed;
        es6 es6VarL = l();
        int i2 = es6VarL.c;
        if (i2 > 0) {
            Object[] objArr = es6VarL.a;
            int i3 = 0;
            do {
                e eVar = (e) objArr[i3];
                if (eVar.y == LayoutNode$UsageByParent.InLayoutBlock) {
                    eVar.e();
                }
                i3++;
            } while (i3 < i2);
        }
    }

    public final String f(int i2) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        es6 es6VarL = l();
        int i4 = es6VarL.c;
        if (i4 > 0) {
            Object[] objArr = es6VarL.a;
            int i5 = 0;
            do {
                sb.append(((e) objArr[i5]).f(i2 + 1));
                i5++;
            } while (i5 < i4);
        }
        String string = sb.toString();
        return i2 == 0 ? jl5.d(1, 0, string) : string;
    }

    public final void g() {
        mi7 mi7Var = this.g;
        if (mi7Var == null) {
            StringBuilder sb = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            e eVarJ = j();
            sb.append(eVarJ != null ? eVarJ.f(0) : null);
            throw new IllegalStateException(sb.toString().toString());
        }
        e eVarJ2 = j();
        if (eVarJ2 != null) {
            eVarJ2.n();
            eVarJ2.y(false);
        }
        dp5 dp5Var = this.s;
        dp5Var.b = true;
        dp5Var.c = false;
        dp5Var.d = false;
        dp5Var.e = false;
        dp5Var.f = null;
        Function1 function1 = this.K;
        if (function1 != null) {
            function1.invoke(mi7Var);
        }
        for (em6 em6Var = this.G; em6Var != null; em6Var = em6Var.c) {
            em6Var.a();
        }
        this.B.getClass();
        for (f fVarU = this.C.f; !Intrinsics.b(fVarU, null) && fVarU != null; fVarU = fVarU.U()) {
            fVarU.I();
        }
        if (sa2.C(this) != null) {
            ((AndroidComposeView) mi7Var).o();
        }
        AndroidComposeView androidComposeView = (AndroidComposeView) mi7Var;
        ka6 ka6Var = androidComposeView.D;
        ka6Var.getClass();
        ka6Var.b.b(this);
        androidComposeView.u = true;
        this.g = null;
        this.f145h = 0;
        es6 es6Var = this.c;
        int i2 = es6Var.c;
        if (i2 > 0) {
            Object[] objArr = es6Var.a;
            int i3 = 0;
            do {
                ((e) objArr[i3]).g();
                i3++;
            } while (i3 < i2);
        }
        this.u = Integer.MAX_VALUE;
        this.v = Integer.MAX_VALUE;
        this.t = false;
    }

    public final void h(d01 d01Var) {
        d01Var.getClass();
        this.C.f.K(d01Var);
    }

    public final bs6 i() {
        es6 es6VarL = l();
        bs6 bs6Var = es6VarL.b;
        if (bs6Var != null) {
            return bs6Var;
        }
        bs6 bs6Var2 = new bs6(es6VarL);
        es6VarL.b = bs6Var2;
        return bs6Var2;
    }

    @Override // defpackage.ni7
    public final boolean isValid() {
        return q();
    }

    public final e j() {
        e eVar = this.f;
        return (eVar == null || !eVar.a) ? eVar : eVar.j();
    }

    public final es6 k() {
        boolean z = this.l;
        es6 es6Var = this.k;
        if (z) {
            es6Var.e();
            es6Var.c(es6Var.c, l());
            Object[] objArr = es6Var.a;
            int i2 = es6Var.c;
            v54 v54Var = this.Q;
            v54Var.getClass();
            Arrays.sort(objArr, 0, i2, v54Var);
            this.l = false;
        }
        return es6Var;
    }

    public final es6 l() {
        int i2 = this.b;
        es6 es6Var = this.c;
        if (i2 == 0) {
            return es6Var;
        }
        if (this.e) {
            int i3 = 0;
            this.e = false;
            es6 es6Var2 = this.d;
            if (es6Var2 == null) {
                es6Var2 = new es6(new e[16]);
                this.d = es6Var2;
            }
            es6Var2.e();
            int i4 = es6Var.c;
            if (i4 > 0) {
                Object[] objArr = es6Var.a;
                do {
                    e eVar = (e) objArr[i3];
                    if (eVar.a) {
                        es6Var2.c(es6Var2.c, eVar.l());
                    } else {
                        es6Var2.b(eVar);
                    }
                    i3++;
                } while (i3 < i4);
            }
        }
        es6 es6Var3 = this.d;
        es6Var3.getClass();
        return es6Var3;
    }

    public final void m(long j, lj4 lj4Var, boolean z, boolean z2) {
        lj4Var.getClass();
        i iVar = this.C;
        iVar.f.W(f.z, iVar.f.N(j), lj4Var, z, z2);
    }

    public final void n() {
        if (this.F) {
            f fVar = this.C.f.f;
            this.E = null;
            f fVar2 = this.B;
            while (!Intrinsics.b(fVar2, fVar)) {
                if ((fVar2 != null ? fVar2.v : null) != null) {
                    this.E = fVar2;
                    break;
                }
                fVar2 = fVar2 != null ? fVar2.f : null;
            }
        }
        f fVar3 = this.E;
        if (fVar3 != null && fVar3.v == null) {
            zg0.p("Required value was null.");
            return;
        }
        if (fVar3 != null) {
            fVar3.Y();
            return;
        }
        e eVarJ = j();
        if (eVarJ != null) {
            eVarJ.n();
        }
    }

    public final void o() {
        d dVar;
        f fVar = this.C.f;
        while (true) {
            dVar = this.B;
            if (Intrinsics.b(fVar, dVar)) {
                break;
            }
            g gVar = (g) fVar;
            li7 li7Var = gVar.v;
            if (li7Var != null) {
                li7Var.invalidate();
            }
            fVar = gVar.B;
        }
        li7 li7Var2 = dVar.v;
        if (li7Var2 != null) {
            li7Var2.invalidate();
        }
    }

    public final void p() {
        e eVarJ;
        if (this.b > 0) {
            this.e = true;
        }
        if (!this.a || (eVarJ = j()) == null) {
            return;
        }
        eVarJ.e = true;
    }

    public final boolean q() {
        return this.g != null;
    }

    public final void r() {
        es6 es6VarL;
        int i2;
        boolean zU;
        dp5 dp5Var = this.s;
        dp5Var.c();
        if (this.P && (i2 = (es6VarL = l()).c) > 0) {
            Object[] objArr = es6VarL.a;
            int i3 = 0;
            do {
                e eVar = (e) objArr[i3];
                boolean z = eVar.O;
                i iVar = eVar.C;
                if (z && eVar.x == LayoutNode$UsageByParent.InMeasureBlock) {
                    po1 po1Var = iVar.g ? new po1(iVar.d) : null;
                    if (po1Var != null) {
                        if (eVar.y == LayoutNode$UsageByParent.NotUsed) {
                            eVar.d();
                        }
                        zU = iVar.u(po1Var.a);
                    } else {
                        zU = false;
                    }
                    if (zU) {
                        y(false);
                    }
                }
                i3++;
            } while (i3 < i2);
        }
        if (this.P) {
            this.P = false;
            this.f146i = LayoutNode$LayoutState.LayingOut;
            j snapshotObserver = ju1.X(this).getSnapshotObserver();
            Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNode$layoutChildren$1
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m83invoke() {
                    e eVar2 = this.this$0;
                    eVar2.w = 0;
                    es6 es6VarL2 = eVar2.l();
                    int i4 = es6VarL2.c;
                    if (i4 > 0) {
                        Object[] objArr2 = es6VarL2.a;
                        int i5 = 0;
                        do {
                            e eVar3 = (e) objArr2[i5];
                            eVar3.v = eVar3.u;
                            eVar3.u = Integer.MAX_VALUE;
                            eVar3.s.getClass();
                            if (eVar3.x == LayoutNode$UsageByParent.InLayoutBlock) {
                                LayoutNode$UsageByParent layoutNode$UsageByParent = LayoutNode$UsageByParent.NotUsed;
                                layoutNode$UsageByParent.getClass();
                                eVar3.x = layoutNode$UsageByParent;
                            }
                            i5++;
                        } while (i5 < i4);
                    }
                    this.this$0.B.P().b();
                    es6 es6VarL3 = this.this$0.l();
                    e eVar4 = this.this$0;
                    int i6 = es6VarL3.c;
                    if (i6 > 0) {
                        Object[] objArr3 = es6VarL3.a;
                        int i7 = 0;
                        do {
                            e eVar5 = (e) objArr3[i7];
                            if (eVar5.v != eVar5.u) {
                                eVar4.w();
                                eVar4.n();
                                if (eVar5.u == Integer.MAX_VALUE) {
                                    eVar5.t();
                                }
                            }
                            dp5 dp5Var2 = eVar5.s;
                            dp5Var2.getClass();
                            dp5Var2.c = false;
                            i7++;
                        } while (i7 < i6);
                    }
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m83invoke();
                    return Unit.a;
                }
            };
            snapshotObserver.getClass();
            snapshotObserver.b(this, snapshotObserver.c, function0);
            this.f146i = LayoutNode$LayoutState.Idle;
        }
        if (dp5Var.b) {
            dp5Var.c();
            if (dp5Var.f != null) {
                HashMap map = dp5Var.g;
                map.clear();
                e eVar2 = dp5Var.a;
                es6 es6VarL2 = eVar2.l();
                d dVar = eVar2.B;
                int i4 = es6VarL2.c;
                if (i4 > 0) {
                    Object[] objArr2 = es6VarL2.a;
                    int i5 = 0;
                    do {
                        e eVar3 = (e) objArr2[i5];
                        boolean z2 = eVar3.t;
                        d dVar2 = eVar3.B;
                        dp5 dp5Var2 = eVar3.s;
                        if (z2) {
                            if (dp5Var2.b) {
                                eVar3.r();
                            }
                            for (Map.Entry entry : dp5Var2.g.entrySet()) {
                                dp5.b(dp5Var, (lj) entry.getKey(), ((Number) entry.getValue()).intValue(), dVar2);
                            }
                            f fVar = dVar2.f;
                            fVar.getClass();
                            while (!fVar.equals(dVar)) {
                                for (lj ljVar : ((Map) fVar.P().e).keySet()) {
                                    dp5.b(dp5Var, ljVar, fVar.O(ljVar), fVar);
                                }
                                fVar = fVar.f;
                                fVar.getClass();
                            }
                        }
                        i5++;
                    } while (i5 < i4);
                }
                map.putAll((Map) dVar.P().e);
                dp5Var.b = false;
            }
        }
    }

    public final void s() {
        this.t = true;
        this.B.getClass();
        for (f fVarU = this.C.f; !Intrinsics.b(fVarU, null) && fVarU != null; fVarU = fVarU.U()) {
            if (fVarU.u) {
                fVarU.Y();
            }
        }
        es6 es6VarL = l();
        int i2 = es6VarL.c;
        if (i2 > 0) {
            Object[] objArr = es6VarL.a;
            int i3 = 0;
            do {
                e eVar = (e) objArr[i3];
                if (eVar.u != Integer.MAX_VALUE) {
                    eVar.s();
                    if (bp5.$EnumSwitchMapping$0[eVar.f146i.ordinal()] != 1) {
                        x7c.j(eVar.f146i, "Unexpected state ");
                        return;
                    } else if (eVar.O) {
                        eVar.y(true);
                    } else if (eVar.P) {
                        eVar.x(true);
                    }
                }
                i3++;
            } while (i3 < i2);
        }
    }

    public final void t() {
        if (this.t) {
            int i2 = 0;
            this.t = false;
            es6 es6VarL = l();
            int i3 = es6VarL.c;
            if (i3 > 0) {
                Object[] objArr = es6VarL.a;
                do {
                    ((e) objArr[i2]).t();
                    i2++;
                } while (i2 < i3);
            }
        }
    }

    public final String toString() {
        return jna.d0(this) + " children: " + i().a.c + " measurePolicy: " + this.m;
    }

    public final void u() {
        dp5 dp5Var = this.s;
        if (dp5Var.b) {
            return;
        }
        dp5Var.b = true;
        e eVarJ = j();
        if (eVarJ == null) {
            return;
        }
        if (dp5Var.c) {
            eVarJ.x(false);
        }
        if (dp5Var.d) {
            y(false);
        }
        if (dp5Var.e) {
            eVarJ.x(false);
        }
        eVarJ.u();
    }

    public final void v(e eVar) {
        if (this.g != null) {
            eVar.g();
        }
        eVar.f = null;
        eVar.C.f.f = null;
        if (eVar.a) {
            this.b--;
            es6 es6Var = eVar.c;
            int i2 = es6Var.c;
            if (i2 > 0) {
                Object[] objArr = es6Var.a;
                int i3 = 0;
                do {
                    ((e) objArr[i3]).C.f.f = null;
                    i3++;
                } while (i3 < i2);
            }
        }
        p();
        w();
    }

    public final void w() {
        if (!this.a) {
            this.l = true;
            return;
        }
        e eVarJ = j();
        if (eVarJ != null) {
            eVarJ.w();
        }
    }

    public final void x(boolean z) {
        mi7 mi7Var;
        if (this.a || (mi7Var = this.g) == null) {
            return;
        }
        AndroidComposeView androidComposeView = (AndroidComposeView) mi7Var;
        if (androidComposeView.D.e(this, z)) {
            androidComposeView.q(null);
        }
    }

    public final void y(boolean z) {
        mi7 mi7Var;
        e eVarJ;
        if (this.a || (mi7Var = this.g) == null) {
            return;
        }
        AndroidComposeView androidComposeView = (AndroidComposeView) mi7Var;
        if (androidComposeView.D.f(this, z)) {
            androidComposeView.q(this);
        }
        e eVar = this.C.e;
        e eVarJ2 = eVar.j();
        LayoutNode$UsageByParent layoutNode$UsageByParent = eVar.y;
        if (eVarJ2 == null || layoutNode$UsageByParent == LayoutNode$UsageByParent.NotUsed) {
            return;
        }
        while (eVarJ2.y == layoutNode$UsageByParent && (eVarJ = eVarJ2.j()) != null) {
            eVarJ2 = eVarJ;
        }
        int i2 = xh7.$EnumSwitchMapping$1[layoutNode$UsageByParent.ordinal()];
        if (i2 == 1) {
            eVarJ2.y(z);
        } else if (i2 == 2) {
            eVarJ2.x(z);
        } else {
            j2b.h("Intrinsics isn't used by the parent");
        }
    }

    public final void z() {
        es6 es6VarL = l();
        int i2 = es6VarL.c;
        if (i2 > 0) {
            Object[] objArr = es6VarL.a;
            int i3 = 0;
            do {
                e eVar = (e) objArr[i3];
                LayoutNode$UsageByParent layoutNode$UsageByParent = eVar.z;
                eVar.y = layoutNode$UsageByParent;
                if (layoutNode$UsageByParent != LayoutNode$UsageByParent.NotUsed) {
                    eVar.z();
                }
                i3++;
            } while (i3 < i2);
        }
    }
}
