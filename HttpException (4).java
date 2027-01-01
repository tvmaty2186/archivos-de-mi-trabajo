package com.bumptech.glide.load;

import androidx.annotation.Nullable;
import defpackage.do3;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpException extends IOException {
    public static final int UNKNOWN = -1;
    private static final long serialVersionUID = 1;
    private final int statusCode;

    public HttpException(String str, int i2, @Nullable Throwable th) {
        super(do3.e(i2, str, ", status code: "), th);
        this.statusCode = i2;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    @Deprecated
    public HttpException(String str) {
        this(str, -1);
    }

    public HttpException(String str, int i2) {
        this(str, i2, null);
    }

    public HttpException(int i2) {
        this("Http request failed", i2);
    }
}
