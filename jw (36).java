package com.bytedance.sdk.component.zb.ycx.ycx.ycx;

import com.bytedance.sdk.component.zb.ycx.syc;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class jw extends syc {
    InputStream sya;
    HttpURLConnection ycx;
    InputStream zb;

    public jw(HttpURLConnection httpURLConnection) throws IOException {
        this.ycx = httpURLConnection;
        InputStream inputStream = httpURLConnection.getInputStream();
        this.sya = inputStream;
        this.zb = new ul(inputStream, httpURLConnection);
    }

    @Override // com.bytedance.sdk.component.zb.ycx.syc, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.zb.close();
            this.ycx.disconnect();
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5pwaveciOWdJ/gxW5", "WOIihgY=", 63);
        }
    }

    @Override // com.bytedance.sdk.component.zb.ycx.syc
    public byte[] dj() {
        try {
            if (this.sya == null) {
                return new byte[0];
            }
            byte[] bArr = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int i2 = this.zb.read(bArr);
                if (i2 == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5pwaveciOWdJ/gxW5", "Wfc5kBA=", 86);
            return new byte[0];
        }
    }

    @Override // com.bytedance.sdk.component.zb.ycx.syc
    public String lt() {
        return this.ycx.getContentEncoding();
    }

    @Override // com.bytedance.sdk.component.zb.ycx.syc
    public com.bytedance.sdk.component.zb.ycx.jw lud() {
        if (this.ycx.getContentType() != null) {
            return com.bytedance.sdk.component.zb.ycx.jw.ycx(this.ycx.getContentType());
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.zb.ycx.syc
    public InputStream sya() {
        return this.zb;
    }

    @Override // com.bytedance.sdk.component.zb.ycx.syc
    public long ycx() {
        try {
            return this.ycx.getContentLength();
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5pwaveciOWdJ/gxW5", "WOEjgQayfeuFRNBJhA==", 35);
            return 0L;
        }
    }

    @Override // com.bytedance.sdk.component.zb.ycx.syc
    public String zb() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.zb));
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    String string = stringBuffer.toString();
                    close();
                    return string;
                }
                stringBuffer.append(line + "\n");
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5pwaveciOWdJ/gxW5", "SPo/nA27", 53);
            return "";
        }
    }

    public jw(HttpURLConnection httpURLConnection, InputStream inputStream) {
        this.ycx = httpURLConnection;
        this.sya = inputStream;
        this.zb = new ul(inputStream, httpURLConnection);
    }
}
