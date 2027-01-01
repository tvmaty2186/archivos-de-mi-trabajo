package com.bytedance.sdk.component.lud.zb.sya.ycx.zb;

import android.support.v4.media.session.PlaybackStateCompat;
import com.bytedance.sdk.component.lud.pmi;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb implements pmi {
    private com.bytedance.sdk.component.lud.zb.sya.ycx.sya<String, byte[]> dj;
    private int sya;
    private long ycx = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
    private int zb;

    public zb(int i2, int i3) {
        this.sya = i2;
        this.zb = i3;
        this.dj = new com.bytedance.sdk.component.lud.zb.sya.ycx.sya<>(i3);
    }

    @Override // com.bytedance.sdk.component.lud.ycx
    public boolean ycx(String str, byte[] bArr) {
        if (str != null && bArr != null) {
            try {
                if (bArr.length > this.ycx) {
                    return false;
                }
                this.dj.ycx(str, bArr);
                return true;
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImNT9pSngg=", "a+8quRGpSsiVRMNvjQaDKVjmKA==", "WO8unQY=", 39);
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.lud.ycx
    public boolean zb(String str) {
        try {
            return this.dj.ycx(str) != null;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImNT9pSngg=", "a+8quRGpSsiVRMNvjQaDKVjmKA==", "WOEjgQK1Z9Q=", 63);
            return false;
        }
    }

    @Override // com.bytedance.sdk.component.lud.ycx
    public byte[] ycx(String str) {
        try {
            return this.dj.ycx(str);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImNT9pSngg=", "a+8quRGpSsiVRMNvjQaDKVjmKA==", "XOs5", 49);
            return null;
        }
    }
}
