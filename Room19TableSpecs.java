package com.newleaf.app.android.victor.database.room;

import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.t76;
import defpackage.zg0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tH\u0002J.\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\tH\u0002J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u000e\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0007R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00120\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/newleaf/app/android/victor/database/room/Room19TableSpecs;", "", "<init>", "()V", "text", "Lcom/newleaf/app/android/victor/database/room/Room19ColumnSpec;", "name", "", "required", "", "primaryKey", "integer", "defaultValue", "primaryKeyAutoIncrement", "nullable", "blob", "all", "", "Lcom/newleaf/app/android/victor/database/room/Room19TableSpec;", "getAll", "()Ljava/util/List;", "byName", "", "require", "tableName", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Room19TableSpecs {

    @NotNull
    public static final Room19TableSpecs INSTANCE;

    @NotNull
    private static final List<Room19TableSpec> all;

    @NotNull
    private static final Map<String, Room19TableSpec> byName;

    static {
        Room19TableSpecs room19TableSpecs = new Room19TableSpecs();
        INSTANCE = room19TableSpecs;
        List<Room19TableSpec> listI = cd1.i(new Room19TableSpec("PLAY_STATISTICS_WATCH_RECORD_ENTITY", cd1.i(text$default(room19TableSpecs, "ID", false, true, 2, null), text$default(room19TableSpecs, "USER_ID", true, false, 4, null), text$default(room19TableSpecs, "TASK_ID", true, false, 4, null), integer$default(room19TableSpecs, "TASK_INDEX", null, false, false, 14, null), text$default(room19TableSpecs, "BOOK_ID", true, false, 4, null), text$default(room19TableSpecs, "CHAPTER_ID", true, false, 4, null), integer$default(room19TableSpecs, "VALID_WATCH_TIME", null, false, false, 14, null))), new Room19TableSpec("PLAY_STATISTICS_TASK_VERSION_ENTITY", cd1.i(text$default(room19TableSpecs, "TASK_ID", false, true, 2, null), integer$default(room19TableSpecs, "TASK_INDEX", null, false, false, 14, null))), new Room19TableSpec("BOOK_WATCH_RECORD_ENTITY", cd1.i(text$default(room19TableSpecs, "ID", false, true, 2, null), text$default(room19TableSpecs, "USER_ID", false, false, 6, null), text$default(room19TableSpecs, "BOOK_ID", false, false, 6, null), text$default(room19TableSpecs, "CHAPTER_ID", false, false, 6, null), integer$default(room19TableSpecs, "VALID_WATCH_TIME", null, false, false, 14, null))), new Room19TableSpec("CACHE_BOOK_ENTITY", cd1.i(text$default(room19TableSpecs, "UNIQUE_ID", false, true, 2, null), text$default(room19TableSpecs, "USER_ID", false, false, 6, null), text$default(room19TableSpecs, "PLAYLET_ID", false, false, 6, null), text$default(room19TableSpecs, "CHAPTER_ID", false, false, 6, null), integer$default(room19TableSpecs, "IS_LOCK", null, false, false, 14, null), integer$default(room19TableSpecs, "LOCK_COIN", null, false, false, 14, null), integer$default(room19TableSpecs, "PLAYED_TIME", null, false, false, 14, null), integer$default(room19TableSpecs, "IS_COMPLETED", null, false, false, 14, null), text$default(room19TableSpecs, "SUBTITLE_LANG", false, false, 6, null), integer$default(room19TableSpecs, "UPDATE_TIME", null, false, false, 14, null))), new Room19TableSpec("CollectBook", cd1.i(text$default(room19TableSpecs, "KEY", false, true, 2, null), text$default(room19TableSpecs, "T_BOOK_ID", false, false, 6, null), text$default(room19TableSpecs, "BOOK_ID", false, false, 6, null), text$default(room19TableSpecs, "USER_ID", false, false, 6, null), text$default(room19TableSpecs, "BOOK_TITLE", false, false, 6, null), text$default(room19TableSpecs, "BOOK_PIC", false, false, 6, null), integer$default(room19TableSpecs, "READ_PROGRESS", null, false, false, 14, null), integer$default(room19TableSpecs, "LAST_READ", null, false, false, 14, null), integer$default(room19TableSpecs, "IS_SYNC_NETWORK", null, false, false, 14, null), integer$default(room19TableSpecs, "IS_COLLECT", "1", false, false, 12, null), integer$default(room19TableSpecs, "BOOK_TYPE", null, false, false, 14, null))), new Room19TableSpec("COMIC_BOOK_CACHE_ENTITY", cd1.i(text$default(room19TableSpecs, "UNIQUE_ID", false, true, 2, null), text$default(room19TableSpecs, "USER_ID", true, false, 4, null), text$default(room19TableSpecs, "BOOK_ID", true, false, 4, null), text$default(room19TableSpecs, "BOOK_NAME", true, false, 4, null), text$default(room19TableSpecs, "BOOK_PIC", true, false, 4, null), text$default(room19TableSpecs, "CUR_CHAPTER_ID", true, false, 4, null), text$default(room19TableSpecs, "CUR_VOLUME_ID", true, false, 4, null), integer$default(room19TableSpecs, "CUR_CHAPTER_INDEX", null, false, false, 14, null), integer$default(room19TableSpecs, "CUR_CHAPTER_INDEX_OFFSET", null, false, false, 14, null), room19TableSpecs.blob("CUR_CHAPTER_CONTENT"))), new Room19TableSpec("FORYOU_CACHE_ENTITY", cd1.i(text$default(room19TableSpecs, "VIDEO_ID", false, true, 2, null), integer$default(room19TableSpecs, "SHOW_TIME", null, false, false, 14, null))), new Room19TableSpec("HistoryBook", cd1.i(text$default(room19TableSpecs, "KEY", false, true, 2, null), text$default(room19TableSpecs, "T_BOOK_ID", false, false, 6, null), text$default(room19TableSpecs, "BOOK_ID", false, false, 6, null), text$default(room19TableSpecs, "USER_ID", false, false, 6, null), text$default(room19TableSpecs, "BOOK_TITLE", false, false, 6, null), text$default(room19TableSpecs, "BOOK_PIC", false, false, 6, null), text$default(room19TableSpecs, "CHAPTER_INDEX", false, false, 6, null), text$default(room19TableSpecs, "READ_RECORD", false, false, 6, null), integer$default(room19TableSpecs, "CHAPTER_COUNT", null, false, false, 14, null), integer$default(room19TableSpecs, "READ_PROGRESS", null, false, false, 14, null), integer$default(room19TableSpecs, "LAST_READ", null, false, false, 14, null), integer$default(room19TableSpecs, "IS_COLLECT", "1", false, false, 12, null), integer$default(room19TableSpecs, "BOOK_TYPE", null, false, false, 14, null))), new Room19TableSpec("INTERACT_BOOK_WATCH_RECORD_ENTITY", cd1.i(text$default(room19TableSpecs, "ID", false, true, 2, null), text$default(room19TableSpecs, "USER_ID", false, false, 6, null), text$default(room19TableSpecs, "BOOK_ID", false, false, 6, null), text$default(room19TableSpecs, "CHAPTER_ID", false, false, 6, null), text$default(room19TableSpecs, "CLIP_ID", false, false, 6, null), integer$default(room19TableSpecs, "VALID_WATCH_TIME", null, false, false, 14, null))), new Room19TableSpec("MapleAd", cd1.i(text$default(room19TableSpecs, "ID", false, true, 2, null), text$default(room19TableSpecs, "VIDEO_URL", false, false, 6, null), text$default(room19TableSpecs, "JUMP_URL", false, false, 6, null), integer$default(room19TableSpecs, "EXPIRED_AT", null, false, false, 14, null), integer$default(room19TableSpecs, "DELAY_TIME", null, false, false, 14, null), text$default(room19TableSpecs, "VIDEO_PATH", false, false, 6, null), text$default(room19TableSpecs, "VIDEO_PIC", false, false, 6, null), text$default(room19TableSpecs, "TITLE", false, false, 6, null), text$default(room19TableSpecs, "CONTENT", false, false, 6, null), integer$default(room19TableSpecs, "JUMP_TYPE", null, false, false, 14, null), integer$default(room19TableSpecs, "AD_POSITION_TYPE", null, false, false, 14, null), text$default(room19TableSpecs, "CHAPTER_ID", false, false, 6, null))), new Room19TableSpec("NoticeSubscribe", cd1.i(text$default(room19TableSpecs, "KEY", false, true, 2, null), text$default(room19TableSpecs, "BOOK_NAME", false, false, 6, null), text$default(room19TableSpecs, "BOOK_ID", false, false, 6, null), text$default(room19TableSpecs, "USER_ID", false, false, 6, null), text$default(room19TableSpecs, "BOOK_TITLE", false, false, 6, null), integer$default(room19TableSpecs, "CALENDAR_EVENT_ID", null, false, true, 6, null), text$default(room19TableSpecs, "NOTICE_TYPE", false, false, 6, null), integer$default(room19TableSpecs, "ONLINE_TIMESTAMP", null, false, true, 6, null), integer$default(room19TableSpecs, "COUPON_STATUS", null, false, false, 14, null))), new Room19TableSpec("NOVEL_BOOK_CACHE_ENTITY", cd1.i(text$default(room19TableSpecs, "UNIQUE_ID", false, true, 2, null), text$default(room19TableSpecs, "USER_ID", false, false, 6, null), text$default(room19TableSpecs, "BOOK_ID", false, false, 6, null), text$default(room19TableSpecs, "BOOK_NAME", false, false, 6, null), text$default(room19TableSpecs, "CHAPTER_ID", false, false, 6, null), text$default(room19TableSpecs, "CHAPTER_NAME", false, false, 6, null), integer$default(room19TableSpecs, "CUR_CHAPTER_INDEX", null, false, false, 14, null), integer$default(room19TableSpecs, "CUR_CHAPTER_INDEX_OFFSET", null, false, false, 14, null), room19TableSpecs.blob("CUR_CHAPTER_CONTENT"), integer$default(room19TableSpecs, "READ_TIME", null, false, false, 14, null), integer$default(room19TableSpecs, "UPDATE_TIME", null, false, false, 14, null))), new Room19TableSpec("PERFORMANCE_PARAMS", cd1.i(integer$default(room19TableSpecs, DynamicRoomEventStore.ID_COLUMN, null, true, false, 10, null), text$default(room19TableSpecs, DynamicRoomEventStore.PAYLOAD_COLUMN, false, false, 6, null), integer$default(room19TableSpecs, DynamicRoomEventStore.LEVEL_COLUMN, null, false, false, 14, null))), new Room19TableSpec("PUSH_CONFIG_ENTITY", cd1.i(integer$default(room19TableSpecs, DynamicRoomEventStore.ID_COLUMN, null, true, false, 10, null), text$default(room19TableSpecs, "PUSH_ID", false, false, 6, null), text$default(room19TableSpecs, "USER_ID", false, false, 6, null), text$default(room19TableSpecs, "START_TIME", false, false, 6, null), text$default(room19TableSpecs, "END_TIME", false, false, 6, null), integer$default(room19TableSpecs, "PUSH_TIME_TYPE", "2", false, false, 12, null), integer$default(room19TableSpecs, "MAX_COUNT", null, false, false, 14, null), integer$default(room19TableSpecs, "CURRENT_COUNT", null, false, false, 14, null), integer$default(room19TableSpecs, "PUSH_INDEX", null, false, true, 6, null), integer$default(room19TableSpecs, "LAST_PUSH_TIME", null, false, true, 6, null), integer$default(room19TableSpecs, "INTERVAL", null, false, false, 14, null), integer$default(room19TableSpecs, "VERSION", null, false, false, 14, null), text$default(room19TableSpecs, "GROUP_ID", false, false, 6, null), text$default(room19TableSpecs, "MESSAGE_HASH", false, false, 6, null), room19TableSpecs.blob("CONTENT"))), new Room19TableSpec("PUSH_INDEX_ENTITY", cd1.i(text$default(room19TableSpecs, "PUSH_ID", false, true, 2, null), text$default(room19TableSpecs, "USER_ID", false, false, 6, null), integer$default(room19TableSpecs, "CREATE_TIME", null, false, false, 14, null), integer$default(room19TableSpecs, "CACHE_EXPIRE_DAYS", null, false, false, 14, null), integer$default(room19TableSpecs, "RETRY_TIMES", null, false, false, 14, null), integer$default(room19TableSpecs, "CUR_RETRY_COUNT", null, false, false, 14, null), text$default(room19TableSpecs, "MESSAGE_HASH", false, false, 6, null), room19TableSpecs.blob("CONTENT"))), new Room19TableSpec(DynamicRoomEventStore.PAYLOAD_COLUMN, cd1.i(integer$default(room19TableSpecs, DynamicRoomEventStore.ID_COLUMN, null, true, false, 10, null), text$default(room19TableSpecs, DynamicRoomEventStore.PAYLOAD_COLUMN, false, false, 6, null), integer$default(room19TableSpecs, DynamicRoomEventStore.LEVEL_COLUMN, null, false, false, 14, null))), new Room19TableSpec("SearchHistory", cd1.i(text$default(room19TableSpecs, "SEARCH_KEY", false, true, 2, null), integer$default(room19TableSpecs, "SEARCH_TIME_MS", null, false, true, 6, null), text$default(room19TableSpecs, "USER_ID", false, false, 6, null))), new Room19TableSpec("VideoChapterAd", cd1.i(text$default(room19TableSpecs, "KEY", false, true, 2, null), text$default(room19TableSpecs, "CHAPTER_ID", false, false, 6, null), integer$default(room19TableSpecs, "SHOW_TIME", null, false, false, 14, null))));
        all = listI;
        List<Room19TableSpec> list = listI;
        int iB = t76.b(dd1.o(list, 10));
        if (iB < 16) {
            iB = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB);
        for (Object obj : list) {
            linkedHashMap.put(((Room19TableSpec) obj).getTableName(), obj);
        }
        byName = linkedHashMap;
    }

    private Room19TableSpecs() {
    }

    private final Room19ColumnSpec blob(String name) {
        return new Room19ColumnSpec(name, "BLOB", "NULL", false, 8, null);
    }

    private final Room19ColumnSpec integer(String name, String defaultValue, boolean primaryKeyAutoIncrement, boolean nullable) {
        String str;
        if (primaryKeyAutoIncrement) {
            str = "INTEGER PRIMARY KEY AUTOINCREMENT";
        } else {
            str = nullable ? "INTEGER" : "INTEGER NOT NULL";
        }
        String str2 = str;
        if (nullable) {
            defaultValue = "NULL";
        }
        return new Room19ColumnSpec(name, str2, defaultValue, false, 8, null);
    }

    public static /* synthetic */ Room19ColumnSpec integer$default(Room19TableSpecs room19TableSpecs, String str, String str2, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str2 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        return room19TableSpecs.integer(str, str2, z, z2);
    }

    private final Room19ColumnSpec text(String name, boolean required, boolean primaryKey) {
        StringBuilder sb = new StringBuilder("TEXT");
        if (required || primaryKey) {
            sb.append(" NOT NULL");
        }
        if (primaryKey) {
            sb.append(" PRIMARY KEY");
        }
        return new Room19ColumnSpec(name, sb.toString(), (required || primaryKey) ? null : "NULL", primaryKey || required);
    }

    public static /* synthetic */ Room19ColumnSpec text$default(Room19TableSpecs room19TableSpecs, String str, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        return room19TableSpecs.text(str, z, z2);
    }

    @NotNull
    public final List<Room19TableSpec> getAll() {
        return all;
    }

    @NotNull
    public final Room19TableSpec require(@NotNull String tableName) {
        tableName.getClass();
        Room19TableSpec room19TableSpec = byName.get(tableName);
        if (room19TableSpec != null) {
            return room19TableSpec;
        }
        zg0.p("Required value was null.");
        return null;
    }
}
