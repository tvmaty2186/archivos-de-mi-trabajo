package com.bytedance.sdk.openadsdk.component.lt;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.oty.sya;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetConstant;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb implements Handler.Callback {
    private long ea;
    private long jc;
    private boolean ok;
    private ycx sya;
    private boolean ul;
    private final com.bytedance.sdk.openadsdk.component.fby.ycx zb;
    private Handler ycx = new Handler(Looper.myLooper(), this);
    private int dj = 0;
    private int lud = 5;
    private int lt = 0;
    private final int fby = 1000;
    private int jw = 1000;

    public zb(com.bytedance.sdk.openadsdk.component.fby.ycx ycxVar) {
        this.zb = ycxVar;
    }

    public void dj() {
        Handler handler = this.ycx;
        if (handler != null) {
            handler.removeMessages(100);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        if (message.what == 100 && this.ycx != null) {
            int i2 = message.arg1;
            ycx(i2);
            if (i2 > 0) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 100;
                messageObtain.arg1 = i2 - 1;
                this.ycx.sendMessageDelayed(messageObtain, this.jw);
            }
        }
        return true;
    }

    public void lud() {
        this.ycx.removeCallbacksAndMessages(null);
        this.ycx = null;
    }

    public void sya() {
        if (this.ycx != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 100;
            messageObtain.arg1 = this.dj;
            this.ycx.sendMessage(messageObtain);
        }
    }

    public void ycx(int i2, float f, boolean z) {
        com.bytedance.sdk.openadsdk.component.fby.ycx ycxVar;
        if ((i2 == 1 || i2 == 2) && this.ok != z) {
            this.ok = z;
            if (i2 == 1 && (ycxVar = this.zb) != null) {
                ycxVar.ycx(z);
            }
            if (z) {
                try {
                    this.jw = (int) (1000.0f / f);
                    this.ea = System.currentTimeMillis();
                    return;
                } catch (Throwable th) {
                    sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J9yJA=", "b9oMhROTecKOa9NpgwGMKULhOIEruWXXhVg=", "VOAMlgC5ZcKSS8NY", AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA);
                }
            } else {
                long jCurrentTimeMillis = (System.currentTimeMillis() - this.ea) + this.jc;
                this.jc = jCurrentTimeMillis;
                com.bytedance.sdk.openadsdk.component.fby.ycx ycxVar2 = this.zb;
                if (ycxVar2 != null) {
                    ycxVar2.ycx(jCurrentTimeMillis);
                }
            }
            this.jw = 1000;
        }
    }

    public void zb() {
        Handler handler = this.ycx;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(100, this.lud, 0));
        }
    }

    public void zb(int i2) {
        this.lt = Math.min(i2, this.lud);
    }

    public void ycx(float f) {
        int i2 = (int) f;
        this.lud = i2;
        if (i2 <= 0) {
            this.lud = 5;
        }
    }

    public void ycx(ycx ycxVar) {
        this.sya = ycxVar;
    }

    public int ycx() {
        return this.lt;
    }

    public void ycx(int i2) {
        this.dj = i2;
        int i3 = this.lud - i2;
        this.zb.zb(((long) i3) * 1000);
        boolean z = true;
        if (i2 <= 0) {
            ycx ycxVar = this.sya;
            if (ycxVar != null && !this.ul) {
                ycxVar.sya();
                this.ul = true;
            }
            i2 = 0;
        }
        ycx ycxVar2 = this.sya;
        if (ycxVar2 != null) {
            int iMax = Math.max(this.lt - i3, 0);
            if (i2 != 0 && i3 < this.lt) {
                z = false;
            }
            ycxVar2.ycx(iMax, z);
        }
    }
}
