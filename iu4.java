package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class iu4 {
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final long f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3326h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f3327i;
    public final hu4 j;
    public boolean k;

    public iu4(String str, float f, float f2, float f3, float f4, long j, int i2, boolean z) {
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = j;
        this.g = i2;
        this.f3326h = z;
        ArrayList arrayList = new ArrayList();
        this.f3327i = arrayList;
        hu4 hu4Var = new hu4(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
        this.j = hu4Var;
        arrayList.add(hu4Var);
    }

    public final ju4 a() {
        b();
        while (true) {
            ArrayList arrayList = this.f3327i;
            if (arrayList.size() <= 1) {
                hu4 hu4Var = this.j;
                ju4 ju4Var = new ju4(this.a, this.b, this.c, this.d, this.e, new z0b(hu4Var.a, hu4Var.b, hu4Var.c, hu4Var.d, hu4Var.e, hu4Var.f, hu4Var.g, hu4Var.f2959h, hu4Var.f2960i, hu4Var.j), this.f, this.g, this.f3326h);
                this.k = true;
                return ju4Var;
            }
            b();
            hu4 hu4Var2 = (hu4) arrayList.remove(arrayList.size() - 1);
            ((hu4) yz0.e(1, arrayList)).j.add(new z0b(hu4Var2.a, hu4Var2.b, hu4Var2.c, hu4Var2.d, hu4Var2.e, hu4Var2.f, hu4Var2.g, hu4Var2.f2959h, hu4Var2.f2960i, hu4Var2.j));
        }
    }

    public final void b() {
        if (this.k) {
            j2b.h("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
    }
}
