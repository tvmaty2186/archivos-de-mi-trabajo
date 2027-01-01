package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface d1b {
    long A(lo loVar, lo loVar2, lo loVar3);

    default boolean G() {
        return false;
    }

    default lo g(lo loVar, lo loVar2, lo loVar3) {
        loVar.getClass();
        loVar2.getClass();
        loVar3.getClass();
        return l(A(loVar, loVar2, loVar3), loVar, loVar2, loVar3);
    }

    lo l(long j, lo loVar, lo loVar2, lo loVar3);

    lo o(long j, lo loVar, lo loVar2, lo loVar3);
}
