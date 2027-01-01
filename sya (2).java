package com.bytedance.ycx;

import android.content.Context;
import com.bytedance.ycx.ycx.lt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface dj {
        ExecutorService ycx();
    }

    /* JADX INFO: renamed from: com.bytedance.ycx.sya$sya, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface InterfaceC0154sya {
        long ycx();

        void ycx(String str);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        byte[] ycx(byte[] bArr);

        byte[] zb(byte[] bArr);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface zb<T extends com.bytedance.ycx.ycx> {
        void ycx(ArrayList<T> arrayList, boolean z);
    }

    public static com.bytedance.ycx.dj ycx(Context context, lud ludVar) {
        lt.ycx(context);
        return new com.bytedance.ycx.ycx.zb(context, ludVar);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class lud {
        private boolean dj;
        private boolean fby;
        private boolean lt;
        private ycx lud;
        private final String sya;
        private dj ul;
        private final HashMap<Class<? extends com.bytedance.ycx.ycx>, com.bytedance.ycx.zb<? extends com.bytedance.ycx.ycx>> ycx = new HashMap<>();
        private final HashSet<String> zb = new HashSet<>();
        private long jw = 3000;
        private int jc = 2;
        private boolean ea = false;

        public lud(String str) {
            this.sya = str;
        }

        public void dj(boolean z) {
            if (this.dj) {
                return;
            }
            this.ea = z;
        }

        public int fby() {
            return this.jc;
        }

        public boolean jw() {
            return this.ea;
        }

        public final boolean lt() {
            return this.lt;
        }

        public final HashMap<Class<? extends com.bytedance.ycx.ycx>, com.bytedance.ycx.zb<? extends com.bytedance.ycx.ycx>> lud() {
            return this.ycx;
        }

        public final lud sya(boolean z) {
            if (this.dj) {
                return this;
            }
            this.fby = z;
            return this;
        }

        public long ul() {
            return this.jw;
        }

        public final lud ycx(Class<? extends com.bytedance.ycx.ycx> cls, com.bytedance.ycx.zb<? extends com.bytedance.ycx.ycx> zbVar) {
            if (!this.dj && cls != null && zbVar != null) {
                String strDj = zbVar.dj();
                if (!this.zb.contains(strDj)) {
                    this.zb.add(strDj);
                    this.ycx.put(cls, zbVar);
                }
            }
            return this;
        }

        public abstract boolean ycx();

        public dj zb() {
            return this.ul;
        }

        public final void zb(boolean z) {
            this.dj = z;
        }

        public final ycx dj() {
            return this.lud;
        }

        public final String sya() {
            return this.sya;
        }

        public final lud ycx(dj djVar) {
            if (this.dj) {
                return this;
            }
            this.ul = djVar;
            return this;
        }

        public final lud ycx(ycx ycxVar) {
            if (this.dj) {
                return this;
            }
            this.lud = ycxVar;
            return this;
        }

        public final lud ycx(boolean z) {
            if (this.dj) {
                return this;
            }
            this.lt = z;
            return this;
        }

        public lud ycx(long j) {
            if (this.dj) {
                return this;
            }
            this.jw = j;
            return this;
        }

        public lud ycx(int i2) {
            if (this.dj) {
                return this;
            }
            this.jc = i2;
            return this;
        }
    }

    public static void ycx(boolean z) {
        com.bytedance.ycx.ycx.ycx.ycx(z);
    }
}
