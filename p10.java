package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class p10 {
    public final /* synthetic */ int a;
    public int b;

    public /* synthetic */ p10(int i2, int i3) {
        this.a = i3;
        this.b = i2;
    }

    public static String b(int i2) {
        return "" + ((char) ((i2 >> 24) & 255)) + ((char) ((i2 >> 16) & 255)) + ((char) ((i2 >> 8) & 255)) + ((char) (i2 & 255));
    }

    public static String d(int i2) {
        return "" + ((char) ((i2 >> 24) & 255)) + ((char) ((i2 >> 16) & 255)) + ((char) ((i2 >> 8) & 255)) + ((char) (i2 & 255));
    }

    public static int f(int i2) {
        return (i2 >> 24) & 255;
    }

    public void a(int i2) {
        switch (this.a) {
            case 1:
                this.b = i2 | this.b;
                break;
            default:
                this.b = i2 | this.b;
                break;
        }
    }

    public boolean e(int i2) {
        switch (this.a) {
            case 1:
                return (this.b & i2) == i2;
            default:
                return (this.b & i2) == i2;
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return b(this.b);
            case 3:
                return d(this.b);
            default:
                return super.toString();
        }
    }
}
