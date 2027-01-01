package defpackage;

import android.graphics.Bitmap;
import com.facebook.imageutils.BitmapUtil;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class vm0 {
    public int a;
    public long b;
    public final int c;
    public final int d;
    public final wt9 e;

    public vm0(int i2, int i3) {
        gf8.h(Boolean.valueOf(i2 > 0));
        gf8.h(Boolean.valueOf(i3 > 0));
        this.c = i2;
        this.d = i3;
        this.e = new wt9(this, 11);
    }

    public final synchronized void a(Bitmap bitmap) {
        int sizeInBytes = BitmapUtil.getSizeInBytes(bitmap);
        gf8.i("No bitmaps registered.", this.a > 0);
        long j = sizeInBytes;
        gf8.j(j <= this.b, "Bitmap size bigger than the total registered size: %d, %d", Integer.valueOf(sizeInBytes), Long.valueOf(this.b));
        this.b -= j;
        this.a--;
    }

    public final synchronized int b() {
        return this.d;
    }
}
