package io.adjoe.core.net;

import java.net.UnknownHostException;
import javax.net.ssl.SSLHandshakeException;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ga {
    public static cb a(int i2, Exception exc) {
        exc.getClass();
        if (i2 == 403) {
            String message = exc.getMessage();
            return (message == null || !StringsKt.M(message, "Mismatched App ID and SDK hash", false)) ? bb.j.a(exc) : bb.o.a(exc);
        }
        if (i2 == 406) {
            return bb.l.a(exc);
        }
        switch (i2) {
            case DNS_OVER_HTTP_FAILED_VALUE:
                return bb.d.a(exc);
            case 701:
                return bb.e.a(exc);
            case 702:
                return (((sg) z3.T.getValue()).a() && ((exc.getCause() instanceof UnknownHostException) || (exc.getCause() instanceof SSLHandshakeException))) ? bb.p.a(exc) : bb.f.a(exc);
            case EVENT_TYPE_EXTENDED_ALL_HB_NETWORKS_PREPARED_VALUE:
                return bb.g.a(exc);
            case 704:
                return bb.f3041h.a(exc);
            case 705:
                return bb.f3042i.a(exc);
            default:
                return bb.t.a(exc);
        }
    }
}
