package com.newleaf.app.android.victor.player.ad.view;

import android.app.Activity;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.w;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.common.i;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteDialog;
import com.newleaf.app.android.victor.common.vote.v2.e;
import com.newleaf.app.android.victor.player.ad.CommonVideoCardData;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.UnlockModelBean;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.profile.store.EnterStoreBookData;
import defpackage.dx9;
import defpackage.j2b;
import defpackage.m55;
import defpackage.op0;
import defpackage.os6;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.ad.view.CommonVideoCardView$initView$3$1", f = "CommonVideoCardView.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, nl = {95}, s = {}, v = 2)
final class CommonVideoCardView$initView$3$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ EpisodeEntity $episodeEntity;
    final /* synthetic */ CommonVideoCardData $item;
    final /* synthetic */ h $viewModel;
    int label;
    final /* synthetic */ CommonVideoCardView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonVideoCardView$initView$3$1(CommonVideoCardData commonVideoCardData, EpisodeEntity episodeEntity, h hVar, CommonVideoCardView commonVideoCardView, Continuation<? super CommonVideoCardView$initView$3$1> continuation) {
        super(2, continuation);
        this.$item = commonVideoCardData;
        this.$episodeEntity = episodeEntity;
        this.$viewModel = hVar;
        this.this$0 = commonVideoCardView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonVideoCardView$initView$3$1(this.$item, this.$episodeEntity, this.$viewModel, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CommonVideoCardView$initView$3$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objA;
        UnlockModelBean unlockModelBean;
        UnlockModelBean unlockModelBean2;
        String chapter_id;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        int unlock_flow = 1;
        if (i2 == 0) {
            b.b(obj);
            CommonVideoCardData commonVideoCardData = this.$item;
            op0 op0Var = new op0(this.this$0, 16);
            this.label = 1;
            objA = e.a.a(commonVideoCardData, op0Var, this);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            objA = obj;
        }
        if (!((Boolean) objA).booleanValue()) {
            int i3 = (this.$item.getJumpType() == 2 && this.$item.getAppPage() == 1 && this.$episodeEntity != null) ? 102 : 0;
            CommonVideoCardData commonVideoCardData2 = this.$item;
            int i4 = commonVideoCardData2.getAppPage() == 3 ? 90014 : 0;
            StartPlay startPlay = this.$item.getStartPlay();
            String str = i3 > 0 ? "store_from_fast_pay" : "main_scene_shop";
            EpisodeEntity episodeEntity = this.$episodeEntity;
            EnterStoreBookData enterStoreBookData = episodeEntity != null ? new EnterStoreBookData(episodeEntity.getBook_id(), episodeEntity.getT_book_id(), episodeEntity.getChapter_id(), episodeEntity.getSerial_number()) : null;
            h hVar = this.$viewModel;
            if (hVar != null && (unlockModelBean2 = hVar.l1) != null) {
                unlock_flow = unlockModelBean2.getUnlock_flow();
            }
            int i5 = unlock_flow;
            h hVar2 = this.$viewModel;
            i.a(commonVideoCardData2, i4, null, null, 0, 0, 0, startPlay, null, "full_screen_card", "player", 0, 0, null, new dx9(i3, str, enterStoreBookData, i5, hVar2 != null ? hVar2.R0 : null, hVar2 != null ? hVar2.x1 : null, (hVar2 == null || (unlockModelBean = hVar2.l1) == null) ? -1 : unlockModelBean.getPay_mode()), "chap_play_scene", 29436);
            return Unit.a;
        }
        Activity activityD = os6.a.d();
        activityD.getClass();
        w supportFragmentManager = ((AppCompatActivity) activityD).getSupportFragmentManager();
        supportFragmentManager.getClass();
        CommonVideoCardData commonVideoCardData3 = this.$item;
        EpisodeEntity episodeEntity2 = this.$episodeEntity;
        EpisodeVoteDialog episodeVoteDialog = new EpisodeVoteDialog();
        Bundle bundle = new Bundle();
        Arguments arguments = new Arguments(false, null, null, 0, null, false, false, 0, 0, false, null, 0, 4095, null);
        String book_id = commonVideoCardData3.getBook_id();
        if (book_id == null) {
            book_id = "";
        }
        arguments.setBookId(book_id);
        if (episodeEntity2 == null || (chapter_id = episodeEntity2.getChapter_id()) == null) {
            chapter_id = "";
        }
        arguments.setChapId(chapter_id);
        arguments.setChapOrderId(episodeEntity2 != null ? episodeEntity2.getSerial_number() : 0);
        String voteId = commonVideoCardData3.getVoteId();
        arguments.setVoteId(voteId != null ? voteId : "");
        arguments.setFromPlayer(true);
        Unit unit = Unit.a;
        bundle.putParcelable("argument_extra", arguments);
        episodeVoteDialog.setArguments(bundle);
        episodeVoteDialog.D(supportFragmentManager);
        return Unit.a;
    }
}
