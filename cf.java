package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import coil.compose.e;
import com.alibaba.netspeed.network.Diagnosis;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.facebook.react.devsupport.inspector.InspectorNetworkRequestListener;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.PurchaseFailReportInfo;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.control.a;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.profile.store.StoreOldFragment;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.AdListener;
import io.bidmachine.AdView;
import io.bidmachine.IAd;
import io.bidmachine.iab.measurer.MraidAdMeasurer;
import io.bidmachine.iab.mraid.MraidView;
import io.bidmachine.iab.vast.activity.VastView;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class cf implements AdListener, iy0, r7a, fm5, m84, ab1, PAGAppOpenAdInteractionListener, PAGInterstitialAdInteractionListener, PAGNativeAdInteractionListener, PAGRewardedAdInteractionListener, nc8 {
    public static Class c;
    public static boolean d;
    public static Method e;
    public static boolean f;
    public static Method g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f432h;
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ cf(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    public static void g() {
        if (d) {
            return;
        }
        try {
            c = Class.forName("android.view.GhostView");
        } catch (ClassNotFoundException e2) {
            Log.i("GhostViewApi21", "Failed to retrieve GhostView class", e2);
        }
        d = true;
    }

    @Override // defpackage.nc8
    public void G(WebPayConfig webPayConfig) {
        ((zx9) ((StoreOldFragment) this.b).l()).w = true;
    }

    @Override // defpackage.nc8
    public void N(int i2, String str, Integer num, WebPayConfig webPayConfig) {
        StoreOldFragment storeOldFragment = (StoreOldFragment) this.b;
        Context context = storeOldFragment.getContext();
        if (context == null) {
            return;
        }
        cy7 cy7Var = null;
        if (i2 != 4) {
            int i3 = 106;
            if (i2 == 102) {
                ((zx9) storeOldFragment.l()).u = true;
                xw5 xw5VarV = storeOldFragment.v();
                if (xw5VarV != null) {
                    xw5VarV.dismiss();
                }
                FragmentActivity activity = storeOldFragment.getActivity();
                if (activity != null) {
                    if (storeOldFragment.k == 13 && (activity instanceof AppCompatActivity) && (storeOldFragment.l instanceof VipSkuDetail)) {
                        p pVar = p.a;
                        ReportBean reportBean = (ReportBean) storeOldFragment.w.getValue();
                        SkuDetail skuDetail = storeOldFragment.l;
                        skuDetail.getClass();
                        int vip_type = ((VipSkuDetail) skuDetail).getVip_type();
                        int i4 = 5;
                        p.s(vip_type, new wj1(i3, cy7Var, 6), (AppCompatActivity) activity, reportBean, ((zx9) storeOldFragment.l()).m, new a15(activity, i4), new hx9(storeOldFragment, i4), new ex9(storeOldFragment, 3));
                    } else {
                        rea.h(activity, R.string.pay_cancel);
                    }
                }
            } else if (i2 == 103) {
                xw5 xw5VarV2 = storeOldFragment.v();
                if (xw5VarV2 != null) {
                    xw5VarV2.dismiss();
                }
                na4.a.c = null;
                rea.g(R.string.google_pay_not_available);
            } else if (i2 == 105) {
                ((zx9) storeOldFragment.l()).u = true;
                new sc8(context, "main_scene", "store", (String) null, (String) null, (Integer) null, new hx9(storeOldFragment, 8), 120).show();
            } else if (i2 == 106) {
                ((zx9) storeOldFragment.l()).u = true;
                xw5 xw5VarV3 = storeOldFragment.v();
                if (xw5VarV3 != null) {
                    xw5VarV3.dismiss();
                }
            } else if (i2 == 108) {
                ((zx9) storeOldFragment.l()).u = true;
                FragmentActivity fragmentActivityRequireActivity = storeOldFragment.requireActivity();
                fragmentActivityRequireActivity.getClass();
                a.a(fragmentActivityRequireActivity, "main_scene", "store", null, null, null, str, new hx9(storeOldFragment, 9), null, new hx9(storeOldFragment, 10), Sdk.SDKError.Reason.DEEPLINK_OPEN_FAILED_VALUE);
            } else if (i2 != 109) {
                Context context2 = storeOldFragment.getContext();
                if (context2 != null) {
                    ((zx9) storeOldFragment.l()).u = true;
                    xw5 xw5VarV4 = storeOldFragment.v();
                    if (xw5VarV4 != null) {
                        xw5VarV4.dismiss();
                    }
                    PurchaseFailReportInfo purchaseFailReportInfo = new PurchaseFailReportInfo();
                    purchaseFailReportInfo.setSceneName("main_scene");
                    purchaseFailReportInfo.setPageName("store");
                    purchaseFailReportInfo.setSkuPayType(storeOldFragment.k);
                    new oc2(context2, purchaseFailReportInfo, webPayConfig, num, storeOldFragment.v).s();
                }
            } else {
                xw5 xw5VarV5 = storeOldFragment.v();
                if (xw5VarV5 != null) {
                    xw5VarV5.dismiss();
                }
            }
        } else {
            xw5 xw5VarV6 = storeOldFragment.v();
            if (xw5VarV6 != null) {
                xw5VarV6.dismiss();
            }
            rea.g(R.string.v_subscribe_restore_none);
        }
        storeOldFragment.l = null;
        ((zx9) storeOldFragment.l()).v = false;
    }

    @Override // defpackage.r7a
    public void b(Drawable drawable) {
        e eVar = (e) this.b;
        eVar.k(new j00(drawable != null ? eVar.j(drawable) : null));
    }

    @Override // defpackage.ab1
    public void c() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 7:
                MraidView mraidView = (MraidView) obj;
                yq4 yq4Var = new yq4(5, "Close button clicked");
                MraidAdMeasurer mraidAdMeasurer = mraidView.o;
                if (mraidAdMeasurer != null) {
                    mraidAdMeasurer.onError(yq4Var);
                }
                np6 np6Var = mraidView.n;
                if (np6Var != null) {
                    np6Var.m(mraidView, yq4Var);
                }
                np6 np6Var2 = mraidView.n;
                if (np6Var2 != null) {
                    np6Var2.J(mraidView);
                }
                break;
            default:
                VastView vastView = (VastView) obj;
                vastView.m(vastView.v, vastView.t, new yq4(5, "Close button clicked"));
                break;
        }
    }

    @Override // defpackage.ab1
    public void e() {
        int i2 = this.a;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdClicked() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 8:
                MediationAppOpenAdCallback mediationAppOpenAdCallback = ((ak7) obj).d;
                if (mediationAppOpenAdCallback != null) {
                    mediationAppOpenAdCallback.reportAdClicked();
                }
                break;
            case 9:
                MediationInterstitialAdCallback mediationInterstitialAdCallback = ((ik7) obj).d;
                if (mediationInterstitialAdCallback != null) {
                    mediationInterstitialAdCallback.reportAdClicked();
                }
                break;
            case 10:
                MediationNativeAdCallback mediationNativeAdCallback = ((mk7) obj).e;
                if (mediationNativeAdCallback != null) {
                    mediationNativeAdCallback.reportAdClicked();
                }
                break;
            default:
                MediationRewardedAdCallback mediationRewardedAdCallback = ((ok7) obj).d;
                if (mediationRewardedAdCallback != null) {
                    mediationRewardedAdCallback.reportAdClicked();
                }
                break;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdDismissed() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 8:
                MediationAppOpenAdCallback mediationAppOpenAdCallback = ((ak7) obj).d;
                if (mediationAppOpenAdCallback != null) {
                    mediationAppOpenAdCallback.onAdClosed();
                }
                break;
            case 9:
                MediationInterstitialAdCallback mediationInterstitialAdCallback = ((ik7) obj).d;
                if (mediationInterstitialAdCallback != null) {
                    mediationInterstitialAdCallback.onAdClosed();
                }
                break;
            case 10:
                break;
            default:
                MediationRewardedAdCallback mediationRewardedAdCallback = ((ok7) obj).d;
                if (mediationRewardedAdCallback != null) {
                    mediationRewardedAdCallback.onAdClosed();
                }
                break;
        }
    }

    @Override // io.bidmachine.AdListener
    public void onAdExpired(IAd iAd) {
        AdView adView = (AdView) this.b;
        if (adView.externalListener != null) {
            adView.externalListener.onAdExpired(adView);
        }
    }

    @Override // io.bidmachine.AdListener
    public void onAdImpression(IAd iAd) {
        AdView adView = (AdView) this.b;
        if (adView.externalListener != null) {
            adView.externalListener.onAdImpression(adView);
        }
    }

    @Override // io.bidmachine.AdListener
    public void onAdLoadFailed(IAd iAd, eb0 eb0Var) {
        AdView adView = (AdView) this.b;
        if (adView.externalListener != null) {
            adView.externalListener.onAdLoadFailed(adView, eb0Var);
        }
    }

    @Override // io.bidmachine.AdListener
    public void onAdLoaded(IAd iAd) {
        AdView adView = (AdView) this.b;
        if (adView.externalListener != null) {
            adView.externalListener.onAdLoaded(adView);
        }
        adView.performShow();
    }

    @Override // io.bidmachine.AdListener
    public void onAdShowFailed(IAd iAd, eb0 eb0Var) {
        AdView adView = (AdView) this.b;
        if (adView.externalListener != null) {
            adView.externalListener.onAdShowFailed(adView, eb0Var);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdShowed() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 8:
                ak7 ak7Var = (ak7) obj;
                MediationAppOpenAdCallback mediationAppOpenAdCallback = ak7Var.d;
                if (mediationAppOpenAdCallback != null) {
                    mediationAppOpenAdCallback.onAdOpened();
                    ak7Var.d.reportAdImpression();
                }
                break;
            case 9:
                ik7 ik7Var = (ik7) obj;
                MediationInterstitialAdCallback mediationInterstitialAdCallback = ik7Var.d;
                if (mediationInterstitialAdCallback != null) {
                    mediationInterstitialAdCallback.onAdOpened();
                    ik7Var.d.reportAdImpression();
                }
                break;
            case 10:
                MediationNativeAdCallback mediationNativeAdCallback = ((mk7) obj).e;
                if (mediationNativeAdCallback != null) {
                    mediationNativeAdCallback.reportAdImpression();
                }
                break;
            default:
                ok7 ok7Var = (ok7) obj;
                MediationRewardedAdCallback mediationRewardedAdCallback = ok7Var.d;
                if (mediationRewardedAdCallback != null) {
                    mediationRewardedAdCallback.onAdOpened();
                    ok7Var.d.reportAdImpression();
                }
                break;
        }
    }

    @Override // defpackage.iy0
    public void onFailure(fy0 fy0Var, IOException iOException) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 1:
                fy0Var.getClass();
                zy5.a.e("CMSRN-JsError-Arms", jl5.h("deliver FAIL: ", iOException.getMessage()));
                ((qv0) obj).invoke(Boolean.FALSE);
                break;
            case 4:
                com.alibaba.netspeed.network.Log.b(Diagnosis.TAG, "startHttpPing onFailure:\n" + iOException.getMessage() + "\n" + iOException.toString());
                break;
            default:
                fy0Var.getClass();
                if (!fy0Var.getCanceled()) {
                    ((InspectorNetworkRequestListener) obj).onError(iOException.getMessage());
                    break;
                }
                break;
        }
    }

    @Override // defpackage.iy0
    public void onResponse(fy0 fy0Var, fx8 fx8Var) throws EOFException {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 1:
                fy0Var.getClass();
                fx8Var.getClass();
                try {
                    boolean zS = fx8Var.s();
                    fx8Var.close();
                    zy5.a.f("CMSRN-JsError-Arms", dv9.h("deliver DONE http=", fx8Var.d));
                    ((qv0) obj).invoke(Boolean.valueOf(zS));
                    return;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        l8c.b(fx8Var, th);
                        throw th2;
                    }
                }
            case 4:
                String str = Diagnosis.TAG;
                StringBuilder sb = new StringBuilder("startHttpPing code: ");
                sb.append(fx8Var.d);
                sb.append(" onlyHeader ");
                ul4 ul4Var = (ul4) obj;
                boolean z = ul4Var.s;
                sb.append(z);
                com.alibaba.netspeed.network.Log.c(str, sb.toString());
                if (z) {
                    fx8Var.close();
                    return;
                }
                long j = ul4Var.r;
                kx8 kx8Var = fx8Var.g;
                kx8Var.getClass();
                in8 in8VarPeek = kx8Var.getSource().peek();
                bt0 bt0Var = new bt0();
                in8VarPeek.request(j);
                long jMin = Math.min(j, in8VarPeek.b.b);
                while (true) {
                    if (jMin <= 0) {
                        jx8 jx8Var = kx8.Companion;
                        kx8Var.contentType();
                        jx8Var.getClass();
                        fx8Var.close();
                        return;
                    }
                    long j2 = in8VarPeek.read(bt0Var, jMin);
                    if (j2 == -1) {
                        zg0.g();
                        return;
                    }
                    jMin -= j2;
                }
                break;
            default:
                InspectorNetworkRequestListener inspectorNetworkRequestListener = (InspectorNetworkRequestListener) obj;
                fy0Var.getClass();
                fx8Var.getClass();
                zh4 zh4Var = fx8Var.f;
                HashMap map = new HashMap();
                for (String str2 : zh4Var.f()) {
                    map.put(str2, zh4Var.c(str2));
                }
                inspectorNetworkRequestListener.onHeaders(fx8Var.d, map);
                try {
                    kx8 kx8Var2 = fx8Var.g;
                    if (kx8Var2 != null) {
                        try {
                            InputStream inputStreamByteStream = kx8Var2.byteStream();
                            byte[] bArr = new byte[1024];
                            while (true) {
                                try {
                                    int i3 = inputStreamByteStream.read(bArr);
                                    if (i3 == -1) {
                                        break;
                                    } else {
                                        inspectorNetworkRequestListener.onData(new String(bArr, 0, i3, Charsets.UTF_8));
                                    }
                                } catch (Throwable th3) {
                                    try {
                                        throw th3;
                                    } catch (Throwable th4) {
                                        l8c.b(inputStreamByteStream, th3);
                                        throw th4;
                                    }
                                }
                                try {
                                    throw th;
                                } catch (Throwable th5) {
                                    l8c.b(kx8Var2, th);
                                    throw th5;
                                }
                            }
                            Unit unit = Unit.a;
                            inputStreamByteStream.close();
                        } catch (Throwable th6) {
                            throw th6;
                        }
                    }
                    inspectorNetworkRequestListener.onCompletion();
                    Unit unit2 = Unit.a;
                    l8c.b(kx8Var2, null);
                    return;
                } catch (IOException e2) {
                    inspectorNetworkRequestListener.onError(e2.getMessage());
                    return;
                }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener
    public void onUserEarnedReward(PAGRewardItem pAGRewardItem) {
        MediationRewardedAdCallback mediationRewardedAdCallback = ((ok7) this.b).d;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onUserEarnedReward();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener
    public void onUserEarnedRewardFail(int i2, String str) {
        gf8.q(i2, "Failed to reward user: " + str).toString();
    }

    @Override // defpackage.nc8
    public void r(int i2, int i3, int i4, int i5, boolean z, Object obj, boolean z2, boolean z3) {
        Activity activityD;
        UserInfoDetail user_info;
        StoreOldFragment storeOldFragment = (StoreOldFragment) this.b;
        if (((zx9) storeOldFragment.l()).w) {
            ((zx9) storeOldFragment.l()).w = false;
            ((zx9) storeOldFragment.l()).x = true;
        }
        ((zx9) storeOldFragment.l()).v = false;
        xw5 xw5VarV = storeOldFragment.v();
        if (xw5VarV != null) {
            xw5VarV.dismiss();
        }
        ((zx9) storeOldFragment.l()).k(false);
        UserInfo userInfoB = xxa.a.B();
        if (userInfoB != null && (user_info = userInfoB.getUser_info()) != null) {
            user_info.set_pay(1);
        }
        if (!z3) {
            int i6 = storeOldFragment.k;
            if (i6 == 13) {
                SkuDetail skuDetail = storeOldFragment.l;
                storeOldFragment.y(skuDetail instanceof VipSkuDetail ? (VipSkuDetail) skuDetail : null, storeOldFragment.f2292h, null);
            } else if (i6 == 11) {
                SkuDetail skuDetail2 = storeOldFragment.l;
                if (skuDetail2 != null && skuDetail2.needShowToast() && (activityD = os6.a.d()) != null) {
                    com.newleaf.app.android.victor.common.a.h(i2, activityD, i3);
                }
                if (((zx9) storeOldFragment.l()).w) {
                    ((zx9) storeOldFragment.l()).w = false;
                    ((zx9) storeOldFragment.l()).x = true;
                }
                LiveEventBus.get("pay_success").post("");
            }
        }
        storeOldFragment.l = null;
    }

    @Override // defpackage.m84
    public void setVisibility(int i2) {
        ((View) this.b).setVisibility(i2);
    }

    private final void h() {
    }

    private final void i() {
    }

    private final void j() {
    }

    @Override // defpackage.r7a
    public void a(Drawable drawable) {
    }

    @Override // defpackage.r7a
    public void d(Drawable drawable) {
    }

    @Override // defpackage.m84
    public void f(ViewGroup viewGroup, View view) {
    }

    @Override // io.bidmachine.AdListener
    public void onAdClicked(IAd iAd) {
        AdView adView = (AdView) this.b;
        if (adView.externalListener != null) {
            adView.externalListener.onAdClicked(adView);
        }
    }
}
