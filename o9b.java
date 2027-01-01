package defpackage;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.facebook.LoggingBehavior;
import com.facebook.g;
import com.facebook.j0;
import com.facebook.q0;
import com.facebook.t0;
import java.lang.ref.WeakReference;
import java.util.Set;
import java.util.Timer;
import java.util.concurrent.RejectedExecutionException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class o9b {
    public static final String e;
    public final WeakReference b;
    public Timer c;
    public String d = null;
    public final Handler a = new Handler(Looper.getMainLooper());

    static {
        String canonicalName = o9b.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "";
        }
        e = canonicalName;
    }

    public o9b(Activity activity) {
        this.b = new WeakReference(activity);
    }

    public static final String a() {
        if (st1.a.contains(o9b.class)) {
            return null;
        }
        try {
            return e;
        } catch (Throwable th) {
            st1.a(o9b.class, th);
            return null;
        }
    }

    public final void b(q0 q0Var, String str) {
        String str2 = e;
        Set set = st1.a;
        if (set.contains(this) || q0Var == null) {
            return;
        }
        try {
            t0 t0VarC = q0Var.c();
            try {
                JSONObject jSONObject = t0VarC.b;
                if (jSONObject == null) {
                    Log.e(str2, "Error sending UI component tree to Facebook: " + t0VarC.c);
                    return;
                }
                if ("true".equals(jSONObject.optString("success"))) {
                    g gVar = com.facebook.internal.t0.d;
                    g.o(LoggingBehavior.APP_EVENTS, str2, "Successfully send UI component tree to server");
                    this.d = str;
                }
                if (jSONObject.has("is_app_indexing_enabled")) {
                    boolean z = jSONObject.getBoolean("is_app_indexing_enabled");
                    if (set.contains(hc1.class)) {
                        return;
                    }
                    try {
                        hc1.g.set(z);
                    } catch (Throwable th) {
                        st1.a(hc1.class, th);
                    }
                }
            } catch (JSONException e2) {
                Log.e(str2, "Error decoding server response.", e2);
            }
        } catch (Throwable th2) {
            st1.a(this, th2);
        }
    }

    public final void c() {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            try {
                j0.d().execute(new iw9(23, this, new at1(this, 3)));
            } catch (RejectedExecutionException e2) {
                Log.e(e, "Error scheduling indexing job", e2);
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final void d() {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            if (((Activity) this.b.get()) == null) {
                return;
            }
            try {
                Timer timer = this.c;
                if (timer != null) {
                    timer.cancel();
                }
                this.c = null;
            } catch (Exception e2) {
                Log.e(e, "Error unscheduling indexing job", e2);
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }
}
