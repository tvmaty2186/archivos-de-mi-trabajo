package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.mbridge.msdk.foundation.entity.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class y5c {
    public static View a(View view) {
        view.getClass();
        ViewGroup viewGroup = (ViewGroup) view.findViewWithTag(b.JSON_KEY_ADS);
        if (viewGroup == null) {
            return view;
        }
        int childCount = viewGroup.getChildCount();
        View view2 = viewGroup;
        int i2 = 0;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            int measuredHeight = childAt.getMeasuredHeight() * childAt.getMeasuredWidth();
            if (measuredHeight > i2) {
                view2 = childAt;
                i2 = measuredHeight;
            }
        }
        return view2;
    }
}
