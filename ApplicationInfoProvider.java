package io.adjoe.utils;

import android.content.Context;
import android.os.Build;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lio/adjoe/utils/ApplicationInfoProvider;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, "getVersionName", "(Ljava/lang/String;)Ljava/lang/String;", "getCurrentPackageName", "()Ljava/lang/String;", "", "getVersionCode", "(Ljava/lang/String;)Ljava/lang/Long;", "utils_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ApplicationInfoProvider {
    public final Context a;

    public ApplicationInfoProvider(Context context) {
        context.getClass();
        this.a = context;
    }

    public static /* synthetic */ Long getVersionCode$default(ApplicationInfoProvider applicationInfoProvider, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = applicationInfoProvider.a.getPackageName();
            str.getClass();
        }
        return applicationInfoProvider.getVersionCode(str);
    }

    public static /* synthetic */ String getVersionName$default(ApplicationInfoProvider applicationInfoProvider, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = applicationInfoProvider.a.getPackageName();
            str.getClass();
        }
        return applicationInfoProvider.getVersionName(str);
    }

    public final String getCurrentPackageName() {
        String packageName = this.a.getPackageName();
        packageName.getClass();
        return packageName;
    }

    public final Long getVersionCode(String packageName) {
        packageName.getClass();
        try {
            int i2 = Build.VERSION.SDK_INT;
            Context context = this.a;
            return Long.valueOf(i2 >= 28 ? context.getPackageManager().getPackageInfo(packageName, 0).getLongVersionCode() : context.getPackageManager().getPackageInfo(packageName, 0).versionCode);
        } catch (Exception unused) {
            return null;
        }
    }

    public final String getVersionName(String packageName) {
        packageName.getClass();
        try {
            return this.a.getPackageManager().getPackageInfo(packageName, 0).versionName;
        } catch (Exception unused) {
            return null;
        }
    }
}
