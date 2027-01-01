package com.newleaf.app.android.victor.database;

import android.os.SystemClock;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.newleaf.app.android.victor.database.room.VictorRoomDao;
import com.newleaf.app.android.victor.database.room.VictorRoomDatabase;
import com.unity3d.services.core.fid.Constants;
import defpackage.ij6;
import defpackage.px8;
import defpackage.qub;
import defpackage.xc0;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bJ \u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011J\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0015J\u000e\u0010\u0016\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0017J\u000e\u0010\u0019\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0017J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001b\u001a\u00020\tJ(\u0010\u001a\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0011J\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0015R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001f"}, d2 = {"Lcom/newleaf/app/android/victor/database/BookWatchRecordRepository;", "", "<init>", "()V", "dao", "Lcom/newleaf/app/android/victor/database/room/VictorRoomDao;", "getDao", "()Lcom/newleaf/app/android/victor/database/room/VictorRoomDao;", "insert", "", "entity", "Lcom/newleaf/app/android/victor/database/BookWatchRecordEntity;", "update", "", RequestParameters.SUBRESOURCE_DELETE, "getItem", "userId", "", "bookId", "chapterId", "getAllItems", "", "insertInteract", "Lcom/newleaf/app/android/victor/database/InteractBookWatchRecordEntity;", "updateInteract", "deleteInteract", "getItemInteract", "id", "clipId", "getAllItemsInteract", "Companion", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BookWatchRecordRepository {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy instance$delegate = a.a(LazyThreadSafetyMode.SYNCHRONIZED, new xc0(11));

    private BookWatchRecordRepository() {
    }

    private final VictorRoomDao getDao() {
        VictorRoomDatabase database;
        DatabaseHelper databaseHelper = DatabaseHelper.getInstance();
        if (databaseHelper == null || (database = databaseHelper.getDatabase()) == null) {
            return null;
        }
        return database.victorDao();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BookWatchRecordRepository instance_delegate$lambda$0() {
        return new BookWatchRecordRepository();
    }

    public final void delete(@NotNull BookWatchRecordEntity entity) {
        entity.getClass();
        try {
            VictorRoomDao dao = getDao();
            if (dao != null) {
                dao.deleteBookWatch(entity);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void deleteInteract(@NotNull InteractBookWatchRecordEntity entity) {
        entity.getClass();
        try {
            VictorRoomDao dao = getDao();
            if (dao != null) {
                dao.deleteInteractWatch(entity);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Nullable
    public final List<BookWatchRecordEntity> getAllItems() {
        VictorRoomDao dao = getDao();
        if (dao == null) {
            return null;
        }
        try {
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                List<BookWatchRecordEntity> allBookWatch = dao.getAllBookWatch();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("BOOK_WATCH_RECORD_ENTITY", "BookWatchRecordRepository.getAllItems", "getAllBookWatch", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                        return allBookWatch;
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                return allBookWatch;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    if (jElapsedRealtime3 < 30) {
                        throw th3;
                    }
                    try {
                        px8 px8Var3 = Result.Companion;
                        String name2 = Thread.currentThread().getName();
                        name2.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("BOOK_WATCH_RECORD_ENTITY", "BookWatchRecordRepository.getAllItems", "getAllBookWatch", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
                        Result.m806constructorimpl(Unit.a);
                        throw th3;
                    } catch (Throwable th4) {
                        px8 px8Var4 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th4));
                        throw th3;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Nullable
    public final List<InteractBookWatchRecordEntity> getAllItemsInteract() {
        VictorRoomDao dao = getDao();
        if (dao == null) {
            return null;
        }
        try {
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                List<InteractBookWatchRecordEntity> allInteractWatch = dao.getAllInteractWatch();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("INTERACT_BOOK_WATCH_RECORD_ENTITY", "BookWatchRecordRepository.getAllItemsInteract", "getAllInteractWatch", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                        return allInteractWatch;
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                return allInteractWatch;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    if (jElapsedRealtime3 < 30) {
                        throw th3;
                    }
                    try {
                        px8 px8Var3 = Result.Companion;
                        String name2 = Thread.currentThread().getName();
                        name2.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("INTERACT_BOOK_WATCH_RECORD_ENTITY", "BookWatchRecordRepository.getAllItemsInteract", "getAllInteractWatch", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
                        Result.m806constructorimpl(Unit.a);
                        throw th3;
                    } catch (Throwable th4) {
                        px8 px8Var4 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th4));
                        throw th3;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Nullable
    public final BookWatchRecordEntity getItem(@NotNull String userId, @NotNull String bookId, @NotNull String chapterId) {
        qub.D(userId, bookId, chapterId);
        VictorRoomDao dao = getDao();
        if (dao == null) {
            return null;
        }
        try {
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                BookWatchRecordEntity bookWatchRecordEntityFindBookWatch = dao.findBookWatch(userId, bookId, chapterId);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("BOOK_WATCH_RECORD_ENTITY", "BookWatchRecordRepository.getItem", "findBookWatch", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                        return bookWatchRecordEntityFindBookWatch;
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                return bookWatchRecordEntityFindBookWatch;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    if (jElapsedRealtime3 < 30) {
                        throw th3;
                    }
                    try {
                        px8 px8Var3 = Result.Companion;
                        String name2 = Thread.currentThread().getName();
                        name2.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("BOOK_WATCH_RECORD_ENTITY", "BookWatchRecordRepository.getItem", "findBookWatch", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
                        Result.m806constructorimpl(Unit.a);
                        throw th3;
                    } catch (Throwable th4) {
                        px8 px8Var4 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th4));
                        throw th3;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Nullable
    public final InteractBookWatchRecordEntity getItemInteract(@NotNull String userId, @NotNull String bookId, @NotNull String chapterId, @NotNull String clipId) {
        ij6.w(userId, bookId, chapterId, clipId);
        VictorRoomDao dao = getDao();
        if (dao == null) {
            return null;
        }
        try {
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                InteractBookWatchRecordEntity interactBookWatchRecordEntityFindInteractWatch = dao.findInteractWatch(userId, bookId, chapterId, clipId);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("INTERACT_BOOK_WATCH_RECORD_ENTITY", "BookWatchRecordRepository.getItemInteract", "findInteractWatch", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                        return interactBookWatchRecordEntityFindInteractWatch;
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                return interactBookWatchRecordEntityFindInteractWatch;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    if (jElapsedRealtime3 < 30) {
                        throw th3;
                    }
                    try {
                        px8 px8Var3 = Result.Companion;
                        String name2 = Thread.currentThread().getName();
                        name2.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("INTERACT_BOOK_WATCH_RECORD_ENTITY", "BookWatchRecordRepository.getItemInteract", "findInteractWatch", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
                        Result.m806constructorimpl(Unit.a);
                        throw th3;
                    } catch (Throwable th4) {
                        px8 px8Var4 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th4));
                        throw th3;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final long insert(@NotNull BookWatchRecordEntity entity) {
        entity.getClass();
        try {
            VictorRoomDao dao = getDao();
            if (dao != null) {
                return dao.upsertBookWatch(entity);
            }
        } catch (Exception unused) {
        }
        return 0L;
    }

    public final long insertInteract(@NotNull InteractBookWatchRecordEntity entity) {
        entity.getClass();
        try {
            VictorRoomDao dao = getDao();
            if (dao != null) {
                return dao.upsertInteractWatch(entity);
            }
        } catch (Exception unused) {
        }
        return 0L;
    }

    public final void update(@NotNull BookWatchRecordEntity entity) {
        entity.getClass();
        try {
            VictorRoomDao dao = getDao();
            if (dao != null) {
                dao.updateBookWatch(entity);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void updateInteract(@NotNull InteractBookWatchRecordEntity entity) {
        entity.getClass();
        try {
            VictorRoomDao dao = getDao();
            if (dao != null) {
                dao.updateInteractWatch(entity);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/newleaf/app/android/victor/database/BookWatchRecordRepository$Companion;", "", "<init>", "()V", "instance", "Lcom/newleaf/app/android/victor/database/BookWatchRecordRepository;", Constants.GET_INSTANCE, "()Lcom/newleaf/app/android/victor/database/BookWatchRecordRepository;", "instance$delegate", "Lkotlin/Lazy;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final BookWatchRecordRepository getInstance() {
            return (BookWatchRecordRepository) BookWatchRecordRepository.instance$delegate.getValue();
        }

        private Companion() {
        }
    }

    @Nullable
    public final InteractBookWatchRecordEntity getItemInteract(long id) {
        VictorRoomDao dao = getDao();
        if (dao == null) {
            return null;
        }
        try {
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                InteractBookWatchRecordEntity interactBookWatchRecordEntityFindInteractWatchById = dao.findInteractWatchById(id);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("INTERACT_BOOK_WATCH_RECORD_ENTITY", "BookWatchRecordRepository.getItemInteract", "findInteractWatchById", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                        return interactBookWatchRecordEntityFindInteractWatchById;
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                return interactBookWatchRecordEntityFindInteractWatchById;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    if (jElapsedRealtime3 < 30) {
                        throw th3;
                    }
                    try {
                        px8 px8Var3 = Result.Companion;
                        String name2 = Thread.currentThread().getName();
                        name2.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("INTERACT_BOOK_WATCH_RECORD_ENTITY", "BookWatchRecordRepository.getItemInteract", "findInteractWatchById", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
                        Result.m806constructorimpl(Unit.a);
                        throw th3;
                    } catch (Throwable th4) {
                        px8 px8Var4 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th4));
                        throw th3;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
