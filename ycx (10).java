package com.bytedance.sdk.openadsdk.lt;

import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.dv.lud;
import com.bytedance.sdk.openadsdk.oty.sya;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    private static volatile ycx ycx;
    private boolean dj;
    private boolean dy;
    private boolean ea;
    private int[] fby;
    private boolean jc;
    private int[] jw;
    private int[] lt;
    private int[] lud;
    private int[] ok;
    private boolean ry;
    private boolean sya;
    private int syc;
    private int[] ul;
    private boolean wie;
    private boolean xkz;
    private boolean zb;

    private ycx() {
        zb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] sya(String[] strArr) {
        int length = strArr.length;
        int[] iArr = new int[length];
        int i2 = 0;
        for (String str : strArr) {
            try {
                int i3 = Integer.parseInt(str);
                iArr[i2] = i3;
                if (i3 > 0) {
                    i2++;
                }
            } catch (NumberFormatException e) {
                sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4oUoTxO/Cg=", "fessgRaubOSBScJRjQWlC1TgK5wE", "WOYolgidZ8OwS8VOiSWpJV4=", 111);
            }
        }
        if (i2 == length) {
            return iArr;
        }
        int[] iArr2 = new int[i2];
        System.arraycopy(iArr, 0, iArr2, 0, i2);
        return iArr2;
    }

    public static ycx ycx() {
        if (ycx == null) {
            synchronized (com.bytedance.sdk.openadsdk.core.sya.class) {
                try {
                    if (ycx == null) {
                        ycx = new ycx();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ycx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] zb(String[] strArr) {
        return strArr.length > 0 ? sya(strArr[0].split(",")) : new int[0];
    }

    public int[] dy() {
        return this.ok;
    }

    public int[] ea() {
        return this.ul;
    }

    public int[] jc() {
        return this.lt;
    }

    public int[] ok() {
        return this.fby;
    }

    public boolean pmi() {
        return this.wie;
    }

    public int[] ry() {
        return this.jw;
    }

    public boolean syc() {
        return this.ea;
    }

    public boolean wie() {
        return this.ry;
    }

    public boolean xkz() {
        return this.jc;
    }

    public boolean fby() {
        return this.dj;
    }

    public int[] jw() {
        return this.lud;
    }

    public boolean ul() {
        return this.sya;
    }

    public int dj() {
        return this.syc;
    }

    public boolean lt() {
        return this.zb;
    }

    public boolean lud() {
        return this.dy;
    }

    public void zb() {
        syc.zb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.lt.ycx.1
            @Override // java.lang.Runnable
            public void run() {
                ycx.this.xkz = lud.ycx("feature_switch", false);
                if (ycx.this.xkz) {
                    try {
                        ycx.this.wie = lud.ycx("exclude_banner_native", false);
                        ycx.this.syc = lud.ycx("feature_timer_interval", 10000);
                        ycx.this.dy = lud.ycx("enable_feature_cids", true);
                        String[] strArrSplit = lud.ycx("pag_ad_show_cnt", "1,3,5&session").split("&");
                        String[] strArrSplit2 = lud.ycx("pag_ad_click_cnt", "1,3,5&session").split("&");
                        String[] strArrSplit3 = lud.ycx("pag_video_play_cnt", "1,3,5&session").split("&");
                        String[] strArrSplit4 = lud.ycx("pag_dislike_cnt", "1,3,5session").split(",");
                        ycx ycxVar = ycx.this;
                        ycxVar.zb = ycxVar.ycx(strArrSplit);
                        ycx ycxVar2 = ycx.this;
                        ycxVar2.sya = ycxVar2.ycx(strArrSplit2);
                        ycx ycxVar3 = ycx.this;
                        ycxVar3.dj = ycxVar3.ycx(strArrSplit3);
                        ycx ycxVar4 = ycx.this;
                        ycxVar4.lud = ycxVar4.zb(strArrSplit);
                        ycx ycxVar5 = ycx.this;
                        ycxVar5.lt = ycxVar5.zb(strArrSplit2);
                        ycx ycxVar6 = ycx.this;
                        ycxVar6.ul = ycxVar6.zb(strArrSplit3);
                        ycx ycxVar7 = ycx.this;
                        ycxVar7.ok = ycxVar7.sya(strArrSplit4);
                        String[] strArrSplit5 = lud.ycx("pag_landingPage_stay_time", "1,3,5&session").split("&");
                        String[] strArrSplit6 = lud.ycx("pag_video_stay_time", "1,3,5&session").split("&");
                        ycx ycxVar8 = ycx.this;
                        ycxVar8.jc = ycxVar8.ycx(strArrSplit5);
                        ycx ycxVar9 = ycx.this;
                        ycxVar9.ea = ycxVar9.ycx(strArrSplit6);
                        ycx ycxVar10 = ycx.this;
                        ycxVar10.fby = ycxVar10.zb(strArrSplit5);
                        ycx ycxVar11 = ycx.this;
                        ycxVar11.jw = ycxVar11.zb(strArrSplit6);
                        ycx.this.ry = lud.ycx("pag_video_30p_session", true);
                    } catch (Throwable th) {
                        sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4oUoTxO/Cg=", "fessgRaubOSBScJRjQWlC1TgK5wE+Dg=", "Sfsj", 75);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ycx(String[] strArr) {
        if (strArr.length == 2) {
            return "session".equals(strArr[1]);
        }
        if (strArr.length == 1) {
            return "session".equals(strArr[0]);
        }
        return false;
    }

    public boolean sya() {
        return this.xkz;
    }
}
