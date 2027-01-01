package io.adjoe.network;

import android.os.Build;
import io.adjoe.internal.SDKInfoProvider;
import io.adjoe.johttp.Request;
import io.adjoe.johttp.RequestInterceptor;
import io.adjoe.johttp.RequestKt;
import io.adjoe.utils.ApplicationInfoProvider;
import io.adjoe.utils.DeviceInfoProvider;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lio/adjoe/network/DefaultAdjoeHeadersInterceptor;", "Lio/adjoe/johttp/RequestInterceptor;", "applicationInfoProvider", "Lio/adjoe/utils/ApplicationInfoProvider;", "sdkInfoProvider", "Lio/adjoe/internal/SDKInfoProvider;", "deviceInfoProvider", "Lio/adjoe/utils/DeviceInfoProvider;", "(Lio/adjoe/utils/ApplicationInfoProvider;Lio/adjoe/internal/SDKInfoProvider;Lio/adjoe/utils/DeviceInfoProvider;)V", "getApplicationInfoProvider", "()Lio/adjoe/utils/ApplicationInfoProvider;", "getDeviceInfoProvider", "()Lio/adjoe/utils/DeviceInfoProvider;", "getSdkInfoProvider", "()Lio/adjoe/internal/SDKInfoProvider;", "intercept", "Lio/adjoe/johttp/Request;", "request", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DefaultAdjoeHeadersInterceptor implements RequestInterceptor {

    @NotNull
    private final ApplicationInfoProvider applicationInfoProvider;

    @NotNull
    private final DeviceInfoProvider deviceInfoProvider;

    @NotNull
    private final SDKInfoProvider sdkInfoProvider;

    public DefaultAdjoeHeadersInterceptor(@NotNull ApplicationInfoProvider applicationInfoProvider, @NotNull SDKInfoProvider sDKInfoProvider, @NotNull DeviceInfoProvider deviceInfoProvider) {
        applicationInfoProvider.getClass();
        sDKInfoProvider.getClass();
        deviceInfoProvider.getClass();
        this.applicationInfoProvider = applicationInfoProvider;
        this.sdkInfoProvider = sDKInfoProvider;
        this.deviceInfoProvider = deviceInfoProvider;
    }

    @NotNull
    public final ApplicationInfoProvider getApplicationInfoProvider() {
        return this.applicationInfoProvider;
    }

    @NotNull
    public final DeviceInfoProvider getDeviceInfoProvider() {
        return this.deviceInfoProvider;
    }

    @NotNull
    public final SDKInfoProvider getSdkInfoProvider() {
        return this.sdkInfoProvider;
    }

    @Override // io.adjoe.johttp.RequestInterceptor
    @NotNull
    public final Request intercept(@NotNull Request request) {
        request.getClass();
        this.sdkInfoProvider.getClass();
        Pair pair = new Pair("Adjoe-SDKVersion", String.valueOf(40502200L));
        this.sdkInfoProvider.getClass();
        Pair pair2 = new Pair("Adjoe-SDKSemVersion", "4.5.2");
        Pair pair3 = new Pair("Adjoe-AppID", this.applicationInfoProvider.getCurrentPackageName());
        this.deviceInfoProvider.getOSVersion();
        Pair pair4 = new Pair("Adjoe-OSVersion", Build.VERSION.RELEASE);
        Pair pair5 = new Pair("Adjoe-OS", "android");
        Pair pair6 = new Pair("Adjoe-Platform", "android");
        this.deviceInfoProvider.getDeviceModel();
        Pair pair7 = new Pair("Adjoe-DeviceModel", Build.MODEL);
        this.deviceInfoProvider.getDeviceName();
        Request requestWithHeaders = RequestKt.withHeaders(request, pair, pair2, pair3, pair4, pair5, pair6, pair7, new Pair("Adjoe-DeviceName", Build.DEVICE), new Pair("Adjoe-Locale", this.deviceInfoProvider.getLanguage()));
        String versionName$default = ApplicationInfoProvider.getVersionName$default(this.applicationInfoProvider, null, 1, null);
        return versionName$default != null ? RequestKt.withHeader(requestWithHeaders, "Adjoe-AppVersion", versionName$default) : requestWithHeaders;
    }
}
