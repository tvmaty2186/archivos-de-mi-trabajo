package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.lud.dy;
import com.bytedance.sdk.component.lud.ea;
import com.bytedance.sdk.component.lud.fby;
import com.bytedance.sdk.component.lud.jc;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.aeu;
import com.bytedance.sdk.openadsdk.core.model.tru;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.core.tn;
import com.bytedance.sdk.openadsdk.core.wwx;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.dwi;
import com.bytedance.sdk.openadsdk.utils.yzp;
import defpackage.dv9;
import defpackage.ij6;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lt {
    private static String ycx = "openad_image_cache";
    private static volatile lt zb;
    private final tn<com.bytedance.sdk.openadsdk.dj.ycx> dj;
    private final Context lud;
    private final com.bytedance.sdk.openadsdk.zb.sya sya;
    private final Map<String, AtomicInteger> lt = new ConcurrentHashMap();
    private final Map<String, String> ul = new ConcurrentHashMap();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface sya {
        void ycx(Object obj);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        void ycx();

        void ycx(@Nullable com.bytedance.sdk.openadsdk.htf.ycx.zb zbVar);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface zb {
        void ycx();

        void ycx(int i2, String str);
    }

    private lt(Context context) {
        if (context != null) {
            this.lud = context.getApplicationContext();
        } else {
            this.lud = pmi.ycx();
        }
        this.sya = new com.bytedance.sdk.openadsdk.zb.sya(10, 8, true);
        this.dj = pmi.sya();
        ycx = dv9.l(new StringBuilder(), ycx, "_p");
        com.bytedance.sdk.openadsdk.common.zb.ycx("tt_openad_materialMeta_new", new com.bytedance.sdk.openadsdk.common.zb.ycx("tt_openad_materialMeta_new") { // from class: com.bytedance.sdk.openadsdk.component.lt.1
            @Override // com.bytedance.sdk.openadsdk.common.zb.ycx
            public void ycx(AdSlot adSlot, String str, String str2) {
                com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tt_openad_materialMeta_new", "material".concat(String.valueOf(adSlot.getCodeId())), str);
            }

            @Override // com.bytedance.sdk.openadsdk.common.zb.ycx
            public String zb(String str) {
                return com.bytedance.sdk.openadsdk.uh.dj.ycx.zb("tt_openad_materialMeta_new", "material".concat(String.valueOf(str)), (String) null);
            }

            @Override // com.bytedance.sdk.openadsdk.common.zb.ycx
            public String ycx(String str) {
                return "tt_openad_materialMeta_new";
            }
        });
    }

    private int dj(AdSlot adSlot) {
        StringBuilder sb = new StringBuilder("material_expiration_time");
        sb.append(adSlot.getCodeId());
        return com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tt_openad", sb.toString(), -1L) == -1 ? 0 : 1;
    }

    private void zb(String str) {
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tt_openad_materialMeta_new", "material".concat(String.valueOf(str)));
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tt_openad_materialMeta", "material".concat(String.valueOf(str)));
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tt_openad", "material_expiration_time".concat(String.valueOf(str)));
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tt_openad", "video_has_cached".concat(String.valueOf(str)));
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tt_openad", "image_has_cached".concat(String.valueOf(str)));
    }

    public String sya(int i2) {
        String strZb = com.bytedance.sdk.openadsdk.common.zb.ycx("tt_openad_materialMeta_new").zb(String.valueOf(i2));
        long jYcx = com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tt_openad", "material_expiration_time".concat(String.valueOf(i2)), -1L);
        if (System.currentTimeMillis() / 1000 < jYcx) {
            return strZb;
        }
        if (jYcx != -1) {
            ycx(i2, (String) null);
            ycx(strZb);
        }
        return null;
    }

    public void ycx(final com.bytedance.sdk.openadsdk.core.model.tn tnVar, final aeu aeuVar, final ycx ycxVar) {
        final dwi dwiVarZb = dwi.zb();
        final int iKsy = tnVar.ksy();
        com.bytedance.sdk.openadsdk.core.model.pmi pmiVar = tnVar.cu().get(0);
        String strUl = pmiVar.ul();
        String strYcx = pmiVar.ycx();
        int iZb = pmiVar.zb();
        int iSya = pmiVar.sya();
        String strYcx2 = TextUtils.isEmpty(strUl) ? com.bytedance.sdk.component.utils.lud.ycx(strYcx) : strUl;
        if (TextUtils.isEmpty(strYcx2) || strYcx2.contains("../") || strYcx2.contains("/") || strYcx2.contains("..")) {
            if (ycxVar != null) {
                ycxVar.ycx();
                return;
            }
            return;
        }
        File fileYcx = com.bytedance.sdk.openadsdk.component.ul.ycx.ycx(strYcx2);
        String parent = fileYcx != null ? fileYcx.getParent() : null;
        if (!ycx(strYcx, strUl)) {
            com.bytedance.sdk.openadsdk.utils.pmi.ycx(new com.bytedance.sdk.openadsdk.htf.ycx(strYcx, pmiVar.ul()), iZb, iSya, new com.bytedance.sdk.openadsdk.utils.pmi.ycx() { // from class: com.bytedance.sdk.openadsdk.component.lt.10
                @Override // com.bytedance.sdk.openadsdk.utils.pmi.ycx
                public void ycx(@NonNull com.bytedance.sdk.openadsdk.htf.ycx.zb zbVar) {
                    if (!zbVar.lud()) {
                        com.bytedance.sdk.openadsdk.component.dj.zb.ycx(tnVar, dwiVarZb.dj(), false);
                        ycxVar.ycx();
                        return;
                    }
                    lt.this.zb(iKsy);
                    long jDj = dwiVarZb.dj();
                    com.bytedance.sdk.openadsdk.component.dj.zb.ycx(tnVar, jDj, true);
                    aeu aeuVar2 = aeuVar;
                    if (aeuVar2 != null) {
                        aeuVar2.ycx(jDj);
                        aeuVar.ycx(2);
                    }
                    ycxVar.ycx(zbVar);
                }

                @Override // com.bytedance.sdk.openadsdk.utils.pmi.ycx
                public void ycx() {
                    com.bytedance.sdk.openadsdk.component.dj.zb.ycx(tnVar, dwiVarZb.dj(), false);
                    ycxVar.ycx();
                }
            }, parent);
            return;
        }
        zb(iKsy);
        long jDj = dwiVarZb.dj();
        if (aeuVar != null) {
            aeuVar.ycx(jDj);
            aeuVar.ycx(1);
        }
        ycxVar.ycx(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sya(AdSlot adSlot) {
        AtomicInteger atomicInteger = this.lt.get(adSlot.getCodeId());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
        } else {
            atomicInteger.decrementAndGet();
        }
        this.lt.put(adSlot.getCodeId(), atomicInteger);
    }

    private void sya(@NonNull final com.bytedance.sdk.openadsdk.core.model.tn tnVar, final AdSlot adSlot, final aeu aeuVar, final com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
        if (com.bytedance.sdk.openadsdk.component.ul.ycx.lud()) {
            ycx(tnVar, adSlot, aeuVar, ycxVar);
        }
        ycx(tnVar, aeuVar, new ycx() { // from class: com.bytedance.sdk.openadsdk.component.lt.8
            @Override // com.bytedance.sdk.openadsdk.component.lt.ycx
            public void ycx(com.bytedance.sdk.openadsdk.htf.ycx.zb zbVar) {
                if (com.bytedance.sdk.openadsdk.component.ul.ycx.lud()) {
                    return;
                }
                lt.this.ycx(tnVar, adSlot, aeuVar, ycxVar);
            }

            @Override // com.bytedance.sdk.openadsdk.component.lt.ycx
            public void ycx() {
                lt.this.sya(adSlot);
            }
        });
    }

    public void zb(int i2) {
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tt_openad", "image_has_cached".concat(String.valueOf(i2)), Boolean.TRUE);
    }

    public boolean zb(AdSlot adSlot) {
        if (!com.bytedance.sdk.openadsdk.component.ul.ycx.lud() && adSlot != null) {
            String codeId = adSlot.getCodeId();
            if (com.bytedance.sdk.openadsdk.component.ul.ycx.ycx(adSlot) && !TextUtils.isEmpty(codeId)) {
                return this.ul.containsKey(codeId);
            }
        }
        return false;
    }

    private void zb(@NonNull final com.bytedance.sdk.openadsdk.core.model.tn tnVar, final AdSlot adSlot, final aeu aeuVar, final com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
        if (com.bytedance.sdk.openadsdk.component.ul.ycx.lud()) {
            ycx(tnVar, adSlot, aeuVar, ycxVar);
        }
        ycx(tnVar, adSlot, aeuVar, new zb() { // from class: com.bytedance.sdk.openadsdk.component.lt.7
            @Override // com.bytedance.sdk.openadsdk.component.lt.zb
            public void ycx() {
                if (com.bytedance.sdk.openadsdk.component.ul.ycx.lud()) {
                    return;
                }
                lt.this.ycx(tnVar, adSlot, aeuVar, ycxVar);
            }

            @Override // com.bytedance.sdk.openadsdk.component.lt.zb
            public void ycx(int i2, String str) {
                lt.this.sya(adSlot);
            }
        });
    }

    public File zb() {
        StringBuilder sbS = ij6.s(new File(CacheDirFactory.getRootDir()).getName(), "/");
        sbS.append(ycx);
        return com.bytedance.sdk.component.utils.ul.zb(pmi.ycx(), sbS.toString());
    }

    public static lt ycx(Context context) {
        if (zb == null) {
            synchronized (lt.class) {
                try {
                    if (zb == null) {
                        zb = new lt(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zb;
    }

    public static void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar, sya syaVar) {
        ycx(tnVar, syaVar, 0);
    }

    public static void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar, final sya syaVar, final int i2) {
        String strJc = tnVar.ci().jc();
        if (TextUtils.isEmpty(strJc)) {
            return;
        }
        jc jcVarDj = com.bytedance.sdk.openadsdk.jc.dj.ycx(strJc).ycx(tnVar.ci().sya()).zb(tnVar.ci().zb()).lud(dc.lt(pmi.ycx())).dj(dc.dj(pmi.ycx()));
        if (i2 > 0 && Build.VERSION.SDK_INT >= 26) {
            jcVarDj.sya(2).ycx(new fby() { // from class: com.bytedance.sdk.openadsdk.component.lt.4
                @Override // com.bytedance.sdk.component.lud.fby
                public Bitmap ycx(Bitmap bitmap) {
                    return com.bytedance.sdk.component.adexpress.dj.ycx.ycx(pmi.ycx(), bitmap, i2);
                }
            });
        } else {
            jcVarDj.sya(1);
        }
        jcVarDj.ycx(new com.bytedance.sdk.openadsdk.jc.zb(tnVar, strJc, new dy() { // from class: com.bytedance.sdk.openadsdk.component.lt.5
            @Override // com.bytedance.sdk.component.lud.dy
            public void ycx(ea eaVar) {
                sya syaVar2;
                if (eaVar == null || eaVar.zb() == null || eaVar.sya() == null || (syaVar2 = syaVar) == null) {
                    return;
                }
                syaVar2.ycx(eaVar.zb());
            }

            @Override // com.bytedance.sdk.component.lud.dy
            public void ycx(int i3, String str, @Nullable Throwable th) {
            }
        }));
    }

    public void ycx(final AdSlot adSlot) {
        Objects.toString(adSlot);
        if (adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm())) {
            return;
        }
        AtomicInteger atomicInteger = this.lt.get(adSlot.getCodeId());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
        }
        if (!com.bytedance.sdk.openadsdk.common.pmi.ycx().ycx(adSlot.getCodeId(), atomicInteger.get(), atomicInteger.get() + dj(adSlot))) {
            com.bytedance.sdk.openadsdk.component.ul.ycx.fby();
            return;
        }
        atomicInteger.incrementAndGet();
        this.lt.put(adSlot.getCodeId(), atomicInteger);
        final aeu aeuVar = new aeu();
        aeuVar.ycx(dwi.zb());
        aeuVar.zb(com.bytedance.sdk.openadsdk.component.ul.ycx.zb());
        aeuVar.zb(com.bytedance.sdk.openadsdk.component.ul.ycx.sya());
        tru truVar = new tru();
        truVar.ea = aeuVar;
        truVar.dj = 2;
        truVar.jw = 2;
        this.dj.ycx(adSlot, truVar, 3, new wwx() { // from class: com.bytedance.sdk.openadsdk.component.lt.6
            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.tn.ycx
            public void ycx(int i2, String str) {
                lt.this.sya(adSlot);
                com.bytedance.sdk.openadsdk.component.dj.zb.ycx(aeuVar, 100, 2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.tn.ycx
            public void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, com.bytedance.sdk.openadsdk.core.model.sya syaVar) {
                lt.this.ycx(ycxVar, syaVar, adSlot, aeuVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, com.bytedance.sdk.openadsdk.core.model.sya syaVar, AdSlot adSlot, aeu aeuVar) {
        com.bytedance.sdk.openadsdk.component.dj.zb.ycx(aeuVar, 100, 1);
        if (ycxVar != null && ycxVar.lud() != null && !ycxVar.lud().isEmpty()) {
            com.bytedance.sdk.openadsdk.core.model.tn tnVar = ycxVar.lud().get(0);
            if (tnVar == null) {
                return;
            }
            if (tnVar.aeu()) {
                ycx(tnVar, adSlot, aeuVar, ycxVar);
                return;
            } else if (com.bytedance.sdk.openadsdk.core.model.tn.lud(tnVar)) {
                zb(tnVar, adSlot, aeuVar, ycxVar);
                return;
            } else {
                sya(tnVar, adSlot, aeuVar, ycxVar);
                return;
            }
        }
        syaVar.ycx(-3);
        syaVar.sya(2);
        com.bytedance.sdk.openadsdk.core.model.sya.ycx(syaVar);
    }

    public void ycx(@NonNull com.bytedance.sdk.openadsdk.core.model.tn tnVar, AdSlot adSlot, aeu aeuVar, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
        if (aeuVar != null) {
            tnVar.dj(aeuVar.jc());
        }
        ycx(new com.bytedance.sdk.openadsdk.component.lud.ycx(tnVar.ksy(), tnVar, ycxVar));
        com.bytedance.sdk.openadsdk.component.dj.zb.ycx(tnVar, 1, aeuVar);
        sya(adSlot);
    }

    public void ycx(@NonNull final com.bytedance.sdk.openadsdk.core.model.tn tnVar, AdSlot adSlot, final aeu aeuVar, final zb zbVar) {
        final dwi dwiVarZb = dwi.zb();
        final int iKsy = tnVar.ksy();
        com.bytedance.sdk.openadsdk.core.syc.ycx.zb zbVarLt = com.bytedance.sdk.openadsdk.core.model.tn.lt(tnVar);
        final File fileTru = zbVarLt.tru();
        if (fileTru != null && fileTru.exists()) {
            com.bytedance.sdk.openadsdk.component.ul.ycx.ycx(fileTru);
            ycx(iKsy);
            long jDj = dwiVarZb.dj();
            if (aeuVar != null) {
                aeuVar.ycx(jDj);
                aeuVar.ycx(1);
            }
            zbVar.ycx();
            ycx(tnVar, (sya) null);
            return;
        }
        if (pmi.dj().hf(String.valueOf(iKsy)) && !com.bytedance.sdk.component.utils.pmi.dj(pmi.ycx())) {
            zbVar.ycx(100, "OnlyWifi");
            return;
        }
        zbVarLt.ycx("material_meta", tnVar);
        zbVarLt.ycx("ad_slot", adSlot);
        com.bytedance.sdk.openadsdk.core.syc.lud.ycx.ycx(zbVarLt, new com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx() { // from class: com.bytedance.sdk.openadsdk.component.lt.9
            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx
            public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar, int i2, String str) {
                long jDj2 = dwiVarZb.dj();
                com.bytedance.sdk.openadsdk.component.dj.zb.zb(tnVar, jDj2, false);
                aeu aeuVar2 = aeuVar;
                if (aeuVar2 != null) {
                    aeuVar2.ycx(jDj2);
                }
                zbVar.ycx(i2, str);
                try {
                    File file = fileTru;
                    if (file != null && file.exists() && fileTru.isFile()) {
                        com.bytedance.sdk.component.utils.ul.sya(fileTru);
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibFw==", "b9oMhROTecKOa9N+jRKoLXbvI5QEuXuD1w==", "VOAbnAe5ZveST9tSjRWGKVLi", 430);
                }
            }

            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx
            public void zb(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar, int i2) {
            }

            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx
            public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar, int i2) {
                lt.this.ycx(iKsy);
                long jDj2 = dwiVarZb.dj();
                com.bytedance.sdk.openadsdk.component.dj.zb.zb(tnVar, jDj2, true);
                aeu aeuVar2 = aeuVar;
                if (aeuVar2 != null) {
                    aeuVar2.ycx(jDj2);
                    aeuVar.ycx(2);
                }
                zbVar.ycx();
                lt.ycx(tnVar, (sya) null);
            }
        });
    }

    public void ycx(int i2) {
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tt_openad", "video_has_cached".concat(String.valueOf(i2)), Boolean.TRUE);
    }

    public void ycx(final com.bytedance.sdk.openadsdk.component.lud.ycx ycxVar) {
        syc.zb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.lt.11
            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.bytedance.sdk.openadsdk.core.model.tn tnVarZb = ycxVar.zb();
                    if (tnVarZb == null || com.bytedance.sdk.openadsdk.core.model.tn.ul(tnVarZb) || tnVarZb.oiz()) {
                        return;
                    }
                    if (com.bytedance.sdk.openadsdk.component.ul.ycx.lud()) {
                        com.bytedance.sdk.openadsdk.common.pmi.ycx().ycx(tnVarZb, ycxVar.sya());
                        return;
                    }
                    if (lt.this.zb(tnVarZb.qn())) {
                        return;
                    }
                    lt.this.ycx(tnVarZb.qn(), tnVarZb.ac());
                    com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tt_openad", "material_expiration_time" + ycxVar.ycx(), Long.valueOf(tnVarZb.gi()));
                    com.bytedance.sdk.openadsdk.common.zb.ycx("tt_openad_materialMeta_new").ycx(ycxVar.zb().qn(), ycxVar.sya());
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibFw==", "b9oMhROTecKOa9N+jRKoLXbvI5QEuXuD2Q==", "Sfsj", 580);
                }
            }
        });
    }

    public void ycx(final String str) {
        yzp.ycx(new com.bytedance.sdk.component.fby.zb.sya("opencache") { // from class: com.bytedance.sdk.openadsdk.component.lt.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.core.model.ycx ycxVarZb;
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.has("cypher")) {
                        jSONObject = pmi.sya().ycx(jSONObject);
                    }
                    if (jSONObject == null || !jSONObject.has("creatives") || (ycxVarZb = com.bytedance.sdk.openadsdk.core.model.ycx.zb(jSONObject)) == null || !ycxVarZb.lt()) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.dj.zb.ycx(ycxVarZb.ul());
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibFw==", "b9oMhROTecKOa9N+jRKoLXbvI5QEuXuD0Ro=", "Sfsj", 630);
                }
            }
        });
    }

    @Nullable
    public String ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        com.bytedance.sdk.openadsdk.core.syc.ycx.zb zbVarLt;
        File fileTru;
        if (tnVar == null || tnVar.ci() == null || TextUtils.isEmpty(tnVar.ci().ea()) || (zbVarLt = com.bytedance.sdk.openadsdk.core.model.tn.lt(tnVar)) == null || (fileTru = zbVarLt.tru()) == null || !fileTru.exists() || !fileTru.isFile()) {
            return null;
        }
        return fileTru.getAbsolutePath();
    }

    public boolean ycx(String str, String str2) {
        boolean z;
        String parent;
        String path;
        try {
            if (TextUtils.isEmpty(str2)) {
                str2 = com.bytedance.sdk.component.utils.lud.ycx(str);
            }
            if (!TextUtils.isEmpty(str2) && !str2.contains("../") && !str2.contains("/") && !str2.contains("..")) {
                File fileYcx = com.bytedance.sdk.openadsdk.component.ul.ycx.ycx(str2);
                InputStream inputStreamYcx = com.bytedance.sdk.openadsdk.jc.dj.ycx(str, str2);
                if (inputStreamYcx != null) {
                    try {
                        inputStreamYcx.close();
                    } catch (IOException e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibFw==", "b9oMhROTecKOa9N+jRKoLXbvI5QEuXs=", "U+8+vA69bsKjS9RViTepJF7MNKARsEjJhGHSRA==", 673);
                        htf.sya("TTAppOpenAdCacheManager", e.getMessage());
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    if (fileYcx != null) {
                        parent = fileYcx.getParent();
                        path = fileYcx.getPath();
                    } else {
                        parent = null;
                        path = null;
                    }
                    if (com.bytedance.sdk.openadsdk.jc.dj.ycx(str, str2, parent)) {
                        return true;
                    }
                    if (!TextUtils.isEmpty(path) && new File(path).exists()) {
                        return true;
                    }
                }
                return z;
            }
            return false;
        } catch (Exception e2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibFw==", "b9oMhROTecKOa9N+jRKoLXbvI5QEuXs=", "U+8+vA69bsKjS9RViTepJF7MNKARsEjJhGHSRA==", 696);
            htf.sya("TTAppOpenAdCacheManager", e2.getMessage());
            return false;
        }
    }

    public void ycx(AdSlot adSlot, String str) {
        if (com.bytedance.sdk.openadsdk.component.ul.ycx.lud() || adSlot == null || TextUtils.isEmpty(str)) {
            return;
        }
        String codeId = adSlot.getCodeId();
        boolean z = adSlot.getCacheScene() != 0;
        if (!com.bytedance.sdk.openadsdk.component.ul.ycx.ycx(adSlot) || z || TextUtils.isEmpty(codeId)) {
            return;
        }
        this.ul.put(codeId, str);
    }

    public void ycx(int i2, String str) {
        String strValueOf = String.valueOf(i2);
        if (com.bytedance.sdk.openadsdk.component.ul.ycx.lud()) {
            com.bytedance.sdk.openadsdk.common.pmi.ycx().ycx(strValueOf, str);
            return;
        }
        if (this.ul.size() != 0 && !TextUtils.isEmpty(str) && this.ul.containsKey(strValueOf)) {
            if (this.ul.containsValue(str)) {
                this.ul.remove(strValueOf);
                zb(strValueOf);
                return;
            }
            return;
        }
        zb(strValueOf);
    }

    public void ycx() {
        File[] fileArrListFiles;
        try {
            com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tt_openad_materialMeta");
            com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tt_openad_materialMeta_new");
            com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tt_openad");
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibFw==", "b9oMhROTecKOa9N+jRKoLXbvI5QEuXs=", "WOIolBGdZcujS9RViQ==", 769);
        }
        try {
            File file = new File(CacheDirFactory.getRootDir());
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.lt.3
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    if (file2 == null) {
                        return false;
                    }
                    String name = file2.getName();
                    return name.contains(lt.ycx) || name.contains("openad_video_cache");
                }
            })) != null) {
                for (File file2 : fileArrListFiles) {
                    try {
                        com.bytedance.sdk.component.utils.ul.sya(file2);
                    } catch (Throwable th2) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibFw==", "b9oMhROTecKOa9N+jRKoLXbvI5QEuXs=", "WOIolBGdZcujS9RViQ==", 791);
                    }
                }
            }
        } catch (Throwable th3) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibFw==", "b9oMhROTecKOa9N+jRKoLXbvI5QEuXs=", "WOIolBGdZcujS9RViQ==", 797);
        }
    }
}
