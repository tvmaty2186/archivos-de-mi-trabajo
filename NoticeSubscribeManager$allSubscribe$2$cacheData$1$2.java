package com.newleaf.app.android.victor.notice;

import android.app.Activity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.database.NoticeSubscribeEntity;
import com.newleaf.app.android.victor.dialog.bean.CommonCouponsBean;
import com.newleaf.app.android.victor.notice.bean.TrailerSubscribeResp;
import defpackage.bh7;
import defpackage.bia;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.o67;
import defpackage.ofa;
import defpackage.rea;
import defpackage.th1;
import defpackage.wd0;
import defpackage.ws1;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.notice.NoticeSubscribeManager$allSubscribe$2$cacheData$1$2", f = "NoticeSubscribeManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class NoticeSubscribeManager$allSubscribe$2$cacheData$1$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ BaseResp<TrailerSubscribeResp> $resp;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticeSubscribeManager$allSubscribe$2$cacheData$1$2(c cVar, BaseResp<TrailerSubscribeResp> baseResp, String str, Continuation<? super NoticeSubscribeManager$allSubscribe$2$cacheData$1$2> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$resp = baseResp;
        this.$bookId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NoticeSubscribeManager$allSubscribe$2$cacheData$1$2(this.this$0, this.$resp, this.$bookId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NoticeSubscribeManager$allSubscribe$2$cacheData$1$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String bookTitle;
        String bookPic;
        Long onlineTimestamp;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        Activity activity = this.this$0.b;
        rea.i(activity, activity.getString(R.string.successfully));
        int couponStatus = this.$resp.data.getCouponStatus();
        if (couponStatus == 0) {
            Lazy lazy = bia.b;
            bh7.u().c(5, this.$resp.data.getLeftDays(), this.$bookId);
        } else if (couponStatus == 1) {
            Lazy lazy2 = bia.b;
            bh7.u().c(8, this.$resp.data.getLeftDays(), this.$bookId);
        } else if (couponStatus == 2) {
            Lazy lazy3 = bia.b;
            bh7.u().c(6, this.$resp.data.getLeftDays(), this.$bookId);
        } else if (couponStatus == 3) {
            Lazy lazy4 = bia.b;
            bh7.u().c(7, this.$resp.data.getLeftDays(), this.$bookId);
        }
        if ((couponStatus == 2 || couponStatus == 3) && this.$resp.data.getReceivedCoupons() > 0) {
            Lazy lazy5 = a.d;
            NoticeSubscribeEntity noticeSubscribeEntityC = ofa.s().c(this.$bookId);
            if (noticeSubscribeEntityC != null) {
                noticeSubscribeEntityC.setCouponsValidCountdown(this.$resp.data.getCouponsValidCountdown());
            }
            long jCurrentTimeMillis = (noticeSubscribeEntityC == null || (onlineTimestamp = noticeSubscribeEntityC.getOnlineTimestamp()) == null) ? System.currentTimeMillis() : onlineTimestamp.longValue();
            if (noticeSubscribeEntityC != null) {
                noticeSubscribeEntityC.setCouponsCount(this.$resp.data.getReceivedCoupons());
            }
            CommonCouponsBean commonCouponsBean = new CommonCouponsBean(this.$bookId, noticeSubscribeEntityC != null ? noticeSubscribeEntityC.getBookType() : 0, jCurrentTimeMillis, (noticeSubscribeEntityC == null || (bookPic = noticeSubscribeEntityC.getBookPic()) == null) ? "" : bookPic, (noticeSubscribeEntityC == null || (bookTitle = noticeSubscribeEntityC.getBookTitle()) == null) ? "" : bookTitle, 0, this.$resp.data.getCouponsValidCountdown(), this.$resp.data.getReceivedCoupons());
            Activity activity2 = this.this$0.b;
            activity2.getClass();
            th1 th1Var = new th1(activity2, commonCouponsBean, this.this$0.a, "1");
            th1Var.p = new o67(this.this$0, 6);
            th1Var.show();
            com.newleaf.app.android.victor.report.kissreport.c.W(lt8.a, this.this$0.h(), this.this$0.g(), this.$bookId, "", Boxing.boxInt(0), "movie_ticket", (int) (this.$resp.data.getCouponsValidCountdown() / 86400), this.$resp.data.getReceivedCoupons(), "free_gift_get", "reserve", null, null, 0, null, 0, 31744);
        } else {
            wd0 wd0Var = this.this$0.c;
            if (wd0Var != null) {
                wd0Var.invoke(Boxing.boxBoolean(true));
            }
        }
        Lazy lazy6 = a.d;
        NoticeSubscribeEntity noticeSubscribeEntityC2 = ofa.s().c(this.$bookId);
        if (noticeSubscribeEntityC2 != null) {
            noticeSubscribeEntityC2.setCouponStatus(couponStatus);
        }
        NoticeSubscribeEntity noticeSubscribeEntityC3 = ofa.s().c(this.$bookId);
        if (noticeSubscribeEntityC3 != null) {
            noticeSubscribeEntityC3.setRemindStatus(1);
        }
        return Unit.a;
    }
}
