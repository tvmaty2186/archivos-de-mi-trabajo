package com.bytedance.sdk.openadsdk.core.ry.zb.zb;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.google.android.material.timepicker.TimeModel;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
class ycx extends View {
    private final Path aeu;
    private final Path av;
    private zb[] bba;
    private final Path bhi;
    private float dc;
    private int dj;
    private final RectF dv;
    private int dwi;
    private float[] dy;
    private String[] ea;
    private Paint fby;
    private final RectF hf;
    private ValueAnimator[] htf;
    private long ifb;
    private Handler jc;
    private com.bytedance.adsdk.ugeno.jc.lt.ycx jw;
    private Paint kgy;
    private float lt;
    private int lud;
    private C0114ycx[] mp;
    private int nji;
    private int oby;
    private Camera ok;
    private final RectF oty;
    private boolean[] pmi;
    private float rl;
    private final Path rmf;
    private final float[] rmy;
    private Matrix ry;
    private int sya;
    private float[] syc;
    private float sz;
    private float[] thx;
    private final AccelerateDecelerateInterpolator tn;
    private final RectF tru;
    private final Runnable uf;
    private ValueAnimator[] uh;
    private com.bytedance.sdk.openadsdk.core.ry.zb.zb.zb ul;
    private boolean[] wie;
    private float[] wwx;
    private String[] xkz;
    private float xym;
    private final float[] xz;
    private int ycx;
    private float yi;
    private int yzp;
    private int zb;
    private float zr;

