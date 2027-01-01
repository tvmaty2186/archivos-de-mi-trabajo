package com.newleaf.app.android.victor.database.room;

import androidx.annotation.NonNull;
import androidx.room.RoomDatabase;
import androidx.room.util.a;
import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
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
import defpackage.a3b;
import defpackage.b3b;
import defpackage.bh7;
import defpackage.c3b;
import defpackage.d0;
import defpackage.d3b;
import defpackage.ds;
import defpackage.e3b;
import defpackage.ep2;
import defpackage.f3b;
import defpackage.g29;
import defpackage.g3b;
import defpackage.h3b;
import defpackage.i3b;
import defpackage.j3b;
import defpackage.js1;
import defpackage.k3b;
import defpackage.ki1;
import defpackage.l3b;
import defpackage.le;
import defpackage.lh1;
import defpackage.m3b;
import defpackage.n29;
import defpackage.p2b;
import defpackage.sk;
import defpackage.t97;
import defpackage.vd;
import defpackage.wd;
import defpackage.xo0;
import defpackage.y2b;
import defpackage.y93;
import defpackage.z2b;
import defpackage.z93;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class VictorRoomDao_Impl implements VictorRoomDao {
    private final RoomDatabase __db;
    private final z93 __insertAdapterOfPlayStatisticsWatchRecordEntity = new z93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.1
        @Override // defpackage.z93
        public void bind(@NonNull n29 n29Var, @NonNull PlayStatisticsWatchRecordEntity playStatisticsWatchRecordEntity) {
            if (playStatisticsWatchRecordEntity.getId() == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, playStatisticsWatchRecordEntity.getId());
            }
            if (playStatisticsWatchRecordEntity.getUserId() == null) {
                n29Var.g(2);
            } else {
                n29Var.a0(2, playStatisticsWatchRecordEntity.getUserId());
            }
            if (playStatisticsWatchRecordEntity.getTaskId() == null) {
                n29Var.g(3);
            } else {
                n29Var.a0(3, playStatisticsWatchRecordEntity.getTaskId());
            }
            n29Var.e(4, playStatisticsWatchRecordEntity.getTaskIndex());
            if (playStatisticsWatchRecordEntity.getBookId() == null) {
                n29Var.g(5);
            } else {
                n29Var.a0(5, playStatisticsWatchRecordEntity.getBookId());
            }
            if (playStatisticsWatchRecordEntity.getChapterId() == null) {
                n29Var.g(6);
            } else {
                n29Var.a0(6, playStatisticsWatchRecordEntity.getChapterId());
            }
            n29Var.e(7, playStatisticsWatchRecordEntity.getValidWatchTime());
        }

        @Override // defpackage.z93
        @NonNull
        public String createQuery() {
            return "INSERT OR IGNORE INTO `PLAY_STATISTICS_WATCH_RECORD_ENTITY` (`ID`,`USER_ID`,`TASK_ID`,`TASK_INDEX`,`BOOK_ID`,`CHAPTER_ID`,`VALID_WATCH_TIME`) VALUES (?,?,?,?,?,?,?)";
        }
    };
    private final z93 __insertAdapterOfPlayStatisticsTaskVersionEntity = new z93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.2
        @Override // defpackage.z93
        public void bind(@NonNull n29 n29Var, @NonNull PlayStatisticsTaskVersionEntity playStatisticsTaskVersionEntity) {
            if (playStatisticsTaskVersionEntity.getTaskId() == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, playStatisticsTaskVersionEntity.getTaskId());
            }
            n29Var.e(2, playStatisticsTaskVersionEntity.getTaskIndex());
        }

        @Override // defpackage.z93
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `PLAY_STATISTICS_TASK_VERSION_ENTITY` (`TASK_ID`,`TASK_INDEX`) VALUES (?,?)";
        }
    };
    private final z93 __insertAdapterOfBookWatchRecordEntity = new z93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.3
        @Override // defpackage.z93
        public void bind(@NonNull n29 n29Var, BookWatchRecordEntity bookWatchRecordEntity) {
            if (bookWatchRecordEntity.getId() == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, bookWatchRecordEntity.getId());
            }
            if (bookWatchRecordEntity.getUserId() == null) {
                n29Var.g(2);
            } else {
                n29Var.a0(2, bookWatchRecordEntity.getUserId());
            }
            if (bookWatchRecordEntity.getBookId() == null) {
                n29Var.g(3);
            } else {
                n29Var.a0(3, bookWatchRecordEntity.getBookId());
            }
            if (bookWatchRecordEntity.getChapterId() == null) {
                n29Var.g(4);
            } else {
                n29Var.a0(4, bookWatchRecordEntity.getChapterId());
            }
            n29Var.e(5, bookWatchRecordEntity.getValidWatchTime());
        }

        @Override // defpackage.z93
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `BOOK_WATCH_RECORD_ENTITY` (`ID`,`USER_ID`,`BOOK_ID`,`CHAPTER_ID`,`VALID_WATCH_TIME`) VALUES (?,?,?,?,?)";
        }
    };
    private final z93 __insertAdapterOfInteractBookWatchRecordEntity = new z93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.4
        @Override // defpackage.z93
        public void bind(@NonNull n29 n29Var, InteractBookWatchRecordEntity interactBookWatchRecordEntity) {
            if (interactBookWatchRecordEntity.getId() == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, interactBookWatchRecordEntity.getId());
            }
            if (interactBookWatchRecordEntity.getUserId() == null) {
                n29Var.g(2);
            } else {
                n29Var.a0(2, interactBookWatchRecordEntity.getUserId());
            }
            if (interactBookWatchRecordEntity.getBookId() == null) {
                n29Var.g(3);
            } else {
                n29Var.a0(3, interactBookWatchRecordEntity.getBookId());
            }
            if (interactBookWatchRecordEntity.getChapterId() == null) {
                n29Var.g(4);
            } else {
                n29Var.a0(4, interactBookWatchRecordEntity.getChapterId());
            }
            if (interactBookWatchRecordEntity.getClipId() == null) {
                n29Var.g(5);
            } else {
                n29Var.a0(5, interactBookWatchRecordEntity.getClipId());
            }
            n29Var.e(6, interactBookWatchRecordEntity.getValidWatchTime());
        }

        @Override // defpackage.z93
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `INTERACT_BOOK_WATCH_RECORD_ENTITY` (`ID`,`USER_ID`,`BOOK_ID`,`CHAPTER_ID`,`CLIP_ID`,`VALID_WATCH_TIME`) VALUES (?,?,?,?,?,?)";
        }
    };
    private final z93 __insertAdapterOfCacheBookEntity = new z93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.5
        @Override // defpackage.z93
        public void bind(@NonNull n29 n29Var, CacheBookEntity cacheBookEntity) {
            String str = cacheBookEntity.uniqueId;
            if (str == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, str);
            }
            String str2 = cacheBookEntity.userId;
            if (str2 == null) {
                n29Var.g(2);
            } else {
                n29Var.a0(2, str2);
            }
            String str3 = cacheBookEntity.playletId;
            if (str3 == null) {
                n29Var.g(3);
            } else {
                n29Var.a0(3, str3);
            }
            String str4 = cacheBookEntity.chapterId;
            if (str4 == null) {
                n29Var.g(4);
            } else {
                n29Var.a0(4, str4);
            }
            n29Var.e(5, cacheBookEntity.isLock);
            n29Var.e(6, cacheBookEntity.lockCoin);
            n29Var.e(7, cacheBookEntity.playedTime);
            n29Var.e(8, cacheBookEntity.isCompleted ? 1L : 0L);
            String str5 = cacheBookEntity.subtitleLang;
            if (str5 == null) {
                n29Var.g(9);
            } else {
                n29Var.a0(9, str5);
            }
            n29Var.e(10, cacheBookEntity.updateTime);
        }

        @Override // defpackage.z93
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `CACHE_BOOK_ENTITY` (`UNIQUE_ID`,`USER_ID`,`PLAYLET_ID`,`CHAPTER_ID`,`IS_LOCK`,`LOCK_COIN`,`PLAYED_TIME`,`IS_COMPLETED`,`SUBTITLE_LANG`,`UPDATE_TIME`) VALUES (?,?,?,?,?,?,?,?,?,?)";
        }
    };
    private final z93 __insertAdapterOfComicBookCacheEntity = new z93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.6
        @Override // defpackage.z93
        public void bind(@NonNull n29 n29Var, ComicBookCacheEntity comicBookCacheEntity) {
            String str = comicBookCacheEntity.uniqueId;
            if (str == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, str);
            }
            String str2 = comicBookCacheEntity.userId;
            if (str2 == null) {
                n29Var.g(2);
            } else {
                n29Var.a0(2, str2);
            }
            String str3 = comicBookCacheEntity.bookId;
            if (str3 == null) {
                n29Var.g(3);
            } else {
                n29Var.a0(3, str3);
            }
            String str4 = comicBookCacheEntity.bookName;
            if (str4 == null) {
                n29Var.g(4);
            } else {
                n29Var.a0(4, str4);
            }
            String str5 = comicBookCacheEntity.bookPic;
            if (str5 == null) {
                n29Var.g(5);
            } else {
                n29Var.a0(5, str5);
            }
            String str6 = comicBookCacheEntity.curChapterId;
            if (str6 == null) {
                n29Var.g(6);
            } else {
                n29Var.a0(6, str6);
            }
            String str7 = comicBookCacheEntity.curVolumeId;
            if (str7 == null) {
                n29Var.g(7);
            } else {
                n29Var.a0(7, str7);
            }
            n29Var.e(8, comicBookCacheEntity.curChapterIndex);
            n29Var.e(9, comicBookCacheEntity.curChapterIndexOffset);
            byte[] bArr = comicBookCacheEntity.curChapterContent;
            if (bArr == null) {
                n29Var.g(10);
            } else {
                n29Var.f(10, bArr);
            }
        }

        @Override // defpackage.z93
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `COMIC_BOOK_CACHE_ENTITY` (`UNIQUE_ID`,`USER_ID`,`BOOK_ID`,`BOOK_NAME`,`BOOK_PIC`,`CUR_CHAPTER_ID`,`CUR_VOLUME_ID`,`CUR_CHAPTER_INDEX`,`CUR_CHAPTER_INDEX_OFFSET`,`CUR_CHAPTER_CONTENT`) VALUES (?,?,?,?,?,?,?,?,?,?)";
        }
    };
    private final z93 __insertAdapterOfForyouCacheEntity = new z93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.7
        @Override // defpackage.z93
        public void bind(@NonNull n29 n29Var, ForyouCacheEntity foryouCacheEntity) {
            String str = foryouCacheEntity.videoId;
            if (str == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, str);
            }
            n29Var.e(2, foryouCacheEntity.showTime);
        }

        @Override // defpackage.z93
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `FORYOU_CACHE_ENTITY` (`VIDEO_ID`,`SHOW_TIME`) VALUES (?,?)";
        }
    };
    private final z93 __insertAdapterOfHistoryBookEntity = new z93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.8
        @Override // defpackage.z93
        public void bind(@NonNull n29 n29Var, HistoryBookEntity historyBookEntity) {
            if (historyBookEntity.getKey() == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, historyBookEntity.getKey());
            }
            if (historyBookEntity.getTBookId() == null) {
                n29Var.g(2);
            } else {
                n29Var.a0(2, historyBookEntity.getTBookId());
            }
            if (historyBookEntity.getBookId() == null) {
                n29Var.g(3);
            } else {
                n29Var.a0(3, historyBookEntity.getBookId());
            }
            if (historyBookEntity.getUserId() == null) {
                n29Var.g(4);
            } else {
                n29Var.a0(4, historyBookEntity.getUserId());
            }
            if (historyBookEntity.getBookTitle() == null) {
                n29Var.g(5);
            } else {
                n29Var.a0(5, historyBookEntity.getBookTitle());
            }
            if (historyBookEntity.getBookPic() == null) {
                n29Var.g(6);
            } else {
                n29Var.a0(6, historyBookEntity.getBookPic());
            }
            if (historyBookEntity.getChapterIndex() == null) {
                n29Var.g(7);
            } else {
                n29Var.a0(7, historyBookEntity.getChapterIndex());
            }
            if (historyBookEntity.getReadRecord() == null) {
                n29Var.g(8);
            } else {
                n29Var.a0(8, historyBookEntity.getReadRecord());
            }
            n29Var.e(9, historyBookEntity.getChapterCount());
            n29Var.e(10, historyBookEntity.getReadProgress());
            n29Var.e(11, historyBookEntity.getLastRead());
            n29Var.e(12, historyBookEntity.getIsCollect() ? 1L : 0L);
            n29Var.e(13, historyBookEntity.getBookType());
        }

        @Override // defpackage.z93
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `HistoryBook` (`KEY`,`T_BOOK_ID`,`BOOK_ID`,`USER_ID`,`BOOK_TITLE`,`BOOK_PIC`,`CHAPTER_INDEX`,`READ_RECORD`,`CHAPTER_COUNT`,`READ_PROGRESS`,`LAST_READ`,`IS_COLLECT`,`BOOK_TYPE`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    };
    private final z93 __insertAdapterOfMapleAdEntity = new z93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.9
        @Override // defpackage.z93
        public void bind(@NonNull n29 n29Var, MapleAdEntity mapleAdEntity) {
            if (mapleAdEntity.getId() == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, mapleAdEntity.getId());
            }
            if (mapleAdEntity.getVideoUrl() == null) {
                n29Var.g(2);
            } else {
                n29Var.a0(2, mapleAdEntity.getVideoUrl());
            }
            if (mapleAdEntity.getJumpUrl() == null) {
                n29Var.g(3);
            } else {
                n29Var.a0(3, mapleAdEntity.getJumpUrl());
            }
            n29Var.e(4, mapleAdEntity.getExpiredAt());
            n29Var.e(5, mapleAdEntity.getDelayTime());
            if (mapleAdEntity.getVideoPath() == null) {
                n29Var.g(6);
            } else {
                n29Var.a0(6, mapleAdEntity.getVideoPath());
            }
            if (mapleAdEntity.getVideoPic() == null) {
                n29Var.g(7);
            } else {
                n29Var.a0(7, mapleAdEntity.getVideoPic());
            }
            if (mapleAdEntity.getTitle() == null) {
                n29Var.g(8);
            } else {
                n29Var.a0(8, mapleAdEntity.getTitle());
            }
            if (mapleAdEntity.getContent() == null) {
                n29Var.g(9);
            } else {
                n29Var.a0(9, mapleAdEntity.getContent());
            }
            n29Var.e(10, mapleAdEntity.getJumpType());
            n29Var.e(11, mapleAdEntity.getAdPositionType());
            if (mapleAdEntity.getChapterId() == null) {
                n29Var.g(12);
            } else {
                n29Var.a0(12, mapleAdEntity.getChapterId());
            }
        }

        @Override // defpackage.z93
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `MapleAd` (`ID`,`VIDEO_URL`,`JUMP_URL`,`EXPIRED_AT`,`DELAY_TIME`,`VIDEO_PATH`,`VIDEO_PIC`,`TITLE`,`CONTENT`,`JUMP_TYPE`,`AD_POSITION_TYPE`,`CHAPTER_ID`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    };
    private final z93 __insertAdapterOfNoticeSubscribeEntity = new z93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.10
        @Override // defpackage.z93
        public void bind(@NonNull n29 n29Var, NoticeSubscribeEntity noticeSubscribeEntity) {
            if (noticeSubscribeEntity.getKey() == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, noticeSubscribeEntity.getKey());
            }
            if (noticeSubscribeEntity.getBookName() == null) {
                n29Var.g(2);
            } else {
                n29Var.a0(2, noticeSubscribeEntity.getBookName());
            }
            if (noticeSubscribeEntity.getBookId() == null) {
                n29Var.g(3);
            } else {
                n29Var.a0(3, noticeSubscribeEntity.getBookId());
            }
            if (noticeSubscribeEntity.getUserId() == null) {
                n29Var.g(4);
            } else {
                n29Var.a0(4, noticeSubscribeEntity.getUserId());
            }
            if (noticeSubscribeEntity.getBookTitle() == null) {
                n29Var.g(5);
            } else {
                n29Var.a0(5, noticeSubscribeEntity.getBookTitle());
            }
            if (noticeSubscribeEntity.getCalendarEventId() == null) {
                n29Var.g(6);
            } else {
                n29Var.e(6, noticeSubscribeEntity.getCalendarEventId().longValue());
            }
            if (noticeSubscribeEntity.getNoticeType() == null) {
                n29Var.g(7);
            } else {
                n29Var.a0(7, noticeSubscribeEntity.getNoticeType());
            }
            if (noticeSubscribeEntity.getOnlineTimestamp() == null) {
                n29Var.g(8);
            } else {
                n29Var.e(8, noticeSubscribeEntity.getOnlineTimestamp().longValue());
            }
            n29Var.e(9, noticeSubscribeEntity.getCouponStatus());
        }

        @Override // defpackage.z93
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `NoticeSubscribe` (`KEY`,`BOOK_NAME`,`BOOK_ID`,`USER_ID`,`BOOK_TITLE`,`CALENDAR_EVENT_ID`,`NOTICE_TYPE`,`ONLINE_TIMESTAMP`,`COUPON_STATUS`) VALUES (?,?,?,?,?,?,?,?,?)";
        }
    };
    private final z93 __insertAdapterOfNovelBookCacheEntity = new z93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.11
        @Override // defpackage.z93
        public void bind(@NonNull n29 n29Var, NovelBookCacheEntity novelBookCacheEntity) {
            String str = novelBookCacheEntity.uniqueId;
            if (str == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, str);
            }
            String str2 = novelBookCacheEntity.userId;
            if (str2 == null) {
                n29Var.g(2);
            } else {
                n29Var.a0(2, str2);
            }
            String str3 = novelBookCacheEntity.bookId;
            if (str3 == null) {
                n29Var.g(3);
            } else {
                n29Var.a0(3, str3);
            }
            String str4 = novelBookCacheEntity.bookName;
            if (str4 == null) {
                n29Var.g(4);
            } else {
                n29Var.a0(4, str4);
            }
            String str5 = novelBookCacheEntity.chapterId;
            if (str5 == null) {
                n29Var.g(5);
            } else {
                n29Var.a0(5, str5);
            }
            String str6 = novelBookCacheEntity.chapterName;
            if (str6 == null) {
                n29Var.g(6);
            } else {
                n29Var.a0(6, str6);
            }
            n29Var.e(7, novelBookCacheEntity.curChapterIndex);
            n29Var.e(8, novelBookCacheEntity.curChapterIndexOffset);
            byte[] bArr = novelBookCacheEntity.curChapterContent;
            if (bArr == null) {
                n29Var.g(9);
            } else {
                n29Var.f(9, bArr);
            }
            n29Var.e(10, novelBookCacheEntity.readTime);
            n29Var.e(11, novelBookCacheEntity.updateTime);
        }

        @Override // defpackage.z93
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `NOVEL_BOOK_CACHE_ENTITY` (`UNIQUE_ID`,`USER_ID`,`BOOK_ID`,`BOOK_NAME`,`CHAPTER_ID`,`CHAPTER_NAME`,`CUR_CHAPTER_INDEX`,`CUR_CHAPTER_INDEX_OFFSET`,`CUR_CHAPTER_CONTENT`,`READ_TIME`,`UPDATE_TIME`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        }
    };
    private final z93 __insertAdapterOfPushConfigEntity = new z93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.12
        @Override // defpackage.z93
        public void bind(@NonNull n29 n29Var, PushConfigEntity pushConfigEntity) {
            Long l = pushConfigEntity.id;
            if (l == null) {
                n29Var.g(1);
            } else {
                n29Var.e(1, l.longValue());
            }
            String str = pushConfigEntity.pushId;
            if (str == null) {
                n29Var.g(2);
            } else {
                n29Var.a0(2, str);
            }
            String str2 = pushConfigEntity.userId;
            if (str2 == null) {
                n29Var.g(3);
            } else {
                n29Var.a0(3, str2);
            }
            String str3 = pushConfigEntity.startTime;
            if (str3 == null) {
                n29Var.g(4);
            } else {
                n29Var.a0(4, str3);
            }
            String str4 = pushConfigEntity.endTime;
            if (str4 == null) {
                n29Var.g(5);
            } else {
                n29Var.a0(5, str4);
            }
            n29Var.e(6, pushConfigEntity.pushTimeType);
            n29Var.e(7, pushConfigEntity.maxCount);
            n29Var.e(8, pushConfigEntity.currentCount);
            Long l2 = pushConfigEntity.pushIndex;
            if (l2 == null) {
                n29Var.g(9);
            } else {
                n29Var.e(9, l2.longValue());
            }
            Long l3 = pushConfigEntity.lastPushTime;
            if (l3 == null) {
                n29Var.g(10);
            } else {
                n29Var.e(10, l3.longValue());
            }
            n29Var.e(11, pushConfigEntity.interval);
            n29Var.e(12, pushConfigEntity.version);
            String str5 = pushConfigEntity.groupId;
            if (str5 == null) {
                n29Var.g(13);
            } else {
                n29Var.a0(13, str5);
            }
            String str6 = pushConfigEntity.messageHash;
            if (str6 == null) {
                n29Var.g(14);
            } else {
                n29Var.a0(14, str6);
            }
            byte[] bArr = pushConfigEntity.content;
            if (bArr == null) {
                n29Var.g(15);
            } else {
                n29Var.f(15, bArr);
            }
        }

        @Override // defpackage.z93
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `PUSH_CONFIG_ENTITY` (`_id`,`PUSH_ID`,`USER_ID`,`START_TIME`,`END_TIME`,`PUSH_TIME_TYPE`,`MAX_COUNT`,`CURRENT_COUNT`,`PUSH_INDEX`,`LAST_PUSH_TIME`,`INTERVAL`,`VERSION`,`GROUP_ID`,`MESSAGE_HASH`,`CONTENT`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    };
    private final z93 __insertAdapterOfPushIndexEntity = new z93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.13
        @Override // defpackage.z93
        public void bind(@NonNull n29 n29Var, PushIndexEntity pushIndexEntity) {
            String str = pushIndexEntity.pushId;
            if (str == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, str);
            }
            String str2 = pushIndexEntity.userId;
            if (str2 == null) {
                n29Var.g(2);
            } else {
                n29Var.a0(2, str2);
            }
            n29Var.e(3, pushIndexEntity.createTime);
            n29Var.e(4, pushIndexEntity.cacheExpireDays);
            n29Var.e(5, pushIndexEntity.retryTimes);
            n29Var.e(6, pushIndexEntity.curRetryCount);
            String str3 = pushIndexEntity.messageHash;
            if (str3 == null) {
                n29Var.g(7);
            } else {
                n29Var.a0(7, str3);
            }
            byte[] bArr = pushIndexEntity.content;
            if (bArr == null) {
                n29Var.g(8);
            } else {
                n29Var.f(8, bArr);
            }
        }

        @Override // defpackage.z93
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `PUSH_INDEX_ENTITY` (`PUSH_ID`,`USER_ID`,`CREATE_TIME`,`CACHE_EXPIRE_DAYS`,`RETRY_TIMES`,`CUR_RETRY_COUNT`,`MESSAGE_HASH`,`CONTENT`) VALUES (?,?,?,?,?,?,?,?)";
        }
    };
    private final z93 __insertAdapterOfSearchHistoryEntity = new z93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.14
        @Override // defpackage.z93
        public void bind(@NonNull n29 n29Var, SearchHistoryEntity searchHistoryEntity) {
            if (searchHistoryEntity.getSearchKey() == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, searchHistoryEntity.getSearchKey());
            }
            if (searchHistoryEntity.getSearchTimeMs() == null) {
                n29Var.g(2);
            } else {
                n29Var.e(2, searchHistoryEntity.getSearchTimeMs().longValue());
            }
            if (searchHistoryEntity.getUserId() == null) {
                n29Var.g(3);
            } else {
                n29Var.a0(3, searchHistoryEntity.getUserId());
            }
        }

        @Override // defpackage.z93
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `SearchHistory` (`SEARCH_KEY`,`SEARCH_TIME_MS`,`USER_ID`) VALUES (?,?,?)";
        }
    };
    private final z93 __insertAdapterOfVideoChapterAdEntity = new z93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.15
        @Override // defpackage.z93
        public void bind(@NonNull n29 n29Var, VideoChapterAdEntity videoChapterAdEntity) {
            if (videoChapterAdEntity.getKey() == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, videoChapterAdEntity.getKey());
            }
            if (videoChapterAdEntity.getChapterId() == null) {
                n29Var.g(2);
            } else {
                n29Var.a0(2, videoChapterAdEntity.getChapterId());
            }
            n29Var.e(3, videoChapterAdEntity.getShowTime());
        }

        @Override // defpackage.z93
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `VideoChapterAd` (`KEY`,`CHAPTER_ID`,`SHOW_TIME`) VALUES (?,?,?)";
        }
    };
    private final z93 __insertAdapterOfReportParams = new z93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.16
        @Override // defpackage.z93
        public void bind(@NonNull n29 n29Var, ReportParams reportParams) {
            Long l = reportParams.id;
            if (l == null) {
                n29Var.g(1);
            } else {
                n29Var.e(1, l.longValue());
            }
            String str = reportParams.reportParams;
            if (str == null) {
                n29Var.g(2);
            } else {
                n29Var.a0(2, str);
            }
            n29Var.e(3, reportParams.level);
        }

        @Override // defpackage.z93
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `REPORT_PARAMS` (`_id`,`REPORT_PARAMS`,`LEVEL`) VALUES (?,?,?)";
        }
    };
    private final z93 __insertAdapterOfPerformanceParams = new z93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.17
        @Override // defpackage.z93
        public void bind(@NonNull n29 n29Var, PerformanceParams performanceParams) {
            Long l = performanceParams.id;
            if (l == null) {
                n29Var.g(1);
            } else {
                n29Var.e(1, l.longValue());
            }
            String str = performanceParams.reportParams;
            if (str == null) {
                n29Var.g(2);
            } else {
                n29Var.a0(2, str);
            }
            n29Var.e(3, performanceParams.level);
        }

        @Override // defpackage.z93
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `PERFORMANCE_PARAMS` (`_id`,`REPORT_PARAMS`,`LEVEL`) VALUES (?,?,?)";
        }
    };
    private final y93 __deleteAdapterOfBookWatchRecordEntity = new y93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.18
        @Override // defpackage.y93
        public void bind(@NonNull n29 n29Var, BookWatchRecordEntity bookWatchRecordEntity) {
            if (bookWatchRecordEntity.getId() == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, bookWatchRecordEntity.getId());
            }
        }

        @Override // defpackage.y93
        @NonNull
        public String createQuery() {
            return "DELETE FROM `BOOK_WATCH_RECORD_ENTITY` WHERE `ID` = ?";
        }
    };
    private final y93 __deleteAdapterOfInteractBookWatchRecordEntity = new y93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.19
        @Override // defpackage.y93
        public void bind(@NonNull n29 n29Var, InteractBookWatchRecordEntity interactBookWatchRecordEntity) {
            if (interactBookWatchRecordEntity.getId() == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, interactBookWatchRecordEntity.getId());
            }
        }

        @Override // defpackage.y93
        @NonNull
        public String createQuery() {
            return "DELETE FROM `INTERACT_BOOK_WATCH_RECORD_ENTITY` WHERE `ID` = ?";
        }
    };
    private final y93 __deleteAdapterOfCacheBookEntity = new y93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.20
        @Override // defpackage.y93
        public void bind(@NonNull n29 n29Var, CacheBookEntity cacheBookEntity) {
            String str = cacheBookEntity.uniqueId;
            if (str == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, str);
            }
        }

        @Override // defpackage.y93
        @NonNull
        public String createQuery() {
            return "DELETE FROM `CACHE_BOOK_ENTITY` WHERE `UNIQUE_ID` = ?";
        }
    };
    private final y93 __deleteAdapterOfForyouCacheEntity = new y93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.21
        @Override // defpackage.y93
        public void bind(@NonNull n29 n29Var, ForyouCacheEntity foryouCacheEntity) {
            String str = foryouCacheEntity.videoId;
            if (str == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, str);
            }
        }

        @Override // defpackage.y93
        @NonNull
        public String createQuery() {
            return "DELETE FROM `FORYOU_CACHE_ENTITY` WHERE `VIDEO_ID` = ?";
        }
    };
    private final y93 __deleteAdapterOfHistoryBookEntity = new y93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.22
        @Override // defpackage.y93
        public void bind(@NonNull n29 n29Var, HistoryBookEntity historyBookEntity) {
            if (historyBookEntity.getKey() == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, historyBookEntity.getKey());
            }
        }

        @Override // defpackage.y93
        @NonNull
        public String createQuery() {
            return "DELETE FROM `HistoryBook` WHERE `KEY` = ?";
        }
    };
    private final y93 __deleteAdapterOfMapleAdEntity = new y93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.23
        @Override // defpackage.y93
        public void bind(@NonNull n29 n29Var, MapleAdEntity mapleAdEntity) {
            if (mapleAdEntity.getId() == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, mapleAdEntity.getId());
            }
        }

        @Override // defpackage.y93
        @NonNull
        public String createQuery() {
            return "DELETE FROM `MapleAd` WHERE `ID` = ?";
        }
    };
    private final y93 __deleteAdapterOfNoticeSubscribeEntity = new y93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.24
        @Override // defpackage.y93
        public void bind(@NonNull n29 n29Var, NoticeSubscribeEntity noticeSubscribeEntity) {
            if (noticeSubscribeEntity.getKey() == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, noticeSubscribeEntity.getKey());
            }
        }

        @Override // defpackage.y93
        @NonNull
        public String createQuery() {
            return "DELETE FROM `NoticeSubscribe` WHERE `KEY` = ?";
        }
    };
    private final y93 __deleteAdapterOfPushConfigEntity = new y93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.25
        @Override // defpackage.y93
        public void bind(@NonNull n29 n29Var, PushConfigEntity pushConfigEntity) {
            Long l = pushConfigEntity.id;
            if (l == null) {
                n29Var.g(1);
            } else {
                n29Var.e(1, l.longValue());
            }
        }

        @Override // defpackage.y93
        @NonNull
        public String createQuery() {
            return "DELETE FROM `PUSH_CONFIG_ENTITY` WHERE `_id` = ?";
        }
    };
    private final y93 __deleteAdapterOfPushIndexEntity = new y93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.26
        @Override // defpackage.y93
        public void bind(@NonNull n29 n29Var, PushIndexEntity pushIndexEntity) {
            String str = pushIndexEntity.pushId;
            if (str == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, str);
            }
        }

        @Override // defpackage.y93
        @NonNull
        public String createQuery() {
            return "DELETE FROM `PUSH_INDEX_ENTITY` WHERE `PUSH_ID` = ?";
        }
    };
    private final y93 __deleteAdapterOfSearchHistoryEntity = new y93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.27
        @Override // defpackage.y93
        public void bind(@NonNull n29 n29Var, SearchHistoryEntity searchHistoryEntity) {
            if (searchHistoryEntity.getSearchKey() == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, searchHistoryEntity.getSearchKey());
            }
        }

        @Override // defpackage.y93
        @NonNull
        public String createQuery() {
            return "DELETE FROM `SearchHistory` WHERE `SEARCH_KEY` = ?";
        }
    };
    private final y93 __deleteAdapterOfReportParams = new y93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.28
        @Override // defpackage.y93
        public void bind(@NonNull n29 n29Var, ReportParams reportParams) {
            Long l = reportParams.id;
            if (l == null) {
                n29Var.g(1);
            } else {
                n29Var.e(1, l.longValue());
            }
        }

        @Override // defpackage.y93
        @NonNull
        public String createQuery() {
            return "DELETE FROM `REPORT_PARAMS` WHERE `_id` = ?";
        }
    };
    private final y93 __deleteAdapterOfPerformanceParams = new y93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.29
        @Override // defpackage.y93
        public void bind(@NonNull n29 n29Var, PerformanceParams performanceParams) {
            Long l = performanceParams.id;
            if (l == null) {
                n29Var.g(1);
            } else {
                n29Var.e(1, l.longValue());
            }
        }

        @Override // defpackage.y93
        @NonNull
        public String createQuery() {
            return "DELETE FROM `PERFORMANCE_PARAMS` WHERE `_id` = ?";
        }
    };
    private final y93 __updateAdapterOfBookWatchRecordEntity = new y93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.30
        @Override // defpackage.y93
        public void bind(@NonNull n29 n29Var, BookWatchRecordEntity bookWatchRecordEntity) {
            if (bookWatchRecordEntity.getId() == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, bookWatchRecordEntity.getId());
            }
            if (bookWatchRecordEntity.getUserId() == null) {
                n29Var.g(2);
            } else {
                n29Var.a0(2, bookWatchRecordEntity.getUserId());
            }
            if (bookWatchRecordEntity.getBookId() == null) {
                n29Var.g(3);
            } else {
                n29Var.a0(3, bookWatchRecordEntity.getBookId());
            }
            if (bookWatchRecordEntity.getChapterId() == null) {
                n29Var.g(4);
            } else {
                n29Var.a0(4, bookWatchRecordEntity.getChapterId());
            }
            n29Var.e(5, bookWatchRecordEntity.getValidWatchTime());
            if (bookWatchRecordEntity.getId() == null) {
                n29Var.g(6);
            } else {
                n29Var.a0(6, bookWatchRecordEntity.getId());
            }
        }

        @Override // defpackage.y93
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `BOOK_WATCH_RECORD_ENTITY` SET `ID` = ?,`USER_ID` = ?,`BOOK_ID` = ?,`CHAPTER_ID` = ?,`VALID_WATCH_TIME` = ? WHERE `ID` = ?";
        }
    };
    private final y93 __updateAdapterOfInteractBookWatchRecordEntity = new y93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.31
        @Override // defpackage.y93
        public void bind(@NonNull n29 n29Var, InteractBookWatchRecordEntity interactBookWatchRecordEntity) {
            if (interactBookWatchRecordEntity.getId() == null) {
                n29Var.g(1);
            } else {
                n29Var.a0(1, interactBookWatchRecordEntity.getId());
            }
            if (interactBookWatchRecordEntity.getUserId() == null) {
                n29Var.g(2);
            } else {
                n29Var.a0(2, interactBookWatchRecordEntity.getUserId());
            }
            if (interactBookWatchRecordEntity.getBookId() == null) {
                n29Var.g(3);
            } else {
                n29Var.a0(3, interactBookWatchRecordEntity.getBookId());
            }
            if (interactBookWatchRecordEntity.getChapterId() == null) {
                n29Var.g(4);
            } else {
                n29Var.a0(4, interactBookWatchRecordEntity.getChapterId());
            }
            if (interactBookWatchRecordEntity.getClipId() == null) {
                n29Var.g(5);
            } else {
                n29Var.a0(5, interactBookWatchRecordEntity.getClipId());
            }
            n29Var.e(6, interactBookWatchRecordEntity.getValidWatchTime());
            if (interactBookWatchRecordEntity.getId() == null) {
                n29Var.g(7);
            } else {
                n29Var.a0(7, interactBookWatchRecordEntity.getId());
            }
        }

        @Override // defpackage.y93
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `INTERACT_BOOK_WATCH_RECORD_ENTITY` SET `ID` = ?,`USER_ID` = ?,`BOOK_ID` = ?,`CHAPTER_ID` = ?,`CLIP_ID` = ?,`VALID_WATCH_TIME` = ? WHERE `ID` = ?";
        }
    };
    private final y93 __updateAdapterOfPushConfigEntity = new y93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.32
        @Override // defpackage.y93
        public void bind(@NonNull n29 n29Var, PushConfigEntity pushConfigEntity) {
            Long l = pushConfigEntity.id;
            if (l == null) {
                n29Var.g(1);
            } else {
                n29Var.e(1, l.longValue());
            }
            String str = pushConfigEntity.pushId;
            if (str == null) {
                n29Var.g(2);
            } else {
                n29Var.a0(2, str);
            }
            String str2 = pushConfigEntity.userId;
            if (str2 == null) {
                n29Var.g(3);
            } else {
                n29Var.a0(3, str2);
            }
            String str3 = pushConfigEntity.startTime;
            if (str3 == null) {
                n29Var.g(4);
            } else {
                n29Var.a0(4, str3);
            }
            String str4 = pushConfigEntity.endTime;
            if (str4 == null) {
                n29Var.g(5);
            } else {
                n29Var.a0(5, str4);
            }
            n29Var.e(6, pushConfigEntity.pushTimeType);
            n29Var.e(7, pushConfigEntity.maxCount);
            n29Var.e(8, pushConfigEntity.currentCount);
            Long l2 = pushConfigEntity.pushIndex;
            if (l2 == null) {
                n29Var.g(9);
            } else {
                n29Var.e(9, l2.longValue());
            }
            Long l3 = pushConfigEntity.lastPushTime;
            if (l3 == null) {
                n29Var.g(10);
            } else {
                n29Var.e(10, l3.longValue());
            }
            n29Var.e(11, pushConfigEntity.interval);
            n29Var.e(12, pushConfigEntity.version);
            String str5 = pushConfigEntity.groupId;
            if (str5 == null) {
                n29Var.g(13);
            } else {
                n29Var.a0(13, str5);
            }
            String str6 = pushConfigEntity.messageHash;
            if (str6 == null) {
                n29Var.g(14);
            } else {
                n29Var.a0(14, str6);
            }
            byte[] bArr = pushConfigEntity.content;
            if (bArr == null) {
                n29Var.g(15);
            } else {
                n29Var.f(15, bArr);
            }
            Long l4 = pushConfigEntity.id;
            if (l4 == null) {
                n29Var.g(16);
            } else {
                n29Var.e(16, l4.longValue());
            }
        }

        @Override // defpackage.y93
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `PUSH_CONFIG_ENTITY` SET `_id` = ?,`PUSH_ID` = ?,`USER_ID` = ?,`START_TIME` = ?,`END_TIME` = ?,`PUSH_TIME_TYPE` = ?,`MAX_COUNT` = ?,`CURRENT_COUNT` = ?,`PUSH_INDEX` = ?,`LAST_PUSH_TIME` = ?,`INTERVAL` = ?,`VERSION` = ?,`GROUP_ID` = ?,`MESSAGE_HASH` = ?,`CONTENT` = ? WHERE `_id` = ?";
        }
    };
    private final y93 __updateAdapterOfReportParams = new y93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.33
        @Override // defpackage.y93
        public void bind(@NonNull n29 n29Var, ReportParams reportParams) {
            Long l = reportParams.id;
            if (l == null) {
                n29Var.g(1);
            } else {
                n29Var.e(1, l.longValue());
            }
            String str = reportParams.reportParams;
            if (str == null) {
                n29Var.g(2);
            } else {
                n29Var.a0(2, str);
            }
            n29Var.e(3, reportParams.level);
            Long l2 = reportParams.id;
            if (l2 == null) {
                n29Var.g(4);
            } else {
                n29Var.e(4, l2.longValue());
            }
        }

        @Override // defpackage.y93
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `REPORT_PARAMS` SET `_id` = ?,`REPORT_PARAMS` = ?,`LEVEL` = ? WHERE `_id` = ?";
        }
    };
    private final y93 __updateAdapterOfPerformanceParams = new y93() { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl.34
        @Override // defpackage.y93
        public void bind(@NonNull n29 n29Var, PerformanceParams performanceParams) {
            Long l = performanceParams.id;
            if (l == null) {
                n29Var.g(1);
            } else {
                n29Var.e(1, l.longValue());
            }
            String str = performanceParams.reportParams;
            if (str == null) {
                n29Var.g(2);
            } else {
                n29Var.a0(2, str);
            }
            n29Var.e(3, performanceParams.level);
            Long l2 = performanceParams.id;
            if (l2 == null) {
                n29Var.g(4);
            } else {
                n29Var.e(4, l2.longValue());
            }
        }

        @Override // defpackage.y93
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `PERFORMANCE_PARAMS` SET `_id` = ?,`REPORT_PARAMS` = ?,`LEVEL` = ? WHERE `_id` = ?";
        }
    };

    public VictorRoomDao_Impl(@NonNull RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
    }

    @NonNull
    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$activatePlayStatisticsTask$37(String str, int i2, g29 g29Var) {
        return Integer.valueOf(super.activatePlayStatisticsTask(str, i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long lambda$countCacheBooks$49(String str, String str2, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT COUNT(*) FROM CACHE_BOOK_ENTITY WHERE USER_ID = ? AND PLAYLET_ID = ?");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            if (str2 == null) {
                n29VarO.g(2);
            } else {
                n29VarO.a0(2, str2);
            }
            Long lValueOf = Long.valueOf(n29VarO.N() ? n29VarO.getLong(0) : 0L);
            n29VarO.close();
            return lValueOf;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long lambda$countComicBook$52(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT COUNT(*) FROM COMIC_BOOK_CACHE_ENTITY WHERE UNIQUE_ID = ?");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            Long lValueOf = Long.valueOf(n29VarO.N() ? n29VarO.getLong(0) : 0L);
            n29VarO.close();
            return lValueOf;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long lambda$countForyou$54(g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT COUNT(*) FROM FORYOU_CACHE_ENTITY");
        try {
            return Long.valueOf(n29VarO.N() ? n29VarO.getLong(0) : 0L);
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long lambda$countNovelBook$68(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT COUNT(*) FROM NOVEL_BOOK_CACHE_ENTITY WHERE UNIQUE_ID = ?");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            Long lValueOf = Long.valueOf(n29VarO.N() ? n29VarO.getLong(0) : 0L);
            n29VarO.close();
            return lValueOf;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$countSearchHistory$75(g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT COUNT(*) FROM SearchHistory");
        try {
            return Integer.valueOf(n29VarO.N() ? (int) n29VarO.getLong(0) : 0);
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$deleteAllPushConfigs$93(g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("DELETE FROM PUSH_CONFIG_ENTITY");
        try {
            n29VarO.N();
            return null;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$deleteAllPushIndexes$94(g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("DELETE FROM PUSH_INDEX_ENTITY");
        try {
            n29VarO.N();
            return null;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$deleteAllSearchHistory$96(g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("DELETE FROM SearchHistory");
        try {
            n29VarO.N();
            return null;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$deleteBookWatch$18(BookWatchRecordEntity bookWatchRecordEntity, g29 g29Var) {
        this.__deleteAdapterOfBookWatchRecordEntity.handle(g29Var, bookWatchRecordEntity);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$deleteCacheBook$20(CacheBookEntity cacheBookEntity, g29 g29Var) {
        this.__deleteAdapterOfCacheBookEntity.handle(g29Var, cacheBookEntity);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$deleteCollectBook$83(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("DELETE FROM CollectBook WHERE `KEY` = ?");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            n29VarO.N();
            n29VarO.close();
            return null;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$deleteCollectBooks$84(String str, List list, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O(str);
        try {
            Iterator it = list.iterator();
            int i2 = 1;
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (str2 == null) {
                    n29VarO.g(i2);
                } else {
                    n29VarO.a0(i2, str2);
                }
                i2++;
            }
            n29VarO.N();
            return null;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$deleteComicBook$86(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("DELETE FROM COMIC_BOOK_CACHE_ENTITY WHERE UNIQUE_ID = ?");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            n29VarO.N();
            n29VarO.close();
            return null;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$deleteForyou$21(ForyouCacheEntity foryouCacheEntity, g29 g29Var) {
        this.__deleteAdapterOfForyouCacheEntity.handle(g29Var, foryouCacheEntity);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$deleteHistory$22(List list, g29 g29Var) {
        this.__deleteAdapterOfHistoryBookEntity.handleMultiple(g29Var, list);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$deleteHistory$87(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("DELETE FROM HistoryBook WHERE `KEY` = ?");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            n29VarO.N();
            n29VarO.close();
            return null;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$deleteHistoryKeys$88(String str, List list, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O(str);
        try {
            Iterator it = list.iterator();
            int i2 = 1;
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (str2 == null) {
                    n29VarO.g(i2);
                } else {
                    n29VarO.a0(i2, str2);
                }
                i2++;
            }
            n29VarO.N();
            return null;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$deleteInteractWatch$19(InteractBookWatchRecordEntity interactBookWatchRecordEntity, g29 g29Var) {
        this.__deleteAdapterOfInteractBookWatchRecordEntity.handle(g29Var, interactBookWatchRecordEntity);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$deleteMapleAd$23(MapleAdEntity mapleAdEntity, g29 g29Var) {
        this.__deleteAdapterOfMapleAdEntity.handle(g29Var, mapleAdEntity);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$deleteNotice$24(NoticeSubscribeEntity noticeSubscribeEntity, g29 g29Var) {
        this.__deleteAdapterOfNoticeSubscribeEntity.handle(g29Var, noticeSubscribeEntity);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$deleteNoticesByBookIds$91(String str, String str2, List list, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O(str);
        try {
            if (str2 == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str2);
            }
            Iterator it = list.iterator();
            int i2 = 2;
            while (it.hasNext()) {
                String str3 = (String) it.next();
                if (str3 == null) {
                    n29VarO.g(i2);
                } else {
                    n29VarO.a0(i2, str3);
                }
                i2++;
            }
            n29VarO.N();
            n29VarO.close();
            return null;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$deleteNoticesForUser$90(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("DELETE FROM NoticeSubscribe WHERE USER_ID = ?");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            n29VarO.N();
            n29VarO.close();
            return null;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$deleteNovelBook$92(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("DELETE FROM NOVEL_BOOK_CACHE_ENTITY WHERE UNIQUE_ID = ?");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            n29VarO.N();
            n29VarO.close();
            return null;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$deleteOldPlayStatisticsWatch$82(String str, int i2, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("DELETE FROM PLAY_STATISTICS_WATCH_RECORD_ENTITY WHERE TASK_ID = ? AND TASK_INDEX < ?");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            n29VarO.e(2, i2);
            n29VarO.N();
            n29VarO.close();
            return null;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$deletePerformance$31(List list, g29 g29Var) {
        this.__deleteAdapterOfPerformanceParams.handleMultiple(g29Var, list);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$deletePerformance$97(long j, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("DELETE FROM PERFORMANCE_PARAMS WHERE _id = ?");
        try {
            n29VarO.e(1, j);
            n29VarO.N();
            return null;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$deletePushConfigs$25(List list, g29 g29Var) {
        this.__deleteAdapterOfPushConfigEntity.handleMultiple(g29Var, list);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$deletePushIndex$26(PushIndexEntity pushIndexEntity, g29 g29Var) {
        this.__deleteAdapterOfPushIndexEntity.handle(g29Var, pushIndexEntity);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$deletePushIndexes$27(List list, g29 g29Var) {
        this.__deleteAdapterOfPushIndexEntity.handleMultiple(g29Var, list);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$deleteReport$30(ReportParams reportParams, g29 g29Var) {
        this.__deleteAdapterOfReportParams.handle(g29Var, reportParams);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$deleteReports$29(List list, g29 g29Var) {
        this.__deleteAdapterOfReportParams.handleMultiple(g29Var, list);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$deleteSearchHistory$28(List list, g29 g29Var) {
        this.__deleteAdapterOfSearchHistoryEntity.handleMultiple(g29Var, list);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$deleteSearchHistory$95(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("DELETE FROM SearchHistory WHERE SEARCH_KEY = ?");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            n29VarO.N();
            n29VarO.close();
            return null;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ BookWatchRecordEntity lambda$findBookWatch$41(String str, String str2, String str3, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM BOOK_WATCH_RECORD_ENTITY WHERE USER_ID = ? AND BOOK_ID = ? AND CHAPTER_ID = ? LIMIT 1");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            if (str2 == null) {
                n29VarO.g(2);
            } else {
                n29VarO.a0(2, str2);
            }
            if (str3 == null) {
                n29VarO.g(3);
            } else {
                n29VarO.a0(3, str3);
            }
            int iR = ki1.r(n29VarO, "ID");
            int iR2 = ki1.r(n29VarO, "USER_ID");
            int iR3 = ki1.r(n29VarO, "BOOK_ID");
            int iR4 = ki1.r(n29VarO, "CHAPTER_ID");
            int iR5 = ki1.r(n29VarO, "VALID_WATCH_TIME");
            BookWatchRecordEntity bookWatchRecordEntity = null;
            String strT0 = null;
            if (n29VarO.N()) {
                BookWatchRecordEntity bookWatchRecordEntity2 = new BookWatchRecordEntity();
                bookWatchRecordEntity2.setId(n29VarO.isNull(iR) ? null : n29VarO.t0(iR));
                bookWatchRecordEntity2.setUserId(n29VarO.isNull(iR2) ? null : n29VarO.t0(iR2));
                bookWatchRecordEntity2.setBookId(n29VarO.isNull(iR3) ? null : n29VarO.t0(iR3));
                if (!n29VarO.isNull(iR4)) {
                    strT0 = n29VarO.t0(iR4);
                }
                bookWatchRecordEntity2.setChapterId(strT0);
                bookWatchRecordEntity2.setValidWatchTime(n29VarO.getLong(iR5));
                bookWatchRecordEntity = bookWatchRecordEntity2;
            }
            n29VarO.close();
            return bookWatchRecordEntity;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$findCacheBooks$46(String str, String str2, String str3, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM CACHE_BOOK_ENTITY WHERE USER_ID = ? AND PLAYLET_ID = ? AND CHAPTER_ID = ?");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            if (str2 == null) {
                n29VarO.g(2);
            } else {
                n29VarO.a0(2, str2);
            }
            if (str3 == null) {
                n29VarO.g(3);
            } else {
                n29VarO.a0(3, str3);
            }
            int iR = ki1.r(n29VarO, "UNIQUE_ID");
            int iR2 = ki1.r(n29VarO, "USER_ID");
            int iR3 = ki1.r(n29VarO, "PLAYLET_ID");
            int iR4 = ki1.r(n29VarO, "CHAPTER_ID");
            int iR5 = ki1.r(n29VarO, "IS_LOCK");
            int iR6 = ki1.r(n29VarO, "LOCK_COIN");
            int iR7 = ki1.r(n29VarO, "PLAYED_TIME");
            int iR8 = ki1.r(n29VarO, "IS_COMPLETED");
            int iR9 = ki1.r(n29VarO, "SUBTITLE_LANG");
            int iR10 = ki1.r(n29VarO, "UPDATE_TIME");
            ArrayList arrayList = new ArrayList();
            while (n29VarO.N()) {
                CacheBookEntity cacheBookEntity = new CacheBookEntity();
                if (n29VarO.isNull(iR)) {
                    cacheBookEntity.uniqueId = null;
                } else {
                    cacheBookEntity.uniqueId = n29VarO.t0(iR);
                }
                if (n29VarO.isNull(iR2)) {
                    cacheBookEntity.userId = null;
                } else {
                    cacheBookEntity.userId = n29VarO.t0(iR2);
                }
                if (n29VarO.isNull(iR3)) {
                    cacheBookEntity.playletId = null;
                } else {
                    cacheBookEntity.playletId = n29VarO.t0(iR3);
                }
                if (n29VarO.isNull(iR4)) {
                    cacheBookEntity.chapterId = null;
                } else {
                    cacheBookEntity.chapterId = n29VarO.t0(iR4);
                }
                int i2 = iR4;
                cacheBookEntity.isLock = (int) n29VarO.getLong(iR5);
                cacheBookEntity.lockCoin = (int) n29VarO.getLong(iR6);
                cacheBookEntity.playedTime = n29VarO.getLong(iR7);
                cacheBookEntity.isCompleted = ((int) n29VarO.getLong(iR8)) != 0;
                if (n29VarO.isNull(iR9)) {
                    cacheBookEntity.subtitleLang = null;
                } else {
                    cacheBookEntity.subtitleLang = n29VarO.t0(iR9);
                }
                cacheBookEntity.updateTime = n29VarO.getLong(iR10);
                arrayList.add(cacheBookEntity);
                iR4 = i2;
            }
            n29VarO.close();
            return arrayList;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$findCacheBooks$47(String str, String str2, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM CACHE_BOOK_ENTITY WHERE USER_ID = ? AND PLAYLET_ID = ? ORDER BY UPDATE_TIME DESC");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            if (str2 == null) {
                n29VarO.g(2);
            } else {
                n29VarO.a0(2, str2);
            }
            int iR = ki1.r(n29VarO, "UNIQUE_ID");
            int iR2 = ki1.r(n29VarO, "USER_ID");
            int iR3 = ki1.r(n29VarO, "PLAYLET_ID");
            int iR4 = ki1.r(n29VarO, "CHAPTER_ID");
            int iR5 = ki1.r(n29VarO, "IS_LOCK");
            int iR6 = ki1.r(n29VarO, "LOCK_COIN");
            int iR7 = ki1.r(n29VarO, "PLAYED_TIME");
            int iR8 = ki1.r(n29VarO, "IS_COMPLETED");
            int iR9 = ki1.r(n29VarO, "SUBTITLE_LANG");
            int iR10 = ki1.r(n29VarO, "UPDATE_TIME");
            ArrayList arrayList = new ArrayList();
            while (n29VarO.N()) {
                CacheBookEntity cacheBookEntity = new CacheBookEntity();
                if (n29VarO.isNull(iR)) {
                    cacheBookEntity.uniqueId = null;
                } else {
                    cacheBookEntity.uniqueId = n29VarO.t0(iR);
                }
                if (n29VarO.isNull(iR2)) {
                    cacheBookEntity.userId = null;
                } else {
                    cacheBookEntity.userId = n29VarO.t0(iR2);
                }
                if (n29VarO.isNull(iR3)) {
                    cacheBookEntity.playletId = null;
                } else {
                    cacheBookEntity.playletId = n29VarO.t0(iR3);
                }
                if (n29VarO.isNull(iR4)) {
                    cacheBookEntity.chapterId = null;
                } else {
                    cacheBookEntity.chapterId = n29VarO.t0(iR4);
                }
                int i2 = iR3;
                cacheBookEntity.isLock = (int) n29VarO.getLong(iR5);
                cacheBookEntity.lockCoin = (int) n29VarO.getLong(iR6);
                cacheBookEntity.playedTime = n29VarO.getLong(iR7);
                cacheBookEntity.isCompleted = ((int) n29VarO.getLong(iR8)) != 0;
                if (n29VarO.isNull(iR9)) {
                    cacheBookEntity.subtitleLang = null;
                } else {
                    cacheBookEntity.subtitleLang = n29VarO.t0(iR9);
                }
                cacheBookEntity.updateTime = n29VarO.getLong(iR10);
                arrayList.add(cacheBookEntity);
                iR3 = i2;
            }
            n29VarO.close();
            return arrayList;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ComicBookCacheEntity lambda$findComicBook$53(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM COMIC_BOOK_CACHE_ENTITY WHERE UNIQUE_ID = ? LIMIT 1");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            int iR = ki1.r(n29VarO, "UNIQUE_ID");
            int iR2 = ki1.r(n29VarO, "USER_ID");
            int iR3 = ki1.r(n29VarO, "BOOK_ID");
            int iR4 = ki1.r(n29VarO, "BOOK_NAME");
            int iR5 = ki1.r(n29VarO, "BOOK_PIC");
            int iR6 = ki1.r(n29VarO, "CUR_CHAPTER_ID");
            int iR7 = ki1.r(n29VarO, "CUR_VOLUME_ID");
            int iR8 = ki1.r(n29VarO, "CUR_CHAPTER_INDEX");
            int iR9 = ki1.r(n29VarO, "CUR_CHAPTER_INDEX_OFFSET");
            int iR10 = ki1.r(n29VarO, "CUR_CHAPTER_CONTENT");
            ComicBookCacheEntity comicBookCacheEntity = null;
            if (n29VarO.N()) {
                ComicBookCacheEntity comicBookCacheEntity2 = new ComicBookCacheEntity();
                if (n29VarO.isNull(iR)) {
                    comicBookCacheEntity2.uniqueId = null;
                } else {
                    comicBookCacheEntity2.uniqueId = n29VarO.t0(iR);
                }
                if (n29VarO.isNull(iR2)) {
                    comicBookCacheEntity2.userId = null;
                } else {
                    comicBookCacheEntity2.userId = n29VarO.t0(iR2);
                }
                if (n29VarO.isNull(iR3)) {
                    comicBookCacheEntity2.bookId = null;
                } else {
                    comicBookCacheEntity2.bookId = n29VarO.t0(iR3);
                }
                if (n29VarO.isNull(iR4)) {
                    comicBookCacheEntity2.bookName = null;
                } else {
                    comicBookCacheEntity2.bookName = n29VarO.t0(iR4);
                }
                if (n29VarO.isNull(iR5)) {
                    comicBookCacheEntity2.bookPic = null;
                } else {
                    comicBookCacheEntity2.bookPic = n29VarO.t0(iR5);
                }
                if (n29VarO.isNull(iR6)) {
                    comicBookCacheEntity2.curChapterId = null;
                } else {
                    comicBookCacheEntity2.curChapterId = n29VarO.t0(iR6);
                }
                if (n29VarO.isNull(iR7)) {
                    comicBookCacheEntity2.curVolumeId = null;
                } else {
                    comicBookCacheEntity2.curVolumeId = n29VarO.t0(iR7);
                }
                comicBookCacheEntity2.curChapterIndex = (int) n29VarO.getLong(iR8);
                comicBookCacheEntity2.curChapterIndexOffset = (int) n29VarO.getLong(iR9);
                if (n29VarO.isNull(iR10)) {
                    comicBookCacheEntity2.curChapterContent = null;
                } else {
                    comicBookCacheEntity2.curChapterContent = n29VarO.getBlob(iR10);
                }
                comicBookCacheEntity = comicBookCacheEntity2;
            }
            n29VarO.close();
            return comicBookCacheEntity;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$findHistoryByBookId$61(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM HistoryBook WHERE BOOK_ID = ?");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            int iR = ki1.r(n29VarO, "KEY");
            int iR2 = ki1.r(n29VarO, "T_BOOK_ID");
            int iR3 = ki1.r(n29VarO, "BOOK_ID");
            int iR4 = ki1.r(n29VarO, "USER_ID");
            int iR5 = ki1.r(n29VarO, "BOOK_TITLE");
            int iR6 = ki1.r(n29VarO, "BOOK_PIC");
            int iR7 = ki1.r(n29VarO, "CHAPTER_INDEX");
            int iR8 = ki1.r(n29VarO, "READ_RECORD");
            int iR9 = ki1.r(n29VarO, "CHAPTER_COUNT");
            int iR10 = ki1.r(n29VarO, "READ_PROGRESS");
            int iR11 = ki1.r(n29VarO, "LAST_READ");
            int iR12 = ki1.r(n29VarO, "IS_COLLECT");
            int iR13 = ki1.r(n29VarO, "BOOK_TYPE");
            ArrayList arrayList = new ArrayList();
            while (n29VarO.N()) {
                HistoryBookEntity historyBookEntity = new HistoryBookEntity();
                historyBookEntity.setKey(n29VarO.isNull(iR) ? null : n29VarO.t0(iR));
                historyBookEntity.setTBookId(n29VarO.isNull(iR2) ? null : n29VarO.t0(iR2));
                historyBookEntity.setBookId(n29VarO.isNull(iR3) ? null : n29VarO.t0(iR3));
                historyBookEntity.setUserId(n29VarO.isNull(iR4) ? null : n29VarO.t0(iR4));
                historyBookEntity.setBookTitle(n29VarO.isNull(iR5) ? null : n29VarO.t0(iR5));
                historyBookEntity.setBookPic(n29VarO.isNull(iR6) ? null : n29VarO.t0(iR6));
                historyBookEntity.setChapterIndex(n29VarO.isNull(iR7) ? null : n29VarO.t0(iR7));
                historyBookEntity.setReadRecord(n29VarO.isNull(iR8) ? null : n29VarO.t0(iR8));
                int i2 = iR2;
                int i3 = iR3;
                historyBookEntity.setChapterCount((int) n29VarO.getLong(iR9));
                historyBookEntity.setReadProgress((int) n29VarO.getLong(iR10));
                historyBookEntity.setLastRead(n29VarO.getLong(iR11));
                historyBookEntity.setIsCollect(((int) n29VarO.getLong(iR12)) != 0);
                historyBookEntity.setBookType((int) n29VarO.getLong(iR13));
                arrayList.add(historyBookEntity);
                iR2 = i2;
                iR3 = i3;
                iR = iR;
            }
            n29VarO.close();
            return arrayList;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InteractBookWatchRecordEntity lambda$findInteractWatch$44(String str, String str2, String str3, String str4, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM INTERACT_BOOK_WATCH_RECORD_ENTITY WHERE USER_ID = ? AND BOOK_ID = ? AND CHAPTER_ID = ? AND CLIP_ID = ? LIMIT 1");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            if (str2 == null) {
                n29VarO.g(2);
            } else {
                n29VarO.a0(2, str2);
            }
            if (str3 == null) {
                n29VarO.g(3);
            } else {
                n29VarO.a0(3, str3);
            }
            if (str4 == null) {
                n29VarO.g(4);
            } else {
                n29VarO.a0(4, str4);
            }
            int iR = ki1.r(n29VarO, "ID");
            int iR2 = ki1.r(n29VarO, "USER_ID");
            int iR3 = ki1.r(n29VarO, "BOOK_ID");
            int iR4 = ki1.r(n29VarO, "CHAPTER_ID");
            int iR5 = ki1.r(n29VarO, "CLIP_ID");
            int iR6 = ki1.r(n29VarO, "VALID_WATCH_TIME");
            InteractBookWatchRecordEntity interactBookWatchRecordEntity = null;
            String strT0 = null;
            if (n29VarO.N()) {
                InteractBookWatchRecordEntity interactBookWatchRecordEntity2 = new InteractBookWatchRecordEntity();
                interactBookWatchRecordEntity2.setId(n29VarO.isNull(iR) ? null : n29VarO.t0(iR));
                interactBookWatchRecordEntity2.setUserId(n29VarO.isNull(iR2) ? null : n29VarO.t0(iR2));
                interactBookWatchRecordEntity2.setBookId(n29VarO.isNull(iR3) ? null : n29VarO.t0(iR3));
                interactBookWatchRecordEntity2.setChapterId(n29VarO.isNull(iR4) ? null : n29VarO.t0(iR4));
                if (!n29VarO.isNull(iR5)) {
                    strT0 = n29VarO.t0(iR5);
                }
                interactBookWatchRecordEntity2.setClipId(strT0);
                interactBookWatchRecordEntity2.setValidWatchTime(n29VarO.getLong(iR6));
                interactBookWatchRecordEntity = interactBookWatchRecordEntity2;
            }
            n29VarO.close();
            return interactBookWatchRecordEntity;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InteractBookWatchRecordEntity lambda$findInteractWatchById$43(long j, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM INTERACT_BOOK_WATCH_RECORD_ENTITY WHERE ID = ? LIMIT 1");
        try {
            n29VarO.e(1, j);
            int iR = ki1.r(n29VarO, "ID");
            int iR2 = ki1.r(n29VarO, "USER_ID");
            int iR3 = ki1.r(n29VarO, "BOOK_ID");
            int iR4 = ki1.r(n29VarO, "CHAPTER_ID");
            int iR5 = ki1.r(n29VarO, "CLIP_ID");
            int iR6 = ki1.r(n29VarO, "VALID_WATCH_TIME");
            InteractBookWatchRecordEntity interactBookWatchRecordEntity = null;
            String strT0 = null;
            if (n29VarO.N()) {
                InteractBookWatchRecordEntity interactBookWatchRecordEntity2 = new InteractBookWatchRecordEntity();
                interactBookWatchRecordEntity2.setId(n29VarO.isNull(iR) ? null : n29VarO.t0(iR));
                interactBookWatchRecordEntity2.setUserId(n29VarO.isNull(iR2) ? null : n29VarO.t0(iR2));
                interactBookWatchRecordEntity2.setBookId(n29VarO.isNull(iR3) ? null : n29VarO.t0(iR3));
                interactBookWatchRecordEntity2.setChapterId(n29VarO.isNull(iR4) ? null : n29VarO.t0(iR4));
                if (!n29VarO.isNull(iR5)) {
                    strT0 = n29VarO.t0(iR5);
                }
                interactBookWatchRecordEntity2.setClipId(strT0);
                interactBookWatchRecordEntity2.setValidWatchTime(n29VarO.getLong(iR6));
                interactBookWatchRecordEntity = interactBookWatchRecordEntity2;
            }
            return interactBookWatchRecordEntity;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ CacheBookEntity lambda$findLatestCacheBook$48(String str, String str2, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM CACHE_BOOK_ENTITY WHERE USER_ID = ? AND PLAYLET_ID = ? ORDER BY UPDATE_TIME DESC LIMIT 1");
        boolean z = true;
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            if (str2 == null) {
                n29VarO.g(2);
            } else {
                n29VarO.a0(2, str2);
            }
            int iR = ki1.r(n29VarO, "UNIQUE_ID");
            int iR2 = ki1.r(n29VarO, "USER_ID");
            int iR3 = ki1.r(n29VarO, "PLAYLET_ID");
            int iR4 = ki1.r(n29VarO, "CHAPTER_ID");
            int iR5 = ki1.r(n29VarO, "IS_LOCK");
            int iR6 = ki1.r(n29VarO, "LOCK_COIN");
            int iR7 = ki1.r(n29VarO, "PLAYED_TIME");
            int iR8 = ki1.r(n29VarO, "IS_COMPLETED");
            int iR9 = ki1.r(n29VarO, "SUBTITLE_LANG");
            int iR10 = ki1.r(n29VarO, "UPDATE_TIME");
            CacheBookEntity cacheBookEntity = null;
            if (n29VarO.N()) {
                CacheBookEntity cacheBookEntity2 = new CacheBookEntity();
                if (n29VarO.isNull(iR)) {
                    cacheBookEntity2.uniqueId = null;
                } else {
                    cacheBookEntity2.uniqueId = n29VarO.t0(iR);
                }
                if (n29VarO.isNull(iR2)) {
                    cacheBookEntity2.userId = null;
                } else {
                    cacheBookEntity2.userId = n29VarO.t0(iR2);
                }
                if (n29VarO.isNull(iR3)) {
                    cacheBookEntity2.playletId = null;
                } else {
                    cacheBookEntity2.playletId = n29VarO.t0(iR3);
                }
                if (n29VarO.isNull(iR4)) {
                    cacheBookEntity2.chapterId = null;
                } else {
                    cacheBookEntity2.chapterId = n29VarO.t0(iR4);
                }
                cacheBookEntity2.isLock = (int) n29VarO.getLong(iR5);
                cacheBookEntity2.lockCoin = (int) n29VarO.getLong(iR6);
                cacheBookEntity2.playedTime = n29VarO.getLong(iR7);
                if (((int) n29VarO.getLong(iR8)) == 0) {
                    z = false;
                }
                cacheBookEntity2.isCompleted = z;
                if (n29VarO.isNull(iR9)) {
                    cacheBookEntity2.subtitleLang = null;
                } else {
                    cacheBookEntity2.subtitleLang = n29VarO.t0(iR9);
                }
                cacheBookEntity2.updateTime = n29VarO.getLong(iR10);
                cacheBookEntity = cacheBookEntity2;
            }
            n29VarO.close();
            return cacheBookEntity;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ NoticeSubscribeEntity lambda$findNotice$65(String str, String str2, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM NoticeSubscribe WHERE USER_ID = ? AND BOOK_ID = ? LIMIT 1");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            if (str2 == null) {
                n29VarO.g(2);
            } else {
                n29VarO.a0(2, str2);
            }
            int iR = ki1.r(n29VarO, "KEY");
            int iR2 = ki1.r(n29VarO, "BOOK_NAME");
            int iR3 = ki1.r(n29VarO, "BOOK_ID");
            int iR4 = ki1.r(n29VarO, "USER_ID");
            int iR5 = ki1.r(n29VarO, "BOOK_TITLE");
            int iR6 = ki1.r(n29VarO, "CALENDAR_EVENT_ID");
            int iR7 = ki1.r(n29VarO, "NOTICE_TYPE");
            int iR8 = ki1.r(n29VarO, "ONLINE_TIMESTAMP");
            int iR9 = ki1.r(n29VarO, "COUPON_STATUS");
            NoticeSubscribeEntity noticeSubscribeEntity = null;
            Long lValueOf = null;
            if (n29VarO.N()) {
                NoticeSubscribeEntity noticeSubscribeEntity2 = new NoticeSubscribeEntity();
                noticeSubscribeEntity2.setKey(n29VarO.isNull(iR) ? null : n29VarO.t0(iR));
                noticeSubscribeEntity2.setBookName(n29VarO.isNull(iR2) ? null : n29VarO.t0(iR2));
                noticeSubscribeEntity2.setBookId(n29VarO.isNull(iR3) ? null : n29VarO.t0(iR3));
                noticeSubscribeEntity2.setUserId(n29VarO.isNull(iR4) ? null : n29VarO.t0(iR4));
                noticeSubscribeEntity2.setBookTitle(n29VarO.isNull(iR5) ? null : n29VarO.t0(iR5));
                noticeSubscribeEntity2.setCalendarEventId(n29VarO.isNull(iR6) ? null : Long.valueOf(n29VarO.getLong(iR6)));
                noticeSubscribeEntity2.setNoticeType(n29VarO.isNull(iR7) ? null : n29VarO.t0(iR7));
                if (!n29VarO.isNull(iR8)) {
                    lValueOf = Long.valueOf(n29VarO.getLong(iR8));
                }
                noticeSubscribeEntity2.setOnlineTimestamp(lValueOf);
                noticeSubscribeEntity2.setCouponStatus((int) n29VarO.getLong(iR9));
                noticeSubscribeEntity = noticeSubscribeEntity2;
            }
            n29VarO.close();
            return noticeSubscribeEntity;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$findNoticesByBookIds$67(String str, String str2, List list, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O(str);
        try {
            if (str2 == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str2);
            }
            Iterator it = list.iterator();
            int i2 = 2;
            while (it.hasNext()) {
                String str3 = (String) it.next();
                if (str3 == null) {
                    n29VarO.g(i2);
                } else {
                    n29VarO.a0(i2, str3);
                }
                i2++;
            }
            int iR = ki1.r(n29VarO, "KEY");
            int iR2 = ki1.r(n29VarO, "BOOK_NAME");
            int iR3 = ki1.r(n29VarO, "BOOK_ID");
            int iR4 = ki1.r(n29VarO, "USER_ID");
            int iR5 = ki1.r(n29VarO, "BOOK_TITLE");
            int iR6 = ki1.r(n29VarO, "CALENDAR_EVENT_ID");
            int iR7 = ki1.r(n29VarO, "NOTICE_TYPE");
            int iR8 = ki1.r(n29VarO, "ONLINE_TIMESTAMP");
            int iR9 = ki1.r(n29VarO, "COUPON_STATUS");
            ArrayList arrayList = new ArrayList();
            while (n29VarO.N()) {
                NoticeSubscribeEntity noticeSubscribeEntity = new NoticeSubscribeEntity();
                Long lValueOf = null;
                noticeSubscribeEntity.setKey(n29VarO.isNull(iR) ? null : n29VarO.t0(iR));
                noticeSubscribeEntity.setBookName(n29VarO.isNull(iR2) ? null : n29VarO.t0(iR2));
                noticeSubscribeEntity.setBookId(n29VarO.isNull(iR3) ? null : n29VarO.t0(iR3));
                noticeSubscribeEntity.setUserId(n29VarO.isNull(iR4) ? null : n29VarO.t0(iR4));
                noticeSubscribeEntity.setBookTitle(n29VarO.isNull(iR5) ? null : n29VarO.t0(iR5));
                noticeSubscribeEntity.setCalendarEventId(n29VarO.isNull(iR6) ? null : Long.valueOf(n29VarO.getLong(iR6)));
                noticeSubscribeEntity.setNoticeType(n29VarO.isNull(iR7) ? null : n29VarO.t0(iR7));
                if (!n29VarO.isNull(iR8)) {
                    lValueOf = Long.valueOf(n29VarO.getLong(iR8));
                }
                noticeSubscribeEntity.setOnlineTimestamp(lValueOf);
                noticeSubscribeEntity.setCouponStatus((int) n29VarO.getLong(iR9));
                arrayList.add(noticeSubscribeEntity);
            }
            n29VarO.close();
            return arrayList;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$findNoticesForUser$66(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM NoticeSubscribe WHERE USER_ID = ?");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            int iR = ki1.r(n29VarO, "KEY");
            int iR2 = ki1.r(n29VarO, "BOOK_NAME");
            int iR3 = ki1.r(n29VarO, "BOOK_ID");
            int iR4 = ki1.r(n29VarO, "USER_ID");
            int iR5 = ki1.r(n29VarO, "BOOK_TITLE");
            int iR6 = ki1.r(n29VarO, "CALENDAR_EVENT_ID");
            int iR7 = ki1.r(n29VarO, "NOTICE_TYPE");
            int iR8 = ki1.r(n29VarO, "ONLINE_TIMESTAMP");
            int iR9 = ki1.r(n29VarO, "COUPON_STATUS");
            ArrayList arrayList = new ArrayList();
            while (n29VarO.N()) {
                NoticeSubscribeEntity noticeSubscribeEntity = new NoticeSubscribeEntity();
                Long lValueOf = null;
                noticeSubscribeEntity.setKey(n29VarO.isNull(iR) ? null : n29VarO.t0(iR));
                noticeSubscribeEntity.setBookName(n29VarO.isNull(iR2) ? null : n29VarO.t0(iR2));
                noticeSubscribeEntity.setBookId(n29VarO.isNull(iR3) ? null : n29VarO.t0(iR3));
                noticeSubscribeEntity.setUserId(n29VarO.isNull(iR4) ? null : n29VarO.t0(iR4));
                noticeSubscribeEntity.setBookTitle(n29VarO.isNull(iR5) ? null : n29VarO.t0(iR5));
                noticeSubscribeEntity.setCalendarEventId(n29VarO.isNull(iR6) ? null : Long.valueOf(n29VarO.getLong(iR6)));
                noticeSubscribeEntity.setNoticeType(n29VarO.isNull(iR7) ? null : n29VarO.t0(iR7));
                if (!n29VarO.isNull(iR8)) {
                    lValueOf = Long.valueOf(n29VarO.getLong(iR8));
                }
                noticeSubscribeEntity.setOnlineTimestamp(lValueOf);
                noticeSubscribeEntity.setCouponStatus((int) n29VarO.getLong(iR9));
                arrayList.add(noticeSubscribeEntity);
            }
            n29VarO.close();
            return arrayList;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ NovelBookCacheEntity lambda$findNovelBook$69(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM NOVEL_BOOK_CACHE_ENTITY WHERE UNIQUE_ID = ? LIMIT 1");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            int iR = ki1.r(n29VarO, "UNIQUE_ID");
            int iR2 = ki1.r(n29VarO, "USER_ID");
            int iR3 = ki1.r(n29VarO, "BOOK_ID");
            int iR4 = ki1.r(n29VarO, "BOOK_NAME");
            int iR5 = ki1.r(n29VarO, "CHAPTER_ID");
            int iR6 = ki1.r(n29VarO, "CHAPTER_NAME");
            int iR7 = ki1.r(n29VarO, "CUR_CHAPTER_INDEX");
            int iR8 = ki1.r(n29VarO, "CUR_CHAPTER_INDEX_OFFSET");
            int iR9 = ki1.r(n29VarO, "CUR_CHAPTER_CONTENT");
            int iR10 = ki1.r(n29VarO, "READ_TIME");
            int iR11 = ki1.r(n29VarO, "UPDATE_TIME");
            NovelBookCacheEntity novelBookCacheEntity = null;
            if (n29VarO.N()) {
                NovelBookCacheEntity novelBookCacheEntity2 = new NovelBookCacheEntity();
                if (n29VarO.isNull(iR)) {
                    novelBookCacheEntity2.uniqueId = null;
                } else {
                    novelBookCacheEntity2.uniqueId = n29VarO.t0(iR);
                }
                if (n29VarO.isNull(iR2)) {
                    novelBookCacheEntity2.userId = null;
                } else {
                    novelBookCacheEntity2.userId = n29VarO.t0(iR2);
                }
                if (n29VarO.isNull(iR3)) {
                    novelBookCacheEntity2.bookId = null;
                } else {
                    novelBookCacheEntity2.bookId = n29VarO.t0(iR3);
                }
                if (n29VarO.isNull(iR4)) {
                    novelBookCacheEntity2.bookName = null;
                } else {
                    novelBookCacheEntity2.bookName = n29VarO.t0(iR4);
                }
                if (n29VarO.isNull(iR5)) {
                    novelBookCacheEntity2.chapterId = null;
                } else {
                    novelBookCacheEntity2.chapterId = n29VarO.t0(iR5);
                }
                if (n29VarO.isNull(iR6)) {
                    novelBookCacheEntity2.chapterName = null;
                } else {
                    novelBookCacheEntity2.chapterName = n29VarO.t0(iR6);
                }
                novelBookCacheEntity2.curChapterIndex = (int) n29VarO.getLong(iR7);
                novelBookCacheEntity2.curChapterIndexOffset = (int) n29VarO.getLong(iR8);
                if (n29VarO.isNull(iR9)) {
                    novelBookCacheEntity2.curChapterContent = null;
                } else {
                    novelBookCacheEntity2.curChapterContent = n29VarO.getBlob(iR9);
                }
                novelBookCacheEntity2.readTime = n29VarO.getLong(iR10);
                novelBookCacheEntity2.updateTime = n29VarO.getLong(iR11);
                novelBookCacheEntity = novelBookCacheEntity2;
            }
            n29VarO.close();
            return novelBookCacheEntity;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$findPlayStatisticsTaskVersion$40(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT TASK_INDEX FROM PLAY_STATISTICS_TASK_VERSION_ENTITY WHERE TASK_ID = ? LIMIT 1");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            Integer numValueOf = null;
            if (n29VarO.N() && !n29VarO.isNull(0)) {
                numValueOf = Integer.valueOf((int) n29VarO.getLong(0));
            }
            n29VarO.close();
            return numValueOf;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PlayStatisticsWatchRecordEntity lambda$findPlayStatisticsWatch$39(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM PLAY_STATISTICS_WATCH_RECORD_ENTITY WHERE ID = ? LIMIT 1");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            int iR = ki1.r(n29VarO, "ID");
            int iR2 = ki1.r(n29VarO, "USER_ID");
            int iR3 = ki1.r(n29VarO, "TASK_ID");
            int iR4 = ki1.r(n29VarO, "TASK_INDEX");
            int iR5 = ki1.r(n29VarO, "BOOK_ID");
            int iR6 = ki1.r(n29VarO, "CHAPTER_ID");
            int iR7 = ki1.r(n29VarO, "VALID_WATCH_TIME");
            PlayStatisticsWatchRecordEntity playStatisticsWatchRecordEntity = null;
            if (n29VarO.N()) {
                playStatisticsWatchRecordEntity = new PlayStatisticsWatchRecordEntity(n29VarO.isNull(iR) ? null : n29VarO.t0(iR), n29VarO.isNull(iR2) ? null : n29VarO.t0(iR2), n29VarO.isNull(iR3) ? null : n29VarO.t0(iR3), (int) n29VarO.getLong(iR4), n29VarO.isNull(iR5) ? null : n29VarO.t0(iR5), n29VarO.isNull(iR6) ? null : n29VarO.t0(iR6), n29VarO.getLong(iR7));
            }
            n29VarO.close();
            return playStatisticsWatchRecordEntity;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PushIndexEntity lambda$findPushIndex$72(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM PUSH_INDEX_ENTITY WHERE PUSH_ID = ? LIMIT 1");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            int iR = ki1.r(n29VarO, "PUSH_ID");
            int iR2 = ki1.r(n29VarO, "USER_ID");
            int iR3 = ki1.r(n29VarO, "CREATE_TIME");
            int iR4 = ki1.r(n29VarO, "CACHE_EXPIRE_DAYS");
            int iR5 = ki1.r(n29VarO, "RETRY_TIMES");
            int iR6 = ki1.r(n29VarO, "CUR_RETRY_COUNT");
            int iR7 = ki1.r(n29VarO, "MESSAGE_HASH");
            int iR8 = ki1.r(n29VarO, "CONTENT");
            PushIndexEntity pushIndexEntity = null;
            if (n29VarO.N()) {
                PushIndexEntity pushIndexEntity2 = new PushIndexEntity();
                if (n29VarO.isNull(iR)) {
                    pushIndexEntity2.pushId = null;
                } else {
                    pushIndexEntity2.pushId = n29VarO.t0(iR);
                }
                if (n29VarO.isNull(iR2)) {
                    pushIndexEntity2.userId = null;
                } else {
                    pushIndexEntity2.userId = n29VarO.t0(iR2);
                }
                pushIndexEntity2.createTime = n29VarO.getLong(iR3);
                pushIndexEntity2.cacheExpireDays = (int) n29VarO.getLong(iR4);
                pushIndexEntity2.retryTimes = (int) n29VarO.getLong(iR5);
                pushIndexEntity2.curRetryCount = (int) n29VarO.getLong(iR6);
                if (n29VarO.isNull(iR7)) {
                    pushIndexEntity2.messageHash = null;
                } else {
                    pushIndexEntity2.messageHash = n29VarO.t0(iR7);
                }
                if (n29VarO.isNull(iR8)) {
                    pushIndexEntity2.content = null;
                } else {
                    pushIndexEntity2.content = n29VarO.getBlob(iR8);
                }
                pushIndexEntity = pushIndexEntity2;
            }
            n29VarO.close();
            return pushIndexEntity;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ VideoChapterAdEntity lambda$findVideoChapterAd$76(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM VideoChapterAd WHERE `KEY` = ? LIMIT 1");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            int iR = ki1.r(n29VarO, "KEY");
            int iR2 = ki1.r(n29VarO, "CHAPTER_ID");
            int iR3 = ki1.r(n29VarO, "SHOW_TIME");
            VideoChapterAdEntity videoChapterAdEntity = null;
            String strT0 = null;
            if (n29VarO.N()) {
                VideoChapterAdEntity videoChapterAdEntity2 = new VideoChapterAdEntity();
                videoChapterAdEntity2.setKey(n29VarO.isNull(iR) ? null : n29VarO.t0(iR));
                if (!n29VarO.isNull(iR2)) {
                    strT0 = n29VarO.t0(iR2);
                }
                videoChapterAdEntity2.setChapterId(strT0);
                videoChapterAdEntity2.setShowTime(n29VarO.getLong(iR3));
                videoChapterAdEntity = videoChapterAdEntity2;
            }
            n29VarO.close();
            return videoChapterAdEntity;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getAllBookWatch$42(g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM BOOK_WATCH_RECORD_ENTITY");
        try {
            int iR = ki1.r(n29VarO, "ID");
            int iR2 = ki1.r(n29VarO, "USER_ID");
            int iR3 = ki1.r(n29VarO, "BOOK_ID");
            int iR4 = ki1.r(n29VarO, "CHAPTER_ID");
            int iR5 = ki1.r(n29VarO, "VALID_WATCH_TIME");
            ArrayList arrayList = new ArrayList();
            while (n29VarO.N()) {
                BookWatchRecordEntity bookWatchRecordEntity = new BookWatchRecordEntity();
                String strT0 = null;
                bookWatchRecordEntity.setId(n29VarO.isNull(iR) ? null : n29VarO.t0(iR));
                bookWatchRecordEntity.setUserId(n29VarO.isNull(iR2) ? null : n29VarO.t0(iR2));
                bookWatchRecordEntity.setBookId(n29VarO.isNull(iR3) ? null : n29VarO.t0(iR3));
                if (!n29VarO.isNull(iR4)) {
                    strT0 = n29VarO.t0(iR4);
                }
                bookWatchRecordEntity.setChapterId(strT0);
                bookWatchRecordEntity.setValidWatchTime(n29VarO.getLong(iR5));
                arrayList.add(bookWatchRecordEntity);
            }
            return arrayList;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getAllInteractWatch$45(g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM INTERACT_BOOK_WATCH_RECORD_ENTITY");
        try {
            int iR = ki1.r(n29VarO, "ID");
            int iR2 = ki1.r(n29VarO, "USER_ID");
            int iR3 = ki1.r(n29VarO, "BOOK_ID");
            int iR4 = ki1.r(n29VarO, "CHAPTER_ID");
            int iR5 = ki1.r(n29VarO, "CLIP_ID");
            int iR6 = ki1.r(n29VarO, "VALID_WATCH_TIME");
            ArrayList arrayList = new ArrayList();
            while (n29VarO.N()) {
                InteractBookWatchRecordEntity interactBookWatchRecordEntity = new InteractBookWatchRecordEntity();
                String strT0 = null;
                interactBookWatchRecordEntity.setId(n29VarO.isNull(iR) ? null : n29VarO.t0(iR));
                interactBookWatchRecordEntity.setUserId(n29VarO.isNull(iR2) ? null : n29VarO.t0(iR2));
                interactBookWatchRecordEntity.setBookId(n29VarO.isNull(iR3) ? null : n29VarO.t0(iR3));
                interactBookWatchRecordEntity.setChapterId(n29VarO.isNull(iR4) ? null : n29VarO.t0(iR4));
                if (!n29VarO.isNull(iR5)) {
                    strT0 = n29VarO.t0(iR5);
                }
                interactBookWatchRecordEntity.setClipId(strT0);
                interactBookWatchRecordEntity.setValidWatchTime(n29VarO.getLong(iR6));
                arrayList.add(interactBookWatchRecordEntity);
            }
            return arrayList;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getCollectBooks$50(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM CollectBook WHERE USER_ID = ? ORDER BY LAST_READ DESC");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            int iR = ki1.r(n29VarO, "KEY");
            int iR2 = ki1.r(n29VarO, "T_BOOK_ID");
            int iR3 = ki1.r(n29VarO, "BOOK_ID");
            int iR4 = ki1.r(n29VarO, "USER_ID");
            int iR5 = ki1.r(n29VarO, "BOOK_TITLE");
            int iR6 = ki1.r(n29VarO, "BOOK_PIC");
            int iR7 = ki1.r(n29VarO, "READ_PROGRESS");
            int iR8 = ki1.r(n29VarO, "LAST_READ");
            int iR9 = ki1.r(n29VarO, "IS_SYNC_NETWORK");
            int iR10 = ki1.r(n29VarO, "IS_COLLECT");
            int iR11 = ki1.r(n29VarO, "BOOK_TYPE");
            ArrayList arrayList = new ArrayList();
            while (n29VarO.N()) {
                CollectBookEntity collectBookEntity = new CollectBookEntity();
                collectBookEntity.setKey(n29VarO.isNull(iR) ? null : n29VarO.t0(iR));
                collectBookEntity.setTBookId(n29VarO.isNull(iR2) ? null : n29VarO.t0(iR2));
                collectBookEntity.setBookId(n29VarO.isNull(iR3) ? null : n29VarO.t0(iR3));
                collectBookEntity.setUserId(n29VarO.isNull(iR4) ? null : n29VarO.t0(iR4));
                collectBookEntity.setBookTitle(n29VarO.isNull(iR5) ? null : n29VarO.t0(iR5));
                collectBookEntity.setBookPic(n29VarO.isNull(iR6) ? null : n29VarO.t0(iR6));
                int i2 = iR2;
                collectBookEntity.setReadProgress((int) n29VarO.getLong(iR7));
                collectBookEntity.setLastRead(n29VarO.getLong(iR8));
                collectBookEntity.setIsSyncNetwork(((int) n29VarO.getLong(iR9)) != 0);
                int i3 = iR3;
                collectBookEntity.setIsCollect(((int) n29VarO.getLong(iR10)) != 0);
                collectBookEntity.setBookType((int) n29VarO.getLong(iR11));
                arrayList.add(collectBookEntity);
                iR2 = i2;
                iR3 = i3;
            }
            n29VarO.close();
            return arrayList;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getCommonHistory$57(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM HistoryBook WHERE USER_ID = ? AND BOOK_TYPE != 2 ORDER BY LAST_READ DESC");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            int iR = ki1.r(n29VarO, "KEY");
            int iR2 = ki1.r(n29VarO, "T_BOOK_ID");
            int iR3 = ki1.r(n29VarO, "BOOK_ID");
            int iR4 = ki1.r(n29VarO, "USER_ID");
            int iR5 = ki1.r(n29VarO, "BOOK_TITLE");
            int iR6 = ki1.r(n29VarO, "BOOK_PIC");
            int iR7 = ki1.r(n29VarO, "CHAPTER_INDEX");
            int iR8 = ki1.r(n29VarO, "READ_RECORD");
            int iR9 = ki1.r(n29VarO, "CHAPTER_COUNT");
            int iR10 = ki1.r(n29VarO, "READ_PROGRESS");
            int iR11 = ki1.r(n29VarO, "LAST_READ");
            int iR12 = ki1.r(n29VarO, "IS_COLLECT");
            int iR13 = ki1.r(n29VarO, "BOOK_TYPE");
            ArrayList arrayList = new ArrayList();
            while (n29VarO.N()) {
                HistoryBookEntity historyBookEntity = new HistoryBookEntity();
                historyBookEntity.setKey(n29VarO.isNull(iR) ? null : n29VarO.t0(iR));
                historyBookEntity.setTBookId(n29VarO.isNull(iR2) ? null : n29VarO.t0(iR2));
                historyBookEntity.setBookId(n29VarO.isNull(iR3) ? null : n29VarO.t0(iR3));
                historyBookEntity.setUserId(n29VarO.isNull(iR4) ? null : n29VarO.t0(iR4));
                historyBookEntity.setBookTitle(n29VarO.isNull(iR5) ? null : n29VarO.t0(iR5));
                historyBookEntity.setBookPic(n29VarO.isNull(iR6) ? null : n29VarO.t0(iR6));
                historyBookEntity.setChapterIndex(n29VarO.isNull(iR7) ? null : n29VarO.t0(iR7));
                historyBookEntity.setReadRecord(n29VarO.isNull(iR8) ? null : n29VarO.t0(iR8));
                int i2 = iR2;
                int i3 = iR3;
                historyBookEntity.setChapterCount((int) n29VarO.getLong(iR9));
                historyBookEntity.setReadProgress((int) n29VarO.getLong(iR10));
                historyBookEntity.setLastRead(n29VarO.getLong(iR11));
                historyBookEntity.setIsCollect(((int) n29VarO.getLong(iR12)) != 0);
                historyBookEntity.setBookType((int) n29VarO.getLong(iR13));
                arrayList.add(historyBookEntity);
                iR2 = i2;
                iR3 = i3;
                iR = iR;
            }
            n29VarO.close();
            return arrayList;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getHallHistory$60(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM HistoryBook WHERE USER_ID = ? AND READ_PROGRESS > 0 ORDER BY LAST_READ DESC LIMIT 5");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            int iR = ki1.r(n29VarO, "KEY");
            int iR2 = ki1.r(n29VarO, "T_BOOK_ID");
            int iR3 = ki1.r(n29VarO, "BOOK_ID");
            int iR4 = ki1.r(n29VarO, "USER_ID");
            int iR5 = ki1.r(n29VarO, "BOOK_TITLE");
            int iR6 = ki1.r(n29VarO, "BOOK_PIC");
            int iR7 = ki1.r(n29VarO, "CHAPTER_INDEX");
            int iR8 = ki1.r(n29VarO, "READ_RECORD");
            int iR9 = ki1.r(n29VarO, "CHAPTER_COUNT");
            int iR10 = ki1.r(n29VarO, "READ_PROGRESS");
            int iR11 = ki1.r(n29VarO, "LAST_READ");
            int iR12 = ki1.r(n29VarO, "IS_COLLECT");
            int iR13 = ki1.r(n29VarO, "BOOK_TYPE");
            ArrayList arrayList = new ArrayList();
            while (n29VarO.N()) {
                HistoryBookEntity historyBookEntity = new HistoryBookEntity();
                historyBookEntity.setKey(n29VarO.isNull(iR) ? null : n29VarO.t0(iR));
                historyBookEntity.setTBookId(n29VarO.isNull(iR2) ? null : n29VarO.t0(iR2));
                historyBookEntity.setBookId(n29VarO.isNull(iR3) ? null : n29VarO.t0(iR3));
                historyBookEntity.setUserId(n29VarO.isNull(iR4) ? null : n29VarO.t0(iR4));
                historyBookEntity.setBookTitle(n29VarO.isNull(iR5) ? null : n29VarO.t0(iR5));
                historyBookEntity.setBookPic(n29VarO.isNull(iR6) ? null : n29VarO.t0(iR6));
                historyBookEntity.setChapterIndex(n29VarO.isNull(iR7) ? null : n29VarO.t0(iR7));
                historyBookEntity.setReadRecord(n29VarO.isNull(iR8) ? null : n29VarO.t0(iR8));
                int i2 = iR2;
                int i3 = iR3;
                historyBookEntity.setChapterCount((int) n29VarO.getLong(iR9));
                historyBookEntity.setReadProgress((int) n29VarO.getLong(iR10));
                historyBookEntity.setLastRead(n29VarO.getLong(iR11));
                historyBookEntity.setIsCollect(((int) n29VarO.getLong(iR12)) != 0);
                historyBookEntity.setBookType((int) n29VarO.getLong(iR13));
                arrayList.add(historyBookEntity);
                iR2 = i2;
                iR3 = i3;
                iR = iR;
            }
            n29VarO.close();
            return arrayList;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getHighLevelPerformance$79(g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM PERFORMANCE_PARAMS WHERE LEVEL > 0");
        try {
            int iR = ki1.r(n29VarO, DynamicRoomEventStore.ID_COLUMN);
            int iR2 = ki1.r(n29VarO, DynamicRoomEventStore.PAYLOAD_COLUMN);
            int iR3 = ki1.r(n29VarO, DynamicRoomEventStore.LEVEL_COLUMN);
            ArrayList arrayList = new ArrayList();
            while (n29VarO.N()) {
                PerformanceParams performanceParams = new PerformanceParams();
                if (n29VarO.isNull(iR)) {
                    performanceParams.id = null;
                } else {
                    performanceParams.id = Long.valueOf(n29VarO.getLong(iR));
                }
                if (n29VarO.isNull(iR2)) {
                    performanceParams.reportParams = null;
                } else {
                    performanceParams.reportParams = n29VarO.t0(iR2);
                }
                performanceParams.level = (int) n29VarO.getLong(iR3);
                arrayList.add(performanceParams);
            }
            return arrayList;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getHighLevelReports$77(g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM REPORT_PARAMS WHERE LEVEL > 0");
        try {
            int iR = ki1.r(n29VarO, DynamicRoomEventStore.ID_COLUMN);
            int iR2 = ki1.r(n29VarO, DynamicRoomEventStore.PAYLOAD_COLUMN);
            int iR3 = ki1.r(n29VarO, DynamicRoomEventStore.LEVEL_COLUMN);
            ArrayList arrayList = new ArrayList();
            while (n29VarO.N()) {
                ReportParams reportParams = new ReportParams();
                if (n29VarO.isNull(iR)) {
                    reportParams.id = null;
                } else {
                    reportParams.id = Long.valueOf(n29VarO.getLong(iR));
                }
                if (n29VarO.isNull(iR2)) {
                    reportParams.reportParams = null;
                } else {
                    reportParams.reportParams = n29VarO.t0(iR2);
                }
                reportParams.level = (int) n29VarO.getLong(iR3);
                arrayList.add(reportParams);
            }
            return arrayList;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getHistory$59(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM HistoryBook WHERE USER_ID = ? ORDER BY LAST_READ DESC");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            int iR = ki1.r(n29VarO, "KEY");
            int iR2 = ki1.r(n29VarO, "T_BOOK_ID");
            int iR3 = ki1.r(n29VarO, "BOOK_ID");
            int iR4 = ki1.r(n29VarO, "USER_ID");
            int iR5 = ki1.r(n29VarO, "BOOK_TITLE");
            int iR6 = ki1.r(n29VarO, "BOOK_PIC");
            int iR7 = ki1.r(n29VarO, "CHAPTER_INDEX");
            int iR8 = ki1.r(n29VarO, "READ_RECORD");
            int iR9 = ki1.r(n29VarO, "CHAPTER_COUNT");
            int iR10 = ki1.r(n29VarO, "READ_PROGRESS");
            int iR11 = ki1.r(n29VarO, "LAST_READ");
            int iR12 = ki1.r(n29VarO, "IS_COLLECT");
            int iR13 = ki1.r(n29VarO, "BOOK_TYPE");
            ArrayList arrayList = new ArrayList();
            while (n29VarO.N()) {
                HistoryBookEntity historyBookEntity = new HistoryBookEntity();
                historyBookEntity.setKey(n29VarO.isNull(iR) ? null : n29VarO.t0(iR));
                historyBookEntity.setTBookId(n29VarO.isNull(iR2) ? null : n29VarO.t0(iR2));
                historyBookEntity.setBookId(n29VarO.isNull(iR3) ? null : n29VarO.t0(iR3));
                historyBookEntity.setUserId(n29VarO.isNull(iR4) ? null : n29VarO.t0(iR4));
                historyBookEntity.setBookTitle(n29VarO.isNull(iR5) ? null : n29VarO.t0(iR5));
                historyBookEntity.setBookPic(n29VarO.isNull(iR6) ? null : n29VarO.t0(iR6));
                historyBookEntity.setChapterIndex(n29VarO.isNull(iR7) ? null : n29VarO.t0(iR7));
                historyBookEntity.setReadRecord(n29VarO.isNull(iR8) ? null : n29VarO.t0(iR8));
                int i2 = iR2;
                int i3 = iR3;
                historyBookEntity.setChapterCount((int) n29VarO.getLong(iR9));
                historyBookEntity.setReadProgress((int) n29VarO.getLong(iR10));
                historyBookEntity.setLastRead(n29VarO.getLong(iR11));
                historyBookEntity.setIsCollect(((int) n29VarO.getLong(iR12)) != 0);
                historyBookEntity.setBookType((int) n29VarO.getLong(iR13));
                arrayList.add(historyBookEntity);
                iR2 = i2;
                iR3 = i3;
                iR = iR;
            }
            n29VarO.close();
            return arrayList;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ HistoryBookEntity lambda$getLatestCommonHistory$58(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM HistoryBook WHERE USER_ID = ? AND BOOK_TYPE != 2 ORDER BY LAST_READ DESC LIMIT 1");
        boolean z = true;
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            int iR = ki1.r(n29VarO, "KEY");
            int iR2 = ki1.r(n29VarO, "T_BOOK_ID");
            int iR3 = ki1.r(n29VarO, "BOOK_ID");
            int iR4 = ki1.r(n29VarO, "USER_ID");
            int iR5 = ki1.r(n29VarO, "BOOK_TITLE");
            int iR6 = ki1.r(n29VarO, "BOOK_PIC");
            int iR7 = ki1.r(n29VarO, "CHAPTER_INDEX");
            int iR8 = ki1.r(n29VarO, "READ_RECORD");
            int iR9 = ki1.r(n29VarO, "CHAPTER_COUNT");
            int iR10 = ki1.r(n29VarO, "READ_PROGRESS");
            int iR11 = ki1.r(n29VarO, "LAST_READ");
            int iR12 = ki1.r(n29VarO, "IS_COLLECT");
            int iR13 = ki1.r(n29VarO, "BOOK_TYPE");
            HistoryBookEntity historyBookEntity = null;
            if (n29VarO.N()) {
                HistoryBookEntity historyBookEntity2 = new HistoryBookEntity();
                historyBookEntity2.setKey(n29VarO.isNull(iR) ? null : n29VarO.t0(iR));
                historyBookEntity2.setTBookId(n29VarO.isNull(iR2) ? null : n29VarO.t0(iR2));
                historyBookEntity2.setBookId(n29VarO.isNull(iR3) ? null : n29VarO.t0(iR3));
                historyBookEntity2.setUserId(n29VarO.isNull(iR4) ? null : n29VarO.t0(iR4));
                historyBookEntity2.setBookTitle(n29VarO.isNull(iR5) ? null : n29VarO.t0(iR5));
                historyBookEntity2.setBookPic(n29VarO.isNull(iR6) ? null : n29VarO.t0(iR6));
                historyBookEntity2.setChapterIndex(n29VarO.isNull(iR7) ? null : n29VarO.t0(iR7));
                historyBookEntity2.setReadRecord(n29VarO.isNull(iR8) ? null : n29VarO.t0(iR8));
                historyBookEntity2.setChapterCount((int) n29VarO.getLong(iR9));
                historyBookEntity2.setReadProgress((int) n29VarO.getLong(iR10));
                historyBookEntity2.setLastRead(n29VarO.getLong(iR11));
                if (((int) n29VarO.getLong(iR12)) == 0) {
                    z = false;
                }
                historyBookEntity2.setIsCollect(z);
                historyBookEntity2.setBookType((int) n29VarO.getLong(iR13));
                historyBookEntity = historyBookEntity2;
            }
            n29VarO.close();
            return historyBookEntity;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ MapleAdEntity lambda$getMapleAd$64(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM MapleAd WHERE CHAPTER_ID = ? ORDER BY EXPIRED_AT DESC LIMIT 1");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            int iR = ki1.r(n29VarO, "ID");
            int iR2 = ki1.r(n29VarO, "VIDEO_URL");
            int iR3 = ki1.r(n29VarO, "JUMP_URL");
            int iR4 = ki1.r(n29VarO, "EXPIRED_AT");
            int iR5 = ki1.r(n29VarO, "DELAY_TIME");
            int iR6 = ki1.r(n29VarO, "VIDEO_PATH");
            int iR7 = ki1.r(n29VarO, "VIDEO_PIC");
            int iR8 = ki1.r(n29VarO, "TITLE");
            int iR9 = ki1.r(n29VarO, "CONTENT");
            int iR10 = ki1.r(n29VarO, "JUMP_TYPE");
            int iR11 = ki1.r(n29VarO, "AD_POSITION_TYPE");
            int iR12 = ki1.r(n29VarO, "CHAPTER_ID");
            MapleAdEntity mapleAdEntity = null;
            String strT0 = null;
            if (n29VarO.N()) {
                MapleAdEntity mapleAdEntity2 = new MapleAdEntity();
                mapleAdEntity2.setId(n29VarO.isNull(iR) ? null : n29VarO.t0(iR));
                mapleAdEntity2.setVideoUrl(n29VarO.isNull(iR2) ? null : n29VarO.t0(iR2));
                mapleAdEntity2.setJumpUrl(n29VarO.isNull(iR3) ? null : n29VarO.t0(iR3));
                mapleAdEntity2.setExpiredAt(n29VarO.getLong(iR4));
                mapleAdEntity2.setDelayTime((int) n29VarO.getLong(iR5));
                mapleAdEntity2.setVideoPath(n29VarO.isNull(iR6) ? null : n29VarO.t0(iR6));
                mapleAdEntity2.setVideoPic(n29VarO.isNull(iR7) ? null : n29VarO.t0(iR7));
                mapleAdEntity2.setTitle(n29VarO.isNull(iR8) ? null : n29VarO.t0(iR8));
                mapleAdEntity2.setContent(n29VarO.isNull(iR9) ? null : n29VarO.t0(iR9));
                mapleAdEntity2.setJumpType((int) n29VarO.getLong(iR10));
                mapleAdEntity2.setAdPositionType((int) n29VarO.getLong(iR11));
                if (!n29VarO.isNull(iR12)) {
                    strT0 = n29VarO.t0(iR12);
                }
                mapleAdEntity2.setChapterId(strT0);
                mapleAdEntity = mapleAdEntity2;
            }
            n29VarO.close();
            return mapleAdEntity;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getMapleAds$62(g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM MapleAd ORDER BY EXPIRED_AT DESC");
        try {
            int iR = ki1.r(n29VarO, "ID");
            int iR2 = ki1.r(n29VarO, "VIDEO_URL");
            int iR3 = ki1.r(n29VarO, "JUMP_URL");
            int iR4 = ki1.r(n29VarO, "EXPIRED_AT");
            int iR5 = ki1.r(n29VarO, "DELAY_TIME");
            int iR6 = ki1.r(n29VarO, "VIDEO_PATH");
            int iR7 = ki1.r(n29VarO, "VIDEO_PIC");
            int iR8 = ki1.r(n29VarO, "TITLE");
            int iR9 = ki1.r(n29VarO, "CONTENT");
            int iR10 = ki1.r(n29VarO, "JUMP_TYPE");
            int iR11 = ki1.r(n29VarO, "AD_POSITION_TYPE");
            int iR12 = ki1.r(n29VarO, "CHAPTER_ID");
            ArrayList arrayList = new ArrayList();
            while (n29VarO.N()) {
                MapleAdEntity mapleAdEntity = new MapleAdEntity();
                mapleAdEntity.setId(n29VarO.isNull(iR) ? null : n29VarO.t0(iR));
                mapleAdEntity.setVideoUrl(n29VarO.isNull(iR2) ? null : n29VarO.t0(iR2));
                mapleAdEntity.setJumpUrl(n29VarO.isNull(iR3) ? null : n29VarO.t0(iR3));
                int i2 = iR2;
                int i3 = iR3;
                mapleAdEntity.setExpiredAt(n29VarO.getLong(iR4));
                mapleAdEntity.setDelayTime((int) n29VarO.getLong(iR5));
                mapleAdEntity.setVideoPath(n29VarO.isNull(iR6) ? null : n29VarO.t0(iR6));
                mapleAdEntity.setVideoPic(n29VarO.isNull(iR7) ? null : n29VarO.t0(iR7));
                mapleAdEntity.setTitle(n29VarO.isNull(iR8) ? null : n29VarO.t0(iR8));
                mapleAdEntity.setContent(n29VarO.isNull(iR9) ? null : n29VarO.t0(iR9));
                mapleAdEntity.setJumpType((int) n29VarO.getLong(iR10));
                mapleAdEntity.setAdPositionType((int) n29VarO.getLong(iR11));
                mapleAdEntity.setChapterId(n29VarO.isNull(iR12) ? null : n29VarO.t0(iR12));
                arrayList.add(mapleAdEntity);
                iR2 = i2;
                iR3 = i3;
            }
            return arrayList;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getMapleAds$63(int i2, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM MapleAd WHERE AD_POSITION_TYPE = ? ORDER BY EXPIRED_AT DESC");
        try {
            n29VarO.e(1, i2);
            int iR = ki1.r(n29VarO, "ID");
            int iR2 = ki1.r(n29VarO, "VIDEO_URL");
            int iR3 = ki1.r(n29VarO, "JUMP_URL");
            int iR4 = ki1.r(n29VarO, "EXPIRED_AT");
            int iR5 = ki1.r(n29VarO, "DELAY_TIME");
            int iR6 = ki1.r(n29VarO, "VIDEO_PATH");
            int iR7 = ki1.r(n29VarO, "VIDEO_PIC");
            int iR8 = ki1.r(n29VarO, "TITLE");
            int iR9 = ki1.r(n29VarO, "CONTENT");
            int iR10 = ki1.r(n29VarO, "JUMP_TYPE");
            int iR11 = ki1.r(n29VarO, "AD_POSITION_TYPE");
            int iR12 = ki1.r(n29VarO, "CHAPTER_ID");
            ArrayList arrayList = new ArrayList();
            while (n29VarO.N()) {
                MapleAdEntity mapleAdEntity = new MapleAdEntity();
                mapleAdEntity.setId(n29VarO.isNull(iR) ? null : n29VarO.t0(iR));
                mapleAdEntity.setVideoUrl(n29VarO.isNull(iR2) ? null : n29VarO.t0(iR2));
                mapleAdEntity.setJumpUrl(n29VarO.isNull(iR3) ? null : n29VarO.t0(iR3));
                int i3 = iR2;
                int i4 = iR3;
                mapleAdEntity.setExpiredAt(n29VarO.getLong(iR4));
                mapleAdEntity.setDelayTime((int) n29VarO.getLong(iR5));
                mapleAdEntity.setVideoPath(n29VarO.isNull(iR6) ? null : n29VarO.t0(iR6));
                mapleAdEntity.setVideoPic(n29VarO.isNull(iR7) ? null : n29VarO.t0(iR7));
                mapleAdEntity.setTitle(n29VarO.isNull(iR8) ? null : n29VarO.t0(iR8));
                mapleAdEntity.setContent(n29VarO.isNull(iR9) ? null : n29VarO.t0(iR9));
                mapleAdEntity.setJumpType((int) n29VarO.getLong(iR10));
                mapleAdEntity.setAdPositionType((int) n29VarO.getLong(iR11));
                mapleAdEntity.setChapterId(n29VarO.isNull(iR12) ? null : n29VarO.t0(iR12));
                arrayList.add(mapleAdEntity);
                iR2 = i3;
                iR3 = i4;
            }
            return arrayList;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ForyouCacheEntity lambda$getOldestForyou$55(g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM FORYOU_CACHE_ENTITY ORDER BY SHOW_TIME ASC LIMIT 1");
        try {
            int iR = ki1.r(n29VarO, "VIDEO_ID");
            int iR2 = ki1.r(n29VarO, "SHOW_TIME");
            ForyouCacheEntity foryouCacheEntity = null;
            if (n29VarO.N()) {
                ForyouCacheEntity foryouCacheEntity2 = new ForyouCacheEntity();
                if (n29VarO.isNull(iR)) {
                    foryouCacheEntity2.videoId = null;
                } else {
                    foryouCacheEntity2.videoId = n29VarO.t0(iR);
                }
                foryouCacheEntity2.showTime = n29VarO.getLong(iR2);
                foryouCacheEntity = foryouCacheEntity2;
            }
            return foryouCacheEntity;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ SearchHistoryEntity lambda$getOldestSearchHistory$74(g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM SearchHistory ORDER BY SEARCH_TIME_MS ASC LIMIT 1");
        try {
            int iR = ki1.r(n29VarO, "SEARCH_KEY");
            int iR2 = ki1.r(n29VarO, "SEARCH_TIME_MS");
            int iR3 = ki1.r(n29VarO, "USER_ID");
            SearchHistoryEntity searchHistoryEntity = null;
            String strT0 = null;
            if (n29VarO.N()) {
                SearchHistoryEntity searchHistoryEntity2 = new SearchHistoryEntity();
                searchHistoryEntity2.setSearchKey(n29VarO.isNull(iR) ? null : n29VarO.t0(iR));
                searchHistoryEntity2.setSearchTimeMs(n29VarO.isNull(iR2) ? null : Long.valueOf(n29VarO.getLong(iR2)));
                if (!n29VarO.isNull(iR3)) {
                    strT0 = n29VarO.t0(iR3);
                }
                searchHistoryEntity2.setUserId(strT0);
                searchHistoryEntity = searchHistoryEntity2;
            }
            return searchHistoryEntity;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getPendingPerformance$80(int i2, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM PERFORMANCE_PARAMS WHERE LEVEL <= 0 LIMIT ?");
        try {
            n29VarO.e(1, i2);
            int iR = ki1.r(n29VarO, DynamicRoomEventStore.ID_COLUMN);
            int iR2 = ki1.r(n29VarO, DynamicRoomEventStore.PAYLOAD_COLUMN);
            int iR3 = ki1.r(n29VarO, DynamicRoomEventStore.LEVEL_COLUMN);
            ArrayList arrayList = new ArrayList();
            while (n29VarO.N()) {
                PerformanceParams performanceParams = new PerformanceParams();
                if (n29VarO.isNull(iR)) {
                    performanceParams.id = null;
                } else {
                    performanceParams.id = Long.valueOf(n29VarO.getLong(iR));
                }
                if (n29VarO.isNull(iR2)) {
                    performanceParams.reportParams = null;
                } else {
                    performanceParams.reportParams = n29VarO.t0(iR2);
                }
                performanceParams.level = (int) n29VarO.getLong(iR3);
                arrayList.add(performanceParams);
            }
            return arrayList;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getPendingReports$78(int i2, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM REPORT_PARAMS WHERE LEVEL <= 0 LIMIT ?");
        try {
            n29VarO.e(1, i2);
            int iR = ki1.r(n29VarO, DynamicRoomEventStore.ID_COLUMN);
            int iR2 = ki1.r(n29VarO, DynamicRoomEventStore.PAYLOAD_COLUMN);
            int iR3 = ki1.r(n29VarO, DynamicRoomEventStore.LEVEL_COLUMN);
            ArrayList arrayList = new ArrayList();
            while (n29VarO.N()) {
                ReportParams reportParams = new ReportParams();
                if (n29VarO.isNull(iR)) {
                    reportParams.id = null;
                } else {
                    reportParams.id = Long.valueOf(n29VarO.getLong(iR));
                }
                if (n29VarO.isNull(iR2)) {
                    reportParams.reportParams = null;
                } else {
                    reportParams.reportParams = n29VarO.t0(iR2);
                }
                reportParams.level = (int) n29VarO.getLong(iR3);
                arrayList.add(reportParams);
            }
            return arrayList;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getPushConfigs$70(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM PUSH_CONFIG_ENTITY WHERE USER_ID = ?");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            int iR = ki1.r(n29VarO, DynamicRoomEventStore.ID_COLUMN);
            int iR2 = ki1.r(n29VarO, "PUSH_ID");
            int iR3 = ki1.r(n29VarO, "USER_ID");
            int iR4 = ki1.r(n29VarO, "START_TIME");
            int iR5 = ki1.r(n29VarO, "END_TIME");
            int iR6 = ki1.r(n29VarO, "PUSH_TIME_TYPE");
            int iR7 = ki1.r(n29VarO, "MAX_COUNT");
            int iR8 = ki1.r(n29VarO, "CURRENT_COUNT");
            int iR9 = ki1.r(n29VarO, "PUSH_INDEX");
            int iR10 = ki1.r(n29VarO, "LAST_PUSH_TIME");
            int iR11 = ki1.r(n29VarO, "INTERVAL");
            int iR12 = ki1.r(n29VarO, "VERSION");
            int iR13 = ki1.r(n29VarO, "GROUP_ID");
            int iR14 = ki1.r(n29VarO, "MESSAGE_HASH");
            int iR15 = ki1.r(n29VarO, "CONTENT");
            ArrayList arrayList = new ArrayList();
            while (n29VarO.N()) {
                ArrayList arrayList2 = arrayList;
                PushConfigEntity pushConfigEntity = new PushConfigEntity();
                int i2 = iR14;
                if (n29VarO.isNull(iR)) {
                    pushConfigEntity.id = null;
                } else {
                    pushConfigEntity.id = Long.valueOf(n29VarO.getLong(iR));
                }
                if (n29VarO.isNull(iR2)) {
                    pushConfigEntity.pushId = null;
                } else {
                    pushConfigEntity.pushId = n29VarO.t0(iR2);
                }
                if (n29VarO.isNull(iR3)) {
                    pushConfigEntity.userId = null;
                } else {
                    pushConfigEntity.userId = n29VarO.t0(iR3);
                }
                if (n29VarO.isNull(iR4)) {
                    pushConfigEntity.startTime = null;
                } else {
                    pushConfigEntity.startTime = n29VarO.t0(iR4);
                }
                if (n29VarO.isNull(iR5)) {
                    pushConfigEntity.endTime = null;
                } else {
                    pushConfigEntity.endTime = n29VarO.t0(iR5);
                }
                int i3 = iR2;
                int i4 = iR3;
                pushConfigEntity.pushTimeType = (int) n29VarO.getLong(iR6);
                pushConfigEntity.maxCount = (int) n29VarO.getLong(iR7);
                pushConfigEntity.currentCount = (int) n29VarO.getLong(iR8);
                if (n29VarO.isNull(iR9)) {
                    pushConfigEntity.pushIndex = null;
                } else {
                    pushConfigEntity.pushIndex = Long.valueOf(n29VarO.getLong(iR9));
                }
                if (n29VarO.isNull(iR10)) {
                    pushConfigEntity.lastPushTime = null;
                } else {
                    pushConfigEntity.lastPushTime = Long.valueOf(n29VarO.getLong(iR10));
                }
                pushConfigEntity.interval = (int) n29VarO.getLong(iR11);
                pushConfigEntity.version = (int) n29VarO.getLong(iR12);
                if (n29VarO.isNull(iR13)) {
                    pushConfigEntity.groupId = null;
                } else {
                    pushConfigEntity.groupId = n29VarO.t0(iR13);
                }
                if (n29VarO.isNull(i2)) {
                    pushConfigEntity.messageHash = null;
                } else {
                    pushConfigEntity.messageHash = n29VarO.t0(i2);
                }
                int i5 = iR15;
                if (n29VarO.isNull(i5)) {
                    pushConfigEntity.content = null;
                } else {
                    pushConfigEntity.content = n29VarO.getBlob(i5);
                }
                arrayList2.add(pushConfigEntity);
                iR14 = i2;
                iR2 = i3;
                arrayList = arrayList2;
                iR = iR;
                iR15 = i5;
                iR3 = i4;
            }
            ArrayList arrayList3 = arrayList;
            n29VarO.close();
            return arrayList3;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getPushIndexes$71(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM PUSH_INDEX_ENTITY WHERE USER_ID = ?");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            int iR = ki1.r(n29VarO, "PUSH_ID");
            int iR2 = ki1.r(n29VarO, "USER_ID");
            int iR3 = ki1.r(n29VarO, "CREATE_TIME");
            int iR4 = ki1.r(n29VarO, "CACHE_EXPIRE_DAYS");
            int iR5 = ki1.r(n29VarO, "RETRY_TIMES");
            int iR6 = ki1.r(n29VarO, "CUR_RETRY_COUNT");
            int iR7 = ki1.r(n29VarO, "MESSAGE_HASH");
            int iR8 = ki1.r(n29VarO, "CONTENT");
            ArrayList arrayList = new ArrayList();
            while (n29VarO.N()) {
                PushIndexEntity pushIndexEntity = new PushIndexEntity();
                if (n29VarO.isNull(iR)) {
                    pushIndexEntity.pushId = null;
                } else {
                    pushIndexEntity.pushId = n29VarO.t0(iR);
                }
                if (n29VarO.isNull(iR2)) {
                    pushIndexEntity.userId = null;
                } else {
                    pushIndexEntity.userId = n29VarO.t0(iR2);
                }
                pushIndexEntity.createTime = n29VarO.getLong(iR3);
                pushIndexEntity.cacheExpireDays = (int) n29VarO.getLong(iR4);
                pushIndexEntity.retryTimes = (int) n29VarO.getLong(iR5);
                pushIndexEntity.curRetryCount = (int) n29VarO.getLong(iR6);
                if (n29VarO.isNull(iR7)) {
                    pushIndexEntity.messageHash = null;
                } else {
                    pushIndexEntity.messageHash = n29VarO.t0(iR7);
                }
                if (n29VarO.isNull(iR8)) {
                    pushIndexEntity.content = null;
                } else {
                    pushIndexEntity.content = n29VarO.getBlob(iR8);
                }
                arrayList.add(pushIndexEntity);
            }
            n29VarO.close();
            return arrayList;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getRecentForyou$56(int i2, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM FORYOU_CACHE_ENTITY ORDER BY SHOW_TIME DESC LIMIT ?");
        try {
            n29VarO.e(1, i2);
            int iR = ki1.r(n29VarO, "VIDEO_ID");
            int iR2 = ki1.r(n29VarO, "SHOW_TIME");
            ArrayList arrayList = new ArrayList();
            while (n29VarO.N()) {
                ForyouCacheEntity foryouCacheEntity = new ForyouCacheEntity();
                if (n29VarO.isNull(iR)) {
                    foryouCacheEntity.videoId = null;
                } else {
                    foryouCacheEntity.videoId = n29VarO.t0(iR);
                }
                foryouCacheEntity.showTime = n29VarO.getLong(iR2);
                arrayList.add(foryouCacheEntity);
            }
            return arrayList;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getSearchHistory$73(g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM SearchHistory ORDER BY SEARCH_TIME_MS DESC LIMIT 20");
        try {
            int iR = ki1.r(n29VarO, "SEARCH_KEY");
            int iR2 = ki1.r(n29VarO, "SEARCH_TIME_MS");
            int iR3 = ki1.r(n29VarO, "USER_ID");
            ArrayList arrayList = new ArrayList();
            while (n29VarO.N()) {
                SearchHistoryEntity searchHistoryEntity = new SearchHistoryEntity();
                String strT0 = null;
                searchHistoryEntity.setSearchKey(n29VarO.isNull(iR) ? null : n29VarO.t0(iR));
                searchHistoryEntity.setSearchTimeMs(n29VarO.isNull(iR2) ? null : Long.valueOf(n29VarO.getLong(iR2)));
                if (!n29VarO.isNull(iR3)) {
                    strT0 = n29VarO.t0(iR3);
                }
                searchHistoryEntity.setUserId(strT0);
                arrayList.add(searchHistoryEntity);
            }
            return arrayList;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getUnsyncedCollectBooks$51(String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("SELECT * FROM CollectBook WHERE USER_ID = ? AND IS_SYNC_NETWORK = 0");
        try {
            if (str == null) {
                n29VarO.g(1);
            } else {
                n29VarO.a0(1, str);
            }
            int iR = ki1.r(n29VarO, "KEY");
            int iR2 = ki1.r(n29VarO, "T_BOOK_ID");
            int iR3 = ki1.r(n29VarO, "BOOK_ID");
            int iR4 = ki1.r(n29VarO, "USER_ID");
            int iR5 = ki1.r(n29VarO, "BOOK_TITLE");
            int iR6 = ki1.r(n29VarO, "BOOK_PIC");
            int iR7 = ki1.r(n29VarO, "READ_PROGRESS");
            int iR8 = ki1.r(n29VarO, "LAST_READ");
            int iR9 = ki1.r(n29VarO, "IS_SYNC_NETWORK");
            int iR10 = ki1.r(n29VarO, "IS_COLLECT");
            int iR11 = ki1.r(n29VarO, "BOOK_TYPE");
            ArrayList arrayList = new ArrayList();
            while (n29VarO.N()) {
                CollectBookEntity collectBookEntity = new CollectBookEntity();
                collectBookEntity.setKey(n29VarO.isNull(iR) ? null : n29VarO.t0(iR));
                collectBookEntity.setTBookId(n29VarO.isNull(iR2) ? null : n29VarO.t0(iR2));
                collectBookEntity.setBookId(n29VarO.isNull(iR3) ? null : n29VarO.t0(iR3));
                collectBookEntity.setUserId(n29VarO.isNull(iR4) ? null : n29VarO.t0(iR4));
                collectBookEntity.setBookTitle(n29VarO.isNull(iR5) ? null : n29VarO.t0(iR5));
                collectBookEntity.setBookPic(n29VarO.isNull(iR6) ? null : n29VarO.t0(iR6));
                int i2 = iR2;
                collectBookEntity.setReadProgress((int) n29VarO.getLong(iR7));
                collectBookEntity.setLastRead(n29VarO.getLong(iR8));
                collectBookEntity.setIsSyncNetwork(((int) n29VarO.getLong(iR9)) != 0);
                int i3 = iR3;
                collectBookEntity.setIsCollect(((int) n29VarO.getLong(iR10)) != 0);
                collectBookEntity.setBookType((int) n29VarO.getLong(iR11));
                arrayList.add(collectBookEntity);
                iR2 = i2;
                iR3 = i3;
            }
            n29VarO.close();
            return arrayList;
        } catch (Throwable th) {
            n29VarO.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$increasePlayStatisticsWatch$81(long j, String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("UPDATE PLAY_STATISTICS_WATCH_RECORD_ENTITY SET VALID_WATCH_TIME = MAX(VALID_WATCH_TIME, ?) WHERE ID = ?");
        try {
            n29VarO.e(1, j);
            if (str == null) {
                n29VarO.g(2);
            } else {
                n29VarO.a0(2, str);
            }
            n29VarO.N();
            return null;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$insertPerformance$17(PerformanceParams performanceParams, g29 g29Var) {
        this.__insertAdapterOfPerformanceParams.insert(g29Var, performanceParams);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertPlayStatisticsWatch$0(PlayStatisticsWatchRecordEntity playStatisticsWatchRecordEntity, g29 g29Var) {
        return Long.valueOf(this.__insertAdapterOfPlayStatisticsWatchRecordEntity.insertAndReturnId(g29Var, playStatisticsWatchRecordEntity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$insertReport$15(ReportParams reportParams, g29 g29Var) {
        this.__insertAdapterOfReportParams.insert(g29Var, reportParams);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertReportAndReturnId$16(ReportParams reportParams, g29 g29Var) {
        return Long.valueOf(this.__insertAdapterOfReportParams.insertAndReturnId(g29Var, reportParams));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$savePlayStatisticsWatch$38(PlayStatisticsWatchRecordEntity playStatisticsWatchRecordEntity, g29 g29Var) {
        return Boolean.valueOf(super.savePlayStatisticsWatch(playStatisticsWatchRecordEntity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$updateBookWatch$32(BookWatchRecordEntity bookWatchRecordEntity, g29 g29Var) {
        this.__updateAdapterOfBookWatchRecordEntity.handle(g29Var, bookWatchRecordEntity);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$updateCollectSyncState$85(boolean z, String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("UPDATE CollectBook SET IS_SYNC_NETWORK = ? WHERE `KEY` = ?");
        try {
            n29VarO.e(1, z ? 1L : 0L);
            if (str == null) {
                n29VarO.g(2);
            } else {
                n29VarO.a0(2, str);
            }
            n29VarO.N();
            return null;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$updateHistoryCollect$89(boolean z, String str, g29 g29Var) throws Exception {
        n29 n29VarO = g29Var.O("UPDATE HistoryBook SET IS_COLLECT = ? WHERE `KEY` = ?");
        try {
            n29VarO.e(1, z ? 1L : 0L);
            if (str == null) {
                n29VarO.g(2);
            } else {
                n29VarO.a0(2, str);
            }
            n29VarO.N();
            return null;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$updateInteractWatch$33(InteractBookWatchRecordEntity interactBookWatchRecordEntity, g29 g29Var) {
        this.__updateAdapterOfInteractBookWatchRecordEntity.handle(g29Var, interactBookWatchRecordEntity);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$updatePerformance$36(List list, g29 g29Var) {
        this.__updateAdapterOfPerformanceParams.handleMultiple(g29Var, list);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$updatePushConfig$34(PushConfigEntity pushConfigEntity, g29 g29Var) {
        this.__updateAdapterOfPushConfigEntity.handle(g29Var, pushConfigEntity);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$updateReports$35(List list, g29 g29Var) {
        this.__updateAdapterOfReportParams.handleMultiple(g29Var, list);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$upsertBookWatch$2(BookWatchRecordEntity bookWatchRecordEntity, g29 g29Var) {
        return Long.valueOf(this.__insertAdapterOfBookWatchRecordEntity.insertAndReturnId(g29Var, bookWatchRecordEntity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$upsertCacheBook$4(CacheBookEntity cacheBookEntity, g29 g29Var) {
        return Long.valueOf(this.__insertAdapterOfCacheBookEntity.insertAndReturnId(g29Var, cacheBookEntity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$upsertComicBook$5(ComicBookCacheEntity comicBookCacheEntity, g29 g29Var) {
        return Long.valueOf(this.__insertAdapterOfComicBookCacheEntity.insertAndReturnId(g29Var, comicBookCacheEntity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$upsertForyou$6(ForyouCacheEntity foryouCacheEntity, g29 g29Var) {
        return Long.valueOf(this.__insertAdapterOfForyouCacheEntity.insertAndReturnId(g29Var, foryouCacheEntity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$upsertHistory$7(HistoryBookEntity historyBookEntity, g29 g29Var) {
        return Long.valueOf(this.__insertAdapterOfHistoryBookEntity.insertAndReturnId(g29Var, historyBookEntity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$upsertInteractWatch$3(InteractBookWatchRecordEntity interactBookWatchRecordEntity, g29 g29Var) {
        return Long.valueOf(this.__insertAdapterOfInteractBookWatchRecordEntity.insertAndReturnId(g29Var, interactBookWatchRecordEntity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$upsertMapleAd$8(MapleAdEntity mapleAdEntity, g29 g29Var) {
        return Long.valueOf(this.__insertAdapterOfMapleAdEntity.insertAndReturnId(g29Var, mapleAdEntity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$upsertNotice$9(NoticeSubscribeEntity noticeSubscribeEntity, g29 g29Var) {
        return Long.valueOf(this.__insertAdapterOfNoticeSubscribeEntity.insertAndReturnId(g29Var, noticeSubscribeEntity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$upsertNovelBook$10(NovelBookCacheEntity novelBookCacheEntity, g29 g29Var) {
        return Long.valueOf(this.__insertAdapterOfNovelBookCacheEntity.insertAndReturnId(g29Var, novelBookCacheEntity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$upsertPlayStatisticsTaskVersion$1(PlayStatisticsTaskVersionEntity playStatisticsTaskVersionEntity, g29 g29Var) {
        this.__insertAdapterOfPlayStatisticsTaskVersionEntity.insert(g29Var, playStatisticsTaskVersionEntity);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$upsertPushConfig$11(PushConfigEntity pushConfigEntity, g29 g29Var) {
        return Long.valueOf(this.__insertAdapterOfPushConfigEntity.insertAndReturnId(g29Var, pushConfigEntity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$upsertPushIndex$12(PushIndexEntity pushIndexEntity, g29 g29Var) {
        return Long.valueOf(this.__insertAdapterOfPushIndexEntity.insertAndReturnId(g29Var, pushIndexEntity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$upsertSearchHistory$13(SearchHistoryEntity searchHistoryEntity, g29 g29Var) {
        return Long.valueOf(this.__insertAdapterOfSearchHistoryEntity.insertAndReturnId(g29Var, searchHistoryEntity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$upsertVideoChapterAd$14(VideoChapterAdEntity videoChapterAdEntity, g29 g29Var) {
        return Long.valueOf(this.__insertAdapterOfVideoChapterAdEntity.insertAndReturnId(g29Var, videoChapterAdEntity));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public int activatePlayStatisticsTask(String str, int i2) {
        return ((Integer) a.b(this.__db, false, true, new lh1(this, str, i2))).intValue();
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public long countCacheBooks(String str, String str2) {
        return ((Long) a.b(this.__db, true, false, new xo0(str, str2, 1))).longValue();
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public long countComicBook(String str) {
        return ((Long) a.b(this.__db, true, false, new h3b(str, 12))).longValue();
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public long countForyou() {
        return ((Long) a.b(this.__db, true, false, new p2b(1))).longValue();
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public long countNovelBook(String str) {
        return ((Long) a.b(this.__db, true, false, new d0(str, 25))).longValue();
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public int countSearchHistory() {
        return ((Integer) a.b(this.__db, true, false, new p2b(4))).intValue();
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deleteAllPushConfigs() {
        a.b(this.__db, false, true, new p2b(8));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deleteAllPushIndexes() {
        a.b(this.__db, false, true, new p2b(12));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deleteAllSearchHistory() {
        a.b(this.__db, false, true, new p2b(2));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deleteBookWatch(BookWatchRecordEntity bookWatchRecordEntity) {
        bookWatchRecordEntity.getClass();
        a.b(this.__db, false, true, new i3b(this, bookWatchRecordEntity, 2));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deleteCacheBook(CacheBookEntity cacheBookEntity) {
        cacheBookEntity.getClass();
        a.b(this.__db, false, true, new k3b(this, cacheBookEntity, 1));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deleteCollectBook(String str) {
        a.b(this.__db, false, true, new d0(str, 21));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deleteCollectBooks(List<String> list) {
        StringBuilder sbN = js1.n("DELETE FROM CollectBook WHERE `KEY` IN (");
        bh7.d(list.size(), sbN);
        sbN.append(")");
        a.b(this.__db, false, true, new wd(sbN.toString(), list, 2));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deleteComicBook(String str) {
        a.b(this.__db, false, true, new d0(str, 22));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deleteForyou(ForyouCacheEntity foryouCacheEntity) {
        foryouCacheEntity.getClass();
        a.b(this.__db, false, true, new y2b(this, foryouCacheEntity, 1));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deleteHistory(List<? extends HistoryBookEntity> list) {
        list.getClass();
        a.b(this.__db, false, true, new z2b(this, list, 0));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deleteHistoryKeys(List<String> list) {
        StringBuilder sbN = js1.n("DELETE FROM HistoryBook WHERE `KEY` IN (");
        bh7.d(list.size(), sbN);
        sbN.append(")");
        a.b(this.__db, false, true, new wd(sbN.toString(), list, 1));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deleteInteractWatch(InteractBookWatchRecordEntity interactBookWatchRecordEntity) {
        interactBookWatchRecordEntity.getClass();
        a.b(this.__db, false, true, new b3b(this, interactBookWatchRecordEntity, 0));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deleteMapleAd(MapleAdEntity mapleAdEntity) {
        mapleAdEntity.getClass();
        a.b(this.__db, false, true, new j3b(this, mapleAdEntity, 1));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deleteNotice(NoticeSubscribeEntity noticeSubscribeEntity) {
        noticeSubscribeEntity.getClass();
        a.b(this.__db, false, true, new m3b(this, noticeSubscribeEntity, 1));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deleteNoticesByBookIds(String str, List<String> list) {
        StringBuilder sbN = js1.n("DELETE FROM NoticeSubscribe WHERE USER_ID = ? AND BOOK_ID IN (");
        bh7.d(list.size(), sbN);
        sbN.append(")");
        a.b(this.__db, false, true, new f3b(0, sbN.toString(), list, str));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deleteNoticesForUser(String str) {
        a.b(this.__db, false, true, new d0(str, 24));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deleteNovelBook(String str) {
        a.b(this.__db, false, true, new d0(str, 20));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deleteOldPlayStatisticsWatch(String str, int i2) {
        a.b(this.__db, false, true, new ds(str, i2, 3));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deletePerformance(List<? extends PerformanceParams> list) {
        list.getClass();
        a.b(this.__db, false, true, new z2b(this, list, 6));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deletePushConfigs(List<? extends PushConfigEntity> list) {
        list.getClass();
        a.b(this.__db, false, true, new z2b(this, list, 2));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deletePushIndex(PushIndexEntity pushIndexEntity) {
        pushIndexEntity.getClass();
        a.b(this.__db, false, true, new e3b(this, pushIndexEntity, 0));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deletePushIndexes(List<? extends PushIndexEntity> list) {
        list.getClass();
        a.b(this.__db, false, true, new z2b(this, list, 7));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deleteReport(ReportParams reportParams) {
        reportParams.getClass();
        a.b(this.__db, false, true, new l3b(this, reportParams, 0));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deleteReports(List<? extends ReportParams> list) {
        list.getClass();
        a.b(this.__db, false, true, new z2b(this, list, 1));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deleteSearchHistory(List<? extends SearchHistoryEntity> list) {
        list.getClass();
        a.b(this.__db, false, true, new z2b(this, list, 3));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public BookWatchRecordEntity findBookWatch(String str, String str2, String str3) {
        return (BookWatchRecordEntity) a.b(this.__db, true, false, new g3b(str, str2, str3, 1));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public List<CacheBookEntity> findCacheBooks(String str, String str2, String str3) {
        return (List) a.b(this.__db, true, false, new g3b(str, str2, str3, 0));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public ComicBookCacheEntity findComicBook(String str) {
        return (ComicBookCacheEntity) a.b(this.__db, true, false, new d0(str, 18));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public List<HistoryBookEntity> findHistoryByBookId(String str) {
        return (List) a.b(this.__db, true, false, new d0(str, 28));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public InteractBookWatchRecordEntity findInteractWatch(String str, String str2, String str3, String str4) {
        return (InteractBookWatchRecordEntity) a.b(this.__db, true, false, new sk(str, str2, str3, str4, 3));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public InteractBookWatchRecordEntity findInteractWatchById(long j) {
        return (InteractBookWatchRecordEntity) a.b(this.__db, true, false, new le(j, 3));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public CacheBookEntity findLatestCacheBook(String str, String str2) {
        return (CacheBookEntity) a.b(this.__db, true, false, new xo0(str, str2, 4));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public NoticeSubscribeEntity findNotice(String str, String str2) {
        return (NoticeSubscribeEntity) a.b(this.__db, true, false, new xo0(str, str2, 2));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public List<NoticeSubscribeEntity> findNoticesByBookIds(String str, List<String> list) {
        StringBuilder sbN = js1.n("SELECT * FROM NoticeSubscribe WHERE USER_ID = ? AND BOOK_ID IN (");
        bh7.d(list.size(), sbN);
        sbN.append(")");
        return (List) a.b(this.__db, true, false, new f3b(1, sbN.toString(), list, str));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public List<NoticeSubscribeEntity> findNoticesForUser(String str) {
        return (List) a.b(this.__db, true, false, new h3b(str, 1));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public NovelBookCacheEntity findNovelBook(String str) {
        return (NovelBookCacheEntity) a.b(this.__db, true, false, new d0(str, 26));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public Integer findPlayStatisticsTaskVersion(String str) {
        return (Integer) a.b(this.__db, true, false, new h3b(str, 11));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public PlayStatisticsWatchRecordEntity findPlayStatisticsWatch(String str) {
        return (PlayStatisticsWatchRecordEntity) a.b(this.__db, true, false, new h3b(str, 5));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public PushIndexEntity findPushIndex(String str) {
        return (PushIndexEntity) a.b(this.__db, true, false, new h3b(str, 9));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public VideoChapterAdEntity findVideoChapterAd(String str) {
        return (VideoChapterAdEntity) a.b(this.__db, true, false, new d0(str, 29));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public List<BookWatchRecordEntity> getAllBookWatch() {
        return (List) a.b(this.__db, true, false, new p2b(6));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public List<InteractBookWatchRecordEntity> getAllInteractWatch() {
        return (List) a.b(this.__db, true, false, new p2b(5));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public List<CollectBookEntity> getCollectBooks(String str) {
        return (List) a.b(this.__db, true, false, new d0(str, 23));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public List<HistoryBookEntity> getCommonHistory(String str) {
        return (List) a.b(this.__db, true, false, new d0(str, 27));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public List<HistoryBookEntity> getHallHistory(String str) {
        return (List) a.b(this.__db, true, false, new h3b(str, 8));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public List<PerformanceParams> getHighLevelPerformance() {
        return (List) a.b(this.__db, true, false, new p2b(10));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public List<ReportParams> getHighLevelReports() {
        return (List) a.b(this.__db, true, false, new p2b(9));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public List<HistoryBookEntity> getHistory(String str) {
        return (List) a.b(this.__db, true, false, new h3b(str, 4));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public HistoryBookEntity getLatestCommonHistory(String str) {
        return (HistoryBookEntity) a.b(this.__db, true, false, new h3b(str, 0));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public MapleAdEntity getMapleAd(String str) {
        return (MapleAdEntity) a.b(this.__db, true, false, new h3b(str, 10));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public List<MapleAdEntity> getMapleAds() {
        return (List) a.b(this.__db, true, false, new p2b(3));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public ForyouCacheEntity getOldestForyou() {
        return (ForyouCacheEntity) a.b(this.__db, true, false, new p2b(13));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public SearchHistoryEntity getOldestSearchHistory() {
        return (SearchHistoryEntity) a.b(this.__db, true, false, new p2b(11));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public List<PerformanceParams> getPendingPerformance(int i2) {
        return (List) a.b(this.__db, true, false, new vd(i2, 5));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public List<ReportParams> getPendingReports(int i2) {
        return (List) a.b(this.__db, true, false, new vd(i2, 4));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public List<PushConfigEntity> getPushConfigs(String str) {
        return (List) a.b(this.__db, true, false, new h3b(str, 3));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public List<PushIndexEntity> getPushIndexes(String str) {
        return (List) a.b(this.__db, true, false, new h3b(str, 7));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public List<ForyouCacheEntity> getRecentForyou(int i2) {
        return (List) a.b(this.__db, true, false, new vd(i2, 7));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public List<SearchHistoryEntity> getSearchHistory() {
        return (List) a.b(this.__db, true, false, new p2b(7));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public List<CollectBookEntity> getUnsyncedCollectBooks(String str) {
        return (List) a.b(this.__db, true, false, new d0(str, 19));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void increasePlayStatisticsWatch(String str, long j) {
        a.b(this.__db, false, true, new ep2(1, j, str));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void insertPerformance(PerformanceParams performanceParams) {
        performanceParams.getClass();
        a.b(this.__db, false, true, new t97(25, this, performanceParams));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public long insertPlayStatisticsWatch(PlayStatisticsWatchRecordEntity playStatisticsWatchRecordEntity) {
        playStatisticsWatchRecordEntity.getClass();
        return ((Long) a.b(this.__db, false, true, new d3b(this, playStatisticsWatchRecordEntity, 1))).longValue();
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void insertReport(ReportParams reportParams) {
        reportParams.getClass();
        a.b(this.__db, false, true, new l3b(this, reportParams, 2));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public long insertReportAndReturnId(ReportParams reportParams) {
        reportParams.getClass();
        return ((Long) a.b(this.__db, false, true, new l3b(this, reportParams, 1))).longValue();
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public boolean savePlayStatisticsWatch(PlayStatisticsWatchRecordEntity playStatisticsWatchRecordEntity) {
        return ((Boolean) a.b(this.__db, false, true, new d3b(this, playStatisticsWatchRecordEntity, 0))).booleanValue();
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void updateBookWatch(BookWatchRecordEntity bookWatchRecordEntity) {
        bookWatchRecordEntity.getClass();
        a.b(this.__db, false, true, new i3b(this, bookWatchRecordEntity, 1));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void updateCollectSyncState(String str, boolean z) {
        a.b(this.__db, false, true, new a3b(1, str, z));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void updateHistoryCollect(String str, boolean z) {
        a.b(this.__db, false, true, new a3b(0, str, z));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void updateInteractWatch(InteractBookWatchRecordEntity interactBookWatchRecordEntity) {
        interactBookWatchRecordEntity.getClass();
        a.b(this.__db, false, true, new b3b(this, interactBookWatchRecordEntity, 1));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void updatePerformance(List<? extends PerformanceParams> list) {
        list.getClass();
        a.b(this.__db, false, true, new z2b(this, list, 5));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void updatePushConfig(PushConfigEntity pushConfigEntity) {
        pushConfigEntity.getClass();
        a.b(this.__db, false, true, new c3b(this, pushConfigEntity, 1));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void updateReports(List<? extends ReportParams> list) {
        list.getClass();
        a.b(this.__db, false, true, new z2b(this, list, 4));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public long upsertBookWatch(BookWatchRecordEntity bookWatchRecordEntity) {
        bookWatchRecordEntity.getClass();
        return ((Long) a.b(this.__db, false, true, new i3b(this, bookWatchRecordEntity, 0))).longValue();
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public long upsertCacheBook(CacheBookEntity cacheBookEntity) {
        cacheBookEntity.getClass();
        return ((Long) a.b(this.__db, false, true, new k3b(this, cacheBookEntity, 0))).longValue();
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public long upsertComicBook(ComicBookCacheEntity comicBookCacheEntity) {
        comicBookCacheEntity.getClass();
        return ((Long) a.b(this.__db, false, true, new t97(23, this, comicBookCacheEntity))).longValue();
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public long upsertForyou(ForyouCacheEntity foryouCacheEntity) {
        foryouCacheEntity.getClass();
        return ((Long) a.b(this.__db, false, true, new y2b(this, foryouCacheEntity, 0))).longValue();
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public long upsertHistory(HistoryBookEntity historyBookEntity) {
        historyBookEntity.getClass();
        return ((Long) a.b(this.__db, false, true, new t97(29, this, historyBookEntity))).longValue();
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public long upsertInteractWatch(InteractBookWatchRecordEntity interactBookWatchRecordEntity) {
        interactBookWatchRecordEntity.getClass();
        return ((Long) a.b(this.__db, false, true, new b3b(this, interactBookWatchRecordEntity, 2))).longValue();
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public long upsertMapleAd(MapleAdEntity mapleAdEntity) {
        mapleAdEntity.getClass();
        return ((Long) a.b(this.__db, false, true, new j3b(this, mapleAdEntity, 0))).longValue();
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public long upsertNotice(NoticeSubscribeEntity noticeSubscribeEntity) {
        noticeSubscribeEntity.getClass();
        return ((Long) a.b(this.__db, false, true, new m3b(this, noticeSubscribeEntity, 0))).longValue();
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public long upsertNovelBook(NovelBookCacheEntity novelBookCacheEntity) {
        novelBookCacheEntity.getClass();
        return ((Long) a.b(this.__db, false, true, new t97(26, this, novelBookCacheEntity))).longValue();
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void upsertPlayStatisticsTaskVersion(PlayStatisticsTaskVersionEntity playStatisticsTaskVersionEntity) {
        playStatisticsTaskVersionEntity.getClass();
        a.b(this.__db, false, true, new t97(24, this, playStatisticsTaskVersionEntity));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public long upsertPushConfig(PushConfigEntity pushConfigEntity) {
        pushConfigEntity.getClass();
        return ((Long) a.b(this.__db, false, true, new c3b(this, pushConfigEntity, 0))).longValue();
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public long upsertPushIndex(PushIndexEntity pushIndexEntity) {
        pushIndexEntity.getClass();
        return ((Long) a.b(this.__db, false, true, new e3b(this, pushIndexEntity, 1))).longValue();
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public long upsertSearchHistory(SearchHistoryEntity searchHistoryEntity) {
        searchHistoryEntity.getClass();
        return ((Long) a.b(this.__db, false, true, new t97(28, this, searchHistoryEntity))).longValue();
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public long upsertVideoChapterAd(VideoChapterAdEntity videoChapterAdEntity) {
        videoChapterAdEntity.getClass();
        return ((Long) a.b(this.__db, false, true, new t97(27, this, videoChapterAdEntity))).longValue();
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deleteHistory(String str) {
        a.b(this.__db, false, true, new h3b(str, 6));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deletePerformance(long j) {
        a.b(this.__db, false, true, new le(j, 4));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public void deleteSearchHistory(String str) {
        a.b(this.__db, false, true, new h3b(str, 2));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public List<CacheBookEntity> findCacheBooks(String str, String str2) {
        return (List) a.b(this.__db, true, false, new xo0(str, str2, 3));
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDao
    public List<MapleAdEntity> getMapleAds(int i2) {
        return (List) a.b(this.__db, true, false, new vd(i2, 6));
    }
}
