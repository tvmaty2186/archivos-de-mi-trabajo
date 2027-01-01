package defpackage;

import java.util.Iterator;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class l0a implements Sequence, q23 {
    public final Sequence a;
    public final int b;
    public final int c;

    public l0a(Sequence sequence, int i2, int i3) {
        sequence.getClass();
        this.a = sequence;
        this.b = i2;
        this.c = i3;
        if (i2 < 0) {
            gha.i(dv9.h("startIndex should be non-negative, but is ", i2));
            throw null;
        }
        if (i3 < 0) {
            gha.i(dv9.h("endIndex should be non-negative, but is ", i3));
            throw null;
        }
        if (i3 >= i2) {
            return;
        }
        gha.i(jl5.e(i3, i2, "endIndex should be not less than startIndex, but was ", " < "));
        throw null;
    }

    @Override // defpackage.q23
    public final Sequence a(int i2) {
        int i3 = this.c;
        int i4 = this.b;
        return i2 >= i3 - i4 ? m83.a : new l0a(this.a, i4 + i2, i3);
    }

    @Override // defpackage.q23
    public final Sequence b(int i2) {
        int i3 = this.c;
        int i4 = this.b;
        return i2 >= i3 - i4 ? this : new l0a(this.a, i4, i2 + i4);
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        return new np7(this);
    }
}
