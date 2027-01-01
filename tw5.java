package defpackage;

import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class tw5 implements jc7 {
    public final ppb a;
    public boolean b = false;

    public tw5(x8c x8cVar, ppb ppbVar) {
        this.a = ppbVar;
    }

    @Override // defpackage.jc7
    public final void onChanged(Object obj) {
        this.b = true;
        SignInHubActivity signInHubActivity = (SignInHubActivity) this.a.a;
        signInHubActivity.setResult(signInHubActivity.A, signInHubActivity.B);
        signInHubActivity.finish();
    }

    public final String toString() {
        return this.a.toString();
    }
}
