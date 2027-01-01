package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.lifecycle.b;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.facebook.soloader.SoLoaderULError;
import com.facebook.soloader.b0;
import com.facebook.soloader.u;
import com.facebook.soloader.z;
import com.google.android.gms.internal.measurement.zznu;
import com.google.android.gms.internal.measurement.zzos;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SubScribeSuccessPopupInfo;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.dialog.SubscribeSuccessDialog$Companion$show$lambda$0$$inlined$withOnResumedTryCatch$1;
import com.newleaf.app.android.victor.login.LoginNewActivity;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.core.fid.Constants;
import io.bidmachine.BidToken;
import io.bidmachine.ExpirationListener;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;
import okio.ByteString;
import okio.internal.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class t57 implements q44, yo8, x35, tz6, w35, ExpirationListener, ycc {
    public static t57 b;
    public static final t57 c = new t57(1);
    public static final t57 d = new t57(3);
    public static boolean e;
    public final /* synthetic */ int a;

    public /* synthetic */ t57(int i2) {
        this.a = i2;
    }

    public static final boolean a(ul7 ul7Var) {
        ul7 ul7Var2 = a.e;
        ByteString byteStringSubstring$default = ul7Var.a;
        int iLastIndexOf$default = ByteString.lastIndexOf$default(byteStringSubstring$default, e.a, 0, 2, (Object) null);
        if (iLastIndexOf$default == -1) {
            iLastIndexOf$default = ByteString.lastIndexOf$default(ul7Var.a, e.b, 0, 2, (Object) null);
        }
        if (iLastIndexOf$default != -1) {
            byteStringSubstring$default = ByteString.substring$default(byteStringSubstring$default, iLastIndexOf$default + 1, 0, 2, null);
        } else if (ul7Var.f() != null && byteStringSubstring$default.size() == 2) {
            byteStringSubstring$default = ByteString.EMPTY;
        }
        return !d.o(byteStringSubstring$default.utf8(), ".class", true);
    }

    public static void e(Context context, String str, String str2, String str3, boolean z) {
        context.getClass();
        str.getClass();
        str3.getClass();
        Intent intent = new Intent(context, (Class<?>) LoginNewActivity.class);
        intent.putExtra("_pre_page_name", str);
        intent.putExtra("userScene", str2);
        intent.putExtra("sceneName", str3);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("needCheckPreLogin", z);
        context.startActivity(intent);
    }

    public static void g(Bundle bundle) {
        bundle.getClass();
        if (bundle.containsKey("enable_multiple_ads_per_unit") && Intrinsics.b(bundle.getString("enable_multiple_ads_per_unit"), "true")) {
            e = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0034 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:32:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0053  */
    public static void h(String str, int i2, SubscriptionCouponInfo subscriptionCouponInfo, ReportBean reportBean, String str2, String str3, String str4) {
        Integer chapterOrderId;
        String pageName;
        String sceneName;
        UserInfoDetail user_info;
        subscriptionCouponInfo.getClass();
        UserInfo userInfoB = xxa.a.B();
        Account account = (userInfoB == null || (user_info = userInfoB.getUser_info()) == null) ? null : user_info.getAccount();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (reportBean != null && (sceneName = reportBean.getSceneName()) != null) {
            if (StringsKt.V(sceneName)) {
                sceneName = null;
            }
            if (sceneName != null) {
                str2 = sceneName;
            } else if (str2 == null) {
                str2 = "";
            }
        } else if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("_scene_name", str2);
        if (reportBean != null && (pageName = reportBean.getPageName()) != null) {
            if (StringsKt.V(pageName)) {
                pageName = null;
            }
            if (pageName != null) {
                str3 = pageName;
            } else if (str3 == null) {
                str3 = "";
            }
        } else if (str3 == null) {
            str3 = "";
        }
        linkedHashMap.put("_page_name", str3);
        yz0.t(linkedHashMap, HandleInvocationsFromAdViewer.KEY_ACTION, str, i2, RequestParameters.POSITION);
        int iIntValue = 0;
        linkedHashMap.put("sub_type", Integer.valueOf(account != null ? account.getSub_type() : 0));
        linkedHashMap.put("sub_status", Integer.valueOf(account != null ? account.getSub_status() : 0));
        String pay_channel_type = subscriptionCouponInfo.getPay_channel_type();
        if (pay_channel_type == null) {
            pay_channel_type = "";
        }
        linkedHashMap.put("paychannel_type", pay_channel_type);
        String order_id = subscriptionCouponInfo.getOrder_id();
        if (order_id == null) {
            order_id = "";
        }
        linkedHashMap.put("_app_orderid", order_id);
        String merchant_order_id = subscriptionCouponInfo.getMerchant_order_id();
        if (merchant_order_id == null) {
            merchant_order_id = "";
        }
        linkedHashMap.put("merchant_order_id", merchant_order_id);
        String merchant_notify_order_id = subscriptionCouponInfo.getMerchant_notify_order_id();
        if (merchant_notify_order_id == null) {
            merchant_notify_order_id = "";
        }
        linkedHashMap.put("merchant_notify_order_id", merchant_notify_order_id);
        linkedHashMap.put("coupon_discount_off", Integer.valueOf(subscriptionCouponInfo.getDiscount_rate()));
        Integer pause_duration_day = subscriptionCouponInfo.getPause_duration_day();
        linkedHashMap.put("pause_period", Integer.valueOf(pause_duration_day != null ? pause_duration_day.intValue() : 0));
        String discount_amount = subscriptionCouponInfo.getDiscount_amount();
        if (discount_amount == null) {
            discount_amount = "";
        }
        linkedHashMap.put("discount_price", discount_amount);
        String amount = subscriptionCouponInfo.getAmount();
        if (amount == null) {
            amount = "";
        }
        linkedHashMap.put("original_price", amount);
        String currency_code = subscriptionCouponInfo.getCurrency_code();
        if (currency_code == null) {
            currency_code = "";
        }
        linkedHashMap.put("currency_type", currency_code);
        String bookId = reportBean != null ? reportBean.getBookId() : null;
        if (bookId == null) {
            bookId = "";
        }
        linkedHashMap.put("_story_id", bookId);
        String chapterId = reportBean != null ? reportBean.getChapterId() : null;
        if (chapterId == null) {
            chapterId = "";
        }
        linkedHashMap.put("_chap_id", chapterId);
        if (reportBean != null && (chapterOrderId = reportBean.getChapterOrderId()) != null) {
            iIntValue = chapterOrderId.intValue();
        }
        linkedHashMap.put("_chap_order_id", Integer.valueOf(iIntValue));
        if (str.equals("early_restore_failed")) {
            if (str4 == null) {
                str4 = "";
            }
            linkedHashMap.put("early_restore_failed_reason", str4);
        }
        lt8.a.I("m_custom_event", "resume_subscription_stat", linkedHashMap);
    }

    public static /* synthetic */ void i(String str, int i2, SubscriptionCouponInfo subscriptionCouponInfo, ReportBean reportBean, String str2, String str3, int i3) {
        if ((i3 & 16) != 0) {
            str2 = null;
        }
        if ((i3 & 32) != 0) {
            str3 = null;
        }
        h(str, i2, subscriptionCouponInfo, reportBean, str2, str3, null);
    }

    public static Intent j(FragmentActivity fragmentActivity, String str, String str2) {
        int i2 = LoginNewActivity.L;
        Intent intent = new Intent(fragmentActivity, (Class<?>) LoginNewActivity.class);
        intent.putExtra("_pre_page_name", str);
        intent.putExtra("userScene", str2);
        intent.putExtra("sceneName", "main_scene");
        return intent;
    }

    public static boolean k() {
        boolean zBooleanValue;
        try {
            Method declaredMethod = Class.forName("com.google.android.gms.ads.internal.adaptersettings.AdapterSettings").getDeclaredMethod(Constants.GET_INSTANCE, null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            Method declaredMethod2 = objInvoke.getClass().getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
            declaredMethod2.setAccessible(true);
            Object objInvoke2 = declaredMethod2.invoke(objInvoke, "adapter:mintegral_android_restrict_multiple_ads", Boolean.FALSE);
            objInvoke2.getClass();
            zBooleanValue = ((Boolean) objInvoke2).booleanValue();
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | NullPointerException | InvocationTargetException unused) {
            zBooleanValue = false;
        }
        return zBooleanValue || e;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002f  */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0081  */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0019 A[DONT_INVERT] */
    public static void l(Context context, String str, String str2, String str3, String str4, Integer num, String str5, String str6, SubScribeSuccessPopupInfo subScribeSuccessPopupInfo, w wVar, DialogInterface.OnDismissListener onDismissListener) {
        Activity activityB;
        AppCompatActivity appCompatActivity;
        boolean z;
        context.getClass();
        boolean z2 = context instanceof Activity;
        if (z2) {
            Activity activity = (Activity) context;
            if (!activity.isDestroyed() && !activity.isFinishing()) {
                if (wVar != null) {
                    if (subScribeSuccessPopupInfo != null) {
                        if (onDismissListener != null) {
                            onDismissListener.onDismiss(null);
                        }
                        rv.S("SubscribeSuccessDialog", "show  popupInfo = null -> Listener.onDismiss");
                        return;
                    }
                    activityB = com.newleaf.app.android.victor.common.a.b(context);
                    if (activityB instanceof AppCompatActivity) {
                        appCompatActivity = (AppCompatActivity) activityB;
                    } else {
                        appCompatActivity = null;
                    }
                    if (appCompatActivity != null) {
                        ki1.C(b.a(appCompatActivity), null, null, new SubscribeSuccessDialog$Companion$show$lambda$0$$inlined$withOnResumedTryCatch$1(appCompatActivity, null, wVar, onDismissListener, str, str2, str3, str4, num, str5, str6, subScribeSuccessPopupInfo), 3);
                        return;
                    }
                    return;
                }
            }
        } else if (wVar != null) {
            if (subScribeSuccessPopupInfo != null) {
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(null);
                }
                rv.S("SubscribeSuccessDialog", "show  popupInfo = null -> Listener.onDismiss");
                return;
            }
            activityB = com.newleaf.app.android.victor.common.a.b(context);
            if (activityB instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) activityB;
            } else {
                appCompatActivity = null;
            }
            if (appCompatActivity != null) {
                ki1.C(b.a(appCompatActivity), null, null, new SubscribeSuccessDialog$Companion$show$lambda$0$$inlined$withOnResumedTryCatch$1(appCompatActivity, null, wVar, onDismissListener, str, str2, str3, str4, num, str5, str6, subScribeSuccessPopupInfo), 3);
                return;
            }
            return;
        }
        if (z2) {
            Activity activity2 = (Activity) context;
            if (activity2.isDestroyed() || activity2.isFinishing()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        rv.S("SubscribeSuccessDialog", "show  context.isInvalidContext=" + z + "  manager=" + (wVar == null));
    }

    @Override // defpackage.q44
    public Object apply(Object obj) {
        return Long.valueOf(((AtomicLong) obj).get());
    }

    public float b(float f, float f2) {
        return 1.0f;
    }

    @Override // defpackage.yo8
    public boolean c(UnsatisfiedLinkError unsatisfiedLinkError, u[] uVarArr) {
        if (!(unsatisfiedLinkError instanceof SoLoaderULError)) {
            return false;
        }
        Log.e("SoLoader", "Checking /data/data missing libraries.");
        boolean z = false;
        for (u uVar : uVarArr) {
            if ((uVar instanceof b0) && !(uVar instanceof com.facebook.soloader.b)) {
                b0 b0Var = (b0) uVar;
                try {
                    for (z zVar : b0Var.f()) {
                        File file = new File(b0Var.a, zVar.a);
                        if (!file.exists()) {
                            file = null;
                        }
                        if (file == null) {
                            Log.e("SoLoader", "Missing " + zVar.a + " from " + b0Var.b() + ", will force prepare.");
                            b0Var.d(2);
                            z = true;
                            break;
                        }
                    }
                } catch (Exception e2) {
                    Log.e("SoLoader", "Encountered an exception while recovering from /data/data failure ", e2);
                    return false;
                }
            }
        }
        if (z) {
            Log.e("SoLoader", "Successfully recovered from /data/data disk failure.");
            return true;
        }
        Log.e("SoLoader", "No libraries missing from unpacking so paths while recovering /data/data failure");
        return false;
    }

    public fw2 d(mv2 mv2Var) {
        e43 e43Var = new e43(mv2Var.a, mv2Var.c, mv2Var.b, mv2Var.f3669h);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        long j = mv2Var.f;
        long j2 = mv2Var.e;
        long j3 = mv2Var.d;
        mr0 mr0Var = new mr0();
        mr0Var.a = j2;
        mr0Var.b = j3;
        return new fw2(e43Var, mv2Var.g, mr0Var, mv2Var.f3670i, mv2Var.f3669h, executorServiceNewSingleThreadExecutor);
    }

    @Override // io.bidmachine.ExpirationListener
    public void onExpired(Object obj) {
        BidToken bidToken = (BidToken) obj;
        az5.b("BidTokenManager", new z5c(bidToken, 1));
        io.bidmachine.u.c(bidToken.getId());
        bidToken.destroyAdRequest();
    }

    @Override // defpackage.tz6
    public boolean v() {
        return true;
    }

    @Override // defpackage.ycc
    public Object zza() {
        switch (this.a) {
            case 19:
                return zznu.zzbe();
            case 20:
                return Long.valueOf(zznu.zzaz());
            case 21:
                return Integer.valueOf((int) zznu.zzi());
            default:
                return Boolean.valueOf(zzos.zza());
        }
    }

    @Override // defpackage.tz6
    public void shutdown() {
    }
}
