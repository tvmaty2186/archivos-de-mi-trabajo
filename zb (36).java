package com.bytedance.sdk.openadsdk.component.reward.sya.zb;

import android.os.Handler;
import android.os.Message;
import com.bytedance.sdk.component.utils.tru;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb implements tru.ycx {
    private long dj;
    private long sya;
    private ycx zb;
    private Handler ycx = new tru(this);
    private boolean lud = false;
    private boolean lt = false;
    private int ul = 10000;
    private int fby = 10000;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        void ycx();

        void ycx(EnumC0090zb enumC0090zb);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.sya.zb.zb$zb, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum EnumC0090zb {
        NORMAL,
        TIMEOUT,
        DISCONNECTED
    }

    private void dj() {
        if (this.lud && this.lt && System.currentTimeMillis() - this.sya >= this.ul) {
            this.lt = false;
            ycx ycxVar = this.zb;
            if (ycxVar != null) {
                ycxVar.ycx(EnumC0090zb.TIMEOUT);
            }
            ycx();
        }
    }

    private void sya() {
        if (!this.lud || this.zb == null) {
            return;
        }
        this.sya = System.currentTimeMillis();
        this.lt = true;
        this.zb.ycx();
        this.ycx.removeMessages(2);
        this.ycx.sendEmptyMessageDelayed(2, this.fby);
        this.ycx.removeMessages(1);
        this.ycx.sendEmptyMessageDelayed(1, this.ul);
    }

    public void ycx(ycx ycxVar) {
        if (this.lud) {
            return;
        }
        this.zb = ycxVar;
        this.lud = true;
        this.lt = false;
        this.ycx.sendEmptyMessage(1);
        if (ycxVar != null) {
            ycxVar.ycx(EnumC0090zb.NORMAL);
        }
    }

    public void zb() {
        if (this.lud && this.lt) {
            this.dj = System.currentTimeMillis();
            this.lt = false;
            this.ycx.removeMessages(2);
            ycx ycxVar = this.zb;
            if (ycxVar != null) {
                ycxVar.ycx(EnumC0090zb.NORMAL);
            }
        }
    }

    public void ycx(int i2) {
        this.ul = i2;
    }

    public void ycx() {
        this.lud = false;
        this.lt = false;
        this.ycx.removeMessages(1);
        this.ycx.removeMessages(2);
        this.zb = null;
    }

    @Override // com.bytedance.sdk.component.utils.tru.ycx
    public void ycx(Message message) {
        int i2 = message.what;
        if (i2 == 1) {
            sya();
        } else {
            if (i2 != 2) {
                return;
            }
            dj();
        }
    }

    public void zb(int i2) {
        this.fby = i2;
    }
}
