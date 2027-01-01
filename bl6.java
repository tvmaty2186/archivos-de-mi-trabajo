package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.applovin.mediation.AppLovinExtras;
import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.mbridge.msdk.out.MBBidRewardVideoHandler;
import com.mbridge.msdk.out.MBRewardVideoHandler;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.out.RewardVideoWithCodeListener;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class bl6 extends RewardVideoWithCodeListener implements MediationRewardedAd {
    public final MediationAdLoadCallback a;
    public cl6 b;
    public MediationRewardedAdCallback c;
    public final boolean d;
    public final t57 e;
    public final /* synthetic */ int f;
    public Object g;

    public bl6(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, t57 t57Var, int i2) {
        this.f = i2;
        Bundle mediationExtras = mediationRewardedAdConfiguration.getMediationExtras();
        int i3 = yzb.r;
        this.d = mediationExtras.getBoolean(AppLovinExtras.Keys.MUTE_AUDIO);
        this.a = mediationAdLoadCallback;
        this.e = t57Var;
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.orglistener.g
    public final void onAdClose(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
        if (this.c == null) {
            return;
        }
        if (rewardInfo == null || !rewardInfo.isCompleteView()) {
            String str = MintegralMediationAdapter.TAG;
        } else {
            this.c.onUserEarnedReward();
        }
        this.c.onAdClosed();
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.orglistener.g
    public final void onAdShow(MBridgeIds mBridgeIds) {
        cl6 cl6Var;
        this.e.getClass();
        if (t57.k() && (cl6Var = this.b) != null) {
            MintegralMediationAdapter.loadedSlotIdentifiers.remove(cl6Var);
        }
        MediationRewardedAdCallback mediationRewardedAdCallback = this.c;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onAdOpened();
            this.c.reportAdImpression();
        }
    }

    @Override // com.mbridge.msdk.out.RewardVideoWithCodeListener
    public final void onShowFailWithCode(MBridgeIds mBridgeIds, int i2, String str) {
        cl6 cl6Var;
        this.e.getClass();
        if (t57.k() && (cl6Var = this.b) != null) {
            MintegralMediationAdapter.loadedSlotIdentifiers.remove(cl6Var);
        }
        AdError adErrorT = bxb.t(i2, str);
        String str2 = MintegralMediationAdapter.TAG;
        adErrorT.toString();
        MediationRewardedAdCallback mediationRewardedAdCallback = this.c;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onAdFailedToShow(adErrorT);
        }
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.orglistener.g
    public final void onVideoAdClicked(MBridgeIds mBridgeIds) {
        MediationRewardedAdCallback mediationRewardedAdCallback = this.c;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.reportAdClicked();
        }
    }

    @Override // com.mbridge.msdk.out.RewardVideoWithCodeListener
    public final void onVideoLoadFailWithCode(MBridgeIds mBridgeIds, int i2, String str) {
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

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.orglistener.g
    public final void onVideoLoadSuccess(MBridgeIds mBridgeIds) {
        this.c = (MediationRewardedAdCallback) this.a.onSuccess(this);
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public final void showAd(Context context) {
        int i2;
        int i3 = this.f;
        boolean z = this.d;
        switch (i3) {
            case 0:
                si5 si5Var = (si5) this.g;
                i2 = z ? 1 : 2;
                MBBidRewardVideoHandler mBBidRewardVideoHandler = (MBBidRewardVideoHandler) si5Var.b;
                if (mBBidRewardVideoHandler != null) {
                    mBBidRewardVideoHandler.playVideoMute(i2);
                }
                MBBidRewardVideoHandler mBBidRewardVideoHandler2 = (MBBidRewardVideoHandler) ((si5) this.g).b;
                if (mBBidRewardVideoHandler2 != null) {
                    mBBidRewardVideoHandler2.showFromBid();
                }
                break;
            default:
                du4 du4Var = (du4) this.g;
                i2 = z ? 1 : 2;
                MBRewardVideoHandler mBRewardVideoHandler = (MBRewardVideoHandler) du4Var.a;
                if (mBRewardVideoHandler != null) {
                    mBRewardVideoHandler.playVideoMute(i2);
                }
                MBRewardVideoHandler mBRewardVideoHandler2 = (MBRewardVideoHandler) ((du4) this.g).a;
                if (mBRewardVideoHandler2 != null) {
                    mBRewardVideoHandler2.show();
                }
                break;
        }
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.orglistener.g
    public final void onEndcardShow(MBridgeIds mBridgeIds) {
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.orglistener.g
    public final void onLoadSuccess(MBridgeIds mBridgeIds) {
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.orglistener.g
    public final void onVideoComplete(MBridgeIds mBridgeIds) {
    }
}
