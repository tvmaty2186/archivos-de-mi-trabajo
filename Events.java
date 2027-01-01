package io.ktor.events;

import defpackage.dx2;
import defpackage.nd3;
import io.ktor.util.collections.CopyOnWriteHashMap;
import io.ktor.util.internal.LockFreeLinkedListHead;
import io.ktor.util.internal.LockFreeLinkedListKt;
import io.ktor.util.internal.LockFreeLinkedListNode;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lio/ktor/events/Events;", "", "<init>", "()V", "HandlerRegistration", "ktor-events"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Events {
    public final CopyOnWriteHashMap a = new CopyOnWriteHashMap();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/events/Events$HandlerRegistration;", "Lio/ktor/util/internal/LockFreeLinkedListNode;", "Ldx2;", "ktor-events"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class HandlerRegistration extends LockFreeLinkedListNode implements dx2 {
    }

    public final void a(EventDefinition eventDefinition, Object obj) {
        eventDefinition.getClass();
        LockFreeLinkedListHead lockFreeLinkedListHead = (LockFreeLinkedListHead) this.a.a(eventDefinition);
        Throwable th = null;
        if (lockFreeLinkedListHead != null) {
            Object objC = lockFreeLinkedListHead.c();
            objC.getClass();
            Throwable th2 = null;
            for (LockFreeLinkedListNode lockFreeLinkedListNodeA = (LockFreeLinkedListNode) objC; !lockFreeLinkedListNodeA.equals(lockFreeLinkedListHead); lockFreeLinkedListNodeA = LockFreeLinkedListKt.a(lockFreeLinkedListNodeA.c())) {
                if (lockFreeLinkedListNodeA instanceof HandlerRegistration) {
                    try {
                        throw null;
                    } catch (Throwable th3) {
                        if (th2 != null) {
                            nd3.a(th2, th3);
                        } else {
                            th2 = th3;
                        }
                    }
                }
            }
            th = th2;
        }
        if (th != null) {
            throw th;
        }
    }
}
