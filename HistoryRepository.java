package com.newleaf.app.android.victor.database;

import android.os.SystemClock;
import android.text.TextUtils;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.newleaf.app.android.victor.database.room.VictorRoomDao;
import com.newleaf.app.android.victor.database.room.VictorRoomDatabase;
import com.unity3d.services.core.fid.Constants;
import defpackage.dd1;
import defpackage.ji1;
import defpackage.px8;
import defpackage.qub;
import defpackage.qy3;
import defpackage.xxa;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000  2\u00020\u0001:\u0001 B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tJ\b\u0010\u000b\u001a\u0004\u0018\u00010\nJ\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tJ\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nJ&\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0014\u0010\u0018\u001a\u00020\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0016\u0010\u001a\u001a\u00020\u000f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\tJ\u0018\u0010\u001c\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006!"}, d2 = {"Lcom/newleaf/app/android/victor/database/HistoryRepository;", "", "<init>", "()V", "dao", "Lcom/newleaf/app/android/victor/database/room/VictorRoomDao;", "getDao", "()Lcom/newleaf/app/android/victor/database/room/VictorRoomDao;", "getCommonBookHistoryList", "", "Lcom/newleaf/app/android/victor/database/HistoryBookEntity;", "getLatestCommonBookHistory", "getHistoryList", "getHallDisplayHistoryList", "record", "", "entity", "updateHistoryEntity", "bookId", "", "bookTitle", "bookPic", "chapterCount", "", RequestParameters.SUBRESOURCE_DELETE, "list", "delCollectDataByBookId", "ids", "updateCollect", "isCollect", "", "getKey", "Companion", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HistoryRepository {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy instance$delegate = a.a(LazyThreadSafetyMode.SYNCHRONIZED, new qy3(22));

    private HistoryRepository() {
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
    public static final HistoryRepository instance_delegate$lambda$0() {
        return new HistoryRepository();
    }

    public final void delCollectDataByBookId(@Nullable List<String> ids) {
        VictorRoomDao dao = getDao();
        if (dao == null || ids == null) {
            return;
        }
        try {
            List<String> list = ids;
            ArrayList arrayList = new ArrayList(dd1.o(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(getKey((String) it.next()));
            }
            dao.deleteHistoryKeys(arrayList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void delete(@Nullable String bookId) {
        VictorRoomDao dao = getDao();
        if (dao == null || bookId == null) {
            return;
        }
        try {
            dao.deleteHistory(getKey(bookId));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Nullable
    public final List<HistoryBookEntity> getCommonBookHistoryList() {
        VictorRoomDao dao = getDao();
        if (dao == null) {
            return null;
        }
        try {
            long jZ = xxa.a.z();
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                List<HistoryBookEntity> commonHistory = dao.getCommonHistory(String.valueOf(jZ));
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("HistoryBook", "HistoryRepository.getCommonBookHistoryList", "getCommonHistory", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                        return commonHistory;
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                return commonHistory;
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
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("HistoryBook", "HistoryRepository.getCommonBookHistoryList", "getCommonHistory", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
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
    public final List<HistoryBookEntity> getHallDisplayHistoryList() {
        VictorRoomDao dao = getDao();
        if (dao == null) {
            return null;
        }
        try {
            long jZ = xxa.a.z();
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                List<HistoryBookEntity> hallHistory = dao.getHallHistory(String.valueOf(jZ));
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("HistoryBook", "HistoryRepository.getHallDisplayHistoryList", "getHallHistory", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                        return hallHistory;
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                return hallHistory;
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
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("HistoryBook", "HistoryRepository.getHallDisplayHistoryList", "getHallHistory", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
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
    public final List<HistoryBookEntity> getHistoryList() {
        VictorRoomDao dao = getDao();
        if (dao == null) {
            return null;
        }
        try {
            long jZ = xxa.a.z();
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                List<HistoryBookEntity> history = dao.getHistory(String.valueOf(jZ));
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("HistoryBook", "HistoryRepository.getHistoryList", "getHistory", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                        return history;
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                return history;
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
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("HistoryBook", "HistoryRepository.getHistoryList", "getHistory", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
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

    @NotNull
    public final String getKey(@NotNull String bookId) {
        bookId.getClass();
        return xxa.a.z() + "_" + bookId;
    }

    @Nullable
    public final HistoryBookEntity getLatestCommonBookHistory() {
        VictorRoomDao dao = getDao();
        if (dao == null) {
            return null;
        }
        try {
            long jZ = xxa.a.z();
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                HistoryBookEntity latestCommonHistory = dao.getLatestCommonHistory(String.valueOf(jZ));
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("HistoryBook", "HistoryRepository.getLatestCommonBookHistory", "getLatestCommonHistory", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                        return latestCommonHistory;
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                return latestCommonHistory;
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
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("HistoryBook", "HistoryRepository.getLatestCommonBookHistory", "getLatestCommonHistory", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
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

    public final void record(@NotNull HistoryBookEntity entity) {
        entity.getClass();
        VictorRoomDao dao = getDao();
        if (dao == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(entity.getBookId())) {
                return;
            }
            dao.upsertHistory(entity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void updateCollect(@Nullable String bookId, boolean isCollect) {
        VictorRoomDao dao;
        if (bookId == null || (dao = getDao()) == null) {
            return;
        }
        try {
            dao.updateHistoryCollect(getKey(bookId), isCollect);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void updateHistoryEntity(@NotNull String bookId, @NotNull String bookTitle, @NotNull String bookPic, int chapterCount) {
        qub.D(bookId, bookTitle, bookPic);
        VictorRoomDao dao = getDao();
        if (dao == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(bookId)) {
                return;
            }
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                List<HistoryBookEntity> listFindHistoryByBookId = dao.findHistoryByBookId(bookId);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("HistoryBook", "HistoryRepository.updateHistoryEntity", "findHistoryByBookId", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                if (ji1.s(listFindHistoryByBookId)) {
                    return;
                }
                HistoryBookEntity historyBookEntity = listFindHistoryByBookId.get(0);
                historyBookEntity.setBookTitle(bookTitle);
                historyBookEntity.setBookPic(bookPic);
                historyBookEntity.setChapterCount(chapterCount);
                record(historyBookEntity);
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
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("HistoryBook", "HistoryRepository.updateHistoryEntity", "findHistoryByBookId", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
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
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/newleaf/app/android/victor/database/HistoryRepository$Companion;", "", "<init>", "()V", "instance", "Lcom/newleaf/app/android/victor/database/HistoryRepository;", Constants.GET_INSTANCE, "()Lcom/newleaf/app/android/victor/database/HistoryRepository;", "instance$delegate", "Lkotlin/Lazy;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HistoryRepository getInstance() {
            return (HistoryRepository) HistoryRepository.instance$delegate.getValue();
        }

        private Companion() {
        }
    }

    public final void delete(@NotNull List<? extends HistoryBookEntity> list) {
        list.getClass();
        VictorRoomDao dao = getDao();
        if (dao == null) {
            return;
        }
        try {
            dao.deleteHistory(list);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
