package defpackage;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class gv2 {
    public long a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f2892h;

    /* JADX WARN: Illegal instructions before constructor call */
    public gv2(String str, hx0 hx0Var) {
        List list;
        String str2 = hx0Var.b;
        long j = hx0Var.c;
        long j2 = hx0Var.d;
        long j3 = hx0Var.e;
        long j4 = hx0Var.f;
        List list2 = hx0Var.f2967h;
        if (list2 != null) {
            list = list2;
        } else {
            Map map = hx0Var.g;
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new th4((String) entry.getKey(), (String) entry.getValue()));
            }
            list = arrayList;
        }
        this(str, str2, j, j2, j3, j4, list);
        this.a = hx0Var.a.length;
    }

    public static gv2 a(tv0 tv0Var) throws IOException {
        if (hv2.f(tv0Var) != 538247942) {
            throw new IOException();
        }
        String strH = hv2.h(tv0Var);
        String strH2 = hv2.h(tv0Var);
        long jG = hv2.g(tv0Var);
        long jG2 = hv2.g(tv0Var);
        long jG3 = hv2.g(tv0Var);
        long jG4 = hv2.g(tv0Var);
        int iF = hv2.f(tv0Var);
        if (iF < 0) {
            ho3.h(dv9.h("readHeaderList size=", iF));
            return null;
        }
        List arrayList = iF == 0 ? Collections.EMPTY_LIST : new ArrayList();
        for (int i2 = 0; i2 < iF; i2++) {
            arrayList.add(new th4(hv2.h(tv0Var).intern(), hv2.h(tv0Var).intern()));
        }
        return new gv2(strH, strH2, jG, jG2, jG3, jG4, arrayList);
    }

    public final hx0 b(byte[] bArr) {
        hx0 hx0Var = new hx0();
        hx0Var.a = bArr;
        hx0Var.b = this.c;
        hx0Var.c = this.d;
        hx0Var.d = this.e;
        hx0Var.e = this.f;
        hx0Var.f = this.g;
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        List<th4> list = this.f2892h;
        for (th4 th4Var : list) {
            treeMap.put(th4Var.a, th4Var.b);
        }
        hx0Var.g = treeMap;
        hx0Var.f2967h = Collections.unmodifiableList(list);
        return hx0Var;
    }

    public final boolean c(BufferedOutputStream bufferedOutputStream) {
        try {
            hv2.j(bufferedOutputStream, 538247942);
            hv2.l(bufferedOutputStream, this.b);
            String str = this.c;
            if (str == null) {
                str = "";
            }
            hv2.l(bufferedOutputStream, str);
            hv2.k(bufferedOutputStream, this.d);
            hv2.k(bufferedOutputStream, this.e);
            hv2.k(bufferedOutputStream, this.f);
            hv2.k(bufferedOutputStream, this.g);
            List<th4> list = this.f2892h;
            if (list != null) {
                hv2.j(bufferedOutputStream, list.size());
                for (th4 th4Var : list) {
                    hv2.l(bufferedOutputStream, th4Var.a);
                    hv2.l(bufferedOutputStream, th4Var.b);
                }
            } else {
                hv2.j(bufferedOutputStream, 0);
            }
            bufferedOutputStream.flush();
            return true;
        } catch (IOException e) {
            vib.a("%s", e.toString());
            return false;
        }
    }

    public gv2(String str, String str2, long j, long j2, long j3, long j4, List list) {
        this.b = str;
        this.c = "".equals(str2) ? null : str2;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = j4;
        this.f2892h = list;
    }
}
