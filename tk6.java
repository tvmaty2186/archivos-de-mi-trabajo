package defpackage;

import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.mbridge.msdk.out.MBSplashHandler;
import com.mbridge.msdk.out.MBSplashLoadWithCodeListener;
import com.mbridge.msdk.out.MBSplashShowListener;
import com.mbridge.msdk.out.MBridgeIds;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class tk6 extends MBSplashLoadWithCodeListener implements MediationAppOpenAd, MBSplashShowListener {
    public final MediationAdLoadCallback a;
    public cl6 b;
    public MediationAppOpenAdCallback c;
    public ph6 d;
    public final t57 e;

    public tk6(MediationAdLoadCallback mediationAdLoadCallback, t57 t57Var) {
        this.a = mediationAdLoadCallback;
        this.e = t57Var;
    }

    @Override // com.mbridge.msdk.out.MBSplashShowListener
    public final void onAdClicked(MBridgeIds mBridgeIds) {
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.c;
        if (mediationAppOpenAdCallback != null) {
            mediationAppOpenAdCallback.reportAdClicked();
        }
    }

    @Override // com.mbridge.msdk.out.MBSplashShowListener
    public final void onDismiss(MBridgeIds mBridgeIds, int i2) {
        MBSplashHandler mBSplashHandler;
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.c;
        if (mediationAppOpenAdCallback != null) {
            mediationAppOpenAdCallback.onAdClosed();
        }
        ph6 ph6Var = this.d;
        if (ph6Var == null || (mBSplashHandler = (MBSplashHandler) ph6Var.b) == null) {
            return;
        }
        mBSplashHandler.onDestroy();
    }

    @Override // com.mbridge.msdk.out.MBSplashLoadWithCodeListener
    public final void onLoadFailedWithCode(MBridgeIds mBridgeIds, int i2, String str, int i3) {
        cl6 cl6Var;
        this.e.getClass();
        if (t57.k() && (cl6Var = this.b) != null) {
            MintegralMediationAdapter.loadedSlotIdentifiers.remove(cl6Var);
        }
        AdError adErrorT = bxb.t(i2, str);
        String str2 = MintegralMediationAdapter.TAG;
        adErrorT.toString();
        this.a.onFailure(adErrorT);
    }

    @Override // com.mbridge.msdk.out.MBSplashLoadListener
    public final void onLoadSuccessed(MBridgeIds mBridgeIds, int i2) {
        this.c = (MediationAppOpenAdCallback) this.a.onSuccess(this);
    }

    @Override // com.mbridge.msdk.out.MBSplashShowListener
    public final void onShowFailed(MBridgeIds mBridgeIds, String str) {
        cl6 cl6Var;
        this.e.getClass();
        if (t57.k() && (cl6Var = this.b) != null) {
            MintegralMediationAdapter.loadedSlotIdentifiers.remove(cl6Var);
        }
        if (this.c != null) {
            AdError adErrorT = bxb.t(100, str);
            String str2 = MintegralMediationAdapter.TAG;
            adErrorT.toString();
            this.c.onAdFailedToShow(adErrorT);
        }
    }

    @Override // com.mbridge.msdk.out.MBSplashShowListener
    public final void onShowSuccessed(MBridgeIds mBridgeIds) {
        cl6 cl6Var;
        this.e.getClass();
        if (t57.k() && (cl6Var = this.b) != null) {
            MintegralMediationAdapter.loadedSlotIdentifiers.remove(cl6Var);
        }
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.c;
        if (mediationAppOpenAdCallback != null) {
            mediationAppOpenAdCallback.onAdOpened();
            this.c.reportAdImpression();
        }
    }

    @Override // com.mbridge.msdk.out.MBSplashShowListener
    public final void onZoomOutPlayFinish(MBridgeIds mBridgeIds) {
    }

    @Override // com.mbridge.msdk.out.MBSplashShowListener
    public final void onZoomOutPlayStart(MBridgeIds mBridgeIds) {
    }

    @Override // com.mbridge.msdk.out.MBSplashLoadListener
    public final void isSupportZoomOut(MBridgeIds mBridgeIds, boolean z) {
    }

    @Override // com.mbridge.msdk.out.MBSplashShowListener
    public final void onAdTick(MBridgeIds mBridgeIds, long j) {
    }
}
