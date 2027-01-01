package io.bidmachine.media3.datasource;

import defpackage.e22;
import defpackage.jl5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class HttpDataSource$InvalidContentTypeException extends HttpDataSource$HttpDataSourceException {
    public final String contentType;

    public HttpDataSource$InvalidContentTypeException(String str, e22 e22Var) {
        super(jl5.h("Invalid content type: ", str), e22Var, 2003, 1);
        this.contentType = str;
    }
}
