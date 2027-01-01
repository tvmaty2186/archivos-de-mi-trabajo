package io.adjoe.foundation;

import androidx.credentials.exceptions.CreateCredentialException;
import defpackage.iw1;
import defpackage.rv1;
import defpackage.zv1;
import kotlin.Unit;

/* JADX INFO: renamed from: io.adjoe.foundation.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3013d implements iw1 {
    public final /* synthetic */ H a;
    public final /* synthetic */ J b;

    public C3013d(H h2, J j) {
        this.a = h2;
        this.b = j;
    }

    @Override // defpackage.iw1
    public final void onError(Object obj) {
        CreateCredentialException createCredentialException = (CreateCredentialException) obj;
        createCredentialException.getClass();
        this.a.invoke(new Exception("Credential creation failed.", createCredentialException));
    }

    @Override // defpackage.iw1
    public final void onResult(Object obj) {
        String str;
        rv1 rv1Var = (rv1) obj;
        rv1Var.getClass();
        Unit unit = null;
        zv1 zv1Var = rv1Var instanceof zv1 ? (zv1) rv1Var : null;
        if (zv1Var != null && (str = zv1Var.a) != null) {
            this.b.invoke(str);
            unit = Unit.a;
        }
        if (unit == null) {
            this.a.invoke(new IllegalStateException("Incorrect response type received for credential creation request."));
        }
    }
}
