package com.bytedance.sdk.openadsdk.jc;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.lud.dy;
import com.bytedance.sdk.component.lud.ea;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.oby;
import defpackage.do3;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb<T> implements dy<T> {
    private final tn dj;
    private final dy<T> sya;
    private final long ycx = SystemClock.elapsedRealtime();
    private final String zb;

    public zb(final tn tnVar, String str, dy<T> dyVar) {
        this.sya = dyVar;
        this.dj = tnVar;
        this.zb = str;
        com.bytedance.sdk.openadsdk.pmi.sya.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.jc.zb.1
            @Override // com.bytedance.sdk.openadsdk.pmi.dj
            public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("load_img");
                tn tnVar2 = tnVar;
                if (tnVar2 != null) {
                    ycxVarB.sya(tnVar2.xz("-1"));
                    ycxVarB.dj(oby.sya(tnVar.tz()));
                }
                return ycxVarB;
            }
        });
    }

    @Override // com.bytedance.sdk.component.lud.dy
    public void ycx(final int i2, final String str, @Nullable Throwable th) {
        zb<T> zbVar;
        dy<T> dyVar = this.sya;
        if (dyVar != null) {
            dyVar.ycx(i2, str, th);
        }
        tn tnVar = this.dj;
        if (tnVar != null) {
            if (TextUtils.isEmpty(oby.ycx(tnVar))) {
                zbVar = this;
            } else {
                final long jElapsedRealtime = SystemClock.elapsedRealtime() - this.ycx;
                zbVar = this;
                com.bytedance.sdk.openadsdk.dy.dj.ycx("load_image_error", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.jc.zb.4
                    @Override // com.bytedance.sdk.openadsdk.dy.zb
                    @Nullable
                    public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("duration", jElapsedRealtime);
                        jSONObject.put("url", zb.this.zb);
                        jSONObject.put("error_code", i2);
                        jSONObject.put("error_message", str);
                        jSONObject.put("image_mode", zb.this.dj.pk());
                        jSONObject.put("use_new_img", 1);
                        return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("load_image_error").ycx(zb.this.dj.tz()).zb(jSONObject.toString());
                    }
                });
            }
            com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.jc.zb.5
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("load_img");
                    if (zb.this.dj != null) {
                        ycxVarB.sya(zb.this.dj.xz("-1"));
                        ycxVarB.dj(oby.sya(zb.this.dj.tz()));
                    }
                    return ycxVarB;
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.lud.dy
    public void ycx(ea<T> eaVar) {
        dy<T> dyVar = this.sya;
        if (dyVar != null) {
            dyVar.ycx(eaVar);
        }
        if (this.dj != null) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime() - this.ycx;
            final int iUl = eaVar.ul() / 1024;
            final int i2 = eaVar.lt() ? 1 : 0;
            com.bytedance.sdk.openadsdk.dy.dj.ycx("load_image_success", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.jc.zb.2
                @Override // com.bytedance.sdk.openadsdk.dy.zb
                @Nullable
                public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", jElapsedRealtime);
                    jSONObject.put("url", zb.this.zb);
                    jSONObject.put("preload_size", iUl);
                    jSONObject.put("local_cache", i2);
                    jSONObject.put("image_mode", zb.this.dj.pk());
                    jSONObject.put("use_new_img", 1);
                    return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("load_image_success").ycx(zb.this.dj.tz()).zb(jSONObject.toString());
                }
            });
            com.bytedance.sdk.openadsdk.pmi.sya.zb(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.jc.zb.3
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("load_img");
                    if (zb.this.dj != null) {
                        ycxVarB.sya(zb.this.dj.xz("-1"));
                        ycxVarB.dj(oby.sya(zb.this.dj.tz()));
                    }
                    return ycxVarB;
                }
            });
        }
    }
}
