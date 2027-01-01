package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import defpackage.f22;
import defpackage.ofa;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class HttpDataSource$HttpDataSourceException extends DataSourceException {
    public static final int TYPE_CLOSE = 3;
    public static final int TYPE_OPEN = 1;
    public static final int TYPE_READ = 2;
    public final f22 dataSpec;
    public final int type;

    public HttpDataSource$HttpDataSourceException(f22 f22Var, int i2, int i3) {
        super(assignErrorCode(i2, i3));
        this.dataSpec = f22Var;
        this.type = i3;
    }

    private static int assignErrorCode(int i2, int i3) {
        if (i2 == 2000 && i3 == 1) {
            return 2001;
        }
        return i2;
    }

    public static HttpDataSource$HttpDataSourceException createForIOException(final IOException iOException, final f22 f22Var, int i2) {
        int i3;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i3 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i3 = 1004;
        } else {
            i3 = (message == null || !ofa.d0(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i3 == 2007 ? new HttpDataSource$HttpDataSourceException(iOException, f22Var) { // from class: com.google.android.exoplayer2.upstream.HttpDataSource$CleartextNotPermittedException
        } : new HttpDataSource$HttpDataSourceException(iOException, f22Var, i3, i2);
    }

    @Deprecated
    public HttpDataSource$HttpDataSourceException(f22 f22Var, int i2) {
        this(f22Var, 2000, i2);
    }

    @Deprecated
    public HttpDataSource$HttpDataSourceException(String str, f22 f22Var, int i2) {
        this(str, f22Var, 2000, i2);
    }

    public HttpDataSource$HttpDataSourceException(String str, f22 f22Var, int i2, int i3) {
        super(str, assignErrorCode(i2, i3));
        this.dataSpec = f22Var;
        this.type = i3;
    }

    @Deprecated
    public HttpDataSource$HttpDataSourceException(IOException iOException, f22 f22Var, int i2) {
        this(iOException, f22Var, 2000, i2);
    }

    public HttpDataSource$HttpDataSourceException(IOException iOException, f22 f22Var, int i2, int i3) {
        super(iOException, assignErrorCode(i2, i3));
        this.dataSpec = f22Var;
        this.type = i3;
    }

    @Deprecated
    public HttpDataSource$HttpDataSourceException(String str, IOException iOException, f22 f22Var, int i2) {
        this(str, iOException, f22Var, 2000, i2);
    }

    public HttpDataSource$HttpDataSourceException(String str, @Nullable IOException iOException, f22 f22Var, int i2, int i3) {
        super(str, iOException, assignErrorCode(i2, i3));
        this.dataSpec = f22Var;
        this.type = i3;
    }
}
