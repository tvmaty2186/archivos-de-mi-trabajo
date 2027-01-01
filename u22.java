package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class u22 extends y22 {
    @Override // defpackage.x22, defpackage.r45
    public final int parseInto(h32 h32Var, CharSequence charSequence, int i2) {
        int i3;
        char cCharAt;
        int into = super.parseInto(h32Var, charSequence, i2);
        if (into >= 0 && into != (i3 = this.b + i2)) {
            if (this.c && ((cCharAt = charSequence.charAt(i2)) == '-' || cCharAt == '+')) {
                i3++;
            }
            if (into > i3) {
                return ~(i3 + 1);
            }
            if (into < i3) {
                return ~into;
            }
        }
        return into;
    }
}
