package defpackage;

import android.graphics.Outline;
import android.graphics.Path;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ci9 extends ViewOutlineProvider {
    public final /* synthetic */ di9 a;

    public ci9(di9 di9Var) {
        this.a = di9Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Path path = this.a.e;
        if (path.isEmpty()) {
            return;
        }
        outline.setPath(path);
    }
}
