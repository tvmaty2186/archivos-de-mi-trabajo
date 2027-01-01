package com.appsflyer.internal;

import java.security.SecureRandom;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lcom/appsflyer/internal/AFb1iSDK;", "", "<init>", "()V", "Lcom/appsflyer/internal/AFc1qSDK;", "p0", "", "getMediationNetwork", "(Lcom/appsflyer/internal/AFc1qSDK;)Ljava/lang/String;", "p1", "", "getRevenue", "(Ljava/lang/String;Lcom/appsflyer/internal/AFc1qSDK;)V", "getCurrencyIso4217Code", "Ljava/lang/String;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AFb1iSDK {

    @NotNull
    public static final AFb1iSDK INSTANCE = new AFb1iSDK();

    @Nullable
    private static String getCurrencyIso4217Code;

    private AFb1iSDK() {
    }

    @NotNull
    public static final synchronized String getMediationNetwork(@NotNull AFc1qSDK p0) {
        String str;
        try {
            p0.getClass();
            if (getCurrencyIso4217Code == null) {
                String monetizationNetwork = p0.getMonetizationNetwork("AF_INSTALLATION", (String) null);
                if (monetizationNetwork == null) {
                    monetizationNetwork = System.currentTimeMillis() + "-" + Math.abs(new SecureRandom().nextLong());
                    p0.getCurrencyIso4217Code("AF_INSTALLATION", monetizationNetwork);
                }
                getCurrencyIso4217Code = monetizationNetwork;
            }
            str = getCurrencyIso4217Code;
            str.getClass();
        } catch (Throwable th) {
            throw th;
        }
        return str;
    }

    public static final synchronized void getRevenue(@NotNull String p0, @NotNull AFc1qSDK p1) {
        p0.getClass();
        p1.getClass();
        getCurrencyIso4217Code = p0;
        p1.AFAdRevenueData("CUSTOM_INSTALL_ID_APPLIED", true);
        p1.getCurrencyIso4217Code("AF_INSTALLATION", p0);
    }
}
