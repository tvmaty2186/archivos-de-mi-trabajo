package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import com.appsflyer.AppsFlyerProperties;
import defpackage.cd1;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\nJ!\u0010\u0012\u001a\u00020\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/tapjoy/TJPurchases;", "", "", "getPurchaseTotalCount", "()Ljava/lang/Integer;", "", "getPurchaseCurrency", "()Ljava/lang/String;", "", "getPurchaseTotalPrice", "()Ljava/lang/Double;", "", "getPurchaseLastTime", "()Ljava/lang/Long;", "getPurchaseLastPrice", AppsFlyerProperties.CURRENCY_CODE, "productPrice", "", "trackPurchase", "(Ljava/lang/String;Ljava/lang/Double;)V", "TapjoySDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TJPurchases {

    @NotNull
    public static final TJPurchases INSTANCE = new TJPurchases();
    public static String a;
    public static int b;
    public static double c;
    public static double d;
    public static long e;
    public static final TJKeyValueStorage f;

    static {
        Context context = TapjoyConnectCore.getInstance().getContext();
        if (context != null) {
            TJKeyValueStorage tJKeyValueStorage = new TJKeyValueStorage(context, TapjoyConstants.TJC_PREFERENCE);
            f = tJKeyValueStorage;
            SharedPreferences sharedPreferences = context.getSharedPreferences("fiverocks", 0);
            sharedPreferences.getClass();
            new TJPreferencesMigration(tJKeyValueStorage, sharedPreferences, kotlin.collections.b.h(new Pair("ptc", "pref_purchase_currency"), new Pair("pc", "pref_purchase_total_count"), new Pair("ptp", "pref_purchase_total_price"), new Pair("plp", "pref_purchase_last_price"), new Pair("lpt", "pref_purchase_last_time")), cd1.i("ptp", "plp")).migrateAllKeysIfExists();
            a = tJKeyValueStorage.getString("pref_purchase_currency", null);
            b = tJKeyValueStorage.getInt("pref_purchase_total_count", 0);
            c = tJKeyValueStorage.getDouble("pref_purchase_total_price", 0.0d);
            d = tJKeyValueStorage.getDouble("pref_purchase_last_price", 0.0d);
            e = tJKeyValueStorage.getLong("pref_purchase_last_time", 0L);
            String str = a;
            if (str != null && str.length() != 0) {
                tJKeyValueStorage.setValue("pref_purchase_currency", a);
            }
            int i2 = b;
            if (i2 > 0) {
                tJKeyValueStorage.setValue("pref_purchase_total_count", Integer.valueOf(i2));
            }
            double d2 = c;
            if (d2 > 0.0d) {
                tJKeyValueStorage.setValue("pref_purchase_total_price", Double.valueOf(d2));
            }
            double d3 = d;
            if (d3 > 0.0d) {
                tJKeyValueStorage.setValue("pref_purchase_last_price", Double.valueOf(d3));
            }
            long j = e;
            if (j <= 0) {
                return;
            }
            tJKeyValueStorage.setValue("pref_purchase_last_time", Long.valueOf(j));
        }
    }

    @NotNull
    public final String getPurchaseCurrency() {
        String str = a;
        return str == null ? "" : str;
    }

    @Nullable
    public final Double getPurchaseLastPrice() {
        double d2 = d;
        if (d2 > 0.0d) {
            return Double.valueOf(d2);
        }
        return null;
    }

    @Nullable
    public final Long getPurchaseLastTime() {
        long j = e;
        if (j > 0) {
            return Long.valueOf(j);
        }
        return null;
    }

    @Nullable
    public final Integer getPurchaseTotalCount() {
        int i2 = b;
        if (i2 > 0) {
            return Integer.valueOf(i2);
        }
        return null;
    }

    @Nullable
    public final Double getPurchaseTotalPrice() {
        double d2 = c;
        if (d2 > 0.0d) {
            return Double.valueOf(d2);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    public final void trackPurchase(@Nullable String currencyCode, @Nullable Double productPrice) {
        String string;
        String upperCase;
        String string2;
        String string3;
        if (currencyCode == null || (string3 = StringsKt.x0(currencyCode).toString()) == null || string3.length() != 0) {
            if (currencyCode == null || (string = StringsKt.x0(currencyCode).toString()) == null) {
                string = "";
            }
            if (string.length() == 3) {
                if (productPrice == null) {
                    TapjoyLog.e("Currency price is null");
                    return;
                }
                if (currencyCode == null || (string2 = StringsKt.x0(currencyCode).toString()) == null) {
                    upperCase = "";
                } else {
                    upperCase = string2.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                    if (upperCase == null) {
                        upperCase = "";
                    }
                }
                double dDoubleValue = productPrice.doubleValue();
                TJKeyValueStorage tJKeyValueStorage = f;
                int i2 = 1;
                if (tJKeyValueStorage != null) {
                    String string4 = tJKeyValueStorage.getString("pref_purchase_currency", null);
                    if (upperCase.equalsIgnoreCase(string4 != null ? string4 : "")) {
                        i2 = 1 + tJKeyValueStorage.getInt("pref_purchase_total_count", 0);
                        tJKeyValueStorage.setValue("pref_purchase_total_count", Integer.valueOf(i2));
                        dDoubleValue += tJKeyValueStorage.getDouble("pref_purchase_total_price", 0.0d);
                        tJKeyValueStorage.setValue("pref_purchase_total_price", Double.valueOf(dDoubleValue));
                    } else {
                        tJKeyValueStorage.setValue("pref_purchase_currency", upperCase);
                        tJKeyValueStorage.setValue("pref_purchase_total_count", 1);
                        tJKeyValueStorage.setValue("pref_purchase_total_price", productPrice);
                        tJKeyValueStorage.remove("pref_purchase_last_time");
                        tJKeyValueStorage.remove("pref_purchase_last_price");
                        e = 0L;
                        d = 0.0d;
                    }
                }
                b = i2;
                c = dDoubleValue;
                long jCurrentTimeMillis = System.currentTimeMillis();
                double dDoubleValue2 = productPrice.doubleValue();
                e = jCurrentTimeMillis;
                d = dDoubleValue2;
                if (jCurrentTimeMillis > 0 && tJKeyValueStorage != null) {
                    tJKeyValueStorage.setValue("pref_purchase_last_time", Long.valueOf(jCurrentTimeMillis));
                }
                double d2 = d;
                if (d2 > 0.0d && tJKeyValueStorage != null) {
                    tJKeyValueStorage.setValue("pref_purchase_last_price", Double.valueOf(d2));
                }
                a = upperCase;
                if (upperCase.length() != 0 && tJKeyValueStorage != null) {
                    tJKeyValueStorage.setValue("pref_purchase_currency", a);
                }
                TapjoyLog.i("TrackPurchase called");
                return;
            }
        }
        TapjoyLog.e("Invalid currency code");
    }
}
