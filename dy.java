package defpackage;

import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class dy implements CharSequence {
    public final char[] a;
    public int b;

    public dy(char[] cArr) {
        this.a = cArr;
        this.b = cArr.length;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i2) {
        return this.a[i2];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.b;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i2, int i3) {
        return d.k(this.a, i2, Math.min(i3, this.b));
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        int i2 = this.b;
        return d.k(this.a, 0, Math.min(i2, i2));
    }
}
