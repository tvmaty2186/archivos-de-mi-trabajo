package defpackage;

import com.newleaf.app.android.victor.profile.preference.PreferenceTagInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class r58 {
    public final String a;
    public final String b;
    public final PreferenceTagInfo c;

    public r58(String str, String str2, PreferenceTagInfo preferenceTagInfo) {
        preferenceTagInfo.getClass();
        this.a = str;
        this.b = str2;
        this.c = preferenceTagInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r58)) {
            return false;
        }
        r58 r58Var = (r58) obj;
        return Intrinsics.b(this.a, r58Var.a) && Intrinsics.b(this.b, r58Var.b) && Intrinsics.b(this.c, r58Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return this.c.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("PreferencesTagItem(category=", this.a, ", categoryId=", this.b, ", option=");
        sbO.append(this.c);
        sbO.append(")");
        return sbO.toString();
    }
}
