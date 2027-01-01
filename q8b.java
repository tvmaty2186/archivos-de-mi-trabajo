package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class q8b extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ ImageView b;

    public /* synthetic */ q8b(ImageView imageView, int i2) {
        this.a = i2;
        this.b = imageView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        ImageView imageView = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                imageView.setImageResource(R.drawable.icon_item_video_collect);
                imageView.setContentDescription(ji1.o(R.string.description_un_collect));
                break;
            default:
                imageView.setAlpha(1.0f);
                imageView.setImageResource(R.drawable.icon_item_video_collect_empty);
                imageView.setContentDescription(ji1.o(R.string.description_collect));
                break;
        }
    }
}
