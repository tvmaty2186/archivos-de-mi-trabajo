package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzed;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.a1a;
import defpackage.a4a;
import defpackage.af2;
import defpackage.ak1;
import defpackage.b4a;
import defpackage.bk1;
import defpackage.go3;
import defpackage.ok1;
import defpackage.uj;
import defpackage.vj;
import defpackage.wn2;
import defpackage.xz8;
import defpackage.yb3;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Keep
@KeepForSdk
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    public static uj lambda$getComponents$0(ok1 ok1Var) {
        go3 go3Var = (go3) ok1Var.a(go3.class);
        Context context = (Context) ok1Var.a(Context.class);
        a1a a1aVar = (a1a) ok1Var.a(a1a.class);
        Preconditions.checkNotNull(go3Var);
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(a1aVar);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (vj.c == null) {
            synchronized (vj.class) {
                try {
                    if (vj.c == null) {
                        Bundle bundle = new Bundle(1);
                        go3Var.a();
                        if ("[DEFAULT]".equals(go3Var.b)) {
                            ((yb3) a1aVar).a(new wn2(3), new b4a());
                            bundle.putBoolean("dataCollectionDefaultEnabled", go3Var.g());
                        }
                        vj.c = new vj(zzed.zza(context, (String) null, (String) null, (String) null, bundle).zzb());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return vj.c;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    @Keep
    @SuppressLint({"MissingPermission"})
    @KeepForSdk
    public List<bk1> getComponents() {
        ak1 ak1VarB = bk1.b(uj.class);
        ak1VarB.a(af2.b(go3.class));
        ak1VarB.a(af2.b(Context.class));
        ak1VarB.a(af2.b(a1a.class));
        ak1VarB.f = new a4a(10);
        ak1VarB.c(2);
        return Arrays.asList(ak1VarB.b(), xz8.v("fire-analytics", "22.2.0"));
    }
}
