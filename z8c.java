package defpackage;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class z8c implements Api.ApiOptions.Optional {
    public static final z8c c;
    public final boolean a;
    public final String b;

    static {
        y8c y8cVar = new y8c();
        y8cVar.b = Boolean.FALSE;
        c = new z8c(y8cVar);
    }

    public z8c(y8c y8cVar) {
        this.a = ((Boolean) y8cVar.b).booleanValue();
        this.b = (String) y8cVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z8c)) {
            return false;
        }
        z8c z8cVar = (z8c) obj;
        return Objects.equal(null, null) && this.a == z8cVar.a && Objects.equal(this.b, z8cVar.b);
    }

    public final int hashCode() {
        return Objects.hashCode(null, Boolean.valueOf(this.a), this.b);
    }
}
