package com.appsflyer.internal;

import defpackage.qub;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFc1sSDK {

    @NotNull
    final List<AFc1uSDK> getMonetizationNetwork;

    public AFc1sSDK(@NotNull List<AFc1uSDK> list) {
        list.getClass();
        this.getMonetizationNetwork = list;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AFc1sSDK) && Intrinsics.b(this.getMonetizationNetwork, ((AFc1sSDK) obj).getMonetizationNetwork);
    }

    public final int hashCode() {
        return this.getMonetizationNetwork.hashCode();
    }

    @NotNull
    public final String toString() {
        return qub.g("StorageConfig(typeEntries=", ")", this.getMonetizationNetwork);
    }
}
