package defpackage;

import com.tiktok.open.sdk.auth.BuildConfig;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class tm5 implements Comparable {

    @NotNull
    public static final sm5 b = new sm5(null);
    public static final tm5 c = new tm5();
    public final int a = 131840;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        tm5 tm5Var = (tm5) obj;
        tm5Var.getClass();
        return this.a - tm5Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        tm5 tm5Var = obj instanceof tm5 ? (tm5) obj : null;
        return tm5Var != null && this.a == tm5Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return BuildConfig.AUTH_SDK_VERSION;
    }
}
