package androidx.compose.ui.node;

import android.content.Context;
import android.view.View;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.DrawChildContainer;
import androidx.compose.ui.platform.ViewLayer;
import androidx.compose.ui.platform.ViewLayerContainer;
import androidx.compose.ui.platform.k;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.b17;
import defpackage.bp8;
import defpackage.bxb;
import defpackage.c05;
import defpackage.d01;
import defpackage.e28;
import defpackage.ee6;
import defpackage.es6;
import defpackage.fp5;
import defpackage.gp5;
import defpackage.hy8;
import defpackage.ia6;
import defpackage.ib9;
import defpackage.j05;
import defpackage.j2b;
import defpackage.ju1;
import defpackage.li7;
import defpackage.lj;
import defpackage.lj4;
import defpackage.lr0;
import defpackage.lu0;
import defpackage.ma6;
import defpackage.mf9;
import defpackage.mi7;
import defpackage.ml9;
import defpackage.mm9;
import defpackage.ni7;
import defpackage.no5;
import defpackage.qb4;
import defpackage.qh1;
import defpackage.rr6;
import defpackage.sa2;
import defpackage.sia;
import defpackage.vc7;
import defpackage.vq7;
import defpackage.w34;
import defpackage.wo9;
import defpackage.xe2;
import defpackage.y73;
import defpackage.ye2;
import defpackage.ye7;
import defpackage.zg0;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f extends vq7 implements ia6, no5, ni7, Function1 {
    public static final mf9 A;
    public static final Function1 w = new Function1<f, Unit>() { // from class: androidx.compose.ui.node.LayoutNodeWrapper$Companion$onCommitAffectingLayerParams$1
        public final void invoke(@NotNull f fVar) {
            fVar.getClass();
            if (fVar.isValid()) {
                fVar.m0();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((f) obj);
            return Unit.a;
        }
    };
    public static final Function1 x = new Function1<f, Unit>() { // from class: androidx.compose.ui.node.LayoutNodeWrapper$Companion$onCommitAffectingLayer$1
        public final void invoke(@NotNull f fVar) {
            fVar.getClass();
            li7 li7Var = fVar.v;
            if (li7Var != null) {
                li7Var.invalidate();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((f) obj);
            return Unit.a;
        }
    };
    public static final hy8 y;
    public static final ib9 z;
    public final e e;
    public f f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Function1 f147h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public xe2 f148i;
    public LayoutDirection j;
    public float k;
    public boolean l;
    public y73 m;
    public LinkedHashMap n;
    public long o;
    public float p;
    public boolean q;
    public rr6 r;
    public final fp5[] s;
    public final Function0 t;
    public boolean u;
    public li7 v;

    static {
        hy8 hy8Var = new hy8();
        hy8Var.a = 1.0f;
        hy8Var.b = 1.0f;
        hy8Var.c = 1.0f;
        long j = qb4.a;
        hy8Var.e = j;
        hy8Var.f = j;
        hy8Var.g = 8.0f;
        hy8Var.f2972h = sia.b;
        hy8Var.f2973i = sa2.f4106h;
        hy8Var.k = new ye2(1.0f, 1.0f);
        y = hy8Var;
        int i2 = 12;
        z = new ib9(i2);
        A = new mf9(i2);
    }

    public f(e eVar) {
        eVar.getClass();
        this.e = eVar;
        this.f148i = eVar.o;
        this.j = eVar.q;
        this.k = 0.8f;
        int i2 = c05.c;
        this.o = c05.b;
        this.s = new fp5[6];
        this.t = new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNodeWrapper$invalidateParentLayer$1
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m87invoke() {
                f fVar = this.this$0.f;
                if (fVar != null) {
                    fVar.Y();
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m87invoke();
                return Unit.a;
            }
        };
    }

    public abstract int E(lj ljVar);

    public final long H(long j) {
        return bxb.b(Math.max(0.0f, (mm9.d(j) - g()) / 2.0f), Math.max(0.0f, (mm9.b(j) - ((int) (this.c & 4294967295L))) / 2.0f));
    }

    public final void I() {
        for (fp5 fp5Var : this.s) {
            for (; fp5Var != null; fp5Var = fp5Var.c) {
                fp5Var.b();
            }
        }
        this.l = false;
        e0(this.f147h);
        e eVarJ = this.e.j();
        if (eVarJ != null) {
            eVarJ.n();
        }
    }

    public final float J(long j, long j2) {
        if (g() >= mm9.d(j2) && ((int) (this.c & 4294967295L)) >= mm9.b(j2)) {
            return Float.POSITIVE_INFINITY;
        }
        long jH = H(j2);
        float fD = mm9.d(jH);
        float fB = mm9.b(jH);
        float fB2 = vc7.b(j);
        float fMax = Math.max(0.0f, fB2 < 0.0f ? -fB2 : fB2 - g());
        float fC = vc7.c(j);
        long jC = lu0.c(fMax, Math.max(0.0f, fC < 0.0f ? -fC : fC - ((int) (4294967295L & this.c))));
        if ((fD > 0.0f || fB > 0.0f) && vc7.b(jC) <= fD && vc7.c(jC) <= fB) {
            return (vc7.c(jC) * vc7.c(jC)) + (vc7.b(jC) * vc7.b(jC));
        }
        return Float.POSITIVE_INFINITY;
    }

    public final void K(d01 d01Var) {
        d01Var.getClass();
        li7 li7Var = this.v;
        if (li7Var != null) {
            li7Var.b(d01Var);
            return;
        }
        long j = this.o;
        int i2 = c05.c;
        float f = (int) (j >> 32);
        float f2 = (int) (j & 4294967295L);
        d01Var.c(f, f2);
        c cVar = (c) this.s[0];
        if (cVar == null) {
            g0(d01Var);
        } else {
            cVar.c(d01Var);
        }
        d01Var.c(-f, -f2);
    }

    public final void L(d01 d01Var, b17 b17Var) {
        d01Var.getClass();
        b17Var.getClass();
        long j = this.c;
        d01Var.q(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, b17Var);
    }

    public final f M(f fVar) {
        fVar.getClass();
        e eVar = fVar.e;
        e eVar2 = this.e;
        if (eVar == eVar2) {
            f fVar2 = eVar2.C.f;
            f fVar3 = this;
            while (fVar3 != fVar2 && fVar3 != fVar) {
                fVar3 = fVar3.f;
                fVar3.getClass();
            }
            return fVar3 == fVar ? fVar : this;
        }
        e eVarJ = eVar;
        while (eVarJ.f145h > eVar2.f145h) {
            eVarJ = eVarJ.j();
            eVarJ.getClass();
        }
        e eVarJ2 = eVar2;
        while (eVarJ2.f145h > eVarJ.f145h) {
            eVarJ2 = eVarJ2.j();
            eVarJ2.getClass();
        }
        while (eVarJ != eVarJ2) {
            eVarJ = eVarJ.j();
            eVarJ2 = eVarJ2.j();
            if (eVarJ == null || eVarJ2 == null) {
                zg0.p("layouts are not part of the same hierarchy");
                return null;
            }
        }
        if (eVarJ2 != eVar2) {
            if (eVarJ != eVar) {
                return eVarJ.B;
            }
        }
    }

    public final long N(long j) {
        long j2 = this.o;
        float fB = vc7.b(j);
        int i2 = c05.c;
        long jC = lu0.c(fB - ((int) (j2 >> 32)), vc7.c(j) - ((int) (j2 & 4294967295L)));
        li7 li7Var = this.v;
        return li7Var != null ? li7Var.e(jC, true) : jC;
    }

    public final int O(lj ljVar) {
        int iE;
        ljVar.getClass();
        if (this.m == null || (iE = E(ljVar)) == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        long jD = d();
        int i2 = c05.c;
        return iE + ((int) (jD & 4294967295L));
    }

    public final y73 P() {
        y73 y73Var = this.m;
        if (y73Var != null) {
            return y73Var;
        }
        j2b.h("Asking for measurement result of unmeasured layout modifier");
        return null;
    }

    public abstract ma6 Q();

    public final long R() {
        return this.f148i.t(this.e.r.a());
    }

    public final Object S(ml9 ml9Var) {
        if (ml9Var == null) {
            f fVarU = U();
            if (fVarU != null) {
                return fVarU.a();
            }
            return null;
        }
        lr0 lr0Var = (lr0) ml9Var.b;
        ma6 ma6VarQ = Q();
        S((ml9) ml9Var.c);
        lr0Var.getClass();
        ma6VarQ.getClass();
        return lr0Var;
    }

    public final f T() {
        if (Z()) {
            return this.e.C.f.f;
        }
        j2b.h("LayoutCoordinate operations are only valid when isAttached is true");
        return null;
    }

    public f U() {
        return null;
    }

    public final void V(final fp5 fp5Var, final gp5 gp5Var, final long j, final lj4 lj4Var, final boolean z2, final boolean z3, final float f) {
        if (fp5Var == null) {
            X(gp5Var, j, lj4Var, z2, z3);
        } else {
            lj4Var.c(gp5Var.l(fp5Var), f, z3, new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNodeWrapper$hitNear$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m86invoke() {
                    f fVar = this.this$0;
                    fp5 fp5Var2 = fp5Var.c;
                    gp5 gp5Var2 = gp5Var;
                    long j2 = j;
                    lj4 lj4Var2 = lj4Var;
                    boolean z4 = z2;
                    boolean z5 = z3;
                    float f2 = f;
                    Function1 function1 = f.w;
                    fVar.V(fp5Var2, gp5Var2, j2, lj4Var2, z4, z5, f2);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m86invoke();
                    return Unit.a;
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e0, code lost:
    
        if (defpackage.e94.m(r17.b(), defpackage.d12.a(r8, r19)) > 0) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void W(defpackage.gp5 r14, long r15, defpackage.lj4 r17, boolean r18, boolean r19) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.f.W(gp5, long, lj4, boolean, boolean):void");
    }

    public void X(gp5 gp5Var, long j, lj4 lj4Var, boolean z2, boolean z3) {
        gp5Var.getClass();
        lj4Var.getClass();
        f fVarU = U();
        if (fVarU != null) {
            fVarU.W(gp5Var, fVarU.N(j), lj4Var, z2, z3);
        }
    }

    public final void Y() {
        li7 li7Var = this.v;
        if (li7Var != null) {
            li7Var.invalidate();
            return;
        }
        f fVar = this.f;
        if (fVar != null) {
            fVar.Y();
        }
    }

    public final boolean Z() {
        if (!this.l || this.e.q()) {
            return this.l;
        }
        zg0.p("Failed requirement.");
        return false;
    }

    @Override // defpackage.ia6
    public final Object a() {
        return S((ml9) this.s[3]);
    }

    public final boolean a0() {
        if (this.v != null && this.k <= 0.0f) {
            return true;
        }
        f fVar = this.f;
        if (fVar != null) {
            return fVar.a0();
        }
        return false;
    }

    public final bp8 b0(no5 no5Var, boolean z2) {
        no5Var.getClass();
        if (!Z()) {
            j2b.h("LayoutCoordinate operations are only valid when isAttached is true");
            return null;
        }
        f fVar = (f) no5Var;
        if (!fVar.Z()) {
            qh1.f("LayoutCoordinates ", fVar, " is not attached!");
            return null;
        }
        f fVarM = M(fVar);
        rr6 rr6Var = this.r;
        if (rr6Var == null) {
            rr6Var = new rr6();
            rr6Var.b = 0.0f;
            rr6Var.c = 0.0f;
            rr6Var.d = 0.0f;
            rr6Var.e = 0.0f;
            this.r = rr6Var;
        }
        rr6Var.b = 0.0f;
        rr6Var.c = 0.0f;
        long j = fVar.c;
        rr6Var.d = (int) (j >> 32);
        rr6Var.e = (int) (j & 4294967295L);
        while (fVar != fVarM) {
            fVar.h0(rr6Var, z2, false);
            if (rr6Var.b()) {
                return bp8.e;
            }
            fVar = fVar.f;
            fVar.getClass();
        }
        u(fVarM, rr6Var, z2);
        return new bp8(rr6Var.b, rr6Var.c, rr6Var.d, rr6Var.e);
    }

    public final long c0(no5 no5Var, long j) {
        no5Var.getClass();
        f fVar = (f) no5Var;
        f fVarM = M(fVar);
        while (fVar != fVarM) {
            j = fVar.l0(j);
            fVar = fVar.f;
            fVar.getClass();
        }
        return w(fVarM, j);
    }

    public final long d0(long j) {
        if (!Z()) {
            j2b.h("LayoutCoordinate operations are only valid when isAttached is true");
            return 0L;
        }
        while (this != null) {
            j = this.l0(j);
            this = this.f;
        }
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x008c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0090  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ad  */
    public final void e0(Function1 function1) {
        mi7 mi7Var;
        Reference referencePoll;
        DrawChildContainer viewLayerContainer;
        Function1 function2 = this.f147h;
        e eVar = this.e;
        boolean z2 = (function2 == function1 && Intrinsics.b(this.f148i, eVar.o) && this.j == eVar.q) ? false : true;
        this.f147h = function1;
        this.f148i = eVar.o;
        this.j = eVar.q;
        boolean Z = Z();
        Object obj = null;
        Function0 function0 = this.t;
        if (!Z || function1 == null) {
            li7 li7Var = this.v;
            if (li7Var != null) {
                li7Var.destroy();
                eVar.F = true;
                function0.invoke();
                if (Z() && (mi7Var = eVar.g) != null) {
                    ((AndroidComposeView) mi7Var).n(eVar);
                }
            }
            this.v = null;
            this.u = false;
            return;
        }
        if (this.v != null) {
            if (z2) {
                m0();
                return;
            }
            return;
        }
        AndroidComposeView androidComposeView = (AndroidComposeView) ju1.X(eVar);
        function0.getClass();
        ee6 ee6Var = androidComposeView.g0;
        es6 es6Var = (es6) ee6Var.b;
        do {
            referencePoll = ((ReferenceQueue) ee6Var.c).poll();
            if (referencePoll != null) {
                ((es6) ee6Var.b).k(referencePoll);
            }
        } while (referencePoll != null);
        while (es6Var.j()) {
            Object obj2 = ((Reference) es6Var.m(es6Var.c - 1)).get();
            if (obj2 != null) {
                obj = obj2;
                break;
            }
        }
        li7 viewLayer = (li7) obj;
        if (viewLayer != null) {
            viewLayer.c(this, function0);
        } else if (androidComposeView.isHardwareAccelerated() && androidComposeView.M) {
            try {
                viewLayer = new k(androidComposeView, this, function0);
            } catch (Throwable unused) {
                androidComposeView.M = false;
                if (androidComposeView.A == null) {
                    if (!ViewLayer.q) {
                        sa2.W(new View(androidComposeView.getContext()));
                    }
                    if (ViewLayer.r) {
                        Context context = androidComposeView.getContext();
                        context.getClass();
                        viewLayerContainer = new DrawChildContainer(context);
                    } else {
                        Context context2 = androidComposeView.getContext();
                        context2.getClass();
                        viewLayerContainer = new ViewLayerContainer(context2);
                    }
                    androidComposeView.A = viewLayerContainer;
                    androidComposeView.addView(viewLayerContainer);
                }
                DrawChildContainer drawChildContainer = androidComposeView.A;
                drawChildContainer.getClass();
                viewLayer = new ViewLayer(androidComposeView, drawChildContainer, this, function0);
            }
        } else {
            if (androidComposeView.A == null) {
                if (!ViewLayer.q) {
                    sa2.W(new View(androidComposeView.getContext()));
                }
                if (ViewLayer.r) {
                    Context context3 = androidComposeView.getContext();
                    context3.getClass();
                    viewLayerContainer = new DrawChildContainer(context3);
                } else {
                    Context context4 = androidComposeView.getContext();
                    context4.getClass();
                    viewLayerContainer = new ViewLayerContainer(context4);
                }
                androidComposeView.A = viewLayerContainer;
                androidComposeView.addView(viewLayerContainer);
            }
            DrawChildContainer drawChildContainer2 = androidComposeView.A;
            drawChildContainer2.getClass();
            viewLayer = new ViewLayer(androidComposeView, drawChildContainer2, this, function0);
        }
        viewLayer.f(this.c);
        viewLayer.h(this.o);
        this.v = viewLayer;
        m0();
        eVar.F = true;
        function0.invoke();
    }

    public final void f0() {
        fp5[] fp5VarArr = this.s;
        if (lu0.I(fp5VarArr, 5)) {
            wo9 wo9VarH = androidx.compose.runtime.snapshots.c.h((wo9) androidx.compose.runtime.snapshots.c.b.Y(), null, false);
            try {
                wo9 wo9VarJ = wo9VarH.j();
                try {
                    for (fp5 fp5Var = fp5VarArr[5]; fp5Var != null; fp5Var = fp5Var.c) {
                        ye7 ye7Var = (ye7) ((ml9) fp5Var).b;
                        long j = this.c;
                        if (!j05.a(ye7Var.d, j)) {
                            ye7Var.c.invoke(new j05(j));
                            ye7Var.d = j;
                        }
                    }
                    Unit unit = Unit.a;
                    wo9.p(wo9VarJ);
                    wo9VarH.c();
                } catch (Throwable th) {
                    wo9.p(wo9VarJ);
                    throw th;
                }
            } catch (Throwable th2) {
                wo9VarH.c();
                throw th2;
            }
        }
    }

    public abstract void g0(d01 d01Var);

    public final void h0(rr6 rr6Var, boolean z2, boolean z3) {
        li7 li7Var = this.v;
        if (li7Var != null) {
            if (this.g) {
                if (z3) {
                    long jR = R();
                    float fD = mm9.d(jR) / 2.0f;
                    float fB = mm9.b(jR) / 2.0f;
                    long j = this.c;
                    rr6Var.a(-fD, -fB, ((int) (j >> 32)) + fD, ((int) (j & 4294967295L)) + fB);
                } else if (z2) {
                    long j2 = this.c;
                    rr6Var.a(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
                }
                if (rr6Var.b()) {
                    return;
                }
            }
            li7Var.a(rr6Var, false);
        }
        long j3 = this.o;
        int i2 = c05.c;
        float f = (int) (j3 >> 32);
        rr6Var.b += f;
        rr6Var.d += f;
        float f2 = (int) (j3 & 4294967295L);
        rr6Var.c += f2;
        rr6Var.e += f2;
    }

    public final void i0(y73 y73Var) {
        y73Var.getClass();
        int i2 = y73Var.c;
        int i3 = y73Var.b;
        Map map = (Map) y73Var.e;
        y73 y73Var2 = this.m;
        if (y73Var != y73Var2) {
            this.m = y73Var;
            e eVar = this.e;
            if (y73Var2 == null || i3 != y73Var2.b || i2 != y73Var2.c) {
                li7 li7Var = this.v;
                if (li7Var != null) {
                    li7Var.f(w34.a(i3, i2));
                } else {
                    f fVar = this.f;
                    if (fVar != null) {
                        fVar.Y();
                    }
                }
                mi7 mi7Var = eVar.g;
                if (mi7Var != null) {
                    ((AndroidComposeView) mi7Var).n(eVar);
                }
                long jA = w34.a(i3, i2);
                if (!j05.a(this.c, jA)) {
                    this.c = jA;
                    l();
                }
                for (fp5 fp5Var = this.s[0]; fp5Var != null; fp5Var = fp5Var.c) {
                    ((c) fp5Var).g = true;
                }
            }
            LinkedHashMap linkedHashMap = this.n;
            if (((linkedHashMap == null || linkedHashMap.isEmpty()) && map.isEmpty()) || map.equals(this.n)) {
                return;
            }
            f fVarU = U();
            if (Intrinsics.b(fVarU != null ? fVarU.e : null, eVar)) {
                e eVarJ = eVar.j();
                if (eVarJ != null) {
                    eVarJ.u();
                }
                eVar.s.getClass();
            } else {
                eVar.u();
            }
            eVar.s.b = true;
            LinkedHashMap linkedHashMap2 = this.n;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.n = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(map);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        final d01 d01Var = (d01) obj;
        d01Var.getClass();
        e eVar = this.e;
        if (eVar.t) {
            ju1.X(eVar).getSnapshotObserver().b(this, x, new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNodeWrapper$invoke$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m88invoke() {
                    f fVar = this.this$0;
                    d01 d01Var2 = d01Var;
                    Function1 function1 = f.w;
                    c cVar = (c) fVar.s[0];
                    if (cVar == null) {
                        fVar.g0(d01Var2);
                    } else {
                        cVar.c(d01Var2);
                    }
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m88invoke();
                    return Unit.a;
                }
            });
            this.u = false;
        } else {
            this.u = true;
        }
        return Unit.a;
    }

    @Override // defpackage.ni7
    public final boolean isValid() {
        return this.v != null;
    }

    @Override // defpackage.vq7
    public void j(long j, float f, Function1 function1) {
        e0(function1);
        long j2 = this.o;
        int i2 = c05.c;
        if (j2 != j) {
            this.o = j;
            li7 li7Var = this.v;
            if (li7Var != null) {
                li7Var.h(j);
            } else {
                f fVar = this.f;
                if (fVar != null) {
                    fVar.Y();
                }
            }
            f fVarU = U();
            e eVar = fVarU != null ? fVarU.e : null;
            e eVar2 = this.e;
            if (Intrinsics.b(eVar, eVar2)) {
                e eVarJ = eVar2.j();
                if (eVarJ != null) {
                    eVarJ.u();
                }
            } else {
                eVar2.u();
            }
            mi7 mi7Var = eVar2.g;
            if (mi7Var != null) {
                ((AndroidComposeView) mi7Var).n(eVar2);
            }
        }
        this.p = f;
    }

    public final boolean j0() {
        f fVarU;
        e28 e28Var = (e28) this.s[1];
        return (e28Var != null && e28Var.c()) || ((fVarU = U()) != null && fVarU.j0());
    }

    public final void k0(fp5 fp5Var, gp5 gp5Var, long j, lj4 lj4Var, boolean z2, boolean z3, float f) {
        if (fp5Var == null) {
            X(gp5Var, j, lj4Var, z2, z3);
        } else {
            gp5Var.i(fp5Var);
            k0(fp5Var.c, gp5Var, j, lj4Var, z2, z3, f);
        }
    }

    public final long l0(long j) {
        li7 li7Var = this.v;
        if (li7Var != null) {
            j = li7Var.e(j, false);
        }
        long j2 = this.o;
        float fB = vc7.b(j);
        int i2 = c05.c;
        return lu0.c(fB + ((int) (j2 >> 32)), vc7.c(j) + ((int) (j2 & 4294967295L)));
    }

    public final void m0() {
        f fVar;
        hy8 hy8Var;
        li7 li7Var = this.v;
        final Function1 function1 = this.f147h;
        hy8 hy8Var2 = y;
        e eVar = this.e;
        if (li7Var == null) {
            fVar = this;
            hy8Var = hy8Var2;
            if (function1 != null) {
                zg0.p("Failed requirement.");
                return;
            }
        } else {
            if (function1 == null) {
                zg0.p("Required value was null.");
                return;
            }
            hy8Var2.a = 1.0f;
            hy8Var2.b = 1.0f;
            hy8Var2.c = 1.0f;
            hy8Var2.d = 0.0f;
            long j = qb4.a;
            hy8Var2.e = j;
            hy8Var2.f = j;
            hy8Var2.g = 8.0f;
            hy8Var2.f2972h = sia.b;
            hy8Var2.f2973i = sa2.f4106h;
            hy8Var2.j = false;
            xe2 xe2Var = eVar.o;
            xe2Var.getClass();
            hy8Var2.k = xe2Var;
            ju1.X(eVar).getSnapshotObserver().b(this, w, new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNodeWrapper$updateLayerParameters$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m89invoke() {
                    function1.invoke(f.y);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m89invoke();
                    return Unit.a;
                }
            });
            hy8Var = hy8Var2;
            li7Var.d(hy8Var2.a, hy8Var2.b, hy8Var2.c, hy8Var2.d, hy8Var2.g, hy8Var2.f2972h, hy8Var2.f2973i, hy8Var2.j, hy8Var2.e, hy8Var2.f, eVar.q, eVar.o);
            fVar = this;
            fVar.g = hy8Var.j;
        }
        fVar.k = hy8Var.c;
        mi7 mi7Var = eVar.g;
        if (mi7Var != null) {
            ((AndroidComposeView) mi7Var).n(eVar);
        }
    }

    public final void u(f fVar, rr6 rr6Var, boolean z2) {
        if (fVar == this) {
            return;
        }
        f fVar2 = this.f;
        if (fVar2 != null) {
            fVar2.u(fVar, rr6Var, z2);
        }
        long j = this.o;
        int i2 = c05.c;
        float f = (int) (j >> 32);
        rr6Var.b -= f;
        rr6Var.d -= f;
        float f2 = (int) (j & 4294967295L);
        rr6Var.c -= f2;
        rr6Var.e -= f2;
        li7 li7Var = this.v;
        if (li7Var != null) {
            li7Var.a(rr6Var, true);
            if (this.g && z2) {
                long j2 = this.c;
                rr6Var.a(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
            }
        }
    }

    public final long w(f fVar, long j) {
        if (fVar == this) {
            return j;
        }
        f fVar2 = this.f;
        return (fVar2 == null || Intrinsics.b(fVar, fVar2)) ? N(j) : N(fVar2.w(fVar, j));
    }

    public final void x() {
        this.l = true;
        e0(this.f147h);
        for (fp5 fp5Var : this.s) {
            for (; fp5Var != null; fp5Var = fp5Var.c) {
                fp5Var.a();
            }
        }
    }
}
