package defpackage;

import io.bidmachine.core.NetworkRequest$Method;
import io.bidmachine.protobuf.Waterfall;
import java.net.SocketTimeoutException;
import java.net.URLConnection;
import java.net.UnknownHostException;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class amb extends j07 {
    public final String a;
    public final int b;

    public amb(String str, Waterfall.Result result, int i2) {
        super(NetworkRequest$Method.Post, null, result);
        this.a = str;
        this.b = i2;
        setDataBinder(new zlb());
    }

    @Override // defpackage.j07
    public final String getBaseUrl() {
        return this.a;
    }

    @Override // defpackage.j07
    public final Object obtainError(URLConnection uRLConnection, int i2) {
        eb0 eb0VarC;
        if (i2 >= 200 && i2 < 300) {
            return eb0.r;
        }
        if (i2 < 400 || i2 >= 500) {
            eb0VarC = (i2 < 500 || i2 >= 600) ? eb0.c("Unknown server error") : eb0.f2670h;
        } else {
            eb0VarC = eb0.g;
        }
        return new eb0(eb0VarC, i2, ij6.k(i2, "Server returned ", " code"));
    }

    @Override // defpackage.j07
    public final void prepareRequestParams(URLConnection uRLConnection) {
        uRLConnection.setConnectTimeout(40000);
        uRLConnection.setReadTimeout(40000);
        int i2 = this.b;
        uRLConnection.setConnectTimeout(i2);
        uRLConnection.setReadTimeout(i2);
    }

    @Override // defpackage.j07
    public final Object obtainError(URLConnection uRLConnection, Throwable th) {
        if (th instanceof UnknownHostException) {
            return eb0.e;
        }
        if (!(th instanceof SocketTimeoutException) && !(th instanceof ConnectTimeoutException)) {
            return eb0.e("Unknown api request error", th);
        }
        return eb0.f;
    }
}
