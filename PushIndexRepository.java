package com.newleaf.app.android.victor.database;

import android.os.SystemClock;
import com.newleaf.app.android.victor.database.room.VictorRoomDao;
import com.newleaf.app.android.victor.database.room.VictorRoomDatabase;
import defpackage.px8;
import defpackage.xxa;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tJ\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0018\u0010\r\u001a\u00020\t2\u0010\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000bJ$\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00112\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fJ\u000e\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\fJ\f\u0010\u0017\u001a\u00020\u0012*\u00020\fH\u0002R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/database/PushIndexRepository;", "", "<init>", "()V", "dao", "Lcom/newleaf/app/android/victor/database/room/VictorRoomDao;", "getDao", "()Lcom/newleaf/app/android/victor/database/room/VictorRoomDao;", "deleteAll", "", "queryPushConfigAll", "", "Lcom/newleaf/app/android/victor/database/PushIndexEntity;", "checkRemoveConfig", "ids", "", "getCachePushConfigAndDeleteExpireCache", "Lkotlin/Pair;", "", "pushId", "hashMd5", "insertOrReplace", "entity", "isExpireDate", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PushIndexRepository {

    @NotNull
    public static final PushIndexRepository INSTANCE = new PushIndexRepository();

    private PushIndexRepository() {
    }

    private final VictorRoomDao getDao() {
        VictorRoomDatabase database;
        DatabaseHelper databaseHelper = DatabaseHelper.getInstance();
        if (databaseHelper == null || (database = databaseHelper.getDatabase()) == null) {
            return null;
        }
        return database.victorDao();
    }

    private final boolean isExpireDate(PushIndexEntity pushIndexEntity) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(new Date(pushIndexEntity.createTime));
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        if (calendar2.get(6) != calendar.get(6)) {
            pushIndexEntity.curRetryCount = 0;
        }
        calendar2.add(6, pushIndexEntity.cacheExpireDays);
        return calendar2.before(calendar) || calendar2.equals(calendar);
    }

    public final void checkRemoveConfig(@Nullable List<String> ids) {
        List<String> list = ids;
        if (list == null || list.isEmpty()) {
            return;
        }
        List<PushIndexEntity> listQueryPushConfigAll = queryPushConfigAll();
        if (listQueryPushConfigAll.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (PushIndexEntity pushIndexEntity : listQueryPushConfigAll) {
            List<String> list2 = ids;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (!Intrinsics.b(pushIndexEntity.pushId, (String) it.next()));
            }
            arrayList.add(pushIndexEntity);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        try {
            VictorRoomDao dao = INSTANCE.getDao();
            if (dao != null) {
                dao.deletePushIndexes(arrayList);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void deleteAll() {
        try {
            VictorRoomDao dao = INSTANCE.getDao();
            if (dao == null) {
                return;
            }
            dao.deleteAllPushIndexes();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @NotNull
    public final Pair<Boolean, PushIndexEntity> getCachePushConfigAndDeleteExpireCache(@NotNull String pushId, @NotNull String hashMd5) {
        pushId.getClass();
        hashMd5.getClass();
        try {
            VictorRoomDao dao = INSTANCE.getDao();
            if (dao == null) {
                return new Pair<>(Boolean.FALSE, null);
            }
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                PushIndexEntity pushIndexEntityFindPushIndex = dao.findPushIndex(pushId);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("PUSH_INDEX_ENTITY", "PushIndexRepository.getCachePushConfigAndDeleteExpireCache", "findPushIndex", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                if (pushIndexEntityFindPushIndex != null) {
                    if (Intrinsics.b(pushIndexEntityFindPushIndex.userId, xxa.a.A())) {
                        return !hashMd5.equals(pushIndexEntityFindPushIndex.messageHash) ? new Pair<>(Boolean.TRUE, pushIndexEntityFindPushIndex) : new Pair<>(Boolean.valueOf(INSTANCE.isExpireDate(pushIndexEntityFindPushIndex)), pushIndexEntityFindPushIndex);
                    }
                    dao.deletePushIndex(pushIndexEntityFindPushIndex);
                    return new Pair<>(Boolean.FALSE, null);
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
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("PUSH_INDEX_ENTITY", "PushIndexRepository.getCachePushConfigAndDeleteExpireCache", "findPushIndex", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
                        Result.m806constructorimpl(Unit.a);
                        throw th3;
                    } catch (Throwable th4) {
                        px8 px8Var4 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th4));
                        throw th3;
                    }
                    return new Pair<>(Boolean.FALSE, null);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Pair<>(Boolean.FALSE, null);
    }

    public final void insertOrReplace(@NotNull PushIndexEntity entity) {
        entity.getClass();
        try {
            VictorRoomDao dao = INSTANCE.getDao();
            if (dao != null) {
                dao.upsertPushIndex(entity);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @NotNull
    public final List<PushIndexEntity> queryPushConfigAll() {
        try {
            VictorRoomDao dao = INSTANCE.getDao();
            if (dao == null) {
                return EmptyList.INSTANCE;
            }
            String strA = xxa.a.A();
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                List<PushIndexEntity> pushIndexes = dao.getPushIndexes(strA);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("PUSH_INDEX_ENTITY", "PushIndexRepository.queryPushConfigAll", "getPushIndexes", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                        return pushIndexes;
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                return pushIndexes;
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
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("PUSH_INDEX_ENTITY", "PushIndexRepository.queryPushConfigAll", "getPushIndexes", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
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
}
