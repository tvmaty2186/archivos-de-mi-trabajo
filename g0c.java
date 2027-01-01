package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.ImageView;
import com.mbridge.msdk.config.component.animation.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g0c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;

    public /* synthetic */ g0c(int i2, View view) {
        this.a = i2;
        this.b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.a;
        View view = this.b;
        switch (i2) {
            case 0:
                b.a((ImageView) view, valueAnimator);
                break;
            default:
                b.a(view, valueAnimator);
                break;
        }
    }
}
