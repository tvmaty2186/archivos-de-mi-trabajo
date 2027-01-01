package androidx.lifecycle;

import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.an7;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.qr5;
import defpackage.rr5;
import defpackage.ws1;
import defpackage.xh5;
import defpackage.xj6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lws1;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(c = "androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2", f = "PausingDispatcher.jvm.kt", i = {0}, l = {Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE}, m = "invokeSuspend", n = {"controller"}, s = {"L$0"})
final class PausingDispatcherKt$whenStateAtLeast$2 extends SuspendLambda implements Function2<ws1, Continuation<Object>, Object> {
    final /* synthetic */ Function2<ws1, Continuation<Object>, Object> $block;
    final /* synthetic */ Lifecycle$State $minState;
    final /* synthetic */ qr5 $this_whenStateAtLeast;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PausingDispatcherKt$whenStateAtLeast$2(qr5 qr5Var, Lifecycle$State lifecycle$State, Function2<? super ws1, ? super Continuation<Object>, ? extends Object> function2, Continuation<? super PausingDispatcherKt$whenStateAtLeast$2> continuation) {
        super(2, continuation);
        this.$this_whenStateAtLeast = qr5Var;
        this.$minState = lifecycle$State;
        this.$block = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PausingDispatcherKt$whenStateAtLeast$2 pausingDispatcherKt$whenStateAtLeast$2 = new PausingDispatcherKt$whenStateAtLeast$2(this.$this_whenStateAtLeast, this.$minState, this.$block, continuation);
        pausingDispatcherKt$whenStateAtLeast$2.L$0 = obj;
        return pausingDispatcherKt$whenStateAtLeast$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<Object> continuation) {
        return ((PausingDispatcherKt$whenStateAtLeast$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        rr5 rr5Var;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr5Var = (rr5) this.L$0;
            try {
                kotlin.b.b(obj);
                rr5Var.a();
                return obj;
            } catch (Throwable th) {
                th = th;
                rr5Var.a();
                throw th;
            }
        }
        kotlin.b.b(obj);
        xh5 xh5Var = (xh5) ((ws1) this.L$0).getB().get(xj6.f4567h);
        if (xh5Var == null) {
            j2b.h("when[State] methods should have a parent job");
            return null;
        }
        an7 an7Var = new an7();
        rr5 rr5Var2 = new rr5(this.$this_whenStateAtLeast, this.$minState, an7Var.b, xh5Var);
        try {
            Function2<ws1, Continuation<Object>, Object> function2 = this.$block;
            this.L$0 = rr5Var2;
            this.label = 1;
            obj = ki1.S(an7Var, function2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            rr5Var = rr5Var2;
            rr5Var.a();
            return obj;
        } catch (Throwable th2) {
            th = th2;
            rr5Var = rr5Var2;
            rr5Var.a();
            throw th;
        }
    }
}
