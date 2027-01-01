package com.bytedance.sdk.openadsdk.dv;

import android.text.TextUtils;
import android.util.Log;
import com.crazymaple.eventtracking.ApmOkHttpEventUploader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj {
    private ycx dj;
    private lt sya;
    private sya zb;
    private final String ycx = "StrategyCenter";
    private int lud = 0;
    private final ConcurrentHashMap<String, Object> lt = new ConcurrentHashMap<>();
    private Runnable ul = new Runnable() { // from class: com.bytedance.sdk.openadsdk.dv.dj.2
        @Override // java.lang.Runnable
        public void run() {
            dj.this.sya();
        }
    };

    public dj(lt ltVar) {
        this.zb = null;
        ul ulVar = new ul(ltVar);
        this.sya = ulVar;
        String strSya = ulVar.sya();
        if (!TextUtils.isEmpty(strSya) && !strSya.startsWith("pag")) {
            strSya = "pag_".concat(strSya);
        }
        this.zb = new sya(this.sya.zb(), strSya);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dj() {
        this.lt.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sya() {
        lt ltVar = this.sya;
        if (ltVar == null || ltVar.lud() == null || this.sya.lt() == null || this.sya.fby()) {
            return;
        }
        this.sya.ycx().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dv.dj.1
            @Override // java.lang.Runnable
            public void run() {
                OutputStream outputStream;
                dj.this.lud++;
                try {
                    if (dj.this.dj != null) {
                        dj.this.dj.ycx();
                    }
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(dj.this.sya.lud()).openConnection();
                    if (dj.this.sya.ul() != null && dj.this.sya.ul().size() > 0) {
                        for (Map.Entry<String, String> entry : dj.this.sya.ul().entrySet()) {
                            httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                        }
                    }
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", ApmOkHttpEventUploader.CONTENT_TYPE_JSON);
                    try {
                        outputStream = httpURLConnection.getOutputStream();
                        try {
                            outputStream.write(dj.this.sya.lt().toString().getBytes());
                            outputStream.close();
                            int responseCode = httpURLConnection.getResponseCode();
                            Log.i("StrategyCenter", "executing strategy fetch");
                            if (responseCode == 200) {
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                                StringBuffer stringBuffer = new StringBuffer();
                                while (true) {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    } else {
                                        stringBuffer.append(line);
                                    }
                                }
                                bufferedReader.close();
                                JSONObject jSONObjectYcx = dj.this.sya.ycx(new JSONObject(stringBuffer.toString()));
                                dj.this.zb.zb();
                                dj.this.dj();
                                dj.this.zb.ycx(jSONObjectYcx);
                                if (dj.this.dj != null) {
                                    dj.this.dj.zb();
                                }
                            } else if (dj.this.dj != null) {
                                dj.this.dj.ycx(responseCode, httpURLConnection.getResponseMessage());
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        outputStream = null;
                    }
                } catch (Throwable th3) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE58FsilP6yqM", "aPo/lBe5bt6jT9lJiQPkeQ==", "Sfsj", 110);
                    Log.e("StrategyCenter", th3.getMessage() == null ? "error " : th3.getMessage());
                    if (dj.this.dj != null) {
                        dj.this.dj.ycx(-1, th3.getMessage());
                    }
                }
                dj.this.zb.ycx("local_last_update_time", System.currentTimeMillis());
                dj.this.ycx();
            }
        });
    }

    public void ycx() {
        if (this.sya != null) {
            int i2 = 3600000;
            int iYcx = this.zb.ycx("req_interval", 3600000);
            long j = 0;
            long jZb = this.zb.zb("local_last_update_time", 0L);
            if (iYcx >= 600000 && iYcx <= 86400000) {
                i2 = iYcx;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - jZb;
            Log.i("StrategyCenter", "before  realInterval=".concat(String.valueOf(jCurrentTimeMillis)));
            if (jCurrentTimeMillis >= 0) {
                long j2 = i2;
                if (jCurrentTimeMillis <= j2) {
                    j = j2 - jCurrentTimeMillis;
                }
            }
            Log.i("StrategyCenter", "after  realInterval=".concat(String.valueOf(j)));
            this.sya.dj().removeCallbacks(this.ul);
            if (this.lud > 24) {
                return;
            }
            this.sya.dj().postDelayed(this.ul, j);
        }
    }

    public sya zb() {
        return this.zb;
    }

    public void ycx(ycx ycxVar) {
        this.dj = ycxVar;
    }

    public int ycx(String str, int i2) {
        sya syaVar = this.zb;
        return syaVar == null ? i2 : syaVar.ycx(str, i2);
    }

    public String ycx(String str, String str2) {
        sya syaVar = this.zb;
        return syaVar == null ? str2 : syaVar.ycx(str, str2);
    }

    public boolean ycx(String str, boolean z) {
        sya syaVar = this.zb;
        return syaVar == null ? z : syaVar.ycx(str, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        if (r7.getClass().isInstance(r0) != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T ycx(java.lang.String r6, T r7, com.bytedance.sdk.openadsdk.dv.zb.ycx<T> r8) {
        /*
            r5 = this;
            com.bytedance.sdk.openadsdk.dv.sya r0 = r5.zb
            if (r0 == 0) goto L40
            if (r6 != 0) goto L7
            goto L40
        L7:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r5.lt
            java.lang.Object r0 = r0.get(r6)
            java.lang.String r1 = "XOs5ugG2bMSU"
            java.lang.String r2 = "aPo/lBe5bt6jT9lJiQM="
            java.lang.String r3 = "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE58FsilP6yqM"
            if (r0 == 0) goto L2a
            if (r7 == 0) goto L29
            java.lang.Class r4 = r7.getClass()     // Catch: java.lang.Exception -> L22
            boolean r4 = r4.isInstance(r0)     // Catch: java.lang.Exception -> L22
            if (r4 == 0) goto L2a
            goto L29
        L22:
            r0 = move-exception
            r4 = 223(0xdf, float:3.12E-43)
            com.bytedance.sdk.openadsdk.oty.sya.ycx(r0, r3, r2, r1, r4)
            goto L2a
        L29:
            return r0
        L2a:
            if (r8 == 0) goto L40
            com.bytedance.sdk.openadsdk.dv.sya r0 = r5.zb     // Catch: java.lang.Exception -> L3a
            java.lang.Object r8 = r0.ycx(r6, r7, r8)     // Catch: java.lang.Exception -> L3a
            if (r8 == 0) goto L40
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r5 = r5.lt     // Catch: java.lang.Exception -> L3a
            r5.put(r6, r8)     // Catch: java.lang.Exception -> L3a
            return r8
        L3a:
            r5 = move-exception
            r6 = 235(0xeb, float:3.3E-43)
            com.bytedance.sdk.openadsdk.oty.sya.ycx(r5, r3, r2, r1, r6)
        L40:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.dv.dj.ycx(java.lang.String, java.lang.Object, com.bytedance.sdk.openadsdk.dv.zb$ycx):java.lang.Object");
    }
}
