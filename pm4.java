package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class pm4 {
    public final String a;
    public int b;

    public pm4(int i2, String str) {
        this.b = i2;
        this.a = str;
    }

    public void a(int i2) {
        if (this.b + i2 <= this.a.length()) {
            return;
        }
        zg0.p("Not enough bits");
    }

    public boolean b() {
        a(1);
        int i2 = this.b;
        this.b = i2 + 1;
        return this.a.charAt(i2) == '1';
    }

    public String c() {
        return this.a;
    }

    public int d(int i2) {
        a(i2);
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = i3 << 1;
            int i6 = this.b;
            this.b = i6 + 1;
            i3 = i5 | (this.a.charAt(i6) == '1' ? 1 : 0);
        }
        return i3;
    }

    public int e() {
        return this.b;
    }

    public void f(int i2) {
        a(i2);
        this.b += i2;
    }

    public pm4(String str) {
        this.a = str;
    }
}
