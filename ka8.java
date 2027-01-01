package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ka8 {
    public final int a;
    public final int b;
    public final float[] c;
    public final float[] d;

    public ka8(float[] fArr, int i2, float[] fArr2, int i3, int i4) {
        switch (i4) {
            case 1:
                this.a = i2;
                jna.d(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
                this.c = fArr;
                this.d = fArr2;
                this.b = i3;
                break;
            default:
                this.a = i2;
                bxb.h(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
                this.c = fArr;
                this.d = fArr2;
                this.b = i3;
                break;
        }
    }
}
