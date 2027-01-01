package com.iab.omid.library.vungle.devicevolume;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    public float a(int i2, int i3) {
        if (i3 <= 0 || i2 <= 0) {
            return 0.0f;
        }
        float f = i2 / i3;
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }
}
