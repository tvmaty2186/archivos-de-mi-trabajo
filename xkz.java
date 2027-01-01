package com.bytedance.sdk.openadsdk.common;

import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class xkz {
    private final com.bytedance.sdk.openadsdk.common.ycx.zb dj;
    private dy lt;
    private boolean lud;
    private final Runnable sya;
    private com.bytedance.sdk.openadsdk.common.ycx.InterfaceC0087ycx ul;
    private final com.bytedance.sdk.openadsdk.component.reward.ycx.zb ycx;
    private final String zb;

    private xkz(ycx ycxVar) {
        this.ycx = ycxVar.ycx;
        this.zb = ycxVar.zb;
        this.sya = ycxVar.sya;
        this.dj = ycxVar.dj;
        this.lud = ycxVar.lud;
        this.lt = ycxVar.lt;
        this.ul = ycxVar.ul;
    }

    public com.bytedance.sdk.openadsdk.common.ycx.zb dj() {
        return this.dj;
    }

    public dy lt() {
        return this.lt;
    }

    public boolean lud() {
        return this.lud;
    }

    public Runnable sya() {
        return this.sya;
    }

    public com.bytedance.sdk.openadsdk.common.ycx.InterfaceC0087ycx ul() {
        return this.ul;
    }

    public com.bytedance.sdk.openadsdk.component.reward.ycx.zb ycx() {
        return this.ycx;
    }

    public String zb() {
        return this.zb;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        private final com.bytedance.sdk.openadsdk.common.ycx.zb dj;
        private final Runnable sya;
        private final com.bytedance.sdk.openadsdk.component.reward.ycx.zb ycx;
        private final String zb;
        private boolean lud = false;
        private dy lt = null;
        private com.bytedance.sdk.openadsdk.common.ycx.InterfaceC0087ycx ul = null;

        public ycx(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar, String str, Runnable runnable, com.bytedance.sdk.openadsdk.common.ycx.zb zbVar2) {
            this.ycx = zbVar;
            this.zb = str;
            this.sya = runnable;
            this.dj = zbVar2;
        }

        public xkz ycx() {
            if (this.ycx == null) {
                zg0.p("RewardFullContext cannot be null");
                return null;
            }
            if (this.sya == null) {
                zg0.p("Runnable finishAction cannot be null");
                return null;
            }
            if (this.dj != null) {
                return new xkz(this);
            }
            zg0.p("SkipResultHandler cannot be null");
            return null;
        }

        public ycx ycx(boolean z) {
            this.lud = z;
            return this;
        }

        public ycx ycx(dy dyVar) {
            this.lt = dyVar;
            return this;
        }

        public ycx ycx(com.bytedance.sdk.openadsdk.common.ycx.InterfaceC0087ycx interfaceC0087ycx) {
            this.ul = interfaceC0087ycx;
            return this;
        }
    }
}
