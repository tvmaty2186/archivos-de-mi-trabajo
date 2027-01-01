package defpackage;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class nya implements View.OnApplyWindowInsetsListener {
    public final /* synthetic */ int a;

    public nya(int i2) {
        this.a = i2;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Insets insets = windowInsets.getInsets(this.a);
        view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        return windowInsets;
    }
}
