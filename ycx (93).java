package com.bytedance.sdk.openadsdk.core.jw;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.settings.ea;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    private static volatile long sya;
    private static volatile ycx ycx;
    private static volatile boolean zb;
    private final Queue<C0099ycx> dj = new LinkedList();
    private final ea lt = pmi.dj();
    private Handler lud;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.jw.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class C0099ycx {
        private final long ycx;
        private final String zb;

        private C0099ycx(long j, String str) {
            this.ycx = j;
            this.zb = str;
        }
    }

    private ycx() {
    }

    private synchronized void ycx(long j) {
        try {
            if (this.lud == null) {
                this.lud = new Handler(Looper.getMainLooper());
            }
            this.lud.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jw.ycx.1
                @Override // java.lang.Runnable
                public void run() {
                    ycx.this.ycx(false);
                }
            }, j);
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized boolean zb(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iAeu = this.lt.aeu();
        long jRmf = this.lt.rmf();
        if (this.dj.size() <= 0 || this.dj.size() < iAeu) {
            this.dj.offer(new C0099ycx(jCurrentTimeMillis, str));
        } else {
            long jAbs = Math.abs(jCurrentTimeMillis - this.dj.peek().ycx);
            if (jAbs <= jRmf) {
                zb(jRmf - jAbs);
                return true;
            }
            this.dj.poll();
            this.dj.offer(new C0099ycx(jCurrentTimeMillis, str));
        }
        return false;
    }

    public synchronized String sya() {
        String str;
        try {
            HashMap map = new HashMap();
            for (C0099ycx c0099ycx : this.dj) {
                if (map.containsKey(c0099ycx.zb)) {
                    map.put(c0099ycx.zb, Integer.valueOf(((Integer) map.get(c0099ycx.zb)).intValue() + 1));
                } else {
                    map.put(c0099ycx.zb, 1);
                }
            }
            str = "";
            int i2 = Integer.MIN_VALUE;
            for (String str2 : map.keySet()) {
                int iIntValue = ((Integer) map.get(str2)).intValue();
                if (i2 < iIntValue) {
                    str = str2;
                    i2 = iIntValue;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return str;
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

    public synchronized boolean ycx(String str) {
        try {
            if (zb(str)) {
                ycx(true);
                ycx(sya);
            } else {
                ycx(false);
            }
        } catch (Throwable th) {
            throw th;
        }
        return zb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void ycx(boolean z) {
        zb = z;
    }

    public synchronized boolean zb() {
        return zb;
    }

    private synchronized void zb(long j) {
        sya = j;
    }
}
