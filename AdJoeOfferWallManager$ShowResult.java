package com.newleaf.app.android.victor.ad;

import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"com/newleaf/app/android/victor/ad/AdJoeOfferWallManager$ShowResult", "", "Lcom/newleaf/app/android/victor/ad/AdJoeOfferWallManager$ShowResult;", "CATALOG_CLOSED", "LAUNCH_FAILED", "ACTIVITY_DESTROYED", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
final class AdJoeOfferWallManager$ShowResult {
    public static final AdJoeOfferWallManager$ShowResult ACTIVITY_DESTROYED;
    public static final AdJoeOfferWallManager$ShowResult CATALOG_CLOSED;
    public static final AdJoeOfferWallManager$ShowResult LAUNCH_FAILED;
    public static final /* synthetic */ AdJoeOfferWallManager$ShowResult[] a;
    public static final /* synthetic */ EnumEntries b;

    static {
        AdJoeOfferWallManager$ShowResult adJoeOfferWallManager$ShowResult = new AdJoeOfferWallManager$ShowResult("CATALOG_CLOSED", 0);
        CATALOG_CLOSED = adJoeOfferWallManager$ShowResult;
        AdJoeOfferWallManager$ShowResult adJoeOfferWallManager$ShowResult2 = new AdJoeOfferWallManager$ShowResult("LAUNCH_FAILED", 1);
        LAUNCH_FAILED = adJoeOfferWallManager$ShowResult2;
        AdJoeOfferWallManager$ShowResult adJoeOfferWallManager$ShowResult3 = new AdJoeOfferWallManager$ShowResult("ACTIVITY_DESTROYED", 2);
        ACTIVITY_DESTROYED = adJoeOfferWallManager$ShowResult3;
        AdJoeOfferWallManager$ShowResult[] adJoeOfferWallManager$ShowResultArr = {adJoeOfferWallManager$ShowResult, adJoeOfferWallManager$ShowResult2, adJoeOfferWallManager$ShowResult3};
        a = adJoeOfferWallManager$ShowResultArr;
        b = kotlin.enums.a.a(adJoeOfferWallManager$ShowResultArr);
    }

    @NotNull
    public static EnumEntries getEntries() {
        return b;
    }

    public static AdJoeOfferWallManager$ShowResult valueOf(String str) {
        return (AdJoeOfferWallManager$ShowResult) Enum.valueOf(AdJoeOfferWallManager$ShowResult.class, str);
    }

    public static AdJoeOfferWallManager$ShowResult[] values() {
        return (AdJoeOfferWallManager$ShowResult[]) a.clone();
    }
}
