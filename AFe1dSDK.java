package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import com.appsflyer.internal.components.queue.exceptions.CreateHttpCallException;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AFe1dSDK<Result> extends AFe1sSDK<AFd1aSDK<Result>> {
    protected final AFd1pSDK areAllFieldsValid;
    protected final AFd1oSDK component1;

    @Nullable
    public AFd1aSDK<Result> component2;
    public final AFf1gSDK component3;
    private AFc1vSDK component4;

    @Nullable
    private String hashCode;

    public AFe1dSDK(@NonNull AFe1mSDK aFe1mSDK, @NonNull AFe1mSDK[] aFe1mSDKArr, @NonNull AFc1dSDK aFc1dSDK, @Nullable String str, @Nullable String str2) {
        this(aFe1mSDK, aFe1mSDKArr, aFc1dSDK.getMediationNetwork(), aFc1dSDK.AFInAppEventParameterName(), aFc1dSDK.copydefault(), aFc1dSDK.AFInAppEventType(), str);
        this.hashCode = str2;
    }

    private void getCurrencyIso4217Code(AFd1cSDK aFd1cSDK) {
        String str = this.hashCode;
        this.hashCode = this.component4.AFAdRevenueData(new AFc1rSDK(aFd1cSDK.AFAdRevenueData, aFd1cSDK.AFAdRevenueData(), "6.17.1", this.getCurrencyIso4217Code));
        if (str != null) {
            this.component4.getRevenue(str);
        }
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    public final void AFAdRevenueData() {
        String currencyIso4217Code;
        super.AFAdRevenueData();
        if (!copydefault() || (currencyIso4217Code = this.component3.getCurrencyIso4217Code()) == null || currencyIso4217Code.trim().isEmpty()) {
            return;
        }
        AFd1nSDK<Result> currencyIso4217Code2 = getCurrencyIso4217Code(currencyIso4217Code);
        if (currencyIso4217Code2 != null) {
            getCurrencyIso4217Code(currencyIso4217Code2.getCurrencyIso4217Code);
        } else {
            AFLogger.INSTANCE.e(AFg1cSDK.HTTP_CLIENT, "Failed to create a cached HTTP call", new CreateHttpCallException("createHttpCall returned null"), false, false);
        }
    }

    public boolean a_() {
        return true;
    }

    @Nullable
    public abstract AppsFlyerRequestListener component3();

    public abstract boolean copydefault();

    @Nullable
    public abstract AFd1nSDK<Result> getCurrencyIso4217Code(@NonNull String str);

    @Override // com.appsflyer.internal.AFe1sSDK
    public void getMediationNetwork() {
        String str;
        if (this.getMediationNetwork == AFe1rSDK.SUCCESS) {
            String str2 = this.hashCode;
            if (str2 != null) {
                this.component4.getRevenue(str2);
                return;
            }
            return;
        }
        if (getCurrencyIso4217Code() || (str = this.hashCode) == null) {
            return;
        }
        this.component4.getRevenue(str);
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    public long getMonetizationNetwork() {
        return ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    @NonNull
    public AFe1rSDK getRevenue() throws Exception {
        if (a_() && this.component3.getRevenue()) {
            AppsFlyerRequestListener appsFlyerRequestListenerComponent3 = component3();
            if (appsFlyerRequestListenerComponent3 != null) {
                appsFlyerRequestListenerComponent3.onError(11, "Skipping event because 'isStopped' is true");
            }
            throw new AFe1oSDK();
        }
        String currencyIso4217Code = this.component3.getCurrencyIso4217Code();
        if (currencyIso4217Code == null || currencyIso4217Code.trim().isEmpty()) {
            AppsFlyerRequestListener appsFlyerRequestListenerComponent4 = component3();
            if (appsFlyerRequestListenerComponent4 != null) {
                appsFlyerRequestListenerComponent4.onError(41, "No dev key");
            }
            throw new AFe1nSDK();
        }
        AFd1nSDK<Result> currencyIso4217Code2 = getCurrencyIso4217Code(currencyIso4217Code);
        if (currencyIso4217Code2 == null) {
            AFLogger.INSTANCE.e(AFg1cSDK.HTTP_CLIENT, "Failed to create a cached HTTP call", new CreateHttpCallException("createHttpCall returned null"), false, false);
            return AFe1rSDK.FAILURE;
        }
        if (copydefault()) {
            getCurrencyIso4217Code(currencyIso4217Code2.getCurrencyIso4217Code);
        }
        AFd1aSDK<Result> mediationNetwork = currencyIso4217Code2.getMediationNetwork();
        this.component2 = mediationNetwork;
        this.areAllFieldsValid.getMonetizationNetwork(currencyIso4217Code2.getCurrencyIso4217Code.AFAdRevenueData, mediationNetwork.getStatusCode(), mediationNetwork.getBody().toString());
        AppsFlyerRequestListener appsFlyerRequestListenerComponent5 = component3();
        if (appsFlyerRequestListenerComponent5 != null) {
            if (mediationNetwork.isSuccessful()) {
                appsFlyerRequestListenerComponent5.onSuccess();
            } else {
                StringBuilder sb = new StringBuilder("Status code failure ");
                sb.append(mediationNetwork.getStatusCode());
                appsFlyerRequestListenerComponent5.onError(50, sb.toString());
            }
        }
        return mediationNetwork.isSuccessful() ? AFe1rSDK.SUCCESS : AFe1rSDK.FAILURE;
    }

    public AFe1dSDK(@NonNull AFe1mSDK aFe1mSDK, @NonNull AFe1mSDK[] aFe1mSDKArr, @NonNull AFc1dSDK aFc1dSDK, @Nullable String str) {
        this(aFe1mSDK, aFe1mSDKArr, aFc1dSDK.getMediationNetwork(), aFc1dSDK.AFInAppEventParameterName(), aFc1dSDK.copydefault(), aFc1dSDK.AFInAppEventType(), str);
    }

    private AFe1dSDK(@NonNull AFe1mSDK aFe1mSDK, @NonNull AFe1mSDK[] aFe1mSDKArr, @NonNull AFd1oSDK aFd1oSDK, @NonNull AFf1gSDK aFf1gSDK, @NonNull AFd1pSDK aFd1pSDK, @NonNull AFc1vSDK aFc1vSDK, @Nullable String str) {
        super(aFe1mSDK, aFe1mSDKArr, str);
        this.component1 = aFd1oSDK;
        this.component3 = aFf1gSDK;
        this.areAllFieldsValid = aFd1pSDK;
        this.component4 = aFc1vSDK;
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    public boolean getCurrencyIso4217Code() {
        if (component1() instanceof AFe1oSDK) {
            return false;
        }
        if (this.getMediationNetwork == AFe1rSDK.TIMEOUT) {
            return true;
        }
        Throwable thComponent1 = component1();
        return (thComponent1 instanceof IOException) && !(thComponent1 instanceof ParsingException);
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    public final void getRevenue(Throwable th) {
        Throwable th2;
        boolean z = !(th instanceof HttpException);
        if (th instanceof AFe1oSDK) {
            th2 = th;
            AFLogger.INSTANCE.e(AFg1cSDK.HTTP_CLIENT, "AppsFlyer SDK is stopped: the request was not sent to the server", th2, true, false);
        } else {
            th2 = th;
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFg1cSDK aFg1cSDK = AFg1cSDK.HTTP_CLIENT;
            aFLogger.e(aFg1cSDK, "Error while sending request to server: ".concat(String.valueOf(th2)), th2, false, false, z);
            aFLogger.w(aFg1cSDK, "Error while sending request to server: ".concat(String.valueOf(th2)));
        }
        AppsFlyerRequestListener appsFlyerRequestListenerComponent3 = component3();
        if (appsFlyerRequestListenerComponent3 != null) {
            String message = th2.getMessage();
            if (message == null) {
                message = "";
            }
            appsFlyerRequestListenerComponent3.onError(40, message);
        }
    }
}
