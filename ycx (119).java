package com.bytedance.sdk.openadsdk.core.syc.lud;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya;
import com.bytedance.sdk.component.zb.ycx.ul;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.dj.lud.zb.ea;
import com.bytedance.sdk.openadsdk.dj.lud.zb.jc;
import com.bytedance.sdk.openadsdk.dj.lud.zb.jw;
import com.bytedance.sdk.openadsdk.dj.lud.zb.ok;
import com.bytedance.sdk.openadsdk.pmi.dj;
import com.bytedance.sdk.openadsdk.utils.yzp;
import defpackage.do3;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    public static final com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx ycx = new com.bykv.vk.openvk.ycx.ycx.zb.ycx.zb.ycx();

    /* JADX INFO: Access modifiers changed from: private */
    public static void sya(sya syaVar, tn tnVar, AdSlot adSlot) {
        if (sya(syaVar)) {
            com.bytedance.sdk.openadsdk.dj.lud.zb.ycx ycxVarYcx = com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.ycx(tnVar, (String) null, -1, syaVar);
            ycxVarYcx.ycx(new jw(syaVar.dy(), syaVar.lt()));
            com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.zb(ycxVarYcx);
        }
    }

    public static void ycx(final sya syaVar, final com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx interfaceC0043ycx) {
        tn tnVar;
        AdSlot adSlot;
        com.bytedance.sdk.openadsdk.pmi.sya.ycx(new dj() { // from class: com.bytedance.sdk.openadsdk.core.syc.lud.ycx.1
            @Override // com.bytedance.sdk.openadsdk.pmi.dj
            public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("video_preload");
                ycxVarB.ul(ycx.zb(syaVar));
                return ycxVarB;
            }
        });
        if ((syaVar.lt() > 0 || syaVar.ry()) && syaVar.pmi() != -2) {
            if (syaVar.pmi() != 1) {
                com.bytedance.sdk.openadsdk.pmi.sya.zb(new dj() { // from class: com.bytedance.sdk.openadsdk.core.syc.lud.ycx.3
                    @Override // com.bytedance.sdk.openadsdk.pmi.dj
                    public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                        com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("video_preload");
                        ycxVarB.ul(ycx.zb(syaVar));
                        return ycxVarB;
                    }
                });
                syaVar.lud(6000);
                syaVar.lt(6000);
                syaVar.ul(6000);
                boolean z = syaVar.lud("material_meta") != null && (syaVar.lud("material_meta") instanceof tn);
                boolean z2 = syaVar.lud("ad_slot") != null && (syaVar.lud("ad_slot") instanceof AdSlot);
                if (z && z2) {
                    tn tnVar2 = (tn) syaVar.lud("material_meta");
                    AdSlot adSlot2 = (AdSlot) syaVar.lud("ad_slot");
                    zb(syaVar, tnVar2, adSlot2);
                    tnVar = tnVar2;
                    adSlot = adSlot2;
                } else {
                    tnVar = null;
                    adSlot = null;
                }
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                final AdSlot adSlot3 = adSlot;
                final tn tnVar3 = tnVar;
                final com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx interfaceC0043ycx2 = new com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx() { // from class: com.bytedance.sdk.openadsdk.core.syc.lud.ycx.4
                    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx
                    public void ycx(sya syaVar2, int i2, String str) {
                        com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx interfaceC0043ycx3 = interfaceC0043ycx;
                        if (interfaceC0043ycx3 != null) {
                            interfaceC0043ycx3.ycx(syaVar2, i2, str);
                        }
                        if (tnVar3 == null || adSlot3 == null) {
                            return;
                        }
                        ycx.zb(syaVar, tnVar3, adSlot3, SystemClock.elapsedRealtime() - jElapsedRealtime, i2, str);
                    }

                    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx
                    public void zb(sya syaVar2, int i2) {
                        AdSlot adSlot4;
                        com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx interfaceC0043ycx3 = interfaceC0043ycx;
                        if (interfaceC0043ycx3 != null) {
                            interfaceC0043ycx3.ycx(syaVar2, i2);
                        }
                        tn tnVar4 = tnVar3;
                        if (tnVar4 != null && (adSlot4 = adSlot3) != null) {
                            ycx.sya(syaVar, tnVar4, adSlot4);
                        }
                        syaVar.wie();
                    }

                    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx
                    public void ycx(sya syaVar2, int i2) {
                        com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx interfaceC0043ycx3 = interfaceC0043ycx;
                        if (interfaceC0043ycx3 != null) {
                            interfaceC0043ycx3.ycx(syaVar2, i2);
                        }
                        if (tnVar3 == null || adSlot3 == null) {
                            return;
                        }
                        ycx.zb(syaVar, tnVar3, adSlot3, SystemClock.elapsedRealtime() - jElapsedRealtime);
                    }
                };
                if (ycx(syaVar.dy())) {
                    com.bytedance.sdk.component.fby.zb.sya syaVar2 = new com.bytedance.sdk.component.fby.zb.sya("VideoPreload") { // from class: com.bytedance.sdk.openadsdk.core.syc.lud.ycx.5
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ycx.ycx.ycx(pmi.ycx(), syaVar, interfaceC0043ycx2);
                            } catch (Throwable th) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn0YlO0lKZBakk", "becpkAyMe8KMRdZZqhCjPFT8NNFW", "Sfsj", TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173);
                                th.getMessage();
                            }
                        }
                    };
                    if (yzp.lt()) {
                        yzp.sya((Runnable) syaVar2);
                        return;
                    } else {
                        syaVar2.run();
                        return;
                    }
                }
                if (interfaceC0043ycx != null) {
                    interfaceC0043ycx.ycx(syaVar, 404, "unexpected url: " + syaVar.dy());
                }
                zb(syaVar, tnVar3, adSlot3, SystemClock.elapsedRealtime() - jElapsedRealtime, -1, "video url is invalid");
                return;
            }
        }
        if (interfaceC0043ycx != null) {
            interfaceC0043ycx.ycx(syaVar, 100);
        }
        com.bytedance.sdk.openadsdk.pmi.sya.sya(new dj() { // from class: com.bytedance.sdk.openadsdk.core.syc.lud.ycx.2
            @Override // com.bytedance.sdk.openadsdk.pmi.dj
            public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("video_preload");
                ycxVarB.ul(ycx.zb(syaVar));
                return ycxVarB;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zb(sya syaVar, tn tnVar, AdSlot adSlot, long j) {
        if (sya(syaVar)) {
            com.bytedance.sdk.openadsdk.dj.lud.zb.ycx ycxVarYcx = com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.ycx(tnVar, (String) null, -1, syaVar);
            ok okVar = new ok();
            okVar.ycx(syaVar.dy());
            okVar.ycx(syaVar.lt());
            okVar.zb(j);
            okVar.ycx(syaVar.bhi());
            if (syaVar.wwx() == 1) {
                okVar.sya(1L);
            } else {
                okVar.sya(0L);
            }
            ycxVarYcx.ycx(okVar);
            com.bytedance.sdk.openadsdk.dy.dj.ycx("load_video_success", ycxVarYcx);
        }
    }

    private static boolean sya(sya syaVar) {
        return true;
    }

    private static void zb(sya syaVar, tn tnVar, AdSlot adSlot) {
        if (sya(syaVar)) {
            long jOk = syaVar.ry() ? syaVar.ok() : syaVar.lt();
            com.bytedance.sdk.openadsdk.dj.lud.zb.ycx ycxVarYcx = com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.ycx(tnVar, (String) null, -1, syaVar);
            ycxVarYcx.ycx(new ea(syaVar.dy(), jOk));
            com.bytedance.sdk.openadsdk.dy.dj.ycx("load_video_start", ycxVarYcx);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zb(sya syaVar, tn tnVar, AdSlot adSlot, long j, int i2, String str) {
        if (sya(syaVar)) {
            com.bytedance.sdk.openadsdk.dj.lud.zb.ycx ycxVarYcx = com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.ycx(tnVar, (String) null, -1, syaVar);
            jc jcVar = new jc();
            jcVar.ycx(syaVar.dy());
            jcVar.ycx(syaVar.lt());
            jcVar.zb(j);
            jcVar.ycx(i2);
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            jcVar.zb(str);
            jcVar.sya("");
            ycxVarYcx.ycx(jcVar);
            com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.ycx(ycxVarYcx);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String zb(sya syaVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("slot_type", syaVar.av());
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn0YlO0lKZBakk", "becpkAyMe8KMRdZZqhCjPFT8NA==", "XOsjkBG9fcKiX8RUghSzO3bhKZAPmXHTkks=", 193);
        }
        return jSONObject.toString();
    }

    public static boolean ycx(String str) {
        String strConcat;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.regionMatches(true, 0, "ws:", 0, 3)) {
            strConcat = "http:".concat(str.substring(3));
        } else {
            strConcat = str.regionMatches(true, 0, "wss:", 0, 4) ? "https:".concat(str.substring(4)) : str;
        }
        return ul.sya(strConcat) != null;
    }
}
