package defpackage;

import com.facebook.applinks.b;
import com.newleaf.app.android.victor.report.kissreport.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ij3 implements b {
    public final com.newleaf.app.android.victor.deeplink.b a;
    public s42 b;

    public ij3(com.newleaf.app.android.victor.deeplink.b bVar) {
        bVar.getClass();
        this.a = bVar;
    }

    public static void a(ij3 ij3Var, String str, int i2, String str2, int i3) {
        String strK;
        String strM;
        String strI;
        String strL;
        int i4 = (i3 & 2) != 0 ? -1 : i2;
        String str3 = (i3 & 4) != 0 ? "" : str2;
        ij3Var.getClass();
        c cVar = lt8.a;
        s42 s42Var = ij3Var.b;
        if (s42Var == null || (strK = s42Var.k()) == null) {
            strK = "";
        }
        s42 s42Var2 = ij3Var.b;
        String strA = s42Var2 != null ? s42Var2.a() : "";
        s42 s42Var3 = ij3Var.b;
        if (s42Var3 == null || (strM = s42Var3.m()) == null) {
            strM = "";
        }
        s42 s42Var4 = ij3Var.b;
        if (s42Var4 == null || (strI = s42Var4.i()) == null) {
            strI = "";
        }
        s42 s42Var5 = ij3Var.b;
        c.o(cVar, str, strK, strA, strM, strI, (s42Var5 == null || (strL = s42Var5.l()) == null) ? str3 : strL, 0L, i4, com.newleaf.app.android.victor.deeplink.b.I.z, 128);
    }
}
