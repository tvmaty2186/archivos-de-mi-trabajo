package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.imageview.ShapeableImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ei9 extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ ShapeableImageView b;

    public ei9(ShapeableImageView shapeableImageView) {
        this.b = shapeableImageView;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        ShapeableImageView shapeableImageView = this.b;
        if (shapeableImageView.f1037i == null) {
            return;
        }
        if (shapeableImageView.f1036h == null) {
            shapeableImageView.f1036h = new g96(shapeableImageView.f1037i);
        }
        RectF rectF = shapeableImageView.b;
        Rect rect = this.a;
        rectF.round(rect);
        shapeableImageView.f1036h.setBounds(rect);
        shapeableImageView.f1036h.getOutline(outline);
    }
}
