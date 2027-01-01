package com.facebook;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.internal.g1;
import com.facebook.internal.z0;
import com.facebook.login.CustomTabLoginMethodHandler;
import com.facebook.login.LoginTargetApp;
import defpackage.dz1;
import defpackage.kc1;
import defpackage.st1;
import defpackage.xy1;
import defpackage.yy1;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/CustomTabMainActivity;", "Landroid/app/Activity;", "<init>", "()V", "facebook-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CustomTabMainActivity extends Activity {
    public static final /* synthetic */ int c = 0;
    public boolean a = true;
    public CustomTabMainActivity$onCreate$redirectReceiver$1 b;

    public final void a(int i2, Intent intent) {
        Bundle bundle;
        CustomTabMainActivity$onCreate$redirectReceiver$1 customTabMainActivity$onCreate$redirectReceiver$1 = this.b;
        if (customTabMainActivity$onCreate$redirectReceiver$1 != null) {
            kc1.c(this).i(customTabMainActivity$onCreate$redirectReceiver$1);
        }
        if (intent != null) {
            String stringExtra = intent.getStringExtra("CustomTabMainActivity.extra_url");
            if (stringExtra != null) {
                Uri uri = Uri.parse(stringExtra);
                bundle = g1.E(uri.getQuery());
                bundle.putAll(g1.E(uri.getFragment()));
            } else {
                bundle = new Bundle();
            }
            Intent intent2 = getIntent();
            intent2.getClass();
            Intent intentF = z0.f(intent2, bundle, null);
            if (intentF != null) {
                intent = intentF;
            }
            setResult(i2, intent);
        } else {
            Intent intent3 = getIntent();
            intent3.getClass();
            setResult(i2, z0.f(intent3, null, null));
        }
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11, types: [android.content.BroadcastReceiver, com.facebook.CustomTabMainActivity$onCreate$redirectReceiver$1] */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        LoginTargetApp loginTargetApp;
        q qVar;
        boolean z;
        Uri uriA;
        super.onCreate(bundle);
        if ("CustomTabActivity.action_customTabRedirect".equals(getIntent().getAction())) {
            setResult(0);
            finish();
            return;
        }
        if (bundle != null || (stringExtra = getIntent().getStringExtra("CustomTabMainActivity.extra_action")) == null) {
            return;
        }
        Bundle bundleExtra = getIntent().getBundleExtra("CustomTabMainActivity.extra_params");
        String stringExtra2 = getIntent().getStringExtra("CustomTabMainActivity.extra_chromePackage");
        com.facebook.login.l0 l0Var = LoginTargetApp.Companion;
        String stringExtra3 = getIntent().getStringExtra("CustomTabMainActivity.extra_targetApp");
        l0Var.getClass();
        LoginTargetApp[] loginTargetAppArrValues = LoginTargetApp.values();
        int length = loginTargetAppArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                loginTargetApp = LoginTargetApp.FACEBOOK;
                break;
            }
            loginTargetApp = loginTargetAppArrValues[i2];
            if (Intrinsics.b(loginTargetApp.getTargetApp(), stringExtra3)) {
                break;
            } else {
                i2++;
            }
        }
        if (w.$EnumSwitchMapping$0[loginTargetApp.ordinal()] == 1) {
            qVar = new com.facebook.internal.q0(stringExtra, bundleExtra);
            if (bundleExtra == null) {
                bundleExtra = new Bundle();
            }
            if (stringExtra.equals(CustomTabLoginMethodHandler.OAUTH_DIALOG)) {
                uriA = g1.a(bundleExtra, com.facebook.appevents.g.g(), "oauth/authorize");
            } else {
                uriA = g1.a(bundleExtra, com.facebook.appevents.g.g(), j0.e() + "/dialog/" + stringExtra);
            }
            if (!st1.a.contains(qVar)) {
                try {
                    qVar.a = uriA;
                } catch (Throwable th) {
                    st1.a(qVar, th);
                }
            }
        } else {
            qVar = new q(stringExtra, bundleExtra);
        }
        if (st1.a.contains(qVar)) {
            z = false;
        } else {
            try {
                ReentrantLock reentrantLock = com.facebook.login.c.d;
                reentrantLock.lock();
                dz1 dz1Var = com.facebook.login.c.c;
                com.facebook.login.c.c = null;
                reentrantLock.unlock();
                yy1 yy1VarA = new xy1(dz1Var).a();
                yy1VarA.a.setPackage(stringExtra2);
                try {
                    yy1VarA.a(this, (Uri) qVar.a);
                    z = true;
                } catch (ActivityNotFoundException unused) {
                    z = false;
                }
            } catch (Throwable th2) {
                st1.a(qVar, th2);
            }
        }
        this.a = false;
        if (!z) {
            setResult(0, getIntent().putExtra("CustomTabMainActivity.no_activity_exception", true));
            finish();
        } else {
            ?? r11 = new BroadcastReceiver() { // from class: com.facebook.CustomTabMainActivity$onCreate$redirectReceiver$1
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    context.getClass();
                    intent.getClass();
                    CustomTabMainActivity customTabMainActivity = this.a;
                    Intent intent2 = new Intent(customTabMainActivity, (Class<?>) CustomTabMainActivity.class);
                    int i3 = CustomTabMainActivity.c;
                    intent2.setAction("CustomTabMainActivity.action_refresh");
                    intent2.putExtra("CustomTabMainActivity.extra_url", intent.getStringExtra("CustomTabMainActivity.extra_url"));
                    intent2.addFlags(603979776);
                    customTabMainActivity.startActivity(intent2);
                }
            };
            this.b = r11;
            kc1.c(this).e(r11, new IntentFilter("CustomTabActivity.action_customTabRedirect"));
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        if ("CustomTabMainActivity.action_refresh".equals(intent.getAction())) {
            kc1.c(this).h(new Intent("CustomTabActivity.action_destroy"));
            a(-1, intent);
        } else if ("CustomTabActivity.action_customTabRedirect".equals(intent.getAction())) {
            a(-1, intent);
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.a) {
            a(0, null);
        }
        this.a = true;
    }
}
