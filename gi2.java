package defpackage;

import com.alibaba.netspeed.network.Diagnosis;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class gi2 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ i55 b;

    public /* synthetic */ gi2(i55 i55Var, int i2) {
        this.a = i2;
        this.b = i55Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2;
        long j;
        i55 i55Var;
        switch (this.a) {
            case 0:
                try {
                    Diagnosis.sleep(200);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int i3 = 0;
                    long j2 = 0;
                    int i4 = 0;
                    long j3 = 0;
                    while (!Diagnosis.intervalDetectionFinished) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        long j4 = 7200000 + jCurrentTimeMillis;
                        i55 i55Var2 = this.b;
                        if (jCurrentTimeMillis2 > j4) {
                            Diagnosis.stopIntervalDetection(i55Var2.f2992i);
                        } else {
                            if (jCurrentTimeMillis2 >= j3) {
                                Diagnosis.startPingOnce(i3, Diagnosis.intervalDetectionConfig.g, i55Var2.a, i3 % 2 == 0 ? 64 : 1024, 1000);
                                j = ((long) i55Var2.b) + jCurrentTimeMillis2;
                                i2 = i3 + 1;
                            } else {
                                i2 = i3;
                                j = j3;
                            }
                            if (jCurrentTimeMillis2 > j2) {
                                int i5 = i4 + 1;
                                Diagnosis.startTcpPingOnce(i4, Diagnosis.intervalDetectionConfig.g, i55Var2.c, i55Var2.d, "", 1000);
                                i4 = i5;
                                j2 = jCurrentTimeMillis2 + ((long) i55Var2.e);
                            }
                            try {
                                Thread.sleep(1000L);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                            i3 = i2;
                            j3 = j;
                        }
                        y02.s(new StringBuilder("startIntervalDetection exception: "), th, Diagnosis.TAG);
                    }
                } catch (Throwable th) {
                    y02.s(new StringBuilder("startIntervalDetection exception: "), th, Diagnosis.TAG);
                    return;
                }
                break;
            default:
                i55 i55Var3 = this.b;
                try {
                    String str = i55Var3.g;
                    String str2 = i55Var3.a;
                    if (str2 == null || str2.equalsIgnoreCase("")) {
                        i55Var = i55Var3;
                    } else {
                        i55Var = i55Var3;
                        Diagnosis.startMtr(new qp6(str, i55Var3.a, 30, 1, 20, 1000, null, i55Var));
                        Diagnosis.sleep(100);
                        Diagnosis.startPing(new dq7(str, i55Var.a, 20, 1000, i55Var));
                    }
                    String str3 = i55Var.c;
                    if (str3 != null && !str3.equalsIgnoreCase("")) {
                        Diagnosis.startTcpPing(new k8a(str, i55Var.c, i55Var.d, 20, 1000, null, i55Var));
                        break;
                    }
                } catch (Throwable th2) {
                    y02.s(new StringBuilder("synthesizedDetection exception: "), th2, Diagnosis.TAG);
                }
                break;
        }
    }
}
