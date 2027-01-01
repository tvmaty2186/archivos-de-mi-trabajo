package defpackage;

import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class wg9 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f4493i = new int[3];
    public static final float[] j = {0.0f, 0.5f, 1.0f};
    public static final int[] k = new int[4];
    public static final float[] l = {0.0f, 0.0f, 0.5f, 1.0f};
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public int d;
    public int e;
    public int f;
    public final Path g = new Path();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f4494h;

    public wg9() {
        Paint paint = new Paint();
        this.f4494h = paint;
        this.a = new Paint();
        a(-16777216);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.c = new Paint(paint2);
    }

    public final void a(int i2) {
        this.d = ce1.e(i2, 68);
        this.e = ce1.e(i2, 20);
        this.f = ce1.e(i2, 0);
        this.a.setColor(this.d);
    }
}
