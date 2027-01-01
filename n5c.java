package defpackage;

import android.view.View;
import android.view.ViewGroup;
import io.bidmachine.internal.l;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class n5c implements View.OnLayoutChangeListener {
    public final float a;
    public final WeakReference b;
    public WeakReference c;
    public int d;
    public int e;

    public n5c(l lVar, float f) {
        this.a = f;
        this.b = new WeakReference(lVar);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        View view2;
        if (view == null) {
            return;
        }
        int i10 = i4 - i2;
        int i11 = i5 - i3;
        if ((i10 == this.d && i11 == this.e) || (view2 = (View) this.b.get()) == null) {
            return;
        }
        this.d = i10;
        this.e = i11;
        float f = ((i11 * i10) * this.a) / i10;
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams == null) {
            view2.setLayoutParams(new ViewGroup.LayoutParams(i10, (int) f));
            return;
        }
        layoutParams.width = i10;
        layoutParams.height = (int) f;
        view2.requestLayout();
    }
}
