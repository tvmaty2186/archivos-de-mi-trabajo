package defpackage;

import androidx.room.RoomDatabase;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class wz8 extends WeakReference {
    public final int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz8(RoomDatabase roomDatabase, ReferenceQueue referenceQueue) {
        super(roomDatabase, referenceQueue);
        roomDatabase.getClass();
        this.a = System.identityHashCode(roomDatabase);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean equals(Object obj) {
        RoomDatabase roomDatabase;
        if (this == obj) {
            return true;
        }
        return (obj instanceof wz8) && (roomDatabase = (RoomDatabase) get()) != null && roomDatabase == ((wz8) obj).get();
    }

    public final int hashCode() {
        return this.a;
    }
}
