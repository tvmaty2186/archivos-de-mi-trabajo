package defpackage;

import com.crazymaple.apm.ApmEnvironment;
import com.crazymaple.apm.transport.b;
import com.newleaf.app.android.victor.VictorApplication;
import java.net.URI;
import java.net.URISyntaxException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class tq {
    public String a;
    public String b;
    public ApmEnvironment c;
    public String d;
    public String e;
    public Function0 f;
    public Function0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u44 f4225h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f4226i;

    public final yb7 a(VictorApplication victorApplication) {
        String host;
        String rawPath;
        int port;
        if (!StringsKt.V(this.a)) {
            byte[] bytes = this.a.getBytes(Charsets.UTF_8);
            bytes.getClass();
            if (bytes.length <= 64) {
                long j = this.f4226i;
                if (0 > j || j >= 60001) {
                    zg0.p("APM launchDurationMillis must be 0..60000");
                    return null;
                }
                String endpoint = this.c.getEndpoint();
                try {
                    URI serverAuthority = new URI(endpoint).parseServerAuthority();
                    if (!serverAuthority.isOpaque() && (host = serverAuthority.getHost()) != null && host.length() != 0 && serverAuthority.getRawUserInfo() == null && serverAuthority.getRawQuery() == null && serverAuthority.getRawFragment() == null && (((rawPath = serverAuthority.getRawPath()) == null || rawPath.length() == 0 || Intrinsics.b(serverAuthority.getRawPath(), "/")) && (serverAuthority.getPort() == -1 || (1 <= (port = serverAuthority.getPort()) && port < 65536)))) {
                        String rawAuthority = serverAuthority.getRawAuthority();
                        rawAuthority.getClass();
                        if (!d.o(rawAuthority, ":", false)) {
                            int i2 = 2;
                            if (this.c == ApmEnvironment.DEBUG) {
                                if ((victorApplication.getApplicationInfo().flags & 2) == 0) {
                                    zg0.p("APM JSON requires a debuggable application");
                                    return null;
                                }
                                String host2 = serverAuthority.getHost();
                                host2.getClass();
                                String strA0 = StringsKt.A0(host2, '.');
                                if ((!d.q(serverAuthority.getScheme(), HttpHost.DEFAULT_SCHEME_NAME, true) && !d.q(serverAuthority.getScheme(), "https", true)) || d.q(strA0, new URI(ApmEnvironment.GRAY.getEndpoint()).getHost(), true) || d.q(strA0, new URI(ApmEnvironment.PRODUCTION.getEndpoint()).getHost(), true)) {
                                    zg0.p("Gray and production endpoints require PB");
                                    return null;
                                }
                            } else if (!d.q(serverAuthority.getScheme(), "https", true)) {
                                zg0.p("APM gray and production require HTTPS");
                                return null;
                            }
                            String str = this.d;
                            if (str.length() == 16) {
                                for (int i3 = 0; i3 < str.length(); i3++) {
                                    char cCharAt = str.charAt(i3);
                                    if (('0' <= cCharAt && cCharAt < ':') || ('a' <= cCharAt && cCharAt < 'g')) {
                                    }
                                }
                                sc scVar = new sc(str, i2);
                                wr wrVar = wr.a;
                                String strA = wr.a(this.e, "");
                                String strA2 = wr.a(this.b, strA);
                                if (strA2.length() <= 0) {
                                    zg0.p("APM channelId is required");
                                    return null;
                                }
                                pr prVar = new pr(strA2, "", "", "", null, null, null, null, "", "", 0L, null);
                                String str2 = this.a;
                                int i4 = 4;
                                uq uqVarA = b.a(victorApplication, str2, endpoint, scVar, new we(prVar, strA, i4, strA2), this.c == ApmEnvironment.DEBUG, this.f4225h);
                                iq iqVar = new iq();
                                Function0 function0 = this.f;
                                Function0 qrVar = this.g;
                                if ((8 & 2) != 0) {
                                    function0 = ss.b;
                                }
                                Function0 function1 = function0;
                                if ((8 & 4) != 0) {
                                    qrVar = new qr(i4);
                                }
                                Function0 function2 = qrVar;
                                if ((8 & 16) != 0) {
                                    iqVar = new iq();
                                }
                                return new yb7(str2, uqVarA, new ts(false, function1, function2, null, iqVar), this.f4226i);
                            }
                            zg0.p("APM appKey must be 16 lowercase hexadecimal characters");
                            return null;
                        }
                    }
                    zg0.p("APM endpoint must be an origin URL");
                    return null;
                } catch (URISyntaxException unused) {
                    zg0.p("APM endpoint must be a valid origin URI");
                    return null;
                }
            }
        }
        zg0.p("APM appId is required");
        return null;
    }
}
