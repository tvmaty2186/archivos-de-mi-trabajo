package io.bidmachine.media3.datasource;

import defpackage.e22;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class HttpEngineDataSource$OpenException extends HttpDataSource$HttpDataSourceException {
    public final int httpEngineConnectionStatus;

    public HttpEngineDataSource$OpenException(IOException iOException, e22 e22Var, int i2, int i3) {
        super(iOException, e22Var, i2, 1);
        this.httpEngineConnectionStatus = i3;
    }

    public HttpEngineDataSource$OpenException(String str, e22 e22Var, int i2, int i3) {
        super(str, e22Var, i2, 1);
        this.httpEngineConnectionStatus = i3;
    }

    public HttpEngineDataSource$OpenException(e22 e22Var, int i2, int i3) {
        super(e22Var, i2, 1);
        this.httpEngineConnectionStatus = i3;
    }
}
