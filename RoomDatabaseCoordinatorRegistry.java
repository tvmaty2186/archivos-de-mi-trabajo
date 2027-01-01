package com.crazymaple.eventtracking.internal.db;

import androidx.room.RoomDatabase;
import defpackage.wz8;
import java.io.Closeable;
import java.lang.ref.ReferenceQueue;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0004\u0007\b\t\nJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/crazymaple/eventtracking/internal/db/RoomDatabaseCoordinatorRegistry;", "", "Landroidx/room/RoomDatabase;", "database", "Lcom/crazymaple/eventtracking/internal/db/RoomDatabaseCoordinatorRegistry$Lease;", "acquire", "(Landroidx/room/RoomDatabase;)Lcom/crazymaple/eventtracking/internal/db/RoomDatabaseCoordinatorRegistry$Lease;", "com/crazymaple/eventtracking/internal/db/b", "wz8", "Lease", "UploadLocks", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RoomDatabaseCoordinatorRegistry {

    @NotNull
    public static final RoomDatabaseCoordinatorRegistry INSTANCE = new RoomDatabaseCoordinatorRegistry();
    public static final ReferenceQueue a = new ReferenceQueue();
    public static final LinkedHashMap b = new LinkedHashMap();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/crazymaple/eventtracking/internal/db/RoomDatabaseCoordinatorRegistry$Lease;", "Ljava/io/Closeable;", "Lcom/crazymaple/eventtracking/internal/db/RoomDatabaseCoordinatorRegistry$UploadLocks;", "uploadLocks", "Lkotlin/Function0;", "", "releaseAction", "<init>", "(Lcom/crazymaple/eventtracking/internal/db/RoomDatabaseCoordinatorRegistry$UploadLocks;Lkotlin/jvm/functions/Function0;)V", "close", "()V", "a", "Lcom/crazymaple/eventtracking/internal/db/RoomDatabaseCoordinatorRegistry$UploadLocks;", "getUploadLocks", "()Lcom/crazymaple/eventtracking/internal/db/RoomDatabaseCoordinatorRegistry$UploadLocks;", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Lease implements Closeable {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final UploadLocks uploadLocks;
        public final Function0 b;
        public final AtomicBoolean c;

        public Lease(@NotNull UploadLocks uploadLocks, @NotNull Function0<Unit> function0) {
            uploadLocks.getClass();
            function0.getClass();
            this.uploadLocks = uploadLocks;
            this.b = function0;
            this.c = new AtomicBoolean(false);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.c.compareAndSet(false, true)) {
                this.b.invoke();
            }
        }

        @NotNull
        public final UploadLocks getUploadLocks() {
            return this.uploadLocks;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\r"}, d2 = {"Lcom/crazymaple/eventtracking/internal/db/RoomDatabaseCoordinatorRegistry$UploadLocks;", "", "<init>", "()V", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "a", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "getNormal", "()Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "normal", "b", "getPerformance", "performance", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class UploadLocks {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final ReentrantReadWriteLock normal = new ReentrantReadWriteLock(true);

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final ReentrantReadWriteLock performance = new ReentrantReadWriteLock(true);

        @NotNull
        public final ReentrantReadWriteLock getNormal() {
            return this.normal;
        }

        @NotNull
        public final ReentrantReadWriteLock getPerformance() {
            return this.performance;
        }
    }

    public static final void access$release(RoomDatabaseCoordinatorRegistry roomDatabaseCoordinatorRegistry, wz8 wz8Var) {
        synchronized (roomDatabaseCoordinatorRegistry) {
            while (true) {
                wz8 wz8Var2 = (wz8) a.poll();
                if (wz8Var2 == null) {
                    break;
                } else {
                    b.remove(wz8Var2);
                }
            }
            LinkedHashMap linkedHashMap = b;
            b bVar = (b) linkedHashMap.get(wz8Var);
            if (bVar == null) {
                return;
            }
            int i2 = bVar.c - 1;
            bVar.c = i2;
            if (i2 == 0) {
                linkedHashMap.remove(wz8Var);
            }
        }
    }

    @NotNull
    public final synchronized Lease acquire(@NotNull RoomDatabase database) {
        ReferenceQueue referenceQueue;
        database.getClass();
        while (true) {
            referenceQueue = a;
            wz8 wz8Var = (wz8) referenceQueue.poll();
            if (wz8Var == null) {
                break;
            }
            b.remove(wz8Var);
        }
        wz8 wz8Var2 = new wz8(database, null);
        LinkedHashMap linkedHashMap = b;
        final b bVar = (b) linkedHashMap.get(wz8Var2);
        if (bVar != null) {
            bVar.c++;
            return new Lease(bVar.b, new Function0<Unit>() { // from class: com.crazymaple.eventtracking.internal.db.RoomDatabaseCoordinatorRegistry.acquire.1
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m341invoke() {
                    RoomDatabaseCoordinatorRegistry.access$release(RoomDatabaseCoordinatorRegistry.INSTANCE, bVar.a);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m341invoke();
                    return Unit.a;
                }
            });
        }
        final wz8 wz8Var3 = new wz8(database, referenceQueue);
        UploadLocks uploadLocks = new UploadLocks();
        linkedHashMap.put(wz8Var3, new b(wz8Var3, uploadLocks));
        return new Lease(uploadLocks, new Function0<Unit>() { // from class: com.crazymaple.eventtracking.internal.db.RoomDatabaseCoordinatorRegistry.acquire.2
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m342invoke() {
                RoomDatabaseCoordinatorRegistry.access$release(RoomDatabaseCoordinatorRegistry.INSTANCE, wz8Var3);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m342invoke();
                return Unit.a;
            }
        });
    }
}
