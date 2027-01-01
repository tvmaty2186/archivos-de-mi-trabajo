package com.newleaf.app.android.victor.database;

import android.os.SystemClock;
import com.newleaf.app.android.victor.database.room.VictorRoomDao;
import com.newleaf.app.android.victor.database.room.VictorRoomDatabase;
import com.unity3d.services.core.fid.Constants;
import defpackage.px8;
import defpackage.xc0;
import defpackage.xxa;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010J\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0010R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/database/CacheBookRepository;", "", "<init>", "()V", "dao", "Lcom/newleaf/app/android/victor/database/room/VictorRoomDao;", "getDao", "()Lcom/newleaf/app/android/victor/database/room/VictorRoomDao;", "insertBook", "", "entity", "Lcom/newleaf/app/android/victor/database/CacheBookEntity;", "deleteBook", "queryByBookIdAndChapterId", "", "playletId", "", "chapterId", "queryByBookId", "queryLatestByBookId", "queryByBookIdCount", "", "Companion", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CacheBookRepository {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy instance$delegate = a.a(LazyThreadSafetyMode.SYNCHRONIZED, new xc0(17));

    private CacheBookRepository() {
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
    public static final CacheBookRepository instance_delegate$lambda$0() {
        return new CacheBookRepository();
    }

    public final void deleteBook(@NotNull CacheBookEntity entity) {
        entity.getClass();
        try {
            VictorRoomDao dao = getDao();
            if (dao != null) {
                dao.deleteCacheBook(entity);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void insertBook(@NotNull CacheBookEntity entity) {
        entity.getClass();
        try {
            VictorRoomDao dao = getDao();
            if (dao != null) {
                dao.upsertCacheBook(entity);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @NotNull
    public final List<CacheBookEntity> queryByBookId(@NotNull String playletId) {
        playletId.getClass();
        VictorRoomDao dao = getDao();
        if (dao == null) {
            return EmptyList.INSTANCE;
        }
        try {
            String strA = xxa.a.A();
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                List<CacheBookEntity> listFindCacheBooks = dao.findCacheBooks(strA, playletId);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("CACHE_BOOK_ENTITY", "CacheBookRepository.queryByBookId", "findCacheBooks", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                        return listFindCacheBooks;
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                return listFindCacheBooks;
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
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("CACHE_BOOK_ENTITY", "CacheBookRepository.queryByBookId", "findCacheBooks", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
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
            return EmptyList.INSTANCE;
        }
    }

    @NotNull
    public final List<CacheBookEntity> queryByBookIdAndChapterId(@NotNull String playletId, @NotNull String chapterId) {
        playletId.getClass();
        chapterId.getClass();
        try {
            VictorRoomDao dao = getDao();
            if (dao == null) {
                return EmptyList.INSTANCE;
            }
            String strA = xxa.a.A();
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                List<CacheBookEntity> listFindCacheBooks = dao.findCacheBooks(strA, playletId, chapterId);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("CACHE_BOOK_ENTITY", "CacheBookRepository.queryByBookIdAndChapterId", "findCacheBooks", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                        return listFindCacheBooks;
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                return listFindCacheBooks;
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
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("CACHE_BOOK_ENTITY", "CacheBookRepository.queryByBookIdAndChapterId", "findCacheBooks", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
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
            return EmptyList.INSTANCE;
        }
    }

    public final long queryByBookIdCount(@NotNull String playletId) {
        playletId.getClass();
        VictorRoomDao dao = getDao();
        if (dao == null) {
            return 0L;
        }
        try {
            String strA = xxa.a.A();
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                long jCountCacheBooks = dao.countCacheBooks(strA, playletId);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("CACHE_BOOK_ENTITY", "CacheBookRepository.queryByBookIdCount", "countCacheBooks", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                        return jCountCacheBooks;
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                return jCountCacheBooks;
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
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("CACHE_BOOK_ENTITY", "CacheBookRepository.queryByBookIdCount", "countCacheBooks", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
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
            return 0L;
        }
    }

    @Nullable
    public final CacheBookEntity queryLatestByBookId(@NotNull String playletId) {
        playletId.getClass();
        VictorRoomDao dao = getDao();
        if (dao == null) {
            return null;
        }
        try {
            String strA = xxa.a.A();
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                CacheBookEntity cacheBookEntityFindLatestCacheBook = dao.findLatestCacheBook(strA, playletId);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("CACHE_BOOK_ENTITY", "CacheBookRepository.queryLatestByBookId", "findLatestCacheBook", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                        return cacheBookEntityFindLatestCacheBook;
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                return cacheBookEntityFindLatestCacheBook;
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
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("CACHE_BOOK_ENTITY", "CacheBookRepository.queryLatestByBookId", "findLatestCacheBook", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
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

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/newleaf/app/android/victor/database/CacheBookRepository$Companion;", "", "<init>", "()V", "instance", "Lcom/newleaf/app/android/victor/database/CacheBookRepository;", Constants.GET_INSTANCE, "()Lcom/newleaf/app/android/victor/database/CacheBookRepository;", "instance$delegate", "Lkotlin/Lazy;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CacheBookRepository getInstance() {
            return (CacheBookRepository) CacheBookRepository.instance$delegate.getValue();
        }

        private Companion() {
        }
    }
}
