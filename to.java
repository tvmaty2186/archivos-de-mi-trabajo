package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class to {
    public static final /* synthetic */ int a = 0;

    static {
        EmptyList emptyList = (6 & 2) != 0 ? EmptyList.INSTANCE : null;
        EmptyList emptyList2 = (6 & 4) != 0 ? EmptyList.INSTANCE : null;
        emptyList.getClass();
        emptyList2.getClass();
        EmptyList.INSTANCE.getClass();
        int size = emptyList2.size();
        int i2 = 0;
        int i3 = -1;
        while (i2 < size) {
            ro roVar = (ro) emptyList2.get(i2);
            int i4 = roVar.b;
            int i5 = roVar.c;
            if (i4 < i3) {
                zg0.p("ParagraphStyle should not overlap");
                return;
            } else if (i5 > 0) {
                gha.i(js1.h(roVar.b, i5, ", ", ") is out of boundary", new StringBuilder("ParagraphStyle range [")));
                return;
            } else {
                i2++;
                i3 = i5;
            }
        }
    }

    public static final ArrayList a(int i2, int i3, List list) {
        if (i2 > i3) {
            qh1.e("start (", i2, i3, ") should be less than or equal to end (");
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            Object obj = list.get(i4);
            ro roVar = (ro) obj;
            if (b(i2, i3, roVar.b, roVar.c)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            ro roVar2 = (ro) arrayList.get(i5);
            arrayList2.add(new ro(roVar2.d, Math.max(i2, roVar2.b) - i2, Math.min(i3, roVar2.c) - i2, roVar2.a));
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0025 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0027  */
    /* JADX WARN: Code duplicated, block: B:21:0x0029  */
    /* JADX WARN: Code duplicated, block: B:23:0x002c  */
    /* JADX WARN: Code duplicated, block: B:24:0x002e  */
    public static final boolean b(int i2, int i3, int i4, int i5) {
        boolean z;
        boolean z2;
        if (Math.max(i2, i4) >= Math.min(i3, i5)) {
            if (i2 > i4 || i5 > i3) {
                if (i4 <= i2 && i3 <= i5) {
                    if (i5 == i3) {
                        if (i2 == i3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i4 == i5) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z == z2) {
                        }
                    }
                }
                return false;
            }
            if (i3 == i5) {
                if ((i4 == i5) != (i2 == i3)) {
                    if (i4 <= i2) {
                        if (i5 == i3) {
                            if (i2 == i3) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (i4 == i5) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z == z2) {
                            }
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
}
