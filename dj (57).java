package com.bytedance.sdk.openadsdk.core.xkz.sya;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.ul;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.lud;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import defpackage.js1;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj {
    public static final List<String> ycx = Arrays.asList(MimeTypes.VIDEO_MP4, MimeTypes.VIDEO_H263);
    private static final ConcurrentHashMap<String, Boolean> zb = new ConcurrentHashMap<>();

    public static void ycx(tn tnVar) throws Throwable {
        lud ludVarOas;
        ArrayList<lud.ycx> arrayListYcx;
        tn tnVar2;
        if (tnVar == null || !lud.ycx(tnVar) || (ludVarOas = tnVar.oas()) == null || (arrayListYcx = ludVarOas.ycx()) == null || arrayListYcx.isEmpty()) {
            return;
        }
        int size = arrayListYcx.size();
        int i2 = 0;
        while (i2 < size) {
            lud.ycx ycxVar = arrayListYcx.get(i2);
            i2++;
            lud.ycx ycxVar2 = ycxVar;
            String strDj = ycxVar2.dj();
            if (TextUtils.isEmpty(strDj)) {
                tnVar2 = tnVar;
            } else {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx.lud ludVar = new com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx.lud(pmi.ycx(), 0, 0);
                com.bytedance.sdk.openadsdk.core.xkz.ycx ycxVarYcx = ludVar.ycx(strDj, (File) null, new ArrayList());
                if (ycxVarYcx != null) {
                    ycxVar2.ycx(ycxVarYcx.ycx());
                    ycxVar2.ycx(ycxVarYcx.ok());
                }
                tnVar2 = tnVar;
                ycx(tnVar2, "vast_content", ycxVarYcx, jElapsedRealtime, ludVar.lt);
            }
            ycx(tnVar2, ycxVar2);
            tnVar = tnVar2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zb(tn tnVar, File file, lud.ycx ycxVar, long j) throws Throwable {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx.lud ludVar = new com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx.lud(pmi.ycx(), 0, 0);
        com.bytedance.sdk.openadsdk.core.xkz.ycx ycxVarYcx = ludVar.ycx((String) null, file, new ArrayList());
        if (ycxVarYcx != null) {
            ycxVar.ycx(ycxVarYcx.ycx());
            ycxVar.ycx(ycxVarYcx.ok());
        }
        zb(tnVar, ycxVar.sya(), true, j);
        ycx(tnVar, "vast_url", ycxVarYcx, jElapsedRealtime, ludVar.lt);
        zb();
    }

    private static double zb(String str) {
        if (str == null) {
            str = "";
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1664118616) {
            return (iHashCode == 1331848029 && str.equals(MimeTypes.VIDEO_MP4)) ? 1.5d : 1.0d;
        }
        str.equals(MimeTypes.VIDEO_H263);
        return 1.0d;
    }

    private static void zb() {
        File[] fileArrListFiles;
        File fileYcx = ycx(pmi.ycx());
        if (fileYcx == null || (fileArrListFiles = fileYcx.listFiles()) == null || fileArrListFiles.length <= 5) {
            return;
        }
        Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.bytedance.sdk.openadsdk.core.xkz.sya.dj.2
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
            public int compare(File file, File file2) {
                if (file.lastModified() < file2.lastModified()) {
                    return -1;
                }
                return file.lastModified() > file2.lastModified() ? 1 : 0;
            }
        });
        int length = fileArrListFiles.length - 5;
        for (int i2 = 0; i2 < fileArrListFiles.length && i2 < length; i2++) {
            File file = fileArrListFiles[i2];
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zb(tn tnVar, final String str, final boolean z, final long j) {
        com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), tnVar, tnVar.lud(), "track_url_request_result", new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.core.xkz.sya.dj.3
            @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
            public JSONObject sya() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", str);
                    jSONObject.put("duration", j);
                    jSONObject.put("success", z);
                    return jSONObject;
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGF/J804lGxA==", "be8+gTaoYMuTDoQ=", "XOs5tAeZcdOSS/NcmBA=", 344);
                    return jSONObject;
                }
            }
        });
    }

    public static void zb(final tn tnVar, final String str, final com.bytedance.sdk.openadsdk.core.xkz.ycx ycxVar, final long j, final com.bytedance.sdk.openadsdk.core.xkz.ycx.zb.ycx ycxVar2) {
        com.bytedance.sdk.openadsdk.dj.sya.ycx(new com.bytedance.sdk.component.fby.zb.sya("vast_parser2") { // from class: com.bytedance.sdk.openadsdk.core.xkz.sya.dj.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", SystemClock.elapsedRealtime() - j);
                    com.bytedance.sdk.openadsdk.core.xkz.ycx ycxVar3 = ycxVar;
                    String str2 = "load_vast_fail";
                    if (ycxVar3 == null) {
                        com.bytedance.sdk.openadsdk.core.xkz.ycx.zb.ycx ycxVar4 = ycxVar2;
                        if (ycxVar4 != null) {
                            jSONObject.put("error_code", ycxVar4.ycx);
                        }
                    } else if (TextUtils.isEmpty(ycxVar3.jw()) || TextUtils.isEmpty(ycxVar.lt()) || ycxVar.fby() <= 0.0d) {
                        jSONObject.put("error_code", -3);
                    } else {
                        str2 = "load_vast_success";
                    }
                    com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar, str, str2, jSONObject);
                    com.bytedance.sdk.openadsdk.core.xkz.ycx ycxVar5 = ycxVar;
                    if (ycxVar5 == null || ycxVar5.zb() == null || !TextUtils.isEmpty(ycxVar.zb().lud())) {
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("error_code", 1000);
                        jSONObject2.put(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, "1000:Image url is null");
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGF/J804lGxA==", "be8+gTaoYMuTDoI=", "Sfsj", 404);
                    }
                    com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar, str, "load_vast_icon_fail", jSONObject2);
                    ycxVar.ycx((com.bytedance.sdk.openadsdk.core.xkz.zb) null);
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGF/J804lGxA==", "be8+gTaoYMuTDoI=", "Sfsj", TTAdConstant.IMAGE_CODE);
                }
            }
        });
    }

    public static double ycx(int i2, double d, int i3, int i4, int i5, @Nullable String str) {
        double dYcx = ycx(i2, d, i3, i4);
        return (1.0d / ((dYcx + 1.0d) + ycx(i5))) * zb(str);
    }

    private static double ycx(int i2, double d, int i3, int i4) {
        return (d > 0.0d ? Math.abs(d - (i4 > 0 ? ((double) i3) / ((double) i4) : 0.0d)) : 0.0d) + (i2 > 0 ? Math.abs((i2 - i3) / i2) : 0.0d);
    }

    private static double ycx(int i2) {
        int iMax = Math.max(i2, 0);
        if (700 > iMax || iMax > 1500) {
            return Math.min(Math.abs(700 - iMax) / 700.0f, Math.abs(1500 - iMax) / 1500.0f);
        }
        return 0.0d;
    }

    public static void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) throws Throwable {
        List<tn> listLud = ycxVar.lud();
        if (listLud != null) {
            Iterator<tn> it = listLud.iterator();
            while (it.hasNext()) {
                ycx(it.next());
            }
        }
    }

    private static void ycx(final tn tnVar, final lud.ycx ycxVar) throws Throwable {
        File fileYcx;
        String strSya = ycxVar.sya();
        if (TextUtils.isEmpty(strSya)) {
            return;
        }
        StringBuilder sbN = js1.n(strSya);
        sbN.append(tnVar.ac());
        final String string = sbN.toString();
        ConcurrentHashMap<String, Boolean> concurrentHashMap = zb;
        if (concurrentHashMap.containsKey(string) || (fileYcx = ycx(string)) == null) {
            return;
        }
        if (fileYcx.exists() && fileYcx.length() > 0) {
            zb(tnVar, fileYcx, ycxVar, 0L);
            return;
        }
        concurrentHashMap.put(string, Boolean.TRUE);
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.sdk.component.ul.zb.ycx ycxVarDj = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().dj();
        ycxVarDj.sya(strSya);
        ycxVarDj.ycx(fileYcx.getParent(), fileYcx.getName());
        ycxVarDj.dj(strSya);
        ycxVarDj.zb(new com.bytedance.sdk.component.ul.ycx.ycx() { // from class: com.bytedance.sdk.openadsdk.core.xkz.sya.dj.1
            @Override // com.bytedance.sdk.component.ul.ycx.ycx
            public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, com.bytedance.sdk.component.ul.zb zbVar) throws Throwable {
                if (zbVar.lt() && zbVar.lud() != null && zbVar.lud().exists()) {
                    dj.zb(tnVar, zbVar.lud(), ycxVar, SystemClock.elapsedRealtime() - jElapsedRealtime);
                } else {
                    dj.zb(tnVar, ycxVar.sya(), false, SystemClock.elapsedRealtime() - jElapsedRealtime);
                }
                dj.zb.remove(string);
            }

            @Override // com.bytedance.sdk.component.ul.ycx.ycx
            public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, IOException iOException) {
                dj.zb(tnVar, ycxVar.sya(), false, SystemClock.elapsedRealtime() - jElapsedRealtime);
                dj.zb.remove(string);
            }
        });
    }

    public static File ycx(String str) {
        String strYcx = com.bytedance.sdk.component.utils.lud.ycx(str);
        if (strYcx == null) {
            return null;
        }
        return new File(ycx(pmi.ycx()), strYcx);
    }

    private static File ycx(Context context) {
        return ul.zb(context, new File(CacheDirFactory.getRootDir()).getName() + "/vast");
    }

    public static void ycx(final tn tnVar, final String str, final com.bytedance.sdk.openadsdk.core.xkz.ycx ycxVar, final long j, final com.bytedance.sdk.openadsdk.core.xkz.ycx.zb.ycx ycxVar2) {
        com.bytedance.sdk.openadsdk.dj.sya.ycx(new com.bytedance.sdk.component.fby.zb.sya("vast_parser1") { // from class: com.bytedance.sdk.openadsdk.core.xkz.sya.dj.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", SystemClock.elapsedRealtime() - j);
                    jSONObject.put("from", str);
                    if (ycxVar != null) {
                        tn tnVar2 = tnVar;
                        com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar2, tnVar2.lud(), "track_load_vast_success", jSONObject);
                        return;
                    }
                    com.bytedance.sdk.openadsdk.core.xkz.ycx.zb.ycx ycxVar3 = ycxVar2;
                    if (ycxVar3 != null) {
                        jSONObject.put("error_code", ycxVar3.ycx);
                    }
                    tn tnVar3 = tnVar;
                    com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar3, tnVar3.lud(), "track_load_vast_fail", jSONObject);
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGF/J804lGxA==", "be8+gTaoYMuTDoM=", "Sfsj", 368);
                }
            }
        });
    }
}
