package defpackage;

import android.text.TextUtils;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import io.bidmachine.rendering.internal.repository.a;
import io.bidmachine.rendering.utils.NetworkRequest$Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class h07 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final x07 f2900i = new x07();
    public final String a;
    public final NetworkRequest$Method b;
    public final HashMap c;
    public final HashMap d;
    public final k05 e;
    public final a f;
    public h8a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public g07 f2901h;

    public h07(String str, NetworkRequest$Method networkRequest$Method, HashMap map, HashMap map2, k05 k05Var, gyb gybVar) {
        this.a = str;
        this.b = networkRequest$Method;
        this.e = k05Var;
        this.c = map;
        this.d = map2;
        this.f = gybVar;
    }

    public final HttpURLConnection a(String str) throws Throwable {
        URL url = new URL(str);
        HttpURLConnection httpURLConnection = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) url.openConnection();
            try {
                httpURLConnection2.setInstanceFollowRedirects(false);
                httpURLConnection2.setUseCaches(false);
                httpURLConnection2.setRequestMethod(this.b.getNetworkName());
                for (Map.Entry entry : this.c.entrySet()) {
                    httpURLConnection2.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                switch (httpURLConnection2.getResponseCode()) {
                    case MRAID_ERROR_VALUE:
                    case INVALID_IFA_STATUS_VALUE:
                    case 303:
                    case MRAID_BRIDGE_ERROR_VALUE:
                    case 307:
                    case 308:
                        String headerField = httpURLConnection2.getHeaderField(HttpHeaders.LOCATION);
                        if (!TextUtils.isEmpty(headerField)) {
                            headerField.getClass();
                            if (x20.C(headerField)) {
                                gf8.s(httpURLConnection2);
                                return a(headerField);
                            }
                        }
                        return httpURLConnection2;
                    case AD_EXPIRED_VALUE:
                    case 306:
                    default:
                        return httpURLConnection2;
                }
            } catch (Throwable th) {
                th = th;
                httpURLConnection = httpURLConnection2;
                gf8.s(httpURLConnection);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void b(eb3 eb3Var) {
        a aVar = this.f;
        if (aVar != null) {
            aVar.a(eb3Var);
        }
    }
}
