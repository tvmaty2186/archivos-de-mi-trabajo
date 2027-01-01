package defpackage;

import android.os.Bundle;
import android.os.OutcomeReceiver;
import android.util.Log;
import com.facebook.appevents.gps.ara.a;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class wa4 implements OutcomeReceiver {
    public final /* synthetic */ int a;

    public final void onError(Throwable th) {
        xa4 xa4Var;
        String str;
        xa4 xa4Var2;
        switch (this.a) {
            case 0:
                Exception exc = (Exception) th;
                exc.getClass();
                Set set = st1.a;
                set.contains(a.class);
                if (!set.contains(a.class)) {
                    try {
                        xa4Var = a.d;
                    } catch (Throwable th2) {
                        st1.a(a.class, th2);
                        xa4Var = null;
                    }
                    break;
                } else {
                    xa4Var = null;
                }
                if (xa4Var == null) {
                    Intrinsics.h("gpsDebugLogger");
                    throw null;
                }
                Bundle bundle = new Bundle();
                bundle.putString("gps_ara_failed_reason", exc.toString());
                Unit unit = Unit.a;
                xa4Var.a(bundle, "gps_ara_failed");
                return;
            default:
                Exception exc2 = (Exception) th;
                exc2.getClass();
                if (!st1.a.contains(qi7.class)) {
                    try {
                        str = qi7.b;
                    } catch (Throwable th3) {
                        st1.a(qi7.class, th3);
                        str = null;
                    }
                    break;
                } else {
                    str = null;
                }
                Log.e(str, exc2.toString());
                if (!st1.a.contains(qi7.class)) {
                    try {
                        xa4Var2 = qi7.f;
                    } catch (Throwable th4) {
                        st1.a(qi7.class, th4);
                        xa4Var2 = null;
                    }
                    break;
                } else {
                    xa4Var2 = null;
                }
                if (xa4Var2 == null) {
                    Intrinsics.h("gpsDebugLogger");
                    throw null;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("gps_pa_failed_reason", exc2.toString());
                Unit unit2 = Unit.a;
                xa4Var2.a(bundle2, "gps_pa_failed");
                return;
        }
    }

    public final void onResult(Object obj) {
        xa4 xa4Var;
        String str;
        xa4 xa4Var2;
        int i2 = this.a;
        obj.getClass();
        switch (i2) {
            case 0:
                Set set = st1.a;
                set.contains(a.class);
                if (set.contains(a.class)) {
                    xa4Var = null;
                } else {
                    try {
                        xa4Var = a.d;
                    } catch (Throwable th) {
                        st1.a(a.class, th);
                        xa4Var = null;
                    }
                }
                if (xa4Var != null) {
                    xa4Var.a(null, "gps_ara_succeed");
                    return;
                } else {
                    Intrinsics.h("gpsDebugLogger");
                    throw null;
                }
            default:
                if (st1.a.contains(qi7.class)) {
                    str = null;
                } else {
                    try {
                        str = qi7.b;
                    } catch (Throwable th2) {
                        st1.a(qi7.class, th2);
                        str = null;
                    }
                }
                Log.i(str, "Successfully joined custom audience");
                if (st1.a.contains(qi7.class)) {
                    xa4Var2 = null;
                } else {
                    try {
                        xa4Var2 = qi7.f;
                    } catch (Throwable th3) {
                        st1.a(qi7.class, th3);
                        xa4Var2 = null;
                    }
                }
                if (xa4Var2 != null) {
                    xa4Var2.a(null, "gps_pa_succeed");
                    return;
                } else {
                    Intrinsics.h("gpsDebugLogger");
                    throw null;
                }
        }
    }
}
