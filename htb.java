package defpackage;

import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class htb extends gtb {
    public static final ktb q = ktb.h(WindowInsets.CONSUMED, null);

    public htb(@NonNull ktb ktbVar, @NonNull WindowInsets windowInsets) {
        super(ktbVar, windowInsets);
    }

    @Override // defpackage.dtb, defpackage.itb
    @NonNull
    public wy4 f(int i2) {
        return wy4.c(this.c.getInsets(jtb.a(i2)));
    }

    @Override // defpackage.dtb, defpackage.itb
    @NonNull
    public wy4 g(int i2) {
        return wy4.c(this.c.getInsetsIgnoringVisibility(jtb.a(i2)));
    }

    @Override // defpackage.dtb, defpackage.itb
    public boolean p(int i2) {
        return this.c.isVisible(jtb.a(i2));
    }

    @Override // defpackage.dtb, defpackage.itb
    public final void d(@NonNull View view) {
    }
}
