package defpackage;

import android.content.Intent;
import android.os.Process;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.bean.ClientToken;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.common.WebActivity;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.newleaf.app.android.victor.share.ui.a;
import com.newleaf.app.android.victor.util.SBUtil;
import com.tiktok.open.sdk.auth.constants.Keys;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Lazy;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class vmb {
    public final WeakReference a;
    public final /* synthetic */ WebActivity b;

    public vmb(WebActivity webActivity, WebActivity webActivity2) {
        this.b = webActivity;
        this.a = new WeakReference(webActivity2);
    }

    @JavascriptInterface
    public final void backToApp() {
        WebActivity webActivity;
        WeakReference weakReference = this.a;
        if (weakReference == null || (webActivity = (WebActivity) weakReference.get()) == null) {
            return;
        }
        webActivity.finish();
    }

    @JavascriptInterface
    public final void getCredentials(@NotNull String str) {
        String strEncryptSrc;
        WebActivity webActivity;
        str.getClass();
        Lazy lazy = gx.a;
        ClientToken clientToken = new ClientToken(null, null, null, null, null, null, null, null, null, null, null, 0, null, null, 16383, null);
        l lVar = xxa.a;
        long jZ = lVar.z();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        String strV = lVar.v();
        AppConstants appConstants = AppConstants.INSTANCE;
        clientToken.setVer(appConstants.getVER());
        clientToken.setUid(Long.valueOf(jZ));
        clientToken.setTime(Integer.valueOf(iCurrentTimeMillis));
        clientToken.setSign(e94.C(strV + "&" + jZ + "&" + iCurrentTimeMillis + "&" + appConstants.getVER()));
        clientToken.setSession(lVar.v());
        clientToken.setChannelId(AppConstants.CHANNEL_ID);
        clientToken.setClientVer((String) gx.b.getValue());
        clientToken.setLang(r32.s());
        clientToken.setApiVersion(AppConstants.API_VERSION);
        clientToken.setDevId(gx.g());
        clientToken.setDevModel(gx.h());
        clientToken.setSid(lVar.w());
        clientToken.setProcessId(String.valueOf(Process.myPid()));
        try {
            strEncryptSrc = SBUtil.encryptSrc(qc4.a.toJson(clientToken), SBUtil.PRIVATE_KEY_OLD_VERSION);
        } catch (Exception e) {
            e.printStackTrace();
            strEncryptSrc = "";
        }
        String json = qc4.a.toJson(k5c.m("trigger", str, "credentials", strEncryptSrc != null ? strEncryptSrc : ""));
        WeakReference weakReference = this.a;
        if (weakReference == null || (webActivity = (WebActivity) weakReference.get()) == null) {
            return;
        }
        webActivity.runOnUiThread(new tmb(webActivity, json, 3));
    }

    @JavascriptInterface
    public final void getUserInfo(@NotNull String str) {
        WebActivity webActivity;
        str.getClass();
        l lVar = xxa.a;
        long jZ = lVar.z();
        HashMap mapL = qub.l("trigger", str);
        if (jZ <= 0) {
            jZ = lVar.f;
        }
        mapL.put("uid", Long.valueOf(jZ));
        mapL.put("clientVer", gx.f());
        mapL.put("devModel", gx.h());
        mapL.put(Keys.WebAuth.QUERY_LANGUAGE, r32.s());
        mapL.put("channelId", AppConstants.CHANNEL_ID);
        String json = qc4.a.toJson(mapL);
        json.getClass();
        WeakReference weakReference = this.a;
        if (weakReference == null || (webActivity = (WebActivity) weakReference.get()) == null) {
            return;
        }
        webActivity.runOnUiThread(new tmb(webActivity, json, 2));
    }

    @JavascriptInterface
    public final void goToFeedback(@NotNull String str) {
        WebActivity webActivity;
        str.getClass();
        WeakReference weakReference = this.a;
        if (weakReference == null || (webActivity = (WebActivity) weakReference.get()) == null) {
            return;
        }
        webActivity.runOnUiThread(new tmb(webActivity, str, 0));
    }

    @JavascriptInterface
    public final void paypalCancel() {
        WebActivity webActivity;
        WeakReference weakReference = this.a;
        if (weakReference == null || (webActivity = (WebActivity) weakReference.get()) == null) {
            return;
        }
        webActivity.H = 10002;
    }

    @JavascriptInterface
    public final void paypalSuccess() {
        WebActivity webActivity;
        WeakReference weakReference = this.a;
        if (weakReference != null && (webActivity = (WebActivity) weakReference.get()) != null) {
            webActivity.H = 10001;
        }
        LiveEventBus.get(EventBusConfigKt.EVENT_PAYPAL_PAY_SUCCESS).post(0);
    }

    @JavascriptInterface
    public final void toAppPlayer(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i2) {
        WebActivity webActivity;
        ij6.w(str, str2, str3, str4);
        WeakReference weakReference = this.a;
        if (weakReference == null || (webActivity = (WebActivity) weakReference.get()) == null) {
            return;
        }
        Intent intent = new Intent(this.b, (Class<?>) EpisodePlayerActivity.class);
        intent.putExtra("book_id", str2);
        intent.putExtra("chapter_id", str3);
        intent.putExtra("shelf_id", Integer.parseInt(str4));
        intent.putExtra("needReload", !TextUtils.isEmpty(webActivity.L) && webActivity.M);
        webActivity.startActivityForResult(intent, 100);
    }

    @JavascriptInterface
    public final void toOneLink(@NotNull String str, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        WeakReference weakReference = this.a;
        if (weakReference != null) {
        }
        WebActivity webActivity = this.b;
        webActivity.runOnUiThread(new tmb(webActivity, str2, 1));
    }

    @JavascriptInterface
    public final void toPurchase(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8) {
        do3.r(str, str2, str3, str4, str5);
        qub.D(str6, str7, str8);
        WebActivity webActivity = this.b;
        webActivity.L = str8;
        WebPayConfig webPayConfig = new WebPayConfig();
        SkuDetail skuDetail = new SkuDetail(0, 0, null, null, 0, 0, 0, null, null, null, 0, 0, null, 0, 0, null, null, null, 0, false, false, 0, null, null, null, 0, null, null, 0, null, false, 0, null, null, 0, null, 0, null, null, null, null, 0, false, null, null, null, null, null, -1, 65535, null);
        skuDetail.setGid(Integer.parseInt(str3));
        skuDetail.setProduct_id(str2);
        skuDetail.setPrice(str4);
        webPayConfig.setSkuDetail(skuDetail);
        ReportBean reportBean = new ReportBean();
        reportBean.setSceneName("main_scene");
        reportBean.setPageName("store");
        reportBean.setOrderSrc(str5);
        reportBean.setBookId(str6);
        reportBean.setTBookId(str7);
        reportBean.setTraceId(ji1.r());
        webPayConfig.setReportConfig(reportBean);
        WeakReference weakReference = this.a;
        if (weakReference != null) {
        }
        webActivity.runOnUiThread(new qmb(webActivity, 1));
        na4.a.w(webPayConfig, new rl7(webActivity, 21, str, this));
    }

    @JavascriptInterface
    public final void toShare(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        rv.C("==============", str3);
        a.a(this.b, str2, str3, null, new h3b(str3, 14));
    }
}
