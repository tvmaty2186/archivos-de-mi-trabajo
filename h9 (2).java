package io.adjoe.core.net;

import io.adjoe.internal.InitType;
import io.adjoe.monitoring.AsyncTimer;
import io.adjoe.sdk.PlaytimeInitialisationListener;
import io.adjoe.sdk.PlaytimeOptions;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class h9 {
    public final String a;
    public final PlaytimeOptions b;
    public final PlaytimeInitialisationListener c;
    public final InitType d;
    public final AsyncTimer e;

    public h9(String str, PlaytimeOptions playtimeOptions, PlaytimeInitialisationListener playtimeInitialisationListener, InitType initType, AsyncTimer asyncTimer) {
        initType.getClass();
        asyncTimer.getClass();
        this.a = str;
        this.b = playtimeOptions;
        this.c = playtimeInitialisationListener;
        this.d = initType;
        this.e = asyncTimer;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h9)) {
            return false;
        }
        h9 h9Var = (h9) obj;
        return Intrinsics.b(this.a, h9Var.a) && Intrinsics.b(this.b, h9Var.b) && Intrinsics.b(this.c, h9Var.c) && this.d == h9Var.d && Intrinsics.b(this.e, h9Var.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PlaytimeOptions playtimeOptions = this.b;
        int iHashCode2 = (iHashCode + (playtimeOptions == null ? 0 : playtimeOptions.hashCode())) * 31;
        PlaytimeInitialisationListener playtimeInitialisationListener = this.c;
        return this.e.hashCode() + ((this.d.hashCode() + ((iHashCode2 + (playtimeInitialisationListener != null ? playtimeInitialisationListener.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "PendingInitRequest(sdkHash=" + this.a + ", options=" + this.b + ", listener=" + this.c + ", initType=" + this.d + ", initMetric=" + this.e + ')';
    }
}
