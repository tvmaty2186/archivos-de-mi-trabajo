package io.bidmachine.core;

import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URLConnection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public enum NetworkRequest$Method {
    Get("GET"),
    Post("POST");

    private final String methodString;

    NetworkRequest$Method(String str) {
        this.methodString = str;
    }

    public void apply(URLConnection uRLConnection) throws ProtocolException {
        if (uRLConnection instanceof HttpURLConnection) {
            ((HttpURLConnection) uRLConnection).setRequestMethod(this.methodString);
        }
    }
}
