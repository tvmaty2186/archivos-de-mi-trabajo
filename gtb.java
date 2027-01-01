package defpackage;

import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class gtb extends ftb {
    public wy4 n;
    public wy4 o;
    public wy4 p;

    public gtb(@NonNull ktb ktbVar, @NonNull WindowInsets windowInsets) {
        super(ktbVar, windowInsets);
        this.n = null;
        this.o = null;
        this.p = null;
    }

    @Override // defpackage.itb
    @NonNull
    public wy4 h() {
        if (this.o == null) {
            this.o = wy4.c(this.c.getMandatorySystemGestureInsets());
        }
        return this.o;
    }

    @Override // defpackage.itb
    @NonNull
    public wy4 j() {
        if (this.n == null) {
            this.n = wy4.c(this.c.getSystemGestureInsets());
        }
        return this.n;
    }

    @Override // defpackage.itb
    @NonNull
    public wy4 l() {
        if (this.p == null) {
            this.p = wy4.c(this.c.getTappableElementInsets());
        }
        return this.p;
    }

    @Override // defpackage.dtb, defpackage.itb
    @NonNull
    public ktb m(int i2, int i3, int i4, int i5) {
        return ktb.h(this.c.inset(i2, i3, i4, i5), null);
    }

    @Override // defpackage.etb, defpackage.itb
    public void s(@Nullable wy4 wy4Var) {
    }
}
