package com.google.firebase.crashlytics.ndk;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.af2;
import defpackage.ak1;
import defpackage.bk1;
import defpackage.bu1;
import defpackage.em3;
import defpackage.ki1;
import defpackage.ko3;
import defpackage.lv1;
import defpackage.sk1;
import defpackage.tr;
import defpackage.xz8;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class CrashlyticsNdkRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ak1 ak1VarB = bk1.b(bu1.class);
        ak1VarB.a = "fire-cls-ndk";
        ak1VarB.a(af2.b(Context.class));
        ak1VarB.f = new sk1(this) { // from class: com.google.firebase.crashlytics.ndk.a
            @Override // defpackage.sk1
            public final Object c(tr trVar) {
                Context context = (Context) trVar.a(Context.class);
                return new ko3(new lv1(context, new JniNativeApi(context), new em3(context)), !(ki1.u(context, "com.google.firebase.crashlytics.unity_version", "string") != 0));
            }
        };
        ak1VarB.c(2);
        return Arrays.asList(ak1VarB.b(), xz8.v("fire-cls-ndk", "19.4.0"));
    }
}
