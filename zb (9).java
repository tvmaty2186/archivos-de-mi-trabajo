package com.bytedance.sdk.openadsdk.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.explorestack.protobuf.openrtb.LossReason;
import com.mbridge.msdk.MBridgeConstans;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ij6;
import java.io.File;
import java.io.FileFilter;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    private static final HashMap<String, zb> ycx = new HashMap<>();
    private static final HashMap<String, ycx> zb = new HashMap<>();
    private final ycx dj;
    private final String lud;

    @SuppressLint({"StaticFieldLeak"})
    private final Context sya;

    private zb(Context context, String str) {
        this.sya = context;
        ycx ycxVar = zb.get(str);
        this.dj = ycxVar == null ? new ycx(str) : ycxVar;
        this.lud = str;
    }

    public boolean dj(String str) {
        return this.dj.ul(str);
    }

    public void sya(String str) {
        this.dj.lt(str);
    }

    public void ycx() {
        File[] fileArrListFiles;
        try {
            boolean zUl = com.bytedance.sdk.openadsdk.core.jc.ul(this.lud);
            File file = new File(this.sya.getDataDir(), zUl ? "files" : "shared_prefs");
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.common.zb.1
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    if (file2 != null) {
                        return file2.getName().contains(zb.this.lud);
                    }
                    return false;
                }
            })) != null) {
                for (File file2 : fileArrListFiles) {
                    if (zUl) {
                        try {
                            com.bytedance.sdk.component.utils.ul.sya(file2);
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "euoBmgC9ZeSBSd9Y", "WOIolBGdZcujS9RViQ==", 134);
                        }
                    } else {
                        this.sya.deleteSharedPreferences(file2.getName().replace(".xml", ""));
                    }
                }
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "euoBmgC9ZeSBSd9Y", "WOIolBGdZcujS9RViQ==", 139);
        }
        try {
            File file3 = new File(zb());
            if (file3.exists() && file3.isDirectory()) {
                com.bytedance.sdk.component.utils.ul.sya(file3);
            }
        } catch (Throwable th3) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "euoBmgC9ZeSBSd9Y", "WOIolBGdZcujS9RViQ==", 151);
        }
    }

    public String zb(String str) {
        try {
            String strZb = this.dj.zb(str);
            if (TextUtils.isEmpty(strZb)) {
                return null;
            }
            return strZb;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "euoBmgC9ZeSBSd9Y", "XOs5sQKoaA==", LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE);
            return null;
        }
    }

    private String zb() {
        return CacheDirFactory.getICacheDir().ycx();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        protected final String ycx;
        private final HashSet<String> ul = new HashSet<>();
        String zb = "material_data";
        String sya = "has_played";
        String dj = "create_time";
        String lud = "in_use_process";
        String lt = "req_id";

        public ycx(String str) {
            this.ycx = TextUtils.isEmpty(str) ? "" : str;
        }

        public long dj(String str) {
            try {
                return com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx(ycx(str), this.dj, 0L);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "euoBmgC9ZeSBSd9YyCKwC1rtJZA=", "XOs5oQqxbA==", 303);
                return 0L;
            }
        }

        public void fby(String str) {
            try {
                com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx(ycx(str));
                this.ul.remove(str);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "euoBmgC9ZeSBSd9YyCKwC1rtJZA=", "WOIolBE=", 362);
            }
        }

        public void lt(String str) {
            try {
                com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx(ycx(str), this.lud, com.bytedance.sdk.component.utils.thx.zb(com.bytedance.sdk.openadsdk.core.pmi.ycx()));
                this.ul.add(str);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "euoBmgC9ZeSBSd9YyCKwC1rtJZA=", "SOs5vA2JesI=", Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE);
            }
        }

        public boolean lud(String str) {
            try {
                return com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx(ycx(str), this.sya, true);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "euoBmgC9ZeSBSd9YyCKwC1rtJZA=", "U+8+pQ+9cMKE", Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY_VALUE);
                return true;
            }
        }

        public String sya(String str) {
            try {
                return com.bytedance.sdk.openadsdk.uh.dj.ycx.zb(ycx(str), this.lt, (String) null);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "euoBmgC9ZeSBSd9YyCKwC1rtJZA=", "XOs5pwatQOM=", 294);
                return null;
            }
        }

        public boolean ul(String str) {
            try {
                String strYcx = ycx(str);
                String strZb = com.bytedance.sdk.openadsdk.uh.dj.ycx.zb(strYcx, this.lud, "");
                if (TextUtils.isEmpty(strZb)) {
                    return false;
                }
                if (!strZb.equals(com.bytedance.sdk.component.utils.thx.zb(com.bytedance.sdk.openadsdk.core.pmi.ycx())) || this.ul.contains(str)) {
                    return true;
                }
                com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx(strYcx, this.lud, "");
                return false;
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "euoBmgC9ZeSBSd9YyCKwC1rtJZA=", "Uv0EmzavbA==", 339);
                return true;
            }
        }

        public void ycx(AdSlot adSlot, String str, String str2) {
            try {
                String codeId = adSlot.getCodeId();
                String strYcx = ycx(codeId);
                com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx(strYcx, this.sya, Boolean.FALSE);
                com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx(strYcx, this.dj, Long.valueOf(System.currentTimeMillis()));
                com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx(strYcx, this.zb, str);
                com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx(strYcx, this.lud, "");
                com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx(strYcx, this.lt, str2);
                this.ul.remove(codeId);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "euoBmgC9ZeSBSd9YyCKwC1rtJZA=", "SO87kA==", 354);
            }
        }

        public String zb(String str) {
            try {
                return com.bytedance.sdk.openadsdk.uh.dj.ycx.zb(ycx(str), this.zb, (String) null);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "euoBmgC9ZeSBSd9YyCKwC1rtJZA=", "XOs5sQKoaA==", 286);
                return null;
            }
        }

        public String ycx(String str) {
            if (TextUtils.isEmpty(str)) {
                str = MBridgeConstans.ENDCARD_URL_TYPE_PL;
            }
            return ij6.q(new StringBuilder(), this.ycx, "_cache_", str);
        }
    }

    public static zb ycx(String str) {
        zb zbVar;
        HashMap<String, zb> map = ycx;
        zb zbVar2 = map.get(str);
        if (zbVar2 != null) {
            return zbVar2;
        }
        synchronized (zb.class) {
            try {
                zbVar = map.get(str);
                if (zbVar == null) {
                    zbVar = new zb(com.bytedance.sdk.openadsdk.core.pmi.ycx(), str);
                    map.put(str, zbVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zbVar;
    }

    public static void ycx(String str, ycx ycxVar) {
        zb.put(str, ycxVar);
    }

    public void ycx(String str, tn tnVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strSya = this.dj.sya(str);
        String strAc = tnVar != null ? tnVar.ac() : "";
        if (TextUtils.isEmpty(strSya) || TextUtils.isEmpty(strAc) || strSya.equals(strAc)) {
            this.dj.fby(str);
        }
    }

    public void ycx(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
        tn tnVarUl;
        if ((ycxVar != null && ycxVar.ul() != null && ycxVar.ul().oiz()) || ycxVar == null || adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm()) || (tnVarUl = ycxVar.ul()) == null || tnVarUl.zs() == 2) {
            return;
        }
        try {
            this.dj.ycx(adSlot, ycxVar.ok(), ycxVar.sya());
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "euoBmgC9ZeSBSd9Y", "SO87kA==", 180);
        }
    }

    public boolean ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, boolean z) {
        if (ycxVar == null || !ycxVar.lt()) {
            return false;
        }
        if (z) {
            Iterator<tn> it = ycxVar.lud().iterator();
            while (it.hasNext()) {
                if (!ycx(it.next())) {
                    it.remove();
                }
            }
        }
        return ycxVar.lt();
    }

    public String ycx(String str, long j) {
        long jDj = this.dj.dj(str);
        boolean zLud = this.dj.lud(str);
        if (System.currentTimeMillis() - jDj >= j || zLud) {
            return null;
        }
        return zb(str);
    }

    private boolean ycx(tn tnVar) {
        if (tnVar != null) {
            return av.sya(tnVar) || tnVar.ci() != null;
        }
        return false;
    }
}
