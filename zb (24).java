package com.bytedance.sdk.openadsdk.htf;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.lud.dy;
import com.bytedance.sdk.component.utils.pmi;
import com.bytedance.sdk.component.zb.ycx.fby;
import com.bytedance.sdk.component.zb.ycx.ok;
import com.bytedance.sdk.component.zb.ycx.xkz;
import com.bytedance.sdk.component.zb.ycx.ycx.ycx.jc;
import com.bytedance.sdk.component.zb.ycx.ycx.ycx.lud;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.oty;
import com.bytedance.sdk.openadsdk.core.settings.ea;
import com.bytedance.sdk.openadsdk.htf.ycx.sya;
import com.bytedance.sdk.openadsdk.pmi.dj;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.newleaf.app.android.victor.config.ExtrasKt;
import com.pgl.ssdk.ces.out.PglSSConfig;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile zb ycx;
    private final Map<String, JSONObject> dj = new HashMap();
    private sya sya;
    private final com.bytedance.sdk.component.ul.ycx zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class ycx implements fby {
        public ycx() {
        }

        @Override // com.bytedance.sdk.component.zb.ycx.fby
        public xkz ycx(fby.ycx ycxVar) throws IOException {
            JSONObject jSONObjectYcx;
            ok okVarYcx = ycxVar.ycx();
            if (okVarYcx.dj() != null && !okVarYcx.dj().dj().isEmpty()) {
                List<String> listDj = okVarYcx.dj().dj();
                StringBuilder sb = new StringBuilder();
                for (String str : listDj) {
                    sb.append("/");
                    sb.append(str);
                }
                String string = sb.toString();
                if (!TextUtils.isEmpty(string)) {
                    if (string.equals("/monitor/collect/c/session")) {
                        return ycxVar.ycx(okVarYcx);
                    }
                    if (string.equals("/api/ad/union/sdk/register_status/") || string.equals("/api/ad/union/sdk/compliance_status/")) {
                        return ycxVar.ycx(okVarYcx);
                    }
                }
            }
            ok.ycx ycxVarEa = okVarYcx.ea();
            String strZb = com.bytedance.sdk.openadsdk.uh.dj.ycx.zb("ttopenadsdk", PglSSConfig.CUSTOMINFO_KEY_IPV6, "");
            if (!TextUtils.isEmpty(strZb) && (jSONObjectYcx = zb.this.ycx(strZb)) != null) {
                ycxVarEa.zb("transfer-param", jSONObjectYcx.optString("message"));
                if (jSONObjectYcx.optInt("cypher") == 4) {
                    ycxVarEa.zb("cypher", "4");
                } else {
                    ycxVarEa.zb("cypher", ExtrasKt.KISS_TYPE_COMIC_STR);
                }
            }
            try {
                ycxVarEa.zb("x-pangle-target-idc", ea.zb().pg());
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4IUtA==", "b9oDkBefZc6FRMMZpBShLF78BJsXuXvEhVrDUp4=", "UuA5kBG/bNeU", 277);
            }
            return ycxVar.ycx(ycxVarEa.zb());
        }
    }

    private zb() {
        int iYcx = ycx();
        com.bytedance.sdk.component.ul.ycx.C0075ycx c0075ycx = new com.bytedance.sdk.component.ul.ycx.C0075ycx();
        long j = iYcx;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        com.bytedance.sdk.component.ul.ycx.C0075ycx c0075ycxYcx = c0075ycx.ycx(j, timeUnit).zb(j, timeUnit).sya(j, timeUnit).ycx(new ycx());
        if (com.bytedance.sdk.openadsdk.utils.zb.ycx()) {
            c0075ycxYcx.ycx(new com.bytedance.sdk.component.ul.ycx.zb() { // from class: com.bytedance.sdk.openadsdk.htf.zb.1
                @Override // com.bytedance.sdk.component.ul.ycx.zb
                public void sya(dj djVar) {
                    djVar.ycx().sya();
                    djVar.hashCode();
                    com.bytedance.sdk.openadsdk.pmi.sya.sya(djVar);
                }

                @Override // com.bytedance.sdk.component.ul.ycx.zb
                public void ycx(dj djVar) {
                    djVar.ycx().sya();
                    djVar.hashCode();
                    com.bytedance.sdk.openadsdk.pmi.sya.ycx(djVar);
                }

                @Override // com.bytedance.sdk.component.ul.ycx.zb
                public void zb(dj djVar) {
                    djVar.ycx().sya();
                    djVar.hashCode();
                    com.bytedance.sdk.openadsdk.pmi.sya.zb(djVar);
                }
            });
        }
        com.bytedance.sdk.component.ul.ycx ycxVarYcx = c0075ycxYcx.ycx(true).ycx();
        this.zb = ycxVarYcx;
        com.bytedance.sdk.component.zb.ycx.ycx.ycx.ycx.ycx(new jc() { // from class: com.bytedance.sdk.openadsdk.htf.zb.2
            @Override // com.bytedance.sdk.component.zb.ycx.ycx.ycx.jc
            public ExecutorService ycx() {
                if (ea.zb().ufy()) {
                    return yzp.ry();
                }
                return null;
            }

            @Override // com.bytedance.sdk.component.zb.ycx.ycx.ycx.jc
            public boolean zb() {
                return ea.zb().ufy();
            }
        });
        com.bytedance.sdk.component.ul.ycx.ycx(new lud() { // from class: com.bytedance.sdk.openadsdk.htf.zb.3
            @Override // com.bytedance.sdk.component.zb.ycx.ycx.ycx.lud
            public boolean ycx() {
                return com.bytedance.sdk.openadsdk.dv.lud.ycx("net_http_protocol", 0) == 1;
            }
        });
        com.bytedance.sdk.component.ul.ycx.ycx(new com.bytedance.sdk.component.ul.ycx.sya() { // from class: com.bytedance.sdk.openadsdk.htf.zb.4
            @Override // com.bytedance.sdk.component.ul.ycx.sya
            public void ycx(final String str, final String str2, final String str3, final int i2, final String str4, final boolean z, final int i3, final int i4) {
                try {
                    if (TextUtils.isEmpty(str3) || !str3.contains("/api/ad/union/sdk/stats/batch/")) {
                        com.bytedance.sdk.openadsdk.dy.dj.ycx("net_call_fail", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.htf.zb.4.1
                            @Override // com.bytedance.sdk.openadsdk.dy.zb
                            @Nullable
                            public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                                String host;
                                String path;
                                String host2;
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("fail_url", str3);
                                String path2 = "";
                                try {
                                    Uri uri = Uri.parse(str3);
                                    host = uri.getHost();
                                    try {
                                        path = uri.getPath();
                                    } catch (Throwable th) {
                                        th = th;
                                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4IUtA==", "b9oDkBefZc6FRMMZ2FXx", "XOs5uQy7WtOBXsQ=", 185);
                                        path = "";
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    host = "";
                                }
                                if (!TextUtils.isEmpty(host)) {
                                    jSONObject.put("error_domain", host);
                                }
                                if (!TextUtils.isEmpty(path)) {
                                    jSONObject.put("error_path", path);
                                }
                                jSONObject.put("error_code", i2);
                                jSONObject.put("trace_id", str);
                                jSONObject.put("error_msg", str4);
                                jSONObject.put("is_retry_enabled", z);
                                if (z) {
                                    jSONObject.put("primary_url", str2);
                                    if (!TextUtils.isEmpty(str2)) {
                                        try {
                                            Uri uri2 = Uri.parse(str2);
                                            host2 = uri2.getHost();
                                            try {
                                                path2 = uri2.getPath();
                                            } catch (Throwable th3) {
                                                th = th3;
                                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4IUtA==", "b9oDkBefZc6FRMMZ2FXx", "XOs5uQy7WtOBXsQ=", 208);
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            host2 = "";
                                        }
                                        if (!TextUtils.isEmpty(host2)) {
                                            jSONObject.put("primary_domain", host2);
                                        }
                                        if (!TextUtils.isEmpty(path2)) {
                                            jSONObject.put("primary_path", path2);
                                        }
                                    }
                                    jSONObject.put("attempt_index", i3);
                                    jSONObject.put("total_attempts", i4);
                                }
                                return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("net_call_fail").zb(jSONObject.toString());
                            }
                        });
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4IUtA==", "b9oDkBefZc6FRMMZ2A==", "Ses9mhGoT8aJRsJPiQ==", 224);
                }
            }

            @Override // com.bytedance.sdk.component.ul.ycx.sya
            public boolean zb() {
                return pmi.fby(com.bytedance.sdk.openadsdk.core.pmi.ycx());
            }

            @Override // com.bytedance.sdk.component.ul.ycx.sya
            public boolean ycx() {
                return com.bytedance.sdk.openadsdk.utils.zb.zb();
            }
        });
        com.bytedance.sdk.component.ul.sya.sya.ycx().ycx(com.bytedance.sdk.openadsdk.utils.zb.fby());
        com.bytedance.sdk.component.zb.ycx.dj djVarZb = ycxVarYcx.fby().zb();
        if (djVarZb != null) {
            djVarZb.ycx(32);
        }
    }

    private void lud() {
        if (this.sya == null) {
            this.sya = new sya();
        }
    }

    public static zb zb() {
        if (ycx == null) {
            synchronized (zb.class) {
                try {
                    if (ycx == null) {
                        ycx = new zb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ycx;
    }

    public sya dj() {
        lud();
        return this.sya;
    }

    public com.bytedance.sdk.component.ul.ycx sya() {
        return this.zb;
    }

    public void ycx(int i2, final ImageView imageView, final tn tnVar) {
        if (tnVar == null || !TextUtils.isEmpty(tnVar.wwx())) {
            com.bytedance.sdk.openadsdk.jc.dj.ycx(tnVar.wwx()).ycx(i2).zb(i2).lud(dc.lt(com.bytedance.sdk.openadsdk.core.pmi.ycx())).dj(dc.dj(com.bytedance.sdk.openadsdk.core.pmi.ycx())).sya(1).ycx(com.bytedance.sdk.openadsdk.jc.sya.ycx(tnVar, tnVar.wwx(), imageView));
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.htf.zb.5
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (imageView.getDrawable() != null) {
                            Intent intent = new Intent();
                            String strTn = tnVar.tn();
                            intent.setAction("android.intent.action.VIEW");
                            intent.setData(Uri.parse(strTn));
                            try {
                                com.bytedance.sdk.component.utils.zb.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx(), intent, null);
                            } catch (Exception e) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4IUtA==", "b9oDkBefZc6FRMMZ2Q==", "VOAOmQq/Yg==", 341);
                            }
                        }
                    }
                });
            }
        }
    }

    public int ycx() {
        try {
            return com.bytedance.sdk.openadsdk.dv.lud.ycx("net_time_out", 10000);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4IUtA==", "b9oDkBefZc6FRMM=", "XOs5uwaofsiSQeNUgRSPPU8=", 85);
            return 10000;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject ycx(String str) {
        JSONObject jSONObject = this.dj.get(str);
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("ipv6", str);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4IUtA==", "b9oDkBefZc6FRMM=", "XOs5sA2/e96QXv5Nmkc=", 293);
        }
        JSONObject jSONObjectEncryptType4 = PangleEncryptManager.encryptType4(jSONObject2, new oty(PangleEncryptConstant.CryptDataScene.UNKNOWN));
        this.dj.put(str, jSONObjectEncryptType4);
        return jSONObjectEncryptType4;
    }

    public void ycx(String str, int i2, int i3, ImageView imageView, tn tnVar) {
        com.bytedance.sdk.openadsdk.jc.dj.ycx(str).ycx(i2).zb(i3).lud(dc.lt(com.bytedance.sdk.openadsdk.core.pmi.ycx())).dj(dc.dj(com.bytedance.sdk.openadsdk.core.pmi.ycx())).sya(1).ycx(com.bytedance.sdk.openadsdk.jc.sya.ycx(tnVar, str, imageView));
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.model.pmi pmiVar, ImageView imageView, tn tnVar) {
        if (pmiVar == null || TextUtils.isEmpty(pmiVar.ycx()) || imageView == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.jc.dj.ycx(pmiVar).sya(1).ycx(com.bytedance.sdk.openadsdk.jc.sya.ycx(tnVar, pmiVar.ycx(), imageView));
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.model.pmi pmiVar, ImageView imageView, tn tnVar, dy dyVar) {
        if (pmiVar == null || TextUtils.isEmpty(pmiVar.ycx()) || imageView == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.jc.dj.ycx(pmiVar).sya(1).ycx(com.bytedance.sdk.openadsdk.jc.sya.ycx(tnVar, pmiVar.ycx(), imageView, dyVar));
    }

    public void ycx(String str, View view) {
        if (view == null || TextUtils.isEmpty(str)) {
            return;
        }
        final WeakReference weakReference = new WeakReference(view);
        com.bytedance.sdk.openadsdk.jc.dj.ycx(str).sya(2).ycx(new com.bytedance.sdk.component.lud.fby() { // from class: com.bytedance.sdk.openadsdk.htf.zb.7
            @Override // com.bytedance.sdk.component.lud.fby
            public Bitmap ycx(Bitmap bitmap) {
                View view2 = (View) weakReference.get();
                if (view2 == null) {
                    return null;
                }
                return com.bytedance.sdk.component.adexpress.dj.ycx.ycx(view2.getContext(), bitmap, 10);
            }
        }).ycx(new dy() { // from class: com.bytedance.sdk.openadsdk.htf.zb.6
            @Override // com.bytedance.sdk.component.lud.dy
            public void ycx(com.bytedance.sdk.component.lud.ea eaVar) {
                final View view2;
                if (eaVar == null) {
                    return;
                }
                final Object objZb = eaVar.zb();
                if (!(objZb instanceof Bitmap) || (view2 = (View) weakReference.get()) == null) {
                    return;
                }
                if (!yzp.lt()) {
                    view2.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.htf.zb.6.1
                        @Override // java.lang.Runnable
                        public void run() {
                            View view3 = view2;
                            if (view3 instanceof ImageView) {
                                ((ImageView) view3).setImageDrawable(new BitmapDrawable(view2.getResources(), (Bitmap) objZb));
                            } else {
                                view3.setBackground(new BitmapDrawable(view2.getResources(), (Bitmap) objZb));
                            }
                        }
                    });
                } else if (view2 instanceof ImageView) {
                    ((ImageView) view2).setImageDrawable(new BitmapDrawable(view2.getResources(), (Bitmap) objZb));
                } else {
                    view2.setBackground(new BitmapDrawable(view2.getResources(), (Bitmap) objZb));
                }
            }

            @Override // com.bytedance.sdk.component.lud.dy
            public void ycx(int i2, String str2, Throwable th) {
            }
        });
    }
}
