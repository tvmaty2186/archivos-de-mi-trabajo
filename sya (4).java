package com.bytedance.sdk.openadsdk.zb;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.zg0;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya extends zb {
    private volatile boolean dj;
    private int sya;
    private int zb;

    public sya(int i2, int i3, boolean z) {
        this.zb = 15;
        this.sya = 3;
        if (i2 <= 0) {
            zg0.p("Max count must be positive number!");
            throw null;
        }
        this.zb = i2;
        this.sya = i3;
        this.dj = z;
    }

    private void dj(List<File> list) {
        long jZb;
        int size;
        boolean zYcx;
        if (list != null) {
            try {
                if (list.size() != 0 && !(zYcx = ycx((jZb = zb(list)), (size = list.size())))) {
                    TreeMap treeMap = new TreeMap();
                    for (File file : list) {
                        treeMap.put(Long.valueOf(file.lastModified()), file);
                    }
                    for (Map.Entry entry : treeMap.entrySet()) {
                        if (entry != null && !zYcx) {
                            ((Long) entry.getKey()).getClass();
                            File file2 = (File) entry.getValue();
                            long length = file2.length();
                            if (file2.delete()) {
                                size--;
                                jZb -= length;
                            }
                            if (ycx(file2, jZb, size)) {
                                return;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4gYsyNY7y6dBg==", "b+E5lA+fZtKOXvtPmTWpO1DIJJkG", "V/w4sQawbNOFbN5RiQ==", Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE);
            }
        }
    }

    private void sya(List<File> list) {
        long jZb = zb(list);
        int size = list.size();
        if (ycx(jZb, size)) {
            return;
        }
        for (File file : list) {
            long length = file.length();
            if (file.delete()) {
                size--;
                jZb -= length;
            }
            if (ycx(file, jZb, size)) {
                return;
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.zb.zb
    public void ycx(List<File> list) {
        if (!this.dj) {
            sya(list);
        } else {
            dj(list);
            this.dj = false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.zb.zb
    public boolean ycx(File file, long j, int i2) {
        return i2 <= this.sya;
    }

    @Override // com.bytedance.sdk.openadsdk.zb.zb
    public boolean ycx(long j, int i2) {
        return i2 <= this.zb;
    }

    public sya(int i2, int i3) {
        this.zb = 15;
        this.sya = 3;
        if (i2 > 0) {
            this.zb = i2;
            this.sya = i3;
        } else {
            zg0.p("Max count must be positive number!");
            throw null;
        }
    }
}
