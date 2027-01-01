package defpackage;

import com.google.android.gms.ads.AdError;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class w6a {
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final String e;
    public final int f;
    public final int g;

    public w6a(int i2, String str, String str2, String str3, boolean z, int i3) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i2;
        this.e = str3;
        this.f = i3;
        String upperCase = str2.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        this.g = StringsKt.M(upperCase, "INT", false) ? 3 : (StringsKt.M(upperCase, "CHAR", false) || StringsKt.M(upperCase, "CLOB", false) || StringsKt.M(upperCase, "TEXT", false)) ? 2 : StringsKt.M(upperCase, "BLOB", false) ? 5 : (StringsKt.M(upperCase, "REAL", false) || StringsKt.M(upperCase, "FLOA", false) || StringsKt.M(upperCase, "DOUB", false)) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof w6a) {
                boolean z = this.d > 0;
                w6a w6aVar = (w6a) obj;
                int i2 = w6aVar.f;
                if (z == (w6aVar.d > 0) && Intrinsics.b(this.a, w6aVar.a) && this.c == w6aVar.c) {
                    String str = w6aVar.e;
                    int i3 = this.f;
                    String str2 = this.e;
                    if ((i3 != 1 || i2 != 2 || str2 == null || jna.q(str2, str)) && ((i3 != 2 || i2 != 1 || str == null || jna.q(str, str2)) && ((i3 == 0 || i3 != i2 || (str2 == null ? str == null : jna.q(str2, str))) && this.g == w6aVar.g))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.g) * 31) + (this.c ? 1231 : 1237)) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |Column {\n            |   name = '");
        sb.append(this.a);
        sb.append("',\n            |   type = '");
        sb.append(this.b);
        sb.append("',\n            |   affinity = '");
        sb.append(this.g);
        sb.append("',\n            |   notNull = '");
        sb.append(this.c);
        sb.append("',\n            |   primaryKeyPosition = '");
        sb.append(this.d);
        sb.append("',\n            |   defaultValue = '");
        String str = this.e;
        if (str == null) {
            str = AdError.UNDEFINED_DOMAIN;
        }
        sb.append(str);
        sb.append("'\n            |}\n        ");
        return zy9.b(zy9.d(sb.toString()));
    }
}
