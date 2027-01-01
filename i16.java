package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i16 implements Comparator {
    public final /* synthetic */ int a;

    public i16(int i2) {
        this.a = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int i2 = this.a;
        return ti1.b(Integer.valueOf(Math.abs(iIntValue - i2)), Integer.valueOf(Math.abs(((Number) obj2).intValue() - i2)));
    }
}
