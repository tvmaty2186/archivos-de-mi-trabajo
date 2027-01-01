package com.newleaf.app.android.victor.database;

import com.newleaf.app.android.victor.database.room.VictorRoomDao;
import com.newleaf.app.android.victor.database.room.VictorRoomDatabase;
import com.unity3d.services.core.fid.Constants;
import defpackage.cd1;
import defpackage.gd7;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.r97;
import defpackage.zg0;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0007J\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0007J0\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006J6\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001aJ0\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/newleaf/app/android/victor/database/PlayStatisticsWatchRecordRepository;", "", "<init>", "()V", "taskVersions", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "dao", "Lcom/newleaf/app/android/victor/database/room/VictorRoomDao;", "getDao", "()Lcom/newleaf/app/android/victor/database/room/VictorRoomDao;", "activateTask", "taskId", "taskIndex", "currentTaskIndex", "(Ljava/lang/String;)Ljava/lang/Integer;", "isCurrentTask", "", "getItem", "Lcom/newleaf/app/android/victor/database/PlayStatisticsWatchRecordEntity;", "userId", "bookId", "chapterId", "save", "validWatchTime", "", "recordId", "Companion", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlayStatisticsWatchRecordRepository {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy instance$delegate = a.a(LazyThreadSafetyMode.SYNCHRONIZED, new r97(10));

    @NotNull
    private final ConcurrentHashMap<String, Integer> taskVersions = new ConcurrentHashMap<>();

    private PlayStatisticsWatchRecordRepository() {
    }

    private final VictorRoomDao getDao() {
        VictorRoomDatabase database;
        DatabaseHelper databaseHelper = DatabaseHelper.getInstance();
        VictorRoomDao victorRoomDaoVictorDao = (databaseHelper == null || (database = databaseHelper.getDatabase()) == null) ? null : database.victorDao();
        if (victorRoomDaoVictorDao != null) {
            return victorRoomDaoVictorDao;
        }
        j2b.h("活动观看记录数据库尚未可用");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlayStatisticsWatchRecordRepository instance_delegate$lambda$0() {
        return new PlayStatisticsWatchRecordRepository();
    }

    private final String recordId(String userId, String taskId, int taskIndex, String bookId, String chapterId) {
        if (!StringsKt.V(taskId) && taskIndex >= 0 && !StringsKt.V(bookId) && !StringsKt.V(chapterId)) {
            return CollectionsKt.U(cd1.i(userId, taskId, String.valueOf(taskIndex), bookId, chapterId), "", null, null, new gd7(7), 30);
        }
        zg0.p("活动、作品和剧集标识不能为空");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence recordId$lambda$1(String str) {
        str.getClass();
        return str.length() + ":" + str;
    }

    public final synchronized int activateTask(@NotNull String taskId, int taskIndex) {
        int iActivatePlayStatisticsTask;
        taskId.getClass();
        if (StringsKt.V(taskId) || taskIndex < 0) {
            throw new IllegalArgumentException("活动标识或版本无效");
        }
        iActivatePlayStatisticsTask = getDao().activatePlayStatisticsTask(taskId, taskIndex);
        this.taskVersions.put(taskId, Integer.valueOf(iActivatePlayStatisticsTask));
        return iActivatePlayStatisticsTask;
    }

    @Nullable
    public final Integer currentTaskIndex(@NotNull String taskId) {
        taskId.getClass();
        return this.taskVersions.get(taskId);
    }

    @Nullable
    public final PlayStatisticsWatchRecordEntity getItem(@NotNull String userId, @NotNull String taskId, int taskIndex, @NotNull String bookId, @NotNull String chapterId) {
        ij6.w(userId, taskId, bookId, chapterId);
        return getDao().findPlayStatisticsWatch(recordId(userId, taskId, taskIndex, bookId, chapterId));
    }

    public final boolean isCurrentTask(@NotNull String taskId, int taskIndex) {
        taskId.getClass();
        Integer num = this.taskVersions.get(taskId);
        return num != null && num.intValue() == taskIndex;
    }

    public final boolean save(@NotNull String userId, @NotNull String taskId, int taskIndex, @NotNull String bookId, @NotNull String chapterId, long validWatchTime) {
        ij6.w(userId, taskId, bookId, chapterId);
        if (validWatchTime >= 0) {
            return getDao().savePlayStatisticsWatch(new PlayStatisticsWatchRecordEntity(recordId(userId, taskId, taskIndex, bookId, chapterId), userId, taskId, taskIndex, bookId, chapterId, validWatchTime));
        }
        zg0.p("有效观看毫秒数不能为负数");
        return false;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/newleaf/app/android/victor/database/PlayStatisticsWatchRecordRepository$Companion;", "", "<init>", "()V", "instance", "Lcom/newleaf/app/android/victor/database/PlayStatisticsWatchRecordRepository;", Constants.GET_INSTANCE, "()Lcom/newleaf/app/android/victor/database/PlayStatisticsWatchRecordRepository;", "instance$delegate", "Lkotlin/Lazy;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlayStatisticsWatchRecordRepository getInstance() {
            return (PlayStatisticsWatchRecordRepository) PlayStatisticsWatchRecordRepository.instance$delegate.getValue();
        }

        private Companion() {
        }
    }
}
