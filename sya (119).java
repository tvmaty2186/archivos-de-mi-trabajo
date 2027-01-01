package com.bytedance.sdk.component.lud.zb.sya.ycx.zb;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.lud.wie;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya implements wie {
    private final wie ycx;
    private final com.bytedance.sdk.component.lud.zb.sya.ycx.ycx zb;

    public sya(wie wieVar, com.bytedance.sdk.component.lud.zb.sya.ycx.ycx ycxVar) {
        this.ycx = wieVar;
        this.zb = ycxVar;
    }

    @Override // com.bytedance.sdk.component.lud.ycx
    public boolean zb(String str) {
        return this.ycx.zb(str);
    }

    public sya(wie wieVar) {
        this(wieVar, null);
    }

    @Override // com.bytedance.sdk.component.lud.ycx
    public boolean ycx(String str, Bitmap bitmap) {
        return this.ycx.ycx(str, bitmap);
    }

    @Override // com.bytedance.sdk.component.lud.ycx
    public Bitmap ycx(String str) {
        return this.ycx.ycx(str);
    }
}
