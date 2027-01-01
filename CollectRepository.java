package com.newleaf.app.android.victor.database;

import android.os.SystemClock;
import com.newleaf.app.android.victor.database.room.VictorRoomDao;
import com.newleaf.app.android.victor.database.room.VictorRoomDatabase;
import com.unity3d.services.core.fid.Constants;
import defpackage.ba1;
import defpackage.dd1;
import defpackage.px8;
import defpackage.xxa;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tJ\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tJ\u0010\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0016\u0010\u0010\u001a\u00020\r2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\tJ\u0018\u0010\u0012\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/database/CollectRepository;", "", "<init>", "()V", "dao", "Lcom/newleaf/app/android/victor/database/room/VictorRoomDao;", "getDao", "()Lcom/newleaf/app/android/victor/database/room/VictorRoomDao;", "getCollectAll", "", "Lcom/newleaf/app/android/victor/database/CollectBookEntity;", "getNeedSyncDataList", "delCollectData", "", "bookId", "", "delCollectDataByBookId", "ids", "updateSyncNetwork", "isSyncNetwork", "", "getKey", "Companion", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CollectRepository {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy instance$delegate = a.a(LazyThreadSafetyMode.SYNCHRONIZED, new ba1(3));

    private CollectRepository() {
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
    public static final CollectRepository instance_delegate$lambda$0() {
        return new CollectRepository();
    }

    public final void delCollectData(@Nullable String bookId) {
        VictorRoomDao dao = getDao();
        if (dao == null || bookId == null) {
            return;
        }
        try {
            dao.deleteCollectBook(getKey(bookId));
        } catch (Exception e) {
            e.printStackTrace();
        }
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
            dao.deleteCollectBooks(arrayList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Nullable
    public final List<CollectBookEntity> getCollectAll() {
        VictorRoomDao dao = getDao();
        if (dao == null) {
            return null;
        }
        try {
            long jZ = xxa.a.z();
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                List<CollectBookEntity> collectBooks = dao.getCollectBooks(String.valueOf(jZ));
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("CollectBook", "CollectRepository.getCollectAll", "getCollectBooks", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                        return collectBooks;
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                return collectBooks;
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
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("CollectBook", "CollectRepository.getCollectAll", "getCollectBooks", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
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
    public final List<CollectBookEntity> getNeedSyncDataList() {
        VictorRoomDao dao = getDao();
        if (dao == null) {
            return null;
        }
        try {
            long jZ = xxa.a.z();
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                List<CollectBookEntity> unsyncedCollectBooks = dao.getUnsyncedCollectBooks(String.valueOf(jZ));
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("CollectBook", "CollectRepository.getNeedSyncDataList", "getUnsyncedCollectBooks", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                        return unsyncedCollectBooks;
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                return unsyncedCollectBooks;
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
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("CollectBook", "CollectRepository.getNeedSyncDataList", "getUnsyncedCollectBooks", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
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

    public final void updateSyncNetwork(@Nullable String bookId, boolean isSyncNetwork) {
        VictorRoomDao dao;
        if (bookId == null || (dao = getDao()) == null) {
            return;
        }
        try {
            dao.updateCollectSyncState(getKey(bookId), isSyncNetwork);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/newleaf/app/android/victor/database/CollectRepository$Companion;", "", "<init>", "()V", "instance", "Lcom/newleaf/app/android/victor/database/CollectRepository;", Constants.GET_INSTANCE, "()Lcom/newleaf/app/android/victor/database/CollectRepository;", "instance$delegate", "Lkotlin/Lazy;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CollectRepository getInstance() {
            return (CollectRepository) CollectRepository.instance$delegate.getValue();
        }

        private Companion() {
        }
    }
}
