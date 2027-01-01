package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class eg3 {
    public final vga a;
    public final int[] b;

    public eg3(int i2, vga vgaVar, int[] iArr) {
        if (iArr.length == 0) {
            hw6.X("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = vgaVar;
        this.b = iArr;
    }
}
