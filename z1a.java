package defpackage;

import com.google.common.collect.ImmutableList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface z1a {
    void j(byte[] bArr, int i2, int i3, y1a y1aVar, xo1 xo1Var);

    default k1a m(int i2, int i3, byte[] bArr) {
        ev4 ev4VarBuilder = ImmutableList.builder();
        Objects.requireNonNull(ev4VarBuilder);
        j(bArr, 0, i3, y1a.c, new da8(ev4VarBuilder, 25));
        return new hx1(ev4VarBuilder.b());
    }

    int q();

    default void reset() {
    }
}
