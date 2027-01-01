package com.newleaf.app.android.victor.notice;

import android.app.Activity;
import android.os.Build;
import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.database.NoticeSubscribeEntity;
import com.newleaf.app.android.victor.dialog.bean.CommonCouponsBean;
import com.newleaf.app.android.victor.notice.bean.GetTrailerCouponResp;
import defpackage.abc;
import defpackage.b46;
import defpackage.cd1;
import defpackage.fp4;
import defpackage.j2b;
import defpackage.j91;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.m55;
import defpackage.n3b;
import defpackage.n67;
import defpackage.o67;
import defpackage.ofa;
import defpackage.os6;
import defpackage.ow2;
import defpackage.p67;
import defpackage.pa2;
import defpackage.pq1;
import defpackage.q67;
import defpackage.qp;
import defpackage.r87;
import defpackage.s67;
import defpackage.so7;
import defpackage.th1;
import defpackage.tv;
import defpackage.u82;
import defpackage.wd0;
import defpackage.y87;
import defpackage.yg4;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c implements fp4 {
    public static final b e = new b();
    public static final ConcurrentHashMap.KeySetView f = ConcurrentHashMap.newKeySet();
    public final int a;
    public final Activity b = os6.a.d();
    public wd0 c;
    public wd0 d;

    public c(int i2) {
        this.a = i2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object b(c cVar, String str, ContinuationImpl continuationImpl) {
        NoticeSubscribeManager$getTrailerCoupons$1 noticeSubscribeManager$getTrailerCoupons$1;
        int i2;
        cVar.getClass();
        if (continuationImpl instanceof NoticeSubscribeManager$getTrailerCoupons$1) {
            noticeSubscribeManager$getTrailerCoupons$1 = (NoticeSubscribeManager$getTrailerCoupons$1) continuationImpl;
            int i3 = noticeSubscribeManager$getTrailerCoupons$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                noticeSubscribeManager$getTrailerCoupons$1.label = i3 - Integer.MIN_VALUE;
            } else {
                noticeSubscribeManager$getTrailerCoupons$1 = new NoticeSubscribeManager$getTrailerCoupons$1(cVar, continuationImpl);
            }
        } else {
            noticeSubscribeManager$getTrailerCoupons$1 = new NoticeSubscribeManager$getTrailerCoupons$1(cVar, continuationImpl);
        }
        Object objP = noticeSubscribeManager$getTrailerCoupons$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = noticeSubscribeManager$getTrailerCoupons$1.label;
        if (i4 == 0) {
            kotlin.b.b(objP);
            i2 = cVar.a == 6 ? 0 : 1;
            n3b n3bVarC = qp.c();
            noticeSubscribeManager$getTrailerCoupons$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            noticeSubscribeManager$getTrailerCoupons$1.I$0 = i2;
            noticeSubscribeManager$getTrailerCoupons$1.label = 1;
            objP = n3bVarC.P(str, i2, noticeSubscribeManager$getTrailerCoupons$1);
            if (objP != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objP);
            return null;
        }
        i2 = noticeSubscribeManager$getTrailerCoupons$1.I$0;
        str = (String) noticeSubscribeManager$getTrailerCoupons$1.L$0;
        kotlin.b.b(objP);
        BaseResp baseResp = (BaseResp) objP;
        if (baseResp.isResponceOk()) {
            Object data = baseResp.getData();
            ((GetTrailerCouponResp) data).setSetRemind(i2);
            return data;
        }
        pa2 pa2Var = ow2.a;
        yg4 yg4Var = b46.a;
        NoticeSubscribeManager$getTrailerCoupons$4 noticeSubscribeManager$getTrailerCoupons$4 = new NoticeSubscribeManager$getTrailerCoupons$4(baseResp, null);
        noticeSubscribeManager$getTrailerCoupons$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
        noticeSubscribeManager$getTrailerCoupons$1.L$1 = SpillingKt.nullOutSpilledVariable(baseResp);
        noticeSubscribeManager$getTrailerCoupons$1.I$0 = i2;
        noticeSubscribeManager$getTrailerCoupons$1.label = 2;
        if (ki1.S(yg4Var, noticeSubscribeManager$getTrailerCoupons$4, noticeSubscribeManager$getTrailerCoupons$1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return null;
    }

    public static String i(String str) {
        str.getClass();
        Lazy lazy = a.d;
        NoticeSubscribeEntity noticeSubscribeEntityC = ofa.s().c(str);
        if (noticeSubscribeEntityC != null && noticeSubscribeEntityC.getRemindStatus() == 1) {
            int couponStatus = noticeSubscribeEntityC.getCouponStatus();
            if (couponStatus == 0) {
                return "reserved";
            }
            if (couponStatus == 1) {
                return "get_coupons";
            }
            if (couponStatus != 2) {
                return couponStatus != 3 ? "" : "done";
            }
            return "get_tomorrow";
        }
        Integer numValueOf = noticeSubscribeEntityC != null ? Integer.valueOf(noticeSubscribeEntityC.getCouponStatus()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            return "remind_me";
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            return "show_in_turn";
        }
        if (numValueOf != null && numValueOf.intValue() == 2) {
            return "remind_me";
        }
        return (numValueOf != null && numValueOf.intValue() == 3) ? "remind_me" : "";
    }

    public static wd0 s(String str, Function1 function1) {
        return new wd0(new AtomicBoolean(false), 19, str, function1);
    }

    public final void c(String str) {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, "api/video/user/setPreviewRemindMe", new NoticeSubscribeManager$allSubscribe$1(this, null), new NoticeSubscribeManager$allSubscribe$2(this, str, null));
    }

    public final boolean d() {
        Activity activity = this.b;
        if (activity == null) {
            return false;
        }
        return r87.a(new y87(activity).b);
    }

    public final void e(String str, Integer num, Function1 function1) {
        String str2;
        String str3;
        String bookPic;
        String bookTitle;
        Long onlineTimestamp;
        str.getClass();
        if ((num == null || num.intValue() != 1) && ((num == null || num.intValue() != 2) && (num == null || num.intValue() != 3))) {
            if (f.add(str)) {
                this.d = s(str, function1);
                f(str);
                return;
            } else {
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                    return;
                }
                return;
            }
        }
        int iIntValue = num.intValue();
        int i2 = this.a;
        if (iIntValue == 1) {
            if (5 != i2) {
                str2 = str;
                lt8.a.i(h(), g(), "remind", j(), str2, "get_coupons");
            } else {
                str2 = str;
            }
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.c(null, "api/video/hall/getPreviewRemindCoupons", new NoticeSubscribeManager$cancelSubscribe$1(null), new NoticeSubscribeManager$cancelSubscribe$2(this, str2, null));
            return;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3 && 5 != i2) {
                lt8.a.i(h(), g(), "remind", j(), str, "done");
                return;
            }
            return;
        }
        if (5 != i2) {
            str3 = str;
            lt8.a.i(h(), g(), "remind", j(), str3, "get_tomorrow");
        } else {
            str3 = str;
        }
        Lazy lazy2 = a.d;
        NoticeSubscribeEntity noticeSubscribeEntityC = ofa.s().c(str3);
        long jCurrentTimeMillis = (noticeSubscribeEntityC == null || (onlineTimestamp = noticeSubscribeEntityC.getOnlineTimestamp()) == null) ? System.currentTimeMillis() : onlineTimestamp.longValue();
        int bookType = noticeSubscribeEntityC != null ? noticeSubscribeEntityC.getBookType() : 0;
        String str4 = "";
        if (noticeSubscribeEntityC == null || (bookPic = noticeSubscribeEntityC.getBookPic()) == null) {
            bookPic = "";
        }
        if (noticeSubscribeEntityC != null && (bookTitle = noticeSubscribeEntityC.getBookTitle()) != null) {
            str4 = bookTitle;
        }
        CommonCouponsBean commonCouponsBean = new CommonCouponsBean(str, bookType, jCurrentTimeMillis, bookPic, str4, 0, noticeSubscribeEntityC != null ? noticeSubscribeEntityC.getCouponsValidCountdown() : (System.currentTimeMillis() - jCurrentTimeMillis) / 1000, noticeSubscribeEntityC != null ? noticeSubscribeEntityC.getCouponsCount() : 0);
        Activity activity = this.b;
        activity.getClass();
        new th1(activity, commonCouponsBean, i2, "2").show();
    }

    public final void f(String str) {
        String str2;
        if (5 != this.a) {
            str2 = str;
            lt8.a.i(h(), g(), "cancel_remind", j(), str2, "reserved");
        } else {
            str2 = str;
        }
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new NoticeSubscribeManager$cancelSubscribeDirectly$1(str2, this, null));
    }

    public final String g() {
        switch (this.a) {
            case 1:
            case 3:
            case 4:
                return "discover";
            case 2:
            case 5:
                return "player";
            case 6:
                return "for_you";
            case 7:
                return "my_vip";
            case 8:
                return "sub_cancel";
            case 9:
                return "store";
            case 10:
                return "earn_rewards";
            case 11:
                return Intrinsics.b(lt8.a.a, "discover") ? "discover" : "ranking_vote_page";
            default:
                return "";
        }
    }

    public final String h() {
        switch (this.a) {
            case 1:
            case 3:
            case 4:
            case 6:
                return "main_scene";
            case 2:
            case 5:
                return "chap_play_scene";
            default:
                return "main_scene";
        }
    }

    public final String j() {
        switch (this.a) {
            case 1:
                return "banner";
            case 2:
                return "player";
            case 3:
            case 7:
            case 8:
            case 9:
            case 10:
                return "story_detail";
            case 4:
                return "trailer_shelf";
            case 5:
                return "player_exit";
            case 6:
                return "for_you";
            case 11:
                return "vote";
            default:
                return "";
        }
    }

    public final void k(String str, Function1 function1) {
        String str2;
        str.getClass();
        if (!f.add(str)) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        int i2 = this.a;
        if (5 != i2) {
            str2 = str;
            lt8.a.i(h(), g(), "remind", j(), str2, i(str));
        } else {
            str2 = str;
        }
        this.c = s(str2, function1);
        if (d() && l()) {
            c(str2);
            return;
        }
        boolean zD = d();
        Activity activity = this.b;
        if (zD) {
            abc.I(activity);
            o(str2);
            return;
        }
        if (l()) {
            c(str2);
            return;
        }
        Lazy lazy = a.d;
        NoticeSubscribeEntity noticeSubscribeEntityC = ofa.s().c(str2);
        int couponStatus = noticeSubscribeEntityC != null ? noticeSubscribeEntityC.getCouponStatus() : 0;
        activity.getClass();
        n67 n67Var = new n67(activity, 3, i2, couponStatus);
        n67Var.m = new p67(this, str2, n67Var, 3);
        n67Var.l = new p67(this, str2, n67Var, 4);
        n67Var.n = new o67(this, 4);
        n67Var.show();
    }

    public final boolean l() {
        Activity activity = this.b;
        return activity != null && pq1.checkSelfPermission(activity, "android.permission.WRITE_CALENDAR") == 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(String str, ContinuationImpl continuationImpl) throws Throwable {
        NoticeSubscribeManager$hasSubscribeAsync$1 noticeSubscribeManager$hasSubscribeAsync$1;
        if (continuationImpl instanceof NoticeSubscribeManager$hasSubscribeAsync$1) {
            noticeSubscribeManager$hasSubscribeAsync$1 = (NoticeSubscribeManager$hasSubscribeAsync$1) continuationImpl;
            int i2 = noticeSubscribeManager$hasSubscribeAsync$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                noticeSubscribeManager$hasSubscribeAsync$1.label = i2 - Integer.MIN_VALUE;
            } else {
                noticeSubscribeManager$hasSubscribeAsync$1 = new NoticeSubscribeManager$hasSubscribeAsync$1(this, continuationImpl);
            }
        } else {
            noticeSubscribeManager$hasSubscribeAsync$1 = new NoticeSubscribeManager$hasSubscribeAsync$1(this, continuationImpl);
        }
        Object objS = noticeSubscribeManager$hasSubscribeAsync$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = noticeSubscribeManager$hasSubscribeAsync$1.label;
        try {
            if (i3 == 0) {
                kotlin.b.b(objS);
                pa2 pa2Var = ow2.a;
                u82 u82Var = u82.b;
                NoticeSubscribeManager$hasSubscribeAsync$2 noticeSubscribeManager$hasSubscribeAsync$2 = new NoticeSubscribeManager$hasSubscribeAsync$2(this, str, null);
                noticeSubscribeManager$hasSubscribeAsync$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                noticeSubscribeManager$hasSubscribeAsync$1.label = 1;
                objS = ki1.S(u82Var, noticeSubscribeManager$hasSubscribeAsync$2, noticeSubscribeManager$hasSubscribeAsync$1);
                if (objS == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(objS);
            }
            return (Boolean) objS;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void n(String str) {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, "api/video/book/addBookCollect", new NoticeSubscribeManager$likeBook$1(null), new NoticeSubscribeManager$likeBook$2(str, this, null));
    }

    public final void o(String str) {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, "api/video/user/setPreviewRemindMe", new NoticeSubscribeManager$notificationSubscribe$1(this, null), new NoticeSubscribeManager$notificationSubscribe$2(this, str, null));
    }

    public final void p(String str, Function1 function1) {
        String str2;
        str.getClass();
        if (!f.add(str)) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        int i2 = 5;
        int i3 = this.a;
        if (5 != i3) {
            str2 = str;
            lt8.a.i(h(), g(), "remind", j(), str2, i(str));
        } else {
            str2 = str;
        }
        this.c = s(str2, function1);
        if (d()) {
            o(str2);
            return;
        }
        Lazy lazy = a.d;
        NoticeSubscribeEntity noticeSubscribeEntityC = ofa.s().c(str2);
        int couponStatus = noticeSubscribeEntityC != null ? noticeSubscribeEntityC.getCouponStatus() : 0;
        Activity activity = this.b;
        activity.getClass();
        n67 n67Var = new n67(activity, 1, i3, couponStatus);
        n67Var.l = new p67(this, str2, n67Var, 5);
        n67Var.o = new q67(this, str2, 1);
        n67Var.n = new o67(this, i2);
        n67Var.show();
    }

    public final void q(Function1 function1) {
        List listI = cd1.i("android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR");
        Activity activity = this.b;
        activity.getClass();
        so7 so7VarD0 = tv.E((AppCompatActivity) activity).d0(listI);
        so7VarD0.p = new s67(this, 0);
        so7VarD0.f(new j91(21, function1));
    }

    public final void r(Function1 function1) {
        Activity activity = this.b;
        activity.getClass();
        so7 so7VarE0 = tv.E((AppCompatActivity) activity).e0("android.permission.POST_NOTIFICATIONS");
        if (Build.VERSION.SDK_INT >= 33) {
            so7VarE0.p = new s67(this, 1);
        } else {
            so7VarE0.o = new s67(this, 2);
        }
        so7VarE0.f(new j91(22, function1));
    }
}
