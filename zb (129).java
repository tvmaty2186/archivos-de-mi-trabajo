package com.bytedance.sdk.component.zb.ycx.ycx.ycx;

import android.text.TextUtils;
import com.bytedance.sdk.component.zb.ycx.ea;
import com.bytedance.sdk.component.zb.ycx.ok;
import com.bytedance.sdk.component.zb.ycx.ry;
import com.bytedance.sdk.component.zb.ycx.xkz;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.v10;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb implements com.bytedance.sdk.component.zb.ycx.zb {
    private static List<Object> lud;
    private AtomicBoolean dj = new AtomicBoolean(false);
    private final String sya = System.identityHashCode(this) + "-" + System.currentTimeMillis();
    ok ycx;
    com.bytedance.sdk.component.zb.ycx.dj zb;

    static {
        try {
            lud = new ArrayList();
            Class<?> cls = Class.forName("com.android.okhttp.Protocol");
            Enum enumValueOf = Enum.valueOf(cls, "HTTP_1_1");
            if (enumValueOf != null) {
                lud.add(enumValueOf);
            }
            Enum enumValueOf2 = Enum.valueOf(cls, "HTTP_2");
            if (enumValueOf2 != null) {
                lud.add(enumValueOf2);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5tgKwZQ==", "B+0hnA21fZk=", 53);
            th.getMessage();
        }
    }

    public zb(ok okVar, com.bytedance.sdk.component.zb.ycx.dj djVar) {
        this.ycx = okVar;
        this.zb = djVar;
    }

    private boolean lud() {
        if (this.ycx.lt() == null) {
            return false;
        }
        return this.ycx.lt().containsKey("Content-Type");
    }

    private static void sya(HttpURLConnection httpURLConnection) {
        try {
            Field declaredField = httpURLConnection.getClass().getDeclaredField("delegate");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(httpURLConnection);
            Field declaredField2 = obj.getClass().getDeclaredField("client");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            obj2.getClass().getDeclaredMethod("setRetryOnConnectionFailure", Boolean.TYPE).invoke(obj2, Boolean.FALSE);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0148  */
    /* JADX WARN: Code duplicated, block: B:94:0x014b A[SYNTHETIC] */
    private xkz ycx(ok okVar, List<String> list) throws IOException {
        boolean z;
        int i2;
        String string = okVar.dj().ycx().toString();
        List<String> listYcx = com.bytedance.sdk.component.ul.sya.sya.ycx().ycx(string, list);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jZb = okVar.zb();
        int size = listYcx.size();
        boolean z2 = false;
        xkz xkzVar = null;
        int i3 = 0;
        while (i3 < size) {
            String str = listYcx.get(i3);
            boolean z3 = (str == null || !str.equals(string)) ? z2 : true;
            if (System.currentTimeMillis() - jCurrentTimeMillis > jZb) {
                com.bytedance.sdk.component.ul.ycx.ycx(this.sya, string, str, -1, "Total timeout", false, i3 + 1, size);
                return xkzVar != null ? xkzVar : new fby(-1, "Total timeout", okVar, str);
            }
            int i4 = i3;
            if (this.dj.get()) {
                com.bytedance.sdk.component.ul.ycx.ycx(this.sya, string, str, fby.zb, "Request canceled", false, 1 + i4, size);
                return new fby(fby.zb, "Request canceled", okVar, str);
            }
            int i5 = i4 + 1;
            try {
                listYcx.size();
                xkz xkzVarZb = zb(z3 ? okVar : ycx(okVar, str), com.bytedance.sdk.component.ul.ycx.lud());
                if (xkzVarZb instanceof fby) {
                    ((fby) xkzVarZb).ycx(str);
                }
                try {
                    if (xkzVarZb.dj()) {
                        try {
                            com.bytedance.sdk.component.ul.sya.sya.ycx().ycx(str, string, true);
                            return xkzVarZb;
                        } catch (IOException e) {
                            e = e;
                            xkzVar = xkzVarZb;
                            jCurrentTimeMillis = jCurrentTimeMillis;
                            z = z2;
                            i2 = i4;
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5tgKwZQ==", "X+EOlA+wXs6UQuVYmAO5", Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE);
                            e.getMessage();
                            com.bytedance.sdk.component.ul.sya.sya.ycx().ycx(str, string, z);
                            com.bytedance.sdk.component.ul.ycx.ycx(this.sya, string, str, fby.ycx, e.getMessage(), true, i2 + 1, size);
                            if (i2 == listYcx.size() - 1) {
                                e.getMessage();
                            }
                            i3 = i2 + 1;
                            z2 = z;
                            jCurrentTimeMillis = jCurrentTimeMillis;
                        }
                    } else {
                        com.bytedance.sdk.component.ul.sya.sya.ycx().ycx(str, string, z2);
                        boolean z4 = z2;
                        try {
                            try {
                                try {
                                    xkzVarZb = xkzVarZb;
                                    jCurrentTimeMillis = jCurrentTimeMillis;
                                    z = z4;
                                    i2 = i4;
                                    try {
                                        com.bytedance.sdk.component.ul.ycx.ycx(this.sya, string, str, xkzVarZb.sya(), xkzVarZb.lud(), true, i5, size);
                                        xkzVarZb.sya();
                                        if (i2 == listYcx.size() - 1) {
                                            return xkzVarZb;
                                        }
                                        xkzVar = xkzVarZb;
                                        i3 = i2 + 1;
                                        z2 = z;
                                        jCurrentTimeMillis = jCurrentTimeMillis;
                                    } catch (IOException e2) {
                                        e = e2;
                                        xkzVar = xkzVarZb;
                                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5tgKwZQ==", "X+EOlA+wXs6UQuVYmAO5", Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE);
                                        e.getMessage();
                                        com.bytedance.sdk.component.ul.sya.sya.ycx().ycx(str, string, z);
                                        com.bytedance.sdk.component.ul.ycx.ycx(this.sya, string, str, fby.ycx, e.getMessage(), true, i2 + 1, size);
                                        if (i2 == listYcx.size() - 1) {
                                            e.getMessage();
                                        }
                                    }
                                } catch (IOException e3) {
                                    e = e3;
                                    xkzVarZb = xkzVarZb;
                                    jCurrentTimeMillis = jCurrentTimeMillis;
                                    z = z4;
                                    i2 = i4;
                                }
                            } catch (IOException e4) {
                                e = e4;
                                z = z4;
                                i2 = i4;
                            }
                        } catch (IOException e5) {
                            e = e5;
                        }
                    }
                } catch (IOException e6) {
                    e = e6;
                    xkzVarZb = xkzVarZb;
                    z = z2;
                }
                i2 = i4;
                xkzVar = xkzVarZb;
            } catch (IOException e7) {
                e = e7;
            }
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5tgKwZQ==", "X+EOlA+wXs6UQuVYmAO5", Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE);
            e.getMessage();
            com.bytedance.sdk.component.ul.sya.sya.ycx().ycx(str, string, z);
            com.bytedance.sdk.component.ul.ycx.ycx(this.sya, string, str, fby.ycx, e.getMessage(), true, i2 + 1, size);
            if (i2 == listYcx.size() - 1) {
                e.getMessage();
            }
            i3 = i2 + 1;
            z2 = z;
            jCurrentTimeMillis = jCurrentTimeMillis;
        }
        return xkzVar != null ? xkzVar : new fby(fby.ycx, "No URLs to try", okVar, (String) v10.c(1, listYcx));
    }

    private xkz zb(ok okVar, boolean z) throws IOException {
        HttpURLConnection httpURLConnection;
        IOException e;
        String strYcx;
        int i2 = fby.ycx;
        HttpURLConnection httpURLConnection2 = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(okVar.dj().ycx().toString()).openConnection();
            if (z) {
                try {
                    if (!"setting".equals(okVar.fby()) && !"gecko".equals(okVar.fby()) && !"load_ug_t".equals(okVar.fby()) && !"pixel_web".equals(okVar.fby())) {
                        zb(httpURLConnection);
                    }
                } catch (IOException e2) {
                    e = e2;
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5tgKwZQ==", "X+EOlA+wRtWJTd5TjR0=", Sdk.SDKError.Reason.MRAID_ERROR_VALUE);
                    if (i2 == -1 && z) {
                        okVar.dj().ycx().toString();
                        return zb(okVar, false);
                    }
                    strYcx = ycx(httpURLConnection, e);
                } catch (Exception e3) {
                    e = e3;
                    httpURLConnection2 = httpURLConnection;
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5tgKwZQ==", "X+EOlA+wRtWJTd5TjR0=", Sdk.SDKError.Reason.ASSET_FAILED_TO_DELETE_VALUE);
                    strYcx = ycx(httpURLConnection2, e);
                }
            }
            if (okVar.lt() != null && !okVar.lt().isEmpty()) {
                for (Map.Entry<String, List<String>> entry : okVar.lt().entrySet()) {
                    String key = entry.getKey();
                    for (String str : entry.getValue()) {
                        if ("_disable_retry".equals(key) && "1".equals(str)) {
                            sya(httpURLConnection);
                        } else {
                            httpURLConnection.addRequestProperty(key, str);
                        }
                    }
                }
            }
            ea eaVar = okVar.ycx;
            if (eaVar != null) {
                TimeUnit timeUnit = eaVar.sya;
                if (timeUnit != null) {
                    httpURLConnection.setConnectTimeout((int) timeUnit.toMillis(eaVar.zb));
                }
                ea eaVar2 = okVar.ycx;
                TimeUnit timeUnit2 = eaVar2.lud;
                if (timeUnit2 != null) {
                    httpURLConnection.setReadTimeout((int) timeUnit2.toMillis(eaVar2.dj));
                }
            }
            if (okVar.jc() == null) {
                httpURLConnection.setRequestMethod("GET");
            } else {
                if (!lud() && okVar.jc().sya != null) {
                    httpURLConnection.addRequestProperty("Content-Type", okVar.jc().sya.ycx());
                }
                httpURLConnection.setRequestMethod(okVar.lud());
                if ("POST".equalsIgnoreCase(okVar.lud())) {
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    if (ycx(okVar.jc())) {
                        outputStream.write(okVar.jc().lud);
                    } else if (zb(okVar.jc())) {
                        outputStream.write(okVar.jc().dj.getBytes());
                    }
                    outputStream.flush();
                    outputStream.close();
                }
            }
            com.bytedance.sdk.component.sya.ycx.ycx ycxVar = okVar.zb;
            if (ycxVar != null) {
                ycxVar.zb();
            }
            httpURLConnection.connect();
            com.bytedance.sdk.component.sya.ycx.ycx ycxVar2 = okVar.zb;
            if (ycxVar2 != null) {
                ycxVar2.sya();
            }
            int responseCode = httpURLConnection.getResponseCode();
            com.bytedance.sdk.component.sya.ycx.ycx ycxVar3 = okVar.zb;
            if (ycxVar3 != null) {
                ycxVar3.lud();
            }
            if (!this.dj.get()) {
                return new fby(httpURLConnection, okVar, responseCode);
            }
            i2 = fby.zb;
            ycx(httpURLConnection);
            strYcx = "internal error";
            return new fby(i2, strYcx, okVar);
        } catch (IOException e4) {
            httpURLConnection = null;
            e = e4;
        } catch (Exception e5) {
            e = e5;
        }
    }

    /* JADX INFO: renamed from: dj, reason: merged with bridge method [inline-methods] */
    public com.bytedance.sdk.component.zb.ycx.zb clone() {
        return new zb(this.ycx, this.zb);
    }

    @Override // com.bytedance.sdk.component.zb.ycx.zb
    public void sya() {
        this.dj.set(true);
    }

    private boolean ycx(ry ryVar) {
        ok okVar;
        byte[] bArr;
        return ryVar != null && (okVar = this.ycx) != null && "POST".equalsIgnoreCase(okVar.lud()) && ryVar.lt == ry.ycx.BYTE_ARRAY_TYPE && (bArr = ryVar.lud) != null && bArr.length > 0;
    }

    public xkz ycx(ok okVar) throws IOException {
        return ycx(okVar, com.bytedance.sdk.component.ul.ycx.lud());
    }

    public xkz ycx(ok okVar, boolean z) throws IOException {
        boolean zLt = com.bytedance.sdk.component.ul.ycx.lt();
        List<String> listYcx = okVar != null ? okVar.ycx() : null;
        boolean z2 = (listYcx == null || listYcx.isEmpty()) ? false : true;
        if (zLt && z2) {
            return ycx(okVar, listYcx);
        }
        return zb(okVar, z);
    }

    private ok ycx(ok okVar, String str) {
        return okVar.ea().zb(str).zb();
    }

    @Override // com.bytedance.sdk.component.zb.ycx.zb
    public ok ycx() {
        return this.ycx;
    }

    private void ycx(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5tgKwZQ==", "SO8rkCe1esSPRNlYjwU=", Sdk.SDKError.Reason.MRAID_UNRECOGNIZED_COMMAND_VALUE);
                e.getMessage();
            }
        }
    }

    private static String ycx(HttpURLConnection httpURLConnection, Exception exc) {
        if (httpURLConnection != null) {
            try {
                InputStream errorStream = httpURLConnection.getErrorStream();
                if (errorStream != null) {
                    return errorStream.toString();
                }
                return "connection is null or errorStream is null";
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5tgKwZQ==", "XOs5sBu/bNeUQ9hToQKn", 337);
                return exc.getMessage();
            }
        }
        return "connection is null or errorStream is null";
    }

    @Override // com.bytedance.sdk.component.zb.ycx.zb
    public void ycx(final com.bytedance.sdk.component.zb.ycx.sya syaVar) {
        com.bytedance.sdk.component.sya.ycx.ycx ycxVar;
        ok okVar = this.ycx;
        if (okVar != null && (ycxVar = okVar.zb) != null) {
            ycxVar.syc();
        }
        this.zb.zb().submit(new com.bytedance.sdk.component.fby.zb.sya(this.ycx.fby(), this.ycx.jw()) { // from class: com.bytedance.sdk.component.zb.ycx.ycx.ycx.zb.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    xkz xkzVarZb = zb.this.zb();
                    com.bytedance.sdk.component.zb.ycx.sya syaVar2 = syaVar;
                    if (xkzVarZb == null) {
                        syaVar2.ycx(zb.this, new IOException("response is null"));
                    } else {
                        syaVar2.ycx(zb.this, xkzVarZb);
                    }
                } catch (IOException e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5tgKwZYPS", "Sfsj", 393);
                    syaVar.ycx(zb.this, e);
                }
            }
        });
    }

    private boolean zb(ry ryVar) {
        ok okVar;
        return (ryVar == null || (okVar = this.ycx) == null || !"POST".equalsIgnoreCase(okVar.lud()) || ryVar.lt != ry.ycx.STRING_TYPE || TextUtils.isEmpty(ryVar.dj)) ? false : true;
    }

    @Override // com.bytedance.sdk.component.zb.ycx.zb
    public xkz zb() throws IOException {
        List<com.bytedance.sdk.component.zb.ycx.fby> list;
        com.bytedance.sdk.component.sya.ycx.ycx ycxVar;
        ok okVar = this.ycx;
        if (okVar != null && (ycxVar = okVar.zb) != null) {
            if (ycxVar.xkz() == 0) {
                this.ycx.zb.syc();
            }
            this.ycx.zb.ycx();
        }
        this.zb.sya().remove(this);
        this.zb.dj().add(this);
        com.bytedance.sdk.component.zb.ycx.dj djVar = this.zb;
        if (djVar instanceof lt) {
            if (this.zb.dj().size() + djVar.sya().size() > this.zb.ycx() || this.dj.get()) {
                this.zb.dj().remove(this);
                return new fby(fby.ycx, "Maximum number of requests exceeded", this.ycx);
            }
        }
        try {
            ea eaVar = this.ycx.ycx;
            if (eaVar != null && (list = eaVar.ycx) != null && list.size() > 0) {
                ArrayList arrayList = new ArrayList(this.ycx.ycx.ycx);
                arrayList.add(new com.bytedance.sdk.component.zb.ycx.fby() { // from class: com.bytedance.sdk.component.zb.ycx.ycx.ycx.zb.1
                    @Override // com.bytedance.sdk.component.zb.ycx.fby
                    public xkz ycx(com.bytedance.sdk.component.zb.ycx.fby.ycx ycxVar2) throws IOException {
                        return zb.this.ycx(ycxVar2.ycx());
                    }
                });
                xkz xkzVarYcx = ((com.bytedance.sdk.component.zb.ycx.fby) arrayList.get(0)).ycx(new sya(arrayList, this.ycx));
                this.zb.dj().remove(this);
                return xkzVarYcx;
            }
            xkz xkzVarYcx2 = ycx(this.ycx);
            this.zb.dj().remove(this);
            return xkzVarYcx2;
        } catch (Throwable th) {
            try {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5tgKwZQ==", "XvYolhaobA==", 99);
                throw new IOException(th.getMessage());
            } catch (Throwable th2) {
                this.zb.dj().remove(this);
                throw th2;
            }
        }
    }

    private static void zb(HttpURLConnection httpURLConnection) {
        try {
            Field declaredField = httpURLConnection.getClass().getDeclaredField("delegate");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(httpURLConnection);
            Field declaredField2 = obj.getClass().getDeclaredField("client");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (lud.size() == 2) {
                obj2.getClass().getDeclaredMethod("setProtocols", List.class).invoke(obj2, lud);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5tgKwZQ==", "VP4omyuofdfS", 353);
            th.getMessage();
        }
    }
}
