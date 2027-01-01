package com.google.firebase;

import android.content.Context;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import com.tiktok.open.sdk.auth.BuildConfig;
import defpackage.af2;
import defpackage.ak1;
import defpackage.bk1;
import defpackage.f90;
import defpackage.fi4;
import defpackage.g82;
import defpackage.gc2;
import defpackage.gi4;
import defpackage.go3;
import defpackage.hb0;
import defpackage.hi4;
import defpackage.i82;
import defpackage.m53;
import defpackage.o52;
import defpackage.tm5;
import defpackage.xd8;
import defpackage.xz8;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        String str;
        ArrayList arrayList = new ArrayList();
        ak1 ak1VarB = bk1.b(gc2.class);
        ak1VarB.a(new af2(2, 0, f90.class));
        ak1VarB.f = new o52(8);
        arrayList.add(ak1VarB.b());
        xd8 xd8Var = new xd8(hb0.class, Executor.class);
        ak1 ak1Var = new ak1(i82.class, new Class[]{gi4.class, hi4.class});
        ak1Var.a(af2.b(Context.class));
        ak1Var.a(af2.b(go3.class));
        ak1Var.a(new af2(2, 0, fi4.class));
        ak1Var.a(new af2(1, 1, gc2.class));
        ak1Var.a(new af2(xd8Var, 1, 0));
        ak1Var.f = new g82(xd8Var, 0);
        arrayList.add(ak1Var.b());
        arrayList.add(xz8.v("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(xz8.v("fire-core", "21.0.0"));
        arrayList.add(xz8.v("device-name", a(Build.PRODUCT)));
        arrayList.add(xz8.v("device-model", a(Build.DEVICE)));
        arrayList.add(xz8.v("device-brand", a(Build.BRAND)));
        arrayList.add(xz8.C("android-target-sdk", new m53(26)));
        arrayList.add(xz8.C("android-min-sdk", new m53(27)));
        arrayList.add(xz8.C("android-platform", new m53(28)));
        arrayList.add(xz8.C("android-installer", new m53(29)));
        try {
            tm5.c.getClass();
            str = BuildConfig.AUTH_SDK_VERSION;
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(xz8.v("kotlin", str));
        }
        return arrayList;
    }
}
