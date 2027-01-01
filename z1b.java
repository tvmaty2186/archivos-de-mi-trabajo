package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import io.bidmachine.AdsFormat;
import io.bidmachine.ads.networks.gam_dynamic.e;
import io.bidmachine.protobuf.Waterfall;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class z1b extends oh0 {
    @Override // defpackage.r1b
    public final e a(q80 q80Var, f8a f8aVar, AdsFormat adsFormat, Waterfall.Configuration.AdUnit adUnit, gb6 gb6Var) {
        switch (u1b.a[adsFormat.ordinal()]) {
            case 1:
            case 2:
                return new jyb(q80Var, f8aVar, adsFormat, adUnit, gb6Var, AdSize.BANNER);
            case 3:
                return new jyb(q80Var, f8aVar, adsFormat, adUnit, gb6Var, AdSize.LEADERBOARD);
            case 4:
                return new jyb(q80Var, f8aVar, adsFormat, adUnit, gb6Var, AdSize.MEDIUM_RECTANGLE);
            case 5:
            case 6:
            case 7:
                return new m2c(q80Var, f8aVar, adsFormat, adUnit, gb6Var);
            case 8:
            case 9:
            case 10:
                return new y2c(q80Var, f8aVar, adsFormat, adUnit, gb6Var);
            default:
                return null;
        }
    }

    @Override // defpackage.r1b
    public final void b(Context context) {
        MobileAds.initialize(context);
    }

    @Override // defpackage.r1b
    public final boolean c(Context context) {
        Bundle bundle;
        try {
            bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        } catch (Exception unused) {
        }
        if (bundle == null ? false : !TextUtils.isEmpty(bundle.getString("com.google.android.gms.ads.APPLICATION_ID"))) {
            try {
                int i2 = AdManagerAdView.a;
                return true;
            } catch (Exception unused2) {
            }
        }
        return false;
    }

    @Override // defpackage.r1b
    public final m1b getVersion() {
        VersionInfo version = MobileAds.getVersion();
        return new m1b(version.getMajorVersion(), version.getMinorVersion(), version.getMicroVersion());
    }
}
