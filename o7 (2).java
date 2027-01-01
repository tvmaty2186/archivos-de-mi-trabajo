package io.adjoe.core.net;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 io.adjoe.core.net.o7[], still in use, count: 1, list:
  (r0v1 io.adjoe.core.net.o7[]) from 0x002c: INVOKE (r0v1 io.adjoe.core.net.o7[]) STATIC call: kotlin.enums.a.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m), WRAPPED] (LINE:45)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class o7 {
    /* JADX INFO: Fake field, exist only in values array */
    READY("Ready"),
    /* JADX INFO: Fake field, exist only in values array */
    BLOCKED("Blocked"),
    /* JADX INFO: Fake field, exist only in values array */
    VPN("VPN"),
    /* JADX INFO: Fake field, exist only in values array */
    GEO_MISMATCH("GeoMismatch");

    public static final /* synthetic */ EnumEntries c;
    public final String a;

    static {
        c = kotlin.enums.a.a(o7VarArr);
    }

    public o7(String str) {
        super(str, i);
        this.a = str;
    }

    public static o7 valueOf(String str) {
        return (o7) Enum.valueOf(o7.class, str);
    }

    public static o7[] values() {
        return (o7[]) b.clone();
    }
}
