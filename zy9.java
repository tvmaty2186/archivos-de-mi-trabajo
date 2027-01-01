package defpackage;

import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.sequences.a;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class zy9 extends yy9 {
    public static String b(String str) {
        return a.i("\n", a.j(new lt5(str, 1), new d0("    ", 17)));
    }

    public static String c(String str) {
        List listB;
        Comparable comparable;
        String strSubstring;
        jt5 jt5Var = new jt5(str);
        if (jt5Var.hasNext()) {
            Object next = jt5Var.next();
            if (jt5Var.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (jt5Var.hasNext()) {
                    arrayList.add(jt5Var.next());
                }
                listB = arrayList;
            } else {
                listB = kotlin.collections.a.b(next);
            }
        } else {
            listB = EmptyList.INSTANCE;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listB) {
            if (!StringsKt.V((String) obj)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(dd1.o(arrayList2, 10));
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            String str2 = (String) obj2;
            int length = str2.length();
            int length2 = 0;
            while (true) {
                if (length2 >= length) {
                    length2 = -1;
                    break;
                }
                if (!CharsKt.b(str2.charAt(length2))) {
                    break;
                }
                length2++;
            }
            if (length2 == -1) {
                length2 = str2.length();
            }
            arrayList3.add(Integer.valueOf(length2));
        }
        Iterator it = arrayList3.iterator();
        if (it.hasNext()) {
            comparable = (Comparable) it.next();
            while (it.hasNext()) {
                Comparable comparable2 = (Comparable) it.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listB.size();
        int size2 = listB.size() - 1;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : listB) {
            int i4 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            String str3 = (String) obj3;
            if ((i2 == 0 || i2 == size2) && StringsKt.V(str3)) {
                strSubstring = null;
            } else {
                str3.getClass();
                if (iIntValue < 0) {
                    gha.i(ij6.k(iIntValue, "Requested character count ", " is less than zero."));
                    return null;
                }
                int length4 = str3.length();
                if (iIntValue <= length4) {
                    length4 = iIntValue;
                }
                strSubstring = str3.substring(length4);
            }
            if (strSubstring != null) {
                arrayList4.add(strSubstring);
            }
            i2 = i4;
        }
        StringBuilder sb = new StringBuilder(length3);
        CollectionsKt.T(arrayList4, sb, "\n", null, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
        return sb.toString();
    }

    public static String d(String str) {
        List listB;
        if (StringsKt.V("|")) {
            zg0.p("marginPrefix must be non-blank string.");
            return null;
        }
        jt5 jt5Var = new jt5(str);
        if (jt5Var.hasNext()) {
            Object next = jt5Var.next();
            if (jt5Var.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (jt5Var.hasNext()) {
                    arrayList.add(jt5Var.next());
                }
                listB = arrayList;
            } else {
                listB = kotlin.collections.a.b(next);
            }
        } else {
            listB = EmptyList.INSTANCE;
        }
        int length = str.length();
        listB.size();
        int size = listB.size() - 1;
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        for (Object obj : listB) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            String str2 = (String) obj;
            if ((i2 == 0 || i2 == size) && StringsKt.V(str2)) {
                str2 = null;
            } else {
                int length2 = str2.length();
                int i4 = 0;
                while (true) {
                    if (i4 >= length2) {
                        i4 = -1;
                        break;
                    }
                    if (!CharsKt.b(str2.charAt(i4))) {
                        break;
                    }
                    i4++;
                }
                String strSubstring = (i4 != -1 && d.x(i4, str2, "|", false)) ? str2.substring("|".length() + i4) : null;
                if (strSubstring != null) {
                    str2 = strSubstring;
                }
            }
            if (str2 != null) {
                arrayList2.add(str2);
            }
            i2 = i3;
        }
        StringBuilder sb = new StringBuilder(length);
        CollectionsKt.T(arrayList2, sb, "\n", null, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
        return sb.toString();
    }
}
