package defpackage;

import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class dz6 extends sm4 {
    public static final String[] c;
    public final oz6 b;

    static {
        String[] strArr = {"DELETE", "GET", "HEAD", "OPTIONS", "POST", "PUT", "TRACE"};
        c = strArr;
        Arrays.sort(strArr);
    }

    public dz6() {
        oz6 oz6Var;
        if (System.getProperty("com.google.api.client.should_use_proxy") != null) {
            oz6Var = new oz6(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(System.getProperty("https.proxyHost"), Integer.parseInt(System.getProperty("https.proxyPort")))), 19);
        } else {
            oz6Var = new oz6((Object) null, 19);
        }
        this.b = oz6Var;
    }
}
