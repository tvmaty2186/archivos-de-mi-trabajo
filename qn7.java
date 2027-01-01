package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.a;
import jp.wasabeef.glide.transformations.CropTransformation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qn7 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ kg5 b;
    public final /* synthetic */ sq4 c;

    public /* synthetic */ qn7(kg5 kg5Var, sq4 sq4Var, int i2) {
        this.a = i2;
        this.b = kg5Var;
        this.c = sq4Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = this.a;
        sq4 sq4Var = this.c;
        kg5 kg5Var = this.b;
        switch (i10) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                int measuredWidth = kg5Var.s.getMeasuredWidth();
                ImageView imageView = kg5Var.s;
                int measuredHeight = imageView.getMeasuredHeight();
                Drawable drawableI = sq4Var.i();
                int intrinsicWidth = drawableI.getIntrinsicWidth();
                ((wu8) a.e(imageView).n(drawableI).B(new CropTransformation(intrinsicWidth, (measuredHeight * intrinsicWidth) / measuredWidth, CropTransformation.CropType.TOP))).M(imageView);
                break;
            default:
                view.removeOnLayoutChangeListener(this);
                ImageView imageView2 = kg5Var.s;
                int measuredWidth2 = imageView2.getMeasuredWidth();
                int measuredHeight2 = imageView2.getMeasuredHeight();
                Drawable drawableI2 = sq4Var.i();
                int intrinsicWidth2 = drawableI2.getIntrinsicWidth();
                ((wu8) a.e(imageView2).n(drawableI2).B(new CropTransformation(intrinsicWidth2, (measuredHeight2 * intrinsicWidth2) / measuredWidth2, CropTransformation.CropType.TOP))).M(imageView2);
                break;
        }
    }
}
