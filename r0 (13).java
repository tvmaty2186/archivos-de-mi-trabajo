package com.facebook.internal;

import com.android.installreferrer.api.InstallReferrerClient;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class r0 {
    public static final void a(com.facebook.l lVar) {
        if (com.facebook.j0.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("is_referrer_updated", false)) {
            return;
        }
        InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(com.facebook.j0.a()).build();
        try {
            installReferrerClientBuild.startConnection(new com.facebook.q(installReferrerClientBuild, lVar));
        } catch (Exception unused) {
        }
    }
}
