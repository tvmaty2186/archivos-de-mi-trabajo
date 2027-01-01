package io.ktor.util.internal;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\f\b\u0002\u0010\u0001\"\u00020\u00002\u00020\u0000*\u001c\u0010\u0004\u001a\u0004\b\u0000\u0010\u0002\"\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0003*\u001c\u0010\u0006\u001a\u0004\b\u0000\u0010\u0002\"\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0012\u0004\u0012\u00028\u00000\u0005*\n\u0010\b\"\u00020\u00072\u00020\u0007¨\u0006\t"}, d2 = {"Lio/ktor/util/internal/LockFreeLinkedListNode;", "Node", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lio/ktor/util/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "RemoveFirstDesc", "Lio/ktor/util/internal/LockFreeLinkedListNode$AddLastDesc;", "AddLastDesc", "Lio/ktor/util/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "AbstractAtomicDesc", "ktor-utils"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LockFreeLinkedListKt {
    public static final Object a = null;
    public static final Object b = null;
    public static final Object c;

    static {
        new Symbol("CONDITION_FALSE");
        new Symbol("REMOVE_PREPARED");
        c = new Symbol("NO_DECISION");
    }

    public static final LockFreeLinkedListNode a(Object obj) {
        obj.getClass();
        Removed removed = obj instanceof Removed ? (Removed) obj : null;
        return removed != null ? removed.a : (LockFreeLinkedListNode) obj;
    }
}
