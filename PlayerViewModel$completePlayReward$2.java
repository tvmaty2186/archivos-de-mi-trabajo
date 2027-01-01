package com.newleaf.app.android.victor.player.view;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.player.bean.CompletePlayRewardResp;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.n3b;
import defpackage.qp;
import defpackage.ws1;
import defpackage.xxa;
import defpackage.zy5;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$completePlayReward$2", f = "PlayerViewModel.kt", i = {}, l = {3162}, m = "invokeSuspend", n = {}, nl = {3163}, s = {}, v = 2)
final class PlayerViewModel$completePlayReward$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$completePlayReward$2(h hVar, Continuation<? super PlayerViewModel$completePlayReward$2> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerViewModel$completePlayReward$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$completePlayReward$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String book_id;
        Object objL0;
        String book_id2;
        String t_book_id;
        String chapter_id;
        String book_id3;
        UserInfo userInfoB;
        UserInfoDetail user_info;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            n3b n3bVarC = qp.c();
            n3bVarC.getClass();
            PlayletEntity playletEntity = this.this$0.E;
            if (playletEntity == null || (book_id = playletEntity.getBook_id()) == null) {
                book_id = "";
            }
            this.label = 1;
            objL0 = n3bVarC.l0(0, 0, book_id, this);
            if (objL0 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            objL0 = obj;
        }
        BaseResp baseResp = (BaseResp) objL0;
        zy5.a.f("PlayDate", "complete play reward result==>" + baseResp);
        h hVar = this.this$0;
        LinkedHashMap linkedHashMap = hVar.Z1;
        PlayletEntity playletEntity2 = hVar.E;
        if (playletEntity2 == null || (book_id2 = playletEntity2.getBook_id()) == null) {
            book_id2 = "";
        }
        linkedHashMap.put(book_id2, baseResp);
        if (baseResp.isResponceOk()) {
            Account account = ((CompletePlayRewardResp) baseResp.data).getAccount();
            if (account != null && (userInfoB = xxa.a.B()) != null && (user_info = userInfoB.getUser_info()) != null) {
                user_info.setCoins(account.getCoins());
                user_info.setBonus(account.getBonus());
                Account account2 = user_info.getAccount();
                if (account2 != null) {
                    account2.setCoins(account.getCoins());
                    account2.setBonus(account.getBonus());
                }
            }
            if (((CompletePlayRewardResp) baseResp.data).getReceivedBonus() > 0) {
                com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                EpisodeEntity episodeEntity = this.this$0.F;
                String str = (episodeEntity == null || (book_id3 = episodeEntity.getBook_id()) == null) ? "" : book_id3;
                EpisodeEntity episodeEntity2 = this.this$0.F;
                String str2 = (episodeEntity2 == null || (chapter_id = episodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
                EpisodeEntity episodeEntity3 = this.this$0.F;
                Integer numBoxInt = Boxing.boxInt(episodeEntity3 != null ? episodeEntity3.getSerial_number() : 0);
                Integer numBoxInt2 = Boxing.boxInt(((CompletePlayRewardResp) baseResp.data).getReceivedBonus());
                Integer numBoxInt3 = Boxing.boxInt(xxa.a.g());
                EpisodeEntity episodeEntity4 = this.this$0.F;
                cVar.O("chap_play_scene", "player", str, str2, numBoxInt, "vc_02", numBoxInt2, numBoxInt3, "finish_play_get", (episodeEntity4 == null || (t_book_id = episodeEntity4.getT_book_id()) == null) ? "" : t_book_id, (13312 & 1024) != 0 ? null : null, (13312 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : this.this$0.R0, (13312 & 4096) != 0 ? "" : null, (13312 & 8192) != 0 ? "" : null, (13312 & 16384) != 0 ? "" : null);
            }
        }
        return Unit.a;
    }
}
