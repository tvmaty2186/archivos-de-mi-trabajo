package com.newleaf.app.android.victor.database.room;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.newleaf.app.android.victor.database.BookWatchRecordEntity;
import com.newleaf.app.android.victor.database.CacheBookEntity;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.database.ComicBookCacheEntity;
import com.newleaf.app.android.victor.database.ForyouCacheEntity;
import com.newleaf.app.android.victor.database.HistoryBookEntity;
import com.newleaf.app.android.victor.database.InteractBookWatchRecordEntity;
import com.newleaf.app.android.victor.database.MapleAdEntity;
import com.newleaf.app.android.victor.database.NoticeSubscribeEntity;
import com.newleaf.app.android.victor.database.NovelBookCacheEntity;
import com.newleaf.app.android.victor.database.PlayStatisticsTaskVersionEntity;
import com.newleaf.app.android.victor.database.PlayStatisticsWatchRecordEntity;
import com.newleaf.app.android.victor.database.PushConfigEntity;
import com.newleaf.app.android.victor.database.PushIndexEntity;
import com.newleaf.app.android.victor.database.SearchHistoryEntity;
import com.newleaf.app.android.victor.database.VideoChapterAdEntity;
import com.newleaf.app.android.victor.report.entity.PerformanceParams;
import com.newleaf.app.android.victor.report.entity.ReportParams;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TJKeyValueStorageKt;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H'J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007H'J\u0017\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0005H'¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0011H'J\u0018\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\rH'J\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\rH\u0017J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u0003H\u0017J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0018H'J\u0010\u0010\u0019\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0018H'J\u0010\u0010\u001a\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0018H'J\"\u0010\u001b\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005H'J\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00180 H'J\u0010\u0010!\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\"H'J\u0010\u0010#\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\"H'J\u0010\u0010$\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\"H'J\u0012\u0010%\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0004\u001a\u00020\u0007H'J*\u0010&\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005H'J\u000e\u0010(\u001a\b\u0012\u0004\u0012\u00020\"0 H'J\u0010\u0010)\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020*H'J\u0010\u0010+\u001a\u00020\n2\u0006\u0010\b\u001a\u00020*H'J&\u0010,\u001a\b\u0012\u0004\u0012\u00020*0 2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005H'J\u001e\u0010,\u001a\b\u0012\u0004\u0012\u00020*0 2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0005H'J\u001a\u0010.\u001a\u0004\u0018\u00010*2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0005H'J\u0018\u0010/\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0005H'J\u0016\u00100\u001a\b\u0012\u0004\u0012\u0002010 2\u0006\u0010\u001c\u001a\u00020\u0005H'J\u0016\u00102\u001a\b\u0012\u0004\u0012\u0002010 2\u0006\u0010\u001c\u001a\u00020\u0005H'J\u0010\u00103\u001a\u00020\n2\u0006\u00104\u001a\u00020\u0005H'J\u0016\u00105\u001a\u00020\n2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050 H'J\u0018\u00107\u001a\u00020\n2\u0006\u00104\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0016H'J\u0010\u00109\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020:H'J\u0010\u0010;\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u0005H'J\u0012\u0010<\u001a\u0004\u0018\u00010:2\u0006\u00104\u001a\u00020\u0005H'J\u0010\u0010=\u001a\u00020\n2\u0006\u00104\u001a\u00020\u0005H'J\u0010\u0010>\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020?H'J\u0010\u0010@\u001a\u00020\n2\u0006\u0010\b\u001a\u00020?H'J\b\u0010A\u001a\u00020\u0007H'J\n\u0010B\u001a\u0004\u0018\u00010?H'J\u0016\u0010C\u001a\b\u0012\u0004\u0012\u00020?0 2\u0006\u0010D\u001a\u00020\rH'J\u0016\u0010E\u001a\b\u0012\u0004\u0012\u00020F0 2\u0006\u0010\u001c\u001a\u00020\u0005H'J\u0012\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010\u001c\u001a\u00020\u0005H'J\u0016\u0010H\u001a\b\u0012\u0004\u0012\u00020F0 2\u0006\u0010\u001c\u001a\u00020\u0005H'J\u0016\u0010I\u001a\b\u0012\u0004\u0012\u00020F0 2\u0006\u0010\u001c\u001a\u00020\u0005H'J\u0010\u0010J\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020FH'J\u0016\u0010K\u001a\b\u0012\u0004\u0012\u00020F0 2\u0006\u0010\u001d\u001a\u00020\u0005H'J\u0010\u0010L\u001a\u00020\n2\u0006\u00104\u001a\u00020\u0005H'J\u0016\u0010L\u001a\u00020\n2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020F0 H'J\u0016\u0010N\u001a\u00020\n2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050 H'J\u0018\u0010O\u001a\u00020\n2\u0006\u00104\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0016H'J\u0010\u0010P\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020QH'J\u0010\u0010R\u001a\u00020\n2\u0006\u0010\b\u001a\u00020QH'J\u000e\u0010S\u001a\b\u0012\u0004\u0012\u00020Q0 H'J\u0016\u0010S\u001a\b\u0012\u0004\u0012\u00020Q0 2\u0006\u0010T\u001a\u00020\rH'J\u0012\u0010U\u001a\u0004\u0018\u00010Q2\u0006\u0010\u001e\u001a\u00020\u0005H'J\u0010\u0010V\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020WH'J\u001a\u0010X\u001a\u0004\u0018\u00010W2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005H'J\u0010\u0010Y\u001a\u00020\n2\u0006\u0010\b\u001a\u00020WH'J\u0016\u0010Z\u001a\b\u0012\u0004\u0012\u00020W0 2\u0006\u0010\u001c\u001a\u00020\u0005H'J$\u0010[\u001a\b\u0012\u0004\u0012\u00020W0 2\u0006\u0010\u001c\u001a\u00020\u00052\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00050 H'J\u0010\u0010]\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0005H'J\u001e\u0010^\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00052\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00050 H'J\u0010\u0010_\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020`H'J\u0010\u0010a\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u0005H'J\u0012\u0010b\u001a\u0004\u0018\u00010`2\u0006\u00104\u001a\u00020\u0005H'J\u0010\u0010c\u001a\u00020\n2\u0006\u00104\u001a\u00020\u0005H'J\b\u0010d\u001a\u00020\nH'J\u0010\u0010e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020fH'J\u0010\u0010g\u001a\u00020\n2\u0006\u0010\b\u001a\u00020fH'J\u0016\u0010h\u001a\b\u0012\u0004\u0012\u00020f0 2\u0006\u0010\u001c\u001a\u00020\u0005H'J\u0016\u0010i\u001a\u00020\n2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020f0 H'J\b\u0010j\u001a\u00020\nH'J\u0016\u0010k\u001a\b\u0012\u0004\u0012\u00020l0 2\u0006\u0010\u001c\u001a\u00020\u0005H'J\u0012\u0010m\u001a\u0004\u0018\u00010l2\u0006\u0010n\u001a\u00020\u0005H'J\u0010\u0010o\u001a\u00020\n2\u0006\u0010\b\u001a\u00020lH'J\u0016\u0010p\u001a\u00020\n2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020l0 H'J\u0010\u0010q\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020lH'J\u000e\u0010r\u001a\b\u0012\u0004\u0012\u00020s0 H'J\n\u0010t\u001a\u0004\u0018\u00010sH'J\u0010\u0010u\u001a\u00020\n2\u0006\u00104\u001a\u00020\u0005H'J\b\u0010v\u001a\u00020\nH'J\u0016\u0010u\u001a\u00020\n2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020s0 H'J\u0010\u0010w\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020sH'J\b\u0010x\u001a\u00020\rH'J\u0010\u0010y\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020zH'J\u0012\u0010{\u001a\u0004\u0018\u00010z2\u0006\u00104\u001a\u00020\u0005H'J\u0010\u0010|\u001a\u00020\n2\u0006\u0010}\u001a\u00020~H'J\u0010\u0010\u007f\u001a\u00020\u00072\u0006\u0010}\u001a\u00020~H'J\u000f\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020~0 H'J\u0018\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00020~0\u0082\u00012\u0006\u0010D\u001a\u00020\rH'J\u0017\u0010\u0083\u0001\u001a\u00020\n2\f\u0010}\u001a\b\u0012\u0004\u0012\u00020~0 H'J\u0017\u0010\u0084\u0001\u001a\u00020\n2\f\u0010}\u001a\b\u0012\u0004\u0012\u00020~0 H'J\u0011\u0010\u0085\u0001\u001a\u00020\n2\u0006\u0010}\u001a\u00020~H'J\u0012\u0010\u0086\u0001\u001a\u00020\n2\u0007\u0010}\u001a\u00030\u0087\u0001H'J\u0010\u0010\u0088\u0001\u001a\t\u0012\u0005\u0012\u00030\u0087\u00010 H'J\u0018\u0010\u0089\u0001\u001a\t\u0012\u0005\u0012\u00030\u0087\u00010 2\u0006\u0010D\u001a\u00020\rH'J\u0018\u0010\u008a\u0001\u001a\u00020\n2\r\u0010}\u001a\t\u0012\u0005\u0012\u00030\u0087\u00010 H'J\u0018\u0010\u008b\u0001\u001a\u00020\n2\r\u0010}\u001a\t\u0012\u0005\u0012\u00030\u0087\u00010 H'J\u0011\u0010\u008b\u0001\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0007H'¨\u0006\u008c\u0001À\u0006\u0003"}, d2 = {"Lcom/newleaf/app/android/victor/database/room/VictorRoomDao;", "", "findPlayStatisticsWatch", "Lcom/newleaf/app/android/victor/database/PlayStatisticsWatchRecordEntity;", "id", "", "insertPlayStatisticsWatch", "", "entity", "increasePlayStatisticsWatch", "", "validWatchTime", "findPlayStatisticsTaskVersion", "", "taskId", "(Ljava/lang/String;)Ljava/lang/Integer;", "upsertPlayStatisticsTaskVersion", "Lcom/newleaf/app/android/victor/database/PlayStatisticsTaskVersionEntity;", "deleteOldPlayStatisticsWatch", "taskIndex", "activatePlayStatisticsTask", "savePlayStatisticsWatch", "", "upsertBookWatch", "Lcom/newleaf/app/android/victor/database/BookWatchRecordEntity;", "updateBookWatch", "deleteBookWatch", "findBookWatch", "userId", "bookId", "chapterId", "getAllBookWatch", "", "upsertInteractWatch", "Lcom/newleaf/app/android/victor/database/InteractBookWatchRecordEntity;", "updateInteractWatch", "deleteInteractWatch", "findInteractWatchById", "findInteractWatch", "clipId", "getAllInteractWatch", "upsertCacheBook", "Lcom/newleaf/app/android/victor/database/CacheBookEntity;", "deleteCacheBook", "findCacheBooks", "playletId", "findLatestCacheBook", "countCacheBooks", "getCollectBooks", "Lcom/newleaf/app/android/victor/database/CollectBookEntity;", "getUnsyncedCollectBooks", "deleteCollectBook", TJKeyValueStorageKt.KEY, "deleteCollectBooks", "keys", "updateCollectSyncState", "value", "upsertComicBook", "Lcom/newleaf/app/android/victor/database/ComicBookCacheEntity;", "countComicBook", "findComicBook", "deleteComicBook", "upsertForyou", "Lcom/newleaf/app/android/victor/database/ForyouCacheEntity;", "deleteForyou", "countForyou", "getOldestForyou", "getRecentForyou", "limit", "getCommonHistory", "Lcom/newleaf/app/android/victor/database/HistoryBookEntity;", "getLatestCommonHistory", "getHistory", "getHallHistory", "upsertHistory", "findHistoryByBookId", "deleteHistory", "entities", "deleteHistoryKeys", "updateHistoryCollect", "upsertMapleAd", "Lcom/newleaf/app/android/victor/database/MapleAdEntity;", "deleteMapleAd", "getMapleAds", RequestParameters.POSITION, "getMapleAd", "upsertNotice", "Lcom/newleaf/app/android/victor/database/NoticeSubscribeEntity;", "findNotice", "deleteNotice", "findNoticesForUser", "findNoticesByBookIds", "bookIds", "deleteNoticesForUser", "deleteNoticesByBookIds", "upsertNovelBook", "Lcom/newleaf/app/android/victor/database/NovelBookCacheEntity;", "countNovelBook", "findNovelBook", "deleteNovelBook", "deleteAllPushConfigs", "upsertPushConfig", "Lcom/newleaf/app/android/victor/database/PushConfigEntity;", "updatePushConfig", "getPushConfigs", "deletePushConfigs", "deleteAllPushIndexes", "getPushIndexes", "Lcom/newleaf/app/android/victor/database/PushIndexEntity;", "findPushIndex", "pushId", "deletePushIndex", "deletePushIndexes", "upsertPushIndex", "getSearchHistory", "Lcom/newleaf/app/android/victor/database/SearchHistoryEntity;", "getOldestSearchHistory", "deleteSearchHistory", "deleteAllSearchHistory", "upsertSearchHistory", "countSearchHistory", "upsertVideoChapterAd", "Lcom/newleaf/app/android/victor/database/VideoChapterAdEntity;", "findVideoChapterAd", "insertReport", TJAdUnitConstants.String.BEACON_PARAMS, "Lcom/newleaf/app/android/victor/report/entity/ReportParams;", "insertReportAndReturnId", "getHighLevelReports", "getPendingReports", "", "updateReports", "deleteReports", "deleteReport", "insertPerformance", "Lcom/newleaf/app/android/victor/report/entity/PerformanceParams;", "getHighLevelPerformance", "getPendingPerformance", "updatePerformance", "deletePerformance", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface VictorRoomDao {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static int activatePlayStatisticsTask(@NotNull VictorRoomDao victorRoomDao, @NotNull String str, int i2) {
            str.getClass();
            return VictorRoomDao.super.activatePlayStatisticsTask(str, i2);
        }

        @Deprecated
        public static boolean savePlayStatisticsWatch(@NotNull VictorRoomDao victorRoomDao, @NotNull PlayStatisticsWatchRecordEntity playStatisticsWatchRecordEntity) {
            playStatisticsWatchRecordEntity.getClass();
            return VictorRoomDao.super.savePlayStatisticsWatch(playStatisticsWatchRecordEntity);
        }
    }

    default int activatePlayStatisticsTask(@NotNull String taskId, int taskIndex) {
        taskId.getClass();
        Integer numFindPlayStatisticsTaskVersion = findPlayStatisticsTaskVersion(taskId);
        if (numFindPlayStatisticsTaskVersion != null && numFindPlayStatisticsTaskVersion.intValue() >= taskIndex) {
            return numFindPlayStatisticsTaskVersion.intValue();
        }
        upsertPlayStatisticsTaskVersion(new PlayStatisticsTaskVersionEntity(taskId, taskIndex));
        deleteOldPlayStatisticsWatch(taskId, taskIndex);
        return taskIndex;
    }

    long countCacheBooks(@NotNull String userId, @NotNull String playletId);

    long countComicBook(@NotNull String key);

    long countForyou();

    long countNovelBook(@NotNull String key);

    int countSearchHistory();

    void deleteAllPushConfigs();

    void deleteAllPushIndexes();

    void deleteAllSearchHistory();

    void deleteBookWatch(@NotNull BookWatchRecordEntity entity);

    void deleteCacheBook(@NotNull CacheBookEntity entity);

    void deleteCollectBook(@NotNull String key);

    void deleteCollectBooks(@NotNull List<String> keys);

    void deleteComicBook(@NotNull String key);

    void deleteForyou(@NotNull ForyouCacheEntity entity);

    void deleteHistory(@NotNull String key);

    void deleteHistory(@NotNull List<? extends HistoryBookEntity> entities);

    void deleteHistoryKeys(@NotNull List<String> keys);

    void deleteInteractWatch(@NotNull InteractBookWatchRecordEntity entity);

    void deleteMapleAd(@NotNull MapleAdEntity entity);

    void deleteNotice(@NotNull NoticeSubscribeEntity entity);

    void deleteNoticesByBookIds(@NotNull String userId, @NotNull List<String> bookIds);

    void deleteNoticesForUser(@NotNull String userId);

    void deleteNovelBook(@NotNull String key);

    void deleteOldPlayStatisticsWatch(@NotNull String taskId, int taskIndex);

    void deletePerformance(long id);

    void deletePerformance(@NotNull List<? extends PerformanceParams> params);

    void deletePushConfigs(@NotNull List<? extends PushConfigEntity> entities);

    void deletePushIndex(@NotNull PushIndexEntity entity);

    void deletePushIndexes(@NotNull List<? extends PushIndexEntity> entities);

    void deleteReport(@NotNull ReportParams params);

    void deleteReports(@NotNull List<? extends ReportParams> params);

    void deleteSearchHistory(@NotNull String key);

    void deleteSearchHistory(@NotNull List<? extends SearchHistoryEntity> entities);

    @Nullable
    BookWatchRecordEntity findBookWatch(@NotNull String userId, @NotNull String bookId, @NotNull String chapterId);

    @NotNull
    List<CacheBookEntity> findCacheBooks(@NotNull String userId, @NotNull String playletId);

    @NotNull
    List<CacheBookEntity> findCacheBooks(@NotNull String userId, @NotNull String playletId, @NotNull String chapterId);

    @Nullable
    ComicBookCacheEntity findComicBook(@NotNull String key);

    @NotNull
    List<HistoryBookEntity> findHistoryByBookId(@NotNull String bookId);

    @Nullable
    InteractBookWatchRecordEntity findInteractWatch(@NotNull String userId, @NotNull String bookId, @NotNull String chapterId, @NotNull String clipId);

    @Nullable
    InteractBookWatchRecordEntity findInteractWatchById(long id);

    @Nullable
    CacheBookEntity findLatestCacheBook(@NotNull String userId, @NotNull String playletId);

    @Nullable
    NoticeSubscribeEntity findNotice(@NotNull String userId, @NotNull String bookId);

    @NotNull
    List<NoticeSubscribeEntity> findNoticesByBookIds(@NotNull String userId, @NotNull List<String> bookIds);

    @NotNull
    List<NoticeSubscribeEntity> findNoticesForUser(@NotNull String userId);

    @Nullable
    NovelBookCacheEntity findNovelBook(@NotNull String key);

    @Nullable
    Integer findPlayStatisticsTaskVersion(@NotNull String taskId);

    @Nullable
    PlayStatisticsWatchRecordEntity findPlayStatisticsWatch(@NotNull String id);

    @Nullable
    PushIndexEntity findPushIndex(@NotNull String pushId);

    @Nullable
    VideoChapterAdEntity findVideoChapterAd(@NotNull String key);

    @NotNull
    List<BookWatchRecordEntity> getAllBookWatch();

    @NotNull
    List<InteractBookWatchRecordEntity> getAllInteractWatch();

    @NotNull
    List<CollectBookEntity> getCollectBooks(@NotNull String userId);

    @NotNull
    List<HistoryBookEntity> getCommonHistory(@NotNull String userId);

    @NotNull
    List<HistoryBookEntity> getHallHistory(@NotNull String userId);

    @NotNull
    List<PerformanceParams> getHighLevelPerformance();

    @NotNull
    List<ReportParams> getHighLevelReports();

    @NotNull
    List<HistoryBookEntity> getHistory(@NotNull String userId);

    @Nullable
    HistoryBookEntity getLatestCommonHistory(@NotNull String userId);

    @Nullable
    MapleAdEntity getMapleAd(@NotNull String chapterId);

    @NotNull
    List<MapleAdEntity> getMapleAds();

    @NotNull
    List<MapleAdEntity> getMapleAds(int position);

    @Nullable
    ForyouCacheEntity getOldestForyou();

    @Nullable
    SearchHistoryEntity getOldestSearchHistory();

    @NotNull
    List<PerformanceParams> getPendingPerformance(int limit);

    @NotNull
    List<ReportParams> getPendingReports(int limit);

    @NotNull
    List<PushConfigEntity> getPushConfigs(@NotNull String userId);

    @NotNull
    List<PushIndexEntity> getPushIndexes(@NotNull String userId);

    @NotNull
    List<ForyouCacheEntity> getRecentForyou(int limit);

    @NotNull
    List<SearchHistoryEntity> getSearchHistory();

    @NotNull
    List<CollectBookEntity> getUnsyncedCollectBooks(@NotNull String userId);

    void increasePlayStatisticsWatch(@NotNull String id, long validWatchTime);

    void insertPerformance(@NotNull PerformanceParams params);

    long insertPlayStatisticsWatch(@NotNull PlayStatisticsWatchRecordEntity entity);

    void insertReport(@NotNull ReportParams params);

    long insertReportAndReturnId(@NotNull ReportParams params);

    default boolean savePlayStatisticsWatch(@NotNull PlayStatisticsWatchRecordEntity entity) {
        entity.getClass();
        Integer numFindPlayStatisticsTaskVersion = findPlayStatisticsTaskVersion(entity.getTaskId());
        int taskIndex = entity.getTaskIndex();
        if (numFindPlayStatisticsTaskVersion == null || numFindPlayStatisticsTaskVersion.intValue() != taskIndex) {
            return false;
        }
        insertPlayStatisticsWatch(entity);
        increasePlayStatisticsWatch(entity.getId(), entity.getValidWatchTime());
        return true;
    }

    void updateBookWatch(@NotNull BookWatchRecordEntity entity);

    void updateCollectSyncState(@NotNull String key, boolean value);

    void updateHistoryCollect(@NotNull String key, boolean value);

    void updateInteractWatch(@NotNull InteractBookWatchRecordEntity entity);

    void updatePerformance(@NotNull List<? extends PerformanceParams> params);

    void updatePushConfig(@NotNull PushConfigEntity entity);

    void updateReports(@NotNull List<? extends ReportParams> params);

    long upsertBookWatch(@NotNull BookWatchRecordEntity entity);

    long upsertCacheBook(@NotNull CacheBookEntity entity);

    long upsertComicBook(@NotNull ComicBookCacheEntity entity);

    long upsertForyou(@NotNull ForyouCacheEntity entity);

    long upsertHistory(@NotNull HistoryBookEntity entity);

    long upsertInteractWatch(@NotNull InteractBookWatchRecordEntity entity);

    long upsertMapleAd(@NotNull MapleAdEntity entity);

    long upsertNotice(@NotNull NoticeSubscribeEntity entity);

    long upsertNovelBook(@NotNull NovelBookCacheEntity entity);

    void upsertPlayStatisticsTaskVersion(@NotNull PlayStatisticsTaskVersionEntity entity);

    long upsertPushConfig(@NotNull PushConfigEntity entity);

    long upsertPushIndex(@NotNull PushIndexEntity entity);

    long upsertSearchHistory(@NotNull SearchHistoryEntity entity);

    long upsertVideoChapterAd(@NotNull VideoChapterAdEntity entity);
}
