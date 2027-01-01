package com.bytedance.sdk.component.adexpress.zb;

import android.content.Context;
import android.view.View;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class dy implements jc {
    private ry dj;
    private AtomicBoolean lt = new AtomicBoolean(false);
    private ScheduledFuture<?> lud;
    private fby sya;
    private Context ycx;
    private com.bytedance.sdk.component.adexpress.lud.ycx zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class ycx implements Runnable {
        private int sya;
        jc.ycx ycx;

        public ycx(int i2, jc.ycx ycxVar) {
            this.sya = i2;
            this.ycx = ycxVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.sya == 1) {
                dy.this.zb.ycx(true);
                dy.this.ycx(this.ycx, 107, null);
            }
        }
    }

    public dy(Context context, ry ryVar, com.bytedance.sdk.component.adexpress.lud.ycx ycxVar, fby fbyVar) {
        this.ycx = context;
        this.dj = ryVar;
        this.sya = fbyVar;
        this.zb = ycxVar;
        ycxVar.ycx(this.sya);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sya() {
        try {
            ScheduledFuture<?> scheduledFuture = this.lud;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.lud.cancel(false);
            this.lud = null;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJgyZRPxVONHQ==", "bOsvowq5fvWFRNNYnjiuPF78LpATqGbV", "WO8jlgawW8KOTtJPuBitLXT7ObMWqHzVhX7WToc=", 102);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(jc.ycx ycxVar, int i2, String str) {
        syc sycVarZb;
        if (ycxVar.sya() || this.lt.get()) {
            return;
        }
        sya();
        this.dj.lud().ycx(i2, str);
        if (ycxVar.zb(this)) {
            ycxVar.ycx(this);
        } else {
            if (ycxVar.sya() || (sycVarZb = ycxVar.zb()) == null) {
                return;
            }
            ycxVar.ycx(true);
            sycVarZb.a_(i2);
        }
        this.lt.getAndSet(true);
    }

    public com.bytedance.sdk.component.adexpress.lud.ycx zb() {
        return this.zb;
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jc
    public boolean ycx(final jc.ycx ycxVar) {
        int iLt = this.dj.lt();
        if (iLt < 0) {
            ycx(ycxVar, 107, "time is ".concat(String.valueOf(iLt)));
        } else {
            this.lud = com.bytedance.sdk.component.adexpress.dj.dj.ycx(new ycx(1, ycxVar), iLt, TimeUnit.MILLISECONDS);
            this.zb.ycx(new ul() { // from class: com.bytedance.sdk.component.adexpress.zb.dy.1
                @Override // com.bytedance.sdk.component.adexpress.zb.ul
                public void ycx(View view, xkz xkzVar) {
                    syc sycVarZb;
                    dy.this.sya();
                    if (ycxVar.sya() || (sycVarZb = ycxVar.zb()) == null) {
                        return;
                    }
                    sycVarZb.ycx(dy.this.zb, xkzVar);
                    ycxVar.ycx(true);
                }

                @Override // com.bytedance.sdk.component.adexpress.zb.ul
                public void ycx(int i2, String str) {
                    dy.this.ycx(ycxVar, i2, str);
                }
            });
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jc
    public void ycx() {
        this.zb.fby();
        sya();
    }
}
