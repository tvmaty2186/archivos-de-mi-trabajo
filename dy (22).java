package com.bytedance.adsdk.zb;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.animation.Interpolator;
import defpackage.y02;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
class dy implements Interpolator {
    private final float[] ycx;
    private final float[] zb;

    public dy(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int i2 = (int) (length / 0.002f);
        int i3 = i2 + 1;
        this.ycx = new float[i3];
        this.zb = new float[i3];
        float[] fArr = new float[2];
        for (int i4 = 0; i4 < i3; i4++) {
            pathMeasure.getPosTan((i4 * length) / i2, fArr, null);
            this.ycx[i4] = fArr[0];
            this.zb[i4] = fArr[1];
        }
    }

    private static Path ycx(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(f, f2, f3, f4, 1.0f, 1.0f);
        return path;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        float[] fArr;
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        int length = this.ycx.length - 1;
        int i2 = 0;
        while (true) {
            int i3 = length - i2;
            fArr = this.ycx;
            if (i3 <= 1) {
                break;
            }
            int i4 = (i2 + length) / 2;
            if (f < fArr[i4]) {
                length = i4;
            } else {
                i2 = i4;
            }
        }
        float f2 = fArr[length];
        float f3 = fArr[i2];
        float f4 = f2 - f3;
        float[] fArr2 = this.zb;
        if (f4 == 0.0f) {
            return fArr2[i2];
        }
        float f5 = fArr2[i2];
        return y02.a(fArr2[length], f5, (f - f3) / f4, f5);
    }

    public dy(float f, float f2, float f3, float f4) {
        this(ycx(f, f2, f3, f4));
    }
}
