package io.ktor.http.cio.internals;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http-cio"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TokenizerKt {
    public static final int a(CharArrayBuilder charArrayBuilder, MutableRange mutableRange) {
        int i2 = mutableRange.a;
        int i3 = mutableRange.b;
        if (i2 < i3 && !kotlin.text.CharsKt.b(charArrayBuilder.charAt(i2))) {
            do {
                i2++;
                if (i2 >= i3) {
                    break;
                }
            } while (!kotlin.text.CharsKt.b(charArrayBuilder.charAt(i2)));
        }
        return i2;
    }

    public static final void b(CharArrayBuilder charArrayBuilder, MutableRange mutableRange) {
        int i2 = mutableRange.a;
        int i3 = mutableRange.b;
        if (i2 >= i3 || !kotlin.text.CharsKt.b(charArrayBuilder.charAt(i2))) {
            return;
        }
        do {
            i2++;
            if (i2 >= i3) {
                break;
            }
        } while (kotlin.text.CharsKt.b(charArrayBuilder.charAt(i2)));
        mutableRange.a = i2;
    }
}
