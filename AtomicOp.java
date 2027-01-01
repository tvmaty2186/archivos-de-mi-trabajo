package io.ktor.util.internal;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.cy5;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/util/internal/AtomicOp;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lio/ktor/util/internal/OpDescriptor;", "<init>", "()V", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AtomicOp<T> extends OpDescriptor {

    @NotNull
    private volatile /* synthetic */ Object consensus = LockFreeLinkedListKt.c;

    static {
        AtomicReferenceFieldUpdater.newUpdater(AtomicOp.class, Object.class, "consensus");
        cy5.a.objectFieldOffset(AtomicOp.class.getDeclaredField("consensus"));
    }

    @Override // io.ktor.util.internal.OpDescriptor
    public final Object a(LockFreeLinkedListNode lockFreeLinkedListNode) {
        Object obj = this.consensus;
        if (obj != LockFreeLinkedListKt.c) {
            b(lockFreeLinkedListNode);
            return obj;
        }
        c(lockFreeLinkedListNode);
        throw null;
    }

    public abstract void b(LockFreeLinkedListNode lockFreeLinkedListNode);

    public abstract Object c(LockFreeLinkedListNode lockFreeLinkedListNode);
}
