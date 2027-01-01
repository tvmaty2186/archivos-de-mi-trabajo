package com.bytedance.sdk.component.adexpress.dynamic.lud;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.zb.ry;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tiktok.util.TTConst;
import defpackage.ij6;
import defpackage.k5c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb {
    private String fby;
    private ry jw;
    private int lt;
    private double lud;
    private double ul;
    public Map<String, sya> ycx = new HashMap();
    public Map<String, sya> zb = new HashMap();
    public Map<String, sya> sya = new HashMap();
    private double dj = Math.random();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx implements Cloneable {
        float sya;
        float ycx;
        boolean zb;

        public Object clone() {
            try {
                return (ycx) super.clone();
            } catch (CloneNotSupportedException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "eOEghRaobPWVRtJPyDesLUPHI5MM", "WOIimwY=", 810);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.lud.zb$zb, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class C0062zb {
        double dj;
        float lud;
        int sya;
        float ycx;
        int zb;

        public static JSONObject ycx(C0062zb c0062zb) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(TtmlNode.ATTR_TTS_FONT_SIZE, c0062zb.ycx);
                jSONObject.put("letterSpacing", c0062zb.zb);
                jSONObject.put("lineHeight", c0062zb.dj);
                jSONObject.put("maxWidth", c0062zb.lud);
                jSONObject.put(TtmlNode.ATTR_TTS_FONT_WEIGHT, c0062zb.sya);
                return jSONObject;
            } catch (JSONException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "eOEghRaobPWVRtJPyDevJk/ZJJEXtFrTmUbS", "T+EHhgyy", 793);
                return jSONObject;
            }
        }
    }

    public zb(double d, int i2, double d2, String str, ry ryVar) {
        this.lud = d;
        this.lt = i2;
        this.ul = d2;
        this.fby = str;
        this.jw = ryVar;
    }

    private sya lt(com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar, float f, float f2) {
        new sya();
        com.bytedance.sdk.component.adexpress.dynamic.dj.lt ltVarLud = fbyVar.jc().lud();
        fbyVar.jc().sya();
        ltVarLud.duz();
        float fPmi = ltVarLud.pmi();
        int iUf = ltVarLud.uf();
        double dMp = ltVarLud.mp();
        int iUz = ltVarLud.uz();
        boolean zSz = ltVarLud.sz();
        boolean zLv = ltVarLud.lv();
        int iYi = ltVarLud.yi();
        C0062zb c0062zb = new C0062zb();
        c0062zb.ycx = fPmi;
        c0062zb.zb = iUf;
        c0062zb.sya = iUz;
        c0062zb.dj = dMp;
        c0062zb.lud = f;
        return ycx(fbyVar.jc().sya(), c0062zb, zSz, zLv, iYi, fbyVar);
    }

    private sya lud(com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar, float f, float f2) {
        String str = fbyVar.sya() + "_" + f + "_" + f2;
        if (this.sya.containsKey(str)) {
            return this.sya.get(str);
        }
        sya syaVarLt = lt(fbyVar, f, f2);
        this.sya.put(str, syaVarLt);
        return syaVarLt;
    }

    private sya sya(List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> list, float f, float f2) {
        float fMax;
        dj(list);
        sya syaVar = new sya();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar : list) {
            com.bytedance.sdk.component.adexpress.dynamic.dj.lt ltVarLud = fbyVar.jc().lud();
            if (ltVarLud.ui() == 1 || ltVarLud.ui() == 2) {
                arrayList.add(fbyVar);
            }
            if (ltVarLud.ui() != 1 && ltVarLud.ui() != 2) {
                arrayList2.add(fbyVar);
            }
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            sya((com.bytedance.sdk.component.adexpress.dynamic.dj.fby) obj, f, f2);
        }
        if (arrayList2.size() <= 0) {
            return syaVar;
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            arrayList3.add(Float.valueOf(sya((com.bytedance.sdk.component.adexpress.dynamic.dj.fby) obj2, f, f2).ycx));
        }
        ArrayList arrayList4 = new ArrayList();
        int i4 = 0;
        while (true) {
            fMax = 0.0f;
            if (i4 >= arrayList2.size()) {
                break;
            }
            com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar2 = (com.bytedance.sdk.component.adexpress.dynamic.dj.fby) arrayList2.get(i4);
            String strBhi = fbyVar2.jc().lud().bhi();
            float fFby = fbyVar2.fby();
            boolean zEquals = TextUtils.equals(strBhi, "flex");
            if (TextUtils.equals(strBhi, TTConst.TRACK_TYPE_AUTO)) {
                List<List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby>> listWie = fbyVar2.wie();
                if (listWie == null || listWie.size() <= 0) {
                    zEquals = false;
                    break;
                }
                Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby>> it = listWie.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        zEquals = false;
                        break;
                    }
                    if (zb(it.next())) {
                        zEquals = true;
                        break;
                    }
                }
            }
            ycx ycxVar = new ycx();
            if (!zEquals) {
                fFby = ((Float) arrayList3.get(i4)).floatValue();
            }
            ycxVar.ycx = fFby;
            ycxVar.zb = !zEquals;
            if (zEquals) {
                fMax = ((Float) arrayList3.get(i4)).floatValue();
            }
            ycxVar.sya = fMax;
            arrayList4.add(ycxVar);
            i4++;
        }
        ycx(arrayList4, f, arrayList2);
        List<ycx> listYcx = jc.ycx(f, arrayList4);
        float f3 = 0.0f;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            f3 += listYcx.get(i5).ycx;
            if (((Float) arrayList3.get(i5)).floatValue() != listYcx.get(i5).ycx) {
                dj((com.bytedance.sdk.component.adexpress.dynamic.dj.fby) arrayList2.get(i5));
            }
        }
        int size3 = arrayList2.size();
        int i6 = 0;
        boolean z = false;
        int i7 = 0;
        while (i7 < size3) {
            Object obj3 = arrayList2.get(i7);
            i7++;
            i6++;
            if (!zb((com.bytedance.sdk.component.adexpress.dynamic.dj.fby) obj3)) {
                z = false;
                break;
            }
            if (i6 == arrayList2.size()) {
                z = true;
            }
        }
        fMax = z ? f2 : 0.0f;
        ArrayList arrayList5 = new ArrayList();
        for (int i8 = 0; i8 < arrayList2.size(); i8++) {
            com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar3 = (com.bytedance.sdk.component.adexpress.dynamic.dj.fby) arrayList2.get(i8);
            sya syaVarSya = sya(fbyVar3, listYcx.get(i8).ycx, f2);
            if (!zb(fbyVar3)) {
                fMax = Math.max(fMax, syaVarSya.zb);
            }
            arrayList5.add(syaVarSya);
        }
        ArrayList arrayList6 = new ArrayList();
        int size4 = arrayList5.size();
        int i9 = 0;
        while (i9 < size4) {
            Object obj4 = arrayList5.get(i9);
            i9++;
            arrayList6.add(Float.valueOf(((sya) obj4).zb));
        }
        if (!z) {
            for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar4 = (com.bytedance.sdk.component.adexpress.dynamic.dj.fby) arrayList2.get(i10);
                if (zb(fbyVar4) && ((Float) arrayList6.get(i10)).floatValue() != fMax) {
                    dj(fbyVar4);
                    sya(fbyVar4, listYcx.get(i10).ycx, fMax);
                }
            }
        }
        syaVar.ycx = f3;
        syaVar.zb = fMax;
        return syaVar;
    }

    private boolean zb(List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> list) {
        List<List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby>> listWie;
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> it = list.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().jc().lud().bhi(), "flex")) {
                return true;
            }
        }
        while (true) {
            boolean z = false;
            for (com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar : list) {
                if (TextUtils.equals(fbyVar.jc().lud().bhi(), TTConst.TRACK_TYPE_AUTO) && (listWie = fbyVar.wie()) != null) {
                    Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby>> it2 = listWie.iterator();
                    int i2 = 0;
                    while (true) {
                        if (it2.hasNext()) {
                            List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> next = it2.next();
                            i2++;
                            if (zb(next)) {
                                if (i2 == next.size()) {
                                    z = true;
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            return z;
        }
    }

    public sya dj(com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar, float f, float f2) {
        float fMin;
        float f3;
        float f4;
        sya syaVar = new sya();
        float f5 = 0.0f;
        if (f2 <= 0.0f || f <= 0.0f) {
            syaVar.ycx = 0.0f;
            syaVar.zb = 0.0f;
            return syaVar;
        }
        if (fbyVar.pmi()) {
            return ycx(fbyVar, f, f2);
        }
        float fFby = fbyVar.fby();
        float fJw = fbyVar.jw();
        float fSyc = fbyVar.syc();
        float fDy = fbyVar.dy();
        com.bytedance.sdk.component.adexpress.dynamic.dj.lt ltVarLud = fbyVar.jc().lud();
        String strBhi = ltVarLud.bhi();
        String strTru = ltVarLud.tru();
        float fMin2 = ((TextUtils.equals(strBhi, "flex") || TextUtils.equals(strBhi, TTConst.TRACK_TYPE_AUTO)) ? f : Math.min(fFby, f)) - fSyc;
        if (TextUtils.equals(strTru, "scale")) {
            fMin = Math.round(fMin2 / fJw) + fDy;
            if (fMin > f2) {
                fMin2 = Math.round((f2 - fDy) * fJw);
            }
        } else {
            fMin = (TextUtils.equals(strTru, TTConst.TRACK_TYPE_AUTO) || TextUtils.equals(strTru, "flex")) ? f2 : Math.min(fJw, f2);
        }
        float f6 = fMin - fDy;
        List<List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby>> listWie = fbyVar.wie();
        float fMax = 0.0f;
        float fMax2 = 0.0f;
        for (List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> list : listWie) {
            float f7 = f5;
            float f8 = fSyc;
            sya syaVarZb = zb(list, fMin2, f6);
            if (zb(list)) {
                f4 = f7 + 1.0f;
            } else {
                fMax = Math.max(fMax, syaVarZb.ycx);
                f4 = f7;
            }
            float f9 = f4;
            float f10 = fMin2;
            fMax2 = fbyVar.jc().zb().equals("carousel") ? Math.max(fbyVar.jw(), syaVarZb.zb) : fMax2 + syaVarZb.zb;
            fSyc = f8;
            f5 = f9;
            fMin2 = f10;
        }
        float f11 = f5;
        float f12 = fMin2;
        float f13 = fSyc;
        if (!TextUtils.equals(strBhi, TTConst.TRACK_TYPE_AUTO)) {
            f3 = f12;
        } else if (f11 == listWie.size()) {
            f3 = f;
        } else {
            for (List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> list2 : listWie) {
                sya(list2);
                zb(list2, fMax, f6);
            }
            f3 = fMax;
        }
        if (TextUtils.equals(strTru, TTConst.TRACK_TYPE_AUTO)) {
            if (fMax2 <= f2) {
                f6 = fMax2;
            } else {
                ycx(listWie, f3, f6);
            }
        } else if ((TextUtils.equals(strTru, "fixed") || TextUtils.equals(strTru, "flex")) && f6 < fMax2) {
            ycx(listWie, f3, f6);
        }
        syaVar.ycx = Math.min(f3 + f13, f);
        syaVar.zb = Math.min(f6 + fDy, f2);
        return syaVar;
    }

    public sya ycx(com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar, float f, float f2) {
        float f3;
        if (TextUtils.isEmpty(fbyVar.jc().sya()) && fbyVar.jc().lud().giw() == null) {
            return new sya(0.0f, 0.0f);
        }
        if (k5c.w(fbyVar, "creative-playable-bait")) {
            return new sya(0.0f, 0.0f);
        }
        float fFby = fbyVar.fby();
        float fJw = fbyVar.jw();
        com.bytedance.sdk.component.adexpress.dynamic.dj.lt ltVarLud = fbyVar.jc().lud();
        String strBhi = ltVarLud.bhi();
        String strTru = ltVarLud.tru();
        float fRy = fbyVar.ry();
        float fXkz = fbyVar.xkz();
        float fSyc = fbyVar.syc();
        float fDy = fbyVar.dy();
        if (TextUtils.equals(strBhi, "fixed")) {
            f = Math.min(fFby, f);
            if (TextUtils.equals(strTru, TTConst.TRACK_TYPE_AUTO)) {
                f3 = zb(fbyVar, f - fSyc, f2 - fDy).zb;
                fJw = f3 + fDy;
            }
        } else if (TextUtils.equals(strBhi, TTConst.TRACK_TYPE_AUTO)) {
            sya syaVarZb = zb(fbyVar, f - fSyc, f2 - fDy);
            f = syaVarZb.ycx + fSyc;
            if (TextUtils.equals(strTru, TTConst.TRACK_TYPE_AUTO)) {
                f3 = syaVarZb.zb;
                fJw = f3 + fDy;
            }
        } else if (!TextUtils.equals(strBhi, "flex")) {
            f = fFby;
        } else if (TextUtils.equals(strTru, TTConst.TRACK_TYPE_AUTO)) {
            f3 = zb(fbyVar, f - fSyc, f2 - fDy).zb;
            fJw = f3 + fDy;
        }
        if (TextUtils.equals(strTru, "scale")) {
            float fRound = Math.round((f - fRy) / fJw) + fXkz;
            if (fRound > f2) {
                f = Math.round((f2 - fXkz) * fJw) + fRy;
            } else {
                f2 = fRound;
            }
        } else if (TextUtils.equals(strTru, "fixed")) {
            f2 = Math.min(fJw + fXkz, f2);
        } else if (!TextUtils.equals(strTru, "flex")) {
            f2 = fJw;
        }
        sya syaVar = new sya();
        syaVar.ycx = f;
        syaVar.zb = f2;
        return syaVar;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class sya {
        float ycx;
        float zb;

        public sya(float f, float f2) {
            this.ycx = f;
            this.zb = f2;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("UnitSize{width=");
            sb.append(this.ycx);
            sb.append(", height=");
            return ij6.p(sb, this.zb, '}');
        }

        public sya() {
        }
    }

    private String lud(com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar) {
        return fbyVar.sya();
    }

    public sya zb(com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar, float f, float f2) {
        sya syaVar = new sya();
        if (fbyVar.jc().lud() == null) {
            return syaVar;
        }
        sya syaVarLud = lud(fbyVar, f, f2);
        float f3 = syaVarLud.ycx;
        float f4 = syaVarLud.zb;
        syaVar.ycx = Math.min(f3, f);
        syaVar.zb = Math.min(f4, f2);
        return syaVar;
    }

    private sya zb(List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> list, float f, float f2) {
        sya syaVarYcx = ycx(list);
        if (syaVarYcx != null && (syaVarYcx.ycx != 0.0f || syaVarYcx.zb != 0.0f)) {
            return syaVarYcx;
        }
        sya syaVarSya = sya(list, f, f2);
        ycx(list, syaVarSya);
        return syaVarSya;
    }

    private boolean zb(com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar) {
        if (fbyVar == null) {
            return false;
        }
        if (TextUtils.equals(fbyVar.jc().lud().tru(), "flex")) {
            return true;
        }
        return sya(fbyVar);
    }

    private sya ycx(String str, C0062zb c0062zb, boolean z, boolean z2, int i2, com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar) {
        return ea.ycx(str, fbyVar.jc().zb(), C0062zb.ycx(c0062zb).toString(), z, z2, i2, fbyVar, this.lud, this.lt, this.ul, this.fby, this.jw);
    }

    private void ycx(List<List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby>> list, float f, float f2) {
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby>> it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (ycx(it.next(), false)) {
                z = true;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> list2 : list) {
            ycx ycxVar = new ycx();
            boolean zYcx = ycx(list2, !z);
            ycxVar.ycx = zYcx ? 1.0f : zb(list2, f, f2).zb;
            ycxVar.zb = !zYcx;
            arrayList.add(ycxVar);
        }
        List<ycx> listYcx = jc.ycx(f2, arrayList);
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (((ycx) arrayList.get(i2)).ycx != listYcx.get(i2).ycx) {
                List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> list3 = list.get(i2);
                sya(list3);
                zb(list3, f, listYcx.get(i2).ycx);
            }
        }
    }

    private boolean ycx(List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> list, boolean z) {
        for (com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar : list) {
            com.bytedance.sdk.component.adexpress.dynamic.dj.lt ltVarLud = fbyVar.jc().lud();
            String strTru = ltVarLud.tru();
            if (TextUtils.equals(strTru, "flex") || (z && ((TextUtils.equals(ltVarLud.bhi(), "flex") && TextUtils.equals(ltVarLud.tru(), "scale") && com.bytedance.sdk.component.adexpress.dynamic.dj.lud.ycx.get(fbyVar.jc().zb()).intValue() == 7) || TextUtils.equals(strTru, "flex")))) {
                return true;
            }
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> it = list.iterator();
        while (it.hasNext()) {
            if (sya(it.next())) {
                return true;
            }
        }
        return false;
    }

    private void ycx(List<ycx> list, float f, List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> list2) {
        float f2 = 0.0f;
        for (ycx ycxVar : list) {
            if (ycxVar.zb) {
                f2 += ycxVar.ycx;
            }
        }
        if (f2 > f) {
            int i2 = 0;
            for (int i3 = 0; i3 < list2.size(); i3++) {
                if (list.get(i3).zb && list2.get(i3).wwx()) {
                    i2++;
                }
            }
            if (i2 > 0) {
                float fCeil = (float) (Math.ceil(((f2 - f) / i2) * 1000.0f) / 1000.0d);
                for (int i4 = 0; i4 < list2.size(); i4++) {
                    ycx ycxVar2 = list.get(i4);
                    if (ycxVar2.zb && list2.get(i4).wwx()) {
                        ycxVar2.ycx -= fCeil;
                    }
                }
            }
        }
    }

    public void ycx() {
        this.sya.clear();
        this.ycx.clear();
        this.zb.clear();
    }

    public sya ycx(com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar) {
        return this.ycx.get(lud(fbyVar));
    }

    public sya ycx(List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> list) {
        return this.zb.get(dj(list));
    }

    private void ycx(com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar, sya syaVar) {
        this.ycx.put(lud(fbyVar), syaVar);
    }

    private void ycx(List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> list, sya syaVar) {
        this.zb.put(dj(list), syaVar);
    }

    private void dj(com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar) {
        this.ycx.remove(lud(fbyVar));
        List<List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby>> listWie = fbyVar.wie();
        if (listWie == null || listWie.size() <= 0) {
            return;
        }
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby>> it = listWie.iterator();
        while (it.hasNext()) {
            sya(it.next());
        }
    }

    private String dj(List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            String strSya = list.get(i2).sya();
            if (i2 < list.size() - 1) {
                sb.append(strSya);
                sb.append("-");
            } else {
                sb.append(strSya);
            }
        }
        return sb.toString();
    }

    public sya sya(com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar, float f, float f2) {
        if (fbyVar == null) {
            return null;
        }
        sya syaVarYcx = ycx(fbyVar);
        if (syaVarYcx != null && (syaVarYcx.ycx != 0.0f || syaVarYcx.zb != 0.0f)) {
            return syaVarYcx;
        }
        sya syaVarDj = dj(fbyVar, f, f2);
        ycx(fbyVar, syaVarDj);
        return syaVarDj;
    }

    private boolean sya(com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar) {
        List<List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby>> listWie;
        if (!fbyVar.pmi() && TextUtils.equals(fbyVar.jc().lud().tru(), TTConst.TRACK_TYPE_AUTO) && (listWie = fbyVar.wie()) != null && listWie.size() > 0) {
            if (listWie.size() == 1) {
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> it = listWie.get(0).iterator();
                while (it.hasNext()) {
                    if (!zb(it.next())) {
                        return false;
                    }
                }
                return true;
            }
            Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby>> it2 = listWie.iterator();
            while (it2.hasNext()) {
                if (ycx(it2.next(), true)) {
                    return true;
                }
            }
        }
        return false;
    }

    private void sya(List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.zb.remove(dj(list));
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> it = list.iterator();
        while (it.hasNext()) {
            dj(it.next());
        }
    }
}
