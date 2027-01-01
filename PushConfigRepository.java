package com.newleaf.app.android.victor.database;

import android.os.SystemClock;
import com.newleaf.app.android.victor.database.room.VictorRoomDao;
import com.newleaf.app.android.victor.database.room.VictorRoomDatabase;
import defpackage.px8;
import defpackage.r97;
import defpackage.vc8;
import defpackage.xxa;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0011J\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010!\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010$\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010 R\u0016\u0010(\u001a\u0004\u0018\u00010%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/newleaf/app/android/victor/database/PushConfigRepository;", "", "<init>", "()V", "", "deleteAll", "", "pushTimeType", "Ljava/util/Calendar;", "getCalendar", "(I)Ljava/util/Calendar;", "Ljava/text/SimpleDateFormat;", "getDateFormat", "(I)Ljava/text/SimpleDateFormat;", "Lcom/newleaf/app/android/victor/database/PushConfigEntity;", "entity", "insertOrReplace", "(Lcom/newleaf/app/android/victor/database/PushConfigEntity;)V", "update", "", "queryByUserIdAll", "()Ljava/util/List;", "Lkotlin/Function1;", "", "filter", "queryAllAndClearExpired", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "TIMEZONE_USA", "I", "dateFormatUS$delegate", "Lkotlin/Lazy;", "getDateFormatUS", "()Ljava/text/SimpleDateFormat;", "dateFormatUS", "dateFormatLocal$delegate", "getDateFormatLocal", "dateFormatLocal", "Lcom/newleaf/app/android/victor/database/room/VictorRoomDao;", "getDao", "()Lcom/newleaf/app/android/victor/database/room/VictorRoomDao;", "dao", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PushConfigRepository {
    private static final int TIMEZONE_USA = 1;

    @NotNull
    public static final PushConfigRepository INSTANCE = new PushConfigRepository();

    /* JADX INFO: renamed from: dateFormatUS$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy dateFormatUS = a.b(new r97(29));

    /* JADX INFO: renamed from: dateFormatLocal$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy dateFormatLocal = a.b(new vc8(0));

    private PushConfigRepository() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SimpleDateFormat dateFormatLocal_delegate$lambda$0() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SimpleDateFormat dateFormatUS_delegate$lambda$0() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("America/Los_Angeles"));
        return simpleDateFormat;
    }

    private final VictorRoomDao getDao() {
        VictorRoomDatabase database;
        DatabaseHelper databaseHelper = DatabaseHelper.getInstance();
        if (databaseHelper == null || (database = databaseHelper.getDatabase()) == null) {
            return null;
        }
        return database.victorDao();
    }

    public final void deleteAll() {
        try {
            VictorRoomDao dao = INSTANCE.getDao();
            if (dao == null) {
                return;
            }
            dao.deleteAllPushConfigs();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @NotNull
    public final Calendar getCalendar(int pushTimeType) {
        if (pushTimeType == 1) {
            Calendar calendar = Calendar.getInstance(Locale.US);
            calendar.setTimeZone(DesugarTimeZone.getTimeZone("America/Los_Angeles"));
            return calendar;
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.getClass();
        return calendar2;
    }

    @NotNull
    public final SimpleDateFormat getDateFormat(int pushTimeType) {
        return pushTimeType == 1 ? getDateFormatUS() : getDateFormatLocal();
    }

    @NotNull
    public final SimpleDateFormat getDateFormatLocal() {
        return (SimpleDateFormat) dateFormatLocal.getValue();
    }

    @NotNull
    public final SimpleDateFormat getDateFormatUS() {
        return (SimpleDateFormat) dateFormatUS.getValue();
    }

    public final void insertOrReplace(@NotNull PushConfigEntity entity) {
        entity.getClass();
        try {
            VictorRoomDao dao = INSTANCE.getDao();
            if (dao != null) {
                dao.upsertPushConfig(entity);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @NotNull
    public final List<PushConfigEntity> queryAllAndClearExpired(@NotNull Function1<? super PushConfigEntity, Boolean> filter) {
        Date date;
        filter.getClass();
        try {
            List<PushConfigEntity> listQueryByUserIdAll = INSTANCE.queryByUserIdAll();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (PushConfigEntity pushConfigEntity : listQueryByUserIdAll) {
                PushConfigRepository pushConfigRepository = INSTANCE;
                Calendar calendar = pushConfigRepository.getCalendar(pushConfigEntity.pushTimeType);
                try {
                    date = pushConfigRepository.getDateFormat(pushConfigEntity.pushTimeType).parse(pushConfigEntity.endTime);
                } catch (Exception unused) {
                    date = null;
                }
                if (date == null) {
                    arrayList2.add(pushConfigEntity);
                } else if (date.after(calendar.getTime()) && ((Boolean) filter.invoke(pushConfigEntity)).booleanValue()) {
                    arrayList.add(pushConfigEntity);
                } else {
                    arrayList2.add(pushConfigEntity);
                }
            }
            VictorRoomDao dao = INSTANCE.getDao();
            if (dao != null) {
                dao.deletePushConfigs(arrayList2);
            }
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            return EmptyList.INSTANCE;
        }
    }

    @NotNull
    public final List<PushConfigEntity> queryByUserIdAll() {
        try {
            VictorRoomDao dao = INSTANCE.getDao();
            if (dao == null) {
                return EmptyList.INSTANCE;
            }
            String strA = xxa.a.A();
            RoomQueryPerformanceMonitor roomQueryPerformanceMonitor = RoomQueryPerformanceMonitor.INSTANCE;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                List<PushConfigEntity> pushConfigs = dao.getPushConfigs(strA);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 >= 30) {
                    try {
                        px8 px8Var = Result.Companion;
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("PUSH_CONFIG_ENTITY", "PushConfigRepository.queryByUserIdAll", "getPushConfigs", jElapsedRealtime2, name, "success", null));
                        Result.m806constructorimpl(Unit.a);
                        return pushConfigs;
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                }
                return pushConfigs;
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
                        roomQueryPerformanceMonitor.reportSlowQuery(new SlowRoomQueryReport("PUSH_CONFIG_ENTITY", "PushConfigRepository.queryByUserIdAll", "getPushConfigs", jElapsedRealtime3, name2, "fail", th2.getClass().getSimpleName()));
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

    public final void update(@NotNull PushConfigEntity entity) {
        entity.getClass();
        try {
            VictorRoomDao dao = INSTANCE.getDao();
            if (dao != null) {
                dao.updatePushConfig(entity);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
