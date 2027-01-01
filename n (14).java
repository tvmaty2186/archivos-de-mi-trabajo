package io.adjoe.core.net;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.widget.Button;
import android.widget.Toast;
import com.google.android.gms.ads.AdError;
import com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout;
import com.google.android.material.snackbar.SnackbarContentLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import com.unity3d.ads.BuildConfig;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.jl5;
import defpackage.l77;
import defpackage.ov7;
import defpackage.po9;
import defpackage.qub;
import defpackage.r77;
import defpackage.y87;
import defpackage.zo0;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.passkey.PasskeyData;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.PlaytimeEvent;
import io.adjoe.sdk.PlaytimeEventListener;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.internal.AdjoeActivity;
import io.adjoe.sdk.internal.PlaytimePartnerApp;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Unit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class n {
    public static final LogTag d = f7.n;
    public final WeakReference a;
    public final WeakReference b;
    public final cf c = (cf) z3.Z.getValue();

    public n(AdjoeActivity adjoeActivity, Context context) {
        this.a = new WeakReference(adjoeActivity);
        this.b = new WeakReference(context);
    }

    public final r77 a(String str, String str2, String str3, boolean z, int i2, boolean z2, long j, String str4, int i3, boolean z3, String str5, String str6, boolean z4, String str7, boolean z5, int i4, boolean z6, boolean z7, long j2, boolean z8, int i5, int i6, int i7, String str8) {
        AdjoeActivity adjoeActivityA = a();
        if (adjoeActivityA == null) {
            return null;
        }
        try {
            try {
                r77 r77Var = new r77(adjoeActivityA, str);
                Notification notification = r77Var.P;
                notification.icon = adjoeActivityA.getApplicationInfo().icon;
                r77Var.e = r77.c(str3);
                r77Var.d(z);
                if (str2 != null) {
                    r77Var.A = str2;
                }
                if (i2 == -1 || i2 == 0 || i2 == 1) {
                    r77Var.D = i2;
                }
                r77Var.j(8, z2);
                if (j > 0) {
                    r77Var.L = j;
                }
                if (str6 != null) {
                    try {
                        r77Var.C = Color.parseColor(str6);
                    } catch (Exception e) {
                        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Cannot parse color for notification");
                        logWarn.withData("hexColor", str6);
                        logWarn.withTag(d);
                        logWarn.withError(e);
                        logWarn.log();
                    }
                }
                if (i5 > 0) {
                    r77Var.l(i5, i6, i7);
                }
                r77Var.y = z4;
                r77Var.z = true;
                if (str7 != null) {
                    r77Var.j = r77.c(str7);
                }
                if (str4 != null) {
                    r77Var.u = str4;
                    if (i3 == 0 || i3 == 1 || i3 == 2) {
                        r77Var.M = i3;
                    }
                    r77Var.v = z3;
                }
                r77Var.x = z5;
                if (i4 > 0) {
                    r77Var.k = i4;
                }
                r77Var.j(2, z6);
                r77Var.m = z7;
                if (j2 > 0) {
                    notification.when = j2;
                }
                if (str5 != null) {
                    r77Var.w = str5;
                }
                r77Var.n = z8;
                if (str8 != null && !str8.equalsIgnoreCase(BuildConfig.FLAVOR)) {
                    notification.vibrate = a(str8);
                }
                return r77Var;
            } catch (Throwable th) {
                th = th;
                JoeLogger.Log logWarn2 = ((JoeLogger) e7.a.getValue()).warn("Pokemon");
                logWarn2.withTag(d);
                logWarn2.withError(th);
                logWarn2.log();
                return 0;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @JavascriptInterface
    public void acceptTOS(boolean z) {
        Context contextB;
        if (z && (contextB = b()) != null) {
            io.adjoe.sdk.internal.o.a(contextB, new PlaytimeParams(new PlaytimeParams.Builder()), null);
            LogTag logTag = m1.a;
            l1.a(contextB);
        }
    }

    public final Context b() {
        try {
            return (Context) this.b.get();
        } catch (Throwable th) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Error in retrieving App Context");
            logWarn.withTag(d);
            logWarn.withError(th);
            logWarn.log();
            return null;
        }
    }

    @JavascriptInterface
    public void cancelNotification(int i2) {
        Context contextB = b();
        if (contextB == null) {
            return;
        }
        try {
            new y87(contextB).c(null, i2);
        } catch (Throwable th) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Pokemon");
            logWarn.withTag(d);
            logWarn.withError(th);
            logWarn.log();
        }
    }

    @JavascriptInterface
    public void close() {
        AdjoeActivity adjoeActivityA = a();
        if (adjoeActivityA != null) {
            adjoeActivityA.finish();
            if (adjoeActivityA.l || Playtime.getCatalogListener() == null) {
                return;
            }
            adjoeActivityA.l = true;
            Playtime.getCatalogListener().onCatalogClosed("offerwall");
        }
    }

    @JavascriptInterface
    public void createNotificationChannel(String str, String str2, String str3, int i2, boolean z, String str4, String str5, int i3, boolean z2, String str6) {
        AdjoeActivity adjoeActivityA = a();
        if (adjoeActivityA == null) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                NotificationChannel notificationChannel = new NotificationChannel(str, str2, i2);
                if (str3 != null) {
                    notificationChannel.setDescription(str3);
                }
                notificationChannel.setBypassDnd(z);
                if (str4 != null) {
                    notificationChannel.setGroup(str4);
                }
                if (str5 != null) {
                    try {
                        notificationChannel.setLightColor(Color.parseColor(str5));
                    } catch (Exception e) {
                        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Cannot parse light color");
                        logWarn.withData("hexLightColor", str5);
                        logWarn.withTag(d);
                        logWarn.withError(e);
                        logWarn.log();
                    }
                }
                if (i3 == -1 || i3 == 0 || i3 == 1) {
                    notificationChannel.setLockscreenVisibility(i3);
                }
                notificationChannel.setShowBadge(z2);
                if (str6 != null) {
                    notificationChannel.setVibrationPattern(a(str6));
                }
                ((NotificationManager) adjoeActivityA.getSystemService("notification")).createNotificationChannel(notificationChannel);
            }
        } catch (Throwable th) {
            JoeLogger.Log logWarn2 = ((JoeLogger) e7.a.getValue()).warn("Pokemon");
            logWarn2.withTag(d);
            logWarn2.withError(th);
            logWarn2.log();
        }
    }

    @JavascriptInterface
    public void deleteNotificationChannel(String str) {
        Context contextB = b();
        if (contextB == null) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT < 26 || str == null) {
                return;
            }
            ((NotificationManager) contextB.getSystemService("notification")).deleteNotificationChannel(str);
        } catch (Throwable th) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Pokemon");
            logWarn.withTag(d);
            logWarn.withError(th);
            logWarn.log();
        }
    }

    @JavascriptInterface
    public void downloadCampaignIcons(String str) {
        Context contextB;
        JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Method downloadCampaignIcons is called for this campaign icon string");
        logTrace.withTag(d);
        logTrace.withData(io.adjoe.sdk.internal.o.a("campaignIconsString", str));
        logTrace.log();
        if (io.adjoe.sdk.internal.o.e(str) || (contextB = b()) == null) {
            return;
        }
        LogTag logTag = o1.a;
        HashMap map = new HashMap();
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    String string = jSONObject.getString("PackageName");
                    String string2 = jSONObject.getString("IconURL");
                    if (!io.adjoe.sdk.internal.o.e(string) && !io.adjoe.sdk.internal.o.e(string2)) {
                        map.put(string, string2);
                    }
                } catch (JSONException e) {
                    JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Could not parse campaign icon");
                    logWarn.withData(TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, Integer.valueOf(i2));
                    logWarn.withTag(o1.a);
                    logWarn.withError(e);
                    logWarn.log();
                }
            }
            if (map.size() > 0) {
                o1.a(contextB, map);
            }
        } catch (JSONException e2) {
            JoeLogger.Log logWarn2 = ((JoeLogger) e7.a.getValue()).warn("Could not parse campaign icons json array");
            logWarn2.withData("campaignIconsString", str);
            logWarn2.withTag(o1.a);
            logWarn2.withError(e2);
            logWarn2.log();
        }
    }

    @JavascriptInterface
    public void executeAutoClick(String str) {
        AdjoeActivity adjoeActivityA = a();
        if (adjoeActivityA == null) {
            return;
        }
        xf.a(str, adjoeActivityA.f3095h, null, null, null, null, pf.AUTO, false, new m(this));
    }

    @JavascriptInterface
    public void executeAutoClickWithAppID(String str, String str2) {
        JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Method executeAutoClickWithAppID is called");
        logTrace.withData("appId", str2);
        logTrace.withTag(d);
        logTrace.log();
        AdjoeActivity adjoeActivityA = a();
        if (adjoeActivityA == null) {
            return;
        }
        xf.a(str, adjoeActivityA.f3095h, str2, null, null, null, pf.AUTO, false, new m(this));
    }

    @JavascriptInterface
    public String getAppContext() {
        try {
            le leVarA = a(b());
            if (leVarA == null) {
                return "unknown";
            }
            me meVar = (me) leVarA;
            String str = meVar.g;
            String strConcat = "production".concat(Cif.a());
            String str2 = meVar.f3055h;
            String string = meVar.f3056i.toString();
            PackageInfo packageInfo = meVar.j;
            String str3 = packageInfo != null ? packageInfo.versionName : null;
            JSONObject jSONObject = new JSONObject();
            if (str != null) {
                jSONObject.put("device_app_hash", str);
            }
            jSONObject.put("build_type", strConcat);
            if (str2 != null) {
                jSONObject.put("app_identifier", str2);
            }
            if (string != null) {
                jSONObject.put("app_name", string);
            }
            if (str3 != null) {
                jSONObject.put("app_version", str3);
            }
            jSONObject.put("app_build", "production");
            return jSONObject.toString();
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Problem while returning the OS context info to the Web Bundle."), new LogTag[]{d}, e);
            return "unknown";
        }
    }

    @JavascriptInterface
    public String getAppIcon(String str) {
        Drawable applicationIcon;
        Context contextB = b();
        if (contextB == null) {
            return "";
        }
        if (str != null) {
            try {
                if (str.isEmpty()) {
                    str = contextB.getPackageName();
                }
            } catch (Exception e) {
                qub.r(((JoeLogger) e7.a.getValue()).warn("Pokemon"), new LogTag[]{d}, e);
                return "";
            }
            qub.r(((JoeLogger) e7.a.getValue()).warn("Pokemon"), new LogTag[]{d}, e);
            return "";
        }
        str = contextB.getPackageName();
        try {
            applicationIcon = contextB.getPackageManager().getApplicationIcon(str);
        } catch (PackageManager.NameNotFoundException e2) {
            try {
                applicationIcon = contextB.getPackageManager().getApplicationIcon(contextB.getPackageName());
            } catch (PackageManager.NameNotFoundException unused) {
                JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Error getting application icon for package");
                logWarn.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, str);
                logWarn.withTag(d);
                logWarn.withError(e2);
                logWarn.log();
                return "";
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(applicationIcon.getIntrinsicWidth(), applicationIcon.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        applicationIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        applicationIcon.draw(canvas);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
    }

    @JavascriptInterface
    public String getCarrierFlightMode() {
        Context contextB = b();
        return contextB == null ? String.valueOf(0) : String.valueOf(io.adjoe.sdk.internal.o.f(contextB));
    }

    @JavascriptInterface
    public String getCarrierNetworkCountry() {
        Context contextB = b();
        return contextB == null ? "unknown" : io.adjoe.sdk.internal.o.h(contextB);
    }

    @JavascriptInterface
    public String getCarrierNetworkOperator() {
        Context contextB = b();
        return contextB == null ? "unknown" : io.adjoe.sdk.internal.o.i(contextB);
    }

    @JavascriptInterface
    public String getCarrierPhoneProperties() {
        int iF;
        String strI;
        String strH;
        String strL;
        String strJ;
        String strN;
        JSONObject jSONObject = new JSONObject();
        try {
            Context contextB = b();
            if (contextB != null) {
                strI = io.adjoe.sdk.internal.o.i(contextB);
                strH = io.adjoe.sdk.internal.o.h(contextB);
                strL = io.adjoe.sdk.internal.o.l(contextB);
                strJ = io.adjoe.sdk.internal.o.j(contextB);
                strN = io.adjoe.sdk.internal.o.n(contextB);
                iF = io.adjoe.sdk.internal.o.f(contextB);
            } else {
                iF = 0;
                strI = "unknown";
                strH = "unknown";
                strL = strH;
                strJ = strL;
                strN = strJ;
            }
            jSONObject.put("Adjoe-NetworkOperator", strI);
            jSONObject.put("Adjoe-NetworkCountry", strH);
            jSONObject.put("Adjoe-SIMCountry", strL);
            jSONObject.put("Adjoe-PhoneType", strJ);
            jSONObject.put("Adjoe-SimOperator", strN);
            jSONObject.put("Adjoe-FlightMode", String.valueOf(iF));
            return jSONObject.toString();
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).error("Error using getCarrierPhoneProperties()"), new LogTag[]{d}, e);
            return "{ \"Adjoe-NetworkOperator\":\"unknown\"\"Adjoe-NetworkCountry\":\"unknown\"\"Adjoe-SIMCountry\":\"unknown\"\"Adjoe-PhoneType\":\"unknown\"\"Adjoe-SimOperator\":\"unknown\"\"Adjoe-FlightMode\":\"0\" }";
        }
    }

    @JavascriptInterface
    public String getCarrierPhoneType() {
        Context contextB = b();
        return contextB == null ? "unknown" : io.adjoe.sdk.internal.o.j(contextB);
    }

    @JavascriptInterface
    public String getCarrierSIMCountry() {
        Context contextB = b();
        return contextB == null ? "unknown" : io.adjoe.sdk.internal.o.l(contextB);
    }

    @JavascriptInterface
    public String getCarrierSimOperator() {
        Context contextB = b();
        return contextB == null ? "unknown" : io.adjoe.sdk.internal.o.n(contextB);
    }

    @JavascriptInterface
    public boolean getConfigBoolean(String str, boolean z) {
        return b() == null ? z : ((Boolean) this.c.a(jl5.h("config_", str), Boolean.class, Boolean.valueOf(z))).booleanValue();
    }

    @JavascriptInterface
    public float getConfigFloat(String str, float f) {
        return b() == null ? f : ((Float) this.c.a(jl5.h("config_", str), Float.class, Float.valueOf(f))).floatValue();
    }

    @JavascriptInterface
    public int getConfigInt(String str, int i2) {
        return b() == null ? i2 : ((Integer) this.c.a(jl5.h("config_", str), Integer.class, Integer.valueOf(i2))).intValue();
    }

    @JavascriptInterface
    public long getConfigLong(String str, long j) {
        return b() == null ? j : ((Long) this.c.a(jl5.h("config_", str), Long.class, Long.valueOf(j))).longValue();
    }

    @JavascriptInterface
    public String getConfigString(String str, String str2) {
        if (b() == null) {
            return str2;
        }
        return (String) this.c.a("config_" + str, String.class, str2);
    }

    @JavascriptInterface
    public String getCountryCode() {
        Context contextB = b();
        String strL = io.adjoe.sdk.internal.o.l(contextB);
        return !"unknown".equals(strL) ? strL : io.adjoe.sdk.internal.o.h(contextB);
    }

    @JavascriptInterface
    public String getDeviceContext() {
        try {
            le leVarA = a(b());
            return leVarA == null ? "unknown" : new pe(leVarA).a().toString();
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Problem while returning the Device context info to the Web Bundle."), new LogTag[]{d}, e);
            return "unknown";
        }
    }

    @JavascriptInterface
    public String getDeviceModel() {
        return Build.MODEL;
    }

    @JavascriptInterface
    public String getDisplayResolution() {
        Context contextB = b();
        if (contextB == null) {
            return "";
        }
        Point pointM = io.adjoe.sdk.internal.o.m(contextB);
        return pointM.x + "X" + pointM.y;
    }

    @JavascriptInterface
    public String getExternalUserID() {
        if (b() == null) {
            return null;
        }
        return (String) this.c.a("g", String.class, null);
    }

    @JavascriptInterface
    public String getLanguage() {
        return Locale.getDefault().getLanguage();
    }

    @JavascriptInterface
    public String getLogContext() {
        try {
            le leVarA = a(b());
            if (leVarA == null) {
                return "unknown";
            }
            pe peVar = new pe(leVarA);
            we weVar = new we(leVarA);
            me meVar = (me) leVarA;
            String str = meVar.g;
            String strConcat = "production".concat(Cif.a());
            String str2 = meVar.f3055h;
            String string = meVar.f3056i.toString();
            PackageInfo packageInfo = meVar.j;
            String str3 = packageInfo != null ? packageInfo.versionName : null;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("device", peVar.a());
            jSONObject.put("os", weVar.a());
            JSONObject jSONObject2 = new JSONObject();
            if (str != null) {
                jSONObject2.put("device_app_hash", str);
            }
            jSONObject2.put("build_type", strConcat);
            if (str2 != null) {
                jSONObject2.put("app_identifier", str2);
            }
            if (string != null) {
                jSONObject2.put("app_name", string);
            }
            if (str3 != null) {
                jSONObject2.put("app_version", str3);
            }
            jSONObject2.put("app_build", "production");
            jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject2);
            return jSONObject.toString();
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Problem while returning the Log context info to the Web Bundle."), new LogTag[]{d}, e);
            return "unknown";
        }
    }

    @JavascriptInterface
    public String getNetworkConnectionType() {
        Context contextB = b();
        if (contextB == null) {
            return null;
        }
        return io.adjoe.sdk.internal.o.g(contextB);
    }

    @JavascriptInterface
    public String getOSContext() {
        try {
            le leVarA = a(b());
            return leVarA == null ? "unknown" : new we(leVarA).a().toString();
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Problem while returning the OS context info to the Web Bundle."), new LogTag[]{d}, e);
            return "unknown";
        }
    }

    @JavascriptInterface
    public String getPlacement() {
        return b() == null ? "" : (String) this.c.a("aop", String.class, "");
    }

    @JavascriptInterface
    public String getRewardsConnectUUID() {
        PasskeyData passkeyData = ((i7) z3.n.getValue()).b;
        if (passkeyData != null) {
            return passkeyData.getUuid();
        }
        return null;
    }

    @JavascriptInterface
    public boolean getSharedPreferencesBoolean(String str, boolean z) {
        return b() == null ? z : ((Boolean) this.c.a(str, Boolean.class, Boolean.valueOf(z))).booleanValue();
    }

    @JavascriptInterface
    public float getSharedPreferencesFloat(String str, float f) {
        return b() == null ? f : ((Float) this.c.a(str, Float.class, Float.valueOf(f))).floatValue();
    }

    @JavascriptInterface
    public int getSharedPreferencesInt(String str, int i2) {
        return b() == null ? i2 : ((Integer) this.c.a(str, Integer.class, Integer.valueOf(i2))).intValue();
    }

    @JavascriptInterface
    public long getSharedPreferencesLong(String str, long j) {
        return b() == null ? j : ((Long) this.c.a(str, Long.class, Long.valueOf(j))).longValue();
    }

    @JavascriptInterface
    public String getSharedPreferencesString(String str, String str2) {
        return b() == null ? str2 : (String) this.c.a(str, String.class, str2);
    }

    @JavascriptInterface
    public String getSystemUserAgent() {
        return System.getProperty("http.agent");
    }

    @JavascriptInterface
    public String getUserUUID() {
        if (b() == null) {
            return null;
        }
        return (String) this.c.a("f", String.class, null);
    }

    @JavascriptInterface
    public boolean isFraudBlocked() {
        return b() != null && ((Integer) this.c.a("m", Integer.class, 0)).intValue() == 1;
    }

    @JavascriptInterface
    public String isUserAuthenticated() {
        cf cfVar = this.c;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) cfVar.a("iaf", Boolean.class, bool);
        Boolean bool3 = (Boolean) this.c.a("iua", Boolean.class, bool);
        if (bool.equals(bool2)) {
            return "null";
        }
        return bool3 != null ? bool3.toString() : TJAdUnitConstants.String.FALSE;
    }

    @JavascriptInterface
    public void loadViewTrackingLink(String str, String str2) {
        JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Method loadViewTrackingLink is called");
        logTrace.withData("appId", str2);
        logTrace.withTag(d);
        logTrace.log();
        AdjoeActivity adjoeActivityA = a();
        if (adjoeActivityA == null) {
            return;
        }
        xf.a(str, adjoeActivityA.f3095h, str2, null, null, null, pf.VIEW, false, new m(this));
    }

    @JavascriptInterface
    public void logP(String str) {
        JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info(str);
        logInfo.withTag(d);
        logInfo.log();
    }

    @JavascriptInterface
    public void onClickInstall(String str, String str2) {
        JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Method onClickInstall is called");
        logTrace.withData("appId", str2);
        logTrace.withTag(d);
        logTrace.log();
        Context contextB = b();
        if (contextB == null) {
            return;
        }
        g9.a(new defpackage.pe(this, contextB, str2, str, 21));
    }

    @JavascriptInterface
    public void refreshPage() {
        AdjoeActivity adjoeActivityA = a();
        if (adjoeActivityA == null) {
            return;
        }
        adjoeActivityA.f();
    }

    @JavascriptInterface
    public void registerPartnerAppInstallClick(String str, long j, String str2, String str3) {
        Context contextB = b();
        if (contextB == null) {
            return;
        }
        try {
            g9.a(new ov7(str, j, str2, str3, contextB));
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Pokemon"), new LogTag[]{d}, e);
        }
    }

    @JavascriptInterface
    public void registerRewardsConnect() {
        AdjoeActivity adjoeActivityA = a();
        if (adjoeActivityA == null) {
            return;
        }
        q9 q9Var = (q9) z3.D.getValue();
        j jVar = new j();
        aa aaVar = (aa) q9Var;
        aaVar.getClass();
        ((JoExecutorScope) g9.a.getValue()).cpu(new v9(aaVar, adjoeActivityA, true, jVar));
    }

    @JavascriptInterface
    public void savePartnerAppsToDatabase(String str) {
        JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Method savePartnerAppsToDatabase is called.");
        logTrace.withTag(d);
        logTrace.log();
        Context contextB = b();
        if (contextB == null || io.adjoe.sdk.internal.o.e(str)) {
            return;
        }
        try {
            io.adjoe.sdk.internal.o.b(contextB, new JSONArray(str));
        } catch (JSONException e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Could not parse partner apps json array");
            logWarn.withData(io.adjoe.sdk.internal.o.a("partnerAppsString", str));
            logWarn.withTag(d);
            logWarn.withError(e);
            logWarn.log();
        }
    }

    @JavascriptInterface
    public void saveRewardConfigsAfterInstall(String str) {
        JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Method saveRewardConfigsAfterInstall is called.");
        logTrace.withTag(d);
        logTrace.log();
        Context contextB = b();
        if (contextB == null || io.adjoe.sdk.internal.o.e(str)) {
            return;
        }
        try {
            io.adjoe.sdk.internal.o.a(contextB, io.adjoe.sdk.internal.h.a(new JSONObject(str), Boolean.FALSE));
        } catch (JSONException e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Could not parse partner apps json array");
            logWarn.withTag(d);
            logWarn.withData(io.adjoe.sdk.internal.o.a("installApps", str));
            logWarn.withError(e);
            logWarn.log();
        }
    }

    @JavascriptInterface
    public void setSharedPreferencesBoolean(String str, boolean z) {
        if (b() == null) {
            return;
        }
        this.c.a(str, Boolean.valueOf(z));
    }

    @JavascriptInterface
    public void setSharedPreferencesFloat(String str, float f) {
        if (b() == null) {
            return;
        }
        this.c.a(str, Float.valueOf(f));
    }

    @JavascriptInterface
    public void setSharedPreferencesInt(String str, int i2) {
        if (b() == null) {
            return;
        }
        this.c.a(str, Integer.valueOf(i2));
    }

    @JavascriptInterface
    public void setSharedPreferencesLong(String str, long j) {
        if (b() == null) {
            return;
        }
        this.c.a(str, Long.valueOf(j));
    }

    @JavascriptInterface
    public void setSharedPreferencesString(String str, String str2) {
        if (b() == null) {
            return;
        }
        this.c.a(str, str2);
    }

    @JavascriptInterface
    public boolean shouldAskTOS() {
        if (b() == null) {
            return false;
        }
        return !((Boolean) this.c.a("i", Boolean.class, Boolean.FALSE)).booleanValue();
    }

    @JavascriptInterface
    public boolean shouldAskUsagePermission() {
        Context contextB = b();
        if (contextB == null) {
            return true;
        }
        return !io.adjoe.sdk.internal.o.t(contextB);
    }

    @JavascriptInterface
    public void showAdvancedSnackbar(String str, boolean z, String str2, String str3, String str4) {
        AdjoeActivity adjoeActivityA = a();
        if (adjoeActivityA == null) {
            return;
        }
        try {
            po9 po9VarG = po9.g(str, z ? 0 : -1, adjoeActivityA.b);
            BaseTransientBottomBar$SnackbarBaseLayout baseTransientBottomBar$SnackbarBaseLayout = po9VarG.f3636i;
            if (str2 != null) {
                k kVar = new k(adjoeActivityA, str4);
                Button actionView = ((SnackbarContentLayout) baseTransientBottomBar$SnackbarBaseLayout.getChildAt(0)).getActionView();
                if (TextUtils.isEmpty(str2)) {
                    actionView.setVisibility(8);
                    actionView.setOnClickListener(null);
                    po9VarG.C = false;
                } else {
                    po9VarG.C = true;
                    actionView.setVisibility(0);
                    actionView.setText(str2);
                    actionView.setOnClickListener(new zo0(10, po9VarG, kVar));
                }
            }
            if (str3 != null) {
                try {
                    ((SnackbarContentLayout) baseTransientBottomBar$SnackbarBaseLayout.getChildAt(0)).getActionView().setTextColor(Color.parseColor(str3));
                } catch (Exception e) {
                    JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Cannot parse action text color");
                    logWarn.withData("hexActionTextColor", str3);
                    logWarn.withTag(d);
                    logWarn.withError(e);
                    logWarn.log();
                }
            }
            po9VarG.h();
        } catch (Throwable th) {
            JoeLogger.Log logWarn2 = ((JoeLogger) e7.a.getValue()).warn("Pokemon");
            logWarn2.withTag(d);
            logWarn2.withError(th);
            logWarn2.log();
        }
    }

    @JavascriptInterface
    public void showAdvancedToast(String str, boolean z, int i2, int i3, int i4, float f, float f2) {
        AdjoeActivity adjoeActivityA = a();
        if (adjoeActivityA == null) {
            return;
        }
        try {
            Toast toastMakeText = Toast.makeText(adjoeActivityA, str, z ? 1 : 0);
            toastMakeText.setGravity(i2, i3, i4);
            toastMakeText.setMargin(f, f2);
            toastMakeText.show();
        } catch (Throwable th) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Pokemon");
            logWarn.withTag(d);
            logWarn.withError(th);
            logWarn.log();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r38v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r38v1 */
    /* JADX WARN: Type inference failed for: r38v10 */
    /* JADX WARN: Type inference failed for: r38v2, types: [int] */
    /* JADX WARN: Type inference failed for: r38v3 */
    /* JADX WARN: Type inference failed for: r38v4 */
    /* JADX WARN: Type inference failed for: r38v5 */
    /* JADX WARN: Type inference failed for: r38v6 */
    /* JADX WARN: Type inference failed for: r38v7 */
    /* JADX WARN: Type inference failed for: r38v8 */
    /* JADX WARN: Type inference failed for: r38v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r8v1, types: [r77] */
    @JavascriptInterface
    public int showNotification(int i2, String str, String str2, String str3, String str4, String str5, String str6, int i3, boolean z, int i4, boolean z2, long j, String str7, int i5, boolean z3, String str8, String str9, boolean z4, String str10, boolean z5, int i6, boolean z6, boolean z7, long j2, boolean z8, int i7, int i8, int i9, String str11, boolean z9, String str12, String str13, int i10) {
        JSONArray jSONArray;
        AdjoeActivity adjoeActivityA = a();
        ?? r6 = -1;
        r6 = -1;
        r6 = -1;
        r6 = -1;
        r6 = -1;
        r6 = -1;
        if (adjoeActivityA == null) {
            return -1;
        }
        try {
            ?? A = a(str4, str5, str6, z, i4, z2, j, str7, i5, z3, str8, str9, z4, str10, z5, i6, z6, z7, j2, z8, i7, i8, i9, str11);
            A.g(str);
            int i11 = 0;
            ?? r7 = 0;
            if (str2 != null) {
                l77 l77Var = new l77((boolean) (r7 == true ? 1 : 0));
                l77Var.f = r77.c(str2);
                A.q(l77Var);
            }
            Intent intent = new Intent(adjoeActivityA.getApplicationContext(), (Class<?>) AdjoeActivity.class);
            int i12 = 268468224;
            intent.setFlags(268468224);
            a(intent, str12);
            int i13 = 1410155 + i2;
            A.g = PendingIntent.getActivity(adjoeActivityA.getApplicationContext(), i13, intent, t4.a());
            if (str13 != null) {
                try {
                    jSONArray = new JSONArray(str13);
                } catch (JSONException e) {
                    JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("Action arguments passed to showNotification are not a valid JSON array");
                    logError.withTag(d);
                    logError.withError(e);
                    logError.log();
                    jSONArray = null;
                }
                if (jSONArray != null) {
                    while (i11 < jSONArray.length()) {
                        try {
                            JSONObject jSONObject = jSONArray.getJSONObject(i11);
                            try {
                                Intent intent2 = new Intent(adjoeActivityA.getApplicationContext(), (Class<?>) AdjoeActivity.class);
                                intent2.setFlags(i12);
                                a(intent2, jSONObject.getJSONArray(HandleInvocationsFromAdViewer.KEY_EXTRAS).toString());
                                str3 = r6;
                                try {
                                    try {
                                        A.a(jSONObject.getInt(RewardPlus.ICON), jSONObject.getString("title"), PendingIntent.getActivity(adjoeActivityA.getApplicationContext(), i13 + i11, intent2, t4.a()));
                                    } catch (Throwable th) {
                                        th = th;
                                        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Pokemon");
                                        logWarn.withTag(d);
                                        logWarn.withError(th);
                                        logWarn.log();
                                        return str3;
                                    }
                                } catch (JSONException unused) {
                                    JoeLogger.Log logWarn2 = ((JoeLogger) e7.a.getValue()).warn("Could not read action");
                                    logWarn2.withData(TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, Integer.valueOf(i11));
                                    logWarn2.withData(HandleInvocationsFromAdViewer.KEY_ACTION, jSONObject);
                                    logWarn2.withTag(d);
                                    logWarn2.log();
                                }
                            } catch (JSONException unused2) {
                                str3 = r6;
                            }
                        } catch (JSONException e2) {
                            str3 = r6;
                            JoeLogger.Log logError2 = ((JoeLogger) e7.a.getValue()).error("Expected a JSON object at [index] in action arguments, got [argument] instead");
                            logError2.withTag(d);
                            logError2.withError(e2);
                            logError2.withData(io.adjoe.sdk.internal.o.a(TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, Integer.valueOf(i11), "argument", jSONArray.opt(i11)));
                            logError2.log();
                        }
                        i11++;
                        r6 = str3;
                        i12 = 268468224;
                    }
                }
            }
            str3 = r6;
            if (i10 == 0 || i10 == 1 || i10 == 2) {
                A.I = i10;
            }
            return a(i2, A.b());
        } catch (Throwable th2) {
            th = th2;
            str3 = r6;
            JoeLogger.Log logWarn3 = ((JoeLogger) e7.a.getValue()).warn("Pokemon");
            logWarn3.withTag(d);
            logWarn3.withError(th);
            logWarn3.log();
            return str3;
        }
    }

    @JavascriptInterface
    public int showProgressNotification(int i2, String str, String str2, String str3, int i3, boolean z, int i4, boolean z2, long j, String str4, int i5, boolean z3, String str5, String str6, boolean z4, String str7, boolean z5, int i6, boolean z6, boolean z7, long j2, boolean z8, int i7, int i8, int i9, String str8, boolean z9, int i10, int i11, boolean z10) {
        try {
            r77 r77VarA = a(str, str2, str3, z, i4, z2, j, str4, i5, z3, str5, str6, z4, str7, z5, i6, z6, z7, j2, z8, i7, i8, i9, str8);
            if (r77VarA == null) {
                return -1;
            }
            r77VarA.r = i10;
            r77VarA.s = i11;
            r77VarA.t = z10;
            return a(i2, r77VarA.b());
        } catch (Throwable th) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Pokemon");
            logWarn.withTag(d);
            logWarn.withError(th);
            logWarn.log();
            return -1;
        }
    }

    @JavascriptInterface
    public int showSimpleNotification(int i2, String str, String str2, String str3, String str4) {
        AdjoeActivity adjoeActivityA = a();
        if (adjoeActivityA == null) {
            return -1;
        }
        try {
            r77 r77Var = new r77(adjoeActivityA, str);
            Intent intent = new Intent(adjoeActivityA.getApplicationContext(), (Class<?>) AdjoeActivity.class);
            intent.setFlags(268468224);
            a(intent, str4);
            r77Var.P.icon = adjoeActivityA.getApplicationInfo().icon;
            r77Var.e = r77.c(str2);
            r77Var.f = r77.c(str3);
            r77Var.i(-1);
            r77Var.g = PendingIntent.getActivity(adjoeActivityA.getApplicationContext(), 1410155 + i2, intent, t4.a());
            return a(i2, r77Var.b());
        } catch (Throwable th) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Pokemon");
            logWarn.withTag(d);
            logWarn.withError(th);
            logWarn.log();
            return -1;
        }
    }

    @JavascriptInterface
    public void showSnackbar(String str, boolean z) {
        AdjoeActivity adjoeActivityA = a();
        if (adjoeActivityA == null) {
            return;
        }
        try {
            po9.g(str, z ? 0 : -1, adjoeActivityA.b).h();
        } catch (Throwable th) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Pokemon");
            logWarn.withTag(d);
            logWarn.withError(th);
            logWarn.log();
        }
    }

    @JavascriptInterface
    public void showToast(String str, boolean z) {
        AdjoeActivity adjoeActivityA = a();
        if (adjoeActivityA == null) {
            return;
        }
        try {
            Toast.makeText(adjoeActivityA, str, z ? 1 : 0).show();
        } catch (Throwable th) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Pokemon");
            logWarn.withTag(d);
            logWarn.withError(th);
            logWarn.log();
        }
    }

    @JavascriptInterface
    public void showUsagePermissionScreen() {
        AdjoeActivity adjoeActivityA = a();
        if (adjoeActivityA == null) {
            return;
        }
        new cg().a(adjoeActivityA, (bg) null);
    }

    @JavascriptInterface
    public void startApp(String str) {
        JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Method startApp is called");
        logTrace.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, str);
        logTrace.withTag(d);
        logTrace.log();
        AdjoeActivity adjoeActivityA = a();
        if (adjoeActivityA == null || str == null) {
            return;
        }
        try {
            io.adjoe.sdk.internal.o.b(adjoeActivityA, str);
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Pokemon"), new LogTag[]{d}, e);
        }
    }

    @JavascriptInterface
    public void startAppInBrowser(String str) {
        Lazy lazy = e7.a;
        JoeLogger.Log logTrace = ((JoeLogger) lazy.getValue()).trace("Method startApp is called for webUR");
        logTrace.withData("webURL", str);
        LogTag logTag = d;
        logTrace.withTag(logTag);
        logTrace.log();
        AdjoeActivity adjoeActivityA = a();
        if (adjoeActivityA == null || str == null) {
            return;
        }
        try {
            yf.a(adjoeActivityA, str);
        } catch (Exception e) {
            qub.r(((JoeLogger) lazy.getValue()).warn("Pokemon"), new LogTag[]{logTag}, e);
        }
    }

    @JavascriptInterface
    public void trackEvent(String str) {
        if (b() == null) {
            return;
        }
        z4 z4Var = (z4) z3.G.getValue();
        z4Var.getClass();
        str.getClass();
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Sending event to publisher");
        logDebug.withTag(z4.e);
        logDebug.withData("eventName", str);
        logDebug.log();
        PlaytimeEventListener playtimeEventListener = z4Var.b;
        if (playtimeEventListener != null) {
            LogTag logTag = io.adjoe.sdk.internal.o.a;
            playtimeEventListener.onReceive(new PlaytimeEvent(str, System.currentTimeMillis()));
        }
    }

    @JavascriptInterface
    public void trackS2SClick(String str, String str2, String str3) {
        String str4;
        String str5;
        AdjoeActivity adjoeActivityA = a();
        if (adjoeActivityA == null) {
            return;
        }
        LinkedHashSet linkedHashSet = v1.a;
        ((JoExecutorScope) g9.a.getValue()).cpu(new u1(new r1(str3)));
        try {
            LogTag logTag = io.adjoe.sdk.internal.o.a;
            str4 = str;
            str5 = str2;
            try {
                io.adjoe.sdk.internal.l.a(adjoeActivityA, str4, str5, io.adjoe.sdk.internal.o.a(System.currentTimeMillis()), new r5(q5.BASIC), new c(adjoeActivityA, str3, str, str2));
            } catch (Exception e) {
                e = e;
                adjoeActivityA.a(str4, str5, str3, e);
            }
        } catch (Exception e2) {
            e = e2;
            str4 = str;
            str5 = str2;
        }
    }

    @JavascriptInterface
    public void trackS2SView(String str, String str2, String str3) {
        AdjoeActivity adjoeActivityA = a();
        if (adjoeActivityA == null) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("ViewAppId", str3);
            LogTag logTag = io.adjoe.sdk.internal.o.a;
            try {
                io.adjoe.sdk.internal.l.a(adjoeActivityA, str, str2, io.adjoe.sdk.internal.o.a(System.currentTimeMillis()), new r5(q5.BASIC), (PlaytimePartnerApp.ViewListener) null);
                c9 c9Var = new c9("campaign_s2s_view", d9.USER, new HashMap(), map, null);
                z4 z4Var = adjoeActivityA.n;
                z4Var.getClass();
                z4Var.a(adjoeActivityA, c9Var, null);
            } catch (Exception e) {
                e = e;
                str = str;
                str2 = str2;
                Exception exc = e;
                u4 u4Var = new u4("s2s_tracking");
                u4Var.e = "Error executing Tracking link from offerwall";
                str.getClass();
                u4Var.b.put("s2sViewUrl", str);
                str2.getClass();
                u4Var.b.put("creativeSetUUID", str2);
                u4Var.f = exc;
                u4Var.a();
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    @JavascriptInterface
    public void registerRewardsConnect(boolean z) {
        AdjoeActivity adjoeActivityA = a();
        if (adjoeActivityA == null) {
            return;
        }
        q9 q9Var = (q9) z3.D.getValue();
        j jVar = new j();
        aa aaVar = (aa) q9Var;
        aaVar.getClass();
        ((JoExecutorScope) g9.a.getValue()).cpu(new v9(aaVar, adjoeActivityA, z, jVar));
    }

    @JavascriptInterface
    public void onClickInstall(String str, String str2, String str3, String str4, String str5) {
        onClickInstall(str, str2, str3, str4, str5, false);
    }

    @JavascriptInterface
    public void onClickInstall(String str, String str2, String str3, String str4, String str5, boolean z) {
        AdjoeActivity adjoeActivityA = a();
        if (adjoeActivityA == null) {
            return;
        }
        LinkedHashSet linkedHashSet = v1.a;
        ((JoExecutorScope) g9.a.getValue()).cpu(new u1(new r1(str2)));
        xf.a(str, adjoeActivityA.f3095h, str2, str3, str4, str5, pf.CLICK, z, new m(this));
    }

    public final AdjoeActivity a() {
        try {
            AdjoeActivity adjoeActivity = (AdjoeActivity) this.a.get();
            if (adjoeActivity == null || adjoeActivity.isFinishing() || adjoeActivity.isDestroyed()) {
                return null;
            }
            return adjoeActivity;
        } catch (Throwable th) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Error in retrieving AdjoeActivity");
            logWarn.withTag(d);
            logWarn.withError(th);
            logWarn.log();
            return null;
        }
    }

    public static Unit a(String str, long j, String str2, String str3, Context context) {
        Lazy lazy = e7.a;
        JoeLogger.Log logDebug = ((JoeLogger) lazy.getValue()).debug("Registering partner app install click");
        logDebug.withData(io.adjoe.sdk.internal.o.a("partnerAppPackage", str, "time", Long.valueOf(j), "clickUUID", str2, "viewUUID", str3));
        LogTag logTag = d;
        logDebug.withTag(logTag);
        logDebug.log();
        td tdVar = fe.b;
        g7 g7VarC = tdVar.a(context).c(str);
        if (g7VarC == null) {
            g7VarC = new g7();
            g7VarC.a = str;
            g7VarC.c = "offerwall";
            JoeLogger.Log logWarn = ((JoeLogger) lazy.getValue()).warn("Phone has no information about this partner app campaign. This will cause the reward notification to show null as app name.");
            logWarn.withTag(logTag);
            logWarn.withData(io.adjoe.sdk.internal.o.a("partnerAppPackage", str));
            logWarn.log();
        }
        g7VarC.d = j;
        if (str2 != null && !str2.equals(AdError.UNDEFINED_DOMAIN) && !str2.equals("null")) {
            g7VarC.f = str2;
        }
        if (str3 != null && !str3.equals(AdError.UNDEFINED_DOMAIN) && !str3.equals("null")) {
            g7VarC.g = str3;
        }
        tdVar.a(context).b(Collections.singletonList(g7VarC));
        return null;
    }

    public static le a(Context context) {
        try {
            n6 n6Var = (n6) ((te) z3.P.getValue()).a.get();
            if (n6Var != null) {
                return n6Var.a().a;
            }
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Problem while calling the SentryDataProvider."), new LogTag[]{d}, e);
        }
        try {
            return ne.a(context);
        } catch (Exception e2) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Problem while calling the fallbackGetSentryDataProvider."), new LogTag[]{d}, e2);
            return null;
        }
    }

    public final Unit a(Context context, String str, String str2) {
        g7 g7VarC = fe.b.a(context).c(str);
        if (g7VarC == null) {
            return null;
        }
        onClickInstall(str2, str, g7VarC.f3052i, g7VarC.f, g7VarC.l);
        return null;
    }

    public final int a(int i2, Notification notification) {
        AdjoeActivity adjoeActivityA = a();
        if (adjoeActivityA == null) {
            return -1;
        }
        try {
            new y87(adjoeActivityA).f(null, i2, notification);
            return i2;
        } catch (Throwable th) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Pokemon");
            logWarn.withTag(d);
            logWarn.withError(th);
            logWarn.log();
            return -1;
        }
    }

    public static void a(Intent intent, String str) {
        JSONArray jSONArray;
        try {
            if (str == null) {
                return;
            }
            try {
                jSONArray = new JSONArray(str);
            } catch (JSONException e) {
                JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("Cannot add extras from JSON array");
                logError.withTag(d);
                logError.withData(io.adjoe.sdk.internal.o.a(HandleInvocationsFromAdViewer.KEY_EXTRAS, str));
                logError.withError(e);
                logError.log();
                jSONArray = null;
            }
            if (jSONArray != null) {
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    try {
                        JSONObject jSONObject = jSONArray.getJSONObject(i2);
                        String next = jSONObject.keys().next();
                        try {
                            intent.putExtra(next, jSONObject.getString(next));
                        } catch (JSONException e2) {
                            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Could not read extra");
                            logWarn.withTag(d);
                            logWarn.withError(e2);
                            logWarn.withData(io.adjoe.sdk.internal.o.a(TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, Integer.valueOf(i2), "extra", jSONObject));
                            logWarn.log();
                        }
                    } catch (JSONException e3) {
                        JoeLogger.Log logError2 = ((JoeLogger) e7.a.getValue()).error("Expected a JSON object at [index] in extras, got [extra] instead");
                        logError2.withTag(d);
                        logError2.withData(io.adjoe.sdk.internal.o.a(TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, Integer.valueOf(i2), "extra", jSONArray.opt(i2)));
                        logError2.withError(e3);
                        logError2.log();
                    }
                }
            }
        } catch (Throwable th) {
            JoeLogger.Log logWarn2 = ((JoeLogger) e7.a.getValue()).warn("Pokemon");
            logWarn2.withTag(d);
            logWarn2.withError(th);
            logWarn2.log();
        }
    }

    public static long[] a(String str) {
        JSONArray jSONArray;
        if (str != null) {
            try {
                jSONArray = new JSONArray(str);
            } catch (JSONException e) {
                JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("Cannot parse vibrate pattern as a JSON array");
                logError.withData(io.adjoe.sdk.internal.o.a("vibratePatternString", str));
                logError.withTag(d);
                logError.withError(e);
                logError.log();
                jSONArray = null;
            }
            if (jSONArray != null) {
                long[] jArr = new long[jSONArray.length()];
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    try {
                        jArr[i2] = jSONArray.getLong(i2);
                    } catch (JSONException e2) {
                        JoeLogger.Log logError2 = ((JoeLogger) e7.a.getValue()).error("Cannot parse JSON vibrate pattern");
                        logError2.withData(io.adjoe.sdk.internal.o.a("jsonVibratePattern", jSONArray));
                        logError2.withTag(d);
                        logError2.withError(e2);
                        logError2.log();
                    }
                }
                return jArr;
            }
        }
        return new long[0];
    }
}
