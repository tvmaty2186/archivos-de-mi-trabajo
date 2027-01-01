package defpackage;

import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import com.newleaf.app.android.victor.util.ValueAnimatorSet$AnimatorsBatch$BatchPlayMode;
import com.newleaf.app.android.victor.util.p;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class o8b implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ImageView b;
    public final /* synthetic */ p c;
    public final /* synthetic */ int d;

    public /* synthetic */ o8b(ImageView imageView, p pVar, int i2, int i3) {
        this.a = i3;
        this.b = imageView;
        this.c = pVar;
        this.d = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        final int i3 = this.d;
        p pVar = this.c;
        final ImageView imageView = this.b;
        final int i4 = 1;
        final int i5 = 0;
        gza gzaVar = (gza) obj;
        switch (i2) {
            case 0:
                gzaVar.getClass();
                gzaVar.b(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_X, 1.0f, 0.6f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_Y, 1.0f, 0.6f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ALPHA, 1.0f, 0.0f));
                gzaVar.d();
                gzaVar.c(ValueAnimatorSet$AnimatorsBatch$BatchPlayMode.TOGETHER);
                pVar.k = new Function1() { // from class: n8b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int i6 = i4;
                        int i7 = i3;
                        ImageView imageView2 = imageView;
                        ((Integer) obj2).intValue();
                        switch (i6) {
                            case 0:
                                imageView2.setImageResource(i7);
                                break;
                            default:
                                imageView2.setAlpha(1.0f);
                                imageView2.setImageResource(i7);
                                break;
                        }
                        return Unit.a;
                    }
                };
                break;
            default:
                gzaVar.getClass();
                gzaVar.b(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_X, 1.0f, 0.6f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_Y, 1.0f, 0.6f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ALPHA, 1.0f, 0.0f));
                gzaVar.d();
                gzaVar.c(ValueAnimatorSet$AnimatorsBatch$BatchPlayMode.TOGETHER);
                pVar.k = new Function1() { // from class: n8b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int i6 = i5;
                        int i7 = i3;
                        ImageView imageView2 = imageView;
                        ((Integer) obj2).intValue();
                        switch (i6) {
                            case 0:
                                imageView2.setImageResource(i7);
                                break;
                            default:
                                imageView2.setAlpha(1.0f);
                                imageView2.setImageResource(i7);
                                break;
                        }
                        return Unit.a;
                    }
                };
                break;
        }
        return Unit.a;
    }
}
