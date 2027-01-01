package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class v94 extends fz1 {
    public final /* synthetic */ View d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v94(LinearLayout linearLayout) {
        super(0);
        this.d = linearLayout;
    }

    @Override // defpackage.q7a
    public final void b(Drawable drawable) {
        this.d.setBackground(null);
    }

    @Override // defpackage.q7a
    public final void e(Object obj) {
        this.d.setBackground((Drawable) obj);
    }
}
