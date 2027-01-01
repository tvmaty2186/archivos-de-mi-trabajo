package androidx.compose.ui.node;

import defpackage.cm6;
import defpackage.dm6;
import defpackage.em6;
import defpackage.es6;
import defpackage.fm6;
import defpackage.ju1;
import defpackage.k53;
import defpackage.ni7;
import defpackage.qb8;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements Function0, ni7, fm6 {
    public static final Function1 e = new Function1<h, Unit>() { // from class: androidx.compose.ui.node.ModifierLocalConsumerEntity$Companion$onReadValuesChanged$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((h) obj);
            return Unit.a;
        }

        public final void invoke(@NotNull h hVar) {
            hVar.getClass();
            hVar.a();
        }
    };
    public static final k53 f = new k53(13);
    public em6 a;
    public final cm6 b;
    public final es6 c;
    public boolean d;

    public h(em6 em6Var, cm6 cm6Var) {
        em6Var.getClass();
        cm6Var.getClass();
        this.a = em6Var;
        this.b = cm6Var;
        this.c = new es6(new qb8[16]);
    }

    public final void a() {
        if (this.d) {
            this.c.e();
            ju1.X(this.a.a).getSnapshotObserver().b(this, e, new Function0<Unit>() { // from class: androidx.compose.ui.node.ModifierLocalConsumerEntity$notifyConsumerOfChanges$1
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m90invoke() {
                    h hVar = this.this$0;
                    hVar.b.u(hVar);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m90invoke();
                    return Unit.a;
                }
            });
        }
    }

    @Override // defpackage.fm6
    public final Object b(qb8 qb8Var) {
        qb8Var.getClass();
        this.c.b(qb8Var);
        dm6 dm6VarB = this.a.b(qb8Var);
        return dm6VarB == null ? qb8Var.a.invoke() : dm6VarB.getValue();
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        a();
        return Unit.a;
    }

    @Override // defpackage.ni7
    public final boolean isValid() {
        return this.d;
    }
}
