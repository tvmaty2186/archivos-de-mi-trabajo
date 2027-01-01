package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class q84 extends Drawable implements Animatable {
    public final kn a;
    public boolean b;
    public boolean c;
    public boolean d;
    public int f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3943h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Paint f3944i;
    public Rect j;
    public boolean e = true;
    public final int g = -1;

    public q84(kn knVar) {
        this.a = knVar;
    }

    public final void a() {
        in7.m("You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.", !this.d);
        w84 w84Var = (w84) this.a.b;
        if (w84Var.a.l.c == 1) {
            invalidateSelf();
            return;
        }
        if (this.b) {
            return;
        }
        this.b = true;
        ArrayList arrayList = w84Var.c;
        if (w84Var.j) {
            j2b.h("Cannot subscribe to a cleared frame loader");
            return;
        }
        if (arrayList.contains(this)) {
            j2b.h("Cannot subscribe twice in a row");
            return;
        }
        boolean zIsEmpty = arrayList.isEmpty();
        arrayList.add(this);
        if (zIsEmpty && !w84Var.f) {
            w84Var.f = true;
            w84Var.j = false;
            w84Var.a();
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.d) {
            return;
        }
        if (this.f3943h) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Rect bounds = getBounds();
            if (this.j == null) {
                this.j = new Rect();
            }
            Gravity.apply(Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, intrinsicWidth, intrinsicHeight, bounds, this.j);
            this.f3943h = false;
        }
        w84 w84Var = (w84) this.a.b;
        u84 u84Var = w84Var.f4472i;
        Bitmap bitmap = u84Var != null ? u84Var.g : w84Var.l;
        if (this.j == null) {
            this.j = new Rect();
        }
        Rect rect = this.j;
        if (this.f3944i == null) {
            this.f3944i = new Paint(2);
        }
        canvas.drawBitmap(bitmap, (Rect) null, rect, this.f3944i);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ((w84) this.a.b).p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return ((w84) this.a.b).o;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f3943h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        if (this.f3944i == null) {
            this.f3944i = new Paint(2);
        }
        this.f3944i.setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f3944i == null) {
            this.f3944i = new Paint(2);
        }
        this.f3944i.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        in7.m("Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.", !this.d);
        this.e = z;
        if (!z) {
            this.b = false;
            w84 w84Var = (w84) this.a.b;
            ArrayList arrayList = w84Var.c;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                w84Var.f = false;
            }
        } else if (this.c) {
            a();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.c = true;
        this.f = 0;
        if (this.e) {
            a();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.c = false;
        this.b = false;
        w84 w84Var = (w84) this.a.b;
        ArrayList arrayList = w84Var.c;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            w84Var.f = false;
        }
    }
}
