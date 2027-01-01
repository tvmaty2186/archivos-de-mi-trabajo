package io.bidmachine;

import android.content.Context;
import android.content.SharedPreferences;
import defpackage.g4c;
import defpackage.gf8;
import defpackage.lb0;
import defpackage.rya;
import io.bidmachine.protobuf.sdk.App;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000b\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010¨\u0006\u0011"}, d2 = {"Lio/bidmachine/AppParams;", "", "Lg4c;", "appReleaseParams", "<init>", "(Lg4c;)V", "Landroid/content/Context;", "context", "Lcom/explorestack/protobuf/adcom/Context$App$Builder;", "contextAppBuilder", "", "build", "(Landroid/content/Context;Lcom/explorestack/protobuf/adcom/Context$App$Builder;)V", "Lio/bidmachine/protobuf/sdk/App$Builder;", "appBuilder", "(Landroid/content/Context;Lio/bidmachine/protobuf/sdk/App$Builder;)V", "Lg4c;", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AppParams {

    @NotNull
    private final g4c appReleaseParams;

    public AppParams(@NotNull g4c g4cVar) {
        g4cVar.getClass();
        this.appReleaseParams = g4cVar;
    }

    public final void build(@NotNull Context context, @NotNull App.Builder appBuilder) {
        context.getClass();
        appBuilder.getClass();
        t tVarC = t.c();
        String strF = rya.f(context);
        if (strF != null && strF.length() != 0) {
            appBuilder.setAppVer(strF);
        }
        if (rya.e == null) {
            rya.e = (String) context.getPackageManager().getApplicationLabel(context.getApplicationInfo());
        }
        String str = rya.e;
        if (str != null && str.length() != 0) {
            appBuilder.setAppName(str);
        }
        tVarC.r.fill(appBuilder);
        long j = tVarC.z;
        if (j == 0) {
            SharedPreferences sharedPreferencesA = gf8.a(context);
            long jG = gf8.G(sharedPreferencesA, "first_app_launch_ms", 0L);
            if (jG == 0) {
                jG = System.currentTimeMillis();
                gf8.K(sharedPreferencesA, "first_app_launch_ms", Long.valueOf(jG));
            }
            j = jG;
            tVarC.z = j;
        }
        if (j > 0) {
            appBuilder.setFirstLaunchTime(lb0.M(j));
        }
        long jG2 = gf8.G(gf8.a(context), "sdk_install_time", 0L);
        if (jG2 > 0) {
            appBuilder.setSdkInstallTime(lb0.M(jG2));
        }
        this.appReleaseParams.getClass();
        appBuilder.setRelease(g4c.a(context));
    }

    public final void build(@NotNull Context context, @NotNull com.explorestack.protobuf.adcom.Context.App.Builder contextAppBuilder) {
        context.getClass();
        contextAppBuilder.getClass();
        String packageName = context.getPackageName();
        if (packageName != null && packageName.length() != 0) {
            contextAppBuilder.setBundle(packageName);
        }
        String strF = rya.f(context);
        if (strF != null && strF.length() != 0) {
            contextAppBuilder.setVer(strF);
        }
        if (rya.e == null) {
            rya.e = (String) context.getPackageManager().getApplicationLabel(context.getApplicationInfo());
        }
        String str = rya.e;
        if (str != null && str.length() != 0) {
            contextAppBuilder.setName(str);
        }
        this.appReleaseParams.getClass();
        contextAppBuilder.setRelease(g4c.a(context));
    }
}
