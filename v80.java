package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class v80 {
    public String a;
    public Integer b;
    public q83 c;
    public Long d;
    public Long e;
    public HashMap f;
    public Integer g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f4363h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f4364i;
    public byte[] j;

    public final void a(String str, String str2) {
        HashMap map = this.f;
        if (map != null) {
            map.put(str, str2);
        } else {
            j2b.h("Property \"autoMetadata\" has not been set");
        }
    }

    public final w80 b() {
        String strConcat = this.a == null ? " transportName" : "";
        if (this.c == null) {
            strConcat = strConcat.concat(" encodedPayload");
        }
        if (this.d == null) {
            strConcat = strConcat.concat(" eventMillis");
        }
        if (this.e == null) {
            strConcat = strConcat.concat(" uptimeMillis");
        }
        if (this.f == null) {
            strConcat = strConcat.concat(" autoMetadata");
        }
        if (strConcat.isEmpty()) {
            return new w80(this.a, this.b, this.c, this.d.longValue(), this.e.longValue(), this.f, this.g, this.f4363h, this.f4364i, this.j);
        }
        j2b.h("Missing required properties:".concat(strConcat));
        return null;
    }
}
