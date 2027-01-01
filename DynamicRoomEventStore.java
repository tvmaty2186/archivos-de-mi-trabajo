package com.crazymaple.eventtracking.internal.db;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.core.app.NotificationCompat;
import androidx.room.RoomDatabase;
import defpackage.dd1;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.kd4;
import defpackage.l8c;
import defpackage.ll;
import defpackage.m43;
import defpackage.oz;
import defpackage.py5;
import defpackage.s2a;
import defpackage.t76;
import defpackage.yz0;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001:\u0003 !\"B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\u00020\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\u00020\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001aJ\u000f\u0010\u001f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010\u001d¨\u0006#"}, d2 = {"Lcom/crazymaple/eventtracking/internal/db/DynamicRoomEventStore;", "Lcom/crazymaple/eventtracking/internal/db/EventQueueStore;", "Landroidx/room/RoomDatabase;", "room", "", "tableName", "<init>", "(Landroidx/room/RoomDatabase;Ljava/lang/String;)V", "", "initialize", "()V", "Lcom/crazymaple/eventtracking/internal/db/QueuedEvent;", NotificationCompat.CATEGORY_EVENT, "", "insert", "(Lcom/crazymaple/eventtracking/internal/db/QueuedEvent;)J", "", "limit", "", "nextNormal", "(I)Ljava/util/List;", "id", "findById", "(J)Lcom/crazymaple/eventtracking/internal/db/QueuedEvent;", "ids", "deleteByIds", "(Ljava/util/List;)I", "incrementRetries", "downgradeAllImmediate", "()I", "downgradeAndIncrementRetries", "count", "Affinity", "m43", "com/crazymaple/eventtracking/internal/db/a", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DynamicRoomEventStore implements EventQueueStore {

    @Deprecated
    @NotNull
    public static final String ID_COLUMN = "_id";

    @Deprecated
    @NotNull
    public static final String LEVEL_COLUMN = "LEVEL";

    @Deprecated
    @NotNull
    public static final String PAYLOAD_COLUMN = "REPORT_PARAMS";
    public static final a d = new a();
    public static final Regex e = new Regex("[A-Za-z_][A-Za-z0-9_]*");
    public static final Regex f = new Regex("[`\\\"]?_id[`\\\"]?\\s+INTEGER\\s+PRIMARY\\s+KEY\\s+AUTOINCREMENT", RegexOption.IGNORE_CASE);
    public final RoomDatabase a;
    public final String b;
    public final String c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/crazymaple/eventtracking/internal/db/DynamicRoomEventStore$Affinity;", "", "INTEGER", "TEXT", "BLOB", "REAL", "NUMERIC", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Affinity {
        public static final Affinity BLOB;
        public static final Affinity INTEGER;
        public static final Affinity NUMERIC;
        public static final Affinity REAL;
        public static final Affinity TEXT;
        public static final /* synthetic */ Affinity[] a;
        public static final /* synthetic */ EnumEntries b;

        static {
            Affinity affinity = new Affinity("INTEGER", 0);
            INTEGER = affinity;
            Affinity affinity2 = new Affinity("TEXT", 1);
            TEXT = affinity2;
            Affinity affinity3 = new Affinity("BLOB", 2);
            BLOB = affinity3;
            Affinity affinity4 = new Affinity("REAL", 3);
            REAL = affinity4;
            Affinity affinity5 = new Affinity("NUMERIC", 4);
            NUMERIC = affinity5;
            Affinity[] affinityArr = {affinity, affinity2, affinity3, affinity4, affinity5};
            a = affinityArr;
            b = kotlin.enums.a.a(affinityArr);
        }

        @NotNull
        public static EnumEntries getEntries() {
            return b;
        }

        public static Affinity valueOf(String str) {
            return (Affinity) Enum.valueOf(Affinity.class, str);
        }

        public static Affinity[] values() {
            return (Affinity[]) a.clone();
        }
    }

    public DynamicRoomEventStore(@NotNull RoomDatabase roomDatabase, @NotNull String str) {
        roomDatabase.getClass();
        str.getClass();
        this.a = roomDatabase;
        str.getClass();
        if (e.matches(str)) {
            this.b = str;
            this.c = ij6.h('`', "`", str);
        } else {
            d.getClass();
            kd4.g(e.getPattern(), "tableName must match ");
            throw null;
        }
    }

    public static final void access$validateSchema(DynamicRoomEventStore dynamicRoomEventStore, s2a s2aVar) {
        String str = dynamicRoomEventStore.b;
        Cursor cursorQ = s2aVar.Q(new py5("SELECT sql FROM sqlite_master WHERE type = 'table' AND name = ?", new String[]{str}));
        try {
            Cursor cursor = cursorQ;
            if (!cursor.moveToFirst() || cursor.isNull(0)) {
                throw new IllegalStateException(("Table " + str + " was not created").toString());
            }
            String string = cursor.getString(0);
            l8c.b(cursorQ, null);
            string.getClass();
            if (!f.containsMatchIn(string)) {
                zg0.u(yz0.h("Table ", str, " must use AUTOINCREMENT for _id"));
                return;
            }
            Cursor cursorR0 = s2aVar.r0("PRAGMA table_info(" + dynamicRoomEventStore.c + ')');
            try {
                Cursor cursor2 = cursorR0;
                int columnIndexOrThrow = cursor2.getColumnIndexOrThrow("name");
                int columnIndexOrThrow2 = cursor2.getColumnIndexOrThrow("type");
                int columnIndexOrThrow3 = cursor2.getColumnIndexOrThrow("notnull");
                int columnIndexOrThrow4 = cursor2.getColumnIndexOrThrow("dflt_value");
                int columnIndexOrThrow5 = cursor2.getColumnIndexOrThrow("pk");
                ListBuilder listBuilderA = kotlin.collections.a.a();
                while (cursor2.moveToNext()) {
                    String string2 = cursor2.getString(columnIndexOrThrow);
                    string2.getClass();
                    String string3 = cursor2.isNull(columnIndexOrThrow2) ? "" : cursor2.getString(columnIndexOrThrow2);
                    string3.getClass();
                    listBuilderA.add(new m43(cursor2.getInt(columnIndexOrThrow5), string2, string3, cursor2.getInt(columnIndexOrThrow3) != 0, !cursor2.isNull(columnIndexOrThrow4)));
                }
                List listBuild = listBuilderA.build();
                l8c.b(cursorR0, null);
                List list = listBuild;
                int iB = t76.b(dd1.o(list, 10));
                if (iB < 16) {
                    iB = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iB);
                for (Object obj : list) {
                    String str2 = ((m43) obj).a;
                    Locale locale = Locale.US;
                    locale.getClass();
                    String upperCase = str2.toUpperCase(locale);
                    upperCase.getClass();
                    linkedHashMap.put(upperCase, obj);
                }
                Locale locale2 = Locale.US;
                locale2.getClass();
                String upperCase2 = ID_COLUMN.toUpperCase(locale2);
                upperCase2.getClass();
                m43 m43Var = (m43) linkedHashMap.get(upperCase2);
                m43 m43Var2 = (m43) linkedHashMap.get(PAYLOAD_COLUMN);
                m43 m43Var3 = (m43) linkedHashMap.get(LEVEL_COLUMN);
                if (m43Var != null) {
                    Affinity affinityA = a.a(m43Var.b);
                    Affinity affinity = Affinity.INTEGER;
                    if (affinityA == affinity && m43Var.e == 1) {
                        if (m43Var2 == null || a.a(m43Var2.b) != Affinity.TEXT) {
                            zg0.u(yz0.h("Table ", str, " requires REPORT_PARAMS TEXT"));
                            return;
                        }
                        if (m43Var3 == null || a.a(m43Var3.b) != affinity || !m43Var3.c) {
                            zg0.u(yz0.h("Table ", str, " requires LEVEL INTEGER NOT NULL"));
                            return;
                        }
                        Set setQ = oz.Q(new String[]{ID_COLUMN, PAYLOAD_COLUMN, LEVEL_COLUMN});
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list) {
                            m43 m43Var4 = (m43) obj2;
                            String str3 = m43Var4.a;
                            Locale locale3 = Locale.US;
                            locale3.getClass();
                            String upperCase3 = str3.toUpperCase(locale3);
                            upperCase3.getClass();
                            if (!setQ.contains(upperCase3) && m43Var4.c && !m43Var4.d && m43Var4.e == 0) {
                                arrayList.add(obj2);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            return;
                        }
                        StringBuilder sbO = js1.o("Table ", str, " has unsupported required columns: ");
                        sbO.append(CollectionsKt.U(arrayList, null, null, null, new Function1<m43, CharSequence>() { // from class: com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore$validateSchema$5$1
                            @Override // kotlin.jvm.functions.Function1
                            @NotNull
                            public final CharSequence invoke(@NotNull m43 m43Var5) {
                                m43Var5.getClass();
                                return m43Var5.a;
                            }
                        }, 31));
                        throw new IllegalStateException(sbO.toString().toString());
                    }
                }
                zg0.u(yz0.h("Table ", str, " requires _id INTEGER PRIMARY KEY"));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(cursorR0, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                l8c.b(cursorQ, th3);
                throw th4;
            }
        }
    }

    public final List a(String str, Object[] objArr) {
        Cursor cursorQuery$default = RoomDatabase.query$default(this.a, new py5(str, objArr), null, 2, null);
        try {
            Cursor cursor = cursorQuery$default;
            int columnIndexOrThrow = cursor.getColumnIndexOrThrow(ID_COLUMN);
            int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow(PAYLOAD_COLUMN);
            int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow(LEVEL_COLUMN);
            ListBuilder listBuilderA = kotlin.collections.a.a();
            while (cursor.moveToNext()) {
                long j = cursor.getLong(columnIndexOrThrow);
                String string = cursor.isNull(columnIndexOrThrow2) ? "" : cursor.getString(columnIndexOrThrow2);
                string.getClass();
                listBuilderA.add(new QueuedEvent(j, string, cursor.getInt(columnIndexOrThrow3), 0L, 0, null, null, null, 224, null));
            }
            List listBuild = listBuilderA.build();
            l8c.b(cursorQuery$default, null);
            return listBuild;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l8c.b(cursorQuery$default, th);
                throw th2;
            }
        }
    }

    @Override // com.crazymaple.eventtracking.internal.db.EventQueueStore
    public int count() {
        Cursor cursorQuery$default = RoomDatabase.query$default(this.a, new py5("SELECT COUNT(*) FROM " + this.c, (Object[]) null), null, 2, null);
        try {
            Cursor cursor = cursorQuery$default;
            if (cursor.moveToFirst()) {
                int i2 = cursor.getInt(0);
                l8c.b(cursorQuery$default, null);
                return i2;
            }
            throw new IllegalStateException(("Unable to count rows in " + this.b).toString());
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l8c.b(cursorQuery$default, th);
                throw th2;
            }
        }
    }

    @Override // com.crazymaple.eventtracking.internal.db.EventQueueStore
    public int deleteByIds(@NotNull List<Long> ids) {
        ids.getClass();
        if (ids.isEmpty()) {
            return 0;
        }
        return ((Number) this.a.runInTransaction(new ll(2, new DynamicRoomEventStore$executeForChangedRows$1("DELETE FROM " + this.c + " WHERE `_id` IN (" + a.b(ids.size()) + ')', ids), this))).intValue();
    }

    @Override // com.crazymaple.eventtracking.internal.db.EventQueueStore
    public int downgradeAllImmediate() {
        return ((Number) this.a.runInTransaction(new ll(2, new DynamicRoomEventStore$executeForChangedRows$1(dv9.l(new StringBuilder("UPDATE "), this.c, " SET `LEVEL` = 0 WHERE `LEVEL` > 0"), EmptyList.INSTANCE), this))).intValue();
    }

    @Override // com.crazymaple.eventtracking.internal.db.EventQueueStore
    public int downgradeAndIncrementRetries(@NotNull List<Long> ids) {
        ids.getClass();
        if (ids.isEmpty()) {
            return 0;
        }
        return ((Number) this.a.runInTransaction(new ll(2, new DynamicRoomEventStore$executeForChangedRows$1("UPDATE " + this.c + " SET `LEVEL` = 0 WHERE `_id` IN (" + a.b(ids.size()) + ')', ids), this))).intValue();
    }

    @Override // com.crazymaple.eventtracking.internal.db.EventQueueStore
    @Nullable
    public QueuedEvent findById(long id) {
        return (QueuedEvent) CollectionsKt.firstOrNull(a(dv9.l(new StringBuilder("SELECT `_id`, `REPORT_PARAMS`, `LEVEL` FROM "), this.c, " WHERE `_id` = ? LIMIT 1"), new Object[]{Long.valueOf(id)}));
    }

    @Override // com.crazymaple.eventtracking.internal.db.EventQueueStore
    public int incrementRetries(@NotNull List<Long> ids) {
        ids.getClass();
        return 0;
    }

    public final void initialize() {
        this.a.runInTransaction(new ll(2, new Function1<s2a, Unit>() { // from class: com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore.initialize.1
            {
                super(1);
            }

            public final void invoke(@NotNull s2a s2aVar) {
                s2aVar.getClass();
                s2aVar.S("CREATE TABLE IF NOT EXISTS " + DynamicRoomEventStore.this.c + " (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `REPORT_PARAMS` TEXT, `LEVEL` INTEGER NOT NULL)");
                DynamicRoomEventStore.access$validateSchema(DynamicRoomEventStore.this, s2aVar);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((s2a) obj);
                return Unit.a;
            }
        }, this));
    }

    @Override // com.crazymaple.eventtracking.internal.db.EventQueueStore
    public long insert(@NotNull final QueuedEvent event) {
        event.getClass();
        return ((Number) this.a.runInTransaction(new ll(2, new Function1<s2a, Long>() { // from class: com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore.insert.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Long invoke(@NotNull s2a s2aVar) {
                s2aVar.getClass();
                ContentValues contentValues = new ContentValues();
                QueuedEvent queuedEvent = event;
                if (queuedEvent.getId() > 0) {
                    contentValues.put(DynamicRoomEventStore.ID_COLUMN, Long.valueOf(queuedEvent.getId()));
                }
                contentValues.put(DynamicRoomEventStore.PAYLOAD_COLUMN, queuedEvent.getPayloadJson());
                contentValues.put(DynamicRoomEventStore.LEVEL_COLUMN, Integer.valueOf(queuedEvent.getPriority()));
                return Long.valueOf(s2aVar.G(DynamicRoomEventStore.this.b, contentValues));
            }
        }, this))).longValue();
    }

    @Override // com.crazymaple.eventtracking.internal.db.EventQueueStore
    @NotNull
    public List<QueuedEvent> nextNormal(int limit) {
        if (limit > 0) {
            return a(dv9.l(new StringBuilder("SELECT `_id`, `REPORT_PARAMS`, `LEVEL` FROM "), this.c, " WHERE `LEVEL` <= 0 ORDER BY `_id` ASC LIMIT ?"), new Object[]{Integer.valueOf(limit)});
        }
        zg0.p("limit must be positive");
        return null;
    }
}
