package com.appsflyer.internal;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFf1pSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int getCurrencyIso4217Code = 1;
    private static long getMediationNetwork;
    private static int getMonetizationNetwork;

    static {
        getRevenue();
        Color.red(0);
        int i2 = getMonetizationNetwork + 71;
        getCurrencyIso4217Code = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @NonNull
    private static AFi1uSDK AFAdRevenueData(@NonNull AFi1wSDK aFi1wSDK, @Nullable String str, @NonNull String str2, @NonNull String str3) {
        String string;
        if (str == null) {
            return new AFi1uSDK(aFi1wSDK.getMediationNetwork == AFh1aSDK.DEFAULT, AFi1ySDK.NA);
        }
        Object[] objArr = new Object[1];
        a("⼇⼴퀀휲迁棡ጧ僼ྌ\ue8a9鍪키辻ೂ桱\u139d偭ཾ\ue83a鏞퀕輤栂ሁ凝\u0ee3\ue9ca鉄톃躒榒ሀ光๙\ue95b銽텱踄椣ዠ儹ර\ueaeb鄫틡趇檳ᄥ动ර\uea7d醘퉐赦橅ᇃ刘ഭ\uea0c逍폀貣比ေ压ಙ\ueb9c逍", ViewConfiguration.getKeyRepeatTimeout() >> 16, objArr);
        String strIntern = ((String) objArr[0]).intern();
        if (aFi1wSDK.getMediationNetwork == AFh1aSDK.CUSTOM) {
            string = new StringBuilder(str2).reverse().toString();
        } else {
            string = "";
            str3 = strIntern;
        }
        boolean zEquals = getMediationNetwork(new StringBuilder(str3).reverse().toString(), aFi1wSDK.getRevenue, "android", "v1", string).equals(str);
        return new AFi1uSDK(zEquals, zEquals ? AFi1ySDK.SUCCESS : AFi1ySDK.FAILURE);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    private static void a(String str, int i2, Object[] objArr) {
        int i3 = $10 + 85;
        $11 = i3 % 128;
        Object charArray = str;
        if (i3 % 2 == 0) {
            int i4 = 2 / 0;
            if (str != null) {
                charArray = str;
                charArray = str.toCharArray();
            }
        } else if (str != null) {
            charArray = str;
            charArray = str.toCharArray();
        }
        charArray = str;
        AFk1eSDK aFk1eSDK = new AFk1eSDK();
        char[] mediationNetwork = AFk1eSDK.getMediationNetwork(getMediationNetwork ^ (-3354649278354375123L), (char[]) charArray, i2);
        aFk1eSDK.getMonetizationNetwork = 4;
        while (true) {
            int i5 = aFk1eSDK.getMonetizationNetwork;
            if (i5 >= mediationNetwork.length) {
                break;
            }
            $10 = ($11 + 81) % 128;
            int i6 = i5 - 4;
            aFk1eSDK.AFAdRevenueData = i6;
            mediationNetwork[i5] = (char) (((long) (mediationNetwork[i5] ^ mediationNetwork[i5 % 4])) ^ (((long) i6) * (getMediationNetwork ^ (-3354649278354375123L))));
            aFk1eSDK.getMonetizationNetwork = i5 + 1;
        }
        String str2 = new String(mediationNetwork, 4, mediationNetwork.length - 4);
        int i7 = $10 + 89;
        $11 = i7 % 128;
        if (i7 % 2 == 0) {
            throw null;
        }
        objArr[0] = str2;
    }

    private static String getMediationNetwork(String str, String str2, String str3, String str4, String str5) {
        String currencyIso4217Code = AFj1cSDK.getCurrencyIso4217Code(TextUtils.join("\u2063", new String[]{str2, str3, str4, str5, ""}), str);
        if (currencyIso4217Code.length() < 12) {
            int i2 = getMonetizationNetwork + 97;
            getCurrencyIso4217Code = i2 % 128;
            if (i2 % 2 != 0) {
                return currencyIso4217Code;
            }
            throw null;
        }
        String strSubstring = currencyIso4217Code.substring(0, 12);
        int i3 = getCurrencyIso4217Code + 99;
        getMonetizationNetwork = i3 % 128;
        if (i3 % 2 == 0) {
            return strSubstring;
        }
        throw null;
    }

    @NonNull
    public final AFi1uSDK getRevenue(@NonNull AFi1wSDK aFi1wSDK, @Nullable String str, @NonNull String str2, @NonNull String str3) {
        if (aFi1wSDK != null) {
            int i2 = getMonetizationNetwork + 29;
            getCurrencyIso4217Code = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            if (str2 != null && str3 != null) {
                return AFAdRevenueData(aFi1wSDK, str, str2, str3);
            }
        }
        getCurrencyIso4217Code = (getMonetizationNetwork + 13) % 128;
        AFi1uSDK aFi1uSDK = new AFi1uSDK(false, AFi1ySDK.INTERNAL_ERROR);
        int i3 = getMonetizationNetwork + 107;
        getCurrencyIso4217Code = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 42 / 0;
        }
        return aFi1uSDK;
    }

    public static void getRevenue() {
        getMediationNetwork = 4996898246800171487L;
    }
}
