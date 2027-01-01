package com.bytedance.sdk.component.zb.ycx.ycx.ycx;

import android.text.TextUtils;
import com.bytedance.sdk.component.zb.ycx.ok;
import com.bytedance.sdk.component.zb.ycx.syc;
import com.bytedance.sdk.component.zb.ycx.xkz;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class fby extends xkz {
    public static int ycx = -1;
    public static int zb = -2;
    ok dj;
    String lt;
    final int lud;
    HttpURLConnection sya;
    String ul;

    public fby(int i2, String str, ok okVar, String str2) {
        this.lt = str;
        this.dj = okVar;
        this.lud = i2;
        this.ul = str2;
    }

    @Override // com.bytedance.sdk.component.zb.ycx.xkz, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            syc sycVarLt = lt();
            if (sycVarLt != null) {
                sycVarLt.close();
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5pwaveciOWdI=", "WOIihgY=", 155);
        }
    }

    @Override // com.bytedance.sdk.component.zb.ycx.xkz
    public boolean dj() {
        int i2 = this.lud;
        return i2 >= 200 && i2 < 300;
    }

    public ok ea() {
        return this.dj;
    }

    @Override // com.bytedance.sdk.component.zb.ycx.xkz
    public com.bytedance.sdk.component.zb.ycx.jc fby() {
        if (ea() == null || ea().zb == null) {
            return null;
        }
        return new com.bytedance.sdk.component.zb.ycx.jc(ea().zb);
    }

    @Override // com.bytedance.sdk.component.zb.ycx.xkz
    public Map<String, List<String>> jc() {
        HttpURLConnection httpURLConnection = this.sya;
        return httpURLConnection == null ? new HashMap() : httpURLConnection.getHeaderFields();
    }

    @Override // com.bytedance.sdk.component.zb.ycx.xkz
    public String jw() {
        return this.ul;
    }

    @Override // com.bytedance.sdk.component.zb.ycx.xkz
    public syc lt() {
        com.bytedance.sdk.component.sya.ycx.ycx ycxVar;
        com.bytedance.sdk.component.sya.ycx.ycx ycxVar2;
        ok okVar = this.dj;
        if (okVar != null && (ycxVar2 = okVar.zb) != null) {
            ycxVar2.ea();
        }
        jw jwVar = null;
        try {
            HttpURLConnection httpURLConnection = this.sya;
            if (httpURLConnection == null) {
                return null;
            }
            return new jw(httpURLConnection);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5pwaveciOWdI=", "WeEpjA==", 100);
            HttpURLConnection httpURLConnection2 = this.sya;
            jwVar = new jw(httpURLConnection2, httpURLConnection2.getErrorStream());
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5pwaveciOWdI=", "WeEpjA==", 103);
            th.getMessage();
        } finally {
            ok okVar2 = this.dj;
            if (okVar2 != null && (ycxVar = okVar2.zb) != null) {
                ycxVar.ry();
            }
        }
        return jwVar;
    }

    @Override // com.bytedance.sdk.component.zb.ycx.xkz
    public String lud() throws IOException {
        return !TextUtils.isEmpty(this.lt) ? this.lt : this.sya.getResponseMessage();
    }

    @Override // com.bytedance.sdk.component.zb.ycx.xkz
    public int sya() {
        return this.lud;
    }

    public String toString() {
        return "";
    }

    @Override // com.bytedance.sdk.component.zb.ycx.xkz
    public com.bytedance.sdk.component.zb.ycx.lt ul() {
        if (this.sya == null) {
            return new com.bytedance.sdk.component.zb.ycx.lt(new String[0]);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<String>> entry : this.sya.getHeaderFields().entrySet()) {
            for (String str : entry.getValue()) {
                if (!"Content-Range".equalsIgnoreCase(entry.getKey()) || sya() != 206) {
                    arrayList.add(entry.getKey());
                    arrayList.add(str);
                }
            }
        }
        return new com.bytedance.sdk.component.zb.ycx.lt((String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    @Override // com.bytedance.sdk.component.zb.ycx.xkz
    public long ycx() {
        return 0L;
    }

    @Override // com.bytedance.sdk.component.zb.ycx.xkz
    public long zb() {
        return 0L;
    }

    public void ycx(String str) {
        this.ul = str;
    }

    public fby(int i2, String str, ok okVar) {
        this.lt = str;
        this.dj = okVar;
        this.lud = i2;
    }

    public fby(HttpURLConnection httpURLConnection, ok okVar, int i2) {
        this.sya = httpURLConnection;
        this.dj = okVar;
        this.lud = i2;
    }
}
