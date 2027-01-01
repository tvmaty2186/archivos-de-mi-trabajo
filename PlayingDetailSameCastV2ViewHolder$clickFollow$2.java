package com.newleaf.app.android.victor.hall.discover;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.player.bean.Cast;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.n3b;
import defpackage.p08;
import defpackage.sp4;
import defpackage.ws1;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.PlayingDetailSameCastV2ViewHolder$clickFollow$2", f = "PlayingDetailSameCastV2ViewHolder.kt", i = {}, l = {185}, m = "invokeSuspend", n = {}, nl = {184}, s = {}, v = 2)
final class PlayingDetailSameCastV2ViewHolder$clickFollow$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Cast $cast;
    int label;
    final /* synthetic */ p08 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayingDetailSameCastV2ViewHolder$clickFollow$2(Cast cast, p08 p08Var, Continuation<? super PlayingDetailSameCastV2ViewHolder$clickFollow$2> continuation) {
        super(2, continuation);
        this.$cast = cast;
        this.this$0 = p08Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayingDetailSameCastV2ViewHolder$clickFollow$2(this.$cast, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayingDetailSameCastV2ViewHolder$clickFollow$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        Object objW1;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            n3b n3bVar = (n3b) ji1.n(n3b.class);
            String actor_id = this.$cast.getActor_id();
            if (actor_id == null) {
                actor_id = "";
            }
            int iIs_follow = this.$cast.is_follow();
            this.label = 1;
            objW1 = n3bVar.W1(actor_id, iIs_follow, this);
            if (objW1 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            objW1 = obj;
        }
        if (!((BaseResp) objW1).isSuccess()) {
            throw new IOException();
        }
        sp4 sp4Var = this.this$0.b.q;
        BaseEpisodeEntity curEpisodeEntity = sp4Var != null ? sp4Var.getCurEpisodeEntity() : null;
        boolean z = this.$cast.is_follow() == 1;
        String actor_id2 = this.$cast.getActor_id();
        String str = actor_id2 == null ? "" : actor_id2;
        com.newleaf.app.android.victor.hall.foryou.viewmodel.g gVar = this.this$0.b;
        String str2 = gVar.o;
        String str3 = str2 == null ? "" : str2;
        String str4 = gVar.n;
        String str5 = Intrinsics.b(str2, "for_you") ? "foru_cast" : "player_cast";
        String book_id = curEpisodeEntity != null ? curEpisodeEntity.getBook_id() : null;
        String str6 = book_id == null ? "" : book_id;
        String chapter_id = curEpisodeEntity != null ? curEpisodeEntity.getChapter_id() : null;
        String str7 = chapter_id == null ? "" : chapter_id;
        int serial_number = curEpisodeEntity != null ? curEpisodeEntity.getSerial_number() : 0;
        String t_book_id = curEpisodeEntity != null ? curEpisodeEntity.getT_book_id() : null;
        com.newleaf.app.android.victor.actor.c.a(serial_number, curEpisodeEntity != null ? curEpisodeEntity.getVideo_type() : 0, str, str4, str3, str5, str6, str7, t_book_id == null ? "" : t_book_id, z);
        LiveEventBus.get(this.$cast.is_follow() == 1 ? EventBusConfigKt.EVENT_ACTOR_FOLLOW_CHANGE_ADD : EventBusConfigKt.EVENT_ACTOR_FOLLOW_CHANGE_DEL).post(this.$cast.getActor_id());
        return Unit.a;
    }
}
