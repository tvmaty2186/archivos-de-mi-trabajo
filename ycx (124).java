package com.bytedance.sdk.openadsdk.core.xkz.zb;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx extends sya implements Comparable<ycx> {
    public long ycx;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.xkz.zb.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class C0126ycx {
        private sya.EnumC0125sya sya = sya.EnumC0125sya.TRACKING_URL;
        private final String ycx;
        private final long zb;

        public C0126ycx(String str, long j) {
            this.ycx = str;
            this.zb = j;
        }

        public ycx ycx() {
            return new ycx(this.zb, this.ycx, this.sya, Boolean.FALSE);
        }
    }

    public ycx(long j, String str, sya.EnumC0125sya enumC0125sya, Boolean bool) {
        super(str, enumC0125sya, bool);
        this.ycx = j;
    }

    public static int ycx(String str) {
        if (TextUtils.isEmpty(str)) {
            return Integer.MIN_VALUE;
        }
        String[] strArrSplit = str.split(":");
        if (strArrSplit.length == 3) {
            try {
                return (int) ((Float.parseFloat(strArrSplit[2]) * 1000.0f) + (Integer.parseInt(strArrSplit[1]) * 60000) + (Integer.parseInt(strArrSplit[0]) * 3600000));
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGF/J91YFJ3Fie", "be8+gSK+esiMX8NYvAOvL0nrPoY3rmjEi0/F", "S+8/hgada9SPRsJJiT6mLkjrOQ==", 39);
            }
        }
        return Integer.MIN_VALUE;
    }

    public String toString() {
        return super.toString();
    }

    public long ycx() {
        return this.ycx;
    }

    public boolean ycx(long j) {
        return this.ycx <= j && !dj();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
    public int compareTo(ycx ycxVar) {
        if (ycxVar == null) {
            return 1;
        }
        long j = this.ycx;
        long j2 = ycxVar.ycx;
        if (j > j2) {
            return 1;
        }
        return j < j2 ? -1 : 0;
    }
}
