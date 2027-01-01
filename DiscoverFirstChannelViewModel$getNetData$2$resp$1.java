package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import defpackage.ip2;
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
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lws1;", "Lcom/newleaf/app/android/victor/base/BaseResp;", "Lcom/newleaf/app/android/victor/hall/bean/HallResponse;", "<anonymous>", "(Lws1;)Lcom/newleaf/app/android/victor/base/BaseResp;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFirstChannelViewModel$getNetData$2$resp$1", f = "DiscoverFirstChannelViewModel.kt", i = {}, l = {328}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
public final class DiscoverFirstChannelViewModel$getNetData$2$resp$1 extends SuspendLambda implements Function2<ws1, Continuation<? super BaseResp<HallResponse>>, Object> {
    final /* synthetic */ RefreshScene $scene;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverFirstChannelViewModel$getNetData$2$resp$1(RefreshScene refreshScene, Continuation<? super DiscoverFirstChannelViewModel$getNetData$2$resp$1> continuation) {
        super(2, continuation);
        this.$scene = refreshScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverFirstChannelViewModel$getNetData$2$resp$1(this.$scene, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super BaseResp<HallResponse>> continuation) {
        return ((DiscoverFirstChannelViewModel$getNetData$2$resp$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
        com.newleaf.app.android.victor.hall.discover.viewmodel.a aVar = ip2.a;
        RefreshScene refreshScene = this.$scene;
        this.label = 1;
        Object objJ = com.newleaf.app.android.victor.hall.discover.viewmodel.a.j(0, 0, null, null, null, refreshScene, null, null, null, null, this, 991);
        return objJ == coroutine_suspended ? coroutine_suspended : objJ;
    }
}
