package defpackage;

import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class hu6 {
    public final ImmutableList a;
    public final int[] b;

    public hu6(ImmutableList immutableList, int[] iArr, int i2) {
        switch (i2) {
            case 1:
                this.a = ImmutableList.copyOf((Collection) immutableList);
                this.b = iArr;
                break;
            default:
                this.a = ImmutableList.copyOf((Collection) immutableList);
                this.b = iArr;
                break;
        }
    }
}
