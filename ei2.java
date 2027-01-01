package defpackage;

import android.content.Context;
import android.util.Log;
import com.crazymaple.eventtracking.ApmOkHttpEventUploader;
import com.crazymaple.im.config.CmImConfig;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.internal.dynamicloading.DexLoadErrorReporter;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.NetworkRegistry;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ei2 extends Thread {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ Object c;

    public ei2(yza yzaVar, Context context) {
        this.a = 2;
        this.c = yzaVar;
        this.b = context;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        DataOutputStream dataOutputStream;
        HttpURLConnection httpURLConnection2;
        String str3;
        String str4;
        int i2 = this.a;
        Context context = this.b;
        Object obj = this.c;
        switch (i2) {
            case 0:
                super.run();
                try {
                    HttpURLConnection httpURLConnection3 = (HttpURLConnection) new URL("https://www.facebook.com/adnw_logging/").openConnection();
                    try {
                        httpURLConnection3.setRequestMethod("POST");
                        httpURLConnection3.setRequestProperty("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8");
                        httpURLConnection3.setRequestProperty(ApmOkHttpEventUploader.HEADER_ACCEPT, ApmOkHttpEventUploader.CONTENT_TYPE_JSON);
                        httpURLConnection3.setRequestProperty("Accept-Charset", C.UTF8_NAME);
                        httpURLConnection3.setRequestProperty("user-agent", "[FBAN/AudienceNetworkForAndroid;FBSN/Android]");
                        httpURLConnection3.setDoOutput(true);
                        httpURLConnection3.setDoInput(true);
                        httpURLConnection3.connect();
                        String string = UUID.randomUUID().toString();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("attempt", MBridgeConstans.ENDCARD_URL_TYPE_PL);
                        DexLoadErrorReporter.a(context, jSONObject, string);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("subtype", "generic");
                        jSONObject2.put("subtype_code", "1320");
                        jSONObject2.put("caught_exception", "1");
                        jSONObject2.put("stacktrace", (String) obj);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("id", UUID.randomUUID().toString());
                        jSONObject3.put("type", CmImConfig.ENV_DEBUG);
                        StringBuilder sb = new StringBuilder("");
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        str = "Can't close connection.";
                        str2 = AudienceNetworkAds.TAG;
                        try {
                            sb.append(jCurrentTimeMillis / 1000);
                            jSONObject3.put("session_time", sb.toString());
                            StringBuilder sb2 = new StringBuilder("");
                            httpURLConnection2 = httpURLConnection3;
                            try {
                                sb2.append(System.currentTimeMillis() / 1000);
                                jSONObject3.put("time", sb2.toString());
                                jSONObject3.put("session_id", string);
                                jSONObject3.put("data", jSONObject2);
                                jSONObject3.put("attempt", MBridgeConstans.ENDCARD_URL_TYPE_PL);
                                DexLoadErrorReporter.a(context, jSONObject2, string);
                                JSONArray jSONArray = new JSONArray();
                                jSONArray.put(jSONObject3);
                                JSONObject jSONObject4 = new JSONObject();
                                jSONObject4.put("data", jSONObject);
                                jSONObject4.put("events", jSONArray);
                                String string2 = jSONObject4.toString();
                                dataOutputStream = new DataOutputStream(httpURLConnection2.getOutputStream());
                                try {
                                    dataOutputStream.writeBytes("payload=" + URLEncoder.encode(string2, C.UTF8_NAME));
                                    dataOutputStream.flush();
                                    byte[] bArr = new byte[16384];
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    inputStream = httpURLConnection2.getInputStream();
                                    while (true) {
                                        try {
                                            int i3 = inputStream.read(bArr);
                                            if (i3 == -1) {
                                                break;
                                            }
                                            try {
                                                byteArrayOutputStream.write(bArr, 0, i3);
                                            } catch (Throwable th) {
                                                th = th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        httpURLConnection = httpURLConnection2;
                                        try {
                                            Log.e(str2, "Can't send error.", th);
                                            if (dataOutputStream != null) {
                                                try {
                                                    break;
                                                } catch (Exception e) {
                                                }
                                            }
                                            if (inputStream != null) {
                                                try {
                                                    break;
                                                } catch (Exception e2) {
                                                }
                                            }
                                            if (httpURLConnection != null) {
                                                return;
                                            } else {
                                                return;
                                            }
                                        } finally {
                                            if (dataOutputStream != null) {
                                                try {
                                                    dataOutputStream.close();
                                                } catch (Exception e3) {
                                                    Log.e(str2, str, e3);
                                                }
                                                break;
                                            }
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Exception e4) {
                                                    Log.e(str2, str, e4);
                                                }
                                                break;
                                            }
                                            if (httpURLConnection != null) {
                                                httpURLConnection.disconnect();
                                            }
                                        }
                                    }
                                    byteArrayOutputStream.flush();
                                    try {
                                        dataOutputStream.close();
                                        str3 = str;
                                        str4 = str2;
                                    } catch (Exception e5) {
                                        str3 = str;
                                        str4 = str2;
                                        Log.e(str4, str3, e5);
                                    }
                                    try {
                                        inputStream.close();
                                        break;
                                    } catch (Exception e6) {
                                        Log.e(str4, str3, e6);
                                    }
                                    httpURLConnection2.disconnect();
                                    return;
                                } catch (Throwable th3) {
                                    th = th3;
                                    inputStream = null;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                str = str;
                                str2 = str2;
                                httpURLConnection = httpURLConnection2;
                                inputStream = null;
                                dataOutputStream = null;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            httpURLConnection2 = httpURLConnection3;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        str = "Can't close connection.";
                        str2 = AudienceNetworkAds.TAG;
                        httpURLConnection2 = httpURLConnection3;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    str = "Can't close connection.";
                    str2 = AudienceNetworkAds.TAG;
                    httpURLConnection = null;
                }
                break;
            case 1:
                super.run();
                NetworkRegistry.initializeNetworksAwait(context);
                xz6 xz6Var = (xz6) obj;
                if (xz6Var != null) {
                    ((vz6) xz6Var).a.countDown();
                    return;
                }
                return;
            default:
                yza yzaVar = (yza) obj;
                yzaVar.e(context, yzaVar.d, null);
                return;
        }
    }

    public /* synthetic */ ei2(int i2, Context context, Object obj) {
        this.a = i2;
        this.b = context;
        this.c = obj;
    }
}
