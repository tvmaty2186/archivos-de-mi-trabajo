package defpackage;

import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class xya {
    public static Uuid a(long j, long j2) {
        return (j == 0 && j2 == 0) ? Uuid.NIL : new Uuid(j, j2, null);
    }
}
