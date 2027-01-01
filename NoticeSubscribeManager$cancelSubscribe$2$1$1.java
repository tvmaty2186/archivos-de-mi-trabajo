package com.newleaf.app.android.victor.notice;

import android.app.Activity;
import com.newleaf.app.android.victor.database.NoticeSubscribeEntity;
import com.newleaf.app.android.victor.dialog.bean.CommonCouponsBean;
import com.newleaf.app.android.victor.notice.bean.GetTrailerCouponResp;
import defpackage.bh7;
import defpackage.bia;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.ofa;
import defpackage.th1;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.notice.NoticeSubscribeManager$cancelSubscribe$2$1$1", f = "NoticeSubscribeManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class NoticeSubscribeManager$cancelSubscribe$2$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ GetTrailerCouponResp $it;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticeSubscribeManager$cancelSubscribe$2$1$1(GetTrailerCouponResp getTrailerCouponResp, String str, c cVar, Continuation<? super NoticeSubscribeManager$cancelSubscribe$2$1$1> continuation) {
        super(2, continuation);
        this.$it = getTrailerCouponResp;
        this.$bookId = str;
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NoticeSubscribeManager$cancelSubscribe$2$1$1(this.$it, this.$bookId, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NoticeSubscribeManager$cancelSubscribe$2$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
        Lazy lazy = bia.b;
        bia biaVarU = bh7.u();
        boolean z = this.$it.getSetRemind() == 1;
        int couponStatus = this.$it.getCouponStatus();
        biaVarU.getClass();
        bh7.u().c(bia.d(couponStatus, z), this.$it.getLeftDays(), this.$bookId);
        Lazy lazy2 = a.d;
        NoticeSubscribeEntity noticeSubscribeEntityC = ofa.s().c(this.$bookId);
        if (noticeSubscribeEntityC != null) {
            noticeSubscribeEntityC.setCouponStatus(this.$it.getCouponStatus());
        }
        NoticeSubscribeEntity noticeSubscribeEntityC2 = ofa.s().c(this.$bookId);
        if (noticeSubscribeEntityC2 != null) {
            noticeSubscribeEntityC2.setCouponsValidCountdown(this.$it.getCouponsValidCountdown());
        }
        if (noticeSubscribeEntityC2 != null) {
            noticeSubscribeEntityC2.setCouponsCount(this.$it.getReceivedCoupons());
        }
        CommonCouponsBean commonCouponsBean = new CommonCouponsBean(this.$bookId, noticeSubscribeEntityC2 != null ? noticeSubscribeEntityC2.getBookType() : 0, (noticeSubscribeEntityC2 == null || (onlineTimestamp = noticeSubscribeEntityC2.getOnlineTimestamp()) == null) ? System.currentTimeMillis() : onlineTimestamp.longValue(), (noticeSubscribeEntityC2 == null || (bookPic = noticeSubscribeEntityC2.getBookPic()) == null) ? "" : bookPic, (noticeSubscribeEntityC2 == null || (bookTitle = noticeSubscribeEntityC2.getBookTitle()) == null) ? "" : bookTitle, 0, this.$it.getCouponsValidCountdown(), this.$it.getReceivedCoupons());
        Activity activity = this.this$0.b;
        activity.getClass();
        new th1(activity, commonCouponsBean, this.this$0.a, "1").show();
        com.newleaf.app.android.victor.report.kissreport.c.W(lt8.a, this.this$0.h(), this.this$0.g(), this.$bookId, "", Boxing.boxInt(0), "movie_ticket", (int) (this.$it.getCouponsValidCountdown() / 86400), this.$it.getReceivedCoupons(), "free_gift_get", "reserve", null, null, 0, null, 0, 31744);
        return Unit.a;
    }
}
