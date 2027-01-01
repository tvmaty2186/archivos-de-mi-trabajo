package com.facebook.yoga;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends YogaNodeJNIBase {
    public final void finalize() throws Throwable {
        try {
            long j = this.f;
            if (j != 0) {
                this.f = 0L;
                YogaNative.jni_YGNodeFinalizeJNI(j);
            }
        } finally {
            super.finalize();
        }
    }
}
