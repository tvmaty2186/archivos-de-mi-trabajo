package com.newleaf.app.android.victor.hall.discover.dialog;

import com.newleaf.app.android.victor.database.NoticeSubscribeEntity;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ofa;
import defpackage.ws1;
import defpackage.xxa;
import kotlin.Lazy;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.dialog.BookDetailDialog$Companion$cacheTrailerData$2", f = "BookDetailDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class BookDetailDialog$Companion$cacheTrailerData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ PlayletEntity $data;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookDetailDialog$Companion$cacheTrailerData$2(PlayletEntity playletEntity, Continuation<? super BookDetailDialog$Companion$cacheTrailerData$2> continuation) {
        super(2, continuation);
        this.$data = playletEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BookDetailDialog$Companion$cacheTrailerData$2(this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((BookDetailDialog$Companion$cacheTrailerData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        NoticeSubscribeEntity noticeSubscribeEntity = new NoticeSubscribeEntity();
        noticeSubscribeEntity.setOnlineTimestamp(Boxing.boxLong(this.$data.getOnline_at() * 1000));
        noticeSubscribeEntity.setBookName(this.$data.getBook_title());
        noticeSubscribeEntity.setBookId(this.$data.getBook_id());
        l lVar = xxa.a;
        noticeSubscribeEntity.setKey(lVar.z() + this.$data.getBook_id());
        noticeSubscribeEntity.setBookTitle(this.$data.getBook_title());
        noticeSubscribeEntity.setUserId(String.valueOf(lVar.z()));
        noticeSubscribeEntity.setRemindStatus(this.$data.getSet_remind());
        noticeSubscribeEntity.setBookPic(this.$data.getBook_pic());
        noticeSubscribeEntity.setBookType(this.$data.getBook_type());
        Lazy lazy = com.newleaf.app.android.victor.notice.a.d;
        NoticeSubscribeEntity noticeSubscribeEntityC = ofa.s().c(this.$data.getBook_id());
        if (noticeSubscribeEntityC != null) {
            noticeSubscribeEntity.setCouponStatus(noticeSubscribeEntityC.getCouponStatus());
            noticeSubscribeEntity.setCouponsCount(noticeSubscribeEntityC.getCouponsCount());
        }
        ofa.s().a(noticeSubscribeEntity);
        return Unit.a;
    }
}
