package androidx.compose.ui.node;

import androidx.compose.ui.unit.LayoutDirection;
import defpackage.cp5;
import defpackage.d01;
import defpackage.e01;
import defpackage.e03;
import defpackage.ep5;
import defpackage.f01;
import defpackage.f03;
import defpackage.fp5;
import defpackage.j2b;
import defpackage.ju1;
import defpackage.ma6;
import defpackage.mna;
import defpackage.ni7;
import defpackage.nx0;
import defpackage.w34;
import defpackage.xe2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends fp5 implements ni7 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Function1 f143i = new Function1<c, Unit>() { // from class: androidx.compose.ui.node.DrawEntity$Companion$onCommitAffectingDrawEntity$1
        public final void invoke(@NotNull c cVar) {
            cVar.getClass();
            f fVar = cVar.a;
            if (fVar.Z()) {
                cVar.g = true;
                fVar.Y();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((c) obj);
            return Unit.a;
        }
    };
    public e03 e;
    public final mna f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f144h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, f03 f03Var) {
        super(fVar, f03Var);
        f03Var.getClass();
        f03 f03Var2 = f03Var;
        this.e = f03Var2 instanceof e03 ? (e03) f03Var2 : null;
        this.f = new mna(this, fVar);
        this.g = true;
        this.f144h = new Function0<Unit>() { // from class: androidx.compose.ui.node.DrawEntity$updateCache$1
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m82invoke() {
                c cVar = this.this$0;
                e03 e03Var = cVar.e;
                if (e03Var != null) {
                    mna mnaVar = cVar.f;
                    mnaVar.getClass();
                    nx0 nx0Var = e03Var.a;
                    nx0Var.getClass();
                    nx0Var.a = mnaVar;
                    nx0Var.b = null;
                    e03Var.b.invoke(nx0Var);
                    if (nx0Var.b == null) {
                        j2b.h("DrawResult not defined, did you forget to call onDraw?");
                        return;
                    }
                }
                this.this$0.g = false;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m82invoke();
                return Unit.a;
            }
        };
    }

    @Override // defpackage.fp5
    public final void a() {
        f03 f03Var = (f03) this.b;
        this.e = f03Var instanceof e03 ? (e03) f03Var : null;
        this.g = true;
        this.d = true;
    }

    public final void c(d01 d01Var) {
        d01Var.getClass();
        f fVar = this.a;
        long j = fVar.c;
        e eVar = fVar.e;
        long jA0 = w34.a0(j);
        if (this.e != null && this.g) {
            ju1.X(eVar).getSnapshotObserver().b(this, f143i, this.f144h);
        }
        eVar.getClass();
        ep5 sharedDrawScope = ju1.X(eVar).getSharedDrawScope();
        c cVar = sharedDrawScope.b;
        sharedDrawScope.b = this;
        f01 f01Var = sharedDrawScope.a;
        ma6 ma6VarQ = fVar.Q();
        LayoutDirection layoutDirection = ((cp5) fVar.Q()).a.q;
        e01 e01Var = f01Var.a;
        xe2 xe2Var = e01Var.a;
        LayoutDirection layoutDirection2 = e01Var.b;
        d01 d01Var2 = e01Var.c;
        long j2 = e01Var.d;
        ma6VarQ.getClass();
        e01Var.a = ma6VarQ;
        layoutDirection.getClass();
        e01Var.b = layoutDirection;
        e01Var.c = d01Var;
        e01Var.d = jA0;
        d01Var.o();
        ((f03) this.b).q(sharedDrawScope);
        d01Var.m();
        e01 e01Var2 = f01Var.a;
        e01Var2.getClass();
        xe2Var.getClass();
        e01Var2.a = xe2Var;
        layoutDirection2.getClass();
        e01Var2.b = layoutDirection2;
        d01Var2.getClass();
        e01Var2.c = d01Var2;
        e01Var2.d = j2;
        sharedDrawScope.b = cVar;
    }

    @Override // defpackage.ni7
    public final boolean isValid() {
        return this.a.Z();
    }
}
