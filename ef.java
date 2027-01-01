package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import io.bidmachine.rendering.ad.view.AdView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ef extends View {
    public final /* synthetic */ int a = 1;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef(AdView adView, Context context) {
        super(context);
        context.getClass();
        this.b = adView;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        switch (this.a) {
            case 0:
                super.onDetachedFromWindow();
                AdView adView = (AdView) this.b;
                mq5.b(adView.b, "onDetachedFromWindow", false, new Object[0]);
                adView.n = false;
                adView.i();
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    public /* synthetic */ ef(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }
}
