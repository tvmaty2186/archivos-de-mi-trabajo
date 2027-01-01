package defpackage;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import com.facebook.internal.SmartLoginOption;
import com.facebook.internal.a0;
import com.facebook.internal.c0;
import com.facebook.j0;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class bi2 {
    public static final bi2 a = new bi2();
    public static final HashMap b = new HashMap();

    public static final void a(String str) {
        Set set = st1.a;
        if (set.contains(bi2.class)) {
            return;
        }
        try {
            bi2 bi2Var = a;
            HashMap map = b;
            if (set.contains(bi2Var)) {
                return;
            }
            try {
                NsdManager.RegistrationListener registrationListener = (NsdManager.RegistrationListener) map.get(str);
                if (registrationListener != null) {
                    Object systemService = j0.a().getSystemService("servicediscovery");
                    systemService.getClass();
                    try {
                        ((NsdManager) systemService).unregisterService(registrationListener);
                    } catch (IllegalArgumentException unused) {
                        j0 j0Var = j0.a;
                    }
                    map.remove(str);
                    return;
                }
                return;
            } catch (Throwable th) {
                st1.a(bi2Var, th);
                return;
            }
            st1.a(bi2.class, th);
        } catch (Throwable th2) {
            st1.a(bi2.class, th2);
        }
    }

    public static final boolean b() {
        if (st1.a.contains(bi2.class)) {
            return false;
        }
        try {
            a0 a0VarB = c0.b(j0.b());
            return a0VarB != null && a0VarB.e.contains(SmartLoginOption.Enabled);
        } catch (Throwable th) {
            st1.a(bi2.class, th);
            return false;
        }
    }

    public final boolean c(String str) {
        if (st1.a.contains(this)) {
            return false;
        }
        try {
            HashMap map = b;
            if (map.containsKey(str)) {
                return true;
            }
            j0 j0Var = j0.a;
            String strReplace = "18.0.3".replace('.', '|');
            strReplace.getClass();
            String str2 = "fbsdk_" + "android-".concat(strReplace) + '_' + str;
            NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
            nsdServiceInfo.setServiceType("_fb._tcp.");
            nsdServiceInfo.setServiceName(str2);
            nsdServiceInfo.setPort(80);
            Object systemService = j0.a().getSystemService("servicediscovery");
            systemService.getClass();
            ai2 ai2Var = new ai2(str2, str);
            map.put(str, ai2Var);
            ((NsdManager) systemService).registerService(nsdServiceInfo, 1, ai2Var);
            return true;
        } catch (Throwable th) {
            st1.a(this, th);
            return false;
        }
    }
}
