package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class ok extends YogaNodeJNIBase {
    public void finalize() throws Throwable {
        try {
            ry();
        } finally {
            super.finalize();
        }
    }

    public void ry() {
        long j = this.ycx;
        if (j != 0) {
            this.ycx = 0L;
            YogaNative.jni_YGNodeFinalizeJNI(j);
        }
    }
}
