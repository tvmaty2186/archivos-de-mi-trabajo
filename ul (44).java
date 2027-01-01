package com.bytedance.sdk.component.adexpress.dynamic.dj;

import android.graphics.Color;
import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.lud.ea;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ul {
    private lt dj;
    private String lt;
    private lud lud;
    public JSONObject sya;
    public int ycx;
    public String zb;

    public ul(lud ludVar) {
        this.lud = ludVar;
        this.ycx = ludVar.ycx();
        this.zb = ludVar.sya();
        this.sya = ludVar.lud().sg();
        this.lt = ludVar.dj();
        if (com.bytedance.sdk.component.adexpress.dj.sya() == 1) {
            this.dj = ludVar.ul();
        } else {
            this.dj = ludVar.lud();
        }
        if (com.bytedance.sdk.component.adexpress.dj.zb()) {
            this.dj = ludVar.lud();
        }
    }

    private boolean nzi() {
        return (com.bytedance.sdk.component.adexpress.dj.zb() && (this.lud.zb().contains("logo-union") || this.lud.zb().contains("logounion") || this.lud.zb().contains("logoad"))) || "logo-union".equals(this.lud.zb()) || "logounion".equals(this.lud.zb()) || "logoad".equals(this.lud.zb());
    }

    private boolean wk() {
        if (com.bytedance.sdk.component.adexpress.dj.zb()) {
            return false;
        }
        return (!TextUtils.isEmpty(this.zb) && this.zb.contains("adx:")) || ea.zb();
    }

    public static int ycx(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str)) {
            return -16777216;
        }
        if (str.equals(TJAdUnitConstants.String.TRANSPARENT)) {
            return 0;
        }
        if (str.charAt(0) == '#' && str.length() == 7) {
            return Color.parseColor(str);
        }
        if (str.charAt(0) == '#' && str.length() == 9) {
            return Color.parseColor(str);
        }
        if (str.startsWith("rgba") && (strArrSplit = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(",")) != null) {
            try {
                if (strArrSplit.length == 4) {
                    return (((int) ((Float.parseFloat(strArrSplit[3]) * 255.0f) + 0.5f)) << 24) | (((int) Float.parseFloat(strArrSplit[0])) << 16) | (((int) Float.parseFloat(strArrSplit[1])) << 8) | ((int) Float.parseFloat(strArrSplit[2]));
                }
            } catch (NumberFormatException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX60nX+sh", "f/cjlA61auuBU9hImD+hPFL4KKMCsHzC", "T/wsmxC6ZtWNadhRgwM=", TTAdConstant.DOWNLOAD_URL_CODE);
                return 0;
            }
        }
        return -16777216;
    }

    public static float[] zb(String str) {
        String[] strArrSplit = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(",");
        return (strArrSplit == null || strArrSplit.length != 4) ? new float[]{0.0f, 0.0f, 0.0f, 0.0f} : new float[]{Float.parseFloat(strArrSplit[0]), Float.parseFloat(strArrSplit[1]), Float.parseFloat(strArrSplit[2]), Float.parseFloat(strArrSplit[3])};
    }

    public int aeu() {
        return this.dj.zb();
    }

    public boolean aq() {
        return this.dj.dfk();
    }

    public double av() {
        return this.dj.fby();
    }

    public int bba() {
        return this.dj.qn();
    }

    public String bh() {
        return this.dj.py();
    }

    public int bhi() {
        return ycx(this.dj.tn());
    }

    public int bjp() {
        return this.dj.row();
    }

    public String dc() {
        return this.dj.yzp();
    }

    public int dj() {
        return (int) this.dj.dy();
    }

    public int dqs() {
        return this.dj.rmy();
    }

    public String duz() {
        return this.dj.te();
    }

    public String dv() {
        return this.dj.dwi();
    }

    public boolean dwi() {
        return this.dj.aq();
    }

    public int dy() {
        return ycx(this.dj.hf());
    }

    public String ea() {
        return this.ycx == 1 ? this.zb : "";
    }

    public int fby() {
        String strThx = this.dj.thx();
        if (TtmlNode.LEFT.equals(strThx)) {
            return 17;
        }
        if (TtmlNode.CENTER.equals(strThx)) {
            return 4;
        }
        return TtmlNode.RIGHT.equals(strThx) ? 3 : 2;
    }

    public int giw() {
        return this.dj.nc();
    }

    public long hf() {
        return this.dj.spv();
    }

    public String hpv() {
        return this.dj.rmf();
    }

    public boolean htf() {
        return this.dj.liq();
    }

    public String ifb() {
        return this.dj.jc();
    }

    public int iq() {
        return this.dj.xz();
    }

    public String jc() {
        int i2 = this.ycx;
        return (i2 == 2 || i2 == 13) ? this.zb : "";
    }

    public int jw() {
        int iFby = fby();
        if (iFby == 4) {
            return 17;
        }
        return iFby == 3 ? 8388613 : 8388611;
    }

    public int kgy() {
        return this.dj.jw();
    }

    public String lt() {
        if (this.ycx == 0) {
            return !TextUtils.isEmpty(this.zb) ? this.zb : this.sya.optString(com.bytedance.sdk.component.adexpress.dj.ul.sya(com.bytedance.sdk.component.adexpress.dj.ycx()));
        }
        return "";
    }

    public float lud() {
        return this.dj.pmi();
    }

    public boolean lv() {
        return this.dj.ry();
    }

    public boolean mp() {
        return this.dj.qt();
    }

    public int nji() {
        return this.dj.bjp();
    }

    public int oby() {
        return this.dj.uu();
    }

    public String ok() {
        return this.lt;
    }

    public String oty() {
        return this.dj.nq();
    }

    public int pmi() {
        return this.dj.tpg();
    }

    public int rl() {
        return this.dj.yyc();
    }

    public int rmf() {
        return this.dj.sya();
    }

    public int rmy() {
        return this.dj.dj();
    }

    public double ry() {
        if (this.ycx == 11) {
            try {
                double d = Double.parseDouble(this.zb);
                return !com.bytedance.sdk.component.adexpress.dj.zb() ? (int) d : d;
            } catch (NumberFormatException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX60nX+sh", "f/cjlA61auuBU9hImD+hPFL4KKMCsHzC", "XOs5phe9e+SPX9lJ", 177);
            }
        }
        return -1.0d;
    }

    public String sg() {
        return this.dj.pyn();
    }

    public int sya() {
        return (int) this.dj.syc();
    }

    public float syc() {
        return this.dj.ea();
    }

    public boolean sz() {
        return this.dj.jp();
    }

    public String thx() {
        return this.dj.dv();
    }

    public int tn() {
        return this.dj.yi();
    }

    public int tru() {
        String strDwi = this.dj.dwi();
        if ("skip-with-time-skip-btn".equals(this.lud.zb()) || "skip".equals(this.lud.zb()) || TextUtils.equals("skip-with-countdowns-skip-btn", this.lud.zb())) {
            return 6;
        }
        if (!"skip-with-time-countdown".equals(this.lud.zb()) && !"skip-with-time".equals(this.lud.zb())) {
            if (this.ycx == 10 && TextUtils.equals(this.dj.oby(), "click")) {
                return 5;
            }
            if (nzi() && wk()) {
                return 0;
            }
            if (nzi()) {
                return 7;
            }
            if ("feedback-dislike".equals(this.lud.zb())) {
                return 3;
            }
            if (!TextUtils.isEmpty(strDwi) && !strDwi.equals("none")) {
                if (strDwi.equals("video") || (this.lud.ycx() == 7 && TextUtils.equals(strDwi, "normal"))) {
                    return (com.bytedance.sdk.component.adexpress.dj.zb() && this.lud.lud() != null && this.lud.lud().ff()) ? 11 : 4;
                }
                if (strDwi.equals("normal")) {
                    return 1;
                }
                return (strDwi.equals("creative") || "slide".equals(this.dj.oby())) ? 2 : 0;
            }
        }
        return 0;
    }

    public boolean tx() {
        return this.dj.qt();
    }

    public String uf() {
        return this.dj.av();
    }

    public String ufy() {
        return this.dj.oty();
    }

    public int uh() {
        return this.dj.vy();
    }

    public boolean ui() {
        return this.dj.aeu();
    }

    public int ul() {
        return ycx(this.dj.wwx());
    }

    public double ur() {
        return this.dj.kgy();
    }

    public int uu() {
        return this.dj.kt();
    }

    public String uz() {
        return this.dj.mue();
    }

    public float wie() {
        return this.dj.ok();
    }

    public double wr() {
        return this.dj.ifb();
    }

    public boolean wwx() {
        return this.dj.sz();
    }

    public int xf() {
        return this.dj.vyl();
    }

    public double xkz() {
        return this.dj.uh();
    }

    public int xym() {
        return this.dj.sp();
    }

    public int xz() {
        return this.dj.lud();
    }

    public int yi() {
        return this.dj.ul();
    }

    public String yzp() {
        return this.dj.oby();
    }

    public int zr() {
        return this.dj.ag();
    }

    public int zb() {
        return (int) this.dj.wie();
    }

    public void ycx(float f) {
        this.dj.ycx(f);
    }

    public int ycx() {
        return (int) this.dj.xkz();
    }
}
