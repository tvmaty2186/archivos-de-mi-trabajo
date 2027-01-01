package com.crazymaple.im.model;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\r\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\bJ\r\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\bJ\u0015\u0010\n\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\fJ\u0015\u0010\r\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\fR\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0005R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0005¨\u0006\u000e"}, d2 = {"Lcom/crazymaple/im/model/PresenceStatsResult;", "", "()V", "numClients", "", "Ljava/lang/Integer;", "numUsers", "getNumClients", "()Ljava/lang/Integer;", "getNumUsers", "setNumClients", "", "(Ljava/lang/Integer;)V", "setNumUsers", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PresenceStatsResult {

    @Nullable
    private Integer numClients;

    @Nullable
    private Integer numUsers;

    @Nullable
    public final Integer getNumClients() {
        return this.numClients;
    }

    @Nullable
    public final Integer getNumUsers() {
        return this.numUsers;
    }

    public final void setNumClients(@Nullable Integer numClients) {
        this.numClients = numClients;
    }

    public final void setNumUsers(@Nullable Integer numUsers) {
        this.numUsers = numUsers;
    }
}
