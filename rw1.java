package defpackage;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamite.DynamiteModule$LoadingException;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.mbridge.msdk.MBridgeConstans;
import java.lang.reflect.Method;
import org.chromium.net.ApiVersion;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class rw1 {
    public static final GoogleApiAvailabilityLight a = GoogleApiAvailabilityLight.getInstance();
    public static final Object b = new Object();
    public static r43 c = null;
    public static String d = MBridgeConstans.ENDCARD_URL_TYPE_PL;

    public static Task a(Context context) {
        r43 r43Var;
        Preconditions.checkNotNull(context, "Context must not be null");
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        synchronized (b) {
            r43Var = c;
        }
        if (r43Var != null) {
            taskCompletionSource.setResult(null);
            return taskCompletionSource.getTask();
        }
        new Thread(new y7a(8, context, taskCompletionSource)).start();
        return taskCompletionSource.getTask();
    }

    public static void b(Context context) {
        r43 r43Var;
        Object obj = b;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    r43Var = c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (r43Var != null) {
            return;
        }
        Preconditions.checkNotNull(context, "Context must not be null");
        try {
            ((ClassLoader) Preconditions.checkNotNull(rw1.class.getClassLoader())).loadClass("org.chromium.net.CronetEngine");
            int apiLevel = ApiVersion.getApiLevel();
            GoogleApiAvailabilityLight googleApiAvailabilityLight = a;
            googleApiAvailabilityLight.verifyGooglePlayServicesIsAvailable(context, 11925000);
            try {
                r43 r43VarC = r43.c(context, r43.b, "com.google.android.gms.cronet_dynamite");
                try {
                    Class<?> clsLoadClass = r43VarC.a.getClassLoader().loadClass("org.chromium.net.impl.ImplVersion");
                    if (clsLoadClass.getClassLoader() == rw1.class.getClassLoader()) {
                        Log.e("rw1", "ImplVersion class is missing from Cronet module.");
                        throw new GooglePlayServicesNotAvailableException(8);
                    }
                    Method method = clsLoadClass.getMethod("getApiLevel", null);
                    Method method2 = clsLoadClass.getMethod("getCronetVersion", null);
                    int iIntValue = ((Integer) Preconditions.checkNotNull((Integer) method.invoke(null, null))).intValue();
                    d = (String) Preconditions.checkNotNull((String) method2.invoke(null, null));
                    if (apiLevel <= iIntValue) {
                        c = r43VarC;
                        return;
                    }
                    Intent errorResolutionIntent = googleApiAvailabilityLight.getErrorResolutionIntent(context, 2, "cr");
                    if (errorResolutionIntent == null) {
                        Log.e("rw1", "Unable to fetch error resolution intent");
                        throw new GooglePlayServicesNotAvailableException(2);
                    }
                    String str = d;
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 174);
                    sb.append("Google Play Services update is required. The API Level of the client is ");
                    sb.append(apiLevel);
                    sb.append(". The API Level of the implementation is ");
                    sb.append(iIntValue);
                    sb.append(". The Cronet implementation version is ");
                    sb.append(str);
                    throw new GooglePlayServicesRepairableException(2, sb.toString(), errorResolutionIntent);
                } catch (Exception e) {
                    Log.e("rw1", "Unable to read Cronet version from the Cronet module ", e);
                    throw ((GooglePlayServicesNotAvailableException) new GooglePlayServicesNotAvailableException(8).initCause(e));
                }
            } catch (DynamiteModule$LoadingException e2) {
                Log.e("rw1", "Unable to load Cronet module", e2);
                throw ((GooglePlayServicesNotAvailableException) new GooglePlayServicesNotAvailableException(8).initCause(e2));
            }
        } catch (ClassNotFoundException e3) {
            Log.e("rw1", "Cronet API is not available. Have you included all required dependencies?");
            throw ((GooglePlayServicesNotAvailableException) new GooglePlayServicesNotAvailableException(10).initCause(e3));
        }
    }
}
