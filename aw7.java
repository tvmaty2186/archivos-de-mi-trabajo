package defpackage;

import android.view.View;
import android.widget.TextView;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class aw7 implements View.OnLayoutChangeListener {
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = PlayerContainerView2.m0;
        float f = i4 - i2;
        float f2 = i5 - i3;
        if (f > f2) {
            f = f2;
        }
        float f3 = f / 375.0f;
        TextView textView = view instanceof TextView ? (TextView) view : null;
        if (textView != null) {
            textView.setTextSize(0, (32.0f * f3) + 0.5f);
        }
    }
}
