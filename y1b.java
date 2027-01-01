package defpackage;

import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.VersionInfo;
import io.bidmachine.AdsFormat;
import io.bidmachine.ads.networks.gam.f;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class y1b {
    public final int a;
    public final m1b b;
    public final /* synthetic */ int c;

    public y1b(int i2, m1b m1bVar, int i3) {
        this.c = i3;
        this.a = i2;
        this.b = m1bVar;
    }

    public final f a(a64 a64Var, AdsFormat adsFormat, d64 d64Var) {
        k2c k2cVar;
        k2c k2cVar2;
        k2c k2cVar3;
        switch (this.c) {
            case 0:
                int i2 = 1;
                switch (s1b.a[adsFormat.ordinal()]) {
                    case 1:
                    case 2:
                        k2cVar = new k2c(a64Var, adsFormat, d64Var, AdSize.BANNER, 1);
                        break;
                    case 3:
                        k2cVar = new k2c(a64Var, adsFormat, d64Var, AdSize.LEADERBOARD, 1);
                        break;
                    case 4:
                        k2cVar = new k2c(a64Var, adsFormat, d64Var, AdSize.MEDIUM_RECTANGLE, 1);
                        break;
                    case 5:
                    case 6:
                    case 7:
                        return new w2c(a64Var, adsFormat, d64Var, i2);
                    case 8:
                    case 9:
                    case 10:
                        return new f3c(a64Var, adsFormat, d64Var, i2);
                    default:
                        return null;
                }
                return k2cVar;
            case 1:
                int i3 = 2;
                switch (t1b.a[adsFormat.ordinal()]) {
                    case 1:
                    case 2:
                        k2cVar2 = new k2c(a64Var, adsFormat, d64Var, AdSize.BANNER, 2);
                        break;
                    case 3:
                        k2cVar2 = new k2c(a64Var, adsFormat, d64Var, AdSize.LEADERBOARD, 2);
                        break;
                    case 4:
                        k2cVar2 = new k2c(a64Var, adsFormat, d64Var, AdSize.MEDIUM_RECTANGLE, 2);
                        break;
                    case 5:
                    case 6:
                    case 7:
                        return new w2c(a64Var, adsFormat, d64Var, i3);
                    case 8:
                    case 9:
                    case 10:
                        return new f3c(a64Var, adsFormat, d64Var, i3);
                    default:
                        return null;
                }
                return k2cVar2;
            default:
                int i4 = 0;
                switch (x1b.a[adsFormat.ordinal()]) {
                    case 1:
                    case 2:
                        k2cVar3 = new k2c(a64Var, adsFormat, d64Var, AdSize.BANNER, 0);
                        break;
                    case 3:
                        k2cVar3 = new k2c(a64Var, adsFormat, d64Var, AdSize.LEADERBOARD, 0);
                        break;
                    case 4:
                        return new k2c(a64Var, adsFormat, d64Var, AdSize.MEDIUM_RECTANGLE, 0);
                    case 5:
                    case 6:
                    case 7:
                        return new w2c(a64Var, adsFormat, d64Var, i4);
                    case 8:
                    case 9:
                    case 10:
                        return new f3c(a64Var, adsFormat, d64Var, i4);
                    default:
                        return null;
                }
                return k2cVar3;
        }
    }

    public final m1b b() {
        switch (this.c) {
            case 0:
                VersionInfo version = MobileAds.getVersion();
                return new m1b(version.getMajorVersion(), version.getMinorVersion(), version.getMicroVersion());
            case 1:
                VersionInfo version2 = MobileAds.getVersion();
                return new m1b(version2.getMajorVersion(), version2.getMinorVersion(), version2.getMicroVersion());
            default:
                VersionInfo version3 = MobileAds.getVersion();
                return new m1b(version3.getMajorVersion(), version3.getMinorVersion(), version3.getMicroVersion());
        }
    }
}
