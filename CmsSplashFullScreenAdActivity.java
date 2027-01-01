package com.cms.ad.sdk.splashfullscreen;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.c0;
import defpackage.dv9;
import defpackage.im0;
import defpackage.jl5;
import defpackage.kg;
import defpackage.oz;
import defpackage.rb1;
import defpackage.yz0;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\n\b\u0000\u0018\u0000 02\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u0017H\u0002J\b\u0010\u001b\u001a\u00020\u0017H\u0002J \u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0002J\u0010\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020 H\u0002J\b\u0010$\u001a\u00020\u0017H\u0002J\u0010\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020\u0017H\u0002J\b\u0010)\u001a\u00020\u0015H\u0002J\u0012\u0010*\u001a\u00020\u00172\b\b\u0002\u0010+\u001a\u00020\nH\u0002J\b\u0010,\u001a\u00020\u0017H\u0002J\b\u0010-\u001a\u00020\u0017H\u0002J\b\u0010.\u001a\u00020\u0017H\u0016J\b\u0010/\u001a\u00020\u0017H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/cms/ad/sdk/splashfullscreen/CmsSplashFullScreenAdActivity;", "Landroid/app/Activity;", "<init>", "()V", "tag", "", "sessionId", "splashFullScreenAd", "Lcom/cms/ad/sdk/splashfullscreen/SplashFullScreenAdActivityAd;", "closedBySdk", "", "canCloseByUser", "countDownTimer", "Landroid/os/CountDownTimer;", "closeContainer", "Landroid/widget/LinearLayout;", "closeView", "Landroid/widget/TextView;", "closeIcon", "Landroid/widget/ImageView;", "closeTextContext", "Landroid/content/Context;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configureWindow", "applySystemBarInsets", "updateTopOverlayMargin", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/view/View;", "topInset", "", "rightInset", "dpToPx", "dp", "startCloseCountdown", "showCountdown", "seconds", "", "showCloseReadyState", "createCloseTextContext", "closeAd", "force", "hideAdContentBeforeFinish", "finishQuietly", "onBackPressed", "onDestroy", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CmsSplashFullScreenAdActivity extends Activity {

    @NotNull
    public static final String EXTRA_SESSION_ID = "cms_splash_full_screen_session_id";
    private boolean canCloseByUser;
    private LinearLayout closeContainer;
    private ImageView closeIcon;
    private Context closeTextContext;
    private TextView closeView;
    private boolean closedBySdk;

    @Nullable
    private CountDownTimer countDownTimer;

    @Nullable
    private String sessionId;

    @Nullable
    private SplashFullScreenAdActivityAd splashFullScreenAd;

    @NotNull
    private final String tag = "CmsSplashFullScreenAdActivity";

    private final void applySystemBarInsets() {
        View viewFindViewById = findViewById(R.id.content);
        viewFindViewById.setOnApplyWindowInsetsListener(new rb1(this, 0));
        viewFindViewById.requestApplyInsets();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsets applySystemBarInsets$lambda$0(CmsSplashFullScreenAdActivity cmsSplashFullScreenAdActivity, View view, WindowInsets windowInsets) {
        view.getClass();
        windowInsets.getClass();
        int systemWindowInsetTop = windowInsets.getSystemWindowInsetTop();
        int systemWindowInsetRight = windowInsets.getSystemWindowInsetRight();
        LinearLayout linearLayout = cmsSplashFullScreenAdActivity.closeContainer;
        if (linearLayout == null) {
            Intrinsics.h("closeContainer");
            throw null;
        }
        cmsSplashFullScreenAdActivity.updateTopOverlayMargin(linearLayout, systemWindowInsetTop, systemWindowInsetRight);
        View viewFindViewById = cmsSplashFullScreenAdActivity.findViewById(com.cms.ad.sdk.R.id.tv_ad_badge);
        viewFindViewById.getClass();
        cmsSplashFullScreenAdActivity.updateTopOverlayMargin(viewFindViewById, systemWindowInsetTop, 0);
        return windowInsets;
    }

    private final void closeAd(boolean force) {
        if (this.closedBySdk) {
            return;
        }
        if (force || this.canCloseByUser) {
            Logger.Companion companion = Logger.INSTANCE;
            String str = this.tag;
            if (AdSdkCoreKt.getDebugLog()) {
                String strH = jl5.h("CmsAdSdk_", str);
                StringBuilder sb = new StringBuilder(" thread: ");
                StringBuilder sbK = yz0.k(' ', "closeAd sessionId=", sb);
                sbK.append(this.sessionId);
                sb.append(sbK.toString());
                Log.i(strH, sb.toString());
            }
            this.closedBySdk = true;
            hideAdContentBeforeFinish();
            CountDownTimer countDownTimer = this.countDownTimer;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.countDownTimer = null;
            SplashFullScreenAdActivityAd splashFullScreenAdActivityAd = this.splashFullScreenAd;
            if (splashFullScreenAdActivityAd != null) {
                splashFullScreenAdActivityAd.setOnVideoCompletedListener(null);
            }
            SplashFullScreenAdActivityAd splashFullScreenAdActivityAd2 = this.splashFullScreenAd;
            if (splashFullScreenAdActivityAd2 != null) {
                splashFullScreenAdActivityAd2.notifyClose();
            }
            finishQuietly();
        }
    }

    public static /* synthetic */ void closeAd$default(CmsSplashFullScreenAdActivity cmsSplashFullScreenAdActivity, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        cmsSplashFullScreenAdActivity.closeAd(z);
    }

    private final void configureWindow() {
        requestWindowFeature(1);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        getWindow().getDecorView().setSystemUiVisibility(1280);
    }

    private final Context createCloseTextContext() {
        String strReplace;
        String lang;
        String string;
        CmsSdkConfig cmsSdkConfig = AdSdkCore.INSTANCE.getCmsSdkConfig();
        if (cmsSdkConfig == null || (lang = cmsSdkConfig.getLang()) == null || (string = StringsKt.x0(lang).toString()) == null) {
            strReplace = null;
        } else {
            strReplace = string.replace('_', '-');
            strReplace.getClass();
        }
        if (strReplace == null) {
            strReplace = "";
        }
        Locale localeForLanguageTag = Locale.forLanguageTag(strReplace);
        String language = localeForLanguageTag.getLanguage();
        if (Intrinsics.b(language, "cn")) {
            localeForLanguageTag = Locale.SIMPLIFIED_CHINESE;
        } else if (Intrinsics.b(language, "zh") && (oz.Q(new String[]{"TW", "HK", "MO"}).contains(localeForLanguageTag.getCountry()) || Intrinsics.b(localeForLanguageTag.getScript(), "Hant"))) {
            localeForLanguageTag = Locale.TAIWAN;
        } else if (oz.Q(new String[]{"fil", "tl"}).contains(language)) {
            localeForLanguageTag = new Locale("tl");
        } else if (oz.Q(new String[]{"ind", "id", "in"}).contains(language)) {
            localeForLanguageTag = Build.VERSION.SDK_INT >= 35 ? new Locale("id") : new Locale("in");
        } else if (!oz.Q(new String[]{"en", "zh", "ja", "ko", "fr", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "es", "pt", "id", "in", "th", "hi", "fil", "tr", "ru", "ar", "it", "pl", "ro", "cs", "bg", "vi"}).contains(language)) {
            localeForLanguageTag = Locale.ENGLISH;
        }
        Configuration configuration = new Configuration(getResources().getConfiguration());
        configuration.setLocale(localeForLanguageTag);
        Context contextCreateConfigurationContext = createConfigurationContext(configuration);
        contextCreateConfigurationContext.getClass();
        return contextCreateConfigurationContext;
    }

    private final int dpToPx(int dp) {
        return (int) ((dp * getResources().getDisplayMetrics().density) + 0.5f);
    }

    private final void finishQuietly() {
        Logger.Companion companion = Logger.INSTANCE;
        String str = this.tag;
        if (AdSdkCoreKt.getDebugLog()) {
            String strH = jl5.h("CmsAdSdk_", str);
            StringBuilder sb = new StringBuilder(" thread: ");
            StringBuilder sbK = yz0.k(' ', "finishQuietly sessionId=", sb);
            sbK.append(this.sessionId);
            sb.append(sbK.toString());
            Log.i(strH, sb.toString());
        }
        finish();
        overridePendingTransition(0, 0);
    }

    private final void hideAdContentBeforeFinish() {
        findViewById(com.cms.ad.sdk.R.id.native_ad_view).setVisibility(4);
        LinearLayout linearLayout = this.closeContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(4);
        } else {
            Intrinsics.h("closeContainer");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$4(CmsSplashFullScreenAdActivity cmsSplashFullScreenAdActivity, String str) {
        cmsSplashFullScreenAdActivity.runOnUiThread(new im0(11, cmsSplashFullScreenAdActivity, str));
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$4$0(CmsSplashFullScreenAdActivity cmsSplashFullScreenAdActivity, String str) {
        Logger.Companion companion = Logger.INSTANCE;
        String str2 = cmsSplashFullScreenAdActivity.tag;
        if (AdSdkCoreKt.getDebugLog()) {
            String strH = jl5.h("CmsAdSdk_", str2);
            StringBuilder sb = new StringBuilder(" thread: ");
            sb.append(Thread.currentThread().getName());
            sb.append(' ');
            sb.append("video completed, close activity sessionId=" + str);
            Log.i(strH, sb.toString());
        }
        cmsSplashFullScreenAdActivity.closeAd(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCloseReadyState() {
        this.canCloseByUser = true;
        LinearLayout linearLayout = this.closeContainer;
        if (linearLayout == null) {
            Intrinsics.h("closeContainer");
            throw null;
        }
        linearLayout.setEnabled(true);
        LinearLayout linearLayout2 = this.closeContainer;
        if (linearLayout2 == null) {
            Intrinsics.h("closeContainer");
            throw null;
        }
        linearLayout2.setClickable(true);
        LinearLayout linearLayout3 = this.closeContainer;
        if (linearLayout3 == null) {
            Intrinsics.h("closeContainer");
            throw null;
        }
        linearLayout3.setBackgroundResource(com.cms.ad.sdk.R.drawable.cms_splash_full_screen_close_background);
        LinearLayout linearLayout4 = this.closeContainer;
        if (linearLayout4 == null) {
            Intrinsics.h("closeContainer");
            throw null;
        }
        linearLayout4.setPadding(dpToPx(12), 0, dpToPx(12), 0);
        LinearLayout linearLayout5 = this.closeContainer;
        if (linearLayout5 == null) {
            Intrinsics.h("closeContainer");
            throw null;
        }
        Context context = this.closeTextContext;
        if (context == null) {
            Intrinsics.h("closeTextContext");
            throw null;
        }
        linearLayout5.setContentDescription(context.getString(com.cms.ad.sdk.R.string.cms_splash_full_screen_ad_close_ready));
        ImageView imageView = this.closeIcon;
        if (imageView == null) {
            Intrinsics.h("closeIcon");
            throw null;
        }
        imageView.setVisibility(0);
        TextView textView = this.closeView;
        if (textView == null) {
            Intrinsics.h("closeView");
            throw null;
        }
        textView.setTextColor(Color.argb(Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 0, 0, 0));
        TextView textView2 = this.closeView;
        if (textView2 == null) {
            Intrinsics.h("closeView");
            throw null;
        }
        Context context2 = this.closeTextContext;
        if (context2 != null) {
            textView2.setText(context2.getString(com.cms.ad.sdk.R.string.cms_splash_full_screen_ad_close_ready));
        } else {
            Intrinsics.h("closeTextContext");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCountdown(long seconds) {
        LinearLayout linearLayout = this.closeContainer;
        if (linearLayout == null) {
            Intrinsics.h("closeContainer");
            throw null;
        }
        linearLayout.setBackgroundResource(com.cms.ad.sdk.R.drawable.cms_splash_full_screen_countdown_background);
        LinearLayout linearLayout2 = this.closeContainer;
        if (linearLayout2 == null) {
            Intrinsics.h("closeContainer");
            throw null;
        }
        linearLayout2.setPadding(dpToPx(16), 0, dpToPx(16), 0);
        LinearLayout linearLayout3 = this.closeContainer;
        if (linearLayout3 == null) {
            Intrinsics.h("closeContainer");
            throw null;
        }
        Context context = this.closeTextContext;
        if (context == null) {
            Intrinsics.h("closeTextContext");
            throw null;
        }
        linearLayout3.setContentDescription(context.getString(com.cms.ad.sdk.R.string.cms_splash_full_screen_ad_countdown, Long.valueOf(seconds)));
        ImageView imageView = this.closeIcon;
        if (imageView == null) {
            Intrinsics.h("closeIcon");
            throw null;
        }
        imageView.setVisibility(8);
        TextView textView = this.closeView;
        if (textView == null) {
            Intrinsics.h("closeView");
            throw null;
        }
        textView.setTextColor(Color.argb(TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, 255, 255, 255));
        TextView textView2 = this.closeView;
        if (textView2 == null) {
            Intrinsics.h("closeView");
            throw null;
        }
        Context context2 = this.closeTextContext;
        if (context2 != null) {
            textView2.setText(context2.getString(com.cms.ad.sdk.R.string.cms_splash_full_screen_ad_countdown, Long.valueOf(seconds)));
        } else {
            Intrinsics.h("closeTextContext");
            throw null;
        }
    }

    private final void startCloseCountdown() {
        AdServiceConfig adServiceConfig = AdSdkCore.INSTANCE.getAdServiceConfig();
        long nativeSpreadTime = adServiceConfig != null ? adServiceConfig.getNativeSpreadTime() : 0L;
        if (nativeSpreadTime < 0) {
            nativeSpreadTime = 0;
        }
        if (nativeSpreadTime == 0) {
            showCloseReadyState();
            return;
        }
        this.canCloseByUser = false;
        LinearLayout linearLayout = this.closeContainer;
        if (linearLayout == null) {
            Intrinsics.h("closeContainer");
            throw null;
        }
        linearLayout.setEnabled(false);
        LinearLayout linearLayout2 = this.closeContainer;
        if (linearLayout2 == null) {
            Intrinsics.h("closeContainer");
            throw null;
        }
        linearLayout2.setClickable(true);
        showCountdown(((nativeSpreadTime - 1) / 1000) + 1);
        this.countDownTimer = new CountDownTimer(nativeSpreadTime) { // from class: com.cms.ad.sdk.splashfullscreen.CmsSplashFullScreenAdActivity.startCloseCountdown.1
            @Override // android.os.CountDownTimer
            public void onFinish() {
                this.countDownTimer = null;
                this.showCloseReadyState();
            }

            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
                this.showCountdown(((millisUntilFinished - 1) / 1000) + 1);
            }
        }.start();
    }

    private final void updateTopOverlayMargin(View view, int topInset, int rightInset) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.getClass();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = topInset + dpToPx(8);
        if (rightInset > 0) {
            layoutParams2.rightMargin = rightInset + dpToPx(16);
        }
        view.setLayoutParams(layoutParams2);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        Logger.Companion companion = Logger.INSTANCE;
        String str = this.tag;
        if (AdSdkCoreKt.getDebugLog()) {
            String strH = jl5.h("CmsAdSdk_", str);
            StringBuilder sb = new StringBuilder(" thread: ");
            StringBuilder sbK = yz0.k(' ', "onBackPressed sessionId=", sb);
            sbK.append(this.sessionId);
            sb.append(sbK.toString());
            Log.i(strH, sb.toString());
        }
        closeAd$default(this, false, 1, null);
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.closeTextContext = createCloseTextContext();
        Logger.Companion companion = Logger.INSTANCE;
        String str = this.tag;
        if (AdSdkCoreKt.getDebugLog()) {
            String strH = jl5.h("CmsAdSdk_", str);
            StringBuilder sb = new StringBuilder(" thread: ");
            StringBuilder sbK = yz0.k(' ', "onCreate start savedInstanceState=", sb);
            sbK.append(savedInstanceState != null);
            sb.append(sbK.toString());
            Log.i(strH, sb.toString());
        }
        configureWindow();
        setContentView(com.cms.ad.sdk.R.layout.activity_cms_splash_full_screen_ad);
        View viewFindViewById = findViewById(com.cms.ad.sdk.R.id.close_container);
        viewFindViewById.getClass();
        this.closeContainer = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(com.cms.ad.sdk.R.id.tv_close);
        viewFindViewById2.getClass();
        this.closeView = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(com.cms.ad.sdk.R.id.iv_close);
        viewFindViewById3.getClass();
        this.closeIcon = (ImageView) viewFindViewById3;
        applySystemBarInsets();
        String stringExtra = getIntent().getStringExtra(EXTRA_SESSION_ID);
        this.sessionId = stringExtra;
        String str2 = this.tag;
        if (AdSdkCoreKt.getDebugLog()) {
            String strH2 = jl5.h("CmsAdSdk_", str2);
            StringBuilder sb2 = new StringBuilder(" thread: ");
            sb2.append(Thread.currentThread().getName());
            sb2.append(' ');
            sb2.append("onCreate resolvedSessionId=" + stringExtra);
            Log.i(strH2, sb2.toString());
        }
        if (stringExtra == null || stringExtra.length() == 0) {
            String str3 = this.tag;
            if (AdSdkCoreKt.getDebugLog()) {
                dv9.w(new StringBuilder(" thread: "), " onCreate finish because sessionId is empty", jl5.h("CmsAdSdk_", str3));
            }
            finishQuietly();
            return;
        }
        SplashFullScreenAdActivityAd splashFullScreenAdActivityAd = SplashFullScreenAdActivitySessionStore.INSTANCE.get(stringExtra);
        if (splashFullScreenAdActivityAd == null) {
            String str4 = this.tag;
            if (AdSdkCoreKt.getDebugLog()) {
                Log.i(jl5.h("CmsAdSdk_", str4), " thread: " + Thread.currentThread().getName() + ' ' + "onCreate finish because ad is null sessionId=".concat(stringExtra));
            }
            finishQuietly();
            return;
        }
        this.splashFullScreenAd = splashFullScreenAdActivityAd;
        splashFullScreenAdActivityAd.setOnVideoCompletedListener(new c0(25, this, stringExtra));
        String str5 = this.tag;
        if (AdSdkCoreKt.getDebugLog()) {
            String strH3 = jl5.h("CmsAdSdk_", str5);
            StringBuilder sb3 = new StringBuilder(" thread: ");
            sb3.append(Thread.currentThread().getName());
            sb3.append(' ');
            sb3.append("onCreate get ad success sessionId=" + stringExtra + " ad=" + splashFullScreenAdActivityAd.getClass().getSimpleName());
            Log.i(strH3, sb3.toString());
        }
        LinearLayout linearLayout = this.closeContainer;
        if (linearLayout == null) {
            Intrinsics.h("closeContainer");
            throw null;
        }
        linearLayout.setOnClickListener(new kg(this, 6));
        boolean zBind = splashFullScreenAdActivityAd.bind(this, stringExtra);
        String str6 = this.tag;
        if (zBind) {
            if (AdSdkCoreKt.getDebugLog()) {
                Log.i(jl5.h("CmsAdSdk_", str6), " thread: " + Thread.currentThread().getName() + ' ' + "onCreate bind success sessionId=".concat(stringExtra));
            }
            startCloseCountdown();
            return;
        }
        if (AdSdkCoreKt.getDebugLog()) {
            Log.i(jl5.h("CmsAdSdk_", str6), " thread: " + Thread.currentThread().getName() + ' ' + "onCreate bind fail sessionId=".concat(stringExtra));
        }
        this.closedBySdk = true;
        splashFullScreenAdActivityAd.notifyShowFail(AdError.INSTANCE.create(Const.ErrorType.CAN_NOT_SHOW));
        finishQuietly();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        SplashFullScreenAdActivityAd splashFullScreenAdActivityAd;
        Logger.Companion companion = Logger.INSTANCE;
        String str = this.tag;
        if (AdSdkCoreKt.getDebugLog()) {
            String strH = jl5.h("CmsAdSdk_", str);
            StringBuilder sb = new StringBuilder(" thread: ");
            StringBuilder sbK = yz0.k(' ', "onDestroy sessionId=", sb);
            sbK.append(this.sessionId);
            sbK.append(" closedBySdk=");
            sbK.append(this.closedBySdk);
            sbK.append(" isChangingConfigurations=");
            sbK.append(isChangingConfigurations());
            sb.append(sbK.toString());
            Log.i(strH, sb.toString());
        }
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.countDownTimer = null;
        SplashFullScreenAdActivityAd splashFullScreenAdActivityAd2 = this.splashFullScreenAd;
        if (splashFullScreenAdActivityAd2 != null) {
            splashFullScreenAdActivityAd2.setOnVideoCompletedListener(null);
        }
        if (!this.closedBySdk && !isChangingConfigurations() && (splashFullScreenAdActivityAd = this.splashFullScreenAd) != null) {
            splashFullScreenAdActivityAd.notifyClose();
        }
        String str2 = this.sessionId;
        if (str2 != null) {
            SplashFullScreenAdActivitySessionStore.INSTANCE.remove(str2);
        }
        this.splashFullScreenAd = null;
        super.onDestroy();
    }
}
