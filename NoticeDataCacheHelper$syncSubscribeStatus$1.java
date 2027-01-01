package com.newleaf.app.android.victor.notice;

import android.app.Activity;
import android.content.ContentResolver;
import android.provider.CalendarContract;
import com.newleaf.app.android.victor.database.NoticeDaoRepository;
import com.newleaf.app.android.victor.database.NoticeSubscribeEntity;
import defpackage.j2b;
import defpackage.m55;
import defpackage.os6;
import defpackage.ws1;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.notice.NoticeDataCacheHelper$syncSubscribeStatus$1", f = "NoticeDataCacheHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class NoticeDataCacheHelper$syncSubscribeStatus$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ NoticeSubscribeEntity $data;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticeDataCacheHelper$syncSubscribeStatus$1(NoticeSubscribeEntity noticeSubscribeEntity, Continuation<? super NoticeDataCacheHelper$syncSubscribeStatus$1> continuation) {
        super(2, continuation);
        this.$data = noticeSubscribeEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NoticeDataCacheHelper$syncSubscribeStatus$1(this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NoticeDataCacheHelper$syncSubscribeStatus$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        String bookId = this.$data.getBookId();
        int remindStatus = this.$data.getRemindStatus();
        if (remindStatus == 0) {
            NoticeDaoRepository companion = NoticeDaoRepository.INSTANCE.getInstance();
            bookId.getClass();
            NoticeSubscribeEntity noticeSubscribeEntityQueryNoticeWithBookId = companion.queryNoticeWithBookId(bookId);
            if (noticeSubscribeEntityQueryNoticeWithBookId != null) {
                Long calendarEventId = noticeSubscribeEntityQueryNoticeWithBookId.getCalendarEventId();
                if ((calendarEventId != null ? calendarEventId.longValue() : 0L) > 0) {
                    try {
                        Long calendarEventId2 = noticeSubscribeEntityQueryNoticeWithBookId.getCalendarEventId();
                        calendarEventId2.getClass();
                        long jLongValue = calendarEventId2.longValue();
                        Activity activityD = os6.a.d();
                        activityD.getClass();
                        ContentResolver contentResolver = activityD.getContentResolver();
                        contentResolver.getClass();
                        contentResolver.delete(CalendarContract.Events.CONTENT_URI, "(_id = ?)", new String[]{String.valueOf(jLongValue)});
                    } catch (Exception e) {
                        yz0.p("delete Calendar exception:", e);
                    }
                }
                NoticeDaoRepository.INSTANCE.getInstance().deleteNotice(noticeSubscribeEntityQueryNoticeWithBookId);
            }
        } else if (remindStatus == 1) {
            NoticeDaoRepository.Companion companion2 = NoticeDaoRepository.INSTANCE;
            NoticeDaoRepository companion3 = companion2.getInstance();
            bookId.getClass();
            if (companion3.queryNoticeWithBookId(bookId) == null) {
                this.$data.setNoticeType("1");
                companion2.getInstance().insertNotice(this.$data);
            }
        }
        return Unit.a;
    }
}
