package com.liulishuo.okdownload.core.exception;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class ServerCanceledException extends IOException {
    private final int responseCode;

    public ServerCanceledException(int i2, long j) {
        super("Response code can't handled on internal " + i2 + " with current offset " + j);
        this.responseCode = i2;
    }

    public int getResponseCode() {
        return this.responseCode;
    }
}
