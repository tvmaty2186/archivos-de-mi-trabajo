package com.bytedance.sdk.component.ul.zb;

import android.text.TextUtils;
import com.bytedance.sdk.component.zb.ycx.ea;
import com.bytedance.sdk.component.zb.ycx.ok;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class sya {
    protected com.bytedance.sdk.openadsdk.pmi.dj jw;
    int lt;
    String lud;
    protected ea sya;
    private List<String> zb;
    protected String dj = null;
    protected final Map<String, String> ul = new HashMap();
    protected String fby = null;
    private String ycx = null;
    private long ea = 30000;
    protected boolean jc = false;

    public sya(ea eaVar) {
        this.sya = eaVar;
        try {
            dj(UUID.randomUUID().toString());
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "des5sBu5atKURcU=", "B+cjnBfi", 93);
            th.getMessage();
        }
    }

    public void dj(Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.ul.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public void fby() {
        if (this.jw == null) {
            return;
        }
        try {
            ea eaVar = this.sya;
            if (eaVar == null || eaVar.ycx() == null) {
                return;
            }
            this.sya.ycx().zb(this.jw);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "des5sBu5atKURcU=", "SesumhG4WtKDSdJOnw==", Sdk.SDKError.Reason.AD_EXPIRED_VALUE);
        }
    }

    public void jw() {
        if (this.jw == null) {
            return;
        }
        try {
            ea eaVar = this.sya;
            if (eaVar == null || eaVar.ycx() == null) {
                return;
            }
            this.sya.ycx().sya(this.jw);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "des5sBu5atKURcU=", "SesumhG4T8aJRg==", Sdk.SDKError.Reason.AD_CLOSED_MISSING_HEARTBEAT_VALUE);
        }
    }

    public String lt() {
        return this.fby;
    }

    public final com.bytedance.sdk.component.ul.zb lud() {
        com.bytedance.sdk.component.ul.zb zbVarYcx;
        ul();
        try {
            zbVarYcx = ycx();
            if (zbVarYcx != null) {
                try {
                    if (zbVarYcx.lt()) {
                        fby();
                        return zbVarYcx;
                    }
                } catch (Throwable th) {
                    th = th;
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "des5sBu5atKURcU=", "XvYolhaobA==", 169);
                    jw();
                    return zbVarYcx;
                }
            }
            jw();
            return zbVarYcx;
        } catch (Throwable th2) {
            th = th2;
            zbVarYcx = null;
        }
    }

    public String sya() {
        return this.ycx;
    }

    public void ul() {
        if (this.jw == null) {
            return;
        }
        try {
            ea eaVar = this.sya;
            if (eaVar == null || eaVar.ycx() == null) {
                return;
            }
            this.sya.ycx().ycx(this.jw);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "des5sBu5atKURcU=", "SesumhG4WtOBWMM=", 289);
        }
    }

    public abstract com.bytedance.sdk.component.ul.zb ycx();

    public abstract void ycx(com.bytedance.sdk.component.ul.ycx.ycx ycxVar);

    public void ycx(ok.ycx ycxVar) {
        if (com.bytedance.sdk.component.ul.ycx.lt()) {
            List<String> list = this.zb;
            if (list != null && !list.isEmpty()) {
                ycxVar.ycx(this.zb);
            }
            ycxVar.ycx(this.ea);
        }
    }

    public void zb() {
        ea eaVar;
        if (this.dj == null || (eaVar = this.sya) == null) {
            return;
        }
        com.bytedance.sdk.component.zb.ycx.dj djVarZb = eaVar.zb();
        synchronized (djVarZb) {
            try {
                for (com.bytedance.sdk.component.zb.ycx.zb zbVar : djVarZb.sya()) {
                    if (this.dj.equals(zbVar.ycx().sya())) {
                        zbVar.sya();
                    }
                }
                for (com.bytedance.sdk.component.zb.ycx.zb zbVar2 : djVarZb.dj()) {
                    if (this.dj.equals(zbVar2.ycx().sya())) {
                        zbVar2.sya();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void sya(String str) {
        this.fby = str;
    }

    public void ycx(com.bytedance.sdk.openadsdk.pmi.dj djVar) {
        this.jw = djVar;
    }

    public void ycx(List<String> list) {
        this.zb = list;
    }

    public void ycx(long j, TimeUnit timeUnit) {
        this.ea = timeUnit.toMillis(j);
    }

    public void ycx(String str) {
        this.ycx = str;
    }

    public void ycx(int i2) {
        this.lt = i2;
    }

    public void dj(String str) {
        this.dj = str;
    }

    public String dj() {
        return this.dj;
    }

    public void zb(String str, String str2) {
        this.ul.put(str, str2);
    }

    public void zb(String str) {
        this.lud = str;
    }

    public final void zb(final com.bytedance.sdk.component.ul.ycx.ycx ycxVar) {
        ul();
        ycx(new com.bytedance.sdk.component.ul.ycx.ycx() { // from class: com.bytedance.sdk.component.ul.zb.sya.1
            @Override // com.bytedance.sdk.component.ul.ycx.ycx
            public void ycx(sya syaVar, com.bytedance.sdk.component.ul.zb zbVar) {
                if (zbVar == null || !zbVar.lt()) {
                    sya.this.jw();
                } else {
                    sya.this.fby();
                }
                com.bytedance.sdk.component.ul.ycx.ycx ycxVar2 = ycxVar;
                if (ycxVar2 != null) {
                    ycxVar2.ycx(syaVar, zbVar);
                }
            }

            @Override // com.bytedance.sdk.component.ul.ycx.ycx
            public void ycx(sya syaVar, IOException iOException) {
                sya.this.jw();
                com.bytedance.sdk.component.ul.ycx.ycx ycxVar2 = ycxVar;
                if (ycxVar2 != null) {
                    ycxVar2.ycx(syaVar, iOException);
                }
            }
        });
    }

    public void zb(ok.ycx ycxVar) {
        if (ycxVar != null && this.ul.size() > 0) {
            for (Map.Entry<String, String> entry : this.ul.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    String value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    ycxVar.zb(key, value);
                }
            }
        }
    }
}
