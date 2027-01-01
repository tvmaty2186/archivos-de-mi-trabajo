package defpackage;

import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.util.ValueAnimatorSet$AnimatorsBatch$BatchPlayMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class m8b implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ImageView b;

    public /* synthetic */ m8b(ImageView imageView, int i2) {
        this.a = i2;
        this.b = imageView;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        ImageView imageView = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj).intValue();
                imageView.setAlpha(1.0f);
                imageView.setImageResource(R.drawable.icon_item_video_collect_empty);
                imageView.setContentDescription(ji1.o(R.string.description_collect));
                break;
            case 1:
                ((Integer) obj).intValue();
                imageView.setImageResource(R.drawable.icon_item_video_collect);
                imageView.setContentDescription(ji1.o(R.string.description_un_collect));
                break;
            case 2:
                gza gzaVar = (gza) obj;
                gzaVar.getClass();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ALPHA, 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(40L);
                Unit unit = Unit.a;
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_X, 0.6f, 1.1f, 1.0f);
                objectAnimatorOfFloat2.setDuration(320L);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_Y, 0.6f, 1.1f, 1.0f);
                objectAnimatorOfFloat3.setDuration(320L);
                gzaVar.b(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                gzaVar.c(ValueAnimatorSet$AnimatorsBatch$BatchPlayMode.TOGETHER);
                Interpolator interpolatorB = zl7.b(0.26f, 0.0f, 0.34f, 1.0f);
                interpolatorB.getClass();
                gzaVar.c = interpolatorB;
                break;
            case 3:
                gza gzaVar2 = (gza) obj;
                gzaVar2.getClass();
                gzaVar2.b(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_X, 0.6f, 1.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_Y, 0.6f, 1.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ALPHA, 0.0f, 1.0f));
                gzaVar2.c(ValueAnimatorSet$AnimatorsBatch$BatchPlayMode.TOGETHER);
                gzaVar2.d();
                break;
            case 4:
                gza gzaVar3 = (gza) obj;
                gzaVar3.getClass();
                gzaVar3.b(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_X, 0.6f, 1.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_Y, 0.6f, 1.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ALPHA, 0.0f, 1.0f));
                gzaVar3.c(ValueAnimatorSet$AnimatorsBatch$BatchPlayMode.TOGETHER);
                gzaVar3.d();
                break;
            default:
                gza gzaVar4 = (gza) obj;
                gzaVar4.getClass();
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ALPHA, 0.0f, 1.0f);
                objectAnimatorOfFloat4.setDuration(40L);
                Unit unit2 = Unit.a;
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_X, 0.6f, 1.1f, 1.0f);
                objectAnimatorOfFloat5.setDuration(320L);
                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_Y, 0.6f, 1.1f, 1.0f);
                objectAnimatorOfFloat6.setDuration(320L);
                gzaVar4.b(objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
                Interpolator interpolatorB2 = zl7.b(0.26f, 0.0f, 0.34f, 1.0f);
                interpolatorB2.getClass();
                gzaVar4.c = interpolatorB2;
                gzaVar4.c(ValueAnimatorSet$AnimatorsBatch$BatchPlayMode.TOGETHER);
                break;
        }
        return Unit.a;
    }
}
