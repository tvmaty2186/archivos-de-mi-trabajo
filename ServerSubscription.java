package com.crazymaple.im.subscription;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/crazymaple/im/subscription/ServerSubscription;", "", "", "recoverable", "", "offset", "", "epoch", "<init>", "(Ljava/lang/Boolean;JLjava/lang/String;)V", "getOffset", "()J", "getEpoch", "()Ljava/lang/String;", "getRecoverable", "()Z", "lastOffset", "", "setLastOffset", "(J)V", "lastEpoch", "setLastEpoch", "(Ljava/lang/String;)V", "setRecoverable", "(Ljava/lang/Boolean;)V", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ServerSubscription {
    public long a;
    public String b;
    public boolean c;

    public ServerSubscription(@Nullable Boolean bool, long j, @Nullable String str) {
        this.a = j;
        this.b = str;
        this.c = Intrinsics.b(bool, Boolean.TRUE);
    }

    @Nullable
    /* JADX INFO: renamed from: getEpoch, reason: from getter */
    public final String getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: getOffset, reason: from getter */
    public final long getA() {
        return this.a;
    }

    /* JADX INFO: renamed from: getRecoverable, reason: from getter */
    public final boolean getC() {
        return this.c;
    }

    public final void setLastEpoch(@Nullable String lastEpoch) {
        this.b = lastEpoch;
    }

    public final void setLastOffset(long lastOffset) {
        this.a = lastOffset;
    }

    public final void setRecoverable(@Nullable Boolean recoverable) {
        this.c = Intrinsics.b(recoverable, Boolean.TRUE);
    }
}
