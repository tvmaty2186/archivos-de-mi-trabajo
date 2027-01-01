package com.bykv.vk.openvk.ycx.ycx.zb.ycx.ycx;

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx implements com.bykv.vk.openvk.ycx.ycx.ycx.ycx.zb {
    private String ycx = "video_reward_full";
    private String zb = "video_brand";
    private String sya = "video_splash";
    private String dj = "video_default";
    private String lud = null;
    private String lt = null;
    private String ul = null;
    private String fby = null;
    private String jw = null;

    private List<com.bykv.vk.openvk.ycx.ycx.ycx.ycx.ycx> lt() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.bykv.vk.openvk.ycx.ycx.ycx.ycx.ycx(new File(ycx()).listFiles(), com.bykv.vk.openvk.ycx.ycx.zb.ycx.sya()));
        arrayList.add(new com.bykv.vk.openvk.ycx.ycx.ycx.ycx.ycx(new File(zb()).listFiles(), com.bykv.vk.openvk.ycx.ycx.zb.ycx.zb()));
        arrayList.add(new com.bykv.vk.openvk.ycx.ycx.ycx.ycx.ycx(new File(lud()).listFiles(), com.bykv.vk.openvk.ycx.ycx.zb.ycx.dj()));
        arrayList.add(new com.bykv.vk.openvk.ycx.ycx.ycx.ycx.ycx(new File(sya()).listFiles(), com.bykv.vk.openvk.ycx.ycx.zb.ycx.lud()));
        return arrayList;
    }

    private Set<String> ul() {
        HashSet hashSet = new HashSet();
        for (com.bykv.vk.openvk.ycx.ycx.zb.ycx.ycx ycxVar : com.bykv.vk.openvk.ycx.ycx.zb.ycx.ycx.ycx.values()) {
            if (ycxVar != null && ycxVar.ycx() != null) {
                com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVarYcx = ycxVar.ycx();
                hashSet.add(com.bykv.vk.openvk.ycx.ycx.zb.dj.zb.zb(syaVarYcx.lud(), syaVarYcx.wie()).getAbsolutePath());
                hashSet.add(com.bykv.vk.openvk.ycx.ycx.zb.dj.zb.sya(syaVarYcx.lud(), syaVarYcx.wie()).getAbsolutePath());
            }
        }
        for (com.bykv.vk.openvk.ycx.ycx.zb.ycx.zb.zb zbVar : com.bykv.vk.openvk.ycx.ycx.zb.ycx.zb.sya.ycx.values()) {
            if (zbVar != null && zbVar.ycx() != null) {
                com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVarYcx2 = zbVar.ycx();
                hashSet.add(com.bykv.vk.openvk.ycx.ycx.zb.dj.zb.zb(syaVarYcx2.lud(), syaVarYcx2.wie()).getAbsolutePath());
                hashSet.add(com.bykv.vk.openvk.ycx.ycx.zb.dj.zb.sya(syaVarYcx2.lud(), syaVarYcx2.wie()).getAbsolutePath());
            }
        }
        return hashSet;
    }

    private static void ycx(File[] fileArr, int i2, Set<String> set) {
        if (i2 >= 0 && fileArr != null) {
            try {
                if (fileArr.length > i2) {
                    List listAsList = Arrays.asList(fileArr);
                    Collections.sort(listAsList, new Comparator<File>() { // from class: com.bykv.vk.openvk.ycx.ycx.zb.ycx.ycx.ycx.1
                        @Override // java.util.Comparator
                        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
                        public int compare(File file, File file2) {
                            long jLastModified = file2.lastModified() - file.lastModified();
                            if (jLastModified == 0) {
                                return 0;
                            }
                            return jLastModified < 0 ? -1 : 1;
                        }
                    });
                    while (i2 < listAsList.size()) {
                        File file = (File) listAsList.get(i2);
                        if (set != null && !set.contains(file.getAbsolutePath())) {
                            ((File) listAsList.get(i2)).delete();
                        }
                        i2++;
                    }
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5O1kmNAq89Se0o2wC9as+F", "duspnAKfaMSIT/NUnjitOFc=", "WOIolBGfaMSITw==", 187);
            }
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.zb
    public synchronized void dj() {
        try {
            Set<String> setUl = null;
            for (com.bykv.vk.openvk.ycx.ycx.ycx.ycx.ycx ycxVar : lt()) {
                File[] fileArrYcx = ycxVar.ycx();
                if (fileArrYcx != null && fileArrYcx.length >= ycxVar.zb()) {
                    if (setUl == null) {
                        setUl = ul();
                    }
                    int iZb = ycxVar.zb() - 2;
                    if (iZb < 0) {
                        iZb = 0;
                    }
                    ycx(ycxVar.ycx(), iZb, setUl);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public String lud() {
        if (this.ul == null) {
            this.ul = this.lud + File.separator + this.zb;
            File file = new File(this.ul);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.ul;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.zb
    public String sya() {
        if (this.jw == null) {
            this.jw = this.lud + File.separator + this.dj;
            File file = new File(this.jw);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.jw;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.zb
    public String zb() {
        if (this.fby == null) {
            this.fby = this.lud + File.separator + this.sya;
            File file = new File(this.fby);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.fby;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.zb
    public long zb(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar) {
        if (TextUtils.isEmpty(syaVar.lud()) || TextUtils.isEmpty(syaVar.wie())) {
            return 0L;
        }
        return com.bykv.vk.openvk.ycx.ycx.zb.dj.zb.ycx(syaVar.lud(), syaVar.wie());
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.zb
    public String ycx() {
        if (this.lt == null) {
            this.lt = this.lud + File.separator + this.ycx;
            File file = new File(this.lt);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.lt;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.zb
    public boolean ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar) {
        if (TextUtils.isEmpty(syaVar.lud()) || TextUtils.isEmpty(syaVar.wie())) {
            return false;
        }
        return new File(syaVar.lud(), syaVar.wie()).exists();
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.zb
    public void ycx(String str) {
        this.lud = str;
    }
}
