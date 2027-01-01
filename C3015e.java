package io.adjoe.foundation;

import androidx.credentials.exceptions.GetCredentialException;
import defpackage.cc8;
import defpackage.iw1;
import defpackage.x3;
import defpackage.x74;
import kotlin.Unit;

/* JADX INFO: renamed from: io.adjoe.foundation.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3015e implements iw1 {
    public final /* synthetic */ I a;
    public final /* synthetic */ J b;

    public C3015e(I i2, J j) {
        this.a = i2;
        this.b = j;
    }

    @Override // defpackage.iw1
    public final void onError(Object obj) {
        GetCredentialException getCredentialException = (GetCredentialException) obj;
        getCredentialException.getClass();
        this.a.invoke(new Exception("Credential fetch failed.", getCredentialException));
    }

    @Override // defpackage.iw1
    public final void onResult(Object obj) {
        String str;
        x74 x74Var = (x74) obj;
        x74Var.getClass();
        x3 x3Var = x74Var.a;
        Unit unit = null;
        cc8 cc8Var = x3Var instanceof cc8 ? (cc8) x3Var : null;
        if (cc8Var != null && (str = cc8Var.c) != null) {
            this.b.invoke(str);
            unit = Unit.a;
        }
        if (unit == null) {
            this.a.invoke(new IllegalStateException("Incorrect response type received for get credential request."));
        }
    }
}
