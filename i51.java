package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class i51 extends j51 {
    public static final i51 c = new i51("CharMatcher.ascii()", 0);
    public static final i51 d = new i51("CharMatcher.none()", 1);
    public final String a;
    public final /* synthetic */ int b;

    public i51(String str, int i2) {
        this.b = i2;
        this.a = str;
    }

    @Override // defpackage.m51
    public int b(CharSequence charSequence, int i2) {
        switch (this.b) {
            case 1:
                xz8.p(i2, charSequence.length());
                return -1;
            default:
                return super.b(charSequence, i2);
        }
    }

    @Override // defpackage.m51
    public final boolean c(char c2) {
        switch (this.b) {
            case 0:
                return c2 <= 127;
            default:
                return false;
        }
    }

    public final String toString() {
        return this.a;
    }
}
