package com.aliyun.sls.android.producer;

import android.text.TextUtils;
import com.aliyun.sls.android.producer.utils.TimeUtils;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class LogProducerHttpTool {
    private static final String TAG = "LogProducerHttpTool";
    private static NetworkInterface sNetworkInterface;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface NetworkInterface {
        NetworkResponse send(String str, String str2, String[] strArr, byte[] bArr);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class NetworkResponse {
        public String errorMessage = "";
        public Map<String, List<String>> headers;
        public int statusCode;
    }

    public static LogHttpResponse android_http_post(String str, String str2, String[] strArr, byte[] bArr) {
        NetworkResponse networkResponseSend;
        NetworkInterface networkInterface = sNetworkInterface;
        if (networkInterface != null && (networkResponseSend = networkInterface.send(str, str2, strArr, bArr)) != null) {
            updateTimeFromResponse(networkResponseSend.headers);
            if (shouldRetrySendData(networkResponseSend.statusCode, networkResponseSend.headers)) {
                networkResponseSend.statusCode = -1;
            }
            String requestIdFromResponse = getRequestIdFromResponse(networkResponseSend.headers);
            LogHttpResponse logHttpResponse = new LogHttpResponse();
            logHttpResponse.setStatusCode(networkResponseSend.statusCode);
            logHttpResponse.setErrorMessage(TextUtils.isEmpty(networkResponseSend.errorMessage) ? "" : networkResponseSend.errorMessage);
            logHttpResponse.setRequestId(TextUtils.isEmpty(requestIdFromResponse) ? "" : requestIdFromResponse);
            return logHttpResponse;
        }
        try {
            HttpURLConnection httpURLConnectionCreateConnection = createConnection(str, str2, strArr);
            writeToConnection(httpURLConnectionCreateConnection, str2, bArr);
            updateTimeFromResponse(httpURLConnectionCreateConnection.getHeaderFields());
            return processResponse(httpURLConnectionCreateConnection);
        } catch (Exception e) {
            e.getLocalizedMessage();
            LogHttpResponse logHttpResponse2 = new LogHttpResponse();
            logHttpResponse2.setStatusCode(-1);
            logHttpResponse2.setRequestId("");
            String message = e.getMessage();
            logHttpResponse2.setErrorMessage(message != null ? message : "");
            return logHttpResponse2;
        }
    }

    public static HttpURLConnection createConnection(String str, String str2, String[] strArr) throws Exception {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        if ("post".equalsIgnoreCase(str2)) {
            httpURLConnection.setDoOutput(true);
        }
        httpURLConnection.setRequestMethod(str2);
        if (strArr != null) {
            int length = strArr.length / 2;
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = i2 * 2;
                httpURLConnection.setRequestProperty(strArr[i3], strArr[i3 + 1]);
            }
        }
        return httpURLConnection;
    }

    private static String getRequestIdFromResponse(Map<String, List<String>> map) {
        List<String> list;
        if (map == null || (list = map.get("x-log-requestid")) == null || list.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(", ");
        }
        return sb.substring(0, sb.length() - 2);
    }

    public static LogHttpResponse processResponse(HttpURLConnection httpURLConnection) throws Exception {
        String headerField = httpURLConnection.getHeaderField("x-log-requestid");
        if (headerField == null) {
            headerField = "";
        }
        LogHttpResponse logHttpResponse = new LogHttpResponse();
        logHttpResponse.setRequestId(headerField);
        logHttpResponse.setErrorMessage("");
        int responseCode = httpURLConnection.getResponseCode();
        logHttpResponse.setStatusCode(responseCode);
        if (responseCode / 100 == 2) {
            return logHttpResponse;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            sb.append(line);
        }
        bufferedReader.close();
        logHttpResponse.setErrorMessage(sb.toString());
        if (shouldRetrySendData(responseCode, httpURLConnection.getHeaderFields())) {
            logHttpResponse.setStatusCode(-1);
        }
        return logHttpResponse;
    }

    public static void setNetworkInterface(NetworkInterface networkInterface) {
        sNetworkInterface = networkInterface;
    }

    public static boolean shouldRetrySendData(int i2, Map<String, List<String>> map) {
        List<String> list;
        if (map == null || (list = map.get("x-log-requestid")) == null || list.isEmpty()) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(", ");
        }
        return 400 == i2 && TextUtils.isEmpty(sb.substring(0, sb.length() + (-2)));
    }

    public static long toLong(String str) {
        try {
            return Long.parseLong(str);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static void updateTimeFromResponse(Map<String, List<String>> map) {
        List<String> list;
        if (map == null || (list = map.get("x-log-time")) == null || list.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(", ");
        }
        String strSubstring = sb.substring(0, sb.length() - 2);
        if (strSubstring == null || strSubstring.isEmpty()) {
            return;
        }
        long j = toLong(strSubstring);
        if (j <= 1500000000 || j >= 4294967294L) {
            return;
        }
        TimeUtils.getInstance().updateServerTime(j);
    }

    public static void writeToConnection(HttpURLConnection httpURLConnection, String str, byte[] bArr) throws Exception {
        if ("post".equalsIgnoreCase(str)) {
            DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
            dataOutputStream.write(bArr);
            dataOutputStream.flush();
            dataOutputStream.close();
        }
    }

    public static LogHttpResponse android_http_post(String str, String[] strArr, byte[] bArr) {
        return android_http_post(str, "POST", strArr, bArr);
    }
}
