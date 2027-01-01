package defpackage;

import com.mbridge.msdk.config.component.common.util.c;
import com.mbridge.msdk.config.component.common.util.d;
import io.adjoe.protection.AdjoeProtectionLibrary;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ng implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public /* synthetic */ ng(String str, String str2, int i2) {
        this.a = i2;
        this.b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        String str = this.c;
        String str2 = this.b;
        switch (i2) {
            case 0:
                AdjoeProtectionLibrary.b(str2, str);
                return;
            case 1:
                File file = new File(str2);
                File file2 = new File(file.getParent());
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                try {
                    Logger logger = qd7.a;
                    y00 y00VarR = sa2.R(file);
                    try {
                        hn8 hn8Var = new hn8(y00VarR);
                        try {
                            hn8Var.writeUtf8(str);
                            hn8Var.close();
                            y00VarR.close();
                            return;
                        } catch (Throwable th) {
                            try {
                                hn8Var.close();
                                break;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        try {
                            y00VarR.close();
                            break;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    return;
                }
            case 2:
                str.getClass();
                HashSet hashSet = acb.e;
                u57.k(str2, str, new float[0]);
                return;
            case 3:
                c.a(str2, str);
                return;
            default:
                d.b(str2, str);
                return;
        }
    }
}
