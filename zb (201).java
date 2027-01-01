package com.bytedance.adsdk.ugeno.jc.zb;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb extends com.bytedance.adsdk.ugeno.zb.ycx<com.bytedance.adsdk.ugeno.jc.zb.ycx> {
    private com.bytedance.adsdk.ugeno.jc.zb.ycx qt;

    public zb(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.zb.ycx
    public com.bytedance.adsdk.ugeno.zb.ycx.C0057ycx jc() {
        return new ycx(this);
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    /* JADX INFO: renamed from: sya, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.ugeno.jc.zb.ycx ycx() {
        com.bytedance.adsdk.ugeno.jc.zb.ycx ycxVar = new com.bytedance.adsdk.ugeno.jc.zb.ycx(this.zb);
        this.qt = ycxVar;
        ycxVar.ycx(this);
        return this.qt;
    }

    @Override // com.bytedance.adsdk.ugeno.zb.ycx, com.bytedance.adsdk.ugeno.zb.sya
    public void zb() {
        this.qt.setEventMap(this.kt);
        super.zb();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx extends com.bytedance.adsdk.ugeno.zb.ycx.C0057ycx {
        protected int hf;

        public ycx(com.bytedance.adsdk.ugeno.zb.ycx ycxVar) {
            super(ycxVar);
            this.hf = -1;
        }

        private int ycx(String str) {
            String[] strArrSplit;
            if (TextUtils.isEmpty(str) || (strArrSplit = str.split("\\|")) == null || strArrSplit.length <= 0) {
                return -1;
            }
            int iZb = 0;
            for (String str2 : strArrSplit) {
                iZb |= zb(str2);
            }
            return iZb;
        }

        private int zb(String str) {
            str.getClass();
            switch (str) {
                case "bottom":
                    return 80;
                case "center":
                    return 17;
                case "center_vertical":
                    return 16;
                case "top":
                    return 48;
                case "left":
                    return 3;
                case "right":
                    return 5;
                case "center_horizontal":
                    return 1;
                default:
                    return -1;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.zb.ycx.C0057ycx
        public void ycx(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            super.ycx(context, str, str2);
            if (TextUtils.equals(str, "layoutGravity")) {
                this.hf = ycx(str2);
            }
        }

        @Override // com.bytedance.adsdk.ugeno.zb.ycx.C0057ycx
        /* JADX INFO: renamed from: zb, reason: merged with bridge method [inline-methods] */
        public FrameLayout.LayoutParams ycx() {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) this.ycx, (int) this.zb);
            layoutParams.leftMargin = (int) this.lt;
            layoutParams.rightMargin = (int) this.ul;
            layoutParams.topMargin = (int) this.fby;
            layoutParams.bottomMargin = (int) this.jw;
            layoutParams.gravity = this.hf;
            return layoutParams;
        }
    }
}
