package com.appsflyer.internal.components.network.http.exceptions;

import androidx.annotation.NonNull;
import com.appsflyer.internal.AFd1aSDK;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ParsingException extends IOException {

    @NonNull
    private final AFd1aSDK<String> getMediationNetwork;

    public ParsingException(String str, Throwable th, @NonNull AFd1aSDK<String> aFd1aSDK) {
        super(str, th);
        this.getMediationNetwork = aFd1aSDK;
    }

    @NonNull
    public AFd1aSDK<String> getRawResponse() {
        return this.getMediationNetwork;
    }
}
