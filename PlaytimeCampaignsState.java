package io.adjoe.sdk;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 io.adjoe.sdk.PlaytimeCampaignsState[], still in use, count: 1, list:
  (r0v1 io.adjoe.sdk.PlaytimeCampaignsState[]) from 0x002e: INVOKE (r0v1 io.adjoe.sdk.PlaytimeCampaignsState[]) STATIC call: kotlin.enums.a.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m), WRAPPED] (LINE:47)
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lio/adjoe/sdk/PlaytimeCampaignsState;", "", "READY", "BLOCKED", "VPN_DETECTED", "GEO_MISMATCH", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlaytimeCampaignsState {
    READY,
    BLOCKED,
    VPN_DETECTED,
    GEO_MISMATCH;

    public static final /* synthetic */ EnumEntries b;

    static {
        b = kotlin.enums.a.a(playtimeCampaignsStateArr);
    }

    public PlaytimeCampaignsState() {
        super(str, i);
    }

    @NotNull
    public static EnumEntries getEntries() {
        return b;
    }

    public static PlaytimeCampaignsState valueOf(String str) {
        return (PlaytimeCampaignsState) Enum.valueOf(PlaytimeCampaignsState.class, str);
    }

    public static PlaytimeCampaignsState[] values() {
        return (PlaytimeCampaignsState[]) a.clone();
    }
}
