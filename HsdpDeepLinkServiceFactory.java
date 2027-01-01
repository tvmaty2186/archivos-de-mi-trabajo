package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.playcore_hsdp.zzj;
import defpackage.bhc;
import defpackage.do5;
import defpackage.eg0;
import defpackage.fl4;
import defpackage.scc;
import defpackage.z51;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@Keep
public final class HsdpDeepLinkServiceFactory {
    private static final String HPOA_SERVICE_CLASS_NAME = "com.google.android.finsky.inlinedetails.hpoa.service.HpoaService";
    private static final String HPOA_SERVICE_CLASS_NAME_FOR_TESTING = "com.google.android.play.core.hsdp.testapp.FakeHpoaService";
    private static final String HSDP_SERVICE_CLASS_NAME = "com.google.android.finsky.inlinedetails.hsdp.service.HsdpService";

    private HsdpDeepLinkServiceFactory() {
    }

    @NonNull
    @Keep
    public static fl4 create(@NonNull Context context) {
        return createInternal(context, false, true);
    }

    private static Intent createHpoaServiceIntent(Context context, boolean z) {
        return z ? new Intent().setClassName(context.getPackageName(), HPOA_SERVICE_CLASS_NAME_FOR_TESTING) : new Intent().setClassName("com.android.vending", HPOA_SERVICE_CLASS_NAME);
    }

    public static Intent createHsdpServiceIntent() {
        return new Intent().setClassName("com.android.vending", HSDP_SERVICE_CLASS_NAME);
    }

    private static fl4 createInternal(Context context, boolean z, boolean z2) {
        if (!z2 && !(context instanceof Activity)) {
            zg0.p("Context must be an Activity when using activity-based HSDP.");
            return null;
        }
        if (!z || (context instanceof Activity)) {
            boolean z3 = ActivityManager.isRunningInTestHarness() || (Build.VERSION.SDK_INT >= 29 && ActivityManager.isRunningInUserTestHarness());
            return new do5(context, zzj.zza(new eg0(context, z3)), zzj.zza(new z51(context, false)), z3, z2, z);
        }
        zg0.p("Context must be an Activity when enabling loading panel.");
        return null;
    }

    public static /* synthetic */ scc lambda$createInternal$0(Context context, boolean z) {
        return new bhc((Activity) context, createHpoaServiceIntent(context, z));
    }

    @NonNull
    @Keep
    public static fl4 create(@NonNull Activity activity, boolean z) {
        return create(activity, z, false);
    }

    @NonNull
    @Keep
    public static fl4 create(@NonNull Activity activity, boolean z, boolean z2) {
        return createInternal(activity, z, z2);
    }

    @NonNull
    @Keep
    public static fl4 create(@NonNull Activity activity) {
        return create(activity, false);
    }
}
