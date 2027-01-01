package defpackage;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class wpb {
    /* JADX WARN: Code duplicated, block: B:21:0x0038 A[Catch: URISyntaxException -> 0x0089, TryCatch #0 {URISyntaxException -> 0x0089, blocks: (B:3:0x0003, B:5:0x000e, B:15:0x002a, B:21:0x0038, B:29:0x0052, B:31:0x0059, B:33:0x0075, B:18:0x0031, B:22:0x003d, B:26:0x0048), top: B:37:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0050  */
    public static final String a(wpb wpbVar, String str) {
        String scheme;
        wpbVar.getClass();
        try {
            URI uri = new URI(str);
            String scheme2 = uri.getScheme();
            if (scheme2 != null) {
                int iHashCode = scheme2.hashCode();
                scheme = HttpHost.DEFAULT_SCHEME_NAME;
                if (iHashCode != 3804) {
                    if (iHashCode != 118039) {
                        if (iHashCode != 3213448) {
                            if (iHashCode == 99617003 && scheme2.equals("https")) {
                                scheme = uri.getScheme();
                            } else {
                                scheme = "";
                            }
                        } else if (scheme2.equals(HttpHost.DEFAULT_SCHEME_NAME)) {
                            scheme = uri.getScheme();
                        } else {
                            scheme = "";
                        }
                    } else if (scheme2.equals("wss")) {
                        scheme = "https";
                    } else {
                        scheme = "";
                    }
                } else if (!scheme2.equals("ws")) {
                    scheme = "";
                }
            } else {
                scheme = "";
            }
            return uri.getPort() != -1 ? String.format("%s://%s:%s", Arrays.copyOf(new Object[]{scheme, uri.getHost(), Integer.valueOf(uri.getPort())}, 3)) : String.format("%s://%s", Arrays.copyOf(new Object[]{scheme, uri.getHost()}, 2));
        } catch (URISyntaxException unused) {
            zg0.p(yz0.h("Unable to set ", str, " as default origin header"));
            return null;
        }
    }
}
