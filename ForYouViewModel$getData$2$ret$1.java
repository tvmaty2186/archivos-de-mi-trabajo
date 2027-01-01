package com.newleaf.app.android.victor.hall.foryou.viewmodel;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.hall.bean.ForYouResp;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelInfo;
import defpackage.j2b;
import defpackage.m55;
import defpackage.n3b;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lws1;", "Lcom/newleaf/app/android/victor/base/BaseResp;", "Lcom/newleaf/app/android/victor/hall/bean/ForYouResp;", "<anonymous>", "(Lws1;)Lcom/newleaf/app/android/victor/base/BaseResp;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouViewModel$getData$2$ret$1", f = "ForYouViewModel.kt", i = {}, l = {233}, m = "invokeSuspend", n = {}, nl = {241}, s = {}, v = 2)
public final class ForYouViewModel$getData$2$ret$1 extends SuspendLambda implements Function2<ws1, Continuation<? super BaseResp<ForYouResp>>, Object> {
    final /* synthetic */ n3b $apiServer;
    final /* synthetic */ ForYouChannelInfo $channelInfo;
    final /* synthetic */ boolean $isFirstLoad;
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ String $pushBookId;
    final /* synthetic */ String $videoJson;
    int label;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForYouViewModel$getData$2$ret$1(n3b n3bVar, f fVar, ForYouChannelInfo forYouChannelInfo, boolean z, String str, boolean z2, String str2, Continuation<? super ForYouViewModel$getData$2$ret$1> continuation) {
        super(2, continuation);
        this.$apiServer = n3bVar;
        this.this$0 = fVar;
        this.$channelInfo = forYouChannelInfo;
        this.$isFirstLoad = z;
        this.$videoJson = str;
        this.$isRefresh = z2;
        this.$pushBookId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ForYouViewModel$getData$2$ret$1(this.$apiServer, this.this$0, this.$channelInfo, this.$isFirstLoad, this.$videoJson, this.$isRefresh, this.$pushBookId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super BaseResp<ForYouResp>> continuation) {
        return ((ForYouViewModel$getData$2$ret$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
        n3b n3bVar = this.$apiServer;
        n3bVar.getClass();
        int i3 = this.this$0.j;
        ForYouChannelInfo forYouChannelInfo = this.$channelInfo;
        int type = forYouChannelInfo != null ? forYouChannelInfo.getType() : 1;
        ForYouChannelInfo forYouChannelInfo2 = this.$channelInfo;
        int tabId = forYouChannelInfo2 != null ? forYouChannelInfo2.getTabId() : 1;
        boolean z = this.$isFirstLoad;
        String str = this.$videoJson;
        str.getClass();
        String str2 = this.$isRefresh ? "" : this.this$0.o;
        String str3 = this.$pushBookId;
        this.label = 1;
        Object objB2 = n3bVar.b2(i3, type, tabId, (480 & 8) != 0 ? 0 : z ? 1 : 0, (480 & 16) != 0 ? "" : str, (480 & 32) != 0 ? null : null, (480 & 64) != 0 ? null : null, (480 & 128) != 0 ? "" : str2, (480 & 256) != 0 ? null : str3, this);
        return objB2 == coroutine_suspended ? coroutine_suspended : objB2;
    }
}
