package defpackage;

import android.os.Bundle;
import androidx.compose.ui.unit.LayoutDirection;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.google.android.gms.measurement.internal.zzbg;
import com.google.android.gms.measurement.internal.zzbl;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import kotlin.jvm.functions.Function2;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class q53 {
    public static final long[] f = new long[0];
    public final /* synthetic */ int a;
    public long b;
    public Object c;
    public Object d;
    public Object e;

    public q53(SerialDescriptor serialDescriptor, Function2 function2) {
        this.a = 0;
        serialDescriptor.getClass();
        this.c = serialDescriptor;
        this.d = function2;
        int iE = serialDescriptor.e();
        if (iE <= 64) {
            this.b = iE != 64 ? (-1) << iE : 0L;
            this.e = f;
            return;
        }
        this.b = 0L;
        int i2 = (iE - 1) >>> 6;
        long[] jArr = new long[i2];
        if ((iE & 63) != 0) {
            jArr[i2 - 1] = (-1) << iE;
        }
        this.e = jArr;
    }

    public static q53 b(zzbl zzblVar) {
        String str = zzblVar.zza;
        String str2 = zzblVar.zzc;
        Bundle bundleZzb = zzblVar.zzb.zzb();
        long j = zzblVar.zzd;
        q53 q53Var = new q53(3);
        q53Var.c = str;
        q53Var.d = str2;
        if (bundleZzb == null) {
            bundleZzb = new Bundle();
        }
        q53Var.e = bundleZzb;
        q53Var.b = j;
        return q53Var;
    }

    public rha a() throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) this.e;
        if (((iy9) this.d) != null) {
            String str = (String) this.c;
            if (str != null) {
                httpURLConnection.addRequestProperty("Content-Type", str);
            }
            long j = this.b;
            if (j >= 0) {
                httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_LENGTH, Long.toString(j));
            }
            String requestMethod = httpURLConnection.getRequestMethod();
            if ("POST".equals(requestMethod) || "PUT".equals(requestMethod)) {
                httpURLConnection.setDoOutput(true);
                if (j < 0 || j > 2147483647L) {
                    httpURLConnection.setChunkedStreamingMode(0);
                } else {
                    httpURLConnection.setFixedLengthStreamingMode((int) j);
                }
                OutputStream outputStream = httpURLConnection.getOutputStream();
                try {
                    try {
                        ((iy9) this.d).writeTo(outputStream);
                        outputStream.close();
                    } catch (Throwable th) {
                        try {
                            outputStream.close();
                        } catch (IOException unused) {
                        }
                        throw th;
                    }
                } catch (IOException e) {
                    try {
                        if (httpURLConnection.getResponseCode() > 0) {
                            try {
                                outputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                    } catch (IOException unused3) {
                    }
                    throw e;
                }
            } else {
                mq5.k(j == 0, "%s with non-zero content length is not supported", requestMethod);
            }
        }
        try {
            httpURLConnection.connect();
            return new rha(httpURLConnection);
        } catch (Throwable th2) {
            httpURLConnection.disconnect();
            throw th2;
        }
    }

    public zzbl c() {
        return new zzbl((String) this.c, new zzbg(new Bundle((Bundle) this.e)), (String) this.d, this.b);
    }

    public String toString() {
        switch (this.a) {
            case 3:
                String str = (String) this.d;
                String str2 = (String) this.c;
                String strValueOf = String.valueOf((Bundle) this.e);
                StringBuilder sbO = dv9.o("origin=", str, ",name=", str2, ",params=");
                sbO.append(strValueOf);
                return sbO.toString();
            default:
                return super.toString();
        }
    }

    public q53(HttpURLConnection httpURLConnection) {
        this.a = 1;
        this.b = -1L;
        this.e = httpURLConnection;
        httpURLConnection.setInstanceFollowRedirects(false);
    }

    public q53(int i2) {
        this.a = i2;
        switch (i2) {
            case 3:
                break;
            default:
                LayoutDirection layoutDirection = LayoutDirection.Ltr;
                this.b = 0L;
                this.e = new f01();
                break;
        }
    }
}
