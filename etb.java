package defpackage;

import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class etb extends dtb {
    public wy4 m;

    public etb(@NonNull ktb ktbVar, @NonNull WindowInsets windowInsets) {
        super(ktbVar, windowInsets);
        this.m = null;
    }

    @Override // defpackage.itb
    @NonNull
    public ktb b() {
        return ktb.h(this.c.consumeStableInsets(), null);
    }

    @Override // defpackage.itb
    @NonNull
    public ktb c() {
        return ktb.h(this.c.consumeSystemWindowInsets(), null);
    }

    @Override // defpackage.itb
    @NonNull
    public final wy4 i() {
        if (this.m == null) {
            WindowInsets windowInsets = this.c;
            this.m = wy4.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.m;
    }

    @Override // defpackage.itb
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // defpackage.itb
    public void s(@Nullable wy4 wy4Var) {
        this.m = wy4Var;
    }
}
