package io.bidmachine;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.az5;
import defpackage.dk0;
import defpackage.ek0;
import defpackage.j4c;
import defpackage.jl5;
import defpackage.qf;
import defpackage.w10;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class BidMachineFetcher {
    public static final String AD_TYPE_DISPLAY = "display";
    public static final String AD_TYPE_NATIVE = "native";
    public static final String AD_TYPE_VIDEO = "video";
    public static final String KEY_AD_TYPE = "bm_ad_type";
    public static final String KEY_ID = "bm_id";
    public static final String KEY_NETWORK_KEY = "bm_network_key";
    public static final String KEY_PRICE = "bm_pf";
    private static final String TAG = "BidMachineFetcher";
    private static final BigDecimal PRICE_ROUNDING = new BigDecimal("0.01");
    private static final RoundingMode PRICE_ROUNDING_MODE = RoundingMode.CEILING;
    static EnumMap<AdsType, Map<String, AdRequest>> cachedRequests = new EnumMap<>(AdsType.class);

    @Nullable
    public static Map<String, String> fetch(@NonNull AdRequest adRequest) {
        az5.b(TAG, new dk0(adRequest, 0));
        Map<String, String> map = toMap(adRequest);
        String str = map.get(KEY_ID);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        AdsType adsType = adRequest.getAdsType();
        adRequest.addListener(new h());
        synchronized (BidMachineFetcher.class) {
            try {
                Map<String, AdRequest> map2 = cachedRequests.get(adsType);
                if (map2 == null) {
                    map2 = new HashMap<>();
                    cachedRequests.put(adsType, map2);
                }
                map2.put(str, adRequest);
            } catch (Throwable th) {
                throw th;
            }
        }
        return map;
    }

    @Nullable
    public static String identifyAdType(@Nullable CreativeFormat creativeFormat) {
        if (creativeFormat == null) {
            return null;
        }
        int i2 = ek0.a[creativeFormat.ordinal()];
        if (i2 == 1) {
            return "display";
        }
        if (i2 == 2) {
            return "video";
        }
        if (i2 != 3) {
            return null;
        }
        return "native";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$fetch$0(AdRequest adRequest) {
        return String.format("fetch - %s", adRequest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$release$1(String str) {
        return jl5.h("release - ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$toMap$2(AdRequest adRequest) {
        return String.format("toMap - %s", adRequest);
    }

    @Nullable
    public static <T extends AdRequest> T release(@NonNull AdsType adsType, @Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            az5.b(TAG, new qf(str, 6));
            synchronized (BidMachineFetcher.class) {
                try {
                    Map<String, AdRequest> map = cachedRequests.get(adsType);
                    if (map == null) {
                        return null;
                    }
                    try {
                        return (T) map.remove(str);
                    } catch (Exception unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return null;
    }

    private static String roundPrice(double d) {
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(d));
        BigDecimal bigDecimal2 = PRICE_ROUNDING;
        if (bigDecimal2.signum() != 0) {
            bigDecimal = bigDecimal.divide(bigDecimal2, 0, PRICE_ROUNDING_MODE).multiply(bigDecimal2);
        }
        return bigDecimal.setScale(bigDecimal2.scale(), RoundingMode.HALF_UP).toString();
    }

    @NonNull
    public static Map<String, String> toMap(@NonNull AdRequest adRequest) {
        az5.b(TAG, new dk0(adRequest, 1));
        HashMap map = new HashMap();
        w10 auctionResult = adRequest.getAuctionResult();
        if (auctionResult == null) {
            return map;
        }
        j4c j4cVar = (j4c) auctionResult;
        map.put(KEY_ID, j4cVar.a);
        map.put(KEY_PRICE, roundPrice(j4cVar.c));
        map.put(KEY_NETWORK_KEY, j4cVar.g);
        String strIdentifyAdType = identifyAdType(j4cVar.f3367i);
        if (strIdentifyAdType != null) {
            map.put(KEY_AD_TYPE, strIdentifyAdType);
        }
        map.putAll(j4cVar.j);
        return map;
    }

    @Nullable
    public static <T extends AdRequest> T release(@NonNull AdsType adsType, @NonNull Map<String, String> map) {
        return (T) release(adsType, map.get(KEY_ID));
    }

    @Nullable
    public static <T extends AdRequest> T release(@NonNull T t) {
        w10 auctionResult = t.getAuctionResult();
        if (auctionResult != null) {
            return (T) release(t.getAdsType(), ((j4c) auctionResult).a);
        }
        return null;
    }
}
