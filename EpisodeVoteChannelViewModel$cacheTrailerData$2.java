package com.newleaf.app.android.victor.common.vote.v2;

import com.newleaf.app.android.victor.common.vote.PreviewBook;
import com.newleaf.app.android.victor.common.vote.VoteWinnerItemV2;
import com.newleaf.app.android.victor.database.NoticeSubscribeEntity;
import com.newleaf.app.android.victor.manager.l;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ofa;
import defpackage.ws1;
import defpackage.xxa;
import java.util.Iterator;
import java.util.List;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelViewModel$cacheTrailerData$2", f = "EpisodeVoteChannelViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class EpisodeVoteChannelViewModel$cacheTrailerData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<VoteWinnerItemV2> $list;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpisodeVoteChannelViewModel$cacheTrailerData$2(List<VoteWinnerItemV2> list, Continuation<? super EpisodeVoteChannelViewModel$cacheTrailerData$2> continuation) {
        super(2, continuation);
        this.$list = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EpisodeVoteChannelViewModel$cacheTrailerData$2(this.$list, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((EpisodeVoteChannelViewModel$cacheTrailerData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        Iterator<T> it = this.$list.iterator();
        while (it.hasNext()) {
            PreviewBook next_season_book = ((VoteWinnerItemV2) it.next()).getNext_season_book();
            if (next_season_book != null && next_season_book.getOnline_at() > 0) {
                NoticeSubscribeEntity noticeSubscribeEntity = new NoticeSubscribeEntity();
                noticeSubscribeEntity.setOnlineTimestamp(Boxing.boxLong(next_season_book.getOnline_at() * 1000));
                noticeSubscribeEntity.setBookName(next_season_book.getBook_title());
                noticeSubscribeEntity.setBookId(next_season_book.getBook_id());
                l lVar = xxa.a;
                noticeSubscribeEntity.setKey(lVar.z() + next_season_book.getBook_id());
                noticeSubscribeEntity.setBookTitle(next_season_book.getBook_title());
                noticeSubscribeEntity.setUserId(String.valueOf(lVar.z()));
                noticeSubscribeEntity.setRemindStatus(next_season_book.getSet_remind());
                noticeSubscribeEntity.setBookPic(next_season_book.getBook_pic());
                noticeSubscribeEntity.setBookType(next_season_book.getBook_type());
                String book_id = next_season_book.getBook_id();
                if (book_id != null) {
                    Lazy lazy = com.newleaf.app.android.victor.notice.a.d;
                    NoticeSubscribeEntity noticeSubscribeEntityC = ofa.s().c(book_id);
                    if (noticeSubscribeEntityC != null) {
                        noticeSubscribeEntity.setCouponStatus(noticeSubscribeEntityC.getCouponStatus());
                        noticeSubscribeEntity.setCouponsCount(noticeSubscribeEntityC.getCouponsCount());
                    }
                }
                Lazy lazy2 = com.newleaf.app.android.victor.notice.a.d;
                ofa.s().a(noticeSubscribeEntity);
            }
        }
        return Unit.a;
    }
}
