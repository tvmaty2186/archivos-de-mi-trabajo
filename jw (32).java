package com.bytedance.sdk.component.adexpress.dynamic.dj;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class jw {
    public float ycx;
    public float zb;

    public jw(float f, float f2) {
        this.ycx = f;
        this.zb = f2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            jw jwVar = (jw) obj;
            if (Float.compare(jwVar.ycx, this.ycx) == 0 && Float.compare(jwVar.zb, this.zb) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.ycx), Float.valueOf(this.zb)});
    }
}
