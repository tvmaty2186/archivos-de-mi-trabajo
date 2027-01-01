package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.ComicLayoutManager;
import com.airbnb.lottie.LottieAnimationView;
import com.crazymaple.reelshort.comic.view.ComicImageView;
import com.google.android.material.appbar.AppBarLayout;
import com.newleaf.app.android.victor.dialog.RewardGuideDialog;
import com.newleaf.app.android.victor.hall.foryou.manage.c;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dt implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dt(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                AppBarLayout appBarLayout = (AppBarLayout) obj2;
                int i3 = AppBarLayout.z;
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((g96) obj).m(fFloatValue);
                Drawable drawable = appBarLayout.v;
                if (drawable instanceof g96) {
                    ((g96) drawable).m(fFloatValue);
                }
                Iterator it = appBarLayout.r.iterator();
                if (it.hasNext()) {
                    throw dv9.e(it);
                }
                return;
            case 1:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj2;
                ComicImageView comicImageView = (ComicImageView) obj;
                int i4 = ComicImageView.j;
                valueAnimator.getClass();
                if (lottieAnimationView != null) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    animatedValue.getClass();
                    lottieAnimationView.setProgress(((Float) animatedValue).floatValue());
                }
                comicImageView.postInvalidateOnAnimation();
                return;
            case 2:
                Rect rect = (Rect) valueAnimator.getAnimatedValue();
                ((ComicLayoutManager) obj2).A((ComicImageView) obj, rect.left, rect.top, rect.right, rect.bottom);
                return;
            case 3:
                int iIntValue = ((Integer) ij6.g(valueAnimator)).intValue();
                View view = ((gdb) obj2).B;
                GradientDrawable gradientDrawable = ((c) obj).c;
                gradientDrawable.setColor(iIntValue);
                gradientDrawable.setCornerRadius(z69.a(6.0f));
                view.setBackground(gradientDrawable);
                return;
            case 4:
                RewardGuideDialog rewardGuideDialog = (RewardGuideDialog) obj2;
                ValueAnimator valueAnimator2 = (ValueAnimator) obj;
                valueAnimator.getClass();
                FrameLayout frameLayout = ((im2) rewardGuideDialog.o()).r;
                Object animatedValue2 = valueAnimator2.getAnimatedValue();
                animatedValue2.getClass();
                frameLayout.setScaleX(((Float) animatedValue2).floatValue());
                FrameLayout frameLayout2 = ((im2) rewardGuideDialog.o()).r;
                Object animatedValue3 = valueAnimator2.getAnimatedValue();
                animatedValue3.getClass();
                frameLayout2.setScaleY(((Float) animatedValue3).floatValue());
                return;
            default:
                ((View) ((ksb) ((qza) obj2).a).e.getParent()).invalidate();
                return;
        }
    }
}
