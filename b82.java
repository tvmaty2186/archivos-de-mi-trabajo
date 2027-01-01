package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class b82 {
    public static final int[] a = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14};
    public static final j72 b = new j72(new o52(4));
    public static final j72 c = new j72(new o52(6));

    public static void a(int i2, ArrayList arrayList) {
        switch (i2) {
            case 0:
                arrayList.add(new h3());
                break;
            case 1:
                arrayList.add(new l3());
                break;
            case 2:
                arrayList.add(new bh());
                break;
            case 3:
                arrayList.add(new rj());
                break;
            case 4:
                ci3 ci3VarO = b.o(0);
                if (ci3VarO == null) {
                    arrayList.add(new rp3());
                } else {
                    arrayList.add(ci3VarO);
                }
                break;
            case 5:
                arrayList.add(new ht3());
                break;
            case 6:
                arrayList.add(new u96());
                break;
            case 7:
                arrayList.add(new go6());
                break;
            case 8:
                arrayList.add(new z24());
                arrayList.add(new no6(0));
                break;
            case 9:
                arrayList.add(new zc7());
                break;
            case 10:
                arrayList.add(new bc8());
                break;
            case 11:
                arrayList.add(new cla());
                break;
            case 12:
                gmb gmbVar = new gmb();
                gmbVar.c = 0;
                gmbVar.d = -1L;
                gmbVar.f = -1;
                gmbVar.g = -1L;
                arrayList.add(gmbVar);
                break;
            case 14:
                arrayList.add(new ui5());
                break;
            case 15:
                ci3 ci3VarO2 = c.o(new Object[0]);
                if (ci3VarO2 != null) {
                    arrayList.add(ci3VarO2);
                }
                break;
            case 16:
                arrayList.add(new qa0());
                break;
        }
    }
}
