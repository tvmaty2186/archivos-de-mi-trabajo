package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class jl9 implements px0 {
    public final String a;

    public jl9(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // defpackage.px0
    public final String a() {
        return this.a;
    }

    @Override // defpackage.px0
    public final boolean b() {
        return false;
    }

    @Override // defpackage.px0
    public final boolean c(Uri uri) {
        return this.a.contains(uri.toString());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jl9) {
            return this.a.equals(((jl9) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }
}
