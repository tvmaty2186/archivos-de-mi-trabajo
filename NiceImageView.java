package com.bytedance.sdk.openadsdk.adapter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.os.Build;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.lt.dj;
import com.bytedance.sdk.openadsdk.utils.dc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class NiceImageView extends dj {
    private int dj;
    private Path dv;
    private int dy;
    private int ea;
    private int fby;
    private RectF htf;
    private int jc;
    private int jw;
    private int lt;
    private int lud;
    private int ok;
    private final float[] pmi;
    private int ry;
    private boolean sya;
    private int syc;
    private final RectF thx;
    private final Path tn;
    private final float[] uh;
    private int ul;
    private float wie;
    private final Paint wwx;
    private final Xfermode xkz;
    private final Context ycx;
    private boolean zb;

    public NiceImageView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.lud = -1;
        this.ul = -1;
        this.ycx = context;
        this.fby = dc.zb(context, 10.0f);
        this.pmi = new float[8];
        this.uh = new float[8];
        this.thx = new RectF();
        this.htf = new RectF();
        this.wwx = new Paint();
        this.tn = new Path();
        if (Build.VERSION.SDK_INT <= 27) {
            this.xkz = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        } else {
            this.xkz = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
            this.dv = new Path();
        }
        sya();
        dj();
    }

    private void dj() {
        if (this.zb) {
            return;
        }
        this.lt = 0;
    }

    private void sya() {
        if (this.zb) {
            return;
        }
        int i2 = 0;
        if (this.fby <= 0) {
            float[] fArr = this.pmi;
            int i3 = this.jw;
            float f = i3;
            fArr[1] = f;
            fArr[0] = f;
            int i4 = this.jc;
            float f2 = i4;
            fArr[3] = f2;
            fArr[2] = f2;
            int i5 = this.ok;
            float f3 = i5;
            fArr[5] = f3;
            fArr[4] = f3;
            int i6 = this.ea;
            float f4 = i6;
            fArr[7] = f4;
            fArr[6] = f4;
            float[] fArr2 = this.uh;
            int i7 = this.dj;
            float f5 = i3 - (i7 / 2.0f);
            fArr2[1] = f5;
            fArr2[0] = f5;
            float f6 = i4 - (i7 / 2.0f);
            fArr2[3] = f6;
            fArr2[2] = f6;
            float f7 = i5 - (i7 / 2.0f);
            fArr2[5] = f7;
            fArr2[4] = f7;
            float f8 = i6 - (i7 / 2.0f);
            fArr2[7] = f8;
            fArr2[6] = f8;
            return;
        }
        while (true) {
            float[] fArr3 = this.pmi;
            if (i2 >= fArr3.length) {
                return;
            }
            int i8 = this.fby;
            fArr3[i2] = i8;
            this.uh[i2] = i8 - (this.dj / 2.0f);
            i2++;
        }
    }

    private void ycx(Canvas canvas) {
        boolean z = this.zb;
        int i2 = this.dj;
        if (!z) {
            if (i2 > 0) {
                ycx(canvas, i2, this.lud, this.thx, this.pmi);
            }
        } else {
            if (i2 > 0) {
                ycx(canvas, i2, this.lud, this.wie - (i2 / 2.0f));
            }
            int i3 = this.lt;
            if (i3 > 0) {
                ycx(canvas, i3, this.ul, (this.wie - this.dj) - (i3 / 2.0f));
            }
        }
    }

    private void zb() {
        if (!this.zb) {
            this.htf.set(0.0f, 0.0f, this.syc, this.dy);
            if (this.sya) {
                this.htf = this.thx;
                return;
            }
            return;
        }
        float fMin = Math.min(this.syc, this.dy) / 2.0f;
        this.wie = fMin;
        RectF rectF = this.htf;
        int i2 = this.syc;
        int i3 = this.dy;
        rectF.set((i2 / 2.0f) - fMin, (i3 / 2.0f) - fMin, (i2 / 2.0f) + fMin, (i3 / 2.0f) + fMin);
    }

    public void isCircle(boolean z) {
        this.zb = z;
        dj();
        zb();
        invalidate();
    }

    public void isCoverSrc(boolean z) {
        this.sya = z;
        zb();
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.saveLayer(this.htf, null, 31);
        if (!this.sya) {
            int i2 = this.syc;
            int i3 = this.dj;
            int i4 = this.lt;
            int i5 = this.dy;
            canvas.scale((((i2 - (i3 * 2)) - (i4 * 2)) * 1.0f) / i2, (((i5 - (i3 * 2)) - (i4 * 2)) * 1.0f) / i5, i2 / 2.0f, i5 / 2.0f);
        }
        super.onDraw(canvas);
        this.wwx.reset();
        this.tn.reset();
        boolean z = this.zb;
        Path path = this.tn;
        if (z) {
            path.addCircle(this.syc / 2.0f, this.dy / 2.0f, this.wie, Path.Direction.CCW);
        } else {
            path.addRoundRect(this.htf, this.uh, Path.Direction.CCW);
        }
        this.wwx.setAntiAlias(true);
        this.wwx.setStyle(Paint.Style.FILL);
        this.wwx.setXfermode(this.xkz);
        if (Build.VERSION.SDK_INT <= 27) {
            canvas.drawPath(this.tn, this.wwx);
        } else {
            this.dv.addRect(this.htf, Path.Direction.CCW);
            this.dv.op(this.tn, Path.Op.DIFFERENCE);
            canvas.drawPath(this.dv, this.wwx);
        }
        this.wwx.setXfermode(null);
        int i6 = this.ry;
        if (i6 != 0) {
            this.wwx.setColor(i6);
            canvas.drawPath(this.tn, this.wwx);
        }
        canvas.restore();
        ycx(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.syc = i2;
        this.dy = i3;
        ycx();
        zb();
    }

    public void setBorderColor(int i2) {
        this.lud = i2;
        invalidate();
    }

    public void setBorderWidth(int i2) {
        this.dj = dc.zb(this.ycx, i2);
        ycx(false);
    }

    public void setCornerBottomLeftRadius(int i2) {
        this.ea = dc.zb(this.ycx, i2);
        ycx(true);
    }

    public void setCornerBottomRightRadius(int i2) {
        this.ok = dc.zb(this.ycx, i2);
        ycx(true);
    }

    public void setCornerRadius(int i2) {
        this.fby = dc.zb(this.ycx, i2);
        ycx(false);
    }

    public void setCornerTopLeftRadius(int i2) {
        this.jw = dc.zb(this.ycx, i2);
        ycx(true);
    }

    public void setCornerTopRightRadius(int i2) {
        this.jc = dc.zb(this.ycx, i2);
        ycx(true);
    }

    public void setInnerBorderColor(int i2) {
        this.ul = i2;
        invalidate();
    }

    public void setInnerBorderWidth(int i2) {
        this.lt = dc.zb(this.ycx, i2);
        dj();
        invalidate();
    }

    public void setMaskColor(int i2) {
        this.ry = i2;
        invalidate();
    }

    private void ycx(Canvas canvas, int i2, int i3, float f) {
        ycx(i2, i3);
        this.tn.addCircle(this.syc / 2.0f, this.dy / 2.0f, f, Path.Direction.CCW);
        canvas.drawPath(this.tn, this.wwx);
    }

    private void ycx(Canvas canvas, int i2, int i3, RectF rectF, float[] fArr) {
        ycx(i2, i3);
        this.tn.addRoundRect(rectF, fArr, Path.Direction.CCW);
        canvas.drawPath(this.tn, this.wwx);
    }

    private void ycx(int i2, int i3) {
        this.tn.reset();
        this.wwx.setStrokeWidth(i2);
        this.wwx.setColor(i3);
        this.wwx.setStyle(Paint.Style.STROKE);
    }

    private void ycx() {
        if (this.zb) {
            return;
        }
        RectF rectF = this.thx;
        int i2 = this.dj;
        rectF.set(i2 / 2.0f, i2 / 2.0f, this.syc - (i2 / 2.0f), this.dy - (i2 / 2.0f));
    }

    private void ycx(boolean z) {
        if (z) {
            this.fby = 0;
        }
        sya();
        ycx();
        invalidate();
    }

    public NiceImageView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NiceImageView(Context context) {
        this(context, null);
    }
}
