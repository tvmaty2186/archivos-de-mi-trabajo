package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.gms.internal.measurement.zzgf;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class sdc extends ugc {
    public static byte[] Q(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            inputStream = httpURLConnection.getInputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i2 = inputStream.read(bArr);
                if (i2 <= 0) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    inputStream.close();
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
    }

    @Override // defpackage.ugc
    public final boolean O() {
        return false;
    }

    public final void P(String str, ygc ygcVar, zzgf.zzj zzjVar, rdc rdcVar) {
        sdc sdcVar;
        String str2;
        String str3 = ygcVar.a;
        I();
        M();
        try {
            URL url = new URI(str3).toURL();
            J();
            byte[] bArrZzce = zzjVar.zzce();
            gec gecVarZzl = zzl();
            Map map = ygcVar.b;
            if (map == null) {
                map = Collections.EMPTY_MAP;
            }
            sdcVar = this;
            str2 = str;
            try {
                gecVarZzl.O(new tdc(sdcVar, str2, url, bArrZzce, map, rdcVar));
            } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
                sdcVar.zzj().g.c("Failed to parse URL. Not uploading MeasurementBatch. appId", odc.O(str2), str3);
            }
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused2) {
            sdcVar = this;
            str2 = str;
        }
    }

    public final boolean R() {
        M();
        ConnectivityManager connectivityManager = (ConnectivityManager) ((oec) this.b).a.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }
}
