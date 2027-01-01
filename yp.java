package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Collection;
import java.util.List;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class yp {
    public static final List a = cd1.i(new xp("crash", 5, 2162688, a.b("crash_evidence")), new xp("anr", 6, 2162688, a.b("anr_evidence")), new xp("stacks", 10, 614400, cd1.i("main_stack", "culprit_stack", "samples", "sample_counts", "all_threads", "merged_stacks")), new xp("main_looper", 30, PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH, a.b("main_looper")), new xp("system_trace", 40, PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED, a.b("system/exit.trace")), new xp("profiling", 60, 2097152, a.b("system/anr-profile.trace")), new xp("logs", 70, 3145728, a.b("logs")));

    public static JSONObject a(String str) throws JSONException {
        boolean z = false;
        Object obj = null;
        for (Object obj2 : a) {
            if (Intrinsics.b(((xp) obj2).a, str)) {
                if (z) {
                    zg0.p("Collection contains more than one matching element.");
                    return null;
                }
                z = true;
                obj = obj2;
            }
        }
        if (!z) {
            qh1.d("Collection contains no element matching the predicate.");
            return null;
        }
        xp xpVar = (xp) obj;
        JSONObject jSONObjectPut = new JSONObject().put("name", xpVar.a).put(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, xpVar.b).put("limit_bytes", xpVar.c).put("fields", new JSONArray((Collection) xpVar.d));
        jSONObjectPut.getClass();
        return jSONObjectPut;
    }
}
