package defpackage;

import android.os.Parcel;
import android.util.SparseIntArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class d2b extends c2b {
    public final SparseIntArray d;
    public final Parcel e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f2586h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2587i;
    public int j;
    public int k;

    public d2b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new uy(0), new uy(0), new uy(0));
    }

    @Override // defpackage.c2b
    public final d2b a() {
        Parcel parcel = this.e;
        int iDataPosition = parcel.dataPosition();
        int i2 = this.j;
        if (i2 == this.f) {
            i2 = this.g;
        }
        return new d2b(parcel, iDataPosition, i2, dv9.l(new StringBuilder(), this.f2586h, "  "), this.a, this.b, this.c);
    }

    @Override // defpackage.c2b
    public final boolean e(int i2) {
        while (true) {
            int i3 = this.j;
            int i4 = this.k;
            if (i3 >= this.g) {
                return i4 == i2;
            }
            if (i4 == i2) {
                return true;
            }
            if (String.valueOf(i4).compareTo(String.valueOf(i2)) > 0) {
                return false;
            }
            int i5 = this.j;
            Parcel parcel = this.e;
            parcel.setDataPosition(i5);
            int i6 = parcel.readInt();
            this.k = parcel.readInt();
            this.j += i6;
        }
    }

    @Override // defpackage.c2b
    public final void i(int i2) {
        int i3 = this.f2587i;
        SparseIntArray sparseIntArray = this.d;
        Parcel parcel = this.e;
        if (i3 >= 0) {
            int i4 = sparseIntArray.get(i3);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i4);
            parcel.writeInt(iDataPosition - i4);
            parcel.setDataPosition(iDataPosition);
        }
        this.f2587i = i2;
        sparseIntArray.put(i2, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i2);
    }

    public d2b(Parcel parcel, int i2, int i3, String str, uy uyVar, uy uyVar2, uy uyVar3) {
        super(uyVar, uyVar2, uyVar3);
        this.d = new SparseIntArray();
        this.f2587i = -1;
        this.k = -1;
        this.e = parcel;
        this.f = i2;
        this.g = i3;
        this.j = i2;
        this.f2586h = str;
    }
}
