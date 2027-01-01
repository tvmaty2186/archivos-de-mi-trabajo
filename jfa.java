package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class jfa extends g96 implements p9a {
    public final Paint.FontMetrics A;
    public final q9a B;
    public final qh C;
    public final Rect D;
    public int E;
    public int F;
    public int G;
    public int H;
    public boolean I;
    public int J;
    public int K;
    public float L;
    public float M;
    public float N;
    public float O;
    public CharSequence y;
    public final Context z;

    public jfa(Context context, int i2) {
        super(context, null, 0, i2);
        this.A = new Paint.FontMetrics();
        q9a q9aVar = new q9a(this);
        this.B = q9aVar;
        this.C = new qh(this, 15);
        this.D = new Rect();
        this.L = 1.0f;
        this.M = 1.0f;
        this.N = 0.5f;
        this.O = 1.0f;
        this.z = context;
        float f = context.getResources().getDisplayMetrics().density;
        TextPaint textPaint = q9aVar.a;
        textPaint.density = f;
        textPaint.setTextAlign(Paint.Align.CENTER);
    }

    @Override // defpackage.g96, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        float fX = x();
        float f = (float) (-((Math.sqrt(2.0d) * ((double) this.J)) - ((double) this.J)));
        canvas.scale(this.L, this.M, (getBounds().width() * 0.5f) + getBounds().left, (getBounds().height() * this.N) + getBounds().top);
        canvas.translate(fX, f);
        super.draw(canvas);
        if (this.y == null) {
            canvas2 = canvas;
        } else {
            Rect bounds = getBounds();
            float fCenterY = bounds.centerY();
            q9a q9aVar = this.B;
            TextPaint textPaint = q9aVar.a;
            Paint.FontMetrics fontMetrics = this.A;
            textPaint.getFontMetrics(fontMetrics);
            int i2 = (int) (fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f));
            if (q9aVar.g != null) {
                textPaint.drawableState = getState();
                q9aVar.g.e(this.z, q9aVar.a, q9aVar.b);
                textPaint.setAlpha((int) (this.O * 255.0f));
            }
            CharSequence charSequence = this.y;
            canvas2 = canvas;
            canvas2.drawText(charSequence, 0, charSequence.length(), bounds.centerX(), i2, textPaint);
        }
        canvas2.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) Math.max(this.B.a.getTextSize(), this.G);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float f = this.E * 2;
        CharSequence charSequence = this.y;
        return (int) Math.max(f + (charSequence == null ? 0.0f : this.B.a(charSequence.toString())), this.F);
    }

    @Override // defpackage.g96, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.I) {
            s60 s60VarG = this.a.a.g();
            s60VarG.k = y();
            setShapeAppearanceModel(s60VarG.b());
        }
    }

    public final float x() {
        int i2;
        Rect rect = this.D;
        if (((rect.right - getBounds().right) - this.K) - this.H < 0) {
            i2 = ((rect.right - getBounds().right) - this.K) - this.H;
        } else {
            if (((rect.left - getBounds().left) - this.K) + this.H <= 0) {
                return 0.0f;
            }
            i2 = ((rect.left - getBounds().left) - this.K) + this.H;
        }
        return i2;
    }

    public final xc7 y() {
        float f = -x();
        float fWidth = ((float) (((double) getBounds().width()) - (Math.sqrt(2.0d) * ((double) this.J)))) / 2.0f;
        return new xc7(new x76(this.J), Math.min(Math.max(f, -fWidth), fWidth));
    }
}
