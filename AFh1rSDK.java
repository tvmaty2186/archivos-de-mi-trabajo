package com.appsflyer.internal;

import androidx.annotation.Nullable;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import defpackage.zg0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AFh1rSDK {
    public String AFAdRevenueData;

    @Nullable
    public String areAllFieldsValid;
    public String component1;
    public int component2;
    public String component3;
    public String component4;
    private byte[] copydefault;
    private final boolean equals;

    @Nullable
    public Map<String, Object> getCurrencyIso4217Code;

    @Nullable
    public AppsFlyerRequestListener getMediationNetwork;

    @Nullable
    public String getMonetizationNetwork;
    public Map<String, Object> getRevenue;

    public AFh1rSDK(@Nullable String str, @Nullable String str2, @Nullable Boolean bool) {
        this.getRevenue = new HashMap();
        this.component3 = str;
        this.component1 = str2;
        this.equals = bool != null ? bool.booleanValue() : true;
    }

    public static boolean AFAdRevenueData(double d) {
        if (d < 0.0d || d >= 1.0d) {
            return false;
        }
        if (d == 0.0d) {
            return true;
        }
        int i2 = (int) (1.0d / d);
        if (i2 + 1 > 0) {
            return ((int) ((Math.random() * ((double) i2)) + 1.0d)) != i2;
        }
        zg0.p("Unsupported max value");
        return false;
    }

    public boolean areAllFieldsValid() {
        return false;
    }

    public boolean component1() {
        return true;
    }

    public boolean component2() {
        return true;
    }

    public final AFh1rSDK getCurrencyIso4217Code(int i2) {
        this.component2 = i2;
        synchronized (this.getRevenue) {
            try {
                if (this.getRevenue.containsKey("counter")) {
                    this.getRevenue.put("counter", Integer.toString(i2));
                }
                if (this.getRevenue.containsKey("launch_counter")) {
                    this.getRevenue.put("launch_counter", Integer.toString(i2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    public final boolean getMediationNetwork() {
        return this.component3 == null && this.AFAdRevenueData == null;
    }

    public abstract AFe1mSDK getMonetizationNetwork();

    public final AFh1rSDK getMonetizationNetwork(String str, Object obj) {
        synchronized (this.getRevenue) {
            this.getRevenue.put(str, obj);
        }
        return this;
    }

    public final boolean getRevenue() {
        return this.equals;
    }

    public final AFh1rSDK getMonetizationNetwork(byte[] bArr) {
        this.copydefault = bArr;
        return this;
    }

    public AFh1rSDK() {
        this(null, null, null);
    }

    public final byte[] AFAdRevenueData() {
        return this.copydefault;
    }

    public final AFh1rSDK getCurrencyIso4217Code(Map<String, ?> map) {
        synchronized (map) {
            this.getRevenue.putAll(map);
        }
        return this;
    }

    public boolean getCurrencyIso4217Code() {
        return true;
    }
}
