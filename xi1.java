package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class xi1 extends Drawable {
    public final /* synthetic */ int a;
    public final Object b;

    public xi1(int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = new Paint(1);
                break;
            default:
                this.b = new Paint(1);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                canvas.getClass();
                Rect bounds = getBounds();
                bounds.getClass();
                int i3 = bounds.right;
                int i4 = bounds.left;
                Paint paint = (Paint) obj;
                paint.setShader(new LinearGradient((i3 - i4) / 2.0f, 0.0f, (i3 - i4) / 2.0f, bounds.bottom, new int[]{Color.parseColor("#00363636"), Color.parseColor("#cc363636"), Color.parseColor("#363636"), Color.parseColor("#363636")}, (float[]) null, Shader.TileMode.MIRROR));
                canvas.drawRect(bounds, paint);
                break;
            case 1:
                canvas.getClass();
                Rect bounds2 = getBounds();
                bounds2.getClass();
                Paint paint2 = (Paint) obj;
                paint2.setShader(new LinearGradient(0.0f, 0.0f, bounds2.right, bounds2.bottom, new int[]{Color.parseColor("#D13884"), Color.parseColor("#3F1665"), Color.parseColor("#2B1947"), Color.parseColor("#121622")}, (float[]) null, Shader.TileMode.MIRROR));
                canvas.drawRect(bounds2, paint2);
                break;
            default:
                ActionBarContainer actionBarContainer = (ActionBarContainer) obj;
                if (actionBarContainer.f85h) {
                    Drawable drawable = actionBarContainer.g;
                    if (drawable != null) {
                        drawable.draw(canvas);
                    }
                    break;
                } else {
                    Drawable drawable2 = actionBarContainer.e;
                    if (drawable2 != null) {
                        drawable2.draw(canvas);
                    }
                    Drawable drawable3 = actionBarContainer.f;
                    if (drawable3 != null && actionBarContainer.f86i) {
                        drawable3.draw(canvas);
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        switch (this.a) {
            case 0:
                return -1;
            case 1:
                return -3;
            default:
                return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        switch (this.a) {
            case 2:
                ActionBarContainer actionBarContainer = (ActionBarContainer) this.b;
                if (!actionBarContainer.f85h) {
                    Drawable drawable = actionBarContainer.e;
                    if (drawable != null) {
                        drawable.getOutline(outline);
                    }
                } else if (actionBarContainer.g != null) {
                    actionBarContainer.e.getOutline(outline);
                }
                break;
            default:
                super.getOutline(outline);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        switch (this.a) {
            case 0:
                invalidateSelf();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        switch (this.a) {
            case 0:
                invalidateSelf();
                break;
        }
    }

    private final void a(int i2) {
    }

    private final void b(int i2) {
    }

    private final void c(ColorFilter colorFilter) {
    }

    private final void d(ColorFilter colorFilter) {
    }

    public xi1(ActionBarContainer actionBarContainer) {
        this.a = 2;
        this.b = actionBarContainer;
    }
}
