package com.appsflyer.internal;

import android.util.Base64;
import com.appsflyer.AFLogger;
import java.util.Arrays;
import java.util.Scanner;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFc1rSDK {
    public String AFAdRevenueData;
    private byte[] getCurrencyIso4217Code;
    public String getMediationNetwork;
    String getMonetizationNetwork;
    public AFe1mSDK getRevenue;

    public AFc1rSDK(char[] cArr) {
        Scanner scanner = new Scanner(new String(cArr));
        while (scanner.hasNextLine()) {
            String strNextLine = scanner.nextLine();
            if (strNextLine.startsWith("url=")) {
                this.AFAdRevenueData = strNextLine.substring(4).trim();
            } else if (strNextLine.startsWith("version=")) {
                this.getMonetizationNetwork = strNextLine.substring(8).trim();
            } else if (strNextLine.startsWith("data=")) {
                this.getCurrencyIso4217Code = Base64.decode(strNextLine.substring(5).trim(), 2);
            } else if (strNextLine.startsWith("type=")) {
                String strTrim = strNextLine.substring(5).trim();
                try {
                    this.getRevenue = AFe1mSDK.valueOf(strTrim);
                } catch (Exception e) {
                    AFLogger.afErrorLog("CACHE: Unknown task type: ".concat(String.valueOf(strTrim)), e);
                }
            }
        }
        scanner.close();
    }

    public final byte[] AFAdRevenueData() {
        return this.getCurrencyIso4217Code;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && AFc1rSDK.class == obj.getClass()) {
            AFc1rSDK aFc1rSDK = (AFc1rSDK) obj;
            String str = this.getMonetizationNetwork;
            String str2 = aFc1rSDK.getMonetizationNetwork;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            if (!Arrays.equals(this.getCurrencyIso4217Code, aFc1rSDK.getCurrencyIso4217Code)) {
                return false;
            }
            String str3 = this.AFAdRevenueData;
            String str4 = aFc1rSDK.AFAdRevenueData;
            if (str3 == null ? str4 != null : !str3.equals(str4)) {
                return false;
            }
            String str5 = this.getMediationNetwork;
            String str6 = aFc1rSDK.getMediationNetwork;
            if (str5 == null ? str6 != null : !str5.equals(str6)) {
                return false;
            }
            if (this.getRevenue == aFc1rSDK.getRevenue) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.getMonetizationNetwork;
        int iHashCode = (Arrays.hashCode(this.getCurrencyIso4217Code) + ((str != null ? str.hashCode() : 0) * 31)) * 31;
        String str2 = this.AFAdRevenueData;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.getMediationNetwork;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        AFe1mSDK aFe1mSDK = this.getRevenue;
        return iHashCode3 + (aFe1mSDK != null ? aFe1mSDK.hashCode() : 0);
    }

    public AFc1rSDK(String str, byte[] bArr, String str2, AFe1mSDK aFe1mSDK) {
        this.AFAdRevenueData = str;
        this.getCurrencyIso4217Code = bArr;
        this.getMonetizationNetwork = str2;
        this.getRevenue = aFe1mSDK;
    }
}
