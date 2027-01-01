package defpackage;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import io.adjoe.core.net.p;
import io.adjoe.core.net.r;
import io.adjoe.protection.AdjoeProtectionLibrary;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class mg implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Exception b;

    public /* synthetic */ mg(p pVar, Exception exc) {
        this.a = 3;
        this.b = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Exception exc = this.b;
        switch (i2) {
            case 0:
                AdjoeProtectionLibrary.b(exc);
                break;
            case 1:
                FirebaseCrashlytics firebaseCrashlyticsC = ap3.c();
                if (firebaseCrashlyticsC != null) {
                    firebaseCrashlyticsC.recordException(exc);
                }
                break;
            case 2:
                FirebaseCrashlytics firebaseCrashlyticsC2 = ap3.c();
                if (firebaseCrashlyticsC2 != null) {
                    firebaseCrashlyticsC2.recordException(exc);
                }
                break;
            default:
                r.a(exc);
                break;
        }
    }

    public /* synthetic */ mg(Exception exc, int i2) {
        this.a = i2;
        this.b = exc;
    }
}
