package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k71 {
    public final Paint b;
    public final Paint c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f3462h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3463i;
    public float j;
    public float k;
    public float l;
    public float m;
    public int o;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 5.0f;
    public int n = 255;
    public final RectF a = new RectF();

    public k71() {
        Paint paint = new Paint();
        this.b = paint;
        paint.setStrokeCap(Paint.Cap.SQUARE);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setColor(0);
        new Paint().setColor(0);
    }
}
