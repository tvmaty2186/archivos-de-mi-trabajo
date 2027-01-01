package com.appsflyer.internal;

import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFf1qSDK extends AFe1sSDK<AFf1nSDK> {
    private final AFf1pSDK areAllFieldsValid;

    @Nullable
    public final AFf1mSDK component1;
    public AFi1vSDK component2;
    private final AFc1pSDK component3;

    @Nullable
    public AFf1nSDK component4;
    private final AFd1oSDK copy;
    private final AFf1iSDK copydefault;
    private final AFf1lSDK equals;
    private final AFf1gSDK hashCode;
    private final String toString;

    public AFf1qSDK(@NonNull AFf1pSDK aFf1pSDK, @NonNull AFc1pSDK aFc1pSDK, @NonNull AFf1gSDK aFf1gSDK, @NonNull AFf1lSDK aFf1lSDK, @NonNull AFd1oSDK aFd1oSDK, @NonNull AFf1iSDK aFf1iSDK, @NonNull String str, @Nullable AFf1mSDK aFf1mSDK) {
        super(AFe1mSDK.RC_CDN, new AFe1mSDK[0], "UpdateRemoteConfiguration");
        this.component4 = null;
        this.areAllFieldsValid = aFf1pSDK;
        this.component3 = aFc1pSDK;
        this.hashCode = aFf1gSDK;
        this.equals = aFf1lSDK;
        this.copy = aFd1oSDK;
        this.copydefault = aFf1iSDK;
        this.toString = str;
        this.component1 = aFf1mSDK;
    }

    private void AFAdRevenueData(String str, long j, AFi1ySDK aFi1ySDK, @Nullable String str2, @Nullable AFd1aSDK<AFi1wSDK> aFd1aSDK) {
        getRevenue(str, j, aFd1aSDK, aFd1aSDK != null ? aFd1aSDK.getBody() : null, aFi1ySDK, str2 != null ? str2 : null, null);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0051  */
    /* JADX WARN: Code duplicated, block: B:17:0x0065 A[Catch: all -> 0x0135, IOException -> 0x0138, TryCatch #6 {IOException -> 0x0138, all -> 0x0135, blocks: (B:15:0x005d, B:17:0x0065, B:19:0x008c, B:21:0x00a6, B:24:0x00b3, B:26:0x00bf, B:32:0x012f, B:46:0x0150, B:48:0x0162, B:50:0x0168, B:52:0x0188), top: B:70:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:19:0x008c A[Catch: all -> 0x0135, IOException -> 0x0138, TryCatch #6 {IOException -> 0x0138, all -> 0x0135, blocks: (B:15:0x005d, B:17:0x0065, B:19:0x008c, B:21:0x00a6, B:24:0x00b3, B:26:0x00bf, B:32:0x012f, B:46:0x0150, B:48:0x0162, B:50:0x0168, B:52:0x0188), top: B:70:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0168 A[Catch: all -> 0x0135, IOException -> 0x0138, TryCatch #6 {IOException -> 0x0138, all -> 0x0135, blocks: (B:15:0x005d, B:17:0x0065, B:19:0x008c, B:21:0x00a6, B:24:0x00b3, B:26:0x00bf, B:32:0x012f, B:46:0x0150, B:48:0x0162, B:50:0x0168, B:52:0x0188), top: B:70:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0188 A[Catch: all -> 0x0135, IOException -> 0x0138, TRY_LEAVE, TryCatch #6 {IOException -> 0x0138, all -> 0x0135, blocks: (B:15:0x005d, B:17:0x0065, B:19:0x008c, B:21:0x00a6, B:24:0x00b3, B:26:0x00bf, B:32:0x012f, B:46:0x0150, B:48:0x0162, B:50:0x0168, B:52:0x0188), top: B:70:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:70:0x005d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private AFf1nSDK component3() throws InterruptedException, InterruptedIOException {
        String currencyIso4217Code;
        AFLogger aFLogger;
        AFg1cSDK aFg1cSDK;
        AFd1aSDK<AFi1wSDK> mediationNetwork;
        String currencyIso4217Code2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = this.toString;
        String currencyIso4217Code3 = this.hashCode.getCurrencyIso4217Code();
        if (currencyIso4217Code3 == null || currencyIso4217Code3.trim().length() == 0) {
            AFLogger.INSTANCE.w(AFg1cSDK.REMOTE_CONTROL, "Dev key is not set, SDK is not started.");
        } else {
            if (str == null) {
                AFLogger.INSTANCE.w(AFg1cSDK.REMOTE_CONTROL, "Can't create CDN token, domain or version is not provided.");
            } else {
                currencyIso4217Code = AFj1cSDK.getCurrencyIso4217Code(TextUtils.join("\u2063", new String[]{"appsflyersdk.com", str, this.component3.getRevenue.getRevenue.getPackageName()}), currencyIso4217Code3);
            }
            if (currencyIso4217Code == null) {
                AFLogger.INSTANCE.v(AFg1cSDK.REMOTE_CONTROL, "can't create CDN token, skipping fetch config");
                return AFf1nSDK.FAILURE;
            }
            try {
                if (this.copydefault.getRevenue()) {
                    AFLogger.INSTANCE.d(AFg1cSDK.REMOTE_CONTROL, "active config is valid, skipping fetch");
                    return AFf1nSDK.USE_CACHED;
                }
                aFLogger = AFLogger.INSTANCE;
                aFg1cSDK = AFg1cSDK.REMOTE_CONTROL;
                aFLogger.i(aFg1cSDK, "Cached config is expired, updating...");
                mediationNetwork = this.copy.getRevenue(this.copydefault.AFAdRevenueData(), this.copydefault.getMediationNetwork(), currencyIso4217Code, 1500).getMediationNetwork();
                if (mediationNetwork.isSuccessful()) {
                    AFAdRevenueData(currencyIso4217Code, jCurrentTimeMillis, null, null, mediationNetwork);
                    StringBuilder sb = new StringBuilder("failed to fetch remote config from CDN with status code: ");
                    sb.append(mediationNetwork.getStatusCode());
                    aFLogger.w(aFg1cSDK, sb.toString());
                    return AFf1nSDK.FAILURE;
                }
                AFi1wSDK body = mediationNetwork.getBody();
                String revenue = mediationNetwork.getRevenue("x-amz-meta-af-auth-v1");
                String revenue2 = mediationNetwork.getRevenue("CF-Cache-Status");
                currencyIso4217Code2 = this.hashCode.getCurrencyIso4217Code();
                if (currencyIso4217Code2 != null || currencyIso4217Code2.trim().length() == 0) {
                    aFLogger.w(aFg1cSDK, "Dev key is not set, SDK is not started.");
                    return AFf1nSDK.FAILURE;
                }
                AFi1uSDK revenue3 = this.areAllFieldsValid.getRevenue(body, revenue, currencyIso4217Code, currencyIso4217Code2);
                if (!revenue3.AFAdRevenueData()) {
                    AFAdRevenueData(currencyIso4217Code, jCurrentTimeMillis, revenue3.getMediationNetwork, revenue2, mediationNetwork);
                    aFLogger.w(aFg1cSDK, "fetched config is not valid (MITM?) refuse to use it.");
                    return AFf1nSDK.FAILURE;
                }
                long monetizationNetwork = this.copydefault.getMonetizationNetwork();
                StringBuilder sb2 = new StringBuilder("using max-age fallback: ");
                sb2.append(monetizationNetwork);
                sb2.append(" seconds");
                aFLogger.v(aFg1cSDK, sb2.toString());
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                AFf1lSDK aFf1lSDK = this.equals;
                String str2 = currencyIso4217Code;
                try {
                    try {
                        aFf1lSDK.AFAdRevenueData.getCurrencyIso4217Code("af_remote_config", Base64.encodeToString(body.getRevenue.getBytes(Charset.defaultCharset()), 2));
                        aFf1lSDK.getMediationNetwork = aFf1lSDK.getMonetizationNetwork;
                        aFf1lSDK.AFAdRevenueData.getRevenue("af_rc_timestamp", jCurrentTimeMillis2);
                        aFf1lSDK.AFAdRevenueData.getRevenue("af_rc_max_age", monetizationNetwork);
                        aFf1lSDK.getMonetizationNetwork = body;
                        aFf1lSDK.getRevenue = jCurrentTimeMillis2;
                        aFf1lSDK.getCurrencyIso4217Code = monetizationNetwork;
                        StringBuilder sb3 = new StringBuilder("Config successfully updated, timeToLive: ");
                        sb3.append(monetizationNetwork);
                        sb3.append(" seconds");
                        aFLogger.d(aFg1cSDK, sb3.toString());
                        AFAdRevenueData(str2, jCurrentTimeMillis, revenue3.getMediationNetwork, revenue2, mediationNetwork);
                        return AFf1nSDK.SUCCESS;
                    } catch (IOException e) {
                        e = e;
                        currencyIso4217Code = str2;
                        jCurrentTimeMillis = jCurrentTimeMillis;
                        IOException iOException = e;
                        AFLogger aFLogger2 = AFLogger.INSTANCE;
                        AFg1cSDK aFg1cSDK2 = AFg1cSDK.REMOTE_CONTROL;
                        StringBuilder sb4 = new StringBuilder("failed to fetch remote config: ");
                        sb4.append(iOException.getMessage());
                        aFLogger2.e(aFg1cSDK2, sb4.toString(), iOException, true, false, false);
                        getRevenue(currencyIso4217Code, jCurrentTimeMillis, iOException instanceof ParsingException ? ((ParsingException) iOException).getRawResponse() : null, null, null, null, iOException);
                        if (iOException.getCause() instanceof InterruptedIOException) {
                            throw ((InterruptedIOException) iOException.getCause());
                        }
                        return AFf1nSDK.FAILURE;
                    } catch (Throwable th) {
                        th = th;
                        currencyIso4217Code = str2;
                        jCurrentTimeMillis = jCurrentTimeMillis;
                        Throwable th2 = th;
                        AFLogger aFLogger3 = AFLogger.INSTANCE;
                        AFg1cSDK aFg1cSDK3 = AFg1cSDK.REMOTE_CONTROL;
                        StringBuilder sb5 = new StringBuilder("failed to update remote config: ");
                        sb5.append(th2.getMessage());
                        aFLogger3.e(aFg1cSDK3, sb5.toString(), th2, true, false, false);
                        getRevenue(currencyIso4217Code, jCurrentTimeMillis, null, null, null, null, th2);
                        if (th2.getCause() instanceof InterruptedException) {
                            throw ((InterruptedException) th2.getCause());
                        }
                        return AFf1nSDK.FAILURE;
                    }
                } catch (IOException e2) {
                    e = e2;
                    currencyIso4217Code = str2;
                } catch (Throwable th3) {
                    th = th3;
                    currencyIso4217Code = str2;
                }
            } catch (IOException e3) {
                e = e3;
            } catch (Throwable th4) {
                th = th4;
            }
        }
        currencyIso4217Code = null;
        if (currencyIso4217Code == null) {
            AFLogger.INSTANCE.v(AFg1cSDK.REMOTE_CONTROL, "can't create CDN token, skipping fetch config");
            return AFf1nSDK.FAILURE;
        }
        if (this.copydefault.getRevenue()) {
            AFLogger.INSTANCE.d(AFg1cSDK.REMOTE_CONTROL, "active config is valid, skipping fetch");
            return AFf1nSDK.USE_CACHED;
        }
        aFLogger = AFLogger.INSTANCE;
        aFg1cSDK = AFg1cSDK.REMOTE_CONTROL;
        aFLogger.i(aFg1cSDK, "Cached config is expired, updating...");
        mediationNetwork = this.copy.getRevenue(this.copydefault.AFAdRevenueData(), this.copydefault.getMediationNetwork(), currencyIso4217Code, 1500).getMediationNetwork();
        if (mediationNetwork.isSuccessful()) {
            AFAdRevenueData(currencyIso4217Code, jCurrentTimeMillis, null, null, mediationNetwork);
            StringBuilder sb6 = new StringBuilder("failed to fetch remote config from CDN with status code: ");
            sb6.append(mediationNetwork.getStatusCode());
            aFLogger.w(aFg1cSDK, sb6.toString());
            return AFf1nSDK.FAILURE;
        }
        AFi1wSDK body2 = mediationNetwork.getBody();
        String revenue4 = mediationNetwork.getRevenue("x-amz-meta-af-auth-v1");
        String revenue5 = mediationNetwork.getRevenue("CF-Cache-Status");
        currencyIso4217Code2 = this.hashCode.getCurrencyIso4217Code();
        if (currencyIso4217Code2 != null) {
        }
        aFLogger.w(aFg1cSDK, "Dev key is not set, SDK is not started.");
        return AFf1nSDK.FAILURE;
    }

    private void getRevenue(String str, long j, @Nullable AFd1aSDK<?> aFd1aSDK, AFi1wSDK aFi1wSDK, AFi1ySDK aFi1ySDK, @Nullable String str2, @Nullable Throwable th) {
        long j2;
        int statusCode;
        Throwable th2;
        if (aFd1aSDK != null) {
            j2 = aFd1aSDK.getMediationNetwork.getMonetizationNetwork;
            statusCode = aFd1aSDK.getStatusCode();
        } else {
            j2 = 0;
            statusCode = 0;
        }
        int i2 = statusCode;
        if (th instanceof HttpException) {
            Throwable cause = th.getCause();
            j2 = ((HttpException) th).getMetrics().getMonetizationNetwork;
            th2 = cause;
        } else {
            th2 = th;
        }
        this.component2 = new AFi1vSDK(aFi1wSDK != null ? aFi1wSDK.AFAdRevenueData : null, str, j2, System.currentTimeMillis() - j, i2, aFi1ySDK, str2, th2);
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    public final boolean getCurrencyIso4217Code() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    public final long getMonetizationNetwork() {
        return 1500L;
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    @NonNull
    public final AFe1rSDK getRevenue() throws Exception {
        try {
            AFf1nSDK aFf1nSDKComponent3 = component3();
            this.component4 = aFf1nSDKComponent3;
            if (aFf1nSDKComponent3 == AFf1nSDK.FAILURE) {
                return AFe1rSDK.FAILURE;
            }
            return AFe1rSDK.SUCCESS;
        } catch (InterruptedIOException e) {
            e = e;
            AFLogger.INSTANCE.e(AFg1cSDK.REMOTE_CONTROL, "RC update config failed", e, false, false, false);
            this.component4 = AFf1nSDK.FAILURE;
            return AFe1rSDK.TIMEOUT;
        } catch (InterruptedException e2) {
            e = e2;
            AFLogger.INSTANCE.e(AFg1cSDK.REMOTE_CONTROL, "RC update config failed", e, false, false, false);
            this.component4 = AFf1nSDK.FAILURE;
            return AFe1rSDK.TIMEOUT;
        } catch (SocketTimeoutException unused) {
            this.component4 = AFf1nSDK.FAILURE;
            return AFe1rSDK.TIMEOUT;
        }
    }
}
