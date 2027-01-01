package com.newleaf.app.android.victor.database;

import android.os.SystemClock;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.newleaf.app.android.victor.database.room.VictorRoomDao;
import com.newleaf.app.android.victor.database.room.VictorRoomDatabase;
import com.unity3d.services.core.fid.Constants;
import defpackage.px8;
import defpackage.vc8;
import defpackage.xxa;
import java.io.IOException;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tJ\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0006\u0010\u0010\u001a\u00020\fJ\u0014\u0010\r\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0010\u0010\u0012\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0006\u0010\u0013\u001a\u00020\u0014R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/newleaf/app/android/victor/database/SearchHistoryRepository;", "", "<init>", "()V", "dao", "Lcom/newleaf/app/android/victor/database/room/VictorRoomDao;", "getDao", "()Lcom/newleaf/app/android/victor/database/room/VictorRoomDao;", "getHistoryList", "", "Lcom/newleaf/app/android/victor/database/SearchHistoryEntity;", "deleteLast", "", RequestParameters.SUBRESOURCE_DELETE, "words", "", "deleteAll", "list", "insertHistory", "getHistorySize", "", "Companion", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SearchHistoryRepository {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy instance$delegate = a.a(LazyThreadSafetyMode.SYNCHRONIZED, new vc8(24));

    private SearchHistoryRepository() {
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
    public static final SearchHistoryRepository instance_delegate$lambda$0() {
        return new SearchHistoryRepository();
    }

    public final void delete(@Nullable String words) {
        VictorRoomDao dao = getDao();
        if (dao == null || words == null) {
            return;
        }
        try {
            dao.deleteSearchHistory(words);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void deleteAll() {
        VictorRoomDao dao = getDao();
        if (dao == null) {
            return;
        }
        try {
            dao.deleteAllSearchHistory();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public final void deleteLast() {
        VictorRoomDao dao = getDao();
        if (dao == null) {
            return;
        }
        try {
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                SearchHistoryEntity oldestSearchHistory = dao.getOldestSearchHistory();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("SearchHistory", "SearchHistoryRepository.deleteLast", "getOldestSearchHistory", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                if (oldestSearchHistory != null) {
                    String searchKey = oldestSearchHistory.getSearchKey();
                    searchKey.getClass();
                    dao.deleteSearchHistory(searchKey);
                }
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
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("SearchHistory", "SearchHistoryRepository.deleteLast", "getOldestSearchHistory", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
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

    @Nullable
    public final List<SearchHistoryEntity> getHistoryList() {
        VictorRoomDao dao = getDao();
        if (dao == null) {
            return null;
        }
        try {
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                List<SearchHistoryEntity> searchHistory = dao.getSearchHistory();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("SearchHistory", "SearchHistoryRepository.getHistoryList", "getSearchHistory", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                        return searchHistory;
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                return searchHistory;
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
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("SearchHistory", "SearchHistoryRepository.getHistoryList", "getSearchHistory", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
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

    public final int getHistorySize() {
        VictorRoomDao dao = getDao();
        if (dao == null) {
            return 0;
        }
        try {
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                int iCountSearchHistory = dao.countSearchHistory();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("SearchHistory", "SearchHistoryRepository.getHistorySize", "countSearchHistory", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                return iCountSearchHistory;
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
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("SearchHistory", "SearchHistoryRepository.getHistorySize", "countSearchHistory", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
                        Result.m806constructorimpl(Unit.a);
                        throw th3;
                    } catch (Throwable th4) {
                        px8 px8Var4 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th4));
                        throw th3;
                    }
                }
            }
        } catch (Exception unused) {
            return 0;
        }
    }

    public final void insertHistory(@Nullable String words) {
        VictorRoomDao dao = getDao();
        if (dao == null || words == null || StringsKt.x0(words).toString().length() == 0) {
            return;
        }
        try {
            dao.upsertSearchHistory(new SearchHistoryEntity(StringsKt.x0(words).toString(), Long.valueOf(System.currentTimeMillis()), xxa.a.A()));
            if (getHistorySize() > 20) {
                deleteLast();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/newleaf/app/android/victor/database/SearchHistoryRepository$Companion;", "", "<init>", "()V", "instance", "Lcom/newleaf/app/android/victor/database/SearchHistoryRepository;", Constants.GET_INSTANCE, "()Lcom/newleaf/app/android/victor/database/SearchHistoryRepository;", "instance$delegate", "Lkotlin/Lazy;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SearchHistoryRepository getInstance() {
            return (SearchHistoryRepository) SearchHistoryRepository.instance$delegate.getValue();
        }

        private Companion() {
        }
    }

    public final void delete(@NotNull List<? extends SearchHistoryEntity> list) {
        list.getClass();
        VictorRoomDao dao = getDao();
        if (dao == null) {
            return;
        }
        try {
            dao.deleteSearchHistory(list);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
