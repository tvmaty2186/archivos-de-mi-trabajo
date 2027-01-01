package com.newleaf.app.android.victor.webReward;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.webReward.RewardWebManager$getUseUrl$1", f = "RewardWebManager.kt", i = {}, l = {Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE}, m = "invokeSuspend", n = {}, nl = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, s = {}, v = 2)
final class RewardWebManager$getUseUrl$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $appEntry;
    final /* synthetic */ Function1<String, Unit> $callback;
    final /* synthetic */ String $h5Id;
    final /* synthetic */ String $h5Url;
    final /* synthetic */ boolean $statusBarHeightParams;
    final /* synthetic */ String $version;
    Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RewardWebManager$getUseUrl$1(Function1<? super String, Unit> function1, b bVar, String str, String str2, String str3, String str4, boolean z, Continuation<? super RewardWebManager$getUseUrl$1> continuation) {
        super(2, continuation);
        this.$callback = function1;
        this.this$0 = bVar;
        this.$h5Id = str;
        this.$h5Url = str2;
        this.$version = str3;
        this.$appEntry = str4;
        this.$statusBarHeightParams = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RewardWebManager$getUseUrl$1(this.$callback, this.this$0, this.$h5Id, this.$h5Url, this.$version, this.$appEntry, this.$statusBarHeightParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((RewardWebManager$getUseUrl$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Function1<String, Unit> function1;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            Function1<String, Unit> function2 = this.$callback;
            b bVar = this.this$0;
            String str = this.$h5Id;
            String str2 = this.$h5Url;
            String str3 = this.$version;
            String str4 = this.$appEntry;
            boolean z = this.$statusBarHeightParams;
            this.L$0 = function2;
            this.label = 1;
            Object objN = bVar.n(str, str2, str3, str4, z, this);
            if (objN == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objN;
            function1 = function2;
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            function1 = (Function1) this.L$0;
            kotlin.b.b(obj);
        }
        function1.invoke(obj);
        return Unit.a;
    }
}
