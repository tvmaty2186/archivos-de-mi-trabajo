package com.bytedance.sdk.openadsdk.wwx.ycx;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceResponse;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.dy;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.rmf;
import com.bytedance.sdk.component.utils.ul;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.dv.lud;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.do3;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import java.io.File;
import java.io.FileInputStream;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya {
    private static volatile sya ycx;
    private String dj;
    private final Set<String> lud = Collections.synchronizedSet(new HashSet());
    private String sya;
    private String zb;

    private String dj() {
        if (TextUtils.isEmpty(this.zb)) {
            try {
                File fileYcx = ul.ycx(pmi.ycx(), pmi.ycx().getCacheDir(), "playable");
                if (!fileYcx.exists()) {
                    fileYcx.mkdirs();
                }
                this.zb = fileYcx.getAbsolutePath();
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQTbFoyYFN0k8=", "a+IsjAK+ZcKyT8RwjR+hL178", "XOs5pwyzfQ==", 363);
                htf.sya("PlayableResManager", "init root path error: ".concat(String.valueOf(th)));
            }
        }
        return this.zb;
    }

    private String lt() {
        if (TextUtils.isEmpty(this.dj)) {
            StringBuilder sb = new StringBuilder();
            sb.append(dj());
            String strL = dv9.l(sb, File.separator, "pregames");
            File file = new File(strL);
            if (!file.exists()) {
                file.mkdirs();
            }
            this.dj = strL;
        }
        return this.dj;
    }

    private String lud() {
        if (TextUtils.isEmpty(this.sya)) {
            StringBuilder sb = new StringBuilder();
            sb.append(dj());
            String strL = dv9.l(sb, File.separator, "common");
            File file = new File(strL);
            if (!file.exists()) {
                file.mkdirs();
            }
            this.sya = strL;
        }
        return this.sya;
    }

    private static String sya(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf("?");
        if (iIndexOf != -1) {
            str = str.substring(0, iIndexOf);
        }
        int iLastIndexOf = str.lastIndexOf(".");
        return iLastIndexOf == -1 ? "" : ".".concat(str.substring(iLastIndexOf + 1));
    }

    private void ycx(final String str, final String str2, final String str3, final int i2, final File file, final boolean z) {
        String strConcat;
        if (this.lud.contains(str)) {
            return;
        }
        if (i2 == 2) {
            strConcat = do3.i(str3, ".zip");
        } else {
            strConcat = z ? "tmp".concat(String.valueOf(str3)) : str3;
        }
        this.lud.add(str);
        com.bytedance.sdk.component.ul.zb.ycx ycxVarDj = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().dj();
        ycxVarDj.sya(str);
        ycxVarDj.ycx(str2, strConcat);
        final com.bytedance.sdk.component.ul.zb zbVarLud = ycxVarDj.lud();
        this.lud.remove(str);
        if (zbVarLud == null || !zbVarLud.lt() || zbVarLud.lud() == null || !zbVarLud.lud().exists()) {
            File file2 = new File(ij6.q(js1.n(str2), File.separator, str3, ".tmp"));
            if (file2.exists()) {
                try {
                    file2.delete();
                    return;
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQTbFoyYFN0k8=", "a+IsjAK+ZcKyT8RwjR+hL178", "X+E6my+zaMOmQ9tY", Sdk.SDKError.Reason.AD_CLOSED_TEMPLATE_ERROR_VALUE);
                    return;
                }
            }
            return;
        }
        if (i2 == 2) {
            yzp.sya((Runnable) new com.bytedance.sdk.component.fby.zb.sya("downloadZip") { // from class: com.bytedance.sdk.openadsdk.wwx.ycx.sya.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (z) {
                            file.delete();
                        }
                        String str4 = str2 + File.separator + str3;
                        rmf.ycx(zbVarLud.lud().getAbsolutePath(), str4);
                        File file3 = new File(str4);
                        File fileYcx = com.bytedance.sdk.openadsdk.core.syc.sya.ycx.ycx(file3);
                        if (fileYcx != null && fileYcx.exists()) {
                            com.bytedance.sdk.openadsdk.core.syc.sya.ycx.ycx().sya().put(file3.getName(), fileYcx.getAbsolutePath());
                        }
                        com.bytedance.sdk.openadsdk.core.syc.sya.ycx.zb(file3);
                    } catch (Throwable th2) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQTbFoyYFN0k8=", "a+IsjAK+ZcKyT8RwjR+hL178acA=", "Sfsj", 294);
                        htf.sya("PlayableResManager", "unzip error: ", th2, "tp=", Integer.valueOf(i2), ", url=", str);
                    }
                    try {
                        zbVarLud.lud().delete();
                    } catch (Throwable th3) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQTbFoyYFN0k8=", "a+IsjAK+ZcKyT8RwjR+hL178acA=", "Sfsj", 300);
                    }
                }
            });
        } else if (z) {
            file.delete();
            zbVarLud.lud().renameTo(file);
        }
    }

    public void zb() {
        if (!com.bytedance.sdk.openadsdk.core.settings.ul.ycx() || com.bytedance.sdk.openadsdk.core.ea.zb.ycx().lud()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("pag_plb_config", "last_update_time", 0L);
        final String strYcx = lud.ycx("plb_res", "");
        long jYcx = lud.ycx("plb_res_fetch_interval", 3600000);
        if (jYcx <= 0 || jYcx > 259200000) {
            jYcx = 3600000;
        }
        if (jCurrentTimeMillis < jYcx || TextUtils.isEmpty(strYcx)) {
            return;
        }
        int iYcx = lud.ycx("plb_res_delay_fetch_time", 0);
        if (iYcx <= 0) {
            zb(strYcx);
        } else {
            syc.zb().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.wwx.ycx.sya.3
                @Override // java.lang.Runnable
                public void run() {
                    sya.this.zb(strYcx);
                }
            }, iYcx);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sya() {
        yzp.ycx(new com.bytedance.sdk.component.fby.zb.sya("pag_plb_res_check") { // from class: com.bytedance.sdk.openadsdk.wwx.ycx.sya.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.wwx.zb.ycx ycxVarZb = com.bytedance.sdk.openadsdk.wwx.zb.ycx.zb(com.bytedance.sdk.openadsdk.uh.dj.ycx.zb("pag_plb_config", "model", ""));
                if (ycxVarZb != null) {
                    sya.this.ycx(ycxVarZb, null, 0);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(final String str) {
        yzp.ycx(new com.bytedance.sdk.component.fby.zb.sya("pag_plb_update_config") { // from class: com.bytedance.sdk.openadsdk.wwx.ycx.sya.4
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.ul.zb.zb zbVarSya = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().sya();
                try {
                    zbVarSya.sya(com.bytedance.sdk.openadsdk.jw.dj.ycx(zbVarSya, str));
                    com.bytedance.sdk.component.ul.zb zbVarLud = zbVarSya.lud();
                    if (zbVarLud == null || !zbVarLud.lt()) {
                        return;
                    }
                    String strDj = zbVarLud.dj();
                    com.bytedance.sdk.openadsdk.wwx.zb.ycx ycxVarZb = com.bytedance.sdk.openadsdk.wwx.zb.ycx.zb(strDj);
                    com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("pag_plb_config", "last_update_time", Long.valueOf(System.currentTimeMillis()));
                    if (ycxVarZb != null) {
                        com.bytedance.sdk.openadsdk.wwx.zb.ycx ycxVarZb2 = com.bytedance.sdk.openadsdk.wwx.zb.ycx.zb(com.bytedance.sdk.openadsdk.uh.dj.ycx.zb("pag_plb_config", "model", ""));
                        if (ycxVarZb2 == null || !ycxVarZb.ycx().equals(ycxVarZb2.ycx())) {
                            com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("pag_plb_config", "model", strDj);
                            sya.this.ycx(ycxVarZb, ycxVarZb2, 1);
                        }
                    }
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQTbFoyYFN0k8=", "a+IsjAK+ZcKyT8RwjR+hL178acE=", "Sfsj", 194);
                    htf.sya("PlayableResManager", e.getMessage());
                }
            }
        });
    }

    public static sya ycx() {
        if (ycx == null) {
            synchronized (sya.class) {
                try {
                    if (ycx == null) {
                        ycx = new sya();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ycx;
    }

    public void ycx(Map<String, String> map) {
        File[] fileArrListFiles;
        if (com.bytedance.sdk.openadsdk.core.settings.ul.ycx()) {
            String strLt = lt();
            if (!TextUtils.isEmpty(strLt)) {
                File file = new File(strLt);
                if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2 != null) {
                            try {
                                File fileYcx = com.bytedance.sdk.openadsdk.core.syc.sya.ycx.ycx(file2);
                                if (fileYcx != null && fileYcx.exists()) {
                                    map.put(file2.getName(), fileYcx.getAbsolutePath());
                                }
                            } catch (Throwable th) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQTbFoyYFN0k8=", "a+IsjAK+ZcKyT8RwjR+hL178", "UuAkgS+zasaMettclRCiJF7cKIY=", 100);
                            }
                        }
                    }
                }
            }
            int iYcx = lud.ycx("plb_res_delay_fetch_time", 0);
            if (iYcx <= 0) {
                sya();
            } else {
                syc.zb().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.wwx.ycx.sya.1
                    @Override // java.lang.Runnable
                    public void run() {
                        sya.this.sya();
                    }
                }, iYcx);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void ycx(com.bytedance.sdk.openadsdk.wwx.zb.ycx ycxVar, @Nullable com.bytedance.sdk.openadsdk.wwx.zb.ycx ycxVar2, int i2) {
        List<com.bytedance.sdk.openadsdk.wwx.zb.ycx.C0147ycx> listSya = null;
        ycx(ycxVar.zb(), ycxVar2 == null ? null : ycxVar2.zb(), 1, i2);
        List<com.bytedance.sdk.openadsdk.wwx.zb.ycx.C0147ycx> listSya2 = ycxVar.sya();
        if (ycxVar2 != null) {
            listSya = ycxVar2.sya();
        }
        ycx(listSya2, listSya, 2, i2);
    }

    private void ycx(@Nullable List<com.bytedance.sdk.openadsdk.wwx.zb.ycx.C0147ycx> list, @Nullable List<com.bytedance.sdk.openadsdk.wwx.zb.ycx.C0147ycx> list2, int i2, int i3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        String strLud = i2 == 1 ? lud() : lt();
        for (com.bytedance.sdk.openadsdk.wwx.zb.ycx.C0147ycx c0147ycx : list) {
            String strYcx = c0147ycx.ycx();
            String strYcx2 = dy.ycx(strYcx);
            if (!TextUtils.isEmpty(strYcx2)) {
                if (i2 == 1) {
                    StringBuilder sbN = js1.n(strYcx2);
                    sbN.append(sya(strYcx));
                    strYcx2 = sbN.toString();
                }
                String str = strYcx2;
                File file = new File(strLud, str);
                boolean zExists = file.exists();
                if (i3 == 1) {
                    if (zExists && list2 != null && list2.contains(c0147ycx)) {
                        com.bytedance.sdk.openadsdk.core.syc.sya.ycx.sya(file);
                    } else {
                        sya syaVar = this;
                        int i4 = i2;
                        syaVar.ycx(strYcx, strLud, str, i4, file, zExists);
                        this = syaVar;
                        i2 = i4;
                    }
                } else if (!zExists) {
                    sya syaVar2 = this;
                    int i5 = i2;
                    syaVar2.ycx(strYcx, strLud, str, i5, file, zExists);
                    this = syaVar2;
                    i2 = i5;
                }
            }
        }
    }

    public WebResourceResponse ycx(String str) {
        if (!com.bytedance.sdk.openadsdk.core.settings.ul.ycx()) {
            return null;
        }
        String strYcx = dy.ycx(str);
        if (TextUtils.isEmpty(strYcx)) {
            return null;
        }
        String strLud = lud();
        StringBuilder sbN = js1.n(strYcx);
        sbN.append(sya(str));
        File file = new File(strLud, sbN.toString());
        if (file.exists()) {
            try {
                String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str));
                if (TextUtils.isEmpty(mimeTypeFromExtension)) {
                    return null;
                }
                return new WebResourceResponse(mimeTypeFromExtension, C.UTF8_NAME, new FileInputStream(file));
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQTbFoyYFN0k8=", "a+IsjAK+ZcKyT8RwjR+hL178", "XOs5tgyxZMaOTuVYnw==", 427);
            }
        }
        return null;
    }
}
