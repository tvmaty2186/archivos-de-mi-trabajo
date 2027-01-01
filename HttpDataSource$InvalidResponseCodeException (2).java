package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import defpackage.dv9;
import defpackage.f22;
import defpackage.iya;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class HttpDataSource$InvalidResponseCodeException extends HttpDataSource$HttpDataSourceException {
    public final Map<String, List<String>> headerFields;
    public final byte[] responseBody;
    public final int responseCode;

    @Nullable
    public final String responseMessage;

    public HttpDataSource$InvalidResponseCodeException(int i2, @Nullable String str, @Nullable IOException iOException, Map<String, List<String>> map, f22 f22Var, byte[] bArr) {
        super(dv9.h("Response code: ", i2), iOException, f22Var, 2004, 1);
        this.responseCode = i2;
        this.responseMessage = str;
        this.headerFields = map;
        this.responseBody = bArr;
    }

    @Deprecated
    public HttpDataSource$InvalidResponseCodeException(int i2, @Nullable String str, Map<String, List<String>> map, f22 f22Var) {
        this(i2, str, null, map, f22Var, iya.f);
    }

    @Deprecated
    public HttpDataSource$InvalidResponseCodeException(int i2, Map<String, List<String>> map, f22 f22Var) {
        this(i2, null, null, map, f22Var, iya.f);
    }
}
