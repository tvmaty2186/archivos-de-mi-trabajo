package com.google.android.gms.auth.api.signin.internal;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import defpackage.ds5;
import defpackage.gr9;
import defpackage.h9c;
import defpackage.j2b;
import defpackage.ppb;
import defpackage.rw5;
import defpackage.sw5;
import defpackage.tw5;
import defpackage.uw9;
import defpackage.vw5;
import defpackage.ww5;
import defpackage.x8c;
import java.lang.reflect.Modifier;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@KeepName
public class SignInHubActivity extends FragmentActivity {
    public static boolean C = false;
    public int A;
    public Intent B;
    public boolean x = false;
    public SignInConfiguration y;
    public boolean z;

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        if (this.x) {
            return;
        }
        setResult(0);
        if (i2 != 40962) {
            return;
        }
        if (intent != null) {
            SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra("signInAccount");
            if (signInAccount != null && signInAccount.zba() != null) {
                GoogleSignInAccount googleSignInAccountZba = signInAccount.zba();
                if (googleSignInAccountZba == null) {
                    Log.e("AuthSignInClient", "Google account is null");
                    w(12500);
                    return;
                }
                h9c h9cVarG = h9c.G(this);
                GoogleSignInOptions googleSignInOptionsZba = this.y.zba();
                synchronized (h9cVarG) {
                    ((uw9) h9cVarG.b).c(googleSignInAccountZba, googleSignInOptionsZba);
                }
                intent.removeExtra("signInAccount");
                intent.putExtra("googleSignInAccount", googleSignInAccountZba);
                this.z = true;
                this.A = i3;
                this.B = intent;
                r();
                return;
            }
            if (intent.hasExtra(ErrorResponseData.JSON_ERROR_CODE)) {
                int intExtra = intent.getIntExtra(ErrorResponseData.JSON_ERROR_CODE, 8);
                if (intExtra == 13) {
                    intExtra = 12501;
                }
                w(intExtra);
                return;
            }
        }
        w(8);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        if (action == null) {
            Log.e("AuthSignInClient", "Null action");
            w(12500);
            return;
        }
        if (action.equals("com.google.android.gms.auth.NO_IMPL")) {
            Log.e("AuthSignInClient", "Action not implemented");
            w(12500);
            return;
        }
        if (!action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") && !action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
            Log.e("AuthSignInClient", "Unknown action: ".concat(String.valueOf(intent.getAction())));
            finish();
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("config");
        if (bundleExtra == null) {
            Log.e("AuthSignInClient", "Activity started with no configuration.");
            setResult(0);
            finish();
            return;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) bundleExtra.getParcelable("config");
        if (signInConfiguration == null) {
            Log.e("AuthSignInClient", "Activity started with invalid configuration.");
            setResult(0);
            finish();
            return;
        }
        this.y = signInConfiguration;
        if (bundle != null) {
            boolean z = bundle.getBoolean("signingInGoogleApiClients");
            this.z = z;
            if (z) {
                this.A = bundle.getInt("signInResultCode");
                Intent intent2 = (Intent) bundle.getParcelable("signInResultData");
                if (intent2 != null) {
                    this.B = intent2;
                    r();
                    return;
                } else {
                    Log.e("AuthSignInClient", "Sign in result data cannot be null");
                    setResult(0);
                    finish();
                    return;
                }
            }
            return;
        }
        if (C) {
            setResult(0);
            w(12502);
            return;
        }
        C = true;
        Intent intent3 = new Intent(action);
        if (action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN")) {
            intent3.setPackage("com.google.android.gms");
        } else {
            intent3.setPackage(getPackageName());
        }
        intent3.putExtra("config", this.y);
        try {
            startActivityForResult(intent3, 40962);
        } catch (ActivityNotFoundException unused) {
            this.x = true;
            w(17);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C = false;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.z);
        if (this.z) {
            bundle.putInt("signInResultCode", this.A);
            bundle.putParcelable("signInResultData", this.B);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void r() {
        rw5 supportLoaderManager = getSupportLoaderManager();
        ppb ppbVar = new ppb(this);
        ww5 ww5Var = (ww5) supportLoaderManager;
        ds5 ds5Var = ww5Var.a;
        vw5 vw5Var = ww5Var.b;
        boolean z = vw5Var.c;
        gr9 gr9Var = vw5Var.b;
        if (z) {
            j2b.h("Called while creating a loader");
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            j2b.h("initLoader must be called on the main thread");
            return;
        }
        sw5 sw5Var = (sw5) gr9Var.c(0);
        if (sw5Var == null) {
            try {
                vw5Var.c = true;
                x8c x8cVar = new x8c(this, GoogleApiClient.getAllClients());
                if (x8c.class.isMemberClass() && !Modifier.isStatic(x8c.class.getModifiers())) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + x8cVar);
                }
                sw5 sw5Var2 = new sw5(x8cVar);
                gr9Var.d(0, sw5Var2);
                vw5Var.c = false;
                tw5 tw5Var = new tw5(sw5Var2.a, ppbVar);
                sw5Var2.observe(ds5Var, tw5Var);
                tw5 tw5Var2 = sw5Var2.c;
                if (tw5Var2 != null) {
                    sw5Var2.removeObserver(tw5Var2);
                }
                sw5Var2.b = ds5Var;
                sw5Var2.c = tw5Var;
            } catch (Throwable th) {
                vw5Var.c = false;
                throw th;
            }
        } else {
            tw5 tw5Var3 = new tw5(sw5Var.a, ppbVar);
            sw5Var.observe(ds5Var, tw5Var3);
            tw5 tw5Var4 = sw5Var.c;
            if (tw5Var4 != null) {
                sw5Var.removeObserver(tw5Var4);
            }
            sw5Var.b = ds5Var;
            sw5Var.c = tw5Var3;
        }
        C = false;
    }

    public final void w(int i2) {
        Status status = new Status(i2);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        C = false;
    }
}
