package com.bytedance.sdk.openadsdk.common;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.bhi;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.common.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface InterfaceC0087ycx {
        void ycx(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar, View view);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface zb {
        void ycx();

        void ycx(boolean z, int i2);
    }

    private static void sya(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        tn tnVar;
        com.bytedance.sdk.openadsdk.core.model.dj djVarQye;
        if (zbVar == null || (tnVar = zbVar.zb) == null || (djVarQye = tnVar.qye()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx = djVarQye.ycx();
        long jRy = zbVar.thx.ry();
        if (zbVar.yi) {
            djVarYcx.fby(jRy);
        } else {
            djVarYcx.jw(jRy);
        }
    }

    public static void ycx(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        if (zbVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.dj.lud.zb.syc.ycx ycxVar = new com.bytedance.sdk.openadsdk.dj.lud.zb.syc.ycx();
        ycxVar.zb(zbVar.thx.ry());
        ycxVar.dj(zbVar.thx.hf());
        ycxVar.sya(zbVar.thx.wie());
        ycxVar.sya(3);
        ycxVar.dj(zbVar.thx.oty());
        ycxVar.ycx(zbVar.thx.zb());
        com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.ycx(zbVar.thx.fby(), ycxVar, zbVar.thx.lud());
        bhi.sya(zbVar.lt);
        zbVar.thx.ycx("skip", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zb(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar, String str, zb zbVar2) {
        if (zbVar.uu instanceof com.bytedance.sdk.openadsdk.activity.single.lud) {
            zbVar2.ycx();
            return true;
        }
        boolean zFby = av.fby(zbVar.zb);
        boolean zLt = av.lt(zbVar.zb);
        boolean zLud = av.lud(zbVar.zb);
        if (!zLt && (!zLud || !zbVar.tn.dj(com.bytedance.sdk.openadsdk.component.reward.ycx.jw.zb))) {
            if (!com.bytedance.sdk.openadsdk.core.model.htf.ycx(zbVar.zb) || zbVar.ry.get()) {
                zbVar.xz.dj(false);
                return false;
            }
            zbVar2.ycx();
            return true;
        }
        if (zFby) {
            zbVar.tn.jw();
        } else {
            View viewJc = zbVar.kgy.jc();
            if (viewJc != null) {
                viewJc.performClick();
            } else {
                zbVar2.ycx();
            }
        }
        return true;
    }

    private static com.bytedance.sdk.openadsdk.component.reward.top.zb sya(final xkz xkzVar) {
        final com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVarYcx = xkzVar.ycx();
        final String strZb = xkzVar.zb();
        final zb zbVarDj = xkzVar.dj();
        final dy dyVarLt = xkzVar.lt();
        final boolean zLud = xkzVar.lud();
        return new com.bytedance.sdk.openadsdk.component.reward.top.zb() { // from class: com.bytedance.sdk.openadsdk.common.ycx.3
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void dj(View view) {
                if (xkzVar.ycx() == null || xkzVar.ul() == null) {
                    return;
                }
                xkzVar.ul().ycx(xkzVar.ycx(), view);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void sya(View view) {
                com.bytedance.sdk.openadsdk.component.reward.view.ea eaVar;
                View viewJc;
                com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = zbVarYcx;
                if (zbVar == null || (eaVar = zbVar.kgy) == null || (viewJc = eaVar.jc()) == null) {
                    return;
                }
                viewJc.performClick();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void ycx(View view) {
                if (ycx.zb(dyVarLt, zbVarYcx, false, strZb)) {
                    return;
                }
                if (zLud && ycx.zb(zbVarYcx, strZb, zbVarDj)) {
                    return;
                }
                ycx.ycx(zbVarYcx);
                ycx.ycx(zbVarYcx, zbVarDj);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void zb(View view) {
                com.bytedance.sdk.openadsdk.component.reward.ycx.dj djVar;
                com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar;
                com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = zbVarYcx;
                if (zbVar2 == null || (djVar = zbVar2.bhi) == null || (zbVar = zbVar2.ur) == null) {
                    return;
                }
                djVar.ycx(zbVar);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void ycx(View view, String str) {
                com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = zbVarYcx;
                if (zbVar == null) {
                    return;
                }
                ycx.ycx(zbVar, zbVar.ur, str);
            }
        };
    }

    public static void ycx(final xkz xkzVar) {
        com.bytedance.sdk.openadsdk.component.reward.view.ea eaVar;
        final com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVarYcx = xkzVar.ycx();
        if (zbVarYcx == null || (eaVar = zbVarYcx.kgy) == null) {
            return;
        }
        final View viewJc = eaVar.jc();
        View viewEa = zbVarYcx.kgy.ea();
        final String strZb = xkzVar.zb();
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.ycx.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ycx.zb(zbVarYcx, viewJc, strZb, xkzVar);
            }
        };
        View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.ycx.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ycx.zb(zbVarYcx, viewJc, strZb, xkzVar);
                com.bytedance.sdk.openadsdk.component.dj.zb.ycx("force_button_tracker", "click", zbVarYcx.zb);
            }
        };
        if (viewJc != null) {
            viewJc.setOnClickListener(onClickListener);
            viewJc.setTag(viewJc.getId(), onClickListener);
        }
        if (viewEa != null) {
            viewEa.setOnClickListener(onClickListener2);
            viewEa.setTag(viewEa.getId(), onClickListener2);
        }
    }

    public static void zb(xkz xkzVar) {
        ycx(xkzVar);
        xkzVar.ycx().xz.ycx(sya(xkzVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zb(dy dyVar, com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar, boolean z, String str) {
        if (dyVar == null) {
            return false;
        }
        if (!dyVar.ycx(av.sya(zbVar.zb), z, null) && (zbVar.uu instanceof com.bytedance.sdk.openadsdk.activity.single.lud)) {
            return ((com.bytedance.sdk.openadsdk.activity.single.lud) zbVar.uu).fby();
        }
        return true;
    }

    private static boolean ycx(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar, View view) {
        if (!zbVar.rmf.htf() || (!zbVar.sg && !zbVar.jw.get())) {
            return false;
        }
        boolean zRy = zbVar.aeu.ry();
        zbVar.rmf.lt(zRy);
        zbVar.kgy.ul(8);
        if (view instanceof com.bytedance.sdk.openadsdk.core.lt.dj) {
            ((com.bytedance.sdk.openadsdk.core.lt.dj) view).setImageResource(com.bytedance.sdk.component.utils.wwx.dj(zbVar.oby, "tt_close_btn"));
        }
        zbVar.nji.sendEmptyMessageDelayed(600, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        return !tn.sya(zbVar.zb) || zRy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zb(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar, View view, String str, xkz xkzVar) {
        if (zbVar == null || view == null || xkzVar == null || ycx(zbVar, view)) {
            return;
        }
        zbVar.rmf.thx();
        zbVar.aeu.ea();
        zbVar.hf.lt();
        dy dyVarLt = xkzVar.lt();
        if (dyVarLt != null && av.dj(zbVar.zb)) {
            boolean zZb = zb(dyVarLt, zbVar, true, str);
            if (!(zbVar.uu instanceof com.bytedance.sdk.openadsdk.activity.single.lud) || zZb) {
                return;
            }
            xkzVar.sya().run();
            return;
        }
        xkzVar.sya().run();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
    public static void ycx(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar, zb zbVar2) {
        if (zbVar.sya) {
            if (com.bytedance.sdk.openadsdk.core.model.htf.sya(zbVar.zb)) {
                com.bytedance.sdk.openadsdk.component.reward.view.sya syaVarYcx = zbVar.dv.ycx();
                if (syaVarYcx == null || syaVarYcx.dj != 0) {
                    zbVar2.ycx(true, 4);
                } else {
                    zbVar2.ycx();
                }
            } else {
                zbVar2.ycx(true, 4);
                if (com.bytedance.sdk.openadsdk.core.model.htf.ycx(zbVar.zb) && !zbVar.ry.get()) {
                    zbVar2.ycx();
                }
            }
        } else {
            zbVar2.ycx();
        }
        zb(zbVar);
    }

    public static void zb(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        com.bytedance.sdk.openadsdk.core.model.dj djVarQye;
        com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
        if (zbVar == null) {
            return;
        }
        tn tnVar = zbVar.zb;
        if (tnVar != null && (djVarQye = tnVar.qye()) != null && (djVarYcx = djVarQye.ycx()) != null) {
            long jRy = zbVar.thx.ry();
            djVarYcx.lt(jRy);
            djVarYcx.lud(jRy);
        }
        com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(zbVar.zb, 5);
    }

    public static void ycx(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar, com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar2, String str) {
        com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar;
        if (zbVar == null || zbVar.ur == null) {
            return;
        }
        zbVar.yi = !zbVar.yi;
        boolean z = zbVar.uu instanceof com.bytedance.sdk.openadsdk.activity.single.lud;
        if (zbVar.sg && !z && (jwVar = zbVar.dv) != null && jwVar.ycx() != null) {
            zbVar.dv.ycx().setSoundMute(zbVar.yi);
        }
        zbVar.thx.ycx(zbVar.yi, str);
        zbVar.rmf.lud(zbVar.yi);
        zbVar.tn.zb(zbVar.yi);
        if (z) {
            return;
        }
        sya(zbVar);
    }
}
