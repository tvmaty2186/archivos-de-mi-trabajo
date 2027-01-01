package com.bytedance.adsdk.zb.sya.sya;

import com.bytedance.adsdk.zb.sya.ycx.ea;
import com.bytedance.adsdk.zb.sya.ycx.ok;
import defpackage.js1;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lud {
    private final long dj;
    private final com.bytedance.adsdk.zb.lud.jc dv;
    private final float dy;
    private final int ea;
    private final List<com.bytedance.adsdk.zb.sya.zb.fby> fby;
    private final List<com.bytedance.adsdk.zb.ul.ycx<Float>> htf;
    private final int jc;
    private final ok jw;
    private final long lt;
    private final ycx lud;
    private final int ok;
    private final ea pmi;
    private final float ry;
    private final String sya;
    private final float syc;
    private final zb thx;
    private final com.bytedance.adsdk.zb.sya.zb.ycx tn;
    private final com.bytedance.adsdk.zb.sya.ycx.zb uh;
    private final String ul;
    private final com.bytedance.adsdk.zb.sya.ycx.jc wie;
    private final boolean wwx;
    private final float xkz;
    private final List<com.bytedance.adsdk.zb.sya.zb.sya> ycx;
    private final com.bytedance.adsdk.zb.ul zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum ycx {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum zb {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public lud(List<com.bytedance.adsdk.zb.sya.zb.sya> list, com.bytedance.adsdk.zb.ul ulVar, String str, long j, ycx ycxVar, long j2, String str2, List<com.bytedance.adsdk.zb.sya.zb.fby> list2, ok okVar, int i2, int i3, int i4, float f, float f2, float f3, float f4, com.bytedance.adsdk.zb.sya.ycx.jc jcVar, ea eaVar, List<com.bytedance.adsdk.zb.ul.ycx<Float>> list3, zb zbVar, com.bytedance.adsdk.zb.sya.ycx.zb zbVar2, boolean z, com.bytedance.adsdk.zb.sya.zb.ycx ycxVar2, com.bytedance.adsdk.zb.lud.jc jcVar2) {
        this.ycx = list;
        this.zb = ulVar;
        this.sya = str;
        this.dj = j;
        this.lud = ycxVar;
        this.lt = j2;
        this.ul = str2;
        this.fby = list2;
        this.jw = okVar;
        this.jc = i2;
        this.ea = i3;
        this.ok = i4;
        this.ry = f;
        this.xkz = f2;
        this.syc = f3;
        this.dy = f4;
        this.wie = jcVar;
        this.pmi = eaVar;
        this.htf = list3;
        this.thx = zbVar;
        this.uh = zbVar2;
        this.wwx = z;
        this.tn = ycxVar2;
        this.dv = jcVar2;
    }

    public List<com.bytedance.adsdk.zb.ul.ycx<Float>> dj() {
        return this.htf;
    }

    public com.bytedance.adsdk.zb.lud.jc dv() {
        return this.dv;
    }

    public int dy() {
        return this.ok;
    }

    public ycx ea() {
        return this.lud;
    }

    public float fby() {
        return this.syc;
    }

    public ea htf() {
        return this.pmi;
    }

    public List<com.bytedance.adsdk.zb.sya.zb.fby> jc() {
        return this.fby;
    }

    public float jw() {
        return this.dy;
    }

    public String lt() {
        return this.sya;
    }

    public long lud() {
        return this.dj;
    }

    public zb ok() {
        return this.thx;
    }

    public int pmi() {
        return this.jc;
    }

    public long ry() {
        return this.lt;
    }

    public float sya() {
        return this.xkz / this.zb.wie();
    }

    public ok syc() {
        return this.jw;
    }

    public com.bytedance.adsdk.zb.sya.ycx.zb thx() {
        return this.uh;
    }

    public com.bytedance.adsdk.zb.sya.zb.ycx tn() {
        return this.tn;
    }

    public String toString() {
        return ycx("");
    }

    public com.bytedance.adsdk.zb.sya.ycx.jc uh() {
        return this.wie;
    }

    public String ul() {
        return this.ul;
    }

    public int wie() {
        return this.ea;
    }

    public boolean wwx() {
        return this.wwx;
    }

    public List<com.bytedance.adsdk.zb.sya.zb.sya> xkz() {
        return this.ycx;
    }

    public String ycx(String str) {
        StringBuilder sbN = js1.n(str);
        sbN.append(lt());
        sbN.append("\n");
        lud ludVarYcx = this.zb.ycx(ry());
        if (ludVarYcx != null) {
            sbN.append("\t\tParents: ");
            sbN.append(ludVarYcx.lt());
            lud ludVarYcx2 = this.zb.ycx(ludVarYcx.ry());
            while (ludVarYcx2 != null) {
                sbN.append("->");
                sbN.append(ludVarYcx2.lt());
                ludVarYcx2 = this.zb.ycx(ludVarYcx2.ry());
            }
            sbN.append(str);
            sbN.append("\n");
        }
        if (!jc().isEmpty()) {
            sbN.append(str);
            sbN.append("\tMasks: ");
            sbN.append(jc().size());
            sbN.append("\n");
        }
        if (pmi() != 0 && wie() != 0) {
            sbN.append(str);
            sbN.append("\tBackground: ");
            sbN.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(pmi()), Integer.valueOf(wie()), Integer.valueOf(dy())));
        }
        if (!this.ycx.isEmpty()) {
            sbN.append(str);
            sbN.append("\tShapes:\n");
            for (com.bytedance.adsdk.zb.sya.zb.sya syaVar : this.ycx) {
                sbN.append(str);
                sbN.append("\t\t");
                sbN.append(syaVar);
                sbN.append("\n");
            }
        }
        return sbN.toString();
    }

    public float zb() {
        return this.ry;
    }

    public com.bytedance.adsdk.zb.ul ycx() {
        return this.zb;
    }
}
