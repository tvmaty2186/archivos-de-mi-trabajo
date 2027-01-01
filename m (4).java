package j$.time.temporal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m implements l {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;

    public /* synthetic */ m(int i2, int i3) {
        this.a = i3;
        this.b = i2;
    }

    @Override // j$.time.temporal.l
    public final Temporal f(Temporal temporal) {
        int i2 = this.a;
        int i3 = this.b;
        switch (i2) {
            case 0:
                int iH = temporal.h(a.DAY_OF_WEEK);
                if (iH == i3) {
                    return temporal;
                }
                int i4 = iH - i3;
                return temporal.b(i4 >= 0 ? 7 - i4 : -i4, ChronoUnit.DAYS);
            default:
                int iH2 = temporal.h(a.DAY_OF_WEEK);
                if (iH2 == i3) {
                    return temporal;
                }
                int i5 = i3 - iH2;
                return temporal.c(i5 >= 0 ? 7 - i5 : -i5, ChronoUnit.DAYS);
        }
    }
}
