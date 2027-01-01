package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class dg3 {
    public final uga a;
    public final int[] b;

    public dg3(uga ugaVar, int... iArr) {
        if (iArr.length == 0) {
            te6.c0("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = ugaVar;
        this.b = iArr;
    }
}
