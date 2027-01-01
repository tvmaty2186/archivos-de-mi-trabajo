package com.newleaf.app.android.victor.profile.ugcPlayList.creatorstudio;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.profile.ugcPlayList.bean.CreatorStudioResp;
import defpackage.j2b;
import defpackage.m55;
import defpackage.od8;
import defpackage.ws1;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.ugcPlayList.creatorstudio.PlaylistCreatorStudioViewModel$loadCreatorPlaylists$2$invokeSuspend$$inlined$runOnMain$1", f = "PlaylistCreatorStudioViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class PlaylistCreatorStudioViewModel$loadCreatorPlaylists$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ List $creatorItems$inlined;
    final /* synthetic */ CreatorStudioResp $data$inlined;
    final /* synthetic */ boolean $isRefresh$inlined;
    final /* synthetic */ int $page$inlined;
    final /* synthetic */ PlaylistCreatorStudioViewModel.RefreshType $refreshType$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PlaylistCreatorStudioViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaylistCreatorStudioViewModel$loadCreatorPlaylists$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, PlaylistCreatorStudioViewModel playlistCreatorStudioViewModel, int i2, boolean z, List list, PlaylistCreatorStudioViewModel.RefreshType refreshType, CreatorStudioResp creatorStudioResp) {
        super(2, continuation);
        this.this$0 = playlistCreatorStudioViewModel;
        this.$page$inlined = i2;
        this.$isRefresh$inlined = z;
        this.$creatorItems$inlined = list;
        this.$refreshType$inlined = refreshType;
        this.$data$inlined = creatorStudioResp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlaylistCreatorStudioViewModel$loadCreatorPlaylists$2$invokeSuspend$$inlined$runOnMain$1 playlistCreatorStudioViewModel$loadCreatorPlaylists$2$invokeSuspend$$inlined$runOnMain$1 = new PlaylistCreatorStudioViewModel$loadCreatorPlaylists$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$page$inlined, this.$isRefresh$inlined, this.$creatorItems$inlined, this.$refreshType$inlined, this.$data$inlined);
        playlistCreatorStudioViewModel$loadCreatorPlaylists$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return playlistCreatorStudioViewModel$loadCreatorPlaylists$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlaylistCreatorStudioViewModel$loadCreatorPlaylists$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        PlaylistCreatorStudioViewModel playlistCreatorStudioViewModel = this.this$0;
        playlistCreatorStudioViewModel.m = this.$page$inlined;
        if (this.$isRefresh$inlined) {
            playlistCreatorStudioViewModel.n.clear();
            ExecutorService executorService = od8.a;
            od8.d(PvPage.CreatorStudio, 0, 6);
            this.this$0.g.setNewData(this.$creatorItems$inlined);
            this.this$0.j.setValue(Boxing.boxBoolean(!this.$creatorItems$inlined.isEmpty()));
            PlaylistCreatorStudioViewModel playlistCreatorStudioViewModel2 = this.this$0;
            playlistCreatorStudioViewModel2.f2296h.setValue(playlistCreatorStudioViewModel2.g.isEmpty() ? UIStatus.STATE_EMPTY_DATA : UIStatus.STATE_HIDE_LOADING);
        } else {
            Boxing.boxBoolean(playlistCreatorStudioViewModel.g.addAll(this.$creatorItems$inlined));
        }
        this.this$0.j(this.$refreshType$inlined);
        this.this$0.f2297i.setValue(Boxing.boxBoolean(!(this.$data$inlined.isFinished() == 1)));
        this.this$0.l = false;
        return Unit.a;
    }
}
