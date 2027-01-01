package defpackage;

import android.os.SystemClock;
import com.newleaf.app.android.victor.deeplink.b;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class z42 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ b b;

    public /* synthetic */ z42(b bVar, int i2) {
        this.a = i2;
        this.b = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        String str3;
        String str4;
        int i2 = this.a;
        b bVar = this.b;
        switch (i2) {
            case 0:
                bVar.o();
                break;
            case 1:
                bVar.o();
                break;
            default:
                boolean z = bVar.A;
                Lazy lazy = bVar.x;
                if (z && SystemClock.elapsedRealtime() - bVar.y > ((Number) lazy.getValue()).intValue()) {
                    bVar.d();
                    break;
                } else if (bVar.A && SystemClock.elapsedRealtime() - bVar.y <= ((Number) lazy.getValue()).intValue()) {
                    c cVar = lt8.a;
                    s42 s42Var = bVar.d;
                    if (s42Var == null || (str = s42Var.f4092i) == null) {
                        str = "";
                    }
                    String strA = s42Var != null ? s42Var.a() : "";
                    s42 s42Var2 = bVar.d;
                    if (s42Var2 == null || (str2 = s42Var2.c) == null) {
                        str2 = "";
                    }
                    if (s42Var2 == null || (str3 = s42Var2.e) == null) {
                        str3 = "";
                    }
                    c.o(cVar, "unexecuted", str, strA, str2, str3, (s42Var2 == null || (str4 = s42Var2.f4091h) == null) ? "" : str4, 0L, 7, bVar.z, 128);
                    bVar.d = null;
                    break;
                }
                break;
        }
    }
}
