package com.google.api.client.googleapis.auth.oauth2;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.dm4;
import defpackage.jm4;
import defpackage.k74;
import defpackage.om4;
import defpackage.sm4;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class OAuth2Utils {
    private static final int COMPUTE_PING_CONNECTION_TIMEOUT_MS = 500;
    private static final String DEFAULT_METADATA_SERVER_URL = "http://169.254.169.254";
    private static final int MAX_COMPUTE_PING_TRIES = 3;
    static final Charset UTF_8 = Charset.forName(C.UTF8_NAME);
    private static final Logger LOGGER = Logger.getLogger(OAuth2Utils.class.getName());

    public static <T extends Throwable> T exceptionWithCause(T t, Throwable th) {
        t.initCause(th);
        return t;
    }

    public static String getMetadataServerUrl(SystemEnvironmentProvider systemEnvironmentProvider) {
        String env = systemEnvironmentProvider.getEnv("GCE_METADATA_HOST");
        return env != null ? "http://".concat(env) : DEFAULT_METADATA_SERVER_URL;
    }

    public static boolean headersContainValue(dm4 dm4Var, String str, String str2) {
        Object obj = dm4Var.get(str);
        if (!(obj instanceof Collection)) {
            return false;
        }
        for (Object obj2 : (Collection) obj) {
            if ((obj2 instanceof String) && ((String) obj2).equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean runningOnComputeEngine(sm4 sm4Var, SystemEnvironmentProvider systemEnvironmentProvider) {
        if (Boolean.parseBoolean(systemEnvironmentProvider.getEnv("NO_GCE_CHECK"))) {
            return false;
        }
        k74 k74Var = new k74(getMetadataServerUrl(systemEnvironmentProvider));
        for (int i2 = 1; i2 <= 3; i2++) {
            try {
                sm4Var.getClass();
                jm4 jm4Var = new jm4(sm4Var);
                jm4Var.k = k74Var;
                jm4Var.d("GET");
                jm4Var.l = 500;
                jm4Var.b.l("Metadata-Flavor", "Google");
                om4 om4VarB = jm4Var.b();
                try {
                    return headersContainValue(om4VarB.f3821h.c, "Metadata-Flavor", "Google");
                } finally {
                    ((HttpURLConnection) om4VarB.e.d).disconnect();
                    om4VarB.c();
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException e) {
                LOGGER.log(Level.WARNING, "Failed to detect whether we are running on Google Compute Engine.", (Throwable) e);
            }
        }
        return false;
    }

    public static String getMetadataServerUrl() {
        return getMetadataServerUrl(SystemEnvironmentProvider.INSTANCE);
    }
}
