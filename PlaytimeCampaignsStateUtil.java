package io.adjoe.sdk;

import defpackage.dd1;
import io.adjoe.core.net.o7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lio/adjoe/sdk/PlaytimeCampaignsStateUtil;", "", "<init>", "()V", "", "", "campaignsState", "", "isCampaignsAvailable", "(Ljava/util/Set;)Z", "", "Lio/adjoe/sdk/PlaytimeCampaignsState;", "getCampaignState", "(Ljava/util/Set;)Ljava/util/List;", "io/adjoe/core/net/o7", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlaytimeCampaignsStateUtil {

    @NotNull
    public static final PlaytimeCampaignsStateUtil INSTANCE = new PlaytimeCampaignsStateUtil();

    private PlaytimeCampaignsStateUtil() {
    }

    public static ArrayList a(Set set) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            String str = (String) obj;
            INSTANCE.getClass();
            EnumEntries enumEntries = o7.c;
            if (enumEntries == null || !enumEntries.isEmpty()) {
                Iterator<E> it = enumEntries.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.b(((o7) it.next()).a, str)) {
                        arrayList.add(obj);
                        break;
                    }
                }
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<PlaytimeCampaignsState> getCampaignState(@NotNull Set<String> campaignsState) {
        PlaytimeCampaignsState playtimeCampaignsState;
        campaignsState.getClass();
        if (a(campaignsState).isEmpty()) {
            return kotlin.collections.a.b(PlaytimeCampaignsState.READY);
        }
        ArrayList arrayList = new ArrayList(dd1.o(campaignsState, 10));
        for (String str : campaignsState) {
            o7[] o7VarArr = o7.b;
            if (Intrinsics.b(str, "Blocked")) {
                playtimeCampaignsState = PlaytimeCampaignsState.BLOCKED;
            } else if (Intrinsics.b(str, "VPN")) {
                playtimeCampaignsState = PlaytimeCampaignsState.VPN_DETECTED;
            } else {
                playtimeCampaignsState = Intrinsics.b(str, "GeoMismatch") ? PlaytimeCampaignsState.GEO_MISMATCH : PlaytimeCampaignsState.READY;
            }
            arrayList.add(playtimeCampaignsState);
        }
        return arrayList;
    }

    public final boolean isCampaignsAvailable(@NotNull Set<String> campaignsState) {
        campaignsState.getClass();
        ArrayList arrayListA = a(campaignsState);
        if (arrayListA.isEmpty()) {
            return true;
        }
        if (arrayListA.size() != 1) {
            return false;
        }
        Object objP = CollectionsKt.P(arrayListA);
        o7[] o7VarArr = o7.b;
        return Intrinsics.b(objP, "Ready");
    }
}
