package io.adjoe.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import com.tapjoy.TJKeyValueStorageKt;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/adjoe/utils/ManifestReader;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", TJKeyValueStorageKt.KEY, com.unity3d.ads.BuildConfig.FLAVOR, "readString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "readBoolean", "(Ljava/lang/String;Z)Z", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ManifestReader {
    public final Context a;
    public final Lazy b;

    public ManifestReader(@NotNull Context context) {
        context.getClass();
        this.a = context;
        this.b = a.b(new Function0<Bundle>() { // from class: io.adjoe.utils.ManifestReader$bundle$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final Bundle invoke() {
                return ManifestReader.access$getManifestMetaData(this.a);
            }
        });
    }

    public static final Bundle access$getManifestMetaData(ManifestReader manifestReader) {
        manifestReader.getClass();
        try {
            int i2 = Build.VERSION.SDK_INT;
            Context context = manifestReader.a;
            return (i2 >= 33 ? context.getPackageManager().getApplicationInfo(manifestReader.a.getPackageName(), PackageManager.ApplicationInfoFlags.of(128L)) : context.getPackageManager().getApplicationInfo(manifestReader.a.getPackageName(), 128)).metaData;
        } catch (Exception unused) {
            return null;
        }
    }

    public static /* synthetic */ boolean readBoolean$default(ManifestReader manifestReader, String str, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return manifestReader.readBoolean(str, z);
    }

    public static /* synthetic */ String readString$default(ManifestReader manifestReader, String str, String str2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        return manifestReader.readString(str, str2);
    }

    public final boolean readBoolean(@NotNull String key, boolean z) {
        key.getClass();
        Bundle bundle = (Bundle) this.b.getValue();
        return bundle != null ? bundle.getBoolean(key, z) : z;
    }

    @Nullable
    public final String readString(@NotNull String key, @Nullable String str) {
        key.getClass();
        Bundle bundle = (Bundle) this.b.getValue();
        if (bundle != null) {
            return bundle.getString(key, str);
        }
        return null;
    }
}
