package com.bytedance.sdk.openadsdk.htf.ycx;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bytedance.sdk.component.utils.dj;
import com.bytedance.sdk.component.utils.htf;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    private Bitmap dj;
    private Bitmap lud;
    private byte[] sya;
    int ycx;
    private Drawable zb;

    public zb(Drawable drawable, int i2) {
        this.sya = null;
        this.dj = null;
        this.lud = null;
        this.zb = drawable;
        this.ycx = i2;
    }

    public Drawable dj() {
        return this.zb;
    }

    public boolean lud() {
        if (this.dj != null || this.zb != null) {
            return true;
        }
        byte[] bArr = this.sya;
        return bArr != null && bArr.length > 0;
    }

    public byte[] sya() {
        try {
            if (this.sya == null) {
                this.sya = dj.ycx(this.dj);
            }
        } catch (OutOfMemoryError e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4IUtGZc5ys=", "fOcrpwatfMKTXuVYnwSsPA==", "XOs5txqobPWFWcJRmA==", 70);
            htf.sya("GifRequestResult", e.getMessage());
        }
        return this.sya;
    }

    public Bitmap ycx() {
        return this.dj;
    }

    public Bitmap zb() {
        return this.lud;
    }

    public zb(byte[] bArr, int i2) {
        this.zb = null;
        this.dj = null;
        this.lud = null;
        this.sya = bArr;
        this.ycx = i2;
    }

    public zb(Bitmap bitmap, Bitmap bitmap2, int i2) {
        this.zb = null;
        this.sya = null;
        this.lud = bitmap2;
        this.dj = bitmap;
        this.ycx = i2;
    }
}
