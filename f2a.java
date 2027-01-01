package defpackage;

import android.app.Activity;
import com.facebook.appevents.ml.ModelManager$Task;
import com.facebook.internal.a0;
import com.facebook.internal.c0;
import com.facebook.j0;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class f2a {
    public static final f2a a = new f2a();
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static final LinkedHashSet c = new LinkedHashSet();
    public static final LinkedHashSet d = new LinkedHashSet();

    public static final synchronized void a() {
        if (st1.a.contains(f2a.class)) {
            return;
        }
        try {
            j0.d().execute(new i98(4));
        } catch (Throwable th) {
            st1.a(f2a.class, th);
        }
    }

    public static final void d(Activity activity) {
        if (st1.a.contains(f2a.class)) {
            return;
        }
        try {
            if (!b.get() || !mk3.p() || (c.isEmpty() && d.isEmpty())) {
                HashMap map = ybb.d;
                r32.H(activity);
                return;
            }
            HashMap map2 = ybb.d;
            r32.G(activity);
        } catch (Exception unused) {
        } catch (Throwable th) {
            st1.a(f2a.class, th);
        }
    }

    public final void b() {
        String str;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            a0 a0VarK = c0.k(j0.b(), false);
            if (a0VarK != null && (str = a0VarK.n) != null) {
                c(str);
                if (c.isEmpty() && d.isEmpty()) {
                    return;
                }
                File fileD = wl6.d(ModelManager$Task.MTML_APP_EVENT_PREDICTION);
                if (fileD == null) {
                    return;
                }
                mk3.o(fileD);
                WeakReference weakReference = j8.l;
                Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
                if (activity != null) {
                    d(activity);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final void c(String str) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("production_events")) {
                JSONArray jSONArray = jSONObject.getJSONArray("production_events");
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    LinkedHashSet linkedHashSet = c;
                    String string = jSONArray.getString(i2);
                    string.getClass();
                    linkedHashSet.add(string);
                }
            }
            if (jSONObject.has("eligible_for_prediction_events")) {
                JSONArray jSONArray2 = jSONObject.getJSONArray("eligible_for_prediction_events");
                int length2 = jSONArray2.length();
                for (int i3 = 0; i3 < length2; i3++) {
                    LinkedHashSet linkedHashSet2 = d;
                    String string2 = jSONArray2.getString(i3);
                    string2.getClass();
                    linkedHashSet2.add(string2);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }
}
