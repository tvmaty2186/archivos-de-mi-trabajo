package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamite.DynamiteModule$LoadingException;
import com.google.android.gms.internal.common.zzh;
import com.google.android.gms.internal.common.zzi;
import com.google.android.gms.internal.common.zzj;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ub8 {
    public static final GoogleApiAvailabilityLight a = GoogleApiAvailabilityLight.getInstance();
    public static final Object b = new Object();
    public static Method c = null;
    public static boolean d = false;

    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    /* JADX WARN: Code duplicated, block: B:20:0x004a A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0014, B:7:0x001b, B:14:0x0038, B:15:0x003d, B:12:0x002a, B:17:0x003f, B:28:0x0083, B:29:0x0088, B:31:0x008a, B:32:0x0098, B:20:0x004a, B:22:0x004f, B:25:0x0079), top: B:35:0x0014, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0083 A[Catch: all -> 0x0026, TryCatch #0 {, blocks: (B:4:0x0014, B:7:0x001b, B:14:0x0038, B:15:0x003d, B:12:0x002a, B:17:0x003f, B:28:0x0083, B:29:0x0088, B:31:0x008a, B:32:0x0098, B:20:0x004a, B:22:0x004f, B:25:0x0079), top: B:35:0x0014, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x008a A[Catch: all -> 0x0026, TryCatch #0 {, blocks: (B:4:0x0014, B:7:0x001b, B:14:0x0038, B:15:0x003d, B:12:0x002a, B:17:0x003f, B:28:0x0083, B:29:0x0088, B:31:0x008a, B:32:0x0098, B:20:0x004a, B:22:0x004f, B:25:0x0079), top: B:35:0x0014, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void a(Context context) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        boolean z;
        Context remoteContext;
        Context context2;
        Preconditions.checkNotNull(context, "Context must not be null");
        a.verifyGooglePlayServicesIsAvailable(context, 11925000);
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (b) {
            Context context3 = null;
            if (d) {
                z = d;
                remoteContext = GooglePlayServicesUtilLight.getRemoteContext(context);
                if (remoteContext == null) {
                    d = true;
                    if (!z) {
                        zzj.zzb("com.google.android.gms.common.security.ProviderInstallerImpl", "reportRequestStats2", remoteContext.getClassLoader(), zzi.zzb(Context.class, context), zzh.zza(jUptimeMillis), zzh.zza(SystemClock.uptimeMillis()));
                    }
                    context3 = remoteContext;
                }
                if (context3 != null) {
                    b(context3, "com.google.android.gms.common.security.ProviderInstallerImpl");
                    return;
                } else {
                    Log.e("ProviderInstaller", "Failed to get remote context");
                    throw new GooglePlayServicesNotAvailableException(8);
                }
            }
            try {
                context2 = r43.c(context, r43.d, "com.google.android.gms.providerinstaller.dynamite").a;
            } catch (DynamiteModule$LoadingException e) {
                "Failed to load providerinstaller module: ".concat(String.valueOf(e.getMessage()));
                context2 = null;
            }
            if (context2 != null) {
                b(context2, "com.google.android.gms.providerinstaller.ProviderInstallerImpl");
                return;
            }
            z = d;
            remoteContext = GooglePlayServicesUtilLight.getRemoteContext(context);
            if (remoteContext == null) {
                d = true;
                if (!z) {
                    try {
                        zzj.zzb("com.google.android.gms.common.security.ProviderInstallerImpl", "reportRequestStats2", remoteContext.getClassLoader(), zzi.zzb(Context.class, context), zzh.zza(jUptimeMillis), zzh.zza(SystemClock.uptimeMillis()));
                    } catch (Exception e2) {
                        "Failed to report request stats: ".concat(e2.toString());
                    }
                }
                context3 = remoteContext;
            }
            if (context3 != null) {
                b(context3, "com.google.android.gms.common.security.ProviderInstallerImpl");
                return;
            } else {
                Log.e("ProviderInstaller", "Failed to get remote context");
                throw new GooglePlayServicesNotAvailableException(8);
            }
            throw th;
        }
    }

    public static void b(Context context, String str) throws GooglePlayServicesNotAvailableException {
        try {
            if (c == null) {
                c = context.getClassLoader().loadClass(str).getMethod("insertProvider", Context.class);
            }
            c.invoke(null, context);
        } catch (Exception e) {
            Throwable cause = e.getCause();
            if (Log.isLoggable("ProviderInstaller", 6)) {
                Log.e("ProviderInstaller", "Failed to install provider: ".concat(String.valueOf(cause == null ? e.toString() : cause.toString())));
            }
            throw new GooglePlayServicesNotAvailableException(8);
        }
    }
}
