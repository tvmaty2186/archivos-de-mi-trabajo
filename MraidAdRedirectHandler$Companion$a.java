package io.bidmachine.iab.mraid;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
final class MraidAdRedirectHandler$Companion$a {
    public static final MraidAdRedirectHandler$Companion$a a;
    public static final MraidAdRedirectHandler$Companion$a b;
    public static final /* synthetic */ MraidAdRedirectHandler$Companion$a[] c;

    static {
        MraidAdRedirectHandler$Companion$a mraidAdRedirectHandler$Companion$a = new MraidAdRedirectHandler$Companion$a("Idle", 0);
        a = mraidAdRedirectHandler$Companion$a;
        MraidAdRedirectHandler$Companion$a mraidAdRedirectHandler$Companion$a2 = new MraidAdRedirectHandler$Companion$a("Processing", 1);
        b = mraidAdRedirectHandler$Companion$a2;
        c = new MraidAdRedirectHandler$Companion$a[]{mraidAdRedirectHandler$Companion$a, mraidAdRedirectHandler$Companion$a2};
    }

    public static MraidAdRedirectHandler$Companion$a valueOf(String str) {
        return (MraidAdRedirectHandler$Companion$a) Enum.valueOf(MraidAdRedirectHandler$Companion$a.class, str);
    }

    public static MraidAdRedirectHandler$Companion$a[] values() {
        return (MraidAdRedirectHandler$Companion$a[]) c.clone();
    }
}
