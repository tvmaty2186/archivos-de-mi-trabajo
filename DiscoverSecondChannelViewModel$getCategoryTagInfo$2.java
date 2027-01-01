package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.hall.bean.DiscoverCategoryInfo;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverSecondChannelViewModel$getCategoryTagInfo$2", f = "DiscoverSecondChannelViewModel.kt", i = {1, 1}, l = {238, Sdk.SDKError.Reason.DEEPLINK_OPEN_FAILED_VALUE}, m = "invokeSuspend", n = {"resp", "$i$f$runOnMain"}, nl = {239, Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE}, s = {"L$0", "I$0"}, v = 2)
final class DiscoverSecondChannelViewModel$getCategoryTagInfo$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $bsId;
    final /* synthetic */ Function1<List<DiscoverCategoryInfo>, Unit> $successCallback;
    final /* synthetic */ int $tabId;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DiscoverSecondChannelViewModel$getCategoryTagInfo$2(f fVar, int i2, int i3, Function1<? super List<DiscoverCategoryInfo>, Unit> function1, Continuation<? super DiscoverSecondChannelViewModel$getCategoryTagInfo$2> continuation) {
        super(2, continuation);
        this.this$0 = fVar;
        this.$tabId = i2;
        this.$bsId = i3;
        this.$successCallback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverSecondChannelViewModel$getCategoryTagInfo$2(this.this$0, this.$tabId, this.$bsId, this.$successCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverSecondChannelViewModel$getCategoryTagInfo$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c7, code lost:
    
        if (defpackage.ki1.S(r6, r7, r14) == r0) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverSecondChannelViewModel$getCategoryTagInfo$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
