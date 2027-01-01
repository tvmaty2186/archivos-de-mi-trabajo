package androidx.work.impl.constraints;

import android.net.NetworkRequest;
import defpackage.b88;
import defpackage.e88;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l07;
import defpackage.m55;
import defpackage.oo1;
import defpackage.vy5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Le88;", "Luo1;", "", "<anonymous>", "(Le88;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.work.impl.constraints.NetworkRequestConstraintController$track$1", f = "WorkConstraintsTracker.kt", i = {}, l = {182}, m = "invokeSuspend", n = {}, s = {})
final class NetworkRequestConstraintController$track$1 extends SuspendLambda implements Function2<e88, Continuation<? super Unit>, Object> {
    final /* synthetic */ oo1 $constraints;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkRequestConstraintController$track$1(oo1 oo1Var, a aVar, Continuation<? super NetworkRequestConstraintController$track$1> continuation) {
        super(2, continuation);
        this.$constraints = oo1Var;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NetworkRequestConstraintController$track$1 networkRequestConstraintController$track$1 = new NetworkRequestConstraintController$track$1(this.$constraints, this.this$0, continuation);
        networkRequestConstraintController$track$1.L$0 = obj;
        return networkRequestConstraintController$track$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(e88 e88Var, Continuation<? super Unit> continuation) {
        return ((NetworkRequestConstraintController$track$1) create(e88Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            e88 e88Var = (e88) this.L$0;
            NetworkRequest networkRequestD = this.$constraints.d();
            if (networkRequestD == null) {
                b88 b88Var = (b88) e88Var;
                b88Var.getClass();
                b88Var.v(null);
                return Unit.a;
            }
            final l07 l07Var = new l07(ki1.C(e88Var, null, null, new NetworkRequestConstraintController$track$1$job$1(this.this$0, e88Var, null), 3), e88Var);
            vy5 vy5VarC = vy5.c();
            int i3 = c.b;
            vy5VarC.getClass();
            this.this$0.a.registerNetworkCallback(networkRequestD, l07Var);
            final a aVar = this.this$0;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.work.impl.constraints.NetworkRequestConstraintController$track$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m169invoke() {
                    vy5 vy5VarC2 = vy5.c();
                    int i4 = c.b;
                    vy5VarC2.getClass();
                    aVar.a.unregisterNetworkCallback(l07Var);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m169invoke();
                    return Unit.a;
                }
            };
            this.label = 1;
            if (kotlinx.coroutines.channels.c.a(e88Var, function0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }
}
