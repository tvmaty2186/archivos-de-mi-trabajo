package com.bytedance.sdk.openadsdk.component.fby;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.dj.jc;
import com.bytedance.sdk.openadsdk.dj.lud.zb.syc;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.yz0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya implements com.bytedance.sdk.openadsdk.core.sya.ycx.InterfaceC0116ycx {
    private zb dj;
    private boolean lud = false;
    private tn sya;
    private Context ycx;
    private FrameLayout zb;

    public sya(Context context) {
        this.ycx = context.getApplicationContext();
    }

    public boolean dj() {
        zb zbVar = this.dj;
        return (zbVar == null || zbVar.ea() == null || !this.dj.ea().zb()) ? false : true;
    }

    public void dy() {
        zb zbVar = this.dj;
        if (zbVar != null) {
            zbVar.oby();
        }
    }

    public void ea() {
        zb zbVar = this.dj;
        if (zbVar != null) {
            zbVar.sya();
        }
    }

    public void fby() {
        try {
            if (lud()) {
                this.dj.zb();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J/zoRP2A==", "b9oMhROTecKOfN5ZiR6NKVXvKpAR", "VOAdlBavbA==", 135);
            htf.sya("TTAppOpenVideoManager", "open_ad", yz0.i(th, new StringBuilder("AppOpenVideoManager onPause throw Exception :")));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.sya.ycx.InterfaceC0116ycx
    public long getVideoProgress() {
        return ry();
    }

    public void jc() {
        zb zbVar = this.dj;
        if (zbVar == null) {
            return;
        }
        zbVar.dj();
        this.dj = null;
    }

    public void jw() {
        try {
            if (lt()) {
                ea();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J/zoRP2A==", "b9oMhROTecKOfN5ZiR6NKVXvKpAR", "WOEjgQqyfMKmWNhQqQmwOl79PqMKuX4=", 148);
            htf.sya("TTAppOpenVideoManager", "onContinue throw Exception :" + th.getMessage());
        }
    }

    public boolean lt() {
        zb zbVar = this.dj;
        return (zbVar == null || zbVar.ea() == null || !this.dj.ea().ul()) ? false : true;
    }

    public boolean lud() {
        zb zbVar = this.dj;
        return (zbVar == null || zbVar.ea() == null || !this.dj.ea().lt()) ? false : true;
    }

    public void ok() {
        zb zbVar = this.dj;
        if (zbVar == null) {
            return;
        }
        this.ycx = null;
        zbVar.dj();
        this.dj = null;
    }

    public long ry() {
        zb zbVar = this.dj;
        if (zbVar != null) {
            return zbVar.lt();
        }
        return 0L;
    }

    public boolean sya() {
        return this.lud;
    }

    public long syc() {
        zb zbVar = this.dj;
        if (zbVar == null) {
            return 0L;
        }
        return this.dj.ul() + zbVar.jw();
    }

    public boolean ul() {
        zb zbVar = this.dj;
        return zbVar != null && zbVar.xkz();
    }

    public long xkz() {
        zb zbVar = this.dj;
        if (zbVar != null) {
            return zbVar.ul();
        }
        return 0L;
    }

    public boolean ycx(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.ycx ycxVar, tn tnVar) {
        ycx(frameLayout, tnVar);
        ycx(ycxVar);
        try {
            boolean zYcx = ycx();
            if (!zYcx) {
                tn tnVar2 = this.sya;
                jc.ycx(tnVar2, "show_ad_fail", tnVar2.lud(), "video_play_fail");
            }
            return zYcx;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J/zoRP2A==", "b9oMhROTecKOfN5ZiR6NKVXvKpAR", "WecjkTW1bcKPa9M=", 113);
            htf.sya("TTAppOpenVideoManager", "open_ad", yz0.i(th, new StringBuilder("ttAppOpenAd playVideo error: ")));
            return false;
        }
    }

    public zb zb() {
        return this.dj;
    }

    public boolean ycx() {
        com.bytedance.sdk.openadsdk.core.syc.ycx.zb zbVarLt = tn.lt(this.sya);
        zbVarLt.zb(this.sya.m336if());
        zbVarLt.zb(this.zb.getWidth());
        zbVarLt.sya(this.zb.getHeight());
        zbVarLt.sya(this.sya.pks());
        zbVarLt.ycx(0L);
        zbVarLt.ycx(true);
        return this.dj.ycx(zbVarLt);
    }

    public void ycx(boolean z) {
        this.lud = z;
    }

    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx ycxVar) {
        zb zbVar = this.dj;
        if (zbVar != null) {
            zbVar.ycx(ycxVar);
        }
    }

    public void ycx(FrameLayout frameLayout, tn tnVar) {
        this.zb = frameLayout;
        this.sya = tnVar;
        this.dj = new zb(this.ycx, frameLayout, tnVar);
    }

    public boolean ycx(float f) {
        try {
            zb zbVar = this.dj;
            if (zbVar != null) {
                return zbVar.ycx(f);
            }
            return false;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J/zoRP2A==", "b9oMhROTecKOfN5ZiR6NKVXvKpAR", "SOs5pQ+9cMWBSdxunBSlLA==", Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
            htf.sya("TTAppOpenVideoManager", "open_ad", yz0.i(th, new StringBuilder("setPlaybackSpeed error: ")));
            return false;
        }
    }

    public void ycx(int i2) {
        if (this.dj != null) {
            syc.ycx ycxVar = new syc.ycx();
            ycxVar.zb(ry());
            ycxVar.dj(syc());
            ycxVar.sya(xkz());
            ycxVar.sya(i2);
            ycxVar.dj(this.dj.fby());
            ycxVar.ycx(this.dj.wie());
            this.dj.ycx(ycxVar);
        }
    }
}
