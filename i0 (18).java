package com.facebook.login;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookActivity;
import com.facebook.FacebookAuthorizationException;
import com.facebook.FacebookException;
import com.facebook.Profile;
import com.facebook.internal.CallbackManagerImpl$RequestCodeOffset;
import com.facebook.u0;
import com.facebook.v0;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.a2c;
import defpackage.df;
import defpackage.do3;
import defpackage.oz;
import defpackage.py1;
import defpackage.st1;
import defpackage.vy1;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class i0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f0 f924i = new f0();
    public static final Set j = oz.Q(new String[]{"ads_management", "create_event", "rsvp_event"});
    public static volatile i0 k;
    public final SharedPreferences c;
    public String e;
    public boolean f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f925h;
    public LoginBehavior a = LoginBehavior.NATIVE_WITH_FALLBACK;
    public DefaultAudience b = DefaultAudience.FRIENDS;
    public String d = "rerequest";
    public LoginTargetApp g = LoginTargetApp.FACEBOOK;

    static {
        i0.class.toString().getClass();
    }

    public i0() {
        com.facebook.appevents.g.r();
        SharedPreferences sharedPreferences = com.facebook.j0.a().getSharedPreferences("com.facebook.loginManager", 0);
        sharedPreferences.getClass();
        this.c = sharedPreferences;
        if (!com.facebook.j0.m || com.facebook.internal.i.a() == null) {
            return;
        }
        vy1.a(com.facebook.j0.a(), "com.android.chrome", new c());
        Context contextA = com.facebook.j0.a();
        String packageName = com.facebook.j0.a().getPackageName();
        if (packageName == null) {
            return;
        }
        Context applicationContext = contextA.getApplicationContext();
        try {
            vy1.a(applicationContext, packageName, new py1(applicationContext));
        } catch (SecurityException unused) {
        }
    }

    public static Intent b(LoginClient.Request request) {
        Intent intent = new Intent();
        intent.setClass(com.facebook.j0.a(), FacebookActivity.class);
        intent.setAction(request.getLoginBehavior().toString());
        Bundle bundle = new Bundle();
        bundle.putParcelable("request", request);
        intent.putExtra("com.facebook.LoginFragment:Request", bundle);
        return intent;
    }

    public static void c(Context context, LoginClient.Result.Code code, Map map, FacebookException facebookException, boolean z, LoginClient.Request request) {
        c0 c0VarC = h0.a.c(context);
        if (c0VarC == null) {
            return;
        }
        if (request == null) {
            ScheduledExecutorService scheduledExecutorService = c0.d;
            if (st1.a.contains(c0.class)) {
                return;
            }
            try {
                c0VarC.a("fb_mobile_login_complete", "");
                return;
            } catch (Throwable th) {
                st1.a(c0.class, th);
                return;
            }
        }
        HashMap map2 = new HashMap();
        map2.put("try_login_activity", z ? "1" : MBridgeConstans.ENDCARD_URL_TYPE_PL);
        String authId = request.getAuthId();
        String str = request.getIsFamilyLogin() ? "foa_mobile_login_complete" : "fb_mobile_login_complete";
        ScheduledExecutorService scheduledExecutorService2 = c0.d;
        if (st1.a.contains(c0VarC)) {
            return;
        }
        try {
            Bundle bundleB = h0.b(authId);
            if (code != null) {
                bundleB.putString("2_result", code.getLoggingValue());
            }
            if ((facebookException != null ? facebookException.getMessage() : null) != null) {
                bundleB.putString("5_error_message", facebookException.getMessage());
            }
            JSONObject jSONObject = map2.isEmpty() ? null : new JSONObject(map2);
            if (map != null) {
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                try {
                    for (Map.Entry entry : map.entrySet()) {
                        String str2 = (String) entry.getKey();
                        String str3 = (String) entry.getValue();
                        if (str2 != null) {
                            jSONObject.put(str2, str3);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
            if (jSONObject != null) {
                bundleB.putString("6_extras", jSONObject.toString());
            }
            c0VarC.b.c(bundleB, str);
            if (code != LoginClient.Result.Code.SUCCESS || st1.a.contains(c0VarC)) {
                return;
            }
            try {
                c0.d.schedule(new a2c(8, c0VarC, h0.b(authId)), 5L, TimeUnit.SECONDS);
            } catch (Throwable th2) {
                st1.a(c0VarC, th2);
            }
        } catch (Throwable th3) {
            st1.a(c0VarC, th3);
        }
    }

    public static void e(Context context, LoginClient.Request request) {
        c0 c0VarC = h0.a.c(context);
        if (c0VarC != null) {
            String str = request.getIsFamilyLogin() ? "foa_mobile_login_start" : "fb_mobile_login_start";
            if (st1.a.contains(c0VarC)) {
                return;
            }
            try {
                ScheduledExecutorService scheduledExecutorService = c0.d;
                Bundle bundleB = h0.b(request.getAuthId());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("login_behavior", request.getLoginBehavior().toString());
                    LoginClient.Companion.getClass();
                    jSONObject.put("request_code", CallbackManagerImpl$RequestCodeOffset.Login.toRequestCode());
                    jSONObject.put("permissions", TextUtils.join(",", request.getPermissions()));
                    jSONObject.put("default_audience", request.getDefaultAudience().toString());
                    jSONObject.put("isReauthorize", request.getIsRerequest());
                    String str2 = c0VarC.c;
                    if (str2 != null) {
                        jSONObject.put("facebookVersion", str2);
                    }
                    if (request.getLoginTargetApp() != null) {
                        jSONObject.put("target_app", request.getLoginTargetApp().getTargetApp());
                    }
                    bundleB.putString("6_extras", jSONObject.toString());
                } catch (JSONException unused) {
                }
                c0VarC.b.c(bundleB, str);
            } catch (Throwable th) {
                st1.a(c0VarC, th);
            }
        }
    }

    public final LoginClient.Request a(j jVar) {
        String strO = (String) jVar.c;
        CodeChallengeMethod codeChallengeMethod = CodeChallengeMethod.S256;
        try {
            strO = com.facebook.appevents.m.o(strO, codeChallengeMethod);
        } catch (FacebookException unused) {
            codeChallengeMethod = CodeChallengeMethod.PLAIN;
        }
        LoginClient.Request request = new LoginClient.Request(this.a, CollectionsKt.t0((Set) jVar.a), this.b, this.d, com.facebook.j0.b(), do3.d(), this.g, (String) jVar.b, (String) jVar.c, strO, codeChallengeMethod);
        AccessToken.Companion.getClass();
        request.setRerequest(com.facebook.e.f());
        request.setMessengerPageId(this.e);
        request.setResetMessengerState(this.f);
        request.setFamilyLogin(false);
        request.setShouldSkipAccountDeduplication(this.f925h);
        return request;
    }

    public final void d() {
        AccessToken.Companion.getClass();
        com.facebook.m.f.j().d(null, true);
        AuthenticationToken.Companion.getClass();
        com.facebook.p.a(null);
        Profile.Companion.getClass();
        v0.d.k().a(null, true);
        SharedPreferences.Editor editorEdit = this.c.edit();
        editorEdit.putBoolean("express_login_allowed", false);
        editorEdit.apply();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0057  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void f(int i2, Intent intent, df dfVar) {
        LoginClient.Result.Code code;
        boolean z;
        FacebookException facebookException;
        AccessToken accessToken;
        Map<String, String> map;
        LoginClient.Request request;
        AuthenticationToken authenticationToken;
        AuthenticationToken authenticationToken2;
        boolean z2;
        Object obj;
        LoginClient.Result.Code code2 = LoginClient.Result.Code.ERROR;
        k0 k0Var = null;
        if (intent != null) {
            intent.setExtrasClassLoader(LoginClient.Result.class.getClassLoader());
            LoginClient.Result result = (LoginClient.Result) intent.getParcelableExtra("com.facebook.LoginFragment:Result");
            if (result != null) {
                LoginClient.Request request2 = result.request;
                code = result.code;
                if (i2 != -1) {
                    if (i2 != 0) {
                        facebookException = null;
                        authenticationToken2 = null;
                        z2 = false;
                        obj = authenticationToken2;
                    } else {
                        z2 = true;
                        facebookException = null;
                        obj = null;
                        authenticationToken2 = null;
                    }
                } else if (code == LoginClient.Result.Code.SUCCESS) {
                    AccessToken accessToken2 = result.token;
                    authenticationToken2 = result.authenticationToken;
                    z2 = false;
                    obj = accessToken2;
                    facebookException = null;
                } else {
                    facebookException = new FacebookAuthorizationException(result.errorMessage);
                    authenticationToken2 = null;
                    z2 = false;
                    obj = authenticationToken2;
                }
                request = request2;
                z = z2;
                authenticationToken = authenticationToken2;
                map = result.loggingExtras;
                accessToken = obj;
            } else {
                code = code2;
                facebookException = null;
                accessToken = 0;
                map = null;
                request = null;
                authenticationToken = null;
                z = false;
            }
        } else if (i2 == 0) {
            code = LoginClient.Result.Code.CANCEL;
            z = true;
            facebookException = null;
            accessToken = 0;
            map = null;
            request = null;
            authenticationToken = null;
        } else {
            code = code2;
            facebookException = null;
            accessToken = 0;
            map = null;
            request = null;
            authenticationToken = null;
            z = false;
        }
        if (facebookException == null && accessToken == 0 && !z) {
            facebookException = new FacebookException("Unexpected call to LoginManager.onActivityResult");
        }
        FacebookException facebookException2 = facebookException;
        c(null, code, map, facebookException2, true, request);
        if (accessToken != 0) {
            AccessToken.Companion.getClass();
            com.facebook.m.f.j().d(accessToken, true);
            Profile.Companion.getClass();
            u0.a();
        }
        if (authenticationToken != null) {
            AuthenticationToken.Companion.getClass();
            com.facebook.p.a(authenticationToken);
        }
        if (dfVar != null) {
            if (accessToken != 0 && request != null) {
                Set<String> permissions = request.getPermissions();
                LinkedHashSet linkedHashSetS0 = CollectionsKt.s0(CollectionsKt.M(accessToken.getPermissions()));
                if (request.getIsRerequest()) {
                    linkedHashSetS0.retainAll(permissions);
                }
                LinkedHashSet linkedHashSetS1 = CollectionsKt.s0(CollectionsKt.M(permissions));
                linkedHashSetS1.removeAll(linkedHashSetS0);
                k0Var = new k0(accessToken, authenticationToken, linkedHashSetS0, linkedHashSetS1);
            }
            if (z || (k0Var != null && k0Var.c.isEmpty())) {
                dfVar.onCancel();
                return;
            }
            if (facebookException2 != null) {
                dfVar.s(facebookException2);
                return;
            }
            if (accessToken == 0 || k0Var == null) {
                return;
            }
            SharedPreferences.Editor editorEdit = this.c.edit();
            editorEdit.putBoolean("express_login_allowed", true);
            editorEdit.apply();
            dfVar.onSuccess(k0Var);
        }
    }

    public final void g(n0 n0Var, LoginClient.Request request) {
        e(n0Var.c(), request);
        com.facebook.l lVar = com.facebook.internal.h.b;
        CallbackManagerImpl$RequestCodeOffset callbackManagerImpl$RequestCodeOffset = CallbackManagerImpl$RequestCodeOffset.Login;
        lVar.p(callbackManagerImpl$RequestCodeOffset.toRequestCode(), new com.facebook.internal.g() { // from class: com.facebook.login.d0
            @Override // com.facebook.internal.g
            public final boolean a(int i2, Intent intent) {
                this.a.f(i2, intent, null);
                return true;
            }
        });
        Intent intentB = b(request);
        if (com.facebook.j0.a().getPackageManager().resolveActivity(intentB, 0) != null) {
            try {
                LoginClient.Companion.getClass();
                n0Var.startActivityForResult(intentB, callbackManagerImpl$RequestCodeOffset.toRequestCode());
                return;
            } catch (ActivityNotFoundException unused) {
            }
        }
        FacebookException facebookException = new FacebookException("Log in attempt failed: FacebookActivity could not be started. Please make sure you added FacebookActivity to the AndroidManifest.");
        c(n0Var.c(), LoginClient.Result.Code.ERROR, null, facebookException, false, request);
        throw facebookException;
    }
}
