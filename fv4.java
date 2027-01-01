package defpackage;

import com.google.common.collect.ImmutableList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class fv4 extends x0 {
    public final ImmutableList c;

    public fv4(int i2, ImmutableList immutableList) {
        super(immutableList.size(), i2);
        this.c = immutableList;
    }

    @Override // defpackage.x0
    public final Object a(int i2) {
        return this.c.get(i2);
    }
}
