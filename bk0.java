package defpackage;

import android.content.Context;
import com.google.ads.mediation.bidmachine.BidMachineMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.MediationUtils;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.BannerAdSize;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class bk0 {
    public static Object a(MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, boolean z, lg6 lg6Var) {
        BannerAdSize bannerAdSize;
        mediationBannerAdConfiguration.getClass();
        mediationAdLoadCallback.getClass();
        lg6Var.getClass();
        AdSize adSize = mediationBannerAdConfiguration.getAdSize();
        adSize.getClass();
        String bidResponse = mediationBannerAdConfiguration.getBidResponse();
        bidResponse.getClass();
        String watermark = mediationBannerAdConfiguration.getWatermark();
        watermark.getClass();
        String string = mediationBannerAdConfiguration.getServerParameters().getString("placement_id");
        Context context = mediationBannerAdConfiguration.getContext();
        context.getClass();
        AdSize adSize2 = AdSize.BANNER;
        AdSize adSize3 = AdSize.MEDIUM_RECTANGLE;
        AdSize adSize4 = AdSize.LEADERBOARD;
        List listI = cd1.i(adSize2, adSize3, adSize4);
        listI.getClass();
        AdSize adSizeFindClosestSize = MediationUtils.findClosestSize(context, adSize, listI);
        if (Intrinsics.b(adSizeFindClosestSize, adSize2)) {
            bannerAdSize = BannerAdSize.Banner;
        } else if (Intrinsics.b(adSizeFindClosestSize, adSize3)) {
            bannerAdSize = BannerAdSize.MediumRectangle;
        } else if (Intrinsics.b(adSizeFindClosestSize, adSize4)) {
            bannerAdSize = BannerAdSize.Leaderboard;
        } else {
            bannerAdSize = z ? BannerAdSize.Banner : null;
        }
        if (bannerAdSize != null) {
            AdPlacementConfig adPlacementConfigBuild = AdPlacementConfig.INSTANCE.bannerBuilder(bannerAdSize).withPlacementId(string).build();
            px8 px8Var = Result.Companion;
            return Result.m806constructorimpl(new ck0(mediationAdLoadCallback, bidResponse, watermark, adPlacementConfigBuild));
        }
        AdError adError = new AdError(103, BidMachineMediationAdapter.ERROR_MSG_INVALID_AD_SIZE, BidMachineMediationAdapter.ADAPTER_ERROR_DOMAIN);
        mediationAdLoadCallback.onFailure(adError);
        px8 px8Var2 = Result.Companion;
        return Result.m806constructorimpl(new Result.Failure(new NoSuchElementException(adError.getMessage())));
    }
}
