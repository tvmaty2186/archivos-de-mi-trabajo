package defpackage;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class so implements CharSequence {
    public final String a;
    public final List b;
    public final List c;
    public final List d;

    public so(String str, List list, List list2, List list3) {
        str.getClass();
        list3.getClass();
        this.a = str;
        this.b = list;
        this.c = list2;
        this.d = list3;
        int size = list2.size();
        int i2 = -1;
        int i3 = 0;
        while (i3 < size) {
            ro roVar = (ro) list2.get(i3);
            int i4 = roVar.b;
            int i5 = roVar.c;
            if (i4 < i2) {
                zg0.p("ParagraphStyle should not overlap");
                throw null;
            }
            if (i5 > this.a.length()) {
                gha.i(js1.h(roVar.b, i5, ", ", ") is out of boundary", new StringBuilder("ParagraphStyle range [")));
                throw null;
            }
            i3++;
            i2 = i5;
        }
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i2) {
        return this.a.charAt(i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof so)) {
            return false;
        }
        so soVar = (so) obj;
        return Intrinsics.b(this.a, soVar.a) && Intrinsics.b(this.b, soVar.b) && Intrinsics.b(this.c, soVar.c) && Intrinsics.b(this.d, soVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + dv9.a(dv9.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.a.length();
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i2, int i3) {
        if (i2 <= i3) {
            String str = this.a;
            return (i2 == 0 && i3 == str.length()) ? this : new so(str.substring(i2, i3), to.a(i2, i3, this.b), to.a(i2, i3, this.c), to.a(i2, i3, this.d));
        }
        qh1.e("start (", i2, i3, ") should be less or equal to end (");
        return null;
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public so(String str, List list, int i2) {
        list = (i2 & 2) != 0 ? EmptyList.INSTANCE : list;
        EmptyList emptyList = EmptyList.INSTANCE;
        str.getClass();
        list.getClass();
        emptyList.getClass();
        this(str, list, emptyList, emptyList);
    }
}
