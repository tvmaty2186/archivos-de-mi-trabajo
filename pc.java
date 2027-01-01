package defpackage;

import io.adjoe.sdk.PlaytimeOptions;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pc {
    public final PlaytimeOptions a;
    public final String b;
    public final String c;

    public pc(PlaytimeOptions playtimeOptions, String str, String str2) {
        this.a = playtimeOptions;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pc) {
            pc pcVar = (pc) obj;
            if (this.a == pcVar.a && this.b.equals(pcVar.b) && this.c.equals(pcVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + y02.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaytimeOptionsData(options=");
        sb.append(this.a);
        sb.append(", warmUpKey=");
        sb.append(this.b);
        sb.append(", logInfo=");
        return dv9.l(sb, this.c, ")");
    }
}
