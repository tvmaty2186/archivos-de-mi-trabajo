package com.bytedance.adsdk.ugeno.zb.zb;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
final class ycx extends Drawable {
    private boolean lt;
    private Choreographer lud;
    private final Paint sya;
    private final lud ycx;
    private final zb.dj[] zb;
    private final Path dj = new Path();
    private final Choreographer.FrameCallback ul = new Choreographer.FrameCallback() { // from class: com.bytedance.adsdk.ugeno.zb.zb.ycx.1
        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            if (ycx.this.lt) {
                ycx.this.invalidateSelf();
                if (!ycx.this.lt || ycx.this.lud == null) {
                    return;
                }
                ycx.this.lud.postFrameCallback(this);
            }
        }
    };

    public ycx(lud ludVar) {
        this.ycx = ludVar;
        this.zb = ludVar.sya();
        Paint paint = new Paint(1);
        this.sya = paint;
        paint.setStyle(Paint.Style.FILL);
        if (ludVar.zb().ycx().lt == 1) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.ADD));
        }
    }

    private void ycx(Canvas canvas, lt ltVar, int i2) {
        zb.ycx ycxVar;
        int i3;
        int i4 = i2;
        int[] iArrYcx = ycx(ltVar, i4);
        float[] fArr = ltVar.sya;
        float[] fArr2 = ltVar.dj;
        float[] fArr3 = ltVar.lud;
        float[] fArr4 = ltVar.lt;
        int[] iArr = ltVar.fby;
        zb.dj[] djVarArr = this.zb;
        int i5 = 0;
        while (i5 < i4) {
            int i6 = iArrYcx[i5];
            int i7 = iArr[i6];
            if (i7 >= 0 && i7 < djVarArr.length && (ycxVar = djVarArr[i7].ok) != null) {
                float f = fArr3[i6];
                float f2 = ycxVar.sya * f;
                float f3 = ycxVar.dj * f;
                if (f2 > 0.0f && f3 > 0.0f && (i3 = (int) ((fArr4[i6] * 255.0f) + 0.5f)) > 0) {
                    if (i3 > 255) {
                        i3 = 255;
                    }
                    this.sya.setColor(ycxVar.lud);
                    this.sya.setAlpha(i3);
                    float f4 = fArr[i6];
                    float f5 = fArr2[i6];
                    int i8 = ycxVar.zb;
                    if (i8 == 1) {
                        float f6 = f2 / 2.0f;
                        float f7 = f3 / 2.0f;
                        canvas.drawRect(f4 - f6, f5 - f7, f6 + f4, f5 + f7, this.sya);
                    } else if (i8 != 2) {
                        canvas.drawCircle(f4, f5, Math.min(f2, f3) / 2.0f, this.sya);
                    } else {
                        ycx(canvas, f4, f5, Math.min(f2, f3) / 2.0f);
                    }
                }
            }
            i5++;
            i4 = i2;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        lt ltVarYcx;
        int i2;
        Rect bounds = getBounds();
        if (bounds.width() <= 0 || bounds.height() <= 0 || (i2 = (ltVarYcx = this.ycx.ycx()).ycx) <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(bounds.left, bounds.top);
        try {
            ycx(canvas, ltVarYcx, i2);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.ycx.ycx(rect.width(), rect.height());
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.sya.setColorFilter(colorFilter);
    }

    public void zb() {
        this.lt = false;
        Choreographer choreographer = this.lud;
        if (choreographer != null) {
            choreographer.removeFrameCallback(this.ul);
            this.lud = null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
    }

    public void ycx() {
        if (this.lt) {
            return;
        }
        this.lt = true;
        try {
            Choreographer choreographer = Choreographer.getInstance();
            this.lud = choreographer;
            choreographer.postFrameCallback(this.ul);
        } catch (Throwable unused) {
            this.lt = false;
        }
    }

    private int[] ycx(lt ltVar, int i2) {
        int[] iArr = ltVar.jw;
        for (int i3 = 0; i3 < i2; i3++) {
            iArr[i3] = i3;
        }
        int i4 = ltVar.zb;
        if (i4 != 0 && i4 != 1 && i2 > 1) {
            ycx(iArr, ltVar.ul, i2, i4 == 4);
        }
        return iArr;
    }

    private static void ycx(int[] iArr, float[] fArr, int i2, boolean z) {
        for (int i3 = 1; i3 < i2; i3++) {
            int i4 = iArr[i3];
            float f = fArr[i4];
            int i5 = i3 - 1;
            if (!z) {
                while (i5 >= 0) {
                    int i6 = iArr[i5];
                    if (fArr[i6] >= f) {
                        break;
                    }
                    iArr[i5 + 1] = i6;
                    i5--;
                }
            } else {
                while (i5 >= 0) {
                    int i7 = iArr[i5];
                    if (fArr[i7] <= f) {
                        break;
                    }
                    iArr[i5 + 1] = i7;
                    i5--;
                }
            }
            iArr[i5 + 1] = i4;
        }
    }

    private void ycx(Canvas canvas, float f, float f2, float f3) {
        float f4 = 0.5f * f3;
        Path path = this.dj;
        path.rewind();
        float f5 = -1.5707964f;
        for (int i2 = 0; i2 < 10; i2++) {
            float f6 = i2 % 2 == 0 ? f3 : f4;
            double d = f5;
            float fCos = (((float) Math.cos(d)) * f6) + f;
            float fSin = (((float) Math.sin(d)) * f6) + f2;
            if (i2 == 0) {
                path.moveTo(fCos, fSin);
            } else {
                path.lineTo(fCos, fSin);
            }
            f5 += 0.62831855f;
        }
        path.close();
        canvas.drawPath(path, this.sya);
    }
}
