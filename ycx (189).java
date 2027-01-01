package com.bytedance.sdk.component.lud.zb.sya.ycx.zb;

import android.graphics.Bitmap;
import android.support.v4.media.session.PlaybackStateCompat;
import com.bytedance.sdk.component.lud.wie;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx implements wie {
    private com.bytedance.sdk.component.lud.zb.sya.ycx.sya<String, Bitmap> dj;
    private int sya;
    private long ycx = PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
    private int zb;

    public ycx(int i2, int i3) {
        this.zb = i3;
        this.sya = i2;
        this.dj = new com.bytedance.sdk.component.lud.zb.sya.ycx.sya<>(i3);
    }

    @Override // com.bytedance.sdk.component.lud.ycx
    public boolean ycx(String str, Bitmap bitmap) {
        if (str != null && bitmap != null) {
            try {
                int iYcx = ycx(bitmap);
                if (iYcx <= this.ycx && iYcx != 0) {
                    this.dj.ycx(str, bitmap);
                    return true;
                }
                return false;
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImNT9pSngg=", "a+8quRGpSsiVRMN/hQWtKUvNLJYLuQ==", "WO8unQY=", 41);
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.lud.ycx
    public boolean zb(String str) {
        try {
            return this.dj.ycx(str) != null;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImNT9pSngg=", "a+8quRGpSsiVRMN/hQWtKUvNLJYLuQ==", "WOEjgQK1Z9Q=", 65);
            return false;
        }
    }

    @Override // com.bytedance.sdk.component.lud.ycx
    public Bitmap ycx(String str) {
        try {
            return this.dj.ycx(str);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImNT9pSngg=", "a+8quRGpSsiVRMN/hQWtKUvNLJYLuQ==", "XOs5", 51);
            return null;
        }
    }

    public static int ycx(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
