package com.moloco.sdk.internal.ortb;

import com.moloco.sdk.internal.ortb.model.d0;
import com.moloco.sdk.internal.ortb.model.k;
import com.moloco.sdk.internal.ortb.model.z;
import defpackage.dd1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class f {
    public static final Regex a = new Regex("\\$\\{AUCTION_PRICE\\}");

    public static final d0 a(d0 d0Var) {
        String strReplace;
        d0Var.getClass();
        List list = d0Var.a;
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List<z> list2 = ((k) it.next()).a;
            ArrayList arrayList2 = new ArrayList(dd1.o(list2, 10));
            for (z zVar : list2) {
                float f = zVar.b;
                String str = zVar.e;
                String str2 = zVar.a;
                Float fValueOf = Float.valueOf(f);
                str2.getClass();
                String string = fValueOf.toString();
                if (string == null) {
                    string = "";
                }
                Regex regex = a;
                String strReplace2 = regex.replace(str2, string);
                String str3 = zVar.c;
                if (str3 != null) {
                    String string2 = Float.valueOf(f).toString();
                    strReplace = regex.replace(str3, string2 != null ? string2 : "");
                } else {
                    strReplace = null;
                }
                arrayList2.add(new z(strReplace2, f, strReplace, zVar.d, str, zVar.f, zVar.g, zVar.f1645h));
            }
            arrayList.add(new k(arrayList2));
        }
        return new d0(arrayList);
    }
}
