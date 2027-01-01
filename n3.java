package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class n3 {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;

    public n3(int i2, int i3) {
        this.a = 7;
        if (i2 < 0) {
            l2c.i("Lower bound cannot be negative");
            throw null;
        }
        if (i2 > i3) {
            l2c.i("Lower bound cannot be greater then upper bound");
            throw null;
        }
        this.b = i2;
        this.c = i3;
        this.d = i2;
    }

    public boolean a() {
        return this.d >= this.c;
    }

    public void b(int i2) {
        int i3 = this.c;
        int i4 = this.b;
        if (i2 < i4) {
            l2c.i(jl5.e(i2, i4, "pos: ", " < lowerBound: "));
        } else if (i2 <= i3) {
            this.d = i2;
        } else {
            l2c.i(jl5.e(i2, i3, "pos: ", " > upperBound: "));
        }
    }

    public String toString() {
        switch (this.a) {
            case 7:
                return "[" + Integer.toString(this.b) + '>' + Integer.toString(this.d) + '>' + Integer.toString(this.c) + ']';
            default:
                return super.toString();
        }
    }

    public /* synthetic */ n3(int i2, int i3, int i4, int i5) {
        this.a = i5;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }
}
