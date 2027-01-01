package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.ImageView;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class r8b extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;
    public final /* synthetic */ int c;

    public /* synthetic */ r8b(View view, int i2, int i3) {
        this.a = i3;
        this.b = view;
        this.c = i2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i2;
        switch (this.a) {
            case 2:
                animator.getClass();
                Map map = y94.a;
                y94.a.remove(animator);
                View view = this.b;
                if (view != null && (i2 = this.c) != 0 && Intrinsics.b(view.getTag(i2), animator)) {
                    view.setTag(i2, null);
                }
                animator.removeListener(this);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        View view = this.b;
        int i3 = this.c;
        animator.getClass();
        switch (i2) {
            case 0:
                ((ImageView) view).setImageResource(i3);
                break;
            case 1:
                ImageView imageView = (ImageView) view;
                imageView.setAlpha(1.0f);
                imageView.setImageResource(i3);
                break;
            default:
                Map map = y94.a;
                y94.a.remove(animator);
                if (view != null && i3 != 0 && Intrinsics.b(view.getTag(i3), animator)) {
                    view.setTag(i3, null);
                }
                animator.removeListener(this);
                break;
        }
    }
}
