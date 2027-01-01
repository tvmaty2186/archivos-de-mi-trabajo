package defpackage;

import com.google.common.collect.EnumMultiset;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ea3 implements Iterator {
    public int a = 0;
    public int b = -1;
    public final /* synthetic */ EnumMultiset c;
    public final /* synthetic */ int d;
    public final /* synthetic */ EnumMultiset e;

    public ea3(EnumMultiset enumMultiset, int i2) {
        this.d = i2;
        this.e = enumMultiset;
        this.c = enumMultiset;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i2 = this.a;
            EnumMultiset enumMultiset = this.c;
            if (i2 >= enumMultiset.enumConstants.length) {
                return false;
            }
            int[] iArr = enumMultiset.counts;
            int i3 = this.a;
            if (iArr[i3] > 0) {
                return true;
            }
            this.a = i3 + 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object fa3Var;
        if (!hasNext()) {
            gha.e();
            return null;
        }
        int i2 = this.a;
        switch (this.d) {
            case 0:
                fa3Var = this.e.enumConstants[i2];
                break;
            default:
                fa3Var = new fa3(this, i2);
                break;
        }
        int i3 = this.a;
        this.b = i3;
        this.a = i3 + 1;
        return fa3Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        rv.o(this.b >= 0);
        EnumMultiset enumMultiset = this.c;
        if (enumMultiset.counts[this.b] > 0) {
            EnumMultiset.access$210(enumMultiset);
            EnumMultiset.access$322(enumMultiset, enumMultiset.counts[this.b]);
            enumMultiset.counts[this.b] = 0;
        }
        this.b = -1;
    }
}
