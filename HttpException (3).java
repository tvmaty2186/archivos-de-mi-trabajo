package com.appsflyer.internal.components.network.http.exceptions;

import androidx.annotation.NonNull;
import com.appsflyer.internal.AFd1hSDK;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class HttpException extends IOException {
    private final AFd1hSDK AFAdRevenueData;

    public HttpException(@NonNull Throwable th, @NonNull AFd1hSDK aFd1hSDK) {
        super(th.getMessage(), th);
        this.AFAdRevenueData = aFd1hSDK;
    }

    @NonNull
    public AFd1hSDK getMetrics() {
        return this.AFAdRevenueData;
    }
}
