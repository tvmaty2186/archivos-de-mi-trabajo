package io.ktor.utils.io.core.internal;

import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/core/internal/CharArraySequence;", "", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CharArraySequence implements CharSequence {
    @Override // java.lang.CharSequence
    public final char charAt(int i2) {
        if (i2 < 0) {
            throw null;
        }
        throw new IndexOutOfBoundsException(ij6.k(i2, "String index out of bounds: ", " > 0"));
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return 0;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i2, int i3) {
        if (i2 < 0) {
            throw new IllegalArgumentException(dv9.h("startIndex shouldn't be negative: ", i2).toString());
        }
        if (i2 > 0) {
            throw new IllegalArgumentException(ij6.k(i2, "startIndex is too large: ", " > 0").toString());
        }
        if (i2 + i3 > 0) {
            throw new IllegalArgumentException(ij6.k(i3, "endIndex is too large: ", " > 0").toString());
        }
        if (i3 >= i2) {
            throw null;
        }
        throw new IllegalArgumentException(jl5.e(i2, i3, "endIndex should be greater or equal to startIndex: ", " > ").toString());
    }
}
