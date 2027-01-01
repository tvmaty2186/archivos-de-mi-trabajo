package com.newleaf.app.android.victor.database;

import android.os.SystemClock;
import com.newleaf.app.android.victor.database.room.VictorRoomDao;
import com.newleaf.app.android.victor.database.room.VictorRoomDatabase;
import defpackage.ij6;
import defpackage.px8;
import defpackage.xxa;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0019\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/database/NovelBookRepository;", "", "<init>", "()V", "dao", "Lcom/newleaf/app/android/victor/database/room/VictorRoomDao;", "getDao", "()Lcom/newleaf/app/android/victor/database/room/VictorRoomDao;", "saveBook", "", "bookId", "", "bookName", "curChapterId", "curChapterName", "curChapterIndex", "", "curChapterIndexOffset", "content", "", "hasCache", "", "queryByBookId", "Lcom/newleaf/app/android/victor/database/NovelBookCacheEntity;", "getKey", "deleteByBookId", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NovelBookRepository {

    @NotNull
    public static final NovelBookRepository INSTANCE = new NovelBookRepository();

    private NovelBookRepository() {
    }

    private final VictorRoomDao getDao() {
        VictorRoomDatabase database;
        DatabaseHelper databaseHelper = DatabaseHelper.getInstance();
        if (databaseHelper == null || (database = databaseHelper.getDatabase()) == null) {
            return null;
        }
        return database.victorDao();
    }

    public final void deleteByBookId(@NotNull String bookId) {
        bookId.getClass();
        try {
            NovelBookRepository novelBookRepository = INSTANCE;
            VictorRoomDao dao = novelBookRepository.getDao();
            if (dao != null) {
                dao.deleteNovelBook(novelBookRepository.getKey(bookId));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @NotNull
    public final String getKey(@NotNull String bookId) {
        bookId.getClass();
        return xxa.a.z() + "_" + bookId;
    }

    public final boolean hasCache(@NotNull String bookId) {
        bookId.getClass();
        try {
            NovelBookRepository novelBookRepository = INSTANCE;
            VictorRoomDao dao = novelBookRepository.getDao();
            if (dao == null) {
                return false;
            }
            String key = novelBookRepository.getKey(bookId);
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                long jCountNovelBook = dao.countNovelBook(key);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("NOVEL_BOOK_CACHE_ENTITY", "NovelBookRepository.hasCache", "countNovelBook", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                return jCountNovelBook > 0;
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
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("NOVEL_BOOK_CACHE_ENTITY", "NovelBookRepository.hasCache", "countNovelBook", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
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
            return false;
        }
    }

    @Nullable
    public final NovelBookCacheEntity queryByBookId(@NotNull String bookId) {
        bookId.getClass();
        try {
            NovelBookRepository novelBookRepository = INSTANCE;
            VictorRoomDao dao = novelBookRepository.getDao();
            if (dao == null) {
                return null;
            }
            String key = novelBookRepository.getKey(bookId);
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                NovelBookCacheEntity novelBookCacheEntityFindNovelBook = dao.findNovelBook(key);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("NOVEL_BOOK_CACHE_ENTITY", "NovelBookRepository.queryByBookId", "findNovelBook", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                        return novelBookCacheEntityFindNovelBook;
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                return novelBookCacheEntityFindNovelBook;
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
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("NOVEL_BOOK_CACHE_ENTITY", "NovelBookRepository.queryByBookId", "findNovelBook", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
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

    public final void saveBook(@NotNull String bookId, @NotNull String bookName, @NotNull String curChapterId, @NotNull String curChapterName, int curChapterIndex, int curChapterIndexOffset, @Nullable byte[] content) {
        ij6.w(bookId, bookName, curChapterId, curChapterName);
        try {
            NovelBookRepository novelBookRepository = INSTANCE;
            VictorRoomDao dao = novelBookRepository.getDao();
            if (dao != null) {
                dao.upsertNovelBook(new NovelBookCacheEntity(novelBookRepository.getKey(bookId), xxa.a.A(), bookId, bookName, curChapterId, curChapterName, curChapterIndex, curChapterIndexOffset, content, System.currentTimeMillis(), 0L));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
