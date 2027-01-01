package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.applovin.impl.u7;
import com.facebook.FacebookException;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.g;
import com.facebook.appevents.internal.AppEventsLoggerUtility$GraphAPIActivityType;
import com.facebook.appevents.k;
import com.facebook.appevents.ondeviceprocessing.RemoteServiceWrapper$EventType;
import com.facebook.internal.d;
import com.facebook.internal.r0;
import com.facebook.internal.t0;
import com.facebook.j0;
import com.facebook.l;
import com.facebook.q0;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.collections.EmptyList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fe7 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;

    public /* synthetic */ fe7(Context context, String str, int i2) {
        this.a = i2;
        this.b = context;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        String str = this.c;
        Context context = this.b;
        switch (i2) {
            case 0:
                Set set = st1.a;
                if (set.contains(ge7.class)) {
                    return;
                }
                try {
                    SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                    String strConcat = str.concat("pingForOnDevice");
                    if (sharedPreferences.getLong(strConcat, 0L) == 0) {
                        ds8 ds8Var = ds8.b;
                        if (!set.contains(ds8.class)) {
                            try {
                                ds8.b.m(RemoteServiceWrapper$EventType.MOBILE_APP_INSTALL, str, EmptyList.INSTANCE);
                            } catch (Throwable th) {
                                st1.a(ds8.class, th);
                            }
                            break;
                        }
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putLong(strConcat, System.currentTimeMillis());
                        editorEdit.apply();
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    st1.a(ge7.class, th2);
                    return;
                }
            case 1:
                j0 j0Var = j0.a;
                if (st1.a.contains(j0Var)) {
                    return;
                }
                try {
                    d dVarE = g.e(context);
                    SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                    String strConcat2 = str.concat("ping");
                    long j = sharedPreferences2.getLong(strConcat2, 0L);
                    try {
                        JSONObject jSONObjectA = cw.a(AppEventsLoggerUtility$GraphAPIActivityType.MOBILE_INSTALL_EVENT, dVarE, g.d(context), j0.g(context), context);
                        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = k.c;
                        r0.a(new l(4));
                        String string = j0.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("install_referrer", null);
                        if (string != null) {
                            jSONObjectA.put("install_referrer", string);
                        }
                        String str2 = String.format("%s/activities", Arrays.copyOf(new Object[]{str}, 1));
                        j0.s.getClass();
                        String str3 = q0.j;
                        q0 q0VarT = com.facebook.g.t(null, str2, jSONObjectA, null);
                        if (j == 0 && q0VarT.c().c == null) {
                            SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                            editorEdit2.putLong(strConcat2, System.currentTimeMillis());
                            editorEdit2.apply();
                            com.facebook.g gVar = t0.d;
                            com.facebook.g.o(LoggingBehavior.APP_EVENTS, "com.facebook.j0", "MOBILE_APP_INSTALL has been logged");
                            return;
                        }
                        return;
                    } catch (JSONException e) {
                        throw new FacebookException("An error occurred while publishing install.", e);
                    }
                } catch (Exception unused) {
                    return;
                } catch (Throwable th3) {
                    st1.a(j0Var, th3);
                    return;
                }
            default:
                u7.a(context, str);
                return;
        }
    }
}
