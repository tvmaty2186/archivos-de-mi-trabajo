package com.bytedance.sdk.openadsdk.core.ry.lt;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.core.dy;
import com.bytedance.adsdk.ugeno.core.ea;
import com.bytedance.adsdk.ugeno.core.ok;
import com.bytedance.adsdk.ugeno.core.syc;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.model.xz;
import com.explorestack.protobuf.openrtb.LossReason;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ul extends dj {
    private float aeu;
    private float av;
    private com.bytedance.sdk.openadsdk.core.widget.lt bhi;
    private com.bytedance.adsdk.ugeno.zb.sya hf;
    private com.bytedance.adsdk.ugeno.zb.sya oty;
    private boolean rmf;
    private float rmy;
    private com.bytedance.adsdk.ugeno.zb.sya tru;
    private boolean xz;

    public ul(Context context, tn tnVar, boolean z, ycx ycxVar, ViewGroup viewGroup) {
        super(context, tnVar, z, ycxVar, viewGroup);
        this.rmf = false;
        this.xz = true;
        if (TextUtils.equals(this.wwx, "fullscreen_interstitial_ad")) {
            this.av = this.lud.jvd();
        } else if (TextUtils.equals(this.wwx, "rewarded_video")) {
            this.av = this.lud.jxj();
        }
    }

    private boolean dy() {
        tn tnVar = this.lud;
        return tnVar != null && tnVar.qt() == 1;
    }

    private void ok() {
        com.bytedance.adsdk.ugeno.zb.sya syaVar = this.oty;
        if (syaVar != null) {
            syaVar.sya(8);
        }
        com.bytedance.adsdk.ugeno.zb.sya syaVar2 = this.hf;
        if (syaVar2 != null) {
            syaVar2.sya(8);
        }
    }

    private void ry() {
        ea eaVar = new ea();
        HashMap map = new HashMap();
        map.put("image_info", this.lt.ea());
        map.put("cache_dir", this.lt.xkz());
        eaVar.ycx(map);
        eaVar.ycx(this.zb);
        eaVar.ycx(this.dj);
        eaVar.zb(this.dv);
        this.ycx.ycx("ad", eaVar);
    }

    private void sya(CharSequence charSequence, boolean z, int i2, boolean z2) {
        com.bytedance.adsdk.ugeno.zb.sya syaVar = this.hf;
        if (syaVar != null && (syaVar instanceof com.bytedance.sdk.openadsdk.core.ry.zb.lt)) {
            int i3 = 0;
            if (!z && !z2) {
                i3 = 8;
            }
            syaVar.sya(i3);
        }
    }

    private void syc() {
        com.bytedance.adsdk.ugeno.zb.sya<View> syaVar = this.sya;
        if (syaVar == null) {
            return;
        }
        com.bytedance.adsdk.ugeno.zb.sya<T> syaVarLt = syaVar.lt("RVCountdown");
        this.oty = syaVarLt;
        if (syaVarLt == 0) {
            this.oty = this.sya.lt("FVCountdown");
        }
        if (this.oty == null) {
            this.oty = this.sya.lt("AOCountdown");
        }
        com.bytedance.adsdk.ugeno.zb.sya<T> syaVarLt2 = this.sya.lt("RVSkipView");
        this.hf = syaVarLt2;
        if (syaVarLt2 == 0) {
            this.hf = this.sya.lt("FVSkipView");
        }
        if (this.hf == null) {
            this.hf = this.sya.lt("AOSkipView");
        }
    }

    private int xkz() {
        ry();
        try {
            this.ycx.ycx(this.dv, this.sya);
            if (this.sya != null) {
                syc();
                ok();
            }
            if (this instanceof com.bytedance.sdk.openadsdk.core.ry.lt.ycx.lt) {
                return 0;
            }
            this.lt.rmy().zb();
            this.lt.rmy().sya();
            return 0;
        } catch (NoClassDefFoundError e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJs35BY0k6f", "bskomzXvW8KOTtJP", "Tv4plBe5WtOZRtJqhQWoDFr6LA==", 420);
            return 140;
        } catch (UnsatisfiedLinkError e2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJs35BY0k6f", "bskomzXvW8KOTtJP", "Tv4plBe5WtOZRtJqhQWoDFr6LA==", TTAdConstant.TARGET_URL_NOT_CONTAINS_TTCLID_CODE);
            return 139;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJs35BY0k6f", "bskomzXvW8KOTtJP", "Tv4plBe5WtOZRtJqhQWoDFr6LA==", 422);
            return 141;
        }
    }

    private void zb(CharSequence charSequence, boolean z, int i2, boolean z2) {
        com.bytedance.adsdk.ugeno.zb.sya syaVar = this.tru;
        if (syaVar != null && (syaVar instanceof com.bytedance.sdk.openadsdk.core.ry.zb.lud.sya)) {
            try {
                int i3 = Integer.parseInt((String) charSequence);
                if (this.xz) {
                    this.aeu = i2;
                    this.xz = false;
                }
                float f = (float) (((0.5d / ((double) this.aeu)) * 100.0d) + ((double) this.rmy));
                this.rmy = f;
                this.ycx.ycx(this.sya, "ProgressBar://progress", Float.valueOf(f), Float.valueOf(this.av));
                if (!z2 && i3 > 0 && !z) {
                    ((com.bytedance.sdk.openadsdk.core.ry.zb.lud.sya) this.tru).ul(500);
                    ((com.bytedance.sdk.openadsdk.core.ry.zb.lud.sya) this.tru).ycx((int) this.rmy);
                    return;
                }
                ((com.bytedance.sdk.openadsdk.core.ry.zb.lud.sya) this.tru).sya(8);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJs35BY0k6f", "bskomzXvW8KOTtJP", "Tv4plBe5WdWPTcVYnwKCKUk=", 349);
                htf.sya("UGenRender", th.getMessage());
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.lt.dj
    public int dj() {
        if (!this.lt.kgy()) {
            return jw();
        }
        htf.ycx("UGenRender", "renderWidget: only update data");
        return xkz();
    }

    public void ea() {
        ok okVar = this.ycx;
        if (okVar != null) {
            okVar.ycx(this.sya, "show", new Object[0]);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.lt.dj
    public com.bytedance.adsdk.ugeno.zb.sya fby() {
        com.bytedance.adsdk.ugeno.zb.sya<View> syaVar = this.sya;
        if (syaVar == null) {
            return null;
        }
        return syaVar.lt("VideoV3");
    }

    public void jc() {
        ok okVar = this.ycx;
        if (okVar != null) {
            okVar.ycx(this.sya, "videoFail", new Object[0]);
        }
    }

    public int jw() {
        ry();
        this.ycx.ycx((syc) this);
        this.ycx.ycx((dy) this);
        if (dy()) {
            this.ycx.ycx(new sya());
        }
        xz xzVarNc = this.lud.nc();
        if (xzVarNc == null) {
            try {
                if (com.bytedance.sdk.openadsdk.core.ry.lt.ycx.lt.ycx(this.wwx)) {
                    this.sya = this.ycx.ycx(this.dj, this.dv, ycx(xzVarNc));
                } else {
                    this.sya = this.ycx.ycx(this.dj, this.dv, (JSONObject) null);
                }
            } catch (NoClassDefFoundError e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJs35BY0k6f", "bskomzXvW8KOTtJP", "SesjkQauXs6ETdJJpR+0LUngLJk=", 209);
                return 140;
            } catch (UnsatisfiedLinkError e2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJs35BY0k6f", "bskomzXvW8KOTtJP", "SesjkQauXs6ETdJJpR+0LUngLJk=", 207);
                return 139;
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJs35BY0k6f", "bskomzXvW8KOTtJP", "SesjkQauXs6ETdJJpR+0LUngLJk=", LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE);
                return 141;
            }
        } else {
            this.sya = this.ycx.ycx(this.dj, this.dv, ycx(xzVarNc));
        }
        if (this.sya != null) {
            syc();
            this.tru = this.sya.lt("ProgressBar");
            ok();
        }
        if (this instanceof com.bytedance.sdk.openadsdk.core.ry.lt.ycx.lt) {
            return 0;
        }
        this.lt.rmy().zb();
        this.lt.rmy().sya();
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.lt.dj, com.bytedance.sdk.component.adexpress.dynamic.dj
    public void setTime(CharSequence charSequence, int i2, int i3, boolean z) {
        if (this.sya == null) {
            return;
        }
        boolean z2 = i2 == 1;
        if (this.ycx != null) {
            boolean zZb = com.bytedance.sdk.component.adexpress.dj.lt.zb(this.lt.dj());
            ok okVar = this.ycx;
            if (zZb) {
                okVar.ycx(this.sya, "countdown", Integer.valueOf(i3));
            } else {
                okVar.ycx(this.sya, "countdown", charSequence);
            }
        }
        zb(charSequence, z2, i3, z);
        ycx(charSequence, z2, i3, z);
        sya(charSequence, z2, i3, z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.lt.dj
    public com.bytedance.adsdk.ugeno.zb.sya ul() {
        com.bytedance.adsdk.ugeno.zb.sya<View> syaVar = this.sya;
        if (syaVar == null) {
            return null;
        }
        return syaVar.lt("Playable");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:86:0x0157  */
    @Override // com.bytedance.sdk.openadsdk.core.ry.lt.dj, com.bytedance.adsdk.ugeno.core.syc
    public void ycx(com.bytedance.adsdk.ugeno.zb.sya syaVar, String str, com.bytedance.adsdk.ugeno.lud.lt.ycx ycxVar) {
        String strKgy;
        if (this.fby == null || ycxVar == null) {
            return;
        }
        String strZb = ycxVar.zb();
        strZb.getClass();
        int i2 = 7;
        int i3 = 6;
        int i4 = -1;
        switch (strZb) {
            case "sendLogExtra":
                new fby().ycx("sendLogExtra", this.lud, this.wwx, ycxVar.sya());
                break;
            case "sendAdExtra":
                new fby().ycx("sendAdExtra", this.lud, this.wwx, ycxVar.sya());
                break;
            case "openPrivacy":
                strKgy = syaVar.kgy();
                if (!TextUtils.isEmpty(strKgy) && "VideoV3".equals(strKgy)) {
                    strKgy = "Video";
                }
                this.fby.ycx(syaVar.ea(), i2, new com.bytedance.sdk.openadsdk.core.model.dy.ycx().dj(this.xkz).sya(this.syc).zb(this.dy).ycx(this.wie).zb(this.pmi).ycx(this.uh).sya(i4).ycx(this.tn).ycx(true).ycx(strKgy).zb(false).ycx());
                break;
            case "resumeVideo":
                i2 = 15;
                strKgy = syaVar.kgy();
                if (!TextUtils.isEmpty(strKgy)) {
                    strKgy = "Video";
                }
                this.fby.ycx(syaVar.ea(), i2, new com.bytedance.sdk.openadsdk.core.model.dy.ycx().dj(this.xkz).sya(this.syc).zb(this.dy).ycx(this.wie).zb(this.pmi).ycx(this.uh).sya(i4).ycx(this.tn).ycx(true).ycx(strKgy).zb(false).ycx());
                break;
            case "pauseVideo":
                i2 = 14;
                strKgy = syaVar.kgy();
                if (!TextUtils.isEmpty(strKgy)) {
                    strKgy = "Video";
                }
                this.fby.ycx(syaVar.ea(), i2, new com.bytedance.sdk.openadsdk.core.model.dy.ycx().dj(this.xkz).sya(this.syc).zb(this.dy).ycx(this.wie).zb(this.pmi).ycx(this.uh).sya(i4).ycx(this.tn).ycx(true).ycx(strKgy).zb(false).ycx());
                break;
            case "skip":
                i2 = i3;
                strKgy = syaVar.kgy();
                if (!TextUtils.isEmpty(strKgy)) {
                    strKgy = "Video";
                }
                this.fby.ycx(syaVar.ea(), i2, new com.bytedance.sdk.openadsdk.core.model.dy.ycx().dj(this.xkz).sya(this.syc).zb(this.dy).ycx(this.wie).zb(this.pmi).ycx(this.uh).sya(i4).ycx(this.tn).ycx(true).ycx(strKgy).zb(false).ycx());
                break;
            case "openPlayable":
                com.bytedance.sdk.openadsdk.core.jc.dy dyVar = this.jw;
                if (dyVar != null) {
                    dyVar.zb((JSONObject) null);
                    break;
                }
                break;
            case "videoControl":
                i2 = 4;
                strKgy = syaVar.kgy();
                if (!TextUtils.isEmpty(strKgy)) {
                    strKgy = "Video";
                }
                this.fby.ycx(syaVar.ea(), i2, new com.bytedance.sdk.openadsdk.core.model.dy.ycx().dj(this.xkz).sya(this.syc).zb(this.dy).ycx(this.wie).zb(this.pmi).ycx(this.uh).sya(i4).ycx(this.tn).ycx(true).ycx(strKgy).zb(false).ycx());
                break;
            case "convert":
                i2 = 2;
                strKgy = syaVar.kgy();
                if (!TextUtils.isEmpty(strKgy)) {
                    strKgy = "Video";
                }
                this.fby.ycx(syaVar.ea(), i2, new com.bytedance.sdk.openadsdk.core.model.dy.ycx().dj(this.xkz).sya(this.syc).zb(this.dy).ycx(this.wie).zb(this.pmi).ycx(this.uh).sya(i4).ycx(this.tn).ycx(true).ycx(strKgy).zb(false).ycx());
                break;
            case "muteVideo":
                i2 = 5;
                strKgy = syaVar.kgy();
                if (!TextUtils.isEmpty(strKgy)) {
                    strKgy = "Video";
                }
                this.fby.ycx(syaVar.ea(), i2, new com.bytedance.sdk.openadsdk.core.model.dy.ycx().dj(this.xkz).sya(this.syc).zb(this.dy).ycx(this.wie).zb(this.pmi).ycx(this.uh).sya(i4).ycx(this.tn).ycx(true).ycx(strKgy).zb(false).ycx());
                break;
            case "openLinks":
                new lt().ycx(ycx(syaVar.ea()), this.zb instanceof Activity, this.lud, this.wwx, ycxVar.sya(), this.bhi);
                break;
            case "speedVideoOrTimer":
                htf.zb("UGenRender", "onUGenEvent: " + ycxVar.sya());
                i3 = 13;
                if (ycxVar.sya() != null && !ycxVar.sya().isEmpty()) {
                    try {
                        i4 = Integer.parseInt(String.valueOf(ycxVar.sya().get("switch")));
                        break;
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJs35BY0k6f", "bskomzXvW8KOTtJP", "VOAYsgayTNGFRMM=", 128);
                        htf.sya("UGenRender", th);
                    }
                }
                i2 = i3;
                strKgy = syaVar.kgy();
                if (!TextUtils.isEmpty(strKgy)) {
                    strKgy = "Video";
                }
                this.fby.ycx(syaVar.ea(), i2, new com.bytedance.sdk.openadsdk.core.model.dy.ycx().dj(this.xkz).sya(this.syc).zb(this.dy).ycx(this.wie).zb(this.pmi).ycx(this.uh).sya(i4).ycx(this.tn).ycx(true).ycx(strKgy).zb(false).ycx());
                break;
            case "dislike":
                i2 = 3;
                strKgy = syaVar.kgy();
                if (!TextUtils.isEmpty(strKgy)) {
                    strKgy = "Video";
                }
                this.fby.ycx(syaVar.ea(), i2, new com.bytedance.sdk.openadsdk.core.model.dy.ycx().dj(this.xkz).sya(this.syc).zb(this.dy).ycx(this.wie).zb(this.pmi).ycx(this.uh).sya(i4).ycx(this.tn).ycx(true).ycx(strKgy).zb(false).ycx());
                break;
            default:
                i2 = 0;
                strKgy = syaVar.kgy();
                if (!TextUtils.isEmpty(strKgy)) {
                    strKgy = "Video";
                }
                this.fby.ycx(syaVar.ea(), i2, new com.bytedance.sdk.openadsdk.core.model.dy.ycx().dj(this.xkz).sya(this.syc).zb(this.dy).ycx(this.wie).zb(this.pmi).ycx(this.uh).sya(i4).ycx(this.tn).ycx(true).ycx(strKgy).zb(false).ycx());
                break;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.lt.dj, com.bytedance.sdk.component.adexpress.dynamic.dj
    public void setSoundMute(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.lt.dj
    public JSONObject zb() {
        return this.lt.sya();
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.lt.dj
    public void ycx(com.bytedance.sdk.openadsdk.core.widget.lt ltVar) {
        this.bhi = ltVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.lt.dj
    public JSONObject ycx() {
        JSONObject jSONObjectSya = this.lt.sya();
        if (jSONObjectSya != null) {
            return jSONObjectSya.optJSONObject("xTemplate");
        }
        return null;
    }

    private void ycx(CharSequence charSequence, boolean z, int i2, boolean z2) {
        int i3;
        com.bytedance.adsdk.ugeno.zb.sya syaVar = this.oty;
        if (syaVar != null && (syaVar instanceof com.bytedance.sdk.openadsdk.core.ry.zb.zb)) {
            try {
                i3 = Integer.parseInt((String) charSequence);
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJs35BY0k6f", "bskomzXvW8KOTtJP", "Tv4plBe5X5S0Q9pYowS0", Sdk.SDKError.Reason.MRAID_ERROR_VALUE);
                htf.sya("UGenRender", "parse duration exception", charSequence);
                i3 = 0;
            }
            com.bytedance.sdk.openadsdk.core.ry.zb.zb zbVar = (com.bytedance.sdk.openadsdk.core.ry.zb.zb) this.oty;
            if (!z2 && i3 > 0 && !this.rmf && !ycx(zbVar)) {
                this.oty.sya(0);
                if (!z && this.lt.ycx() && com.bytedance.sdk.component.adexpress.dj.lt.zb(this.lt.dj())) {
                    ((com.bytedance.sdk.openadsdk.core.ry.zb.zb) this.oty).xkz(String.valueOf(i2));
                    return;
                } else if (!"open_ad".equals(this.lt.dj()) && this.lt.ycx()) {
                    this.rmf = true;
                    this.oty.sya(8);
                    return;
                } else {
                    ((com.bytedance.sdk.openadsdk.core.ry.zb.zb) this.oty).xkz(String.valueOf(charSequence));
                    return;
                }
            }
            this.oty.sya(8);
        }
    }

    private Context ycx(View view) {
        Activity activityYcx = view != null ? com.bytedance.sdk.component.utils.zb.ycx(view) : null;
        return activityYcx == null ? this.zb : activityYcx;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.lt.dj
    public void ycx(long j, long j2) {
        super.ycx(j, j2);
        ok okVar = this.ycx;
        if (okVar != null) {
            okVar.ycx(this.sya, "videoProgress", Long.valueOf(j), Long.valueOf(j2));
        }
    }

    private boolean ycx(com.bytedance.sdk.openadsdk.core.ry.zb.zb zbVar) {
        if (zbVar == null) {
            return true;
        }
        if (TextUtils.equals(this.wwx, "open_ad")) {
            return zbVar.dj() == 8 || zbVar.dj() == 4;
        }
        return false;
    }

    public JSONObject ycx(xz xzVar) {
        if (xzVar != null) {
            return xzVar.lud();
        }
        return null;
    }
}
