package defpackage;

import com.newleaf.app.android.victor.download.c;
import com.reelshort.test.TestDownloadActivity;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fz2 implements oy2 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public fz2(c cVar, zz0 zz0Var, Function2 function2) {
        this.b = zz0Var;
        this.c = function2;
    }

    @Override // defpackage.oy2
    public final void a(final gz2 gz2Var, final long j, final long j2) {
        switch (this.a) {
            case 0:
                gz2Var.getClass();
                Function2 function2 = (Function2) this.c;
                if (function2 != null) {
                    function2.invoke(Long.valueOf(j), Long.valueOf(j2));
                }
                break;
            default:
                gz2Var.getClass();
                final TestDownloadActivity testDownloadActivity = (TestDownloadActivity) this.b;
                testDownloadActivity.runOnUiThread(new Runnable() { // from class: x8a
                    @Override // java.lang.Runnable
                    public final void run() {
                        TestDownloadActivity testDownloadActivity2 = testDownloadActivity;
                        LinkedHashMap linkedHashMap = testDownloadActivity2.H;
                        gz2 gz2Var2 = gz2Var;
                        String str = gz2Var2.a;
                        if (linkedHashMap.containsKey(str)) {
                            testDownloadActivity2.R = gz2Var2;
                            testDownloadActivity2.Q(jl5.i("下载中: ", gz2Var2.c, " (", TestDownloadActivity.O(gz2Var2), ")"));
                            long j3 = j;
                            long j4 = j2;
                            testDownloadActivity2.P(j3, j4);
                            LinkedHashMap linkedHashMap2 = testDownloadActivity2.M;
                            if (j4 <= 0) {
                                return;
                            }
                            if (j3 < 0) {
                                j3 = 0;
                            }
                            int iE = (int) jg8.e((j3 * 100) / j4, 0L, 100L);
                            Integer num = (Integer) linkedHashMap2.get(str);
                            int iIntValue = num != null ? num.intValue() : -1;
                            if (iIntValue < 0 || iE == 100 || iE - iIntValue >= 10) {
                                linkedHashMap2.put(str, Integer.valueOf(iE));
                                testDownloadActivity2.K(k5c.h(iE, "进度 ", TestDownloadActivity.O(gz2Var2), ": ", "%"));
                            }
                        }
                    }
                });
                break;
        }
    }

    @Override // defpackage.oy2
    public final void b(gz2 gz2Var, nl3 nl3Var) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                gz2Var.getClass();
                zy5.a.f("CMSRN-DownloadController", do3.j("startNowSuspend result ", c.e(gz2Var), " result=", c.f(nl3Var)));
                zz0 zz0Var = (zz0) obj;
                if (zz0Var.t() instanceof g67) {
                    zz0Var.resumeWith(Result.m806constructorimpl(nl3Var));
                }
                break;
            default:
                gz2Var.getClass();
                TestDownloadActivity testDownloadActivity = (TestDownloadActivity) obj;
                testDownloadActivity.runOnUiThread(new m91(20, (String) this.c, testDownloadActivity, gz2Var, nl3Var));
                break;
        }
    }

    public fz2(TestDownloadActivity testDownloadActivity, String str) {
        this.b = testDownloadActivity;
        this.c = str;
    }
}
