package com.vungle.ads.internal.platform;

import android.content.Context;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.ProxyInfo;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import com.tapjoy.TJDeviceNetworkKt;
import com.unity3d.services.core.di.ServiceProvider;
import defpackage.oz;
import defpackage.px8;
import defpackage.tb9;
import defpackage.y02;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.cert.CertificateException;
import java.util.Iterator;
import java.util.Locale;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class e {
    public static boolean a() {
        String lowerCase;
        String lowerCase2;
        String lowerCase3;
        String lowerCase4;
        String lowerCase5;
        String str = Build.FINGERPRINT;
        String lowerCase6 = "";
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = "";
        }
        String str2 = Build.MODEL;
        if (str2 != null) {
            lowerCase2 = str2.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
        } else {
            lowerCase2 = "";
        }
        String str3 = Build.PRODUCT;
        if (str3 != null) {
            lowerCase3 = str3.toLowerCase(Locale.ROOT);
            lowerCase3.getClass();
        } else {
            lowerCase3 = "";
        }
        String str4 = Build.BRAND;
        if (str4 != null) {
            lowerCase4 = str4.toLowerCase(Locale.ROOT);
            lowerCase4.getClass();
        } else {
            lowerCase4 = "";
        }
        String str5 = Build.MANUFACTURER;
        if (str5 != null) {
            lowerCase5 = str5.toLowerCase(Locale.ROOT);
            lowerCase5.getClass();
        } else {
            lowerCase5 = "";
        }
        String str6 = Build.BOARD;
        if (str6 != null) {
            lowerCase6 = str6.toLowerCase(Locale.ROOT);
            lowerCase6.getClass();
        }
        String[] strArr = Build.SUPPORTED_ABIS;
        strArr.getClass();
        String lowerCase7 = oz.F(strArr, null, null, 63).toLowerCase(Locale.ROOT);
        lowerCase7.getClass();
        return StringsKt.M(lowerCase, "generic", false) || StringsKt.M(lowerCase, "emulator", false) || StringsKt.M(lowerCase2, "google_sdk", false) || StringsKt.M(lowerCase2, "emulator", false) || StringsKt.M(lowerCase3, ServiceProvider.NAMED_SDK, false) || StringsKt.M(lowerCase3, "vbox", false) || StringsKt.M(lowerCase4, "generic", false) || StringsKt.M(lowerCase5, "genymotion", false) || StringsKt.M(lowerCase6, "nox", false) || StringsKt.M(lowerCase7, "x86", false);
    }

    public static String b(Context context) {
        Object objH;
        context.getClass();
        if (Build.VERSION.SDK_INT < 28) {
            return "n/a";
        }
        try {
            px8 px8Var = Result.Companion;
            String string = Settings.Global.getString(context.getContentResolver(), "private_dns_mode");
            if (string == null) {
                string = "opportunistic";
            }
            if (string.equals("hostname")) {
                String string2 = Settings.Global.getString(context.getContentResolver(), "private_dns_specifier");
                if (string2 == null) {
                    string2 = "";
                }
                string = "hostname(" + string2 + ')';
            }
            objH = Result.m806constructorimpl(string);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = "unknown";
        }
        return (String) objH;
    }

    public static int c(Context context) {
        context.getClass();
        Object systemService = context.getSystemService("sensor");
        systemService.getClass();
        return ((SensorManager) systemService).getSensorList(-1).size();
    }

    public static boolean d(Context context) {
        context.getClass();
        return Settings.canDrawOverlays(context);
    }

    public static boolean e(Context context) {
        Object objH;
        boolean zA;
        context.getClass();
        try {
            px8 px8Var = Result.Companion;
            Object systemService = context.getSystemService("connectivity");
            systemService.getClass();
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                zA = false;
            } else {
                LinkProperties linkProperties = connectivityManager.getLinkProperties(activeNetwork);
                zA = a(linkProperties != null ? linkProperties.getHttpProxy() : null);
            }
            objH = Result.m806constructorimpl(Boolean.valueOf(zA));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m812isFailureimpl(objH)) {
            objH = bool;
        }
        return ((Boolean) objH).booleanValue();
    }

    public static boolean f(Context context) {
        Object objH;
        context.getClass();
        try {
            px8 px8Var = Result.Companion;
            Object systemService = context.getSystemService("connectivity");
            systemService.getClass();
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network[] allNetworks = connectivityManager.getAllNetworks();
            allNetworks.getClass();
            boolean z = false;
            for (Network network : allNetworks) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                if (networkCapabilities != null && networkCapabilities.hasTransport(4)) {
                    z = true;
                    break;
                }
            }
            objH = Result.m806constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m812isFailureimpl(objH)) {
            objH = bool;
        }
        return ((Boolean) objH).booleanValue();
    }

    public static boolean a(ProxyInfo proxyInfo) {
        if (proxyInfo == null) {
            return false;
        }
        String host = proxyInfo.getHost();
        return (host != null && host.length() > 0 && proxyInfo.getPort() > 0) || (proxyInfo.getPacFileUrl() != null && !Intrinsics.b(proxyInfo.getPacFileUrl(), Uri.EMPTY));
    }

    public static String a(Context context) {
        Object objH;
        String string;
        context.getClass();
        try {
            px8 px8Var = Result.Companion;
            Object systemService = context.getSystemService("connectivity");
            systemService.getClass();
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                string = "none";
            } else {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities == null) {
                    string = "unknown";
                } else {
                    StringBuilder sb = new StringBuilder();
                    if (networkCapabilities.hasTransport(1)) {
                        sb.append(TJDeviceNetworkKt.TJC_CONNECTION_TYPE_WIFI);
                    } else if (networkCapabilities.hasTransport(0)) {
                        sb.append("cellular");
                    } else if (networkCapabilities.hasTransport(3)) {
                        sb.append("ethernet");
                    } else {
                        sb.append("other");
                    }
                    if (networkCapabilities.hasTransport(4)) {
                        sb.append("+vpn");
                    }
                    if (connectivityManager.isActiveNetworkMetered()) {
                        sb.append("+metered");
                    }
                    string = sb.toString();
                }
            }
            objH = Result.m806constructorimpl(string);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        return (String) (Result.m812isFailureimpl(objH) ? "unknown" : objH);
    }

    public static String a(Throwable th) {
        boolean z;
        if (th == null) {
            return "none";
        }
        Iterator it = tb9.d(th, d.a).iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (((Throwable) it.next()) instanceof CertificateException) {
                z = true;
                break;
            }
        }
        boolean z2 = th instanceof SSLHandshakeException;
        if (z2 && z) {
            return "SSL_CERT_ERROR";
        }
        if (z2) {
            return "SSL_HANDSHAKE";
        }
        if (th instanceof SSLPeerUnverifiedException) {
            return "SSL_PEER_UNVERIFIED";
        }
        if (th instanceof SSLException) {
            return "SSL_ERROR";
        }
        if (th instanceof UnknownHostException) {
            return "DNS_FAILURE";
        }
        if (th instanceof ConnectException) {
            return "CONNECT_FAILURE";
        }
        if (th instanceof SocketTimeoutException) {
            return "TIMEOUT";
        }
        if (th instanceof SocketException) {
            SocketException socketException = (SocketException) th;
            String message = socketException.getMessage();
            if (message != null && StringsKt.M(message, "reset", true)) {
                return "CONNECTION_RESET";
            }
            String message2 = socketException.getMessage();
            if (message2 != null && StringsKt.M(message2, "abort", true)) {
                return "CONNECTION_ABORT";
            }
            String message3 = socketException.getMessage();
            return (message3 == null || !StringsKt.M(message3, "closed", true)) ? "SOCKET_ERROR" : "CONNECTION_CLOSED";
        }
        return th.getClass().getSimpleName();
    }
}
