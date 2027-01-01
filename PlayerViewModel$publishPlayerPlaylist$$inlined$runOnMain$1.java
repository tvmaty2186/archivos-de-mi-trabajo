package com.newleaf.app.android.victor.player.view;

import com.newleaf.app.android.victor.player.bean.PlayerPlaylistInfo;
import defpackage.j2b;
import defpackage.m55;
import defpackage.mr6;
import defpackage.ws1;
import defpackage.xxa;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$publishPlayerPlaylist$$inlined$runOnMain$1", f = "PlayerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class PlayerViewModel$publishPlayerPlaylist$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $generation$inlined;
    final /* synthetic */ PlayerPlaylistInfo $info$inlined;
    final /* synthetic */ long $requestedAt$inlined;
    final /* synthetic */ String $sourceId$inlined;
    final /* synthetic */ String $userId$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$publishPlayerPlaylist$$inlined$runOnMain$1(Continuation continuation, int i2, h hVar, String str, String str2, long j, PlayerPlaylistInfo playerPlaylistInfo) {
        super(2, continuation);
        this.$generation$inlined = i2;
        this.this$0 = hVar;
        this.$userId$inlined = str;
        this.$sourceId$inlined = str2;
        this.$requestedAt$inlined = j;
        this.$info$inlined = playerPlaylistInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayerViewModel$publishPlayerPlaylist$$inlined$runOnMain$1 playerViewModel$publishPlayerPlaylist$$inlined$runOnMain$1 = new PlayerViewModel$publishPlayerPlaylist$$inlined$runOnMain$1(continuation, this.$generation$inlined, this.this$0, this.$userId$inlined, this.$sourceId$inlined, this.$requestedAt$inlined, this.$info$inlined);
        playerViewModel$publishPlayerPlaylist$$inlined$runOnMain$1.L$0 = obj;
        return playerViewModel$publishPlayerPlaylist$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$publishPlayerPlaylist$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String playlistId;
        String title;
        m55.getCOROUTINE_SUSPENDED();
        PlayerPlaylistInfo playerPlaylistInfo = null;
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (this.$generation$inlined == this.this$0.w0) {
            String str = this.$userId$inlined;
            com.newleaf.app.android.victor.manager.l lVar = xxa.a;
            if (Intrinsics.b(str, lVar.A()) && Intrinsics.b(this.$sourceId$inlined, h.o(this.this$0))) {
                long j = this.$requestedAt$inlined;
                h hVar = this.this$0;
                if (j >= hVar.m) {
                    hVar.m = j;
                    mr6 mr6Var = hVar.g;
                    PlayerPlaylistInfo playerPlaylistInfo2 = this.$info$inlined;
                    if (playerPlaylistInfo2 != null) {
                        if (Boxing.boxBoolean((!lVar.h0() || (playlistId = playerPlaylistInfo2.getPlaylistId()) == null || StringsKt.V(playlistId) || (title = playerPlaylistInfo2.getTitle()) == null || StringsKt.V(title)) ? false : true).booleanValue()) {
                            playerPlaylistInfo = playerPlaylistInfo2;
                        }
                    }
                    mr6Var.setValue(playerPlaylistInfo);
                }
            }
        }
        return Unit.a;
    }
}
