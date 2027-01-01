package defpackage;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class rz2 implements ly2 {
    @Override // defpackage.ly2
    public final my2 a(String str) throws IOException {
        URL url = new URL(str);
        a53 a53Var = new a53(1);
        mna mnaVar = new mna(26);
        mnaVar.b = url;
        mnaVar.d = a53Var;
        Objects.toString(url);
        URLConnection uRLConnectionOpenConnection = ((URL) mnaVar.b).openConnection();
        mnaVar.c = uRLConnectionOpenConnection;
        if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
            ((HttpURLConnection) uRLConnectionOpenConnection).setInstanceFollowRedirects(false);
        }
        return mnaVar;
    }
}
