package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class p51 extends g51 {
    public final int a;
    public final int b;
    public boolean c;
    public int d;

    public p51(char c, char c2, int i2) {
        this.a = i2;
        this.b = c2;
        boolean z = false;
        if (i2 <= 0 ? Intrinsics.c(c, c2) >= 0 : Intrinsics.c(c, c2) <= 0) {
            z = true;
        }
        this.c = z;
        this.d = z ? c : c2;
    }

    @Override // defpackage.g51
    public final char a() {
        int i2 = this.d;
        if (i2 != this.b) {
            this.d = this.a + i2;
        } else {
            if (!this.c) {
                gha.e();
                return (char) 0;
            }
            this.c = false;
        }
        return (char) i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c;
    }
}
