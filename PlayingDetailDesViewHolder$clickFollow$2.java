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
import defpackage.sp4;
import defpackage.ws1;
import defpackage.wz7;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.PlayingDetailDesViewHolder$clickFollow$2", f = "PlayingDetailDesViewHolder.kt", i = {}, l = {352}, m = "invokeSuspend", n = {}, nl = {351}, s = {}, v = 2)
final class PlayingDetailDesViewHolder$clickFollow$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Cast $cast;
    int label;
    final /* synthetic */ wz7 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayingDetailDesViewHolder$clickFollow$2(Cast cast, wz7 wz7Var, Continuation<? super PlayingDetailDesViewHolder$clickFollow$2> continuation) {
        super(2, continuation);
        this.$cast = cast;
        this.this$0 = wz7Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayingDetailDesViewHolder$clickFollow$2(this.$cast, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayingDetailDesViewHolder$clickFollow$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        BaseEpisodeEntity curEpisodeEntity;
        BaseEpisodeEntity curEpisodeEntity2;
        String t_book_id;
        BaseEpisodeEntity curEpisodeEntity3;
        BaseEpisodeEntity curEpisodeEntity4;
        String chapter_id;
        String bookId;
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
            obj = n3bVar.W1(actor_id, iIs_follow, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        if (!((BaseResp) obj).isSuccess()) {
            throw new IOException();
        }
        int viewType = 0;
        boolean z = this.$cast.is_follow() == 1;
        String actor_id2 = this.$cast.getActor_id();
        String str = actor_id2 == null ? "" : actor_id2;
        String strL = this.this$0.b.l();
        sp4 sp4Var = this.this$0.b.l;
        String str2 = (sp4Var == null || (bookId = sp4Var.getBookId()) == null) ? "" : bookId;
        sp4 sp4Var2 = this.this$0.b.l;
        String str3 = (sp4Var2 == null || (curEpisodeEntity4 = sp4Var2.getCurEpisodeEntity()) == null || (chapter_id = curEpisodeEntity4.getChapter_id()) == null) ? "" : chapter_id;
        sp4 sp4Var3 = this.this$0.b.l;
        int serial_number = (sp4Var3 == null || (curEpisodeEntity3 = sp4Var3.getCurEpisodeEntity()) == null) ? 0 : curEpisodeEntity3.getSerial_number();
        sp4 sp4Var4 = this.this$0.b.l;
        String str4 = (sp4Var4 == null || (curEpisodeEntity2 = sp4Var4.getCurEpisodeEntity()) == null || (t_book_id = curEpisodeEntity2.getT_book_id()) == null) ? "" : t_book_id;
        sp4 sp4Var5 = this.this$0.b.l;
        if (sp4Var5 != null && (curEpisodeEntity = sp4Var5.getCurEpisodeEntity()) != null) {
            viewType = curEpisodeEntity.getViewType();
        }
        com.newleaf.app.android.victor.actor.c.a(serial_number, viewType, str, strL, "story_detail", "story_detail", str2, str3, str4, z);
        LiveEventBus.get(this.$cast.is_follow() == 1 ? EventBusConfigKt.EVENT_ACTOR_FOLLOW_CHANGE_ADD : EventBusConfigKt.EVENT_ACTOR_FOLLOW_CHANGE_DEL).post(this.$cast.getActor_id());
        return Unit.a;
    }
}
