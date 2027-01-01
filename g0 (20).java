package com.facebook.login;

import android.content.Context;
import android.content.Intent;
import com.facebook.FacebookException;
import com.facebook.internal.CallbackManagerImpl$RequestCodeOffset;
import defpackage.z9;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class g0 extends z9 {
    public com.facebook.v a = null;
    public final String b;
    public final /* synthetic */ i0 c;

    public g0(i0 i0Var, String str) {
        this.c = i0Var;
        this.b = str;
    }

    @Override // defpackage.z9
    public final Intent a(Context context, Object obj) {
        Collection collection = (Collection) obj;
        collection.getClass();
        LoginClient.Request requestA = this.c.a(new j(collection));
        String str = this.b;
        if (str != null) {
            requestA.setAuthId(str);
        }
        i0.e(context, requestA);
        Intent intentB = i0.b(requestA);
        if (com.facebook.j0.a().getPackageManager().resolveActivity(intentB, 0) != null) {
            return intentB;
        }
        FacebookException facebookException = new FacebookException("Log in attempt failed: FacebookActivity could not be started. Please make sure you added FacebookActivity to the AndroidManifest.");
        i0.c(context, LoginClient.Result.Code.ERROR, null, facebookException, false, requestA);
        throw facebookException;
    }

    @Override // defpackage.z9
    public final Object c(int i2, Intent intent) {
        this.c.f(i2, intent, null);
        int requestCode = CallbackManagerImpl$RequestCodeOffset.Login.toRequestCode();
        com.facebook.v vVar = this.a;
        if (vVar != null) {
            ((com.facebook.internal.h) vVar).a(requestCode, i2, intent);
        }
        return new com.facebook.u(requestCode, i2, intent);
    }
}
