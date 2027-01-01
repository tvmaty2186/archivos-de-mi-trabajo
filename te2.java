package defpackage;

import java.util.Iterator;
import kotlin.Pair;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class te2 implements Iterator, bl5 {
    public int a = -1;
    public int b;
    public int c;
    public IntRange d;
    public int e;
    public final /* synthetic */ ue2 f;

    public te2(ue2 ue2Var) {
        this.f = ue2Var;
        int iD = jg8.d(0, 0, ue2Var.a.length());
        this.b = iD;
        this.c = iD;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:18:0x0073  */
    public final void a() {
        Pair pair;
        ue2 ue2Var = this.f;
        CharSequence charSequence = ue2Var.a;
        int i2 = this.c;
        if (i2 < 0) {
            this.a = 0;
            this.d = null;
            return;
        }
        int i3 = ue2Var.b;
        if (i3 > 0) {
            int i4 = this.e + 1;
            this.e = i4;
            if (i4 >= i3) {
                this.d = new IntRange(this.b, StringsKt.R(charSequence), 1);
                this.c = -1;
            } else if (i2 > charSequence.length() && (pair = (Pair) ue2Var.c.invoke(charSequence, Integer.valueOf(this.c))) != null) {
                int iIntValue = ((Number) pair.component1()).intValue();
                int iIntValue2 = ((Number) pair.component2()).intValue();
                this.d = jg8.j(this.b, iIntValue);
                int i5 = iIntValue + iIntValue2;
                this.b = i5;
                this.c = i5 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.d = new IntRange(this.b, StringsKt.R(charSequence), 1);
                this.c = -1;
            }
        } else if (i2 > charSequence.length()) {
            this.d = new IntRange(this.b, StringsKt.R(charSequence), 1);
            this.c = -1;
        } else {
            int iIntValue3 = ((Number) pair.component1()).intValue();
            int iIntValue4 = ((Number) pair.component2()).intValue();
            this.d = jg8.j(this.b, iIntValue3);
            int i6 = iIntValue3 + iIntValue4;
            this.b = i6;
            this.c = i6 + (iIntValue4 == 0 ? 1 : 0);
        }
        this.a = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a == -1) {
            a();
        }
        return this.a == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.a == -1) {
            a();
        }
        if (this.a == 0) {
            gha.e();
            return null;
        }
        IntRange intRange = this.d;
        intRange.getClass();
        this.d = null;
        this.a = -1;
        return intRange;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
