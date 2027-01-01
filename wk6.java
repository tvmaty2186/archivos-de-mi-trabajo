package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.mbridge.msdk.nativex.view.MBMediaView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeAdWithCodeListener;
import com.mbridge.msdk.widget.MBAdChoice;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class wk6 extends NativeAdWithCodeListener {
    public final MediationAdLoadCallback a;
    public final vk6 b;
    public final Context c;

    public wk6(vk6 vk6Var, Context context, MediationAdLoadCallback mediationAdLoadCallback) {
        this.c = context;
        this.b = vk6Var;
        this.a = mediationAdLoadCallback;
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public final void onAdClick(Campaign campaign) {
        vk6 vk6Var = this.b;
        MediationNativeAdCallback mediationNativeAdCallback = vk6Var.c;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdClicked();
            vk6Var.c.onAdLeftApplication();
        }
    }

    @Override // com.mbridge.msdk.out.NativeAdWithCodeListener
    public final void onAdLoadErrorWithCode(int i2, String str) {
        AdError adErrorT = bxb.t(i2, str);
        String str2 = MintegralMediationAdapter.TAG;
        adErrorT.toString();
        this.a.onFailure(adErrorT);
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public final void onAdLoaded(List list, int i2) {
        MediationAdLoadCallback mediationAdLoadCallback = this.a;
        if (list == null || list.size() == 0) {
            AdError adErrorS = bxb.s(104, "Mintegral SDK failed to return a native ad.");
            String str = MintegralMediationAdapter.TAG;
            adErrorS.toString();
            mediationAdLoadCallback.onFailure(adErrorS);
            return;
        }
        Campaign campaign = (Campaign) list.get(0);
        vk6 vk6Var = this.b;
        vk6Var.a = campaign;
        if (campaign.getAppName() != null) {
            vk6Var.setHeadline(vk6Var.a.getAppName());
        }
        if (vk6Var.a.getAppDesc() != null) {
            vk6Var.setBody(vk6Var.a.getAppDesc());
        }
        if (vk6Var.a.getAdCall() != null) {
            vk6Var.setCallToAction(vk6Var.a.getAdCall());
        }
        vk6Var.setStarRating(Double.valueOf(vk6Var.a.getRating()));
        if (!TextUtils.isEmpty(vk6Var.a.getIconUrl())) {
            vk6Var.setIcon(new uk6(Uri.parse(vk6Var.a.getIconUrl())));
        }
        Context context = this.c;
        MBMediaView mBMediaView = new MBMediaView(context);
        mBMediaView.setVideoSoundOnOff(!vk6Var.d);
        mBMediaView.setNativeAd(vk6Var.a);
        vk6Var.setMediaView(mBMediaView);
        MBAdChoice mBAdChoice = new MBAdChoice(context);
        mBAdChoice.setCampaign(vk6Var.a);
        vk6Var.setAdChoicesContent(mBAdChoice);
        vk6Var.setOverrideClickHandling(true);
        vk6Var.c = (MediationNativeAdCallback) mediationAdLoadCallback.onSuccess(vk6Var);
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public final void onLoggingImpression(int i2) {
        MediationNativeAdCallback mediationNativeAdCallback = this.b.c;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdImpression();
        }
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public final void onAdFramesLoaded(List list) {
    }
}
