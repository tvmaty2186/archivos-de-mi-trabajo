package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class n86 {
    public final TimeInterpolator a;
    public final View b;
    public final int c;
    public final int d;
    public final int e;
    public fb0 f;

    public n86(View view) {
        this.b = view;
        Context context = view.getContext();
        this.a = lb0.U(context, R.attr.motionEasingStandardDecelerateInterpolator, zl7.b(0.0f, 0.0f, 0.0f, 1.0f));
        this.c = lb0.T(context, R.attr.motionDurationMedium2, 300);
        this.d = lb0.T(context, R.attr.motionDurationShort3, 150);
        this.e = lb0.T(context, R.attr.motionDurationShort2, 100);
    }
}
