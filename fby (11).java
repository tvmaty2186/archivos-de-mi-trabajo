package com.bytedance.sdk.openadsdk.component.reward.ycx;

import android.os.Handler;
import android.os.Message;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class fby extends jc implements Handler.Callback {
    int dj;
    private boolean dv;
    private int hf;
    private final Handler htf;
    boolean lt;
    int lud;
    private int oty;
    int sya;
    private boolean thx;
    private int tn;
    private boolean tru;
    protected int ul;
    private int wwx;
    boolean ycx;
    long zb;

    public fby(zb zbVar) {
        super(zbVar);
        this.htf = new Handler(this);
        this.ycx = false;
        this.zb = 0L;
        this.sya = 0;
        this.dj = 0;
        this.lud = 0;
        this.lt = false;
        this.thx = false;
        this.wwx = 0;
        this.dv = false;
        this.oty = 0;
        this.hf = 0;
        this.tru = false;
        this.ul = av.jw(this.jc);
        this.dj = this.jc.qu();
        int iOm = this.jc.om();
        this.lud = iOm;
        this.oty = Math.max(0, this.dj - iOm);
    }

    private boolean dy() {
        if (this.ok.sg) {
            return false;
        }
        int i2 = this.ul;
        return 1 == i2 || 2 == i2;
    }

    private boolean pmi() {
        return this.fby && av.sya(this.ok.zb) && !this.uh.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wie() {
        boolean z = this.dv;
        int i2 = this.lud;
        int i3 = !z ? i2 - this.sya : i2 + this.hf;
        int i4 = com.bytedance.sdk.openadsdk.core.pmi.dj().tru(String.valueOf(this.ok.lt)).lt;
        int i5 = this.dj;
        boolean z2 = false;
        boolean z3 = i5 <= 0 || (((float) i3) / ((float) i5)) * 100.0f >= ((float) i4);
        int iYcx = com.bytedance.sdk.openadsdk.core.pmi.dj().ycx(String.valueOf(this.ok.lt));
        if (iYcx == 0) {
            com.bytedance.sdk.openadsdk.wwx.ycx.ycx ycxVar = this.pmi;
            boolean zLt = ycxVar != null ? ycxVar.lt() : false;
            if (this.syc) {
                zLt = true;
            }
            if (z3 && zLt) {
                z2 = true;
            }
        } else if (iYcx == 1) {
            z2 = z3;
        }
        if (z2) {
            this.ok.dwi.zb(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(int i2) {
        ycx(this.lud);
        if (this.thx) {
            return;
        }
        Handler handler = this.htf;
        handler.sendMessage(handler.obtainMessage(DescriptorProtos$Edition.EDITION_LEGACY_VALUE, this.lud, i2));
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ycx.jc
    public void dj() {
        com.bytedance.sdk.openadsdk.core.widget.zb zbVar;
        if (this.xkz) {
            super.dj();
            if (DeviceUtils.ul() == 0) {
                this.ok.yi = true;
            }
            zb zbVar2 = this.ok;
            if (zbVar2.yi) {
                zbVar2.xz.zb(true);
                sya(true);
            }
            com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar3 = this.ok.ur;
            if ((zbVar3 == null || (zbVar = zbVar3.ok) == null || !zbVar.isShowing()) && ea() && ul() > 0) {
                ycx(0L);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ycx.jc
    public int fby() {
        return this.tn;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 900 || !pmi()) {
            return true;
        }
        int i2 = message.arg1;
        boolean z = false;
        if (this.dv) {
            int i3 = this.lud;
            int i4 = this.hf;
            int i5 = i3 + i4;
            int i6 = this.dj;
            if (i5 < i6) {
                this.hf = i4 + 1;
                Message messageObtain = Message.obtain();
                messageObtain.what = DescriptorProtos$Edition.EDITION_LEGACY_VALUE;
                messageObtain.arg1 = 0;
                this.htf.sendMessageDelayed(messageObtain, 1000L);
            } else {
                this.hf = i6 - i3;
            }
        } else if (i2 > 0) {
            if (this.wwx == 0 && 2 == this.ul) {
                z = true;
            }
            this.ok.xz.dj(true);
            if (!z) {
                this.ok.xz.ycx(String.valueOf(i2), null);
            }
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = DescriptorProtos$Edition.EDITION_LEGACY_VALUE;
            int i7 = i2 - 1;
            messageObtain2.arg1 = i7;
            this.htf.sendMessageDelayed(messageObtain2, 1000L);
            this.sya = i7;
            this.tn = i2;
        } else {
            this.lt = true;
            if (!av.fby(this.jc) || (av.htf(this.jc) && this.pmi.lud())) {
                this.ok.xz.dj(false);
                this.ok.dy.set(true);
                this.ok.ur.ry();
            } else {
                this.ok.xz.sya();
                this.ok.xz.lud(true);
            }
            com.bytedance.sdk.openadsdk.wwx.ycx.ycx ycxVar = this.pmi;
            if (ycxVar == null || ycxVar.lud()) {
                this.syc = true;
            }
            if (this.oty > 0) {
                this.dv = true;
                this.hf++;
                Message messageObtain3 = Message.obtain();
                messageObtain3.what = DescriptorProtos$Edition.EDITION_LEGACY_VALUE;
                messageObtain3.arg1 = 0;
                this.htf.sendMessageDelayed(messageObtain3, 1000L);
            }
            this.tn = 0;
        }
        wie();
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ycx.jc
    public boolean jc() {
        return this.lt;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ycx.jc
    public void jw() {
        if (this.xkz) {
            this.thx = true;
            this.htf.removeMessages(DescriptorProtos$Edition.EDITION_LEGACY_VALUE);
            this.htf.removeMessages(600);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ycx.jc
    public void lt() {
        if (this.xkz && !this.dy) {
            super.lt();
            this.htf.removeCallbacksAndMessages(null);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ycx.jc
    public void lud() {
        if (this.xkz) {
            super.lud();
            jw();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ycx.jc
    public void sya() {
        if (this.xkz) {
            this.fby = true;
            boolean zDy = dy();
            if (zDy) {
                this.pmi.ycx(new com.bytedance.sdk.openadsdk.wwx.ycx.ycx.InterfaceC0146ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.fby.2
                    @Override // com.bytedance.sdk.openadsdk.wwx.ycx.ycx.InterfaceC0146ycx
                    public void ycx(int i2) {
                        if (fby.this.tru) {
                            return;
                        }
                        fby.this.wwx = i2;
                        fby.this.pmi.ycx((com.bytedance.sdk.openadsdk.wwx.ycx.ycx.InterfaceC0146ycx) null);
                        fby.this.zb(i2);
                    }
                });
            }
            this.pmi.ycx();
            if (av.fby(this.jc)) {
                this.ok.rmf.lt();
            }
            this.zb = System.currentTimeMillis();
            if (!zDy) {
                zb(0);
            }
            this.ok.dwi.dqs();
            com.bytedance.sdk.openadsdk.component.reward.ok okVar = this.ok.xf;
            if (okVar != null) {
                okVar.ycx(this.dj);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ycx.jc
    public int ul() {
        return this.sya;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ycx.jc
    public void ycx(boolean z) {
        if (this.wie != null) {
            try {
                com.bytedance.sdk.openadsdk.wwx.ycx.zb zbVarYcx = com.bytedance.sdk.openadsdk.wwx.ycx.dj.ycx().ycx(this.jc, this.wie, zb());
                this.pmi = zbVarYcx;
                zbVarYcx.ycx(this.ok.dwi);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRvhTgAiQJFr3LJcPuUfCl2fWU40WpTo=", "XOs5pQ+9cMaCRtJwjR+hL178", 93);
                com.bytedance.sdk.component.utils.htf.sya("RVIVPlayableNewManager", "PreRender injection exception" + th.getMessage());
            }
            if (this.pmi == null) {
                super.ycx(z);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ycx.jc
    public com.bytedance.sdk.openadsdk.ry.ul zb() {
        return new com.bytedance.sdk.openadsdk.ry.ul() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.fby.1
            @Override // com.bytedance.sdk.openadsdk.ry.ul
            public void ycx() {
                fby.this.wie();
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ycx.jc
    public void ycx() {
        if (this.xkz && !this.ry) {
            super.ycx();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ycx.jc
    public void ycx(int i2) {
        this.sya = i2;
        this.tn = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ycx.jc
    public void ycx(long j) {
        if (this.xkz && this.fby && !this.ok.jc.get() && this.thx) {
            this.thx = false;
            Message messageObtain = Message.obtain();
            messageObtain.what = DescriptorProtos$Edition.EDITION_LEGACY_VALUE;
            messageObtain.arg1 = ul();
            messageObtain.arg2 = this.wwx;
            this.htf.sendMessageDelayed(messageObtain, j);
        }
    }
}
