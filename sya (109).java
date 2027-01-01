package com.bytedance.sdk.component.lt.ycx.lt;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.lt.ycx.ul;
import com.tiktok.util.UrlConst;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya implements zb {
    private final Context ycx;
    private final lud zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @SuppressLint({"StaticFieldLeak"})
    public class ycx extends com.bytedance.sdk.component.lt.ycx.lud.lud {
        private final Map<String, String> dj;
        private final String sya;
        private final dj zb;

        private ycx(dj djVar, String str, Map<String, String> map) {
            super("AdsStats");
            this.zb = djVar;
            this.sya = str;
            this.dj = map;
        }

        private String sya(String str) {
            if (!TextUtils.isEmpty(str)) {
                if (str.contains("{TS}") || str.contains("__TS__")) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    str = str.replace("{TS}", String.valueOf(jCurrentTimeMillis)).replace("__TS__", String.valueOf(jCurrentTimeMillis));
                }
                if ((str.contains("{UID}") || str.contains("__UID__")) && !TextUtils.isEmpty(this.sya)) {
                    return str.replace("{UID}", this.sya).replace("__UID__", this.sya);
                }
            }
            return str;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.component.lt.ycx.lud.dj djVarYcx;
            com.bytedance.sdk.component.lt.ycx.lud ludVarSyc = ul.lt().syc();
            if (ludVarSyc == null || ul.lt().lud() == null || !ludVarSyc.sya() || !ycx(this.zb.zb())) {
                return;
            }
            if (this.zb.dj() >= ludVarSyc.sya(this.zb.lt())) {
                sya.this.zb.sya(this.zb);
                return;
            }
            try {
                if (this.zb.ea()) {
                    sya.this.zb.ycx(this.zb);
                }
                if (ludVarSyc.ycx(sya.this.ycx())) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strZb = this.zb.zb();
                    if (ludVarSyc.lt() == 0) {
                        strZb = sya(this.zb.zb());
                        if (this.zb.sya()) {
                            strZb = zb(strZb);
                        }
                    }
                    com.bytedance.sdk.component.lt.ycx.lud.sya syaVarJc = ludVarSyc.jc();
                    if (syaVarJc == null) {
                        return;
                    }
                    syaVarJc.ycx("User-Agent", ludVarSyc.jw());
                    syaVarJc.ycx("csj_client_source_from", "1");
                    if (this.dj != null) {
                        JSONObject jSONObject = new JSONObject();
                        for (Map.Entry<String, String> entry : this.dj.entrySet()) {
                            jSONObject.put(entry.getKey(), entry.getValue());
                        }
                        syaVarJc.ycx("csj_extra_info", jSONObject.toString());
                    }
                    syaVarJc.ycx(strZb);
                    try {
                        djVarYcx = syaVarJc.ycx();
                        try {
                            djVarYcx.ycx();
                        } catch (Throwable unused) {
                        }
                    } catch (Throwable unused2) {
                        djVarYcx = null;
                    }
                    dj djVar = this.zb;
                    djVar.ycx(djVar.dj() + 1);
                    if (djVarYcx != null && djVarYcx.ycx()) {
                        sya.this.zb.sya(this.zb);
                        this.zb.zb();
                        ludVarSyc.ycx(true, 200, System.currentTimeMillis() - jCurrentTimeMillis, this.zb);
                        return;
                    }
                    if (djVarYcx != null) {
                        this.zb.zb(djVarYcx.zb());
                        this.zb.sya(djVarYcx.sya());
                    }
                    if (djVarYcx == null || djVarYcx.zb() != 8848) {
                        this.zb.zb();
                        int iDj = this.zb.dj();
                        int iSya = ludVarSyc.sya(this.zb.lt());
                        sya syaVar = sya.this;
                        if (iDj >= iSya) {
                            syaVar.zb.sya(this.zb);
                            this.zb.zb();
                        } else {
                            syaVar.zb.zb(this.zb);
                        }
                    } else {
                        djVarYcx.sya();
                        sya.this.zb.sya(this.zb);
                    }
                    ludVarSyc.ycx(false, this.zb.fby(), System.currentTimeMillis() - jCurrentTimeMillis, this.zb);
                }
            } catch (Throwable unused3) {
            }
        }

        public boolean ycx(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return str.startsWith("http://") || str.startsWith(UrlConst.HTTPS);
        }

        public String zb(String str) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    str = str.replace("[ss_random]", String.valueOf(sya.sya().nextLong()));
                    return str.replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
                } catch (Exception unused) {
                }
            }
            return str;
        }
    }

    public sya(Context context, lud ludVar) {
        this.ycx = context;
        this.zb = ludVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Random sya() {
        if (Build.VERSION.SDK_INT < 26) {
            return new SecureRandom();
        }
        try {
            return SecureRandom.getInstanceStrong();
        } catch (Throwable unused) {
            return new SecureRandom();
        }
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lt.zb
    public void ycx(String str, List<String> list, boolean z, Map<String, String> map, int i2, String str2) {
        com.bytedance.sdk.component.lt.ycx.lud ludVarSyc = ul.lt().syc();
        if (ludVarSyc == null || ul.lt().lud() == null || ludVarSyc.dj() == null || !ludVarSyc.sya() || list == null || list.size() == 0) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            ludVarSyc.dj().execute(new ycx(new dj(UUID.randomUUID().toString() + "_" + System.currentTimeMillis(), it.next(), z, i2, str2), str, map));
        }
    }

    public Context ycx() {
        Context context = this.ycx;
        return context == null ? ul.lt().lud() : context;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lt.zb
    public Runnable ycx(final dj djVar, final String str, final Map<String, String> map) {
        if (djVar == null || TextUtils.isEmpty(djVar.ycx())) {
            return null;
        }
        return new Runnable() { // from class: com.bytedance.sdk.component.lt.ycx.lt.sya.1
            @Override // java.lang.Runnable
            public void run() {
                if (sya.this.zb.ycx(djVar.ycx()) != null) {
                    new ycx(djVar, str, map).run();
                }
            }
        };
    }

    @Override // com.bytedance.sdk.component.lt.ycx.lt.zb
    public void ycx(final String str, final boolean z) {
        com.bytedance.sdk.component.lt.ycx.lud ludVarSyc = ul.lt().syc();
        if (ludVarSyc == null || ul.lt().lud() == null || !ludVarSyc.sya()) {
            return;
        }
        com.bytedance.sdk.component.lt.ycx.lud.lud ludVar = new com.bytedance.sdk.component.lt.ycx.lud.lud("trackFailedUrls") { // from class: com.bytedance.sdk.component.lt.ycx.lt.sya.2
            @Override // java.lang.Runnable
            public void run() {
                sya.this.ycx(sya.this.zb.ycx(), str, z);
            }
        };
        ludVar.ycx(1);
        if (ludVarSyc.dj() != null) {
            ludVarSyc.dj().execute(ludVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(List<dj> list, String str, boolean z) {
        sya syaVar;
        String str2;
        if (list == null || list.size() == 0) {
            return;
        }
        com.bytedance.sdk.component.lt.ycx.lud ludVarSyc = ul.lt().syc();
        for (dj djVar : list) {
            if (ludVarSyc == null || ludVarSyc.dj() == null) {
                syaVar = this;
                str2 = str;
            } else {
                djVar.ycx(z);
                syaVar = this;
                str2 = str;
                ludVarSyc.dj().execute(new ycx(djVar, str2, null));
            }
            this = syaVar;
            str = str2;
        }
    }
}
