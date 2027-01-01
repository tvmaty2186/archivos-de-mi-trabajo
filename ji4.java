package defpackage;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ji4 extends a implements ps1 {
    @Override // defpackage.ps1
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        FirebaseCrashlytics firebaseCrashlyticsC = ap3.c();
        if (firebaseCrashlyticsC != null) {
            firebaseCrashlyticsC.recordException(th);
        }
        rv.B("exception- " + coroutineContext.get(ss1.b) + " " + th);
    }
}
