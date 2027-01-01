package com.newleaf.app.android.victor.appchannel;

import com.newleaf.app.android.victor.base.BaseResp;
import defpackage.j2b;
import defpackage.m55;
import defpackage.n3b;
import defpackage.qp;
import defpackage.xxa;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/newleaf/app/android/victor/base/BaseResp;", "Lcom/newleaf/app/android/victor/appchannel/TaskClaimResponse;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.appchannel.AppChannelViewModel$claimReward$2", f = "AppChannelViewModel.kt", i = {0}, l = {87}, m = "invokeSuspend", n = {"uid"}, nl = {-1}, s = {"J$0"}, v = 2)
final class AppChannelViewModel$claimReward$2 extends SuspendLambda implements Function1<Continuation<? super BaseResp<TaskClaimResponse>>, Object> {
    final /* synthetic */ String $appId;
    final /* synthetic */ int $taskId;
    long J$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppChannelViewModel$claimReward$2(String str, int i2, Continuation<? super AppChannelViewModel$claimReward$2> continuation) {
        super(1, continuation);
        this.$appId = str;
        this.$taskId = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AppChannelViewModel$claimReward$2(this.$appId, this.$taskId, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseResp<TaskClaimResponse>> continuation) {
        return ((AppChannelViewModel$claimReward$2) create(continuation)).invokeSuspend(Unit.a);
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
        long jZ = xxa.a.z();
        n3b n3bVarC = qp.c();
        String str = this.$appId;
        int i3 = this.$taskId;
        this.J$0 = jZ;
        this.label = 1;
        Object objW = n3bVarC.W(jZ, str, i3, this);
        return objW == coroutine_suspended ? coroutine_suspended : objW;
    }
}
