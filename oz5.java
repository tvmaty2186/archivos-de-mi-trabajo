package defpackage;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.AccessToken;
import com.facebook.Profile;
import com.facebook.appevents.k;
import com.facebook.d;
import com.facebook.e;
import com.facebook.internal.h;
import com.facebook.j0;
import com.facebook.login.DefaultAudience;
import com.facebook.login.LoginBehavior;
import com.facebook.login.LoginClient;
import com.facebook.login.LoginTargetApp;
import com.facebook.login.g0;
import com.facebook.login.i0;
import com.facebook.login.j;
import com.facebook.login.widget.LoginButton;
import com.facebook.q;
import com.facebook.u0;
import com.facebook.v;
import com.facebook.y0;
import com.newleaf.app.android.victor.R;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class oz5 implements View.OnClickListener {
    public final /* synthetic */ LoginButton a;

    public oz5(LoginButton loginButton) {
        this.a = loginButton;
    }

    public i0 a() {
        LoginTargetApp loginTargetApp;
        LoginButton loginButton = this.a;
        Set set = st1.a;
        if (set.contains(this)) {
            return null;
        }
        try {
            i0 i0VarA = i0.f924i.a();
            DefaultAudience defaultAudience = loginButton.getDefaultAudience();
            defaultAudience.getClass();
            i0VarA.b = defaultAudience;
            LoginBehavior loginBehavior = loginButton.getLoginBehavior();
            loginBehavior.getClass();
            i0VarA.a = loginBehavior;
            if (set.contains(this)) {
                loginTargetApp = null;
            } else {
                try {
                    loginTargetApp = LoginTargetApp.FACEBOOK;
                } catch (Throwable th) {
                    st1.a(this, th);
                    loginTargetApp = null;
                }
            }
            loginTargetApp.getClass();
            i0VarA.g = loginTargetApp;
            String authType = loginButton.getAuthType();
            authType.getClass();
            i0VarA.d = authType;
            st1.a.contains(this);
            i0VarA.f925h = loginButton.getShouldSkipAccountDeduplication();
            i0VarA.e = loginButton.getMessengerPageId();
            i0VarA.f = loginButton.getResetMessengerState();
            return i0VarA;
        } catch (Throwable th2) {
            st1.a(this, th2);
            return null;
        }
    }

    public final void b() {
        LoginButton loginButton = this.a;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            i0 i0VarA = a();
            ga gaVar = loginButton.x;
            if (gaVar != null) {
                g0 g0Var = (g0) gaVar.d;
                v callbackManager = loginButton.getCallbackManager();
                if (callbackManager == null) {
                    callbackManager = new h();
                }
                g0Var.a = callbackManager;
                gaVar.b(loginButton.getCom.crazymaple.eventtracking.TrackingParamKeys.PROPERTIES java.lang.String().b);
                return;
            }
            if (loginButton.getFragment() != null) {
                Fragment fragment = loginButton.getFragment();
                if (fragment != null) {
                    List list = loginButton.getCom.crazymaple.eventtracking.TrackingParamKeys.PROPERTIES java.lang.String().b;
                    String loggerID = loginButton.getLoggerID();
                    i0VarA.getClass();
                    d dVar = new d();
                    dVar.b = fragment;
                    LoginClient.Request requestA = i0VarA.a(new j(list));
                    if (loggerID != null) {
                        requestA.setAuthId(loggerID);
                    }
                    i0VarA.g(new d(dVar), requestA);
                    return;
                }
                return;
            }
            if (loginButton.getNativeFragment() == null) {
                Activity activity = loginButton.getActivity();
                List list2 = loginButton.getCom.crazymaple.eventtracking.TrackingParamKeys.PROPERTIES java.lang.String().b;
                String loggerID2 = loginButton.getLoggerID();
                i0VarA.getClass();
                activity.getClass();
                LoginClient.Request requestA2 = i0VarA.a(new j(list2));
                if (loggerID2 != null) {
                    requestA2.setAuthId(loggerID2);
                }
                i0VarA.g(new q(activity), requestA2);
                return;
            }
            android.app.Fragment nativeFragment = loginButton.getNativeFragment();
            if (nativeFragment != null) {
                List list3 = loginButton.getCom.crazymaple.eventtracking.TrackingParamKeys.PROPERTIES java.lang.String().b;
                String loggerID3 = loginButton.getLoggerID();
                i0VarA.getClass();
                d dVar2 = new d();
                dVar2.c = nativeFragment;
                LoginClient.Request requestA3 = i0VarA.a(new j(list3));
                if (loggerID3 != null) {
                    requestA3.setAuthId(loggerID3);
                }
                i0VarA.g(new d(dVar2), requestA3);
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final void c(Context context) {
        String string;
        LoginButton loginButton = this.a;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            context.getClass();
            i0 i0VarA = a();
            if (!loginButton.j) {
                i0VarA.d();
                return;
            }
            String string2 = loginButton.getResources().getString(R.string.com_facebook_loginview_log_out_action);
            string2.getClass();
            String string3 = loginButton.getResources().getString(R.string.com_facebook_loginview_cancel_action);
            string3.getClass();
            Profile.Companion.getClass();
            Profile profileB = u0.b();
            if ((profileB != null ? profileB.getName() : null) != null) {
                String string4 = loginButton.getResources().getString(R.string.com_facebook_loginview_logged_in_as);
                string4.getClass();
                string = String.format(string4, Arrays.copyOf(new Object[]{profileB.getName()}, 1));
            } else {
                string = loginButton.getResources().getString(R.string.com_facebook_loginview_logged_in_using_facebook);
                string.getClass();
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setMessage(string).setCancelable(true).setPositiveButton(string2, new nz5(i0VarA, 0)).setNegativeButton(string3, (DialogInterface.OnClickListener) null);
            builder.create().show();
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        LoginButton loginButton = this.a;
        Set set = st1.a;
        if (set.contains(this)) {
            return;
        }
        try {
            view.getClass();
            int i2 = LoginButton.y;
            if (!set.contains(loginButton)) {
                try {
                    View.OnClickListener onClickListener = loginButton.c;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                    }
                } catch (Throwable th) {
                    st1.a(loginButton, th);
                }
            }
            AccessToken.Companion.getClass();
            AccessToken accessTokenD = e.d();
            boolean zF = e.f();
            if (zF) {
                Context context = loginButton.getContext();
                context.getClass();
                c(context);
            } else {
                b();
            }
            k kVar = new k(loginButton.getContext(), (String) null);
            Bundle bundle = new Bundle();
            bundle.putInt("logging_in", accessTokenD != null ? 0 : 1);
            bundle.putInt("access_token_expired", zF ? 1 : 0);
            j0 j0Var = j0.a;
            if (y0.c()) {
                kVar.g(bundle, "fb_login_view_usage");
            }
        } catch (Throwable th2) {
            st1.a(this, th2);
        }
    }
}
