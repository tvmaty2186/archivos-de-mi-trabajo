package io.adjoe.core.net;

import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class x6 {
    public static void a(w5 w5Var, HttpsURLConnection httpsURLConnection) {
        if (TextUtils.isEmpty(w5Var.c)) {
            return;
        }
        DataOutputStream dataOutputStream = null;
        try {
            httpsURLConnection.setDoOutput(true);
            dataOutputStream = "gzip".equals(w5Var.d.get("content-encoding")) ? new DataOutputStream(new GZIPOutputStream(httpsURLConnection.getOutputStream())) : new DataOutputStream(httpsURLConnection.getOutputStream());
            dataOutputStream.writeBytes(w5Var.c);
            dataOutputStream.flush();
        } finally {
            a(dataOutputStream);
        }
    }

    public static String a(InputStream inputStream) throws Throwable {
        if (inputStream == null) {
            return "";
        }
        BufferedReader bufferedReader = null;
        try {
            StringBuilder sb = new StringBuilder();
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                try {
                    String line = bufferedReader2.readLine();
                    if (line != null) {
                        sb.append(line);
                    } else {
                        String string = sb.toString();
                        a(bufferedReader2);
                        a((Closeable) inputStream);
                        return string;
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    a(bufferedReader);
                    a((Closeable) inputStream);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void a(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e) {
            Log.e("AdjoeNetwork", "Unable to close the stream", e);
        }
    }
}
