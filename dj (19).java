package com.bytedance.sdk.openadsdk.component.reward;

import android.graphics.SurfaceTexture;
import android.os.CountDownTimer;
import com.bytedance.sdk.openadsdk.core.model.tn;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj implements com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya {
    private com.bytedance.sdk.openadsdk.core.syc.dj.ycx.InterfaceC0119ycx fby;
    private final com.bykv.vk.openvk.ycx.ycx.ycx.zb.ycx sya;
    private long ul;
    private final ycx ycx;
    private final tn zb;
    private boolean dj = true;
    private long lud = 0;
    private boolean lt = false;

    public dj(tn tnVar, com.bytedance.sdk.openadsdk.dj.ul ulVar) {
        com.bykv.vk.openvk.ycx.ycx.ycx.zb.ycx ycxVar = new com.bykv.vk.openvk.ycx.ycx.ycx.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.dj.1
        };
        this.sya = ycxVar;
        this.zb = tnVar;
        com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVarCi = tnVar.ci();
        long j = 10;
        long jLt = zbVarCi != null ? (long) zbVarCi.lt() : 10L;
        if (jLt <= 0) {
            zbVarCi.ycx(10.0d);
        } else {
            j = jLt;
        }
        this.ycx = new ycx(j * 1000, ycxVar, ulVar);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public void dj() {
        this.ycx.ry();
    }

    public long dy() {
        return this.ul;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public com.bykv.vk.openvk.ycx.ycx.ycx.ycx ea() {
        return this.ycx;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public int fby() {
        return 0;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public int jc() {
        return com.bykv.vk.openvk.ycx.ycx.zb.dj.ycx.ycx(this.ycx.fby, this.ycx.ycx);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public long jw() {
        return this.ycx.dy();
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public long lt() {
        return this.ycx.wie();
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public void lud() {
        dj();
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb ok() {
        return null;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public boolean ry() {
        return this.ycx.zb();
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public void sya() {
        this.ycx.ea();
        com.bytedance.sdk.openadsdk.dj.lud.zb.syc.ycx ycxVar = new com.bytedance.sdk.openadsdk.dj.lud.zb.syc.ycx();
        ycxVar.zb(lt());
        ycxVar.dj(jw());
        ycxVar.sya(ul());
        com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.zb(this.sya, ycxVar);
        com.bytedance.sdk.openadsdk.core.syc.dj.ycx.InterfaceC0119ycx interfaceC0119ycx = this.fby;
        if (interfaceC0119ycx != null) {
            interfaceC0119ycx.ycx(1);
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public boolean syc() {
        return false;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public long ul() {
        return 0L;
    }

    public com.bykv.vk.openvk.ycx.ycx.ycx.zb.ycx wie() {
        return this.sya;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public boolean xkz() {
        return false;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public boolean ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar) {
        this.lt = syaVar.ea();
        if (syaVar.jc() > 0) {
            this.ycx.zb(syaVar.jc());
        }
        syaVar.zb(com.bytedance.sdk.openadsdk.dv.lud.ycx("player_force_raw_url", 0) == 1);
        com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.ycx(this.zb, this.sya, syaVar);
        this.ycx.ea();
        com.bytedance.sdk.openadsdk.core.syc.dj.ycx.InterfaceC0119ycx interfaceC0119ycx = this.fby;
        if (interfaceC0119ycx != null) {
            interfaceC0119ycx.ycx(1);
        }
        return true;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public void zb() {
        this.ycx.ok();
        com.bytedance.sdk.openadsdk.dj.lud.zb.syc.ycx ycxVar = new com.bytedance.sdk.openadsdk.dj.lud.zb.syc.ycx();
        ycxVar.zb(lt());
        ycxVar.dj(jw());
        ycxVar.sya(ul());
        ycxVar.ycx(dy());
        com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.ycx(this.sya, ycxVar);
        com.bytedance.sdk.openadsdk.core.syc.dj.ycx.InterfaceC0119ycx interfaceC0119ycx = this.fby;
        if (interfaceC0119ycx != null) {
            interfaceC0119ycx.ycx(2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx implements com.bykv.vk.openvk.ycx.ycx.ycx.ycx {
        private long dj;
        private long fby;
        private long jw;
        private CountDownTimer lt;
        private int lud = 0;
        private final com.bytedance.sdk.openadsdk.dj.ul sya;
        private com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx ul;
        private final long ycx;
        private final com.bykv.vk.openvk.ycx.ycx.ycx.zb.ycx zb;

        public ycx(long j, com.bykv.vk.openvk.ycx.ycx.ycx.zb.ycx ycxVar, com.bytedance.sdk.openadsdk.dj.ul ulVar) {
            this.ycx = j;
            this.zb = ycxVar;
            this.sya = ulVar;
        }

        public long dy() {
            return this.ycx;
        }

        public void ea() {
            if (this.lud == 1) {
                return;
            }
            this.lud = 1;
            final long jDy = dy();
            if (this.dj >= jDy) {
                this.dj = 0L;
            }
            final long j = jDy - this.dj;
            CountDownTimer countDownTimer = new CountDownTimer(j, 200L) { // from class: com.bytedance.sdk.openadsdk.component.reward.dj.ycx.1
                @Override // android.os.CountDownTimer
                public void onFinish() {
                    if (ycx.this.ul != null) {
                        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx ycxVar = ycx.this.ul;
                        long j2 = jDy;
                        ycxVar.ycx(j2, j2);
                    }
                    ycx.this.lud = 4;
                    ycx.this.fby = jDy;
                    ycx.this.dj = jDy;
                    if (ycx.this.ul != null) {
                        ycx.this.ul.ycx(ycx.this.wie(), 100);
                    }
                    com.bytedance.sdk.openadsdk.dj.lud.zb.syc.ycx ycxVar2 = new com.bytedance.sdk.openadsdk.dj.lud.zb.syc.ycx();
                    ycxVar2.zb(jDy);
                    ycxVar2.dj(jDy);
                    ycxVar2.sya(ycx.this.xkz());
                    ycxVar2.dj(ycx.this.syc());
                    ycxVar2.ycx(ycx.this.jw());
                    com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.zb(ycx.this.zb, ycxVar2, ycx.this.sya);
                }

                @Override // android.os.CountDownTimer
                public void onTick(long j2) {
                    long j3 = (j - j2) + ycx.this.dj;
                    ycx.this.fby = j3;
                    if (ycx.this.ul != null) {
                        ycx.this.ul.ycx(j3, jDy);
                    }
                }
            };
            this.lt = countDownTimer;
            countDownTimer.start();
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx
        public boolean fby() {
            return this.lud == 0;
        }

        public void jc() {
            this.fby = 0L;
            ea();
        }

        public long jw() {
            return this.jw;
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx
        public boolean lt() {
            return this.lud == 1;
        }

        public void ok() {
            this.lud = 2;
            this.dj = this.fby;
            CountDownTimer countDownTimer = this.lt;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.lt = null;
            }
        }

        public void ry() {
            this.lud = 0;
            CountDownTimer countDownTimer = this.lt;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.lt = null;
            }
            if (this.ul != null) {
                this.ul = null;
            }
        }

        public int syc() {
            return 0;
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx
        public boolean ul() {
            return this.lud == 2;
        }

        public long wie() {
            return this.fby;
        }

        public long xkz() {
            return 0L;
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx
        public boolean zb() {
            return this.lud == 4;
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx
        public int dj() {
            return 0;
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx
        public int lud() {
            return 0;
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx
        public boolean sya() {
            return false;
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx
        public boolean ycx() {
            return false;
        }

        public void ycx(long j) {
            this.jw = j;
        }

        public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx ycxVar) {
            this.ul = ycxVar;
        }

        public void zb(long j) {
            this.dj = j;
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public boolean ycx(float f) {
        return false;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public void ycx(long j) {
        this.ul = j;
        ycx ycxVar = this.ycx;
        if (ycxVar != null) {
            ycxVar.ycx(j);
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public void ycx(boolean z, int i2) {
        dj();
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public void ycx(SurfaceTexture surfaceTexture) {
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public void ycx(boolean z, String str) {
        this.lt = z;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx ycxVar) {
        this.ycx.ycx(ycxVar);
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.syc.dj.ycx.InterfaceC0119ycx interfaceC0119ycx) {
        this.fby = interfaceC0119ycx;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public void ycx() {
        this.ycx.jc();
    }
}
