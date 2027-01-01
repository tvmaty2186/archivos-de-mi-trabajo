package com.bytedance.sdk.component.ul;

import android.os.Bundle;
import com.bytedance.sdk.component.zb.ycx.ea;
import com.bytedance.sdk.component.zb.ycx.fby;
import com.bytedance.sdk.component.zb.ycx.ycx.ycx.lud;
import com.bytedance.sdk.openadsdk.pmi.dj;
import defpackage.do3;
import defpackage.j2b;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx {
    private static lud ycx;
    private static sya zb;
    private ea sya;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface sya {
        void ycx(String str, String str2, String str3, int i2, String str4, boolean z, int i3, int i4);

        boolean ycx();

        boolean zb();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface zb {
        void sya(dj djVar);

        void ycx(dj djVar);

        void zb(dj djVar);
    }

    private ycx(C0075ycx c0075ycx) {
        ea.ycx ycxVar = new ea.ycx();
        long j = c0075ycx.ycx;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ea.ycx ycxVarZb = ycxVar.ycx(j, timeUnit).sya(c0075ycx.sya, timeUnit).zb(c0075ycx.zb, timeUnit);
        List<fby> list = c0075ycx.lud;
        if (list != null && list.size() > 0) {
            Iterator<fby> it = c0075ycx.lud.iterator();
            while (it.hasNext()) {
                ycxVarZb.ycx(it.next());
            }
        }
        if (c0075ycx.ul != null) {
            Bundle unused = c0075ycx.ul;
        }
        Set unused2 = c0075ycx.lt;
        ycxVarZb.ycx(c0075ycx.dj);
        this.sya = ycxVarZb.ycx();
    }

    public static boolean lt() {
        sya syaVar = zb;
        if (syaVar == null) {
            return false;
        }
        return syaVar.ycx();
    }

    public static boolean lud() {
        lud ludVar = ycx;
        if (ludVar == null) {
            return false;
        }
        return ludVar.ycx();
    }

    public static boolean ul() {
        sya syaVar = zb;
        if (syaVar == null) {
            return false;
        }
        return syaVar.zb();
    }

    public static void ycx(String str, String str2, String str3, int i2, String str4, boolean z, int i3, int i4) {
        sya syaVar = zb;
        if (syaVar == null) {
            return;
        }
        syaVar.ycx(str, str2, str3, i2, str4, z, i3, i4);
    }

    public com.bytedance.sdk.component.ul.zb.ycx dj() {
        return new com.bytedance.sdk.component.ul.zb.ycx(this.sya);
    }

    public ea fby() {
        return this.sya;
    }

    public com.bytedance.sdk.component.ul.zb.zb sya() {
        return new com.bytedance.sdk.component.ul.zb.zb(this.sya);
    }

    public com.bytedance.sdk.component.ul.zb.dj zb() {
        return new com.bytedance.sdk.component.ul.zb.dj(this.sya);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.ul.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0075ycx {
        zb dj;
        private Set<String> lt;
        private Bundle ul;
        final List<fby> lud = new ArrayList();
        int ycx = 10000;
        int zb = 10000;
        int sya = 10000;

        private static int ycx(String str, long j, TimeUnit timeUnit) {
            if (j < 0) {
                zg0.p(do3.i(str, " < 0"));
                return 0;
            }
            if (timeUnit == null) {
                j2b.o("unit == null");
                return 0;
            }
            long millis = timeUnit.toMillis(j);
            if (millis > 2147483647L) {
                zg0.p(do3.i(str, " too large."));
                return 0;
            }
            if (millis != 0 || j <= 0) {
                return (int) millis;
            }
            zg0.p(do3.i(str, " too small."));
            return 0;
        }

        public C0075ycx sya(long j, TimeUnit timeUnit) {
            this.sya = ycx("timeout", j, timeUnit);
            return this;
        }

        public C0075ycx zb(long j, TimeUnit timeUnit) {
            this.zb = ycx("timeout", j, timeUnit);
            return this;
        }

        public C0075ycx ycx(long j, TimeUnit timeUnit) {
            this.ycx = ycx("timeout", j, timeUnit);
            return this;
        }

        public C0075ycx ycx(fby fbyVar) {
            this.lud.add(fbyVar);
            return this;
        }

        public C0075ycx ycx(zb zbVar) {
            this.dj = zbVar;
            return this;
        }

        public C0075ycx ycx(boolean z) {
            return this;
        }

        public ycx ycx() {
            return new ycx(this);
        }
    }

    public static void ycx(lud ludVar) {
        ycx = ludVar;
    }

    public static void ycx() {
        com.bytedance.sdk.component.ul.sya.dj.ycx(com.bytedance.sdk.component.ul.sya.dj.ycx.DEBUG);
    }

    public static void ycx(sya syaVar) {
        zb = syaVar;
    }
}
