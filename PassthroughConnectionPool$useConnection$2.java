package androidx.room.coroutines;

import defpackage.gia;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lws1;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "androidx.room.coroutines.PassthroughConnectionPool$useConnection$2", f = "PassthroughConnectionPool.kt", i = {}, l = {59}, m = "invokeSuspend", n = {}, s = {})
final class PassthroughConnectionPool$useConnection$2 extends SuspendLambda implements Function2<ws1, Continuation<Object>, Object> {
    final /* synthetic */ Function2<gia, Continuation<Object>, Object> $block;
    final /* synthetic */ c $connectionWrapper;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PassthroughConnectionPool$useConnection$2(Function2<? super gia, ? super Continuation<Object>, ? extends Object> function2, c cVar, Continuation<? super PassthroughConnectionPool$useConnection$2> continuation) {
        super(2, continuation);
        this.$block = function2;
        this.$connectionWrapper = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PassthroughConnectionPool$useConnection$2(this.$block, this.$connectionWrapper, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<Object> continuation) {
        return ((PassthroughConnectionPool$useConnection$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        Function2<gia, Continuation<Object>, Object> function2 = this.$block;
        c cVar = this.$connectionWrapper;
        this.label = 1;
        Object objInvoke = function2.invoke(cVar, this);
        return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
    }
}
