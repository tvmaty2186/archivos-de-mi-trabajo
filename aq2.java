package defpackage;

import android.animation.ValueAnimator;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment;
import com.newleaf.app.android.victor.view.SLoadingIndicatorView2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class aq2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ aq2(int i2, SLoadingIndicatorView2 sLoadingIndicatorView2) {
        this.b = i2;
        this.c = sLoadingIndicatorView2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.a;
        Object obj = this.c;
        int i3 = this.b;
        switch (i2) {
            case 0:
                DiscoverFirstChannelFragment discoverFirstChannelFragment = (DiscoverFirstChannelFragment) obj;
                float fFloatValue = ((Float) ij6.g(valueAnimator)).floatValue();
                discoverFirstChannelFragment.x = fFloatValue;
                discoverFirstChannelFragment.O(fFloatValue, i3);
                break;
            default:
                SLoadingIndicatorView2 sLoadingIndicatorView2 = (SLoadingIndicatorView2) obj;
                float[] fArr = SLoadingIndicatorView2.f;
                float fFloatValue2 = ((Float) ij6.g(valueAnimator)).floatValue();
                float[] fArr2 = sLoadingIndicatorView2.a;
                if (i3 < fArr2.length) {
                    fArr2[i3] = fFloatValue2;
                    sLoadingIndicatorView2.postInvalidateOnAnimation();
                }
                break;
        }
    }

    public /* synthetic */ aq2(DiscoverFirstChannelFragment discoverFirstChannelFragment, int i2) {
        this.c = discoverFirstChannelFragment;
        this.b = i2;
    }
}
