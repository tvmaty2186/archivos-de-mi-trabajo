package androidx.compose.ui.node;

import androidx.compose.ui.platform.AndroidComposeView;
import defpackage.c05;
import defpackage.es6;
import defpackage.ia6;
import defpackage.j05;
import defpackage.ju1;
import defpackage.mi7;
import defpackage.pb4;
import defpackage.tq7;
import defpackage.uq7;
import defpackage.vq7;
import defpackage.w34;
import defpackage.x7c;
import defpackage.xh7;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends vq7 implements ia6 {
    public final e e;
    public f f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f149h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f150i = c05.b;
    public Function1 j;
    public float k;
    public Object l;

    public i(e eVar, d dVar) {
        this.e = eVar;
        this.f = dVar;
    }

    @Override // defpackage.ia6
    public final Object a() {
        return this.l;
    }

    @Override // defpackage.ia6
    public final vq7 b(long j) {
        LayoutNode$UsageByParent layoutNode$UsageByParent;
        e eVar = this.e;
        e eVarJ = eVar.j();
        if (eVarJ == null) {
            LayoutNode$UsageByParent layoutNode$UsageByParent2 = LayoutNode$UsageByParent.NotUsed;
            layoutNode$UsageByParent2.getClass();
            eVar.x = layoutNode$UsageByParent2;
        } else {
            if (eVar.x != LayoutNode$UsageByParent.NotUsed && !eVar.A) {
                StringBuilder sb = new StringBuilder("measure() may not be called multiple times on the same Measurable. Current state ");
                sb.append(eVar.x);
                LayoutNode$LayoutState layoutNode$LayoutState = eVarJ.f146i;
                sb.append(". Parent state ");
                sb.append(layoutNode$LayoutState);
                sb.append('.');
                throw new IllegalStateException(sb.toString().toString());
            }
            int i2 = xh7.$EnumSwitchMapping$0[eVarJ.f146i.ordinal()];
            if (i2 == 1) {
                layoutNode$UsageByParent = LayoutNode$UsageByParent.InMeasureBlock;
            } else {
                if (i2 != 2) {
                    x7c.j(eVarJ.f146i, "Measurable could be only measured from the parent's measure or layout block.Parents state is ");
                    return null;
                }
                layoutNode$UsageByParent = LayoutNode$UsageByParent.InLayoutBlock;
            }
            layoutNode$UsageByParent.getClass();
            eVar.x = layoutNode$UsageByParent;
        }
        u(j);
        return this;
    }

    @Override // defpackage.vq7
    public final int g() {
        throw null;
    }

    @Override // defpackage.vq7
    public final void j(final long j, final float f, final Function1 function1) {
        this.f150i = j;
        this.k = f;
        this.j = function1;
        f fVar = this.f;
        f fVar2 = fVar.f;
        if (fVar2 != null && fVar2.q) {
            tq7 tq7Var = uq7.a;
            if (function1 == null) {
                uq7.c(fVar, j, f);
                return;
            } else {
                uq7.h(fVar, j, f, function1);
                return;
            }
        }
        this.f149h = true;
        e eVar = this.e;
        eVar.s.e = false;
        j snapshotObserver = ju1.X(eVar).getSnapshotObserver();
        Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.ui.node.OuterMeasurablePlaceable$placeAt$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m91invoke() {
                i iVar = this.this$0;
                long j2 = j;
                float f2 = f;
                Function1<pb4, Unit> function2 = function1;
                iVar.getClass();
                tq7 tq7Var2 = uq7.a;
                f fVar3 = iVar.f;
                if (function2 == null) {
                    uq7.c(fVar3, j2, f2);
                } else {
                    uq7.h(fVar3, j2, f2, function2);
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m91invoke();
                return Unit.a;
            }
        };
        snapshotObserver.getClass();
        snapshotObserver.b(eVar, snapshotObserver.d, function0);
    }

    public final boolean u(final long j) {
        final e eVar = this.e;
        mi7 mi7VarX = ju1.X(eVar);
        e eVarJ = eVar.j();
        boolean z = true;
        eVar.A = eVar.A || (eVarJ != null && eVarJ.A);
        if (!eVar.O && this.d == j) {
            ((AndroidComposeView) mi7VarX).D.b(eVar);
            eVar.z();
            return false;
        }
        eVar.s.d = false;
        es6 es6VarL = eVar.l();
        int i2 = es6VarL.c;
        if (i2 > 0) {
            Object[] objArr = es6VarL.a;
            int i3 = 0;
            do {
                ((e) objArr[i3]).s.getClass();
                i3++;
            } while (i3 < i2);
        }
        this.g = true;
        long j2 = this.f.c;
        q(j);
        LayoutNode$LayoutState layoutNode$LayoutState = LayoutNode$LayoutState.Measuring;
        eVar.f146i = layoutNode$LayoutState;
        eVar.O = false;
        j snapshotObserver = ju1.X(eVar).getSnapshotObserver();
        Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNode$performMeasure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m84invoke() {
                eVar.C.f.b(j);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m84invoke();
                return Unit.a;
            }
        };
        snapshotObserver.getClass();
        snapshotObserver.b(eVar, snapshotObserver.b, function0);
        if (eVar.f146i == layoutNode$LayoutState) {
            eVar.P = true;
            eVar.f146i = LayoutNode$LayoutState.Idle;
        }
        if (j05.a(this.f.c, j2)) {
            f fVar = this.f;
            if (fVar.a == this.a && fVar.b == this.b) {
                z = false;
            }
        }
        f fVar2 = this.f;
        long jA = w34.a(fVar2.a, fVar2.b);
        if (!j05.a(this.c, jA)) {
            this.c = jA;
            l();
        }
        return z;
    }
}
