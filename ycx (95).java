package com.bytedance.sdk.openadsdk.core.lud;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.lud;
import com.bytedance.sdk.component.utils.ul;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.syc.sya.sya;
import com.bytedance.sdk.openadsdk.dy.dj;
import com.bytedance.sdk.openadsdk.dy.zb;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    private final List<String> ycx = new CopyOnWriteArrayList();
    private final sya zb = new sya(5, 5, true);
    private final ConcurrentHashMap<String, Long> sya = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.lud.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class C0100ycx {
        private static final ycx ycx = new ycx();
    }

    private boolean sya(String str) {
        return !this.ycx.contains(str);
    }

    private void ycx(tn tnVar) {
        tn.ycx ycxVarJp;
        String strJw;
        if (tnVar == null || (ycxVarJp = tnVar.jp()) == null || (strJw = ycxVarJp.jw()) == null || !strJw.contains("music_url")) {
            return;
        }
        sya();
        String strZb = ycxVarJp.zb();
        if (TextUtils.isEmpty(strZb)) {
            try {
                new JSONObject().put("result", 0);
            } catch (JSONException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V7SyWC7k=", "dvs+nACfaMSIT/pcghCnLUk=", "S/womQy9beqVWd5e", Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
                htf.sya("MusicCacheManager", e.getMessage());
            }
            ycx(0, -1L, 10001, "music url string is null");
            return;
        }
        File fileZb = zb(strZb);
        if (fileZb == null) {
            return;
        }
        fileZb.getPath();
        if (ycx(fileZb)) {
            ycx(2, -1L, -1, null);
        } else {
            ycx(tnVar, strZb, fileZb);
        }
    }

    public void zb() {
        File fileYcx = ycx(pmi.ycx());
        fileYcx.getAbsolutePath();
        try {
            this.zb.ycx(fileYcx);
        } catch (IOException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V7SyWC7k=", "dvs+nACfaMSIT/pcghCnLUk=", "T/wkmC6pes6DbN5RiTKhK1Pr", 231);
            htf.ycx("MusicCacheManager", "trimFileCache fail", e);
        }
    }

    public void sya() {
        dj.ycx("music_preload_start", false, new zb() { // from class: com.bytedance.sdk.openadsdk.core.lud.ycx.2
            @Override // com.bytedance.sdk.openadsdk.dy.zb
            public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                com.bytedance.sdk.openadsdk.dy.ycx.dj djVarYcx = com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("music_preload_start");
                djVarYcx.ycx();
                return djVarYcx;
            }
        });
    }

    public File zb(String str) {
        String strYcx = lud.ycx(str);
        if (strYcx == null) {
            return null;
        }
        File fileYcx = ycx(pmi.ycx());
        fileYcx.getAbsoluteFile();
        return new File(fileYcx, strYcx);
    }

    public static ycx ycx() {
        return C0100ycx.ycx;
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
        List<tn> listLud = ycxVar.lud();
        if (listLud == null || listLud.size() == 0) {
            return;
        }
        for (int i2 = 0; i2 < listLud.size(); i2++) {
            tn tnVar = listLud.get(i2);
            if (tnVar != null) {
                ycx(tnVar);
            }
        }
    }

    public InputStream ycx(String str) {
        File fileZb = zb(str);
        if (fileZb == null || !ycx(fileZb)) {
            return null;
        }
        try {
            return new FileInputStream(fileZb);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V7SyWC7k=", "dvs+nACfaMSIT/pcghCnLUk=", "XOs5sQqvYuSBSd9YvwWyLVrj", 89);
            htf.sya("MusicCacheManager", e.getMessage());
            return null;
        }
    }

    private File ycx(Context context) {
        return ul.zb(context, new File(CacheDirFactory.getRootDir()).getName() + "/music");
    }

    private boolean ycx(File file) {
        return file.exists() && file.length() != 0;
    }

    private void ycx(tn tnVar, String str, File file) {
        if (sya(str)) {
            this.sya.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            com.bytedance.sdk.component.ul.zb.ycx ycxVarDj = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().dj();
            ycxVarDj.sya(str);
            ycxVarDj.ycx(file.getParent(), file.getName());
            ycxVarDj.dj(str);
            this.ycx.add(str);
            ycxVarDj.zb(new com.bytedance.sdk.component.ul.ycx.ycx() { // from class: com.bytedance.sdk.openadsdk.core.lud.ycx.1
                @Override // com.bytedance.sdk.component.ul.ycx.ycx
                public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, com.bytedance.sdk.component.ul.zb zbVar) {
                    zbVar.sya();
                    zbVar.ycx();
                    String strDj = syaVar.dj();
                    Long l = (Long) ycx.this.sya.get(strDj);
                    if (zbVar.lt() && zbVar.lud() != null && zbVar.lud().exists()) {
                        zbVar.lud();
                        if (l != null) {
                            ycx.this.sya.remove(strDj);
                            ycx.this.ycx(1, SystemClock.elapsedRealtime() - l.longValue(), -1, null);
                        }
                        try {
                            ul.zb(zbVar.lud());
                        } catch (IOException e) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V7SyWC7k=", "dvs+nACfaMSIT/pcghCnLUmqfA==", "VOAfkBCsZsmTTw==", 196);
                            htf.sya("MusicCacheManager", e.getMessage());
                        }
                    }
                    if (zbVar.lt() || l == null) {
                        return;
                    }
                    ycx.this.ycx(0, SystemClock.elapsedRealtime() - l.longValue(), -2, "http response status code isn't 200");
                }

                @Override // com.bytedance.sdk.component.ul.ycx.ycx
                public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, IOException iOException) {
                    Long l = (Long) ycx.this.sya.get(syaVar.dj());
                    if (l != null) {
                        ycx.this.ycx(0, SystemClock.elapsedRealtime() - l.longValue(), -2, "http response status code isn't 200");
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(final int i2, final long j, final int i3, final String str) {
        dj.ycx("music_preload_finish", false, new zb() { // from class: com.bytedance.sdk.openadsdk.core.lud.ycx.3
            @Override // com.bytedance.sdk.openadsdk.dy.zb
            public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", i2);
                long j2 = j;
                if (j2 != -1) {
                    jSONObject.put("load_duration", j2);
                }
                com.bytedance.sdk.openadsdk.dy.ycx.dj djVarZb = com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("music_preload_finish").zb(jSONObject.toString());
                if (!TextUtils.isEmpty(str)) {
                    djVarZb.zb(i3);
                    djVarZb.lt(str);
                }
                djVarZb.ycx();
                return djVarZb;
            }
        });
    }

    public void ycx(final boolean z) {
        dj.ycx("music_cache", false, new zb() { // from class: com.bytedance.sdk.openadsdk.core.lud.ycx.4
            @Override // com.bytedance.sdk.openadsdk.dy.zb
            public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", z);
                com.bytedance.sdk.openadsdk.dy.ycx.dj djVarZb = com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("music_cache").zb(jSONObject.toString());
                djVarZb.ycx();
                return djVarZb;
            }
        });
    }
}
