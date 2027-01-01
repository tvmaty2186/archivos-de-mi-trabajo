package com.bytedance.sdk.component.lud.zb.sya.zb;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import com.bytedance.sdk.component.lud.zb.sya.lt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb {
    public static final ImageView.ScaleType ycx = ImageView.ScaleType.CENTER_INSIDE;
    public static final Bitmap.Config zb = Bitmap.Config.ARGB_4444;
    private int dj;
    private final ImageView.ScaleType fby;
    private final int lt;
    private int lud;
    private final Bitmap.Config sya;
    private final int ul;
    private final int jw = 1280;
    private final int jc = 83886080;

    public zb(int i2, int i3, ImageView.ScaleType scaleType, Bitmap.Config config, int i4, int i5) {
        this.sya = config;
        this.dj = i2;
        this.lud = i3;
        this.fby = scaleType;
        this.lt = i4;
        this.ul = i5;
        ycx(i2, i3);
    }

    public Bitmap ycx(byte[] bArr, lt ltVar) {
        Context contextYcx;
        boolean zZb;
        Bitmap bitmapDecodeByteArray;
        if (ltVar != null) {
            contextYcx = ltVar.ycx();
            zZb = ltVar.zb();
        } else {
            contextYcx = null;
            zZb = false;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.dj == 0 && this.lud == 0) {
            options.inPreferredConfig = this.sya;
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } else {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            int i2 = options.outWidth;
            int i3 = options.outHeight;
            int iYcx = ycx(this.dj, this.lud, i2, i3);
            int iYcx2 = ycx(this.lud, this.dj, i3, i2);
            options.inJustDecodeBounds = false;
            int iYcx3 = ycx(i2, i3, iYcx, iYcx2, this.lt, this.ul);
            options.inSampleSize = iYcx3;
            float fYcx = ycx(iYcx3, i2, i3, iYcx, iYcx2);
            boolean z = fYcx > 0.0f && fYcx < 1.0f && contextYcx != null && zZb;
            if (z) {
                options.inScaled = true;
                options.inDensity = Integer.MAX_VALUE;
                options.inTargetDensity = Math.round(fYcx * 2.1474836E9f);
            }
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            if (z && bitmapDecodeByteArray != null) {
                bitmapDecodeByteArray.setDensity(contextYcx.getResources().getDisplayMetrics().densityDpi);
            }
            if (bitmapDecodeByteArray != null && (bitmapDecodeByteArray.getWidth() > iYcx || bitmapDecodeByteArray.getHeight() > iYcx2)) {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, iYcx, iYcx2, true);
                if (bitmapCreateScaledBitmap != bitmapDecodeByteArray) {
                    bitmapDecodeByteArray.recycle();
                }
                bitmapDecodeByteArray = bitmapCreateScaledBitmap;
            }
        }
        if (bitmapDecodeByteArray != null && bitmapDecodeByteArray.getByteCount() > 83886080) {
            int width = bitmapDecodeByteArray.getWidth() / 2;
            int height = bitmapDecodeByteArray.getHeight() / 2;
            if (width > 0 && height > 0) {
                Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmapDecodeByteArray, width, height, true);
                if (bitmapCreateScaledBitmap2 != bitmapDecodeByteArray) {
                    bitmapDecodeByteArray.recycle();
                }
                return bitmapCreateScaledBitmap2;
            }
        }
        return bitmapDecodeByteArray;
    }

    public static int ycx(int i2, int i3, int i4, int i5, int i6, int i7) {
        double dMin = Math.min(((double) i2) / ((double) i4), ((double) i3) / ((double) i5));
        if (i6 > 0 && i7 > 0) {
            dMin = Math.max(dMin, Math.min(((double) Math.max(i2, i3)) / ((double) Math.max(i6, i7)), ((double) Math.min(i2, i3)) / ((double) Math.min(i6, i7))));
        }
        return Integer.highestOneBit((int) dMin);
    }

    private float ycx(int i2, int i3, int i4, int i5, int i6) {
        float f = i2;
        return Math.max(i5 / (i3 / f), i6 / (i4 / f));
    }

    private static int ycx(int i2, int i3, int i4, int i5) {
        if (i2 == 0 && i3 == 0) {
            return i4;
        }
        if (i2 == 0) {
            return (int) (((double) i4) * (((double) i3) / ((double) i5)));
        }
        if (i3 == 0) {
            return i2;
        }
        double d = ((double) i5) / ((double) i4);
        double d2 = i3;
        return ((double) i2) * d > d2 ? (int) (d2 / d) : i2;
    }

    private void ycx(int i2, int i3) {
        if (i2 > 1280 && i3 > 1280) {
            if (i2 > i3) {
                this.dj = 1280;
                this.lud = (i3 * 1280) / i2;
                return;
            } else {
                this.dj = (i2 * 1280) / i3;
                this.lud = 1280;
                return;
            }
        }
        if (i2 > 1280) {
            this.dj = 1280;
            this.lud = (i3 * 1280) / i2;
        } else if (i3 > 1280) {
            this.dj = (i2 * 1280) / i3;
            this.lud = 1280;
        }
    }
}
