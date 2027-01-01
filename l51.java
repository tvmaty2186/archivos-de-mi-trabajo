package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class l51 extends j51 {
    public final char a;

    public l51(char c) {
        this.a = c;
    }

    @Override // defpackage.m51
    public final boolean c(char c) {
        return c == this.a;
    }

    public final String toString() {
        return "CharMatcher.is('" + m51.a(this.a) + "')";
    }
}
