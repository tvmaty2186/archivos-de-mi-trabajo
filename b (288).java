package com.newleaf.app.android.victor.rewards.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.util.c;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b extends Drawable {
    public final Context a;
    public final float b;
    public final int[] c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public LinearGradient g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Bitmap f2320h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Bitmap f2321i;
    public int j;

    public b(Context context, float f) {
        context.getClass();
        this.a = context;
        this.b = f;
        Color.parseColor("#00ffffff");
        Color.parseColor("#b3ffffff");
        Color.parseColor("#b3ffffff");
        Color.parseColor("#00ffffff");
        this.c = new int[]{Color.parseColor("#FFD89D"), Color.parseColor("#E75F25")};
        new Paint(1);
        this.d = new Paint(1);
        this.e = new Paint(1);
        Paint paint = new Paint(1);
        paint.setColor(Color.parseColor("#ffc786"));
        this.f = paint;
        this.j = 1;
        Lazy lazy = c.a;
        c.c(null, null, null, new EarnRewardLightButtonGradientDrawable$1(this, null));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Context context = this.a;
        canvas.getClass();
        Rect bounds = getBounds();
        bounds.getClass();
        int i2 = this.j;
        float f = this.b;
        if (i2 == 0) {
            canvas.drawRoundRect(new RectF(bounds.left, bounds.top, bounds.right, bounds.bottom), f, f, this.f);
            return;
        }
        if (this.g == null) {
            Rect bounds2 = getBounds();
            bounds2.getClass();
            float f2 = (bounds2.right - bounds2.left) / 2.0f;
            this.g = new LinearGradient(f2, 0.0f, f2, bounds2.bottom, this.c, (float[]) null, Shader.TileMode.MIRROR);
        }
        LinearGradient linearGradient = this.g;
        Paint paint = this.d;
        if (linearGradient != null) {
            paint.setShader(linearGradient);
        }
        canvas.drawRoundRect(new RectF(bounds.left, bounds.top, bounds.right, bounds.bottom), f, f, paint);
        try {
            if (this.f2320h == null) {
                this.f2320h = BitmapFactory.decodeResource(context.getResources(), R.drawable.earn_reward_button_gradient_bg);
            }
            bitmap = this.f2320h;
        } catch (Exception e) {
            e.printStackTrace();
            bitmap = null;
        }
        Paint paint2 = this.e;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (Rect) null, bounds, paint2);
        }
        try {
            if (this.f2321i == null) {
                this.f2321i = BitmapFactory.decodeResource(context.getResources(), R.drawable.earn_reward_button_shadow_bg);
            }
            bitmap2 = this.f2321i;
        } catch (Exception e2) {
            e2.printStackTrace();
            bitmap2 = null;
        }
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, (Rect) null, bounds, paint2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        invalidateSelf();
    }
}
