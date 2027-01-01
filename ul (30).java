package com.bytedance.sdk.openadsdk.core.ry.zb;

import android.content.Context;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.wie;
import com.bytedance.sdk.component.adexpress.zb.fby;
import com.bytedance.sdk.component.adexpress.zb.jc;
import com.bytedance.sdk.component.adexpress.zb.ry;
import com.bytedance.sdk.component.adexpress.zb.syc;
import com.bytedance.sdk.component.adexpress.zb.xkz;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.core.jc.dy;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ul implements jc {
    private ScheduledFuture<?> dj;
    private dy lt;
    private AtomicBoolean lud = new AtomicBoolean(false);
    private ry sya;
    private Context ycx;
    private com.bytedance.sdk.openadsdk.core.ry.lt.dj zb;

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
                ul.this.zb.ycx(true);
                ul.this.ycx(this.ycx, Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, "real time out" + ul.this.sya.lt());
            }
        }
    }

    public ul(Context context, com.bytedance.sdk.openadsdk.core.ry.lt.dj djVar, fby fbyVar, ry ryVar) {
        this.ycx = context;
        this.zb = djVar;
        this.sya = ryVar;
        this.zb.ycx(fbyVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(jc.ycx ycxVar, int i2, String str) {
        syc sycVarZb;
        if (ycxVar.sya() || this.lud.get()) {
            return;
        }
        zb();
        wie wieVar = new wie();
        wieVar.ycx(i2);
        wieVar.ycx(str);
        ((com.bytedance.sdk.openadsdk.core.ry.lt.ycx) this.sya).rmy().ycx(wieVar);
        if (ycxVar.zb(this)) {
            ycxVar.ycx(this);
        } else {
            if (ycxVar.sya() || (sycVarZb = ycxVar.zb()) == null) {
                return;
            }
            ycxVar.ycx(true);
            sycVarZb.a_(i2);
        }
        this.lud.getAndSet(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb() {
        try {
            ScheduledFuture<?> scheduledFuture = this.dj;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.dj.cancel(false);
            this.dj = null;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJqyI1a2FOJH7Q=", "bskomzG5Z8OFWP5TmBSyK17+OZoR", "WO8jlgawW8KOTtJPuBitLXT7ObMWqHzVhX7WToc=", 167);
            htf.sya("RenderInterceptor", "remove ugen time out task fail", th.getMessage());
        }
    }

    public void ycx(dy dyVar) {
        this.lt = dyVar;
        this.zb.ycx(dyVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jc
    public boolean ycx(final jc.ycx ycxVar) {
        int iLt = this.sya.lt();
        if (iLt < 0 && !(this.zb instanceof com.bytedance.sdk.openadsdk.core.ry.lt.ycx.lt)) {
            ycx(ycxVar, Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, "time is ".concat(String.valueOf(iLt)));
        } else {
            if (!(this.zb instanceof com.bytedance.sdk.openadsdk.core.ry.lt.ycx.lt)) {
                this.dj = yzp.ycx().schedule(new ycx(1, ycxVar), iLt, TimeUnit.MILLISECONDS);
            }
            this.zb.ycx(new com.bytedance.sdk.component.adexpress.zb.ul() { // from class: com.bytedance.sdk.openadsdk.core.ry.zb.ul.1
                @Override // com.bytedance.sdk.component.adexpress.zb.ul
                public void ycx(View view, xkz xkzVar) {
                    ul.this.zb();
                    if (ycxVar.sya()) {
                        return;
                    }
                    wie wieVar = new wie();
                    wieVar.ycx(0);
                    boolean z = ul.this.zb instanceof com.bytedance.sdk.openadsdk.core.ry.lt.ycx.lt;
                    ul ulVar = ul.this;
                    if (z) {
                        ulVar.sya.lud().lt();
                    } else {
                        ((com.bytedance.sdk.openadsdk.core.ry.lt.ycx) ulVar.sya).rmy().ycx(wieVar);
                    }
                    ul.this.sya.lud().jw();
                    syc sycVarZb = ycxVar.zb();
                    if (sycVarZb == null) {
                        return;
                    }
                    sycVarZb.ycx(ul.this.zb, xkzVar);
                    ycxVar.ycx(true);
                }

                @Override // com.bytedance.sdk.component.adexpress.zb.ul
                public void ycx(int i2, String str) {
                    ul.this.ycx(ycxVar, i2, str);
                }
            });
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jc
    public void ycx() {
    }
}
