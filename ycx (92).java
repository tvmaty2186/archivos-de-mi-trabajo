package com.bytedance.sdk.openadsdk.core.sya;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.component.reward.sya.fby;
import com.bytedance.sdk.openadsdk.core.jc.jw;
import com.bytedance.sdk.openadsdk.core.jc.thx;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.dy;
import com.bytedance.sdk.openadsdk.core.model.htf;
import com.bytedance.sdk.openadsdk.core.model.ok;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.yzp;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.wie;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx extends zb {
    private boolean ifb;
    private boolean kgy;
    private WeakReference<InterfaceC0116ycx> rmy;
    private boolean sya;
    private boolean ycx;
    private int yzp;
    private boolean zb;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.sya.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface InterfaceC0116ycx {
        long getVideoProgress();
    }

    public ycx(@NonNull Context context, @NonNull tn tnVar, @NonNull String str, int i2) {
        super(context, tnVar, str, i2);
        this.ycx = true;
        this.zb = false;
        this.sya = false;
        this.kgy = false;
        this.ifb = true;
    }

    private boolean dj(View view) {
        if (view == null) {
            return false;
        }
        if ((view instanceof com.bytedance.sdk.openadsdk.core.syc.zb.lt) || view.getId() == wie.skm || view.getId() == wie.dc || view.getId() == wie.sz || view.getId() == wie.yi || view.getId() == wie.xym || view.getId() == 520093726 || view.getId() == wie.bah) {
            return true;
        }
        if (view instanceof ViewGroup) {
            int i2 = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i2 >= viewGroup.getChildCount()) {
                    break;
                }
                if (dj(viewGroup.getChildAt(i2))) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    private boolean fby() {
        return this instanceof jw;
    }

    private boolean jw() {
        tn tnVar = ((zb) this).lt;
        if (tnVar == null || fby()) {
            return false;
        }
        if (tnVar.pk() != 5 && tnVar.pk() != 15) {
            return false;
        }
        if (this.yzp == 0) {
            this.yzp = tnVar.an();
        }
        zb();
        ycx();
        sya();
        if (this.yzp == 5 && ul() && ycx() && !zb() && !sya()) {
            return false;
        }
        int i2 = this.yzp;
        return i2 == 1 || i2 == 2 || i2 == 5;
    }

    private boolean ul() {
        tn tnVar = ((zb) this).lt;
        return tn.lud(tnVar) && tnVar.xf() == 1;
    }

    private String zb(String str) {
        str.getClass();
        switch (str) {
            case "banner_ad":
                return "banner_call";
            case "open_ad":
                return "open_ad";
            case "embeded_ad":
                return "feed_call";
            case "interaction":
                return "interaction_call";
            case "slide_banner_ad":
                return "banner_call";
            default:
                return "";
        }
    }

    public void lud(boolean z) {
        this.kgy = z;
    }

    public void sya(boolean z) {
        this.zb = z;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x022a  */
    /* JADX WARN: Code duplicated, block: B:175:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:188:0x032d  */
    /* JADX WARN: Code duplicated, block: B:190:0x0331  */
    /* JADX WARN: Code duplicated, block: B:194:0x0339  */
    /* JADX WARN: Code duplicated, block: B:196:0x0341  */
    /* JADX WARN: Code duplicated, block: B:198:0x0346  */
    /* JADX WARN: Code duplicated, block: B:201:0x0350  */
    /* JADX WARN: Code duplicated, block: B:205:0x035a  */
    /* JADX WARN: Code duplicated, block: B:207:0x035e A[Catch: Exception -> 0x0358, TryCatch #0 {Exception -> 0x0358, blocks: (B:202:0x0353, B:207:0x035e, B:209:0x0367, B:213:0x0373, B:211:0x036b), top: B:238:0x0353 }] */
    /* JADX WARN: Code duplicated, block: B:211:0x036b A[Catch: Exception -> 0x0358, TryCatch #0 {Exception -> 0x0358, blocks: (B:202:0x0353, B:207:0x035e, B:209:0x0367, B:213:0x0373, B:211:0x036b), top: B:238:0x0353 }] */
    /* JADX WARN: Code duplicated, block: B:217:0x0384  */
    /* JADX WARN: Code duplicated, block: B:219:0x038a  */
    /* JADX WARN: Code duplicated, block: B:220:0x038e  */
    /* JADX WARN: Code duplicated, block: B:223:0x0396  */
    /* JADX WARN: Code duplicated, block: B:226:0x039d  */
    /* JADX WARN: Code duplicated, block: B:229:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:231:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:232:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:65:0x0112  */
    @Override // com.bytedance.sdk.openadsdk.core.sya.zb, com.bytedance.sdk.openadsdk.core.sya.sya
    public void ycx(View view, float f, float f2, float f3, float f4, SparseArray<sya.ycx> sparseArray, boolean z) {
        String str;
        com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
        JSONObject jSONObject;
        boolean z2;
        int i2;
        JSONObject jSONObject2;
        View view2;
        int i3;
        Object tag;
        Activity activityYcx;
        Context context;
        boolean z3;
        int i4;
        String strKh;
        dy dyVar;
        if (ycx(view, 2, f, f2, f3, f4, sparseArray, z)) {
            return;
        }
        tn tnVar = ((zb) this).lt;
        tnVar.syc(true);
        tnVar.goq();
        if (!tnVar.thx()) {
            tnVar.dj(true);
        }
        if (tn.lud(tnVar)) {
            if (!fby.ycx(tnVar) || (dyVar = ((zb) this).lud) == null) {
                com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar, ((zb) this).ul, tnVar.eu());
            } else if (this.ifb) {
                com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar, ((zb) this).ul, dyVar.wie);
            }
        }
        if (this.ry != null) {
            if (this.dy == null) {
                this.dy = new HashMap();
            }
            this.dy.put("duration", Long.valueOf(this.ry.lt()));
        }
        int iDu = tnVar.du();
        tnVar.mp(0);
        com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya syaVar = this.syc;
        if (syaVar != null) {
            syaVar.ycx(iDu > 0 ? iDu : 0);
        }
        Map<String, Object> map = this.dy;
        if (map != null) {
            map.remove("dsp_click_type");
            this.dy.remove("click_probability_jump");
            this.dy.remove("auto_click");
        }
        boolean zWnd = tnVar.wnd();
        if (iDu > 0) {
            if (this.dy == null) {
                this.dy = new HashMap();
            }
            if (zWnd && iDu < 11) {
                this.dy.put("dsp_click_type", Integer.valueOf(iDu));
            }
            if (iDu >= 11 && tnVar.mm() == 0) {
                this.dy.put("click_probability_jump", Integer.valueOf(com.bytedance.sdk.openadsdk.core.model.jw.ycx(iDu)));
            }
        }
        com.bytedance.sdk.openadsdk.core.model.dj djVarQye = tnVar.qye();
        if (zWnd || djVarQye != null) {
            WeakReference<InterfaceC0116ycx> weakReference = this.rmy;
            long videoProgress = (weakReference == null || weakReference.get() == null) ? 0L : this.rmy.get().getVideoProgress();
            if (!zWnd && djVarQye != null && (djVarYcx = djVarQye.ycx()) != null) {
                djVarYcx.ul(videoProgress);
            }
            if (zWnd) {
                if (view != null) {
                    Object tag2 = view.getTag(570425345);
                    if (tag2 instanceof String) {
                        str = (String) tag2;
                    } else {
                        str = "VAST_ACTION_BUTTON";
                    }
                } else {
                    str = "VAST_ACTION_BUTTON";
                }
                com.bytedance.sdk.openadsdk.core.xkz.ycx ycxVarRg = tnVar.rg();
                if (ycxVarRg != null) {
                    ycxVarRg.lud(str);
                    if (!TextUtils.isEmpty(str)) {
                        ycx(str);
                    }
                    if ("VAST_ICON".equals(str)) {
                        com.bytedance.sdk.openadsdk.core.xkz.zb zbVarZb = ycxVarRg.zb();
                        if (zbVarZb != null) {
                            zbVarZb.ycx(videoProgress);
                        }
                    } else if ("VAST_END_CARD".equals(str)) {
                        com.bytedance.sdk.openadsdk.core.xkz.sya syaVarSya = ycxVarRg.sya();
                        if (syaVarSya != null) {
                            syaVarSya.ycx(videoProgress);
                        }
                    } else {
                        com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx2 = ycxVarRg.ycx();
                        if (djVarYcx2 != null) {
                            djVarYcx2.ul(videoProgress);
                        }
                    }
                }
            }
        }
        if (jw() && dj(view) && !this.sya) {
            super.ycx(view, f, f2, f3, f4, sparseArray, z);
            return;
        }
        if (((zb) this).dj == null) {
            ((zb) this).dj = pmi.ycx();
        }
        if (((zb) this).dj != null && ycx(view, z)) {
            JSONObject jSONObjectYcx = thx.ycx(view);
            dy dyVar2 = ((zb) this).lud;
            if (dyVar2 != null) {
                int i5 = dyVar2.fby;
                JSONObject jSONObject3 = dyVar2.jw;
                JSONObject jSONObject4 = dyVar2.ry;
                i2 = i5;
                z2 = dyVar2.xkz;
                jSONObject = jSONObject3;
                jSONObject2 = jSONObject4;
            } else {
                jSONObject = jSONObjectYcx;
                z2 = false;
                i2 = -1;
                jSONObject2 = null;
            }
            long j = this.dv;
            long j2 = this.oty;
            WeakReference<View> weakReference2 = this.jw;
            ok okVarYcx = ycx(f, f2, f3, f4, sparseArray, j, j2, weakReference2 == null ? dj() : weakReference2.get(), lud(), dc.jw(((zb) this).dj), dc.ea(((zb) this).dj), dc.jc(((zb) this).dj), i2, jSONObject, jSONObject2);
            this.jc = okVarYcx;
            if (z2) {
                com.bytedance.sdk.openadsdk.dj.sya.ycx("click", tnVar, okVarYcx, ((zb) this).ul, true, this.dy, z ? 1 : 2);
                return;
            }
            int iLiq = tnVar.liq();
            if (iLiq == 2 || iLiq == 3) {
                view2 = view;
                if (iLiq == 3) {
                    strKh = tnVar.kh();
                    if (!TextUtils.isEmpty(strKh) || !strKh.contains("play.google.com/store")) {
                        if (this.ok == null || this.zb) {
                            ok okVar = this.jc;
                            String str2 = ((zb) this).ul;
                            Map<String, Object> map2 = this.dy;
                            if (z) {
                                i3 = 1;
                            } else {
                                i3 = 2;
                            }
                            com.bytedance.sdk.openadsdk.dj.sya.ycx("click_button", tnVar, okVar, str2, true, map2, i3);
                        }
                        if (view2 != null) {
                            try {
                                tag = view2.getTag(520093762);
                            } catch (Exception e) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V7ymZCq99wo5PxQ==", "eOIklgife8KBXt5LiT2pO0/rI5AR", "VOAOmQq/Yg==", 297);
                            }
                        } else {
                            tag = null;
                        }
                        if ((view2 == null && (view2.getId() == 520093726 || (view2 instanceof com.bytedance.sdk.openadsdk.core.syc.zb.lt))) || Boolean.TRUE.equals(tag)) {
                            yzp.ycx(true);
                        }
                        activityYcx = view2 != null ? com.bytedance.sdk.component.utils.zb.ycx(view2) : null;
                        if (activityYcx == null) {
                            context = ((zb) this).dj;
                        } else {
                            context = activityYcx;
                        }
                        if (htf.sya(tnVar) || !this.kgy) {
                            boolean zYcx = yzp.ycx(context, tnVar, this.fby, this.ok, this.wie, ((zb) this).ul, this.syc, true, iDu);
                            tnVar.lt(SystemClock.elapsedRealtime());
                            yzp.ycx(false);
                            z3 = zYcx;
                        } else {
                            z3 = false;
                        }
                        if (this.ycx) {
                            ok okVar2 = this.jc;
                            String str3 = ((zb) this).ul;
                            Map<String, Object> map3 = this.dy;
                            if (z) {
                                i4 = 1;
                            } else {
                                i4 = 2;
                            }
                            com.bytedance.sdk.openadsdk.dj.sya.ycx("click", tnVar, okVar2, str3, z3, map3, i4);
                        }
                    } else if (!com.bytedance.sdk.openadsdk.thx.ycx.ycx.zb.ycx(((zb) this).dj, strKh, strKh.substring(strKh.indexOf("?id=") + 4), ((zb) this).ul, tnVar)) {
                        if (this.ok == null) {
                            ok okVar3 = this.jc;
                            String str4 = ((zb) this).ul;
                            Map<String, Object> map4 = this.dy;
                            if (z) {
                                i3 = 1;
                            } else {
                                i3 = 2;
                            }
                            com.bytedance.sdk.openadsdk.dj.sya.ycx("click_button", tnVar, okVar3, str4, true, map4, i3);
                        } else {
                            ok okVar4 = this.jc;
                            String str5 = ((zb) this).ul;
                            Map<String, Object> map5 = this.dy;
                            if (z) {
                                i3 = 1;
                            } else {
                                i3 = 2;
                            }
                            com.bytedance.sdk.openadsdk.dj.sya.ycx("click_button", tnVar, okVar4, str5, true, map5, i3);
                        }
                        if (view2 != null) {
                            tag = view2.getTag(520093762);
                        } else {
                            tag = null;
                        }
                        if (view2 == null) {
                            yzp.ycx(true);
                        } else {
                            yzp.ycx(true);
                        }
                        if (view2 != null) {
                        }
                        if (activityYcx == null) {
                            context = ((zb) this).dj;
                        } else {
                            context = activityYcx;
                        }
                        if (htf.sya(tnVar)) {
                            boolean zYcx2 = yzp.ycx(context, tnVar, this.fby, this.ok, this.wie, ((zb) this).ul, this.syc, true, iDu);
                            tnVar.lt(SystemClock.elapsedRealtime());
                            yzp.ycx(false);
                            z3 = zYcx2;
                        } else {
                            boolean zYcx3 = yzp.ycx(context, tnVar, this.fby, this.ok, this.wie, ((zb) this).ul, this.syc, true, iDu);
                            tnVar.lt(SystemClock.elapsedRealtime());
                            yzp.ycx(false);
                            z3 = zYcx3;
                        }
                        if (this.ycx) {
                            ok okVar5 = this.jc;
                            String str6 = ((zb) this).ul;
                            Map<String, Object> map6 = this.dy;
                            if (z) {
                                i4 = 1;
                            } else {
                                i4 = 2;
                            }
                            com.bytedance.sdk.openadsdk.dj.sya.ycx("click", tnVar, okVar5, str6, z3, map6, i4);
                        }
                    } else if (this.ycx) {
                        com.bytedance.sdk.openadsdk.dj.sya.ycx("click", tnVar, this.jc, ((zb) this).ul, true, this.dy, z ? 1 : 2);
                    }
                } else {
                    if (this.ok == null) {
                        ok okVar6 = this.jc;
                        String str7 = ((zb) this).ul;
                        Map<String, Object> map7 = this.dy;
                        if (z) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        com.bytedance.sdk.openadsdk.dj.sya.ycx("click_button", tnVar, okVar6, str7, true, map7, i3);
                    } else {
                        ok okVar7 = this.jc;
                        String str8 = ((zb) this).ul;
                        Map<String, Object> map8 = this.dy;
                        if (z) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        com.bytedance.sdk.openadsdk.dj.sya.ycx("click_button", tnVar, okVar7, str8, true, map8, i3);
                    }
                    if (view2 != null) {
                        tag = view2.getTag(520093762);
                    } else {
                        tag = null;
                    }
                    if (view2 == null) {
                        yzp.ycx(true);
                    } else {
                        yzp.ycx(true);
                    }
                    if (view2 != null) {
                    }
                    if (activityYcx == null) {
                        context = ((zb) this).dj;
                    } else {
                        context = activityYcx;
                    }
                    if (htf.sya(tnVar)) {
                        boolean zYcx4 = yzp.ycx(context, tnVar, this.fby, this.ok, this.wie, ((zb) this).ul, this.syc, true, iDu);
                        tnVar.lt(SystemClock.elapsedRealtime());
                        yzp.ycx(false);
                        z3 = zYcx4;
                    } else {
                        boolean zYcx5 = yzp.ycx(context, tnVar, this.fby, this.ok, this.wie, ((zb) this).ul, this.syc, true, iDu);
                        tnVar.lt(SystemClock.elapsedRealtime());
                        yzp.ycx(false);
                        z3 = zYcx5;
                    }
                    if (this.ycx) {
                        ok okVar8 = this.jc;
                        String str9 = ((zb) this).ul;
                        Map<String, Object> map9 = this.dy;
                        if (z) {
                            i4 = 1;
                        } else {
                            i4 = 2;
                        }
                        com.bytedance.sdk.openadsdk.dj.sya.ycx("click", tnVar, okVar8, str9, z3, map9, i4);
                    }
                }
            } else if (iLiq != 4) {
                if (iLiq == 5) {
                    String strZb = zb(((zb) this).ul);
                    if (!TextUtils.isEmpty(strZb)) {
                        com.bytedance.sdk.openadsdk.dj.sya.ycx("click_call", tnVar, this.jc, strZb, true, this.dy, z ? 1 : 2);
                    }
                    com.bytedance.sdk.openadsdk.dj.sya.ycx("click", tnVar, this.jc, ((zb) this).ul, oby.zb(view.getContext(), tnVar.pyn()), this.dy, z ? 1 : 2);
                    view2 = view;
                } else if (iLiq != 8) {
                    view2 = view;
                    iLiq = -1;
                } else {
                    view2 = view;
                    if (iLiq == 3) {
                        strKh = tnVar.kh();
                        if (!TextUtils.isEmpty(strKh)) {
                            if (this.ok == null) {
                                ok okVar9 = this.jc;
                                String str10 = ((zb) this).ul;
                                Map<String, Object> map10 = this.dy;
                                if (z) {
                                    i3 = 1;
                                } else {
                                    i3 = 2;
                                }
                                com.bytedance.sdk.openadsdk.dj.sya.ycx("click_button", tnVar, okVar9, str10, true, map10, i3);
                            } else {
                                ok okVar10 = this.jc;
                                String str11 = ((zb) this).ul;
                                Map<String, Object> map11 = this.dy;
                                if (z) {
                                    i3 = 1;
                                } else {
                                    i3 = 2;
                                }
                                com.bytedance.sdk.openadsdk.dj.sya.ycx("click_button", tnVar, okVar10, str11, true, map11, i3);
                            }
                            if (view2 != null) {
                                tag = view2.getTag(520093762);
                            } else {
                                tag = null;
                            }
                            if (view2 == null) {
                                yzp.ycx(true);
                            } else {
                                yzp.ycx(true);
                            }
                            if (view2 != null) {
                            }
                            if (activityYcx == null) {
                                context = ((zb) this).dj;
                            } else {
                                context = activityYcx;
                            }
                            if (htf.sya(tnVar)) {
                                boolean zYcx6 = yzp.ycx(context, tnVar, this.fby, this.ok, this.wie, ((zb) this).ul, this.syc, true, iDu);
                                tnVar.lt(SystemClock.elapsedRealtime());
                                yzp.ycx(false);
                                z3 = zYcx6;
                            } else {
                                boolean zYcx7 = yzp.ycx(context, tnVar, this.fby, this.ok, this.wie, ((zb) this).ul, this.syc, true, iDu);
                                tnVar.lt(SystemClock.elapsedRealtime());
                                yzp.ycx(false);
                                z3 = zYcx7;
                            }
                            if (this.ycx) {
                                ok okVar11 = this.jc;
                                String str12 = ((zb) this).ul;
                                Map<String, Object> map12 = this.dy;
                                if (z) {
                                    i4 = 1;
                                } else {
                                    i4 = 2;
                                }
                                com.bytedance.sdk.openadsdk.dj.sya.ycx("click", tnVar, okVar11, str12, z3, map12, i4);
                            }
                        } else {
                            if (this.ok == null) {
                                ok okVar12 = this.jc;
                                String str13 = ((zb) this).ul;
                                Map<String, Object> map13 = this.dy;
                                if (z) {
                                    i3 = 1;
                                } else {
                                    i3 = 2;
                                }
                                com.bytedance.sdk.openadsdk.dj.sya.ycx("click_button", tnVar, okVar12, str13, true, map13, i3);
                            } else {
                                ok okVar13 = this.jc;
                                String str14 = ((zb) this).ul;
                                Map<String, Object> map14 = this.dy;
                                if (z) {
                                    i3 = 1;
                                } else {
                                    i3 = 2;
                                }
                                com.bytedance.sdk.openadsdk.dj.sya.ycx("click_button", tnVar, okVar13, str14, true, map14, i3);
                            }
                            if (view2 != null) {
                                tag = view2.getTag(520093762);
                            } else {
                                tag = null;
                            }
                            if (view2 == null) {
                                yzp.ycx(true);
                            } else {
                                yzp.ycx(true);
                            }
                            if (view2 != null) {
                            }
                            if (activityYcx == null) {
                                context = ((zb) this).dj;
                            } else {
                                context = activityYcx;
                            }
                            if (htf.sya(tnVar)) {
                                boolean zYcx8 = yzp.ycx(context, tnVar, this.fby, this.ok, this.wie, ((zb) this).ul, this.syc, true, iDu);
                                tnVar.lt(SystemClock.elapsedRealtime());
                                yzp.ycx(false);
                                z3 = zYcx8;
                            } else {
                                boolean zYcx9 = yzp.ycx(context, tnVar, this.fby, this.ok, this.wie, ((zb) this).ul, this.syc, true, iDu);
                                tnVar.lt(SystemClock.elapsedRealtime());
                                yzp.ycx(false);
                                z3 = zYcx9;
                            }
                            if (this.ycx) {
                                ok okVar14 = this.jc;
                                String str15 = ((zb) this).ul;
                                Map<String, Object> map15 = this.dy;
                                if (z) {
                                    i4 = 1;
                                } else {
                                    i4 = 2;
                                }
                                com.bytedance.sdk.openadsdk.dj.sya.ycx("click", tnVar, okVar14, str15, z3, map15, i4);
                            }
                        }
                    } else {
                        if (this.ok == null) {
                            ok okVar15 = this.jc;
                            String str16 = ((zb) this).ul;
                            Map<String, Object> map16 = this.dy;
                            if (z) {
                                i3 = 1;
                            } else {
                                i3 = 2;
                            }
                            com.bytedance.sdk.openadsdk.dj.sya.ycx("click_button", tnVar, okVar15, str16, true, map16, i3);
                        } else {
                            ok okVar16 = this.jc;
                            String str17 = ((zb) this).ul;
                            Map<String, Object> map17 = this.dy;
                            if (z) {
                                i3 = 1;
                            } else {
                                i3 = 2;
                            }
                            com.bytedance.sdk.openadsdk.dj.sya.ycx("click_button", tnVar, okVar16, str17, true, map17, i3);
                        }
                        if (view2 != null) {
                            tag = view2.getTag(520093762);
                        } else {
                            tag = null;
                        }
                        if (view2 == null) {
                            yzp.ycx(true);
                        } else {
                            yzp.ycx(true);
                        }
                        if (view2 != null) {
                        }
                        if (activityYcx == null) {
                            context = ((zb) this).dj;
                        } else {
                            context = activityYcx;
                        }
                        if (htf.sya(tnVar)) {
                            boolean zYcx10 = yzp.ycx(context, tnVar, this.fby, this.ok, this.wie, ((zb) this).ul, this.syc, true, iDu);
                            tnVar.lt(SystemClock.elapsedRealtime());
                            yzp.ycx(false);
                            z3 = zYcx10;
                        } else {
                            boolean zYcx11 = yzp.ycx(context, tnVar, this.fby, this.ok, this.wie, ((zb) this).ul, this.syc, true, iDu);
                            tnVar.lt(SystemClock.elapsedRealtime());
                            yzp.ycx(false);
                            z3 = zYcx11;
                        }
                        if (this.ycx) {
                            ok okVar17 = this.jc;
                            String str18 = ((zb) this).ul;
                            Map<String, Object> map18 = this.dy;
                            if (z) {
                                i4 = 1;
                            } else {
                                i4 = 2;
                            }
                            com.bytedance.sdk.openadsdk.dj.sya.ycx("click", tnVar, okVar17, str18, z3, map18, i4);
                        }
                    }
                }
            } else if (!av.zb(tnVar) || (this.ok == null && this.wie == null)) {
                view2 = view;
                com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya syaVar2 = this.syc;
                if (syaVar2 != null) {
                    syaVar2.ycx(tnVar);
                    Map<String, Object> map19 = this.dy;
                    if (tnVar.thx() && !tnVar.htf()) {
                        map19.put("auto_click", Boolean.TRUE);
                        tnVar.lud(false);
                    }
                    if (this.ycx) {
                        com.bytedance.sdk.openadsdk.dj.sya.ycx("click", tnVar, this.jc, ((zb) this).ul, true, map19, z ? 1 : 2);
                    }
                }
            } else {
                view2 = view;
                activityYcx = view2 != null ? com.bytedance.sdk.component.utils.zb.ycx(view2) : null;
                boolean zYcx12 = yzp.ycx(activityYcx == null ? ((zb) this).dj : activityYcx, tnVar, this.fby, this.ok, this.wie, ((zb) this).ul, this.syc, true, iDu);
                if (this.ycx) {
                    com.bytedance.sdk.openadsdk.dj.sya.ycx("click", tnVar, this.jc, ((zb) this).ul, zYcx12, this.dy, z ? 1 : 2);
                }
            }
            zb.ycx ycxVar = this.ea;
            if (ycxVar != null) {
                ycxVar.ycx(view2, iLiq);
            }
        }
    }

    public boolean sya() {
        return false;
    }

    public void zb(boolean z) {
        this.ifb = z;
    }

    public boolean zb() {
        return false;
    }

    public void dj(boolean z) {
        this.sya = z;
    }

    public void ycx(boolean z) {
        this.ycx = z;
    }

    public boolean ycx() {
        tn tnVar = ((zb) this).lt;
        if (tnVar == null) {
            return true;
        }
        int iZb = pmi.dj().zb(tnVar.ksy());
        int iSya = com.bytedance.sdk.component.utils.pmi.sya(pmi.ycx());
        if (iZb == 1) {
            return oby.dj(iSya);
        }
        if (iZb == 2) {
            return oby.lud(iSya) || oby.dj(iSya) || oby.lt(iSya);
        }
        if (iZb != 3) {
            return iZb != 5 || oby.dj(iSya) || oby.lt(iSya);
        }
        return false;
    }

    public void ycx(InterfaceC0116ycx interfaceC0116ycx) {
        this.rmy = new WeakReference<>(interfaceC0116ycx);
    }

    public void ycx(View view) {
        ycx(view, this.htf, this.thx, this.wwx, this.tn, this.xz, this.rmf);
    }
}
