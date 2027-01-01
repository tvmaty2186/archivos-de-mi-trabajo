package com.bytedance.sdk.component.adexpress.dynamic.lud;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.zb.ry;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.config.ExtrasKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lud {
    private ycx dj;
    private com.bytedance.sdk.component.adexpress.dynamic.dj.fby sya;
    public com.bytedance.sdk.component.adexpress.dynamic.dj.zb ycx;
    protected zb zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        float sya;
        float ycx;
        float zb;
    }

    public lud(double d, int i2, double d2, String str, ry ryVar) {
        this.zb = new zb(d, i2, d2, str, ryVar);
    }

    /* JADX WARN: Code duplicated, block: B:144:0x0340  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:95:0x0219  */
    public com.bytedance.sdk.component.adexpress.dynamic.dj.zb ycx(com.bytedance.sdk.component.adexpress.dynamic.dj.zb zbVar, float f) {
        float fYcx;
        float fYcx2;
        float fYcx3;
        float fYcx4;
        float f2;
        com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar = zbVar.lt;
        if (fbyVar != null) {
            fbyVar.thx();
            List<List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby>> listWie = fbyVar.wie();
            if (listWie != null && listWie.size() > 0) {
                com.bytedance.sdk.component.adexpress.dynamic.dj.lt ltVarLud = fbyVar.jc().lud();
                float fWie = ltVarLud.wie();
                float fDy = ltVarLud.dy();
                float fXkz = ltVarLud.xkz();
                float fSyc = ltVarLud.syc();
                float fOk = ltVarLud.ok();
                String strNji = ltVarLud.nji();
                String strDc = ltVarLud.dc();
                float f3 = zbVar.ycx + fSyc;
                float f4 = zbVar.zb + fWie;
                float f5 = (zbVar.sya - fSyc) - fDy;
                float f6 = 2.0f;
                float f7 = fOk * 2.0f;
                float f8 = f5 - f7;
                float f9 = ((zbVar.dj - fWie) - fXkz) - f7;
                com.bytedance.sdk.component.adexpress.dynamic.dj.jw jwVar = new com.bytedance.sdk.component.adexpress.dynamic.dj.jw(f3, f4);
                if (zbVar.ul == null) {
                    zbVar.ul = new ArrayList();
                }
                Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby>> it = listWie.iterator();
                float f10 = 0.0f;
                while (it.hasNext()) {
                    float f11 = f6;
                    zb.sya syaVarYcx = this.zb.ycx(it.next());
                    if (syaVarYcx != null) {
                        f10 += syaVarYcx.zb;
                    }
                    f6 = f11;
                }
                float f12 = f6;
                String str = "space-between";
                String str2 = "space-around";
                int i2 = 1;
                if (f10 >= f9) {
                    fYcx = 0.0f;
                    fYcx2 = 0.0f;
                } else {
                    if (TextUtils.equals(strDc, TtmlNode.CENTER)) {
                        fYcx2 = (f9 - f10) / f12;
                    } else if (TextUtils.equals(strDc, "flex-end")) {
                        fYcx2 = f9 - f10;
                    } else if (TextUtils.equals(strDc, "space-around")) {
                        fYcx2 = jc.ycx((f9 - f10) / (listWie.size() + 1));
                        fYcx = fYcx2;
                    } else {
                        if (!TextUtils.equals(strDc, "space-between") || listWie.size() <= 1) {
                            fYcx = 0.0f;
                        } else {
                            fYcx = jc.ycx((f9 - f10) / (listWie.size() - 1));
                        }
                        fYcx2 = 0.0f;
                    }
                    fYcx = 0.0f;
                }
                jwVar.zb += fYcx2;
                float f13 = f;
                int i3 = 0;
                while (i3 < listWie.size()) {
                    List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> list = listWie.get(i3);
                    i3++;
                    int i4 = i2;
                    if (i3 >= zbVar.ul.size()) {
                        int i5 = 0;
                        for (int size = (i3 - zbVar.ul.size()) + 1; i5 < size; size = size) {
                            zbVar.ul.add(new ArrayList());
                            i5++;
                        }
                    }
                    Iterator<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> it2 = list.iterator();
                    float f14 = 0.0f;
                    while (true) {
                        it2 = it2;
                        if (!it2.hasNext()) {
                            break;
                        }
                        com.bytedance.sdk.component.adexpress.dynamic.dj.fby next = it2.next();
                        com.bytedance.sdk.component.adexpress.dynamic.dj.lt ltVarLud2 = next.jc().lud();
                        float f15 = f14;
                        String strBhi = ltVarLud2.bhi();
                        float f16 = fYcx;
                        int iUi = ltVarLud2.ui();
                        f13 = f13;
                        if (TextUtils.equals(strBhi, "flex") || iUi == i4 || iUi == 2) {
                            f14 = f15;
                        } else {
                            zb.sya syaVarYcx2 = this.zb.ycx(next);
                            f14 = syaVarYcx2 != null ? f15 + syaVarYcx2.ycx : f15;
                        }
                        fYcx = f16;
                        i4 = 1;
                    }
                    float f17 = fYcx;
                    float f18 = f13;
                    float fMax = Math.max(f8 - f14, 0.0f);
                    Iterator<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> it3 = list.iterator();
                    float f19 = 0.0f;
                    while (it3.hasNext()) {
                        com.bytedance.sdk.component.adexpress.dynamic.dj.fby next2 = it3.next();
                        com.bytedance.sdk.component.adexpress.dynamic.dj.lt ltVarLud3 = next2.jc().lud();
                        it3 = it3;
                        float f20 = f19;
                        if (ltVarLud3.ui() == 1 || ltVarLud3.ui() == 2) {
                            f19 = f20;
                        } else {
                            zb.sya syaVarYcx3 = this.zb.ycx(next2);
                            f19 = syaVarYcx3 != null ? f20 + syaVarYcx3.ycx : f20;
                        }
                    }
                    float f21 = f19;
                    if (f21 >= f8) {
                        fYcx3 = 0.0f;
                        fYcx4 = 0.0f;
                    } else {
                        if (TextUtils.equals(strNji, TtmlNode.CENTER)) {
                            fYcx3 = (f8 - f21) / f12;
                        } else if (TextUtils.equals(strNji, "flex-end")) {
                            fYcx3 = f8 - f21;
                        } else if (TextUtils.equals(strNji, str2)) {
                            fYcx3 = jc.ycx((f8 - f21) / (list.size() + 1));
                            fYcx4 = fYcx3;
                        } else if (!TextUtils.equals(strNji, str) || list.size() <= 1) {
                            fYcx3 = 0.0f;
                        } else {
                            fYcx4 = jc.ycx((f8 - f21) / (list.size() - 1.0f));
                            fYcx3 = 0.0f;
                        }
                        fYcx4 = 0.0f;
                    }
                    jwVar.ycx += fYcx3;
                    Iterator<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> it4 = list.iterator();
                    float fMax2 = 0.0f;
                    while (it4.hasNext()) {
                        Iterator<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> it5 = it4;
                        com.bytedance.sdk.component.adexpress.dynamic.dj.fby next3 = it4.next();
                        float f22 = fYcx4;
                        float f23 = this.zb.ycx(next3) != null ? this.zb.ycx(next3).zb : 0.0f;
                        com.bytedance.sdk.component.adexpress.dynamic.dj.lt ltVarLud4 = next3.jc().lud();
                        fMax2 = Math.max(fMax2, (ltVarLud4.ui() == 1 || ltVarLud4.ui() == 2) ? 0.0f : f23);
                        it4 = it5;
                        fYcx4 = f22;
                    }
                    float f24 = fYcx4;
                    Iterator<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> it6 = list.iterator();
                    while (it6.hasNext()) {
                        com.bytedance.sdk.component.adexpress.dynamic.dj.fby next4 = it6.next();
                        Iterator<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> it7 = it6;
                        zb.sya syaVarYcx4 = this.zb.ycx(next4);
                        String str3 = str;
                        com.bytedance.sdk.component.adexpress.dynamic.dj.lt ltVarLud5 = next4.jc().lud();
                        String str4 = strNji;
                        float fXym = ltVarLud5.xym();
                        float fBba = ltVarLud5.bba();
                        float fRl = ltVarLud5.rl();
                        float fZr = ltVarLud5.zr();
                        float f25 = syaVarYcx4 == null ? 0.0f : syaVarYcx4.ycx;
                        float f26 = syaVarYcx4 == null ? 0.0f : syaVarYcx4.zb;
                        float f27 = f25;
                        float f28 = TextUtils.equals(fbyVar.sya(), "root") ? i3 : f18;
                        float f29 = fMax2;
                        com.bytedance.sdk.component.adexpress.dynamic.dj.jw jwVarYcx = ltVarLud5.ui() == 2 ? ycx(ltVarLud5, this.zb.ycx(this.sya), new zb.sya((f27 - fBba) - fZr, (f26 - fXym) - fRl)) : ltVarLud5.ui() == 1 ? ycx(zbVar, ltVarLud5, (f27 - fBba) - fZr, (f26 - fXym) - fRl) : jwVar;
                        String strWk = ltVarLud.wk();
                        if (f29 <= f26 || TextUtils.equals(strWk, "flex-start")) {
                            f2 = 0.0f;
                        } else {
                            strWk.getClass();
                            if (strWk.equals(TtmlNode.CENTER)) {
                                f2 = (f29 - f26) / f12;
                            } else if (strWk.equals("flex-end")) {
                                f2 = f29 - f26;
                            } else {
                                f2 = 0.0f;
                            }
                        }
                        com.bytedance.sdk.component.adexpress.dynamic.dj.zb zbVar2 = new com.bytedance.sdk.component.adexpress.dynamic.dj.zb();
                        zbVar2.ycx = jwVarYcx.ycx + fZr;
                        zbVar2.zb = jwVarYcx.zb + fXym + f2;
                        zbVar2.sya = (f27 - fBba) - fZr;
                        zbVar2.dj = (f26 - fXym) - fRl;
                        zbVar2.lud = zbVar.lud + "." + next4.sya();
                        zbVar2.fby = zbVar;
                        zbVar2.lt = next4;
                        zbVar2.jw = fMax;
                        zbVar2.jc = list;
                        next4.sya(zbVar2.ycx);
                        zbVar2.lt.dj(zbVar2.zb);
                        zbVar2.lt.lud(zbVar2.sya);
                        zbVar2.lt.lt(zbVar2.dj);
                        zbVar.ul.get(i3).add(ycx(zbVar2, f28));
                        if (ltVarLud5.ui() != 1 && ltVarLud5.ui() != 2) {
                            jwVar.ycx = f27 + f24 + jwVar.ycx;
                        }
                        f18 = f28;
                        strNji = str4;
                        str = str3;
                        fMax2 = f29;
                        f8 = f8;
                        str2 = str2;
                        it6 = it7;
                    }
                    jwVar.ycx = f3;
                    jwVar.zb = fMax2 + f17 + jwVar.zb;
                    i2 = 1;
                    listWie = listWie;
                    f13 = f18;
                    fYcx = f17;
                }
            }
        }
        return zbVar;
    }

    public void ycx() {
        this.zb.ycx();
    }

    public void ycx(com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar, float f, float f2) {
        if (fbyVar != null) {
            this.sya = fbyVar;
        }
        com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar2 = this.sya;
        float fFby = fbyVar2.fby();
        float fJw = fbyVar2.jw();
        float f3 = TextUtils.equals(fbyVar2.jc().lud().tru(), "fixed") ? fJw : 65536.0f;
        this.zb.ycx();
        this.zb.sya(fbyVar2, fFby, f3);
        zb.sya syaVarYcx = this.zb.ycx(fbyVar2);
        com.bytedance.sdk.component.adexpress.dynamic.dj.zb zbVar = new com.bytedance.sdk.component.adexpress.dynamic.dj.zb();
        zbVar.ycx = f;
        zbVar.zb = f2;
        if (syaVarYcx != null) {
            fFby = syaVarYcx.ycx;
        }
        zbVar.sya = fFby;
        if (syaVarYcx != null) {
            fJw = syaVarYcx.zb;
        }
        zbVar.dj = fJw;
        zbVar.lud = "root";
        zbVar.jw = 1280.0f;
        zbVar.lt = fbyVar2;
        fbyVar2.sya(f);
        zbVar.lt.dj(zbVar.zb);
        zbVar.lt.lud(zbVar.sya);
        zbVar.lt.lt(zbVar.dj);
        com.bytedance.sdk.component.adexpress.dynamic.dj.zb zbVarYcx = ycx(zbVar, 0.0f);
        this.ycx = zbVarYcx;
        ycx(zbVarYcx);
    }

    public void ycx(com.bytedance.sdk.component.adexpress.dynamic.dj.zb zbVar) {
        if (zbVar == null) {
            return;
        }
        zbVar.lt.jc().zb();
        List<List<com.bytedance.sdk.component.adexpress.dynamic.dj.zb>> list = zbVar.ul;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (List<com.bytedance.sdk.component.adexpress.dynamic.dj.zb> list2 : list) {
            if (list2 != null && list2.size() > 0) {
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.dj.zb> it = list2.iterator();
                while (it.hasNext()) {
                    ycx(it.next());
                }
            }
        }
    }

    public void ycx(ycx ycxVar) {
        this.dj = ycxVar;
    }

    private com.bytedance.sdk.component.adexpress.dynamic.dj.jw ycx(com.bytedance.sdk.component.adexpress.dynamic.dj.lt ltVar, zb.sya syaVar, zb.sya syaVar2) {
        float fXf = ltVar.xf();
        float fUfy = ltVar.ufy();
        float fTx = ltVar.tx();
        float fNzi = ltVar.nzi();
        boolean zIq = ltVar.iq();
        boolean zDqs = ltVar.dqs();
        boolean zUr = ltVar.ur();
        boolean zWr = ltVar.wr();
        if (!zIq) {
            if (zDqs) {
                float f = this.dj.ycx;
                fXf = ((f != 0.0f ? Math.min(f, syaVar.ycx) : syaVar.ycx) - fTx) - syaVar2.ycx;
            } else {
                fXf = 0.0f;
            }
        }
        if (!zUr) {
            if (zWr) {
                float f2 = this.dj.zb;
                if (f2 == 0.0f) {
                    f2 = syaVar.zb;
                }
                fUfy = (f2 - fNzi) - syaVar2.zb;
            } else {
                fUfy = 0.0f;
            }
        }
        return new com.bytedance.sdk.component.adexpress.dynamic.dj.jw(fXf, fUfy);
    }

    private com.bytedance.sdk.component.adexpress.dynamic.dj.jw ycx(com.bytedance.sdk.component.adexpress.dynamic.dj.zb zbVar, com.bytedance.sdk.component.adexpress.dynamic.dj.lt ltVar, float f, float f2) {
        float f3;
        float f4;
        float f5 = zbVar.ycx;
        float f6 = zbVar.zb;
        float fXf = ltVar.xf();
        float fUfy = ltVar.ufy();
        float fTx = ltVar.tx();
        float fNzi = ltVar.nzi();
        boolean zIq = ltVar.iq();
        boolean zDqs = ltVar.dqs();
        boolean zUr = ltVar.ur();
        boolean zWr = ltVar.wr();
        String strHpv = ltVar.hpv();
        float f7 = zbVar.sya;
        float f8 = zbVar.dj;
        if (TextUtils.equals(strHpv, MBridgeConstans.ENDCARD_URL_TYPE_PL)) {
            if (zIq) {
                f5 = zbVar.ycx + fXf;
            } else if (zDqs) {
                f5 = ((zbVar.ycx + f7) - fTx) - f;
            }
            if (zUr) {
                f4 = zbVar.zb;
                f6 = f4 + fUfy;
            } else if (zWr) {
                f3 = zbVar.zb;
                f6 = ((f3 + f8) - fNzi) - f2;
            }
        } else if (TextUtils.equals(strHpv, "1")) {
            f5 = zbVar.ycx + ((f7 - f) / 2.0f);
            if (zUr) {
                f4 = zbVar.zb;
                f6 = f4 + fUfy;
            } else if (zWr) {
                f3 = zbVar.zb;
                f6 = ((f3 + f8) - fNzi) - f2;
            }
        } else if (TextUtils.equals(strHpv, "2")) {
            f6 = zbVar.zb + ((f8 - f2) / 2.0f);
            if (zIq) {
                f5 = zbVar.ycx + fXf;
            } else if (zDqs) {
                f5 = ((zbVar.ycx + f7) - fTx) - f;
            }
        } else if (TextUtils.equals(strHpv, ExtrasKt.KISS_TYPE_COMIC_STR)) {
            f5 = zbVar.ycx + ((f7 - f) / 2.0f);
            f6 = ((f8 - f2) / 2.0f) + zbVar.zb;
        }
        return new com.bytedance.sdk.component.adexpress.dynamic.dj.jw(f5, f6);
    }
}
