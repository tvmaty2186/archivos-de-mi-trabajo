package io.bidmachine;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import defpackage.qp5;
import defpackage.st0;
import defpackage.x20;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class BuildInfo {

    @Nullable
    private static volatile BuildInfo instance;

    @NonNull
    private final qp5 isDebuggable;

    @Nullable
    private volatile String sha1Signature = null;

    @Nullable
    private volatile String sha256Signature = null;

    private BuildInfo(@NonNull Context context) {
        this.isDebuggable = new qp5(new st0(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$new$0(Context context) {
        return Boolean.valueOf((context.getApplicationInfo().flags & 2) != 0);
    }

    @NonNull
    public static BuildInfo obtain(@NonNull Context context) {
        BuildInfo buildInfo;
        BuildInfo buildInfo2 = instance;
        if (buildInfo2 != null) {
            return buildInfo2;
        }
        synchronized (BuildInfo.class) {
            try {
                buildInfo = instance;
                if (buildInfo == null) {
                    buildInfo = new BuildInfo(context.getApplicationContext());
                    instance = buildInfo;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return buildInfo;
    }

    @Nullable
    public String getSha1Signature(@NonNull Context context) {
        String str = this.sha1Signature;
        if (str != null) {
            return str;
        }
        String strW = x20.w(context, AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
        this.sha1Signature = strW;
        return strW;
    }

    @Nullable
    public String getSha256Signature(@NonNull Context context) {
        String str = this.sha256Signature;
        if (str != null) {
            return str;
        }
        String strW = x20.w(context, "SHA-256");
        this.sha256Signature = strW;
        return strW;
    }

    public boolean isDebuggable() {
        return ((Boolean) this.isDebuggable.get()).booleanValue();
    }
}
