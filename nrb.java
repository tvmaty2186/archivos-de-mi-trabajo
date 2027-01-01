package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class nrb implements Comparable {
    public final int a;
    public final frb b;

    public nrb(int i2, frb frbVar) {
        this.a = i2;
        this.b = frbVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((nrb) obj).a);
    }
}
