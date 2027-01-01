package defpackage;

import java.util.Iterator;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class l23 implements Sequence, q23 {
    public final /* synthetic */ int a;
    public final Sequence b;
    public final int c;

    public l23(Sequence sequence, int i2, int i3) {
        this.a = i3;
        sequence.getClass();
        switch (i3) {
            case 1:
                this.b = sequence;
                this.c = i2;
                if (i2 >= 0) {
                    return;
                }
                gha.i(ij6.o("count must be non-negative, but was ", i2, '.'));
                throw null;
            default:
                this.b = sequence;
                this.c = i2;
                if (i2 >= 0) {
                    return;
                }
                gha.i(ij6.o("count must be non-negative, but was ", i2, '.'));
                throw null;
        }
    }

    @Override // defpackage.q23
    public final Sequence a(int i2) {
        switch (this.a) {
            case 0:
                int i3 = this.c + i2;
                return i3 < 0 ? new l23(this, i2, 0) : new l23(this.b, i3, 0);
            default:
                int i4 = this.c;
                return i2 >= i4 ? m83.a : new l0a(this.b, i2, i4);
        }
    }

    @Override // defpackage.q23
    public final Sequence b(int i2) {
        switch (this.a) {
            case 0:
                int i3 = this.c;
                int i4 = i3 + i2;
                return i4 < 0 ? new l23(this, i2, 1) : new l0a(this.b, i3, i4);
            default:
                return i2 >= this.c ? this : new l23(this.b, i2, 1);
        }
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new k23(this);
            default:
                return new k23(this, (byte) 0);
        }
    }
}
