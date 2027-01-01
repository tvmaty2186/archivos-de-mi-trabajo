package com.newleaf.app.android.victor.database.room;

import androidx.annotation.NonNull;
import androidx.room.b;
import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import defpackage.a09;
import defpackage.dv9;
import defpackage.g29;
import defpackage.in7;
import defpackage.l8c;
import defpackage.nk6;
import defpackage.qub;
import defpackage.w6a;
import defpackage.z6a;
import defpackage.zz8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class VictorRoomDatabase_Impl extends VictorRoomDatabase {
    private volatile VictorRoomDao _victorRoomDao;

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        performClear(false, "BOOK_WATCH_RECORD_ENTITY", "CACHE_BOOK_ENTITY", "CollectBook", "COMIC_BOOK_CACHE_ENTITY", "FORYOU_CACHE_ENTITY", "HistoryBook", "INTERACT_BOOK_WATCH_RECORD_ENTITY", "MapleAd", "NoticeSubscribe", "NOVEL_BOOK_CACHE_ENTITY", "PUSH_CONFIG_ENTITY", "PUSH_INDEX_ENTITY", "SearchHistory", "VideoChapterAd", "PERFORMANCE_PARAMS", DynamicRoomEventStore.PAYLOAD_COLUMN, "PLAY_STATISTICS_WATCH_RECORD_ENTITY", "PLAY_STATISTICS_TASK_VERSION_ENTITY");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public b createInvalidationTracker() {
        return new b(this, new HashMap(0), new HashMap(0), "BOOK_WATCH_RECORD_ENTITY", "CACHE_BOOK_ENTITY", "CollectBook", "COMIC_BOOK_CACHE_ENTITY", "FORYOU_CACHE_ENTITY", "HistoryBook", "INTERACT_BOOK_WATCH_RECORD_ENTITY", "MapleAd", "NoticeSubscribe", "NOVEL_BOOK_CACHE_ENTITY", "PUSH_CONFIG_ENTITY", "PUSH_INDEX_ENTITY", "SearchHistory", "VideoChapterAd", "PERFORMANCE_PARAMS", DynamicRoomEventStore.PAYLOAD_COLUMN, "PLAY_STATISTICS_WATCH_RECORD_ENTITY", "PLAY_STATISTICS_TASK_VERSION_ENTITY");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public a09 createOpenDelegate() {
        return new a09(21, "650e99fc87b32f7e1d50b05f2c8abcca", "668457745af031cc44305e5b9ee8034d") { // from class: com.newleaf.app.android.victor.database.room.VictorRoomDatabase_Impl.1
            @Override // defpackage.a09
            public void createAllTables(@NonNull g29 g29Var) {
                l8c.h("CREATE TABLE IF NOT EXISTS `BOOK_WATCH_RECORD_ENTITY` (`ID` TEXT NOT NULL, `USER_ID` TEXT, `BOOK_ID` TEXT, `CHAPTER_ID` TEXT, `VALID_WATCH_TIME` INTEGER NOT NULL, PRIMARY KEY(`ID`))", g29Var);
                l8c.h("CREATE TABLE IF NOT EXISTS `CACHE_BOOK_ENTITY` (`UNIQUE_ID` TEXT NOT NULL, `USER_ID` TEXT, `PLAYLET_ID` TEXT, `CHAPTER_ID` TEXT, `IS_LOCK` INTEGER NOT NULL, `LOCK_COIN` INTEGER NOT NULL, `PLAYED_TIME` INTEGER NOT NULL, `IS_COMPLETED` INTEGER NOT NULL, `SUBTITLE_LANG` TEXT, `UPDATE_TIME` INTEGER NOT NULL, PRIMARY KEY(`UNIQUE_ID`))", g29Var);
                l8c.h("CREATE TABLE IF NOT EXISTS `CollectBook` (`KEY` TEXT NOT NULL, `T_BOOK_ID` TEXT, `BOOK_ID` TEXT, `USER_ID` TEXT, `BOOK_TITLE` TEXT, `BOOK_PIC` TEXT, `READ_PROGRESS` INTEGER NOT NULL, `LAST_READ` INTEGER NOT NULL, `IS_SYNC_NETWORK` INTEGER NOT NULL, `IS_COLLECT` INTEGER NOT NULL, `BOOK_TYPE` INTEGER NOT NULL, PRIMARY KEY(`KEY`))", g29Var);
                l8c.h("CREATE TABLE IF NOT EXISTS `COMIC_BOOK_CACHE_ENTITY` (`UNIQUE_ID` TEXT NOT NULL, `USER_ID` TEXT NOT NULL, `BOOK_ID` TEXT NOT NULL, `BOOK_NAME` TEXT NOT NULL, `BOOK_PIC` TEXT NOT NULL, `CUR_CHAPTER_ID` TEXT NOT NULL, `CUR_VOLUME_ID` TEXT NOT NULL, `CUR_CHAPTER_INDEX` INTEGER NOT NULL, `CUR_CHAPTER_INDEX_OFFSET` INTEGER NOT NULL, `CUR_CHAPTER_CONTENT` BLOB, PRIMARY KEY(`UNIQUE_ID`))", g29Var);
                l8c.h("CREATE TABLE IF NOT EXISTS `FORYOU_CACHE_ENTITY` (`VIDEO_ID` TEXT NOT NULL, `SHOW_TIME` INTEGER NOT NULL, PRIMARY KEY(`VIDEO_ID`))", g29Var);
                l8c.h("CREATE TABLE IF NOT EXISTS `HistoryBook` (`KEY` TEXT NOT NULL, `T_BOOK_ID` TEXT, `BOOK_ID` TEXT, `USER_ID` TEXT, `BOOK_TITLE` TEXT, `BOOK_PIC` TEXT, `CHAPTER_INDEX` TEXT, `READ_RECORD` TEXT, `CHAPTER_COUNT` INTEGER NOT NULL, `READ_PROGRESS` INTEGER NOT NULL, `LAST_READ` INTEGER NOT NULL, `IS_COLLECT` INTEGER NOT NULL, `BOOK_TYPE` INTEGER NOT NULL, PRIMARY KEY(`KEY`))", g29Var);
                l8c.h("CREATE TABLE IF NOT EXISTS `INTERACT_BOOK_WATCH_RECORD_ENTITY` (`ID` TEXT NOT NULL, `USER_ID` TEXT, `BOOK_ID` TEXT, `CHAPTER_ID` TEXT, `CLIP_ID` TEXT, `VALID_WATCH_TIME` INTEGER NOT NULL, PRIMARY KEY(`ID`))", g29Var);
                l8c.h("CREATE TABLE IF NOT EXISTS `MapleAd` (`ID` TEXT NOT NULL, `VIDEO_URL` TEXT, `JUMP_URL` TEXT, `EXPIRED_AT` INTEGER NOT NULL, `DELAY_TIME` INTEGER NOT NULL, `VIDEO_PATH` TEXT, `VIDEO_PIC` TEXT, `TITLE` TEXT, `CONTENT` TEXT, `JUMP_TYPE` INTEGER NOT NULL, `AD_POSITION_TYPE` INTEGER NOT NULL, `CHAPTER_ID` TEXT, PRIMARY KEY(`ID`))", g29Var);
                l8c.h("CREATE TABLE IF NOT EXISTS `NoticeSubscribe` (`KEY` TEXT NOT NULL, `BOOK_NAME` TEXT, `BOOK_ID` TEXT, `USER_ID` TEXT, `BOOK_TITLE` TEXT, `CALENDAR_EVENT_ID` INTEGER, `NOTICE_TYPE` TEXT, `ONLINE_TIMESTAMP` INTEGER, `COUPON_STATUS` INTEGER NOT NULL, PRIMARY KEY(`KEY`))", g29Var);
                l8c.h("CREATE TABLE IF NOT EXISTS `NOVEL_BOOK_CACHE_ENTITY` (`UNIQUE_ID` TEXT NOT NULL, `USER_ID` TEXT, `BOOK_ID` TEXT, `BOOK_NAME` TEXT, `CHAPTER_ID` TEXT, `CHAPTER_NAME` TEXT, `CUR_CHAPTER_INDEX` INTEGER NOT NULL, `CUR_CHAPTER_INDEX_OFFSET` INTEGER NOT NULL, `CUR_CHAPTER_CONTENT` BLOB, `READ_TIME` INTEGER NOT NULL, `UPDATE_TIME` INTEGER NOT NULL, PRIMARY KEY(`UNIQUE_ID`))", g29Var);
                l8c.h("CREATE TABLE IF NOT EXISTS `PUSH_CONFIG_ENTITY` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `PUSH_ID` TEXT, `USER_ID` TEXT, `START_TIME` TEXT, `END_TIME` TEXT, `PUSH_TIME_TYPE` INTEGER NOT NULL, `MAX_COUNT` INTEGER NOT NULL, `CURRENT_COUNT` INTEGER NOT NULL, `PUSH_INDEX` INTEGER, `LAST_PUSH_TIME` INTEGER, `INTERVAL` INTEGER NOT NULL, `VERSION` INTEGER NOT NULL, `GROUP_ID` TEXT, `MESSAGE_HASH` TEXT, `CONTENT` BLOB)", g29Var);
                l8c.h("CREATE TABLE IF NOT EXISTS `PUSH_INDEX_ENTITY` (`PUSH_ID` TEXT NOT NULL, `USER_ID` TEXT, `CREATE_TIME` INTEGER NOT NULL, `CACHE_EXPIRE_DAYS` INTEGER NOT NULL, `RETRY_TIMES` INTEGER NOT NULL, `CUR_RETRY_COUNT` INTEGER NOT NULL, `MESSAGE_HASH` TEXT, `CONTENT` BLOB, PRIMARY KEY(`PUSH_ID`))", g29Var);
                l8c.h("CREATE TABLE IF NOT EXISTS `SearchHistory` (`SEARCH_KEY` TEXT NOT NULL, `SEARCH_TIME_MS` INTEGER, `USER_ID` TEXT, PRIMARY KEY(`SEARCH_KEY`))", g29Var);
                l8c.h("CREATE TABLE IF NOT EXISTS `VideoChapterAd` (`KEY` TEXT NOT NULL, `CHAPTER_ID` TEXT, `SHOW_TIME` INTEGER NOT NULL, PRIMARY KEY(`KEY`))", g29Var);
                l8c.h("CREATE TABLE IF NOT EXISTS `PERFORMANCE_PARAMS` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `REPORT_PARAMS` TEXT, `LEVEL` INTEGER NOT NULL)", g29Var);
                l8c.h("CREATE TABLE IF NOT EXISTS `REPORT_PARAMS` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `REPORT_PARAMS` TEXT, `LEVEL` INTEGER NOT NULL)", g29Var);
                l8c.h("CREATE TABLE IF NOT EXISTS `PLAY_STATISTICS_WATCH_RECORD_ENTITY` (`ID` TEXT NOT NULL, `USER_ID` TEXT NOT NULL, `TASK_ID` TEXT NOT NULL, `TASK_INDEX` INTEGER NOT NULL, `BOOK_ID` TEXT NOT NULL, `CHAPTER_ID` TEXT NOT NULL, `VALID_WATCH_TIME` INTEGER NOT NULL, PRIMARY KEY(`ID`))", g29Var);
                l8c.h("CREATE TABLE IF NOT EXISTS `PLAY_STATISTICS_TASK_VERSION_ENTITY` (`TASK_ID` TEXT NOT NULL, `TASK_INDEX` INTEGER NOT NULL, PRIMARY KEY(`TASK_ID`))", g29Var);
                l8c.h("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)", g29Var);
                l8c.h("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '650e99fc87b32f7e1d50b05f2c8abcca')", g29Var);
            }

            @Override // defpackage.a09
            public void dropAllTables(@NonNull g29 g29Var) {
                l8c.h("DROP TABLE IF EXISTS `BOOK_WATCH_RECORD_ENTITY`", g29Var);
                l8c.h("DROP TABLE IF EXISTS `CACHE_BOOK_ENTITY`", g29Var);
                l8c.h("DROP TABLE IF EXISTS `CollectBook`", g29Var);
                l8c.h("DROP TABLE IF EXISTS `COMIC_BOOK_CACHE_ENTITY`", g29Var);
                l8c.h("DROP TABLE IF EXISTS `FORYOU_CACHE_ENTITY`", g29Var);
                l8c.h("DROP TABLE IF EXISTS `HistoryBook`", g29Var);
                l8c.h("DROP TABLE IF EXISTS `INTERACT_BOOK_WATCH_RECORD_ENTITY`", g29Var);
                l8c.h("DROP TABLE IF EXISTS `MapleAd`", g29Var);
                l8c.h("DROP TABLE IF EXISTS `NoticeSubscribe`", g29Var);
                l8c.h("DROP TABLE IF EXISTS `NOVEL_BOOK_CACHE_ENTITY`", g29Var);
                l8c.h("DROP TABLE IF EXISTS `PUSH_CONFIG_ENTITY`", g29Var);
                l8c.h("DROP TABLE IF EXISTS `PUSH_INDEX_ENTITY`", g29Var);
                l8c.h("DROP TABLE IF EXISTS `SearchHistory`", g29Var);
                l8c.h("DROP TABLE IF EXISTS `VideoChapterAd`", g29Var);
                l8c.h("DROP TABLE IF EXISTS `PERFORMANCE_PARAMS`", g29Var);
                l8c.h("DROP TABLE IF EXISTS `REPORT_PARAMS`", g29Var);
                l8c.h("DROP TABLE IF EXISTS `PLAY_STATISTICS_WATCH_RECORD_ENTITY`", g29Var);
                l8c.h("DROP TABLE IF EXISTS `PLAY_STATISTICS_TASK_VERSION_ENTITY`", g29Var);
            }

            @Override // defpackage.a09
            public void onOpen(@NonNull g29 g29Var) {
                VictorRoomDatabase_Impl.this.internalInitInvalidationTracker(g29Var);
            }

            @Override // defpackage.a09
            public void onPreMigrate(@NonNull g29 g29Var) {
                in7.g0(g29Var);
            }

            @Override // defpackage.a09
            @NonNull
            public zz8 onValidateSchema(@NonNull g29 g29Var) {
                HashMap map = new HashMap(5);
                map.put("ID", new w6a(1, "ID", "TEXT", null, true, 1));
                map.put("USER_ID", new w6a(0, "USER_ID", "TEXT", null, false, 1));
                map.put("BOOK_ID", new w6a(0, "BOOK_ID", "TEXT", null, false, 1));
                map.put("CHAPTER_ID", new w6a(0, "CHAPTER_ID", "TEXT", null, false, 1));
                z6a z6aVar = new z6a("BOOK_WATCH_RECORD_ENTITY", map, qub.m(map, "VALID_WATCH_TIME", new w6a(0, "VALID_WATCH_TIME", "INTEGER", null, true, 1), 0), new HashSet(0));
                z6a z6aVarB = z6a.b("BOOK_WATCH_RECORD_ENTITY", g29Var);
                if (!z6aVar.equals(z6aVarB)) {
                    return new zz8(false, dv9.j("BOOK_WATCH_RECORD_ENTITY(com.newleaf.app.android.victor.database.BookWatchRecordEntity).\n Expected:\n", z6aVar, "\n Found:\n", z6aVarB));
                }
                HashMap map2 = new HashMap(10);
                map2.put("UNIQUE_ID", new w6a(1, "UNIQUE_ID", "TEXT", null, true, 1));
                map2.put("USER_ID", new w6a(0, "USER_ID", "TEXT", null, false, 1));
                map2.put("PLAYLET_ID", new w6a(0, "PLAYLET_ID", "TEXT", null, false, 1));
                map2.put("CHAPTER_ID", new w6a(0, "CHAPTER_ID", "TEXT", null, false, 1));
                map2.put("IS_LOCK", new w6a(0, "IS_LOCK", "INTEGER", null, true, 1));
                map2.put("LOCK_COIN", new w6a(0, "LOCK_COIN", "INTEGER", null, true, 1));
                map2.put("PLAYED_TIME", new w6a(0, "PLAYED_TIME", "INTEGER", null, true, 1));
                map2.put("IS_COMPLETED", new w6a(0, "IS_COMPLETED", "INTEGER", null, true, 1));
                map2.put("SUBTITLE_LANG", new w6a(0, "SUBTITLE_LANG", "TEXT", null, false, 1));
                z6a z6aVar2 = new z6a("CACHE_BOOK_ENTITY", map2, qub.m(map2, "UPDATE_TIME", new w6a(0, "UPDATE_TIME", "INTEGER", null, true, 1), 0), new HashSet(0));
                z6a z6aVarB2 = z6a.b("CACHE_BOOK_ENTITY", g29Var);
                if (!z6aVar2.equals(z6aVarB2)) {
                    return new zz8(false, dv9.j("CACHE_BOOK_ENTITY(com.newleaf.app.android.victor.database.CacheBookEntity).\n Expected:\n", z6aVar2, "\n Found:\n", z6aVarB2));
                }
                HashMap map3 = new HashMap(11);
                map3.put("KEY", new w6a(1, "KEY", "TEXT", null, true, 1));
                map3.put("T_BOOK_ID", new w6a(0, "T_BOOK_ID", "TEXT", null, false, 1));
                map3.put("BOOK_ID", new w6a(0, "BOOK_ID", "TEXT", null, false, 1));
                map3.put("USER_ID", new w6a(0, "USER_ID", "TEXT", null, false, 1));
                map3.put("BOOK_TITLE", new w6a(0, "BOOK_TITLE", "TEXT", null, false, 1));
                map3.put("BOOK_PIC", new w6a(0, "BOOK_PIC", "TEXT", null, false, 1));
                map3.put("READ_PROGRESS", new w6a(0, "READ_PROGRESS", "INTEGER", null, true, 1));
                map3.put("LAST_READ", new w6a(0, "LAST_READ", "INTEGER", null, true, 1));
                map3.put("IS_SYNC_NETWORK", new w6a(0, "IS_SYNC_NETWORK", "INTEGER", null, true, 1));
                map3.put("IS_COLLECT", new w6a(0, "IS_COLLECT", "INTEGER", null, true, 1));
                z6a z6aVar3 = new z6a("CollectBook", map3, qub.m(map3, "BOOK_TYPE", new w6a(0, "BOOK_TYPE", "INTEGER", null, true, 1), 0), new HashSet(0));
                z6a z6aVarB3 = z6a.b("CollectBook", g29Var);
                if (!z6aVar3.equals(z6aVarB3)) {
                    return new zz8(false, dv9.j("CollectBook(com.newleaf.app.android.victor.database.CollectBookEntity).\n Expected:\n", z6aVar3, "\n Found:\n", z6aVarB3));
                }
                HashMap map4 = new HashMap(10);
                map4.put("UNIQUE_ID", new w6a(1, "UNIQUE_ID", "TEXT", null, true, 1));
                map4.put("USER_ID", new w6a(0, "USER_ID", "TEXT", null, true, 1));
                map4.put("BOOK_ID", new w6a(0, "BOOK_ID", "TEXT", null, true, 1));
                map4.put("BOOK_NAME", new w6a(0, "BOOK_NAME", "TEXT", null, true, 1));
                map4.put("BOOK_PIC", new w6a(0, "BOOK_PIC", "TEXT", null, true, 1));
                map4.put("CUR_CHAPTER_ID", new w6a(0, "CUR_CHAPTER_ID", "TEXT", null, true, 1));
                map4.put("CUR_VOLUME_ID", new w6a(0, "CUR_VOLUME_ID", "TEXT", null, true, 1));
                map4.put("CUR_CHAPTER_INDEX", new w6a(0, "CUR_CHAPTER_INDEX", "INTEGER", null, true, 1));
                map4.put("CUR_CHAPTER_INDEX_OFFSET", new w6a(0, "CUR_CHAPTER_INDEX_OFFSET", "INTEGER", null, true, 1));
                z6a z6aVar4 = new z6a("COMIC_BOOK_CACHE_ENTITY", map4, qub.m(map4, "CUR_CHAPTER_CONTENT", new w6a(0, "CUR_CHAPTER_CONTENT", "BLOB", null, false, 1), 0), new HashSet(0));
                z6a z6aVarB4 = z6a.b("COMIC_BOOK_CACHE_ENTITY", g29Var);
                if (!z6aVar4.equals(z6aVarB4)) {
                    return new zz8(false, dv9.j("COMIC_BOOK_CACHE_ENTITY(com.newleaf.app.android.victor.database.ComicBookCacheEntity).\n Expected:\n", z6aVar4, "\n Found:\n", z6aVarB4));
                }
                HashMap map5 = new HashMap(2);
                map5.put("VIDEO_ID", new w6a(1, "VIDEO_ID", "TEXT", null, true, 1));
                z6a z6aVar5 = new z6a("FORYOU_CACHE_ENTITY", map5, qub.m(map5, "SHOW_TIME", new w6a(0, "SHOW_TIME", "INTEGER", null, true, 1), 0), new HashSet(0));
                z6a z6aVarB5 = z6a.b("FORYOU_CACHE_ENTITY", g29Var);
                if (!z6aVar5.equals(z6aVarB5)) {
                    return new zz8(false, dv9.j("FORYOU_CACHE_ENTITY(com.newleaf.app.android.victor.database.ForyouCacheEntity).\n Expected:\n", z6aVar5, "\n Found:\n", z6aVarB5));
                }
                HashMap map6 = new HashMap(13);
                map6.put("KEY", new w6a(1, "KEY", "TEXT", null, true, 1));
                map6.put("T_BOOK_ID", new w6a(0, "T_BOOK_ID", "TEXT", null, false, 1));
                map6.put("BOOK_ID", new w6a(0, "BOOK_ID", "TEXT", null, false, 1));
                map6.put("USER_ID", new w6a(0, "USER_ID", "TEXT", null, false, 1));
                map6.put("BOOK_TITLE", new w6a(0, "BOOK_TITLE", "TEXT", null, false, 1));
                map6.put("BOOK_PIC", new w6a(0, "BOOK_PIC", "TEXT", null, false, 1));
                map6.put("CHAPTER_INDEX", new w6a(0, "CHAPTER_INDEX", "TEXT", null, false, 1));
                map6.put("READ_RECORD", new w6a(0, "READ_RECORD", "TEXT", null, false, 1));
                map6.put("CHAPTER_COUNT", new w6a(0, "CHAPTER_COUNT", "INTEGER", null, true, 1));
                map6.put("READ_PROGRESS", new w6a(0, "READ_PROGRESS", "INTEGER", null, true, 1));
                map6.put("LAST_READ", new w6a(0, "LAST_READ", "INTEGER", null, true, 1));
                map6.put("IS_COLLECT", new w6a(0, "IS_COLLECT", "INTEGER", null, true, 1));
                z6a z6aVar6 = new z6a("HistoryBook", map6, qub.m(map6, "BOOK_TYPE", new w6a(0, "BOOK_TYPE", "INTEGER", null, true, 1), 0), new HashSet(0));
                z6a z6aVarB6 = z6a.b("HistoryBook", g29Var);
                if (!z6aVar6.equals(z6aVarB6)) {
                    return new zz8(false, dv9.j("HistoryBook(com.newleaf.app.android.victor.database.HistoryBookEntity).\n Expected:\n", z6aVar6, "\n Found:\n", z6aVarB6));
                }
                HashMap map7 = new HashMap(6);
                map7.put("ID", new w6a(1, "ID", "TEXT", null, true, 1));
                map7.put("USER_ID", new w6a(0, "USER_ID", "TEXT", null, false, 1));
                map7.put("BOOK_ID", new w6a(0, "BOOK_ID", "TEXT", null, false, 1));
                map7.put("CHAPTER_ID", new w6a(0, "CHAPTER_ID", "TEXT", null, false, 1));
                map7.put("CLIP_ID", new w6a(0, "CLIP_ID", "TEXT", null, false, 1));
                z6a z6aVar7 = new z6a("INTERACT_BOOK_WATCH_RECORD_ENTITY", map7, qub.m(map7, "VALID_WATCH_TIME", new w6a(0, "VALID_WATCH_TIME", "INTEGER", null, true, 1), 0), new HashSet(0));
                z6a z6aVarB7 = z6a.b("INTERACT_BOOK_WATCH_RECORD_ENTITY", g29Var);
                if (!z6aVar7.equals(z6aVarB7)) {
                    return new zz8(false, dv9.j("INTERACT_BOOK_WATCH_RECORD_ENTITY(com.newleaf.app.android.victor.database.InteractBookWatchRecordEntity).\n Expected:\n", z6aVar7, "\n Found:\n", z6aVarB7));
                }
                HashMap map8 = new HashMap(12);
                map8.put("ID", new w6a(1, "ID", "TEXT", null, true, 1));
                map8.put("VIDEO_URL", new w6a(0, "VIDEO_URL", "TEXT", null, false, 1));
                map8.put("JUMP_URL", new w6a(0, "JUMP_URL", "TEXT", null, false, 1));
                map8.put("EXPIRED_AT", new w6a(0, "EXPIRED_AT", "INTEGER", null, true, 1));
                map8.put("DELAY_TIME", new w6a(0, "DELAY_TIME", "INTEGER", null, true, 1));
                map8.put("VIDEO_PATH", new w6a(0, "VIDEO_PATH", "TEXT", null, false, 1));
                map8.put("VIDEO_PIC", new w6a(0, "VIDEO_PIC", "TEXT", null, false, 1));
                map8.put("TITLE", new w6a(0, "TITLE", "TEXT", null, false, 1));
                map8.put("CONTENT", new w6a(0, "CONTENT", "TEXT", null, false, 1));
                map8.put("JUMP_TYPE", new w6a(0, "JUMP_TYPE", "INTEGER", null, true, 1));
                map8.put("AD_POSITION_TYPE", new w6a(0, "AD_POSITION_TYPE", "INTEGER", null, true, 1));
                z6a z6aVar8 = new z6a("MapleAd", map8, qub.m(map8, "CHAPTER_ID", new w6a(0, "CHAPTER_ID", "TEXT", null, false, 1), 0), new HashSet(0));
                z6a z6aVarB8 = z6a.b("MapleAd", g29Var);
                if (!z6aVar8.equals(z6aVarB8)) {
                    return new zz8(false, dv9.j("MapleAd(com.newleaf.app.android.victor.database.MapleAdEntity).\n Expected:\n", z6aVar8, "\n Found:\n", z6aVarB8));
                }
                HashMap map9 = new HashMap(9);
                map9.put("KEY", new w6a(1, "KEY", "TEXT", null, true, 1));
                map9.put("BOOK_NAME", new w6a(0, "BOOK_NAME", "TEXT", null, false, 1));
                map9.put("BOOK_ID", new w6a(0, "BOOK_ID", "TEXT", null, false, 1));
                map9.put("USER_ID", new w6a(0, "USER_ID", "TEXT", null, false, 1));
                map9.put("BOOK_TITLE", new w6a(0, "BOOK_TITLE", "TEXT", null, false, 1));
                map9.put("CALENDAR_EVENT_ID", new w6a(0, "CALENDAR_EVENT_ID", "INTEGER", null, false, 1));
                map9.put("NOTICE_TYPE", new w6a(0, "NOTICE_TYPE", "TEXT", null, false, 1));
                map9.put("ONLINE_TIMESTAMP", new w6a(0, "ONLINE_TIMESTAMP", "INTEGER", null, false, 1));
                z6a z6aVar9 = new z6a("NoticeSubscribe", map9, qub.m(map9, "COUPON_STATUS", new w6a(0, "COUPON_STATUS", "INTEGER", null, true, 1), 0), new HashSet(0));
                z6a z6aVarB9 = z6a.b("NoticeSubscribe", g29Var);
                if (!z6aVar9.equals(z6aVarB9)) {
                    return new zz8(false, dv9.j("NoticeSubscribe(com.newleaf.app.android.victor.database.NoticeSubscribeEntity).\n Expected:\n", z6aVar9, "\n Found:\n", z6aVarB9));
                }
                HashMap map10 = new HashMap(11);
                map10.put("UNIQUE_ID", new w6a(1, "UNIQUE_ID", "TEXT", null, true, 1));
                map10.put("USER_ID", new w6a(0, "USER_ID", "TEXT", null, false, 1));
                map10.put("BOOK_ID", new w6a(0, "BOOK_ID", "TEXT", null, false, 1));
                map10.put("BOOK_NAME", new w6a(0, "BOOK_NAME", "TEXT", null, false, 1));
                map10.put("CHAPTER_ID", new w6a(0, "CHAPTER_ID", "TEXT", null, false, 1));
                map10.put("CHAPTER_NAME", new w6a(0, "CHAPTER_NAME", "TEXT", null, false, 1));
                map10.put("CUR_CHAPTER_INDEX", new w6a(0, "CUR_CHAPTER_INDEX", "INTEGER", null, true, 1));
                map10.put("CUR_CHAPTER_INDEX_OFFSET", new w6a(0, "CUR_CHAPTER_INDEX_OFFSET", "INTEGER", null, true, 1));
                map10.put("CUR_CHAPTER_CONTENT", new w6a(0, "CUR_CHAPTER_CONTENT", "BLOB", null, false, 1));
                map10.put("READ_TIME", new w6a(0, "READ_TIME", "INTEGER", null, true, 1));
                z6a z6aVar10 = new z6a("NOVEL_BOOK_CACHE_ENTITY", map10, qub.m(map10, "UPDATE_TIME", new w6a(0, "UPDATE_TIME", "INTEGER", null, true, 1), 0), new HashSet(0));
                z6a z6aVarB10 = z6a.b("NOVEL_BOOK_CACHE_ENTITY", g29Var);
                if (!z6aVar10.equals(z6aVarB10)) {
                    return new zz8(false, dv9.j("NOVEL_BOOK_CACHE_ENTITY(com.newleaf.app.android.victor.database.NovelBookCacheEntity).\n Expected:\n", z6aVar10, "\n Found:\n", z6aVarB10));
                }
                HashMap map11 = new HashMap(15);
                map11.put(DynamicRoomEventStore.ID_COLUMN, new w6a(1, DynamicRoomEventStore.ID_COLUMN, "INTEGER", null, false, 1));
                map11.put("PUSH_ID", new w6a(0, "PUSH_ID", "TEXT", null, false, 1));
                map11.put("USER_ID", new w6a(0, "USER_ID", "TEXT", null, false, 1));
                map11.put("START_TIME", new w6a(0, "START_TIME", "TEXT", null, false, 1));
                map11.put("END_TIME", new w6a(0, "END_TIME", "TEXT", null, false, 1));
                map11.put("PUSH_TIME_TYPE", new w6a(0, "PUSH_TIME_TYPE", "INTEGER", null, true, 1));
                map11.put("MAX_COUNT", new w6a(0, "MAX_COUNT", "INTEGER", null, true, 1));
                map11.put("CURRENT_COUNT", new w6a(0, "CURRENT_COUNT", "INTEGER", null, true, 1));
                map11.put("PUSH_INDEX", new w6a(0, "PUSH_INDEX", "INTEGER", null, false, 1));
                map11.put("LAST_PUSH_TIME", new w6a(0, "LAST_PUSH_TIME", "INTEGER", null, false, 1));
                map11.put("INTERVAL", new w6a(0, "INTERVAL", "INTEGER", null, true, 1));
                map11.put("VERSION", new w6a(0, "VERSION", "INTEGER", null, true, 1));
                map11.put("GROUP_ID", new w6a(0, "GROUP_ID", "TEXT", null, false, 1));
                map11.put("MESSAGE_HASH", new w6a(0, "MESSAGE_HASH", "TEXT", null, false, 1));
                z6a z6aVar11 = new z6a("PUSH_CONFIG_ENTITY", map11, qub.m(map11, "CONTENT", new w6a(0, "CONTENT", "BLOB", null, false, 1), 0), new HashSet(0));
                z6a z6aVarB11 = z6a.b("PUSH_CONFIG_ENTITY", g29Var);
                if (!z6aVar11.equals(z6aVarB11)) {
                    return new zz8(false, dv9.j("PUSH_CONFIG_ENTITY(com.newleaf.app.android.victor.database.PushConfigEntity).\n Expected:\n", z6aVar11, "\n Found:\n", z6aVarB11));
                }
                HashMap map12 = new HashMap(8);
                map12.put("PUSH_ID", new w6a(1, "PUSH_ID", "TEXT", null, true, 1));
                map12.put("USER_ID", new w6a(0, "USER_ID", "TEXT", null, false, 1));
                map12.put("CREATE_TIME", new w6a(0, "CREATE_TIME", "INTEGER", null, true, 1));
                map12.put("CACHE_EXPIRE_DAYS", new w6a(0, "CACHE_EXPIRE_DAYS", "INTEGER", null, true, 1));
                map12.put("RETRY_TIMES", new w6a(0, "RETRY_TIMES", "INTEGER", null, true, 1));
                map12.put("CUR_RETRY_COUNT", new w6a(0, "CUR_RETRY_COUNT", "INTEGER", null, true, 1));
                map12.put("MESSAGE_HASH", new w6a(0, "MESSAGE_HASH", "TEXT", null, false, 1));
                z6a z6aVar12 = new z6a("PUSH_INDEX_ENTITY", map12, qub.m(map12, "CONTENT", new w6a(0, "CONTENT", "BLOB", null, false, 1), 0), new HashSet(0));
                z6a z6aVarB12 = z6a.b("PUSH_INDEX_ENTITY", g29Var);
                if (!z6aVar12.equals(z6aVarB12)) {
                    return new zz8(false, dv9.j("PUSH_INDEX_ENTITY(com.newleaf.app.android.victor.database.PushIndexEntity).\n Expected:\n", z6aVar12, "\n Found:\n", z6aVarB12));
                }
                HashMap map13 = new HashMap(3);
                map13.put("SEARCH_KEY", new w6a(1, "SEARCH_KEY", "TEXT", null, true, 1));
                map13.put("SEARCH_TIME_MS", new w6a(0, "SEARCH_TIME_MS", "INTEGER", null, false, 1));
                z6a z6aVar13 = new z6a("SearchHistory", map13, qub.m(map13, "USER_ID", new w6a(0, "USER_ID", "TEXT", null, false, 1), 0), new HashSet(0));
                z6a z6aVarB13 = z6a.b("SearchHistory", g29Var);
                if (!z6aVar13.equals(z6aVarB13)) {
                    return new zz8(false, dv9.j("SearchHistory(com.newleaf.app.android.victor.database.SearchHistoryEntity).\n Expected:\n", z6aVar13, "\n Found:\n", z6aVarB13));
                }
                HashMap map14 = new HashMap(3);
                map14.put("KEY", new w6a(1, "KEY", "TEXT", null, true, 1));
                map14.put("CHAPTER_ID", new w6a(0, "CHAPTER_ID", "TEXT", null, false, 1));
                z6a z6aVar14 = new z6a("VideoChapterAd", map14, qub.m(map14, "SHOW_TIME", new w6a(0, "SHOW_TIME", "INTEGER", null, true, 1), 0), new HashSet(0));
                z6a z6aVarB14 = z6a.b("VideoChapterAd", g29Var);
                if (!z6aVar14.equals(z6aVarB14)) {
                    return new zz8(false, dv9.j("VideoChapterAd(com.newleaf.app.android.victor.database.VideoChapterAdEntity).\n Expected:\n", z6aVar14, "\n Found:\n", z6aVarB14));
                }
                HashMap map15 = new HashMap(3);
                map15.put(DynamicRoomEventStore.ID_COLUMN, new w6a(1, DynamicRoomEventStore.ID_COLUMN, "INTEGER", null, false, 1));
                map15.put(DynamicRoomEventStore.PAYLOAD_COLUMN, new w6a(0, DynamicRoomEventStore.PAYLOAD_COLUMN, "TEXT", null, false, 1));
                z6a z6aVar15 = new z6a("PERFORMANCE_PARAMS", map15, qub.m(map15, DynamicRoomEventStore.LEVEL_COLUMN, new w6a(0, DynamicRoomEventStore.LEVEL_COLUMN, "INTEGER", null, true, 1), 0), new HashSet(0));
                z6a z6aVarB15 = z6a.b("PERFORMANCE_PARAMS", g29Var);
                if (!z6aVar15.equals(z6aVarB15)) {
                    return new zz8(false, dv9.j("PERFORMANCE_PARAMS(com.newleaf.app.android.victor.report.entity.PerformanceParams).\n Expected:\n", z6aVar15, "\n Found:\n", z6aVarB15));
                }
                HashMap map16 = new HashMap(3);
                map16.put(DynamicRoomEventStore.ID_COLUMN, new w6a(1, DynamicRoomEventStore.ID_COLUMN, "INTEGER", null, false, 1));
                map16.put(DynamicRoomEventStore.PAYLOAD_COLUMN, new w6a(0, DynamicRoomEventStore.PAYLOAD_COLUMN, "TEXT", null, false, 1));
                z6a z6aVar16 = new z6a(DynamicRoomEventStore.PAYLOAD_COLUMN, map16, qub.m(map16, DynamicRoomEventStore.LEVEL_COLUMN, new w6a(0, DynamicRoomEventStore.LEVEL_COLUMN, "INTEGER", null, true, 1), 0), new HashSet(0));
                z6a z6aVarB16 = z6a.b(DynamicRoomEventStore.PAYLOAD_COLUMN, g29Var);
                if (!z6aVar16.equals(z6aVarB16)) {
                    return new zz8(false, dv9.j("REPORT_PARAMS(com.newleaf.app.android.victor.report.entity.ReportParams).\n Expected:\n", z6aVar16, "\n Found:\n", z6aVarB16));
                }
                HashMap map17 = new HashMap(7);
                map17.put("ID", new w6a(1, "ID", "TEXT", null, true, 1));
                map17.put("USER_ID", new w6a(0, "USER_ID", "TEXT", null, true, 1));
                map17.put("TASK_ID", new w6a(0, "TASK_ID", "TEXT", null, true, 1));
                map17.put("TASK_INDEX", new w6a(0, "TASK_INDEX", "INTEGER", null, true, 1));
                map17.put("BOOK_ID", new w6a(0, "BOOK_ID", "TEXT", null, true, 1));
                map17.put("CHAPTER_ID", new w6a(0, "CHAPTER_ID", "TEXT", null, true, 1));
                z6a z6aVar17 = new z6a("PLAY_STATISTICS_WATCH_RECORD_ENTITY", map17, qub.m(map17, "VALID_WATCH_TIME", new w6a(0, "VALID_WATCH_TIME", "INTEGER", null, true, 1), 0), new HashSet(0));
                z6a z6aVarB17 = z6a.b("PLAY_STATISTICS_WATCH_RECORD_ENTITY", g29Var);
                if (!z6aVar17.equals(z6aVarB17)) {
                    return new zz8(false, dv9.j("PLAY_STATISTICS_WATCH_RECORD_ENTITY(com.newleaf.app.android.victor.database.PlayStatisticsWatchRecordEntity).\n Expected:\n", z6aVar17, "\n Found:\n", z6aVarB17));
                }
                HashMap map18 = new HashMap(2);
                map18.put("TASK_ID", new w6a(1, "TASK_ID", "TEXT", null, true, 1));
                z6a z6aVar18 = new z6a("PLAY_STATISTICS_TASK_VERSION_ENTITY", map18, qub.m(map18, "TASK_INDEX", new w6a(0, "TASK_INDEX", "INTEGER", null, true, 1), 0), new HashSet(0));
                z6a z6aVarB18 = z6a.b("PLAY_STATISTICS_TASK_VERSION_ENTITY", g29Var);
                return !z6aVar18.equals(z6aVarB18) ? new zz8(false, dv9.j("PLAY_STATISTICS_TASK_VERSION_ENTITY(com.newleaf.app.android.victor.database.PlayStatisticsTaskVersionEntity).\n Expected:\n", z6aVar18, "\n Found:\n", z6aVarB18)) : new zz8(true, null);
            }

            @Override // defpackage.a09
            public void onCreate(@NonNull g29 g29Var) {
            }

            @Override // defpackage.a09
            public void onPostMigrate(@NonNull g29 g29Var) {
            }
        };
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public List<nk6> getAutoMigrations(@NonNull Map<Class<Object>, Object> map) {
        return new ArrayList();
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public Set<Class<Object>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(VictorRoomDao.class, VictorRoomDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // com.newleaf.app.android.victor.database.room.VictorRoomDatabase
    public VictorRoomDao victorDao() {
        VictorRoomDao victorRoomDao;
        if (this._victorRoomDao != null) {
            return this._victorRoomDao;
        }
        synchronized (this) {
            try {
                if (this._victorRoomDao == null) {
                    this._victorRoomDao = new VictorRoomDao_Impl(this);
                }
                victorRoomDao = this._victorRoomDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return victorRoomDao;
    }
}
