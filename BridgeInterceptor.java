package okhttp3.internal.http;

import defpackage.cd1;
import defpackage.cg6;
import defpackage.ex8;
import defpackage.fx8;
import defpackage.kx8;
import defpackage.mu8;
import defpackage.n35;
import defpackage.ou8;
import defpackage.r35;
import defpackage.sa2;
import defpackage.tu8;
import defpackage.vm4;
import defpackage.vr1;
import defpackage.wc4;
import defpackage.wr1;
import defpackage.yh4;
import defpackage.zh4;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, d2 = {"Lokhttp3/internal/http/BridgeInterceptor;", "Lr35;", "Lwr1;", "cookieJar", "<init>", "(Lwr1;)V", "", "Lvr1;", "cookies", "", "cookieHeader", "(Ljava/util/List;)Ljava/lang/String;", "Ln35;", "chain", "Lfx8;", "intercept", "(Ln35;)Lfx8;", "Lwr1;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BridgeInterceptor implements r35 {

    @NotNull
    private final wr1 cookieJar;

    public BridgeInterceptor(@NotNull wr1 wr1Var) {
        wr1Var.getClass();
        this.cookieJar = wr1Var;
    }

    private final String cookieHeader(List<vr1> cookies) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (Object obj : cookies) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            vr1 vr1Var = (vr1) obj;
            if (i2 > 0) {
                sb.append("; ");
            }
            sb.append(vr1Var.a());
            sb.append('=');
            sb.append(vr1Var.c());
            i2 = i3;
        }
        return sb.toString();
    }

    @Override // defpackage.r35
    @NotNull
    public fx8 intercept(@NotNull n35 chain) throws IOException {
        kx8 kx8VarD;
        chain.getClass();
        ou8 ou8VarRequest = chain.request();
        mu8 mu8VarB = ou8VarRequest.b();
        vm4 vm4Var = ou8VarRequest.a;
        zh4 zh4Var = ou8VarRequest.c;
        tu8 tu8Var = ou8VarRequest.d;
        if (tu8Var != null) {
            cg6 cg6VarContentType = tu8Var.contentType();
            if (cg6VarContentType != null) {
                mu8VarB.e("Content-Type", cg6VarContentType.a);
            }
            long jContentLength = tu8Var.contentLength();
            if (jContentLength != -1) {
                mu8VarB.e(com.alibaba.sdk.android.oss.common.utils.HttpHeaders.CONTENT_LENGTH, String.valueOf(jContentLength));
                mu8VarB.c.g("Transfer-Encoding");
            } else {
                mu8VarB.e("Transfer-Encoding", "chunked");
                mu8VarB.c.g(com.alibaba.sdk.android.oss.common.utils.HttpHeaders.CONTENT_LENGTH);
            }
        }
        boolean z = true;
        if (zh4Var.c(com.alibaba.sdk.android.oss.common.utils.HttpHeaders.HOST) == null) {
            mu8VarB.e(com.alibaba.sdk.android.oss.common.utils.HttpHeaders.HOST, Util.toHostHeader$default(vm4Var, false, 1, null));
        }
        if (zh4Var.c("Connection") == null) {
            mu8VarB.e("Connection", "Keep-Alive");
        }
        if (zh4Var.c("Accept-Encoding") == null && zh4Var.c("Range") == null) {
            mu8VarB.e("Accept-Encoding", "gzip");
        } else {
            z = false;
        }
        List listI = this.cookieJar.i(vm4Var);
        if (!listI.isEmpty()) {
            mu8VarB.e("Cookie", cookieHeader(listI));
        }
        if (zh4Var.c("User-Agent") == null) {
            mu8VarB.e("User-Agent", "okhttp/4.12.0");
        }
        fx8 fx8VarProceed = chain.proceed(mu8VarB.b());
        HttpHeaders.receiveHeaders(this.cookieJar, vm4Var, fx8VarProceed.r());
        ex8 ex8VarY = fx8VarProceed.Y();
        ex8VarY.p(ou8VarRequest);
        if (z && "gzip".equalsIgnoreCase(fx8.p(fx8VarProceed, com.alibaba.sdk.android.oss.common.utils.HttpHeaders.CONTENT_ENCODING)) && HttpHeaders.promisesBody(fx8VarProceed) && (kx8VarD = fx8VarProceed.d()) != null) {
            wc4 wc4Var = new wc4(kx8VarD.getSource());
            yh4 yh4VarI = fx8VarProceed.r().i();
            yh4VarI.g(com.alibaba.sdk.android.oss.common.utils.HttpHeaders.CONTENT_ENCODING);
            yh4VarI.g(com.alibaba.sdk.android.oss.common.utils.HttpHeaders.CONTENT_LENGTH);
            ex8VarY.i(yh4VarI.e());
            ex8VarY.b(new RealResponseBody(fx8.p(fx8VarProceed, "Content-Type"), -1L, sa2.d(wc4Var)));
        }
        return ex8VarY.c();
    }
}
