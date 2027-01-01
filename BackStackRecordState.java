package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle$State;
import defpackage.j2b;
import defpackage.v10;
import defpackage.w14;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"BanParcelableUsage"})
final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new b(0);
    private static final String TAG = "FragmentManager";
    public final int[] a;
    public final ArrayList b;
    public final int[] c;
    public final int[] d;
    public final int e;
    public final String f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f227h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence f228i;
    public final int j;
    public final CharSequence k;
    public final ArrayList l;
    public final ArrayList m;
    public final boolean n;

    public BackStackRecordState(a aVar) {
        int size = aVar.a.size();
        this.a = new int[size * 6];
        if (!aVar.g) {
            j2b.h("Not on back stack");
            throw null;
        }
        this.b = new ArrayList(size);
        this.c = new int[size];
        this.d = new int[size];
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            w14 w14Var = (w14) aVar.a.get(i3);
            int i4 = i2 + 1;
            this.a[i2] = w14Var.a;
            ArrayList arrayList = this.b;
            Fragment fragment = w14Var.b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.a;
            iArr[i4] = w14Var.c ? 1 : 0;
            iArr[i2 + 2] = w14Var.d;
            iArr[i2 + 3] = w14Var.e;
            int i5 = i2 + 5;
            iArr[i2 + 4] = w14Var.f;
            i2 += 6;
            iArr[i5] = w14Var.g;
            this.c[i3] = w14Var.f4431h.ordinal();
            this.d[i3] = w14Var.f4432i.ordinal();
        }
        this.e = aVar.f;
        this.f = aVar.f4535i;
        this.g = aVar.t;
        this.f227h = aVar.j;
        this.f228i = aVar.k;
        this.j = aVar.l;
        this.k = aVar.m;
        this.l = aVar.n;
        this.m = aVar.o;
        this.n = aVar.p;
    }

    private void fillInBackStackRecord(@NonNull a aVar) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int[] iArr = this.a;
            boolean z = true;
            if (i2 >= iArr.length) {
                aVar.f = this.e;
                aVar.f4535i = this.f;
                aVar.g = true;
                aVar.j = this.f227h;
                aVar.k = this.f228i;
                aVar.l = this.j;
                aVar.m = this.k;
                aVar.n = this.l;
                aVar.o = this.m;
                aVar.p = this.n;
                return;
            }
            w14 w14Var = new w14();
            int i4 = i2 + 1;
            w14Var.a = iArr[i2];
            if (w.J(2)) {
                Objects.toString(aVar);
                int i5 = iArr[i4];
            }
            w14Var.f4431h = Lifecycle$State.values()[this.c[i3]];
            w14Var.f4432i = Lifecycle$State.values()[this.d[i3]];
            int i6 = i2 + 2;
            if (iArr[i4] == 0) {
                z = false;
            }
            w14Var.c = z;
            int i7 = iArr[i6];
            w14Var.d = i7;
            int i8 = iArr[i2 + 3];
            w14Var.e = i8;
            int i9 = i2 + 5;
            int i10 = iArr[i2 + 4];
            w14Var.f = i10;
            i2 += 6;
            int i11 = iArr[i9];
            w14Var.g = i11;
            aVar.b = i7;
            aVar.c = i8;
            aVar.d = i10;
            aVar.e = i11;
            aVar.b(w14Var);
            i3++;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public a instantiate(@NonNull w wVar, @NonNull Map<String, Fragment> map) {
        a aVar = new a(wVar);
        fillInBackStackRecord(aVar);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i2 >= arrayList.size()) {
                return aVar;
            }
            String str = (String) arrayList.get(i2);
            if (str != null) {
                Fragment fragment = map.get(str);
                if (fragment == null) {
                    j2b.h(v10.j(new StringBuilder("Restoring FragmentTransaction "), this.f, " failed due to missing saved state for Fragment (", str, ")"));
                    return null;
                }
                ((w14) aVar.a.get(i2)).b = fragment;
            }
            i2++;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeIntArray(this.a);
        parcel.writeStringList(this.b);
        parcel.writeIntArray(this.c);
        parcel.writeIntArray(this.d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.f227h);
        TextUtils.writeToParcel(this.f228i, parcel, 0);
        parcel.writeInt(this.j);
        TextUtils.writeToParcel(this.k, parcel, 0);
        parcel.writeStringList(this.l);
        parcel.writeStringList(this.m);
        parcel.writeInt(this.n ? 1 : 0);
    }

    @NonNull
    public a instantiate(@NonNull w wVar) {
        a aVar = new a(wVar);
        fillInBackStackRecord(aVar);
        aVar.t = this.g;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i2 < arrayList.size()) {
                String str = (String) arrayList.get(i2);
                if (str != null) {
                    ((w14) aVar.a.get(i2)).b = wVar.c.b(str);
                }
                i2++;
            } else {
                aVar.e(1);
                return aVar;
            }
        }
    }

    public BackStackRecordState(Parcel parcel) {
        this.a = parcel.createIntArray();
        this.b = parcel.createStringArrayList();
        this.c = parcel.createIntArray();
        this.d = parcel.createIntArray();
        this.e = parcel.readInt();
        this.f = parcel.readString();
        this.g = parcel.readInt();
        this.f227h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f228i = (CharSequence) creator.createFromParcel(parcel);
        this.j = parcel.readInt();
        this.k = (CharSequence) creator.createFromParcel(parcel);
        this.l = parcel.createStringArrayList();
        this.m = parcel.createStringArrayList();
        this.n = parcel.readInt() != 0;
    }
}
