package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.HttpMethod;
import com.facebook.appevents.g;
import com.facebook.internal.d;
import com.facebook.j0;
import com.facebook.q0;
import com.facebook.react.modules.appearance.AppearanceModule;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.common.h;
import com.newleaf.app.android.victor.config.AppConstants;
import io.bidmachine.UserAgentManager;
import io.bidmachine.iab.utils.Logger$LogLevel;
import io.bidmachine.rendering.a;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ e0(String str, int i2) {
        this.a = i2;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        HttpURLConnection httpURLConnection;
        Throwable th;
        HttpURLConnection httpURLConnection2;
        int i2 = this.a;
        boolean z = true;
        HttpURLConnection httpURLConnection3 = null;
        Locale locale = null;
        httpURLConnection = null;
        HttpURLConnection httpURLConnection4 = null;
        httpURLConnection3 = null;
        String str = this.b;
        switch (i2) {
            case 0:
                int iHashCode = str.hashCode();
                if (iHashCode == -1584293050) {
                    if (str.equals(AppConstants.OPPO_CHANNEL)) {
                        rea.j(AppConstants.OPPO_CHANNEL);
                        return;
                    }
                    return;
                } else if (iHashCode == -1584293046) {
                    if (str.equals(AppConstants.TCL_CHANNEL)) {
                        rea.j(AppConstants.TCL_CHANNEL);
                        return;
                    }
                    return;
                } else {
                    if (iHashCode == -1584293024 && str.equals(AppConstants.HONOR_CHANNEL)) {
                        rea.j(AppConstants.HONOR_CHANNEL);
                        return;
                    }
                    return;
                }
            case 1:
                AppearanceModule.setColorScheme$lambda$0(str);
                return;
            case 2:
                String str2 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                if (st1.a.contains(hc1.class)) {
                    return;
                }
                try {
                    Bundle bundle = new Bundle();
                    d dVarE = g.e(j0.a());
                    JSONArray jSONArray = new JSONArray();
                    String str3 = Build.MODEL;
                    if (str3 == null) {
                        str3 = "";
                    }
                    jSONArray.put(str3);
                    if ((dVarE != null ? dVarE.a() : null) != null) {
                        jSONArray.put(dVarE.a());
                    } else {
                        jSONArray.put("");
                    }
                    jSONArray.put(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                    if (rv.U()) {
                        str2 = "1";
                    }
                    jSONArray.put(str2);
                    try {
                        locale = j0.a().getResources().getConfiguration().locale;
                        break;
                    } catch (Exception unused) {
                    }
                    if (locale == null) {
                        locale = Locale.getDefault();
                        locale.getClass();
                    }
                    jSONArray.put(locale.getLanguage() + '_' + locale.getCountry());
                    String string = jSONArray.toString();
                    string.getClass();
                    bundle.putString("device_session_id", hc1.a());
                    bundle.putString("extinfo", string);
                    String str4 = q0.j;
                    JSONObject jSONObject = new q0(null, String.format(Locale.US, "%s/app_indexing_session", Arrays.copyOf(new Object[]{str}, 1)), bundle, HttpMethod.POST, null).c().b;
                    AtomicBoolean atomicBoolean = hc1.g;
                    if (jSONObject == null || !jSONObject.optBoolean("is_app_indexing_enabled", false)) {
                        z = false;
                    }
                    atomicBoolean.set(z);
                    if (atomicBoolean.get()) {
                        o9b o9bVar = hc1.d;
                        if (o9bVar != null) {
                            o9bVar.c();
                        }
                    } else {
                        hc1.e = null;
                    }
                    hc1.f2929h = false;
                    return;
                } catch (Throwable th2) {
                    st1.a(hc1.class, th2);
                    return;
                }
            case 3:
                rea.j(str);
                return;
            case 4:
                h hVar = h.a;
                h.g(str);
                return;
            case 5:
                try {
                    try {
                        httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                        try {
                            httpURLConnection.setInstanceFollowRedirects(true);
                            httpURLConnection.setConnectTimeout(5000);
                            httpURLConnection.setRequestProperty("Connection", "close");
                            httpURLConnection.setRequestMethod("GET");
                            String userAgent = UserAgentManager.getUserAgent();
                            if (!TextUtils.isEmpty(userAgent)) {
                                httpURLConnection.setRequestProperty("User-Agent", userAgent);
                            }
                            httpURLConnection.getResponseCode();
                            try {
                                rya.a(httpURLConnection.getInputStream());
                            } catch (Exception e) {
                                az5.i(e);
                            }
                        } catch (Exception e2) {
                            e = e2;
                            httpURLConnection3 = httpURLConnection;
                            az5.i(e);
                            if (httpURLConnection3 != null) {
                                try {
                                    rya.a(httpURLConnection3.getInputStream());
                                } catch (Exception e3) {
                                    az5.i(e3);
                                }
                            }
                            httpURLConnection = httpURLConnection3;
                            break;
                        } catch (Throwable th3) {
                            th = th3;
                            httpURLConnection3 = httpURLConnection;
                            Throwable th4 = th;
                            if (httpURLConnection3 != null) {
                                try {
                                    rya.a(httpURLConnection3.getInputStream());
                                } catch (Exception e4) {
                                    az5.i(e4);
                                }
                                break;
                            }
                            gf8.s(httpURLConnection3);
                            throw th4;
                        }
                        break;
                    } catch (Exception e5) {
                        e = e5;
                    }
                    gf8.s(httpURLConnection);
                    return;
                } catch (Throwable th5) {
                    th = th5;
                }
                break;
            case 6:
                try {
                    try {
                        bi1.a("Connection to URL: %s", str);
                        httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
                        try {
                            httpURLConnection2.setInstanceFollowRedirects(true);
                            httpURLConnection2.setConnectTimeout(5000);
                            httpURLConnection2.setRequestProperty("Connection", "close");
                            httpURLConnection2.setRequestMethod("GET");
                            g5c g5cVar = a.b;
                            String userAgent2 = g5cVar != null ? UserAgentManager.getUserAgent((Context) g5cVar.a) : null;
                            if (!TextUtils.isEmpty(userAgent2)) {
                                httpURLConnection2.setRequestProperty("User-Agent", userAgent2);
                            }
                            bi1.a("Response code: %d, for URL: %s", Integer.valueOf(httpURLConnection2.getResponseCode()), str);
                        } catch (Exception e6) {
                            e = e6;
                            httpURLConnection4 = httpURLConnection2;
                            Object[] objArr = {str, e.getMessage(), e.toString()};
                            bz5 bz5Var = bi1.a;
                            bz5Var.getClass();
                            bz5Var.a(Logger$LogLevel.error, "Utils", "%s: %s: %s", objArr);
                            httpURLConnection2 = httpURLConnection4;
                        } catch (Throwable th6) {
                            th = th6;
                            httpURLConnection4 = httpURLConnection2;
                            gf8.s(httpURLConnection4);
                            throw th;
                        }
                        break;
                    } catch (Exception e7) {
                        e = e7;
                    }
                    gf8.s(httpURLConnection2);
                    return;
                } catch (Throwable th7) {
                    th = th7;
                }
                break;
            default:
                com.mbridge.msdk.config.component.common.file.a.k(str);
                return;
        }
    }
}
