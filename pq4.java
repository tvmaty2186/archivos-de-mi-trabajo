package defpackage;

import android.view.View;
import com.facebook.react.bridge.UiThreadUtil;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface pq4 extends rq4 {
    void addView(View view, View view2, int i2);

    View getChildAt(View view, int i2);

    int getChildCount(View view);

    default void removeAllViews(View view) {
        view.getClass();
        UiThreadUtil.assertOnUiThread();
        int childCount = getChildCount(view);
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                return;
            } else {
                removeViewAt(view, childCount);
            }
        }
    }

    void removeViewAt(View view, int i2);
}
