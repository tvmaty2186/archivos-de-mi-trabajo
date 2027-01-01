package com.appsflyer.internal;

import defpackage.y02;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFf1aSDK {

    @NotNull
    public final String getCurrencyIso4217Code;
    public final long getMediationNetwork;
    public final boolean getRevenue;

    public AFf1aSDK(@NotNull String str, long j, boolean z) {
        str.getClass();
        this.getCurrencyIso4217Code = str;
        this.getMediationNetwork = j;
        this.getRevenue = z;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFf1aSDK)) {
            return false;
        }
        AFf1aSDK aFf1aSDK = (AFf1aSDK) obj;
        return Intrinsics.b(this.getCurrencyIso4217Code, aFf1aSDK.getCurrencyIso4217Code) && this.getMediationNetwork == aFf1aSDK.getMediationNetwork && this.getRevenue == aFf1aSDK.getRevenue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    public final int hashCode() {
        int iC = y02.c(this.getCurrencyIso4217Code.hashCode() * 31, 31, this.getMediationNetwork);
        boolean z = this.getRevenue;
        ?? r4 = z;
        if (z) {
            r4 = 1;
        }
        return iC + r4;
    }

    @NotNull
    public final String toString() {
        return "AFUninstallToken(token=" + this.getCurrencyIso4217Code + ", receivedTime=" + this.getMediationNetwork + ", isQueued=" + this.getRevenue + ")";
    }
}
