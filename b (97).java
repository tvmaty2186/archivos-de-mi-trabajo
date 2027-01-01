package androidx.credentials;

import android.content.Context;
import android.credentials.ClearCredentialStateRequest;
import android.credentials.CreateCredentialRequest;
import android.credentials.CredentialManager;
import android.credentials.CredentialOption;
import android.credentials.GetCredentialRequest;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.util.Log;
import androidx.credentials.exceptions.ClearCredentialUnsupportedException;
import androidx.credentials.exceptions.CreateCredentialUnsupportedException;
import androidx.credentials.exceptions.GetCredentialUnsupportedException;
import com.newleaf.app.android.victor.R;
import defpackage.iw1;
import defpackage.j8c;
import defpackage.kw1;
import defpackage.lw1;
import defpackage.mw1;
import defpackage.q81;
import defpackage.qv1;
import defpackage.w74;
import defpackage.wt9;
import defpackage.yv1;
import io.adjoe.foundation.C3013d;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements lw1 {
    public final CredentialManager a;

    public b(Context context) {
        context.getClass();
        this.a = (CredentialManager) context.getSystemService("credential");
    }

    @Override // defpackage.lw1
    public final boolean isAvailableOnDevice() {
        return Build.VERSION.SDK_INT >= 34 && this.a != null;
    }

    @Override // defpackage.lw1
    public final void onClearCredential(q81 q81Var, CancellationSignal cancellationSignal, Executor executor, final iw1 iw1Var) {
        Log.i("CredManProvService", "In CredentialProviderFrameworkImpl onClearCredential");
        Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.credentials.CredentialProviderFrameworkImpl$onClearCredential$1
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m118invoke() {
                iw1Var.onError(new ClearCredentialUnsupportedException("Your device doesn't support credential manager"));
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m118invoke();
                return Unit.a;
            }
        };
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            function0.invoke();
            return;
        }
        mw1 mw1Var = new mw1((wt9) iw1Var);
        credentialManager.getClass();
        credentialManager.clearCredentialState(new ClearCredentialStateRequest(new Bundle()), cancellationSignal, executor, mw1Var);
    }

    @Override // defpackage.lw1
    public final void onCreateCredential(Context context, qv1 qv1Var, CancellationSignal cancellationSignal, Executor executor, final iw1 iw1Var) {
        context.getClass();
        executor.getClass();
        Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.credentials.CredentialProviderFrameworkImpl$onCreateCredential$1
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m119invoke() {
                iw1Var.onError(new CreateCredentialUnsupportedException("Your device doesn't support credential manager"));
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m119invoke();
                return Unit.a;
            }
        };
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            function0.invoke();
            return;
        }
        mw1 mw1Var = new mw1((C3013d) iw1Var, (yv1) qv1Var, this);
        credentialManager.getClass();
        Bundle bundle = qv1Var.a;
        j8c j8cVar = qv1Var.c;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_ID", (CharSequence) j8cVar.a);
        CharSequence charSequence = (CharSequence) j8cVar.b;
        if (!TextUtils.isEmpty(charSequence)) {
            bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME", charSequence);
        }
        if (!TextUtils.isEmpty(null)) {
            bundle2.putString("androidx.credentials.BUNDLE_KEY_DEFAULT_PROVIDER", null);
        }
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(context, R.drawable.ic_passkey));
        bundle.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundle2);
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = new CreateCredentialRequest.Builder("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle, qv1Var.b).setIsSystemProviderRequired(false).setAlwaysSendAppInfoToProvider(true);
        alwaysSendAppInfoToProvider.getClass();
        CreateCredentialRequest createCredentialRequestBuild = alwaysSendAppInfoToProvider.build();
        createCredentialRequestBuild.getClass();
        credentialManager.createCredential(context, createCredentialRequestBuild, cancellationSignal, executor, mw1Var);
    }

    @Override // defpackage.lw1
    public final void onGetCredential(Context context, w74 w74Var, CancellationSignal cancellationSignal, Executor executor, final iw1 iw1Var) {
        context.getClass();
        executor.getClass();
        Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.credentials.CredentialProviderFrameworkImpl$onGetCredential$2
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m120invoke() {
                iw1Var.onError(new GetCredentialUnsupportedException("Your device doesn't support credential manager"));
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m120invoke();
                return Unit.a;
            }
        };
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            function0.invoke();
            return;
        }
        mw1 mw1Var = new mw1(iw1Var, this);
        credentialManager.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false);
        bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builder = new GetCredentialRequest.Builder(bundle);
        for (kw1 kw1Var : w74Var.a) {
            builder.addCredentialOption(new CredentialOption.Builder(kw1Var.a, kw1Var.b, kw1Var.c).setIsSystemProviderRequired(kw1Var.d).setAllowedProviders(kw1Var.e).build());
        }
        GetCredentialRequest getCredentialRequestBuild = builder.build();
        getCredentialRequestBuild.getClass();
        credentialManager.getCredential(context, getCredentialRequestBuild, cancellationSignal, executor, mw1Var);
    }
}
