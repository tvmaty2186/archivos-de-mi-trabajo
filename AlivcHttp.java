package com.aliyun.common.network;

import com.aliyun.aio.keep.CalledByNative;
import com.tiktok.util.UrlConst;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@CalledByNative
public class AlivcHttp {
    public static boolean isHttps(AlivcHttpRequest alivcHttpRequest) {
        return alivcHttpRequest.getUrl().startsWith(UrlConst.HTTPS);
    }

    public static boolean needOutput(AlivcHttpRequest alivcHttpRequest) {
        if (alivcHttpRequest != null) {
            return ("POST".equalsIgnoreCase(alivcHttpRequest.getMethod()) || "PUT".equalsIgnoreCase(alivcHttpRequest.getMethod())) && alivcHttpRequest.getBody() != null && alivcHttpRequest.getBody().length > 0;
        }
        return false;
    }

    private static String readStream(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return "";
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        byte[] bArr = new byte[4096];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i2 = bufferedInputStream.read(bArr);
            if (i2 == -1) {
                return byteArrayOutputStream.toString();
            }
            byteArrayOutputStream.write(bArr, 0, i2);
        }
    }

    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0106: MOVE (r18 I:??[long, double]) = (r12 I:??[long, double]) (LINE:263), block:B:62:0x0104 */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0111: MOVE (r18 I:??[long, double]) = (r12 I:??[long, double]) (LINE:274), block:B:64:0x010f */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x011c: MOVE (r18 I:??[long, double]) = (r12 I:??[long, double]) (LINE:285), block:B:66:0x011a */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0127: MOVE (r18 I:??[long, double]) = (r12 I:??[long, double]) (LINE:296), block:B:68:0x0125 */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0132: MOVE (r18 I:??[long, double]) = (r12 I:??[long, double]) (LINE:307), block:B:70:0x0130 */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 6861. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static com.aliyun.common.network.AlivcHttpResponse request(com.aliyun.common.network.AlivcHttpRequest r20) {
        /*
            Method dump skipped, instruction units count: 686
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliyun.common.network.AlivcHttp.request(com.aliyun.common.network.AlivcHttpRequest):com.aliyun.common.network.AlivcHttpResponse");
    }

    private static void safeClose(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static boolean trustAllSSLCert(AlivcHttpRequest alivcHttpRequest) {
        return alivcHttpRequest.isTrustAllSSLCert();
    }

    public static void skipSSLVerification(HttpsURLConnection httpsURLConnection) throws NoSuchAlgorithmException, KeyManagementException {
    }
}
