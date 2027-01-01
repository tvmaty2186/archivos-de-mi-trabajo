package androidx.compose.ui.text;

import defpackage.ana;
import defpackage.gha;
import defpackage.jg8;
import defpackage.js1;
import defpackage.rk7;
import defpackage.ro;
import defpackage.sk7;
import defpackage.so;
import defpackage.to;
import defpackage.tu3;
import defpackage.xaa;
import defpackage.xe2;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public final so a;
    public final List b;
    public final Lazy c;
    public final Lazy d;
    public final ArrayList e;

    public a(so soVar, xaa xaaVar, List list, xe2 xe2Var, tu3 tu3Var) {
        List list2;
        String str;
        int i2;
        List list3;
        int i3;
        xaa xaaVar2 = xaaVar;
        soVar.getClass();
        list.getClass();
        xe2Var.getClass();
        tu3Var.getClass();
        this.a = soVar;
        this.b = list;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = kotlin.a.a(lazyThreadSafetyMode, new Function0<Float>() { // from class: androidx.compose.ui.text.MultiParagraphIntrinsics$minIntrinsicWidth$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Float invoke() {
                Object obj;
                ArrayList arrayList = this.this$0.e;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    Object obj2 = arrayList.get(0);
                    float fB = ((rk7) obj2).a.b();
                    int i4 = 1;
                    int size = arrayList.size() - 1;
                    if (1 <= size) {
                        while (true) {
                            Object obj3 = arrayList.get(i4);
                            float fB2 = ((rk7) obj3).a.b();
                            if (Float.compare(fB, fB2) < 0) {
                                obj2 = obj3;
                                fB = fB2;
                            }
                            if (i4 == size) {
                                break;
                            }
                            i4++;
                        }
                    }
                    obj = obj2;
                }
                rk7 rk7Var = (rk7) obj;
                return Float.valueOf(rk7Var != null ? rk7Var.a.b() : 0.0f);
            }
        });
        this.d = kotlin.a.a(lazyThreadSafetyMode, new Function0<Float>() { // from class: androidx.compose.ui.text.MultiParagraphIntrinsics$maxIntrinsicWidth$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Float invoke() {
                Object obj;
                ArrayList arrayList = this.this$0.e;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    Object obj2 = arrayList.get(0);
                    float fA = ((rk7) obj2).a.a();
                    int i4 = 1;
                    int size = arrayList.size() - 1;
                    if (1 <= size) {
                        while (true) {
                            Object obj3 = arrayList.get(i4);
                            float fA2 = ((rk7) obj3).a.a();
                            if (Float.compare(fA, fA2) < 0) {
                                obj2 = obj3;
                                fA = fA2;
                            }
                            if (i4 == size) {
                                break;
                            }
                            i4++;
                        }
                    }
                    obj = obj2;
                }
                rk7 rk7Var = (rk7) obj;
                return Float.valueOf(rk7Var != null ? rk7Var.a.a() : 0.0f);
            }
        });
        sk7 sk7Var = xaaVar2.b;
        int i4 = to.a;
        List list4 = soVar.b;
        sk7Var.getClass();
        String str2 = soVar.a;
        int length = str2.length();
        List list5 = soVar.c;
        ArrayList arrayList = new ArrayList();
        int size = list5.size();
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i6 < size) {
            ro roVar = (ro) list5.get(i6);
            sk7 sk7Var2 = (sk7) roVar.a;
            int i8 = roVar.b;
            int i9 = roVar.c;
            if (i8 != i7) {
                arrayList.add(new ro(sk7Var, i7, i8));
            }
            arrayList.add(new ro(sk7Var.a(sk7Var2), i8, i9));
            i6++;
            i7 = i9;
        }
        if (i7 != length) {
            arrayList.add(new ro(sk7Var, i7, length));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new ro(sk7Var, 0, 0));
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        int i10 = 0;
        while (i10 < size2) {
            ro roVar2 = (ro) arrayList.get(i10);
            int i11 = roVar2.b;
            int i12 = roVar2.c;
            String strSubstring = i11 != i12 ? str2.substring(i11, i12) : "";
            if (i11 == i12) {
                list2 = list4;
                str = str2;
                i2 = size2;
                list3 = EmptyList.INSTANCE;
            } else if (i11 != 0 || i12 < str2.length()) {
                ArrayList arrayList3 = new ArrayList(list4.size());
                int size3 = list4.size();
                while (i5 < size3) {
                    String str3 = str2;
                    Object obj = list4.get(i5);
                    List list6 = list4;
                    ro roVar3 = (ro) obj;
                    int i13 = size2;
                    if (to.b(i11, i12, roVar3.b, roVar3.c)) {
                        arrayList3.add(obj);
                    }
                    i5++;
                    str2 = str3;
                    list4 = list6;
                    size2 = i13;
                }
                list2 = list4;
                str = str2;
                i2 = size2;
                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                int i14 = 0;
                for (int size4 = arrayList3.size(); i14 < size4; size4 = size4) {
                    ro roVar4 = (ro) arrayList3.get(i14);
                    arrayList4.add(new ro(roVar4.a, jg8.d(roVar4.b, i11, i12) - i11, jg8.d(roVar4.c, i11, i12) - i11));
                    i14++;
                }
                list3 = arrayList4;
            } else {
                list3 = list4;
                list2 = list3;
                str = str2;
                i2 = size2;
            }
            EmptyList emptyList = EmptyList.INSTANCE;
            list3.getClass();
            emptyList.getClass();
            int size5 = emptyList.size();
            int i15 = -1;
            int i16 = 0;
            while (i16 < size5) {
                ro roVar5 = (ro) emptyList.get(i16);
                int i17 = roVar5.b;
                EmptyList emptyList2 = emptyList;
                int i18 = roVar5.c;
                if (i17 < i15) {
                    zg0.p("ParagraphStyle should not overlap");
                    throw null;
                }
                if (i18 > strSubstring.length()) {
                    gha.i(js1.h(roVar5.b, i18, ", ", ") is out of boundary", new StringBuilder("ParagraphStyle range [")));
                    throw null;
                }
                i16++;
                i15 = i18;
                emptyList = emptyList2;
            }
            sk7 sk7Var3 = (sk7) roVar2.a;
            xaa xaaVar3 = new xaa(xaaVar2.a, sk7Var.a(sk7Var3.b == null ? new sk7(sk7Var3.a, sk7Var.b, sk7Var3.c, sk7Var3.d, null) : sk7Var3));
            List list7 = this.b;
            ArrayList arrayList5 = new ArrayList(list7.size());
            int size6 = list7.size();
            int i19 = 0;
            while (i19 < size6) {
                Object obj2 = list7.get(i19);
                ro roVar6 = (ro) obj2;
                sk7 sk7Var4 = sk7Var;
                if (to.b(i11, i12, roVar6.b, roVar6.c)) {
                    arrayList5.add(obj2);
                }
                i19++;
                sk7Var = sk7Var4;
            }
            sk7 sk7Var5 = sk7Var;
            ArrayList arrayList6 = new ArrayList(arrayList5.size());
            int i20 = 0;
            for (int size7 = arrayList5.size(); i20 < size7; size7 = size7) {
                ro roVar7 = (ro) arrayList5.get(i20);
                int i21 = roVar7.b;
                if (i11 > i21 || (i3 = roVar7.c) > i12) {
                    zg0.p("placeholder can not overlap with paragraph.");
                    throw null;
                }
                arrayList6.add(new ro(roVar7.a, i21 - i11, i3 - i11));
                i20++;
            }
            arrayList2.add(new rk7(new androidx.compose.ui.text.platform.b(strSubstring, xaaVar3, list3, arrayList6, tu3Var, xe2Var), i11, i12));
            i10++;
            xaaVar2 = xaaVar;
            str2 = str;
            list4 = list2;
            size2 = i2;
            sk7Var = sk7Var5;
            i5 = 0;
        }
        this.e = arrayList2;
    }

    public final boolean a() {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ArrayList arrayList2 = ((rk7) arrayList.get(i2)).a.g;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ana anaVar = (ana) arrayList2.get(i3);
                if (anaVar.a.getValue() != anaVar.b) {
                    return true;
                }
            }
        }
        return false;
    }
}
