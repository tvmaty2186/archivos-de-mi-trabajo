package defpackage;

import android.content.Context;
import android.os.Binder;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.RevocationBoundService;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.PendingResults;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.ApiExceptionMapper;
import com.google.android.gms.common.internal.PendingResultUtil;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.common.util.UidVerifier;
import com.google.android.gms.internal.p000authapi.zbb;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class k9c extends zbb {
    public final RevocationBoundService a;

    public k9c(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService");
        this.a = revocationBoundService;
    }

    public final void F() {
        if (UidVerifier.isGooglePlayServicesUid(this.a, Binder.getCallingUid())) {
            return;
        }
        m53.i(ij6.k(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
    }

    @Override // com.google.android.gms.internal.p000authapi.zbb
    public final boolean zba(int i2, Parcel parcel, Parcel parcel2, int i3) throws JSONException {
        PendingResult pendingResultExecute;
        String strD;
        RevocationBoundService revocationBoundService = this.a;
        if (i2 != 1) {
            if (i2 != 2) {
                return false;
            }
            F();
            h9c.G(revocationBoundService).H();
            return true;
        }
        F();
        uw9 uw9VarA = uw9.a(revocationBoundService);
        GoogleSignInAccount googleSignInAccountB = uw9VarA.b();
        GoogleSignInOptions googleSignInOptionsZab = GoogleSignInOptions.DEFAULT_SIGN_IN;
        if (googleSignInAccountB != null) {
            String strD2 = uw9VarA.d("defaultGoogleSignInAccount");
            if (TextUtils.isEmpty(strD2) || (strD = uw9VarA.d(uw9.g("googleSignInOptions", strD2))) == null) {
                googleSignInOptionsZab = null;
            } else {
                try {
                    googleSignInOptionsZab = GoogleSignInOptions.zab(strD);
                } catch (JSONException unused) {
                    googleSignInOptionsZab = null;
                }
            }
        }
        ra4 ra4Var = new ra4(revocationBoundService, t30.a, (GoogleSignInOptions) Preconditions.checkNotNull(googleSignInOptionsZab), new GoogleApi.Settings.Builder().setMapper(new ApiExceptionMapper()).build());
        if (googleSignInAccountB != null) {
            GoogleApiClient googleApiClientAsGoogleApiClient = ra4Var.asGoogleApiClient();
            Context applicationContext = ra4Var.getApplicationContext();
            boolean z = ra4Var.b() == 3;
            g9c.a.d("Revoking access", new Object[0]);
            String strD3 = uw9.a(applicationContext).d("refreshToken");
            g9c.b(applicationContext);
            if (!z) {
                pendingResultExecute = googleApiClientAsGoogleApiClient.execute(new e9c(googleApiClientAsGoogleApiClient));
            } else if (strD3 == null) {
                Logger logger = v8c.c;
                pendingResultExecute = PendingResults.immediateFailedResult(new Status(4), null);
            } else {
                v8c v8cVar = new v8c(strD3);
                new Thread(v8cVar).start();
                pendingResultExecute = v8cVar.b;
            }
            PendingResultUtil.toVoidTask(pendingResultExecute);
        } else {
            ra4Var.signOut();
        }
        return true;
    }
}
