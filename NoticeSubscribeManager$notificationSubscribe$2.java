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
@DebugMetadata(c = "com.newleaf.app.android.victor.notice.NoticeSubscribeManager$notificationSubscribe$2", f = "NoticeSubscribeManager.kt", i = {0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {692, 709, 775}, m = "invokeSuspend", n = {"autoReceiveCoupons", "scene", "resp", "data", "autoReceiveCoupons", "scene", "resp", "autoReceiveCoupons", "scene"}, nl = {691, 775, 780}, s = {"I$0", "I$1", "L$0", "L$1", "I$0", "I$1", "L$0", "I$0", "I$1"}, v = 2)
final class NoticeSubscribeManager$notificationSubscribe$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ c this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.notice.NoticeSubscribeManager$notificationSubscribe$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.notice.NoticeSubscribeManager$notificationSubscribe$2$2", f = "NoticeSubscribeManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bookId;
        final /* synthetic */ BaseResp<TrailerSubscribeResp> $resp;
        int label;
        final /* synthetic */ c this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(c cVar, BaseResp<TrailerSubscribeResp> baseResp, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = cVar;
            this.$resp = baseResp;
            this.$bookId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$resp, this.$bookId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
            rea.j(this.this$0.b.getString(R.string.successfully));
            int couponStatus = this.$resp.data.getCouponStatus();
            int i2 = 7;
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
                if (noticeSubscribeEntityC != null) {
                    noticeSubscribeEntityC.setCouponsCount(this.$resp.data.getReceivedCoupons());
                }
                CommonCouponsBean commonCouponsBean = new CommonCouponsBean(this.$bookId, noticeSubscribeEntityC != null ? noticeSubscribeEntityC.getBookType() : 0, (noticeSubscribeEntityC == null || (onlineTimestamp = noticeSubscribeEntityC.getOnlineTimestamp()) == null) ? System.currentTimeMillis() : onlineTimestamp.longValue(), (noticeSubscribeEntityC == null || (bookPic = noticeSubscribeEntityC.getBookPic()) == null) ? "" : bookPic, (noticeSubscribeEntityC == null || (bookTitle = noticeSubscribeEntityC.getBookTitle()) == null) ? "" : bookTitle, 0, this.$resp.data.getCouponsValidCountdown(), this.$resp.data.getReceivedCoupons());
                Activity activity = this.this$0.b;
                activity.getClass();
                th1 th1Var = new th1(activity, commonCouponsBean, this.this$0.a, "1");
                th1Var.p = new o67(this.this$0, i2);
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

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.notice.NoticeSubscribeManager$notificationSubscribe$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.notice.NoticeSubscribeManager$notificationSubscribe$2$3", f = "NoticeSubscribeManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseResp<TrailerSubscribeResp> $resp;
        int label;
        final /* synthetic */ c this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(c cVar, BaseResp<TrailerSubscribeResp> baseResp, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = cVar;
            this.$resp = baseResp;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$resp, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            wd0 wd0Var = this.this$0.c;
            if (wd0Var != null) {
                wd0Var.invoke(Boxing.boxBoolean(false));
            }
            rea.j(this.$resp.msg);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticeSubscribeManager$notificationSubscribe$2(c cVar, String str, Continuation<? super NoticeSubscribeManager$notificationSubscribe$2> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$bookId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NoticeSubscribeManager$notificationSubscribe$2(this.this$0, this.$bookId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NoticeSubscribeManager$notificationSubscribe$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d4, code lost:
    
        if (defpackage.ki1.S(r2, r6, r13) == r0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00f2, code lost:
    
        if (defpackage.ki1.S(r14, r3, r13) == r0) goto L39;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.notice.NoticeSubscribeManager$notificationSubscribe$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
