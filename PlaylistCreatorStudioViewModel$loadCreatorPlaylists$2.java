package com.newleaf.app.android.victor.profile.ugcPlayList.creatorstudio;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.ugcPlayList.creatorstudio.PlaylistCreatorStudioViewModel$loadCreatorPlaylists$2", f = "PlaylistCreatorStudioViewModel.kt", i = {1, 1, 1, 1}, l = {71, 244}, m = "invokeSuspend", n = {"response", "data", "creatorItems", "$i$f$runOnMain"}, nl = {Sdk.SDKMetric.SDKMetricType.BANNER_SIZE_NEGOTIATED_VALUE, 247}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 2)
final class PlaylistCreatorStudioViewModel$loadCreatorPlaylists$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ int $page;
    final /* synthetic */ PlaylistCreatorStudioViewModel.RefreshType $refreshType;
    final /* synthetic */ int $startPosition;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ PlaylistCreatorStudioViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaylistCreatorStudioViewModel$loadCreatorPlaylists$2(int i2, int i3, PlaylistCreatorStudioViewModel playlistCreatorStudioViewModel, boolean z, PlaylistCreatorStudioViewModel.RefreshType refreshType, Continuation<? super PlaylistCreatorStudioViewModel$loadCreatorPlaylists$2> continuation) {
        super(2, continuation);
        this.$page = i2;
        this.$startPosition = i3;
        this.this$0 = playlistCreatorStudioViewModel;
        this.$isRefresh = z;
        this.$refreshType = refreshType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlaylistCreatorStudioViewModel$loadCreatorPlaylists$2(this.$page, this.$startPosition, this.this$0, this.$isRefresh, this.$refreshType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlaylistCreatorStudioViewModel$loadCreatorPlaylists$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c8, code lost:
    
        if (defpackage.ki1.S(r3, r6, r22) == r1) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.profile.ugcPlayList.creatorstudio.PlaylistCreatorStudioViewModel$loadCreatorPlaylists$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
