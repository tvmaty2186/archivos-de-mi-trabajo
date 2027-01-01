package com.newleaf.app.android.victor.database;

import android.os.SystemClock;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.newleaf.app.android.victor.database.room.VictorRoomDao;
import com.newleaf.app.android.victor.database.room.VictorRoomDatabase;
import com.unity3d.services.core.fid.Constants;
import defpackage.bza;
import defpackage.ld2;
import defpackage.nt2;
import defpackage.px8;
import defpackage.qy3;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0015\u001a\u00020\u0011J\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0017R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/newleaf/app/android/victor/database/ForyouCacheRepository;", "", "<init>", "()V", "dao", "Lcom/newleaf/app/android/victor/database/room/VictorRoomDao;", "getDao", "()Lcom/newleaf/app/android/victor/database/room/VictorRoomDao;", "limitCount", "", "dbThreadPool", "Ljava/util/concurrent/ThreadPoolExecutor;", "getDbThreadPool", "()Ljava/util/concurrent/ThreadPoolExecutor;", "dbThreadPool$delegate", "Lkotlin/Lazy;", "insert", "", "entity", "Lcom/newleaf/app/android/victor/database/ForyouCacheEntity;", RequestParameters.SUBRESOURCE_DELETE, "deleteLast", "queryPlayRecord", "", "Companion", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ForyouCacheRepository {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy instance$delegate = a.a(LazyThreadSafetyMode.SYNCHRONIZED, new nt2(29));
    private final int limitCount = 20;

    /* JADX INFO: renamed from: dbThreadPool$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dbThreadPool = a.b(new qy3(0));

    private ForyouCacheRepository() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ThreadPoolExecutor dbThreadPool_delegate$lambda$0() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new bza("ForyouCacheDbPool", 10));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    private final VictorRoomDao getDao() {
        VictorRoomDatabase database;
        DatabaseHelper databaseHelper = DatabaseHelper.getInstance();
        if (databaseHelper == null || (database = databaseHelper.getDatabase()) == null) {
            return null;
        }
        return database.victorDao();
    }

    private final ThreadPoolExecutor getDbThreadPool() {
        return (ThreadPoolExecutor) this.dbThreadPool.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void insert$lambda$0(ForyouCacheRepository foryouCacheRepository, ForyouCacheEntity foryouCacheEntity) {
        try {
            VictorRoomDao dao = foryouCacheRepository.getDao();
            if (dao == null) {
                return;
            }
            dao.upsertForyou(foryouCacheEntity);
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                long jCountForyou = dao.countForyou();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("FORYOU_CACHE_ENTITY", "ForyouCacheRepository.insert", "countForyou", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                if (jCountForyou > foryouCacheRepository.limitCount) {
                    foryouCacheRepository.deleteLast();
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
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("FORYOU_CACHE_ENTITY", "ForyouCacheRepository.insert", "countForyou", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final ForyouCacheRepository instance_delegate$lambda$0() {
        return new ForyouCacheRepository();
    }

    public final void delete(@NotNull ForyouCacheEntity entity) {
        entity.getClass();
        try {
            VictorRoomDao dao = getDao();
            if (dao != null) {
                dao.deleteForyou(entity);
            }
        } catch (Exception e) {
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
                ForyouCacheEntity oldestForyou = dao.getOldestForyou();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("FORYOU_CACHE_ENTITY", "ForyouCacheRepository.deleteLast", "getOldestForyou", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                if (oldestForyou != null) {
                    dao.deleteForyou(oldestForyou);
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
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("FORYOU_CACHE_ENTITY", "ForyouCacheRepository.deleteLast", "getOldestForyou", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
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

    public final void insert(@NotNull ForyouCacheEntity entity) {
        entity.getClass();
        getDbThreadPool().execute(new ld2(22, this, entity));
    }

    @NotNull
    public final List<ForyouCacheEntity> queryPlayRecord() {
        VictorRoomDao dao = getDao();
        if (dao == null) {
            return EmptyList.INSTANCE;
        }
        try {
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                List<ForyouCacheEntity> recentForyou = dao.getRecentForyou(this.limitCount);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("FORYOU_CACHE_ENTITY", "ForyouCacheRepository.queryPlayRecord", "getRecentForyou", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                        return recentForyou;
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                return recentForyou;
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
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("FORYOU_CACHE_ENTITY", "ForyouCacheRepository.queryPlayRecord", "getRecentForyou", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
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

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/newleaf/app/android/victor/database/ForyouCacheRepository$Companion;", "", "<init>", "()V", "instance", "Lcom/newleaf/app/android/victor/database/ForyouCacheRepository;", Constants.GET_INSTANCE, "()Lcom/newleaf/app/android/victor/database/ForyouCacheRepository;", "instance$delegate", "Lkotlin/Lazy;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ForyouCacheRepository getInstance() {
            return (ForyouCacheRepository) ForyouCacheRepository.instance$delegate.getValue();
        }

        private Companion() {
        }
    }
}
