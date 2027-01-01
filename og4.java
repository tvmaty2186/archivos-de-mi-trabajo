package defpackage;

import android.os.Handler;
import com.newleaf.app.android.victor.hall.discover.c;
import java.io.File;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class og4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;
    public final /* synthetic */ String c;

    public /* synthetic */ og4(String str, c cVar) {
        this.a = 0;
        this.c = str;
        this.b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        final String str = this.c;
        final c cVar = this.b;
        switch (i2) {
            case 0:
                Lazy lazy = qg4.a;
                try {
                    r94 r94Var = new r94(str);
                    Lazy lazy2 = qg4.b;
                    jv2 jv2Var = (jv2) lazy2.getValue();
                    final File fileA = jv2Var != null ? jv2Var.a(r94Var) : null;
                    final int i3 = 1;
                    if (fileA != null && fileA.exists()) {
                        final int i4 = 0;
                        ((Handler) qg4.a.getValue()).post(new Runnable() { // from class: pg4
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i5 = i4;
                                File file = fileA;
                                String str2 = str;
                                c cVar2 = cVar;
                                switch (i5) {
                                    case 0:
                                        if (cVar2 != null) {
                                            cVar2.b(file, str2);
                                        }
                                        break;
                                    default:
                                        if (cVar2 != null) {
                                            cVar2.b(file, str2);
                                        }
                                        break;
                                }
                            }
                        });
                    } else {
                        jv2 jv2Var2 = (jv2) lazy2.getValue();
                        if (jv2Var2 != null) {
                            jv2Var2.c(r94Var, new qf(str, 8));
                        }
                        jv2 jv2Var3 = (jv2) lazy2.getValue();
                        final File fileA2 = jv2Var3 != null ? jv2Var3.a(r94Var) : null;
                        if (fileA2 != null && fileA2.exists()) {
                            ((Handler) qg4.a.getValue()).post(new Runnable() { // from class: pg4
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i5 = i3;
                                    File file = fileA2;
                                    String str2 = str;
                                    c cVar2 = cVar;
                                    switch (i5) {
                                        case 0:
                                            if (cVar2 != null) {
                                                cVar2.b(file, str2);
                                            }
                                            break;
                                        default:
                                            if (cVar2 != null) {
                                                cVar2.b(file, str2);
                                            }
                                            break;
                                    }
                                }
                            });
                        } else {
                            ((Handler) qg4.a.getValue()).post(new og4(cVar, str, i3));
                        }
                    }
                } catch (Exception unused) {
                    ((Handler) qg4.a.getValue()).post(new og4(cVar, str, 2));
                    return;
                }
                break;
            case 1:
                if (cVar != null) {
                    cVar.a(str);
                }
                break;
            default:
                if (cVar != null) {
                    cVar.a(str);
                }
                break;
        }
    }

    public /* synthetic */ og4(c cVar, String str, int i2) {
        this.a = i2;
        this.b = cVar;
        this.c = str;
    }
}
