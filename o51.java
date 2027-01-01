package defpackage;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class o51 implements Iterable, bl5 {

    @NotNull
    public static final n51 d = new n51(null);
    public final char a;
    public final char b;
    public final int c = 1;

    public o51(char c, char c2) {
        this.a = c;
        this.b = (char) ki1.t(c, c2, 1);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new p51(this.a, this.b, this.c);
    }
}
