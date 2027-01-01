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
public final /* synthetic */ class l8b implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ImageView b;
    public final /* synthetic */ p c;

    public /* synthetic */ l8b(ImageView imageView, p pVar, int i2) {
        this.a = i2;
        this.b = imageView;
        this.c = pVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        p pVar = this.c;
        ImageView imageView = this.b;
        gza gzaVar = (gza) obj;
        switch (i2) {
            case 0:
                gzaVar.getClass();
                gzaVar.b(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_X, 1.0f, 0.6f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_Y, 1.0f, 0.6f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ALPHA, 1.0f, 0.0f));
                gzaVar.d();
                pVar.k = new m8b(imageView, 1);
                gzaVar.c(ValueAnimatorSet$AnimatorsBatch$BatchPlayMode.TOGETHER);
                break;
            default:
                gzaVar.getClass();
                gzaVar.b(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_X, 1.0f, 0.6f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_Y, 1.0f, 0.6f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ALPHA, 1.0f, 0.0f));
                gzaVar.d();
                gzaVar.c(ValueAnimatorSet$AnimatorsBatch$BatchPlayMode.TOGETHER);
                pVar.k = new m8b(imageView, 0);
                break;
        }
        return Unit.a;
    }
}
