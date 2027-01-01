package io.adjoe.core.net;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 io.adjoe.core.net.d9[], still in use, count: 1, list:
  (r0v1 io.adjoe.core.net.d9[]) from 0x0024: INVOKE (r0v1 io.adjoe.core.net.d9[]) STATIC call: kotlin.enums.a.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)] (LINE:37)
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
public final class d9 {
    USER,
    PUBLISHER,
    SYSTEM;

    static {
        kotlin.enums.a.a(d9VarArr);
    }

    public d9() {
        super(str, i);
    }

    public static d9 valueOf(String str) {
        return (d9) Enum.valueOf(d9.class, str);
    }

    public static d9[] values() {
        return (d9[]) d.clone();
    }
}
