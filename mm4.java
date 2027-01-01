package defpackage;

import io.ktor.client.network.sockets.ConnectTimeoutException;
import io.ktor.client.plugins.HttpRequestRetryKt;
import io.ktor.client.plugins.HttpRequestTimeoutException;
import io.ktor.client.plugins.HttpRetryShouldRetryContext;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.utils.ExceptionUtilsJvmKt;
import java.net.SocketTimeoutException;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class mm4 implements u44 {
    public final /* synthetic */ boolean a;

    public /* synthetic */ mm4(boolean z) {
        this.a = z;
    }

    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        Throwable th = (Throwable) obj3;
        ((HttpRetryShouldRetryContext) obj).getClass();
        ((HttpRequestBuilder) obj2).getClass();
        th.getClass();
        cz5 cz5Var = HttpRequestRetryKt.a;
        Throwable thA = ExceptionUtilsJvmKt.a(th);
        if ((thA instanceof HttpRequestTimeoutException) || (thA instanceof ConnectTimeoutException) || (thA instanceof SocketTimeoutException)) {
            z = this.a;
        } else {
            z = !(th instanceof CancellationException);
        }
        return Boolean.valueOf(z);
    }
}