    public ycx(Context context) {
        super(context);
        this.jc = new Handler(Looper.getMainLooper());
        this.ea = new String[3];
        this.ok = new Camera();
        this.ry = new Matrix();
        this.xkz = new String[3];
        this.syc = new float[3];
        this.dy = new float[3];
        this.wie = new boolean[3];
        this.pmi = new boolean[3];
        this.uh = new ValueAnimator[3];
        this.htf = new ValueAnimator[3];
        this.thx = new float[3];
        this.wwx = new float[3];
        this.tn = new AccelerateDecelerateInterpolator();
        this.dv = new RectF();
        this.oty = new RectF();
        this.hf = new RectF();
        this.tru = new RectF();
        this.bhi = new Path();
        this.av = new Path();
        this.rmf = new Path();
        this.aeu = new Path();
        this.xz = new float[8];
        this.rmy = new float[8];
        this.ifb = 0L;
        this.uf = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ry.zb.zb.ycx.1
            @Override // java.lang.Runnable
            public void run() {
                ycx.ycx(ycx.this);
                ycx.this.invalidate();
                int i2 = ycx.this.ycx;
                ycx ycxVar = ycx.this;
                if (i2 > 0) {
                    ycxVar.jc.postDelayed(this, 1000L);
                } else {
                    ycxVar.jc.removeCallbacks(this);
                    ycx.this.zb();
                }
            }
        };
        dj();
        lud();
        sya();
    }

    private void dj() {
        Paint paint = new Paint();
        this.fby = paint;
        paint.setColor(this.zb);
        this.fby.setAntiAlias(true);
    }

    private void lud() {
        if (this.jw == null) {
            com.bytedance.adsdk.ugeno.jc.lt.ycx ycxVar = new com.bytedance.adsdk.ugeno.jc.lt.ycx(getContext());
            this.jw = ycxVar;
            this.kgy = ycxVar.getPaint();
        }
    }

    private void sya() {
        this.bba = new zb[3];
        this.mp = new C0114ycx[3];
        for (int i2 = 0; i2 < 3; i2++) {
            this.bba[i2] = new zb(this, i2);
            this.mp[i2] = new C0114ycx(this, i2);
        }
    }

    private void ycx(Canvas canvas, float f, float f2, float f3, float f4, String str, int i2) {
        this.oty.set(f, f2, f3 + f, f4 + f2);
        float fCenterY = this.oty.centerY();
        float fCenterY2 = this.oty.centerY() - ((this.jw.getPaint().ascent() + this.jw.getPaint().descent()) / 2.0f);
        RectF rectF = this.hf;
        RectF rectF2 = this.oty;
        rectF.set(rectF2.left, rectF2.top, rectF2.right, fCenterY);
        this.bhi.reset();
        Path path = this.bhi;
        RectF rectF3 = this.hf;
        float[] fArr = this.xz;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF3, fArr, direction);
        this.fby.setColor(this.zb);
        canvas.drawPath(this.bhi, this.fby);
        this.kgy.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(str, this.oty.centerX(), fCenterY2, this.kgy);
        RectF rectF4 = this.tru;
        RectF rectF5 = this.oty;
        rectF4.set(rectF5.left, fCenterY, rectF5.right, rectF5.bottom);
        this.av.reset();
        this.av.addRoundRect(this.tru, this.rmy, direction);
        this.fby.setColor(this.sya);
        canvas.drawPath(this.av, this.fby);
        canvas.drawText(str, this.oty.centerX(), fCenterY2, this.jw.getPaint());
        boolean z = this.wie[i2];
        if (z || this.pmi[i2]) {
            if (z) {
                canvas.save();
                this.ry.reset();
                this.ok.save();
                this.ok.rotateX(this.syc[i2]);
                this.ok.getMatrix(this.ry);
                this.ry.preTranslate(-this.oty.centerX(), -fCenterY);
                this.ry.postTranslate(this.oty.centerX(), fCenterY);
                canvas.concat(this.ry);
                this.rmf.reset();
                this.rmf.addRoundRect(this.hf, this.xz, direction);
                this.fby.setColor(this.zb);
                canvas.drawPath(this.rmf, this.fby);
                int alpha = this.kgy.getAlpha();
                this.kgy.setAlpha((int) (this.thx[i2] * 255.0f));
                canvas.drawText(this.ea[i2], this.oty.centerX(), fCenterY2, this.kgy);
                this.kgy.setAlpha(alpha);
                this.ok.restore();
                canvas.restore();
            }
            if (this.pmi[i2]) {
                canvas.save();
                this.ry.reset();
                this.ok.save();
                this.ok.rotateX(this.dy[i2]);
                this.ok.getMatrix(this.ry);
                this.ry.preTranslate(-this.oty.centerX(), -fCenterY);
                this.ry.postTranslate(this.oty.centerX(), fCenterY);
                canvas.concat(this.ry);
                this.aeu.reset();
                this.aeu.addRoundRect(this.tru, this.rmy, direction);
                this.fby.setColor(this.sya);
                canvas.drawPath(this.aeu, this.fby);
                int alpha2 = this.kgy.getAlpha();
                this.kgy.setAlpha((int) (this.wwx[i2] * 255.0f));
                canvas.drawText(this.xkz[i2], this.oty.centerX(), fCenterY2, this.kgy);
                this.kgy.setAlpha(alpha2);
                this.ok.restore();
                canvas.restore();
            }
        }
    }

    @Override // android.view.View
    @SuppressLint({"DefaultLocale"})
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.dj <= 0 || this.lud <= 0) {
            return;
        }
        this.dv.set((getWidth() - this.dj) / 2.0f, (getHeight() - this.lud) / 2.0f, (getWidth() + this.dj) / 2.0f, (getHeight() + this.lud) / 2.0f);
        RectF rectF = this.dv;
        float f = this.lt;
        canvas.drawRoundRect(rectF, f, f, this.fby);
        int i2 = this.ycx;
        this.yzp = i2 / 3600;
        int i3 = i2 % 3600;
        this.dwi = i3;
        this.oby = i3 / 60;
        this.nji = i3 % 60;
        this.dc = this.dj;
        this.sz = this.lud;
        float width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        this.yi = width;
        float f2 = this.dc * 3.0f;
        this.xym = f2;
        float f3 = width - f2;
        this.rl = f3;
        this.zr = f3 > 0.0f ? f3 / 2.0f : 10.0f;
        ycx(this.yzp, this.oby, this.nji);
        float paddingLeft = getPaddingLeft();
        float fCenterY = this.dv.centerY();
        float f4 = this.sz;
        ycx(canvas, paddingLeft, fCenterY - (f4 / 2.0f), this.dc, f4, String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(this.yzp)), 0);
        float paddingLeft2 = this.zr + getPaddingLeft() + this.dc;
        float fCenterY2 = this.dv.centerY();
        float f5 = this.sz;
        ycx(canvas, paddingLeft2, fCenterY2 - (f5 / 2.0f), this.dc, f5, String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(this.oby)), 1);
        float paddingLeft3 = ((this.dc + this.zr) * 2.0f) + getPaddingLeft();
        float fCenterY3 = this.dv.centerY();
        float f6 = this.sz;
        ycx(canvas, paddingLeft3, fCenterY3 - (f6 / 2.0f), this.dc, f6, String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(this.nji)), 2);
        ycx(canvas, (this.zr / 2.0f) + getPaddingLeft() + this.dc, this.dv.centerY());
        ycx(canvas, ((this.zr * 3.0f) / 2.0f) + (this.dc * 2.0f) + getPaddingLeft(), this.dv.centerY());
        com.bytedance.sdk.openadsdk.core.ry.zb.zb.zb zbVar = this.ul;
        if (zbVar != null) {
            zbVar.ycx(canvas);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        com.bytedance.sdk.openadsdk.core.ry.zb.zb.zb zbVar = this.ul;
        if (zbVar == null) {
            super.onMeasure(i2, i3);
            return;
        }
        int[] iArrYcx = zbVar.ycx(i2, i3);
        if (this.lud > 0) {
            int mode = View.MeasureSpec.getMode(iArrYcx[1]);
            int size = View.MeasureSpec.getSize(iArrYcx[1]);
            if (mode == 0 || size > this.lud) {
                iArrYcx[1] = View.MeasureSpec.makeMeasureSpec(this.lud, 1073741824);
            }
        }
        super.onMeasure(iArrYcx[0], iArrYcx[1]);
    }

    public void zb() {
        for (int i2 = 0; i2 < 3; i2++) {
            ValueAnimator valueAnimator = this.uh[i2];
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.uh[i2].cancel();
            }
            ValueAnimator valueAnimator2 = this.htf[i2];
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.htf[i2].cancel();
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.ry.zb.zb.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class C0114ycx implements Animator.AnimatorListener {
        private final int ycx;
        private final ycx zb;

        public C0114ycx(ycx ycxVar, int i2) {
            this.zb = ycxVar;
            this.ycx = i2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.zb.pmi[this.ycx] = false;
            this.zb.ea[this.ycx] = this.zb.xkz[this.ycx];
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zb implements Animator.AnimatorListener {
        private final int ycx;
        private final ycx zb;

        public zb(ycx ycxVar, int i2) {
            this.zb = ycxVar;
            this.ycx = i2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.zb.wie[this.ycx] = false;
            this.zb.htf[this.ycx].start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void zb(int i2, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.syc[i2] = fFloatValue;
        this.thx[i2] = 1.0f - (fFloatValue / (-90.0f));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.ifb >= 16) {
            invalidate();
            this.ifb = jCurrentTimeMillis;
        }
    }

    public void ycx(int i2, int i3, int i4, int i5, int i6, float f) {
        int iMin = Math.min(i2, 360060);
        this.zb = i3;
        this.sya = i4;
        this.dj = i5;
        this.lud = i6;
        this.lt = f;
        this.ycx = iMin;
        this.jc.post(this.uf);
        Paint paint = this.fby;
        if (paint != null) {
            paint.setColor(this.zb);
        }
        float[] fArr = this.xz;
        float f2 = this.lt;
        fArr[3] = f2;
        fArr[2] = f2;
        fArr[1] = f2;
        fArr[0] = f2;
        fArr[7] = 0.0f;
        fArr[6] = 0.0f;
        fArr[5] = 0.0f;
        fArr[4] = 0.0f;
        float[] fArr2 = this.rmy;
        fArr2[3] = 0.0f;
        fArr2[2] = 0.0f;
        fArr2[1] = 0.0f;
        fArr2[0] = 0.0f;
        fArr2[7] = f2;
        fArr2[6] = f2;
        fArr2[5] = f2;
        fArr2[4] = f2;
        invalidate();
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.ry.zb.zb.zb zbVar) {
        this.ul = zbVar;
    }

    public static /* synthetic */ int ycx(ycx ycxVar) {
        int i2 = ycxVar.ycx;
        ycxVar.ycx = i2 - 1;
        return i2;
    }

    private void ycx(Canvas canvas, float f, float f2) {
        canvas.drawText(":", f, f2 - ((this.kgy.ascent() + this.kgy.descent()) / 2.0f), this.kgy);
    }

    @SuppressLint({"DefaultLocale"})
    private void ycx(int i2, int i3, int i4) {
        String str = this.ea[0];
        String str2 = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i2));
        if (!str2.equals(str) && !this.wie[0] && !this.pmi[0] && str != null) {
            ycx(0, str, str2);
        }
        String str3 = this.ea[1];
        String str4 = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i3));
        if (!str4.equals(str3) && !this.wie[1] && !this.pmi[1] && str3 != null) {
            ycx(1, str3, str4);
        }
        String str5 = this.ea[2];
        String str6 = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i4));
        if (!str6.equals(str5) && !this.wie[2] && !this.pmi[2] && str5 != null) {
            ycx(2, str5, str6);
        }
        String[] strArr = this.ea;
        if (strArr[0] == null) {
            strArr[0] = str2;
        }
        if (strArr[1] == null) {
            strArr[1] = str4;
        }
        if (strArr[2] == null) {
            strArr[2] = str6;
        }
    }

    private void ycx(final int i2, String str, String str2) {
        this.ea[i2] = str;
        this.xkz[i2] = str2;
        final int i3 = 1;
        this.wie[i2] = true;
        this.pmi[i2] = true;
        this.syc[i2] = 0.0f;
        this.dy[i2] = 90.0f;
        this.thx[i2] = 1.0f;
        this.wwx[i2] = 0.0f;
        ValueAnimator[] valueAnimatorArr = this.uh;
        ValueAnimator valueAnimator = valueAnimatorArr[i2];
        if (valueAnimator == null) {
            valueAnimatorArr[i2] = ValueAnimator.ofFloat(0.0f, -90.0f);
            this.uh[i2].setDuration(250L);
            this.uh[i2].setInterpolator(this.tn);
            final int i4 = 0;
            this.uh[i2].addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.bytedance.sdk.openadsdk.core.ry.zb.zb.a
                public final /* synthetic */ ycx b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    int i5 = i4;
                    int i6 = i2;
                    ycx ycxVar = this.b;
                    switch (i5) {
                        case 0:
                            ycxVar.zb(i6, valueAnimator2);
                            break;
                        default:
                            ycxVar.ycx(i6, valueAnimator2);
                            break;
                    }
                }
            });
            this.uh[i2].addListener(this.bba[i2]);
        } else {
            valueAnimator.setFloatValues(0.0f, -90.0f);
        }
        ValueAnimator[] valueAnimatorArr2 = this.htf;
        ValueAnimator valueAnimator2 = valueAnimatorArr2[i2];
        if (valueAnimator2 == null) {
            valueAnimatorArr2[i2] = ValueAnimator.ofFloat(-90.0f, 0.0f);
            this.htf[i2].setDuration(250L);
            this.htf[i2].setInterpolator(this.tn);
            this.htf[i2].addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.bytedance.sdk.openadsdk.core.ry.zb.zb.a
                public final /* synthetic */ ycx b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    int i5 = i3;
                    int i6 = i2;
                    ycx ycxVar = this.b;
                    switch (i5) {
                        case 0:
                            ycxVar.zb(i6, valueAnimator3);
                            break;
                        default:
                            ycxVar.ycx(i6, valueAnimator3);
                            break;
                    }
                }
            });
            this.htf[i2].addListener(this.mp[i2]);
        } else {
            valueAnimator2.setFloatValues(-90.0f, 0.0f);
        }
        if (this.uh[i2].isRunning()) {
            this.uh[i2].cancel();
        }
        if (this.htf[i2].isRunning()) {
            this.htf[i2].cancel();
        }
        this.uh[i2].start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ycx(int i2, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.dy[i2] = fFloatValue;
        this.wwx[i2] = (fFloatValue + 90.0f) / 90.0f;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.ifb >= 16) {
            invalidate();
            this.ifb = jCurrentTimeMillis;
        }
    }

    public com.bytedance.adsdk.ugeno.jc.lt.ycx ycx() {
        return this.jw;
    }

    public void ycx(com.bytedance.adsdk.ugeno.jc.lt.ycx ycxVar) {
        this.jw = ycxVar;
    }
}
