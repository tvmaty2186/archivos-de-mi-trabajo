package defpackage;

import android.net.Uri;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ym4 extends sa2 {
    public final int m;
    public final ExecutorService n;
    public final RealtimeSinceBootClock o;

    public ym4(int i2) {
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.get();
        this.n = Executors.newFixedThreadPool(3);
        this.o = realtimeSinceBootClock;
        this.m = i2;
    }

    @Override // defpackage.sa2
    public final void M(pk3 pk3Var) {
        ((xm4) pk3Var).f4575h = this.o.now();
    }

    public final HttpURLConnection X(Uri uri, int i2) throws IOException {
        URL url;
        String str;
        Uri uri2 = qwa.a;
        if (uri == null) {
            url = null;
        } else {
            try {
                url = new URL(uri.toString());
            } catch (MalformedURLException e) {
                kd4.k(e);
                return null;
            }
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.m);
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode >= 200 && responseCode < 300) {
            return httpURLConnection;
        }
        if (responseCode != 307 && responseCode != 308) {
            switch (responseCode) {
                case 300:
                case MRAID_ERROR_VALUE:
                case INVALID_IFA_STATUS_VALUE:
                case 303:
                    break;
                default:
                    httpURLConnection.disconnect();
                    throw new IOException(String.format("Image URL %s returned HTTP code %d", uri.toString(), Integer.valueOf(responseCode)));
            }
        }
        String headerField = httpURLConnection.getHeaderField(HttpHeaders.LOCATION);
        httpURLConnection.disconnect();
        Uri uri3 = headerField == null ? null : Uri.parse(headerField);
        String scheme = uri.getScheme();
        if (i2 > 0 && uri3 != null && !tv.k(uri3.getScheme(), scheme)) {
            return X(uri3, i2 - 1);
        }
        if (i2 == 0) {
            String string = uri.toString();
            Locale.getDefault();
            str = "URL " + string + " follows too many redirects";
        } else {
            str = String.format(Locale.getDefault(), "URL %s returned %d without a valid redirect", uri.toString(), Integer.valueOf(responseCode));
        }
        ho3.h(str);
        return null;
    }

    @Override // defpackage.sa2
    public final pk3 m(jd0 jd0Var, og0 og0Var) {
        return new xm4(jd0Var, og0Var);
    }

    @Override // defpackage.sa2
    public final void s(pk3 pk3Var, ee6 ee6Var) {
        xm4 xm4Var = (xm4) pk3Var;
        xm4Var.f = this.o.now();
        xm4Var.b.a(new wm4(0, this.n.submit(new ky0(this, xm4Var, ee6Var, false, 5)), ee6Var));
    }

    @Override // defpackage.sa2
    public final Map x(pk3 pk3Var, int i2) {
        xm4 xm4Var = (xm4) pk3Var;
        HashMap map = new HashMap(4);
        map.put("queue_time", Long.toString(xm4Var.g - xm4Var.f));
        map.put("fetch_time", Long.toString(xm4Var.f4575h - xm4Var.g));
        map.put("total_time", Long.toString(xm4Var.f4575h - xm4Var.f));
        map.put(CampaignEx.JSON_KEY_IMAGE_SIZE, Integer.toString(i2));
        return map;
    }
}
