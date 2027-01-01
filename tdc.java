package defpackage;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzda;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class tdc implements Runnable {
    public final /* synthetic */ int a = 1;
    public final URL b;
    public final byte[] c;
    public final String d;
    public final Map e;
    public final Object f;
    public final /* synthetic */ ve g;

    public tdc(sdc sdcVar, String str, URL url, byte[] bArr, Map map, rdc rdcVar) {
        this.g = sdcVar;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(url);
        Preconditions.checkNotNull(rdcVar);
        this.b = url;
        this.c = bArr;
        this.f = rdcVar;
        this.d = str;
        this.e = map;
    }

    public void a(int i2, IOException iOException, byte[] bArr, Map map) {
        gec gecVarZzl = ((pfc) this.g).zzl();
        r00 r00Var = new r00();
        r00Var.c = this;
        r00Var.b = i2;
        r00Var.d = iOException;
        r00Var.e = bArr;
        r00Var.f = map;
        gecVarZzl.R(r00Var);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0268  */
    /* JADX WARN: Code duplicated, block: B:121:0x029c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0254 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x010e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x012c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x0288 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0122  */
    /* JADX WARN: Code duplicated, block: B:62:0x0140  */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Throwable th;
        int i2;
        HttpURLConnection httpURLConnection;
        Map<String, List<String>> map;
        IOException iOException;
        int responseCode;
        Map<String, List<String>> headerFields;
        Throwable th2;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection2;
        Map<String, List<String>> map2;
        IOException iOException2;
        OutputStream outputStream2;
        Map<String, List<String>> map3;
        Object obj = this.f;
        int i3 = this.a;
        byte[] bArr = this.c;
        Map map4 = this.e;
        URL url = this.b;
        int responseCode2 = 0;
        ve veVar = this.g;
        String str = this.d;
        switch (i3) {
            case 0:
                OutputStream outputStream3 = null;
                sdc sdcVar = (sdc) veVar;
                gec gecVar = ((oec) sdcVar.b).j;
                oec.e(gecVar);
                gecVar.U();
                try {
                    URLConnection uRLConnectionZza = zzda.zza().zza(url, "client-measurement");
                    if (!(uRLConnectionZza instanceof HttpURLConnection)) {
                        throw new IOException("Failed to obtain HTTP connection");
                    }
                    httpURLConnection = (HttpURLConnection) uRLConnectionZza;
                    httpURLConnection.setDefaultUseCaches(false);
                    httpURLConnection.setConnectTimeout(60000);
                    httpURLConnection.setReadTimeout(61000);
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setDoInput(true);
                    if (map4 != null) {
                        try {
                            for (Map.Entry entry : map4.entrySet()) {
                                httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                            }
                        } catch (IOException e) {
                            iOException = e;
                            responseCode = 0;
                            headerFields = null;
                            if (outputStream3 != null) {
                                try {
                                    outputStream3.close();
                                } catch (IOException e2) {
                                    sdcVar.zzj().g.c("Error closing HTTP compressed POST connection output stream. appId", odc.O(str), e2);
                                }
                                break;
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            sdcVar.zzl().R(new tp2(this.d, (rdc) obj, responseCode, iOException, (byte[]) null, headerFields));
                            return;
                        } catch (Throwable th3) {
                            th = th3;
                            i2 = 0;
                            map = null;
                            th = th;
                            if (outputStream3 != null) {
                                try {
                                    outputStream3.close();
                                } catch (IOException e3) {
                                    sdcVar.zzj().g.c("Error closing HTTP compressed POST connection output stream. appId", odc.O(str), e3);
                                }
                                break;
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            sdcVar.zzl().R(new tp2(this.d, (rdc) obj, i2, (IOException) null, (byte[]) null, map));
                            throw th;
                        }
                    }
                    if (bArr != null) {
                        byte[] bArrT0 = sdcVar.J().t0(bArr);
                        sdcVar.zzj().o.b("Uploading data. size", Integer.valueOf(bArrT0.length));
                        httpURLConnection.setDoOutput(true);
                        httpURLConnection.addRequestProperty(HttpHeaders.CONTENT_ENCODING, "gzip");
                        httpURLConnection.setFixedLengthStreamingMode(bArrT0.length);
                        httpURLConnection.connect();
                        OutputStream outputStream4 = httpURLConnection.getOutputStream();
                        try {
                            outputStream4.write(bArrT0);
                            outputStream4.close();
                        } catch (IOException e4) {
                            iOException = e4;
                            responseCode = 0;
                            headerFields = null;
                            outputStream3 = outputStream4;
                            if (outputStream3 != null) {
                                outputStream3.close();
                                break;
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            sdcVar.zzl().R(new tp2(this.d, (rdc) obj, responseCode, iOException, (byte[]) null, headerFields));
                            return;
                        } catch (Throwable th4) {
                            th = th4;
                            i2 = 0;
                            map = null;
                            outputStream3 = outputStream4;
                            th = th;
                            if (outputStream3 != null) {
                                outputStream3.close();
                                break;
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            sdcVar.zzl().R(new tp2(this.d, (rdc) obj, i2, (IOException) null, (byte[]) null, map));
                            throw th;
                        }
                    }
                    responseCode = httpURLConnection.getResponseCode();
                    try {
                        headerFields = httpURLConnection.getHeaderFields();
                        try {
                            byte[] bArrQ = sdc.Q(httpURLConnection);
                            httpURLConnection.disconnect();
                            sdcVar.zzl().R(new tp2(this.d, (rdc) obj, responseCode, (IOException) null, bArrQ, headerFields));
                            return;
                        } catch (IOException e5) {
                            iOException = e5;
                            if (outputStream3 != null) {
                                outputStream3.close();
                                break;
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            sdcVar.zzl().R(new tp2(this.d, (rdc) obj, responseCode, iOException, (byte[]) null, headerFields));
                            return;
                        } catch (Throwable th5) {
                            th = th5;
                            i2 = responseCode;
                            map = headerFields;
                            th = th;
                            if (outputStream3 != null) {
                                outputStream3.close();
                                break;
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            sdcVar.zzl().R(new tp2(this.d, (rdc) obj, i2, (IOException) null, (byte[]) null, map));
                            throw th;
                        }
                    } catch (IOException e6) {
                        iOException = e6;
                        headerFields = null;
                        if (outputStream3 != null) {
                            outputStream3.close();
                            break;
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        sdcVar.zzl().R(new tp2(this.d, (rdc) obj, responseCode, iOException, (byte[]) null, headerFields));
                        return;
                    } catch (Throwable th6) {
                        th = th6;
                        map = null;
                        i2 = responseCode;
                    }
                } catch (IOException e7) {
                    iOException = e7;
                    responseCode = 0;
                    httpURLConnection = null;
                    headerFields = null;
                } catch (Throwable th7) {
                    th = th7;
                    i2 = 0;
                    httpURLConnection = null;
                    map = null;
                }
                break;
            default:
                pfc pfcVar = (pfc) veVar;
                gec gecVar2 = ((oec) pfcVar.b).j;
                oec.e(gecVar2);
                gecVar2.U();
                try {
                    URLConnection uRLConnectionZza2 = zzda.zza().zza(url, "client-measurement");
                    if (!(uRLConnectionZza2 instanceof HttpURLConnection)) {
                        throw new IOException("Failed to obtain HTTP connection");
                    }
                    httpURLConnection2 = (HttpURLConnection) uRLConnectionZza2;
                    httpURLConnection2.setDefaultUseCaches(false);
                    httpURLConnection2.setConnectTimeout(60000);
                    httpURLConnection2.setReadTimeout(61000);
                    httpURLConnection2.setInstanceFollowRedirects(false);
                    httpURLConnection2.setDoInput(true);
                    if (map4 != null) {
                        try {
                            try {
                                for (Map.Entry entry2 : map4.entrySet()) {
                                    httpURLConnection2.addRequestProperty((String) entry2.getKey(), (String) entry2.getValue());
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                outputStream = null;
                                map2 = null;
                                th2 = th;
                                if (outputStream != null) {
                                    try {
                                        outputStream.close();
                                    } catch (IOException e8) {
                                        pfcVar.zzj().g.c("Error closing HTTP compressed POST connection output stream. appId", odc.O(str), e8);
                                    }
                                    break;
                                }
                                if (httpURLConnection2 != null) {
                                    httpURLConnection2.disconnect();
                                }
                                a(responseCode2, null, null, map2);
                                throw th2;
                            }
                        } catch (IOException e9) {
                            e = e9;
                            map3 = null;
                            iOException2 = e;
                            outputStream2 = null;
                            if (outputStream2 != null) {
                                try {
                                    outputStream2.close();
                                } catch (IOException e10) {
                                    pfcVar.zzj().g.c("Error closing HTTP compressed POST connection output stream. appId", odc.O(str), e10);
                                }
                                break;
                            }
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                            a(responseCode2, iOException2, null, map3);
                            return;
                        }
                    }
                    if (bArr != null) {
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                            gZIPOutputStream.write(bArr);
                            gZIPOutputStream.close();
                            byteArrayOutputStream.close();
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            pfcVar.zzj().o.b("Uploading data. size", Integer.valueOf(byteArray.length));
                            httpURLConnection2.setDoOutput(true);
                            httpURLConnection2.addRequestProperty(HttpHeaders.CONTENT_ENCODING, "gzip");
                            httpURLConnection2.setFixedLengthStreamingMode(byteArray.length);
                            httpURLConnection2.connect();
                            outputStream = httpURLConnection2.getOutputStream();
                            try {
                                outputStream.write(byteArray);
                                outputStream.close();
                            } catch (IOException e11) {
                                iOException2 = e11;
                                outputStream2 = outputStream;
                                httpURLConnection2 = httpURLConnection2;
                                map3 = null;
                                if (outputStream2 != null) {
                                    outputStream2.close();
                                    break;
                                }
                                if (httpURLConnection2 != null) {
                                    httpURLConnection2.disconnect();
                                }
                                a(responseCode2, iOException2, null, map3);
                                return;
                            } catch (Throwable th9) {
                                th = th9;
                                map2 = null;
                                th2 = th;
                                if (outputStream != null) {
                                    outputStream.close();
                                    break;
                                }
                                if (httpURLConnection2 != null) {
                                    httpURLConnection2.disconnect();
                                }
                                a(responseCode2, null, null, map2);
                                throw th2;
                            }
                        } catch (IOException e12) {
                            pfcVar.zzj().g.b("Failed to gzip post request content", e12);
                            throw e12;
                        }
                    }
                    responseCode2 = httpURLConnection2.getResponseCode();
                    Map<String, List<String>> headerFields2 = httpURLConnection2.getHeaderFields();
                    try {
                        byte[] bArrM = pfc.M(httpURLConnection2);
                        httpURLConnection2.disconnect();
                        a(responseCode2, null, bArrM, headerFields2);
                        return;
                    } catch (IOException e13) {
                        e = e13;
                        map3 = headerFields2;
                        iOException2 = e;
                        outputStream2 = null;
                        if (outputStream2 != null) {
                            outputStream2.close();
                            break;
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        a(responseCode2, iOException2, null, map3);
                        return;
                    } catch (Throwable th10) {
                        th = th10;
                        httpURLConnection2 = httpURLConnection2;
                        map2 = headerFields2;
                        outputStream = null;
                        th2 = th;
                        if (outputStream != null) {
                            outputStream.close();
                            break;
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        a(responseCode2, null, null, map2);
                        throw th2;
                    }
                } catch (IOException e14) {
                    iOException2 = e14;
                    outputStream2 = null;
                    httpURLConnection2 = null;
                } catch (Throwable th11) {
                    th2 = th11;
                    outputStream = null;
                    httpURLConnection2 = null;
                    map2 = null;
                }
                break;
        }
    }

    public tdc(pfc pfcVar, String str, URL url, byte[] bArr, HashMap map, ofc ofcVar) {
        this.g = pfcVar;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(url);
        Preconditions.checkNotNull(ofcVar);
        this.b = url;
        this.c = bArr;
        this.f = ofcVar;
        this.d = str;
        this.e = map;
    }
}
