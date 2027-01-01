package kotlin.collections;

import defpackage.gha;
import defpackage.ij6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class c {
    public static final void a(int i2, int i3) {
        if (i2 <= 0 || i3 <= 0) {
            gha.i(i2 != i3 ? ij6.j(i2, i3, "Both size ", " and step ", " must be greater than zero.") : ij6.k(i2, "size ", " must be greater than zero."));
        }
    }
}
