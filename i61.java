package defpackage;

import android.graphics.Outline;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.chip.Chip;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class i61 extends ViewOutlineProvider {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i61(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                k61 k61Var = ((Chip) obj).e;
                if (k61Var == null) {
                    outline.setAlpha(0.0f);
                } else {
                    k61Var.getOutline(outline);
                }
                break;
            default:
                bi9 bi9Var = (bi9) obj;
                if (bi9Var.c != null && !bi9Var.d.isEmpty()) {
                    RectF rectF = bi9Var.d;
                    outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, bi9Var.g);
                    break;
                }
                break;
        }
    }
}
