package coil;

import defpackage.b46;
import defpackage.i;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.nc2;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qu4;
import defpackage.r7a;
import defpackage.vt4;
import defpackage.ws1;
import defpackage.zt4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lzt4;", "<anonymous>", "(Lws1;)Lzt4;"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "coil.RealImageLoader$execute$2", f = "RealImageLoader.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, s = {})
final class RealImageLoader$execute$2 extends SuspendLambda implements Function2<ws1, Continuation<? super zt4>, Object> {
    final /* synthetic */ vt4 $request;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealImageLoader$execute$2(vt4 vt4Var, b bVar, Continuation<? super RealImageLoader$execute$2> continuation) {
        super(2, continuation);
        this.$request = vt4Var;
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        RealImageLoader$execute$2 realImageLoader$execute$2 = new RealImageLoader$execute$2(this.$request, this.this$0, continuation);
        realImageLoader$execute$2.L$0 = obj;
        return realImageLoader$execute$2;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super zt4> continuation) {
        return ((RealImageLoader$execute$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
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
        ws1 ws1Var = (ws1) this.L$0;
        pa2 pa2Var = ow2.a;
        nc2 nc2VarG = ki1.g(ws1Var, b46.a.e, null, new RealImageLoader$execute$2$job$1(this.this$0, this.$request, null), 2);
        r7a r7aVar = this.$request.c;
        if (r7aVar instanceof qu4) {
            i.c(((qu4) r7aVar).b).a();
        }
        this.label = 1;
        Object objM = nc2VarG.m(this);
        return objM == coroutine_suspended ? coroutine_suspended : objM;
    }
}
