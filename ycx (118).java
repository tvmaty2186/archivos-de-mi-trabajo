package com.bytedance.sdk.openadsdk.core.syc.sya;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.lud;
import com.bytedance.sdk.component.utils.rmf;
import com.bytedance.sdk.component.utils.ul;
import com.bytedance.sdk.openadsdk.core.jc;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.bytedance.sdk.openadsdk.wwx.ycx.dj;
import com.tiktok.util.UrlConst;
import defpackage.do3;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    private static volatile ycx ycx;
    private String zb;
    private final Map<tn, zb> sya = new ConcurrentHashMap();
    private final Map<String, JSONObject> dj = new ConcurrentHashMap();
    private final AtomicBoolean lud = new AtomicBoolean(false);
    private final Set<String> lt = Collections.synchronizedSet(new HashSet());
    private final ConcurrentHashMap<String, com.bytedance.sdk.component.ul.zb.ycx> ul = new ConcurrentHashMap<>();
    private final Map<String, String> fby = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.syc.sya.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface InterfaceC0120ycx {
        void ycx(boolean z);
    }

    private ycx() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String dj() {
        File file = new File(lud(), "games");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    private String lud() {
        if (TextUtils.isEmpty(this.zb)) {
            try {
                File fileYcx = ul.ycx(pmi.ycx(), pmi.ycx().getCacheDir(), "playable");
                if (!fileYcx.exists()) {
                    fileYcx.mkdirs();
                }
                this.zb = fileYcx.getAbsolutePath();
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn14xLzlyOHaU=", "a+IsjAK+ZcKjS9RViQ==", "XOs5pwyzfQ==", 573);
                htf.sya("PlayableCache", "init root path error: ".concat(String.valueOf(th)));
            }
        }
        return this.zb;
    }

    public static void sya(File file) {
        try {
            if (!file.exists() || file.setLastModified(System.currentTimeMillis())) {
                return;
            }
            file.renameTo(file);
            file.lastModified();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn14xLzlyOHaU=", "a+IsjAK+ZcKjS9RViQ==", "VuEpnAWlTc6Sft5QiQ==", 517);
        }
    }

    @SuppressLint({"[ByDesign4.2]BadDomainNameVerifier"})
    public void ycx(final tn tnVar, final InterfaceC0120ycx interfaceC0120ycx) {
        File file;
        if (dj.ycx().zb() && tnVar != null && av.lt(tnVar) && tnVar.qn() != null && !TextUtils.isEmpty(tnVar.qn().getBidAdm())) {
            com.bytedance.sdk.openadsdk.core.syc.sya.zb.ycx(tnVar, -705, "server bidding pre render");
            ycx(interfaceC0120ycx, false);
            return;
        }
        if (tnVar == null || tnVar.ci() == null || TextUtils.isEmpty(tnVar.ci().ry())) {
            com.bytedance.sdk.openadsdk.core.syc.sya.zb.ycx(tnVar, -701, (String) null);
            ycx(interfaceC0120ycx, false);
            return;
        }
        final String strRy = tnVar.ci().ry();
        if (this.lt.contains(strRy)) {
            return;
        }
        this.sya.put(tnVar, new zb().ycx(System.currentTimeMillis()));
        com.bytedance.sdk.openadsdk.core.syc.sya.zb.ycx(tnVar);
        String strYcx = lud.ycx(strRy);
        final File file2 = new File(dj(), strYcx);
        String str = this.fby.get(strYcx);
        if (TextUtils.isEmpty(str)) {
            file = ycx(file2);
            if (file != null && file.exists()) {
                this.fby.put(strYcx, file.getAbsolutePath());
            }
        } else {
            file = new File(str);
        }
        if (file != null && file.exists()) {
            com.bytedance.sdk.openadsdk.core.syc.sya.zb.ycx(tnVar, -702, (String) null);
            sya(file2);
            this.sya.remove(tnVar);
            ycx(interfaceC0120ycx, true);
            return;
        }
        try {
            ul.sya(file2);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn14xLzlyOHaU=", "a+IsjAK+ZcKjS9RViQ==", "X+E6mw+zaMO6Q8c=", 386);
        }
        this.lt.add(strRy);
        File file3 = new File(lud(), do3.i(strYcx, ".zip"));
        com.bytedance.sdk.component.ul.zb.ycx ycxVarDj = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().dj();
        this.ul.put(strRy, ycxVarDj);
        ycxVarDj.sya(strRy);
        ycxVarDj.ycx(file3.getParent(), file3.getName());
        ycxVarDj.ycx(7);
        ycxVarDj.zb("playable_download");
        ycxVarDj.zb(new com.bytedance.sdk.component.ul.ycx.ycx() { // from class: com.bytedance.sdk.openadsdk.core.syc.sya.ycx.2
            @Override // com.bytedance.sdk.component.ul.ycx.ycx
            public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, final com.bytedance.sdk.component.ul.zb zbVar) {
                ycx.this.lt.remove(strRy);
                ycx.this.ul.remove(strRy);
                final zb zbVar2 = (zb) ycx.this.sya.remove(tnVar);
                if (zbVar2 != null) {
                    zbVar2.zb(System.currentTimeMillis());
                }
                if (zbVar.lt() && zbVar.lud() != null && zbVar.lud().exists()) {
                    yzp.sya((Runnable) new com.bytedance.sdk.component.fby.zb.sya("downloadZip") { // from class: com.bytedance.sdk.openadsdk.core.syc.sya.ycx.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            boolean z;
                            long jYcx;
                            long jZb;
                            try {
                                zb zbVar3 = zbVar2;
                                if (zbVar3 != null) {
                                    zbVar3.sya(System.currentTimeMillis());
                                }
                                rmf.ycx(zbVar.lud().getAbsolutePath(), file2.getAbsolutePath());
                                zb zbVar4 = zbVar2;
                                if (zbVar4 != null) {
                                    zbVar4.dj(System.currentTimeMillis());
                                }
                                zb zbVar5 = zbVar2;
                                if (zbVar5 != null) {
                                    jYcx = zbVar5.ycx();
                                    jZb = zbVar2.zb();
                                } else {
                                    jYcx = 0;
                                    jZb = 0;
                                }
                                com.bytedance.sdk.openadsdk.core.syc.sya.zb.ycx(tnVar, jYcx, jZb);
                                ycx.zb(file2);
                                z = true;
                                try {
                                    File fileYcx = ycx.ycx(file2);
                                    if (fileYcx != null && fileYcx.exists()) {
                                        ycx.this.fby.put(file2.getName(), fileYcx.getAbsolutePath());
                                    }
                                    ycx.this.ycx(ycx.this.dj(fileYcx), true);
                                } catch (Throwable th2) {
                                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn14xLzlyOHaU=", "a+IsjAK+ZcKjS9RViVXybAo=", "Sfsj", 443);
                                }
                            } catch (Throwable th3) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn14xLzlyOHaU=", "a+IsjAK+ZcKjS9RViVXybAo=", "Sfsj", 447);
                                htf.ycx("PlayableCache", "unzip error: ", th3);
                                com.bytedance.sdk.openadsdk.core.syc.sya.zb.ycx(tnVar, -704, th3.getMessage());
                                z = false;
                            }
                            try {
                                zbVar.lud().delete();
                            } catch (Throwable th4) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th4, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn14xLzlyOHaU=", "a+IsjAK+ZcKjS9RViVXybAo=", "Sfsj", 455);
                            }
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            ycx.this.ycx(interfaceC0120ycx, z);
                        }
                    });
                } else {
                    com.bytedance.sdk.openadsdk.core.syc.sya.zb.ycx(tnVar, zbVar.ycx() != 0 ? zbVar.ycx() : -700, (String) null);
                    ycx.this.ycx(interfaceC0120ycx, false);
                }
            }

            @Override // com.bytedance.sdk.component.ul.ycx.ycx
            public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, IOException iOException) {
                ycx.this.lt.remove(strRy);
                ycx.this.ul.remove(strRy);
                ycx.this.sya.remove(tnVar);
                com.bytedance.sdk.openadsdk.core.syc.sya.zb.ycx(tnVar, -700, iOException.getMessage());
                ycx.this.ycx(interfaceC0120ycx, false);
            }
        });
    }

    public void zb(tn tnVar) {
        if (tnVar == null || tnVar.ci() == null || TextUtils.isEmpty(tnVar.ci().ry()) || !com.bytedance.sdk.openadsdk.dv.lud.ycx("can_cancel_playable", false)) {
            return;
        }
        com.bytedance.sdk.component.ul.zb.ycx ycxVar = this.ul.get(tnVar.ci().ry());
        if (ycxVar != null) {
            ycxVar.zb();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zb {
        long dj;
        long sya;
        long ycx;
        long zb;

        private zb() {
        }

        public zb dj(long j) {
            this.dj = j;
            return this;
        }

        public zb sya(long j) {
            this.sya = j;
            return this;
        }

        public long ycx() {
            return this.zb - this.ycx;
        }

        public long zb() {
            return this.dj - this.sya;
        }

        public zb ycx(long j) {
            this.ycx = j;
            return this;
        }

        public zb zb(long j) {
            this.zb = j;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File dj(File file) {
        File file2 = new File(file, "tt_open_ad_sdk_check_res.dat");
        return lud(file2) ? file2 : new File(file, "tt_open_ad_sdk_check_res.dat");
    }

    public Map<String, String> sya() {
        return this.fby;
    }

    public void zb() {
        if (com.bytedance.sdk.openadsdk.core.ea.zb.ycx().lud() || this.lud.get()) {
            return;
        }
        yzp.ycx(new com.bytedance.sdk.component.fby.zb.sya("PlayableCache_init") { // from class: com.bytedance.sdk.openadsdk.core.syc.sya.ycx.1
            @Override // java.lang.Runnable
            public void run() {
                File[] fileArrListFiles;
                try {
                    String strDj = ycx.this.dj();
                    if (!TextUtils.isEmpty(strDj)) {
                        File file = new File(strDj);
                        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                            for (File file2 : fileArrListFiles) {
                                if (file2 != null) {
                                    try {
                                        File fileYcx = ycx.ycx(file2);
                                        if (fileYcx != null && fileYcx.exists()) {
                                            ycx.this.fby.put(file2.getName(), fileYcx.getAbsolutePath());
                                        }
                                        ycx.this.ycx(ycx.this.dj(fileYcx), true);
                                    } catch (Throwable th) {
                                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn14xLzlyOHaU=", "a+IsjAK+ZcKjS9RViVXx", "Sfsj", 139);
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn14xLzlyOHaU=", "a+IsjAK+ZcKjS9RViVXx", "Sfsj", 145);
                }
                com.bytedance.sdk.openadsdk.wwx.ycx.sya.ycx().ycx(ycx.this.fby);
                ycx.this.lud.set(true);
            }
        });
    }

    public static void zb(File file) {
        sya(file);
        try {
            jc.zb().syc().ycx(file);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn14xLzlyOHaU=", "a+IsjAK+ZcKjS9RViQ==", "S/s5uRGpSsaDQtI=", 501);
        }
    }

    private boolean lud(File file) {
        return file != null && file.exists() && file.isFile() && file.canRead();
    }

    public static ycx ycx() {
        if (ycx == null) {
            synchronized (ycx.class) {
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

    public boolean ycx(tn tnVar) {
        if (this.lud.get() && tnVar != null && tnVar.ci() != null && !TextUtils.isEmpty(tnVar.ci().ry())) {
            try {
                String strYcx = lud.ycx(tnVar.ci().ry());
                return (strYcx == null || TextUtils.isEmpty(this.fby.get(strYcx))) ? false : true;
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn14xLzlyOHaU=", "a+IsjAK+ZcKjS9RViQ==", "U+8+tgK/YcI=", 105);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject ycx(File file, boolean z) {
        byte[] bArrDj;
        String strZb;
        try {
            if (!lud(file) || (bArrDj = ul.dj(file)) == null || bArrDj.length <= 0) {
                return null;
            }
            if (TextUtils.equals(file.getName(), "tt_open_ad_sdk_check_res.dat")) {
                strZb = com.bytedance.sdk.component.utils.ycx.sya(new String(bArrDj));
            } else {
                strZb = com.bytedance.sdk.component.dj.ycx.zb(new String(bArrDj), com.bytedance.sdk.openadsdk.core.ycx.zb());
            }
            if (TextUtils.isEmpty(strZb)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strZb);
            if (z && jSONObject.length() > 0) {
                this.dj.put(file.getParentFile().getName(), jSONObject);
            }
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn14xLzlyOHaU=", "a+IsjAK+ZcKjS9RViQ==", "SesskSC0bMSLYMRSgg==", 178);
            return null;
        }
    }

    public WebResourceResponse ycx(String str, String str2, String str3) {
        String mimeTypeFromExtension;
        File fileYcx;
        try {
            WebResourceResponse webResourceResponseYcx = com.bytedance.sdk.openadsdk.wwx.ycx.sya.ycx().ycx(str3);
            if (webResourceResponseYcx != null) {
                return webResourceResponseYcx;
            }
            if (this.lud.get() && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                try {
                    if (str3.startsWith("http://") || str3.startsWith(UrlConst.HTTPS)) {
                        if (str3.contains("?")) {
                            str3 = str3.split("\\?")[0];
                            if (str3.endsWith("/")) {
                                str3 = str3.substring(0, str3.length() - 1);
                            }
                        }
                    }
                    mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str3));
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn14xLzlyOHaU=", "a+IsjAK+ZcKjS9RViQ==", "XOs5tgK/YcI=", 230);
                    mimeTypeFromExtension = null;
                }
                if (TextUtils.isEmpty(mimeTypeFromExtension)) {
                    return null;
                }
                String strYcx = lud.ycx(str);
                if (TextUtils.isEmpty(strYcx)) {
                    return null;
                }
                String str4 = this.fby.get(strYcx);
                if (!TextUtils.isEmpty(str4)) {
                    fileYcx = new File(str4);
                } else {
                    fileYcx = ycx(new File(dj(), strYcx));
                    if (fileYcx != null && fileYcx.exists()) {
                        this.fby.put(strYcx, fileYcx.getAbsolutePath());
                    }
                }
                if (fileYcx != null && fileYcx.exists()) {
                    String strYcx2 = ycx(str2);
                    if (TextUtils.isEmpty(strYcx2)) {
                        return null;
                    }
                    String strReplace = str3.replace(strYcx2, "");
                    if (!TextUtils.isEmpty(strReplace) && !strReplace.startsWith(UrlConst.HTTPS) && !strReplace.startsWith("http://")) {
                        File file = new File(fileYcx, strReplace);
                        if (file.exists() && ycx(strYcx, strReplace, file) && file.getCanonicalPath().startsWith(fileYcx.getCanonicalPath())) {
                            return new WebResourceResponse(mimeTypeFromExtension, "utf-8", new FileInputStream(file));
                        }
                    }
                }
            }
            return null;
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn14xLzlyOHaU=", "a+IsjAK+ZcKjS9RViQ==", "XOs5tgK/YcI=", 273);
            htf.ycx("PlayableCache", "playable intercept error: ", th2);
        }
        return null;
    }

    public static File ycx(File file) {
        File[] fileArrListFiles;
        if (file != null && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                if (file2 != null && file2.isFile() && "index.html".equals(file2.getName())) {
                    return file;
                }
            }
            for (File file3 : fileArrListFiles) {
                if (file3 != null && file3.isDirectory()) {
                    return ycx(file3);
                }
            }
        }
        return null;
    }

    private String ycx(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("\\?");
        if (strArrSplit != null && strArrSplit.length == 2) {
            String str2 = strArrSplit[0];
            if (str2 != null && str2.endsWith("/")) {
                str = str.substring(0, strArrSplit.length - 1);
            }
            String str3 = strArrSplit[0];
            if (str3 != null && str3.endsWith("index.html")) {
                str = strArrSplit[0];
            }
        }
        return str.replace("index.html", "");
    }

    private boolean ycx(String str, String str2, File file) {
        if (file != null && file.exists()) {
            JSONObject jSONObject = this.dj.get(str);
            if (jSONObject == null) {
                return true;
            }
            String strOptString = jSONObject.optString(str2);
            if (strOptString != null && strOptString.equalsIgnoreCase(lud.ycx(file))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(final InterfaceC0120ycx interfaceC0120ycx, final boolean z) {
        yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.sya.ycx.3
            @Override // java.lang.Runnable
            public void run() {
                InterfaceC0120ycx interfaceC0120ycx2 = interfaceC0120ycx;
                if (interfaceC0120ycx2 != null) {
                    interfaceC0120ycx2.ycx(z);
                }
            }
        });
    }
}
