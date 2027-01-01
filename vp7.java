package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class vp7 {
    public final int[] a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4400h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f4401i;

    public vp7(int i2) {
        switch (i2) {
            case 1:
                this.f4401i = new gl7();
                this.a = new int[256];
                break;
            default:
                this.f4401i = new hl7();
                this.a = new int[256];
                break;
        }
    }
}
