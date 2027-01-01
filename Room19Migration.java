package com.newleaf.app.android.victor.database.room;

import android.database.Cursor;
import defpackage.do3;
import defpackage.dv9;
import defpackage.js1;
import defpackage.l8c;
import defpackage.nd3;
import defpackage.nk6;
import defpackage.qub;
import defpackage.s2a;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001%B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0012\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J;\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001a0\u0019j\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001a`\u001b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010 \u001a\u00020\u00162\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001a0\u001e2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$¨\u0006&"}, d2 = {"Lcom/newleaf/app/android/victor/database/room/Room19Migration;", "Lnk6;", "", "startVersion", "Lcom/newleaf/app/android/victor/database/room/VictorDatabaseMigrationStateStore;", "stateStore", "<init>", "(ILcom/newleaf/app/android/victor/database/room/VictorDatabaseMigrationStateStore;)V", "Ls2a;", "database", "Lcom/newleaf/app/android/victor/database/room/Room19TableSpec;", "spec", "oldVersion", "", "normalizeTable", "(Ls2a;Lcom/newleaf/app/android/victor/database/room/Room19TableSpec;I)V", "", "cause", "isolateFailedTable", "(Ls2a;Lcom/newleaf/app/android/victor/database/room/Room19TableSpec;ILjava/lang/Throwable;)V", "", "tableName", "", "tableExists", "(Ls2a;Ljava/lang/String;)Z", "Ljava/util/LinkedHashMap;", "Lcom/newleaf/app/android/victor/database/room/Room19Migration$ExistingColumn;", "Lkotlin/collections/LinkedHashMap;", "readColumns", "(Ls2a;Ljava/lang/String;)Ljava/util/LinkedHashMap;", "", "existing", "matchesFinalSchema", "(Ljava/util/Map;Lcom/newleaf/app/android/victor/database/room/Room19TableSpec;)Z", "migrate", "(Ls2a;)V", "Lcom/newleaf/app/android/victor/database/room/VictorDatabaseMigrationStateStore;", "ExistingColumn", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Room19Migration extends nk6 {

    @NotNull
    private final VictorDatabaseMigrationStateStore stateStore;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/database/room/Room19Migration$ExistingColumn;", "", "type", "", "notNull", "", "primaryKey", "<init>", "(Ljava/lang/String;ZZ)V", "getType", "()Ljava/lang/String;", "getNotNull", "()Z", "getPrimaryKey", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ExistingColumn {
        private final boolean notNull;
        private final boolean primaryKey;

        @NotNull
        private final String type;

        public ExistingColumn(@NotNull String str, boolean z, boolean z2) {
            str.getClass();
            this.type = str;
            this.notNull = z;
            this.primaryKey = z2;
        }

        public static /* synthetic */ ExistingColumn copy$default(ExistingColumn existingColumn, String str, boolean z, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = existingColumn.type;
            }
            if ((i2 & 2) != 0) {
                z = existingColumn.notNull;
            }
            if ((i2 & 4) != 0) {
                z2 = existingColumn.primaryKey;
            }
            return existingColumn.copy(str, z, z2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getNotNull() {
            return this.notNull;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getPrimaryKey() {
            return this.primaryKey;
        }

        @NotNull
        public final ExistingColumn copy(@NotNull String type, boolean notNull, boolean primaryKey) {
            type.getClass();
            return new ExistingColumn(type, notNull, primaryKey);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExistingColumn)) {
                return false;
            }
            ExistingColumn existingColumn = (ExistingColumn) other;
            return Intrinsics.b(this.type, existingColumn.type) && this.notNull == existingColumn.notNull && this.primaryKey == existingColumn.primaryKey;
        }

        public final boolean getNotNull() {
            return this.notNull;
        }

        public final boolean getPrimaryKey() {
            return this.primaryKey;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            return Boolean.hashCode(this.primaryKey) + qub.a(this.type.hashCode() * 31, 31, this.notNull);
        }

        @NotNull
        public String toString() {
            String str = this.type;
            boolean z = this.notNull;
            boolean z2 = this.primaryKey;
            StringBuilder sb = new StringBuilder("ExistingColumn(type=");
            sb.append(str);
            sb.append(", notNull=");
            sb.append(z);
            sb.append(", primaryKey=");
            return js1.l(sb, z2, ")");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Room19Migration(int i2, @NotNull VictorDatabaseMigrationStateStore victorDatabaseMigrationStateStore) {
        super(i2, 21);
        victorDatabaseMigrationStateStore.getClass();
        this.stateStore = victorDatabaseMigrationStateStore;
    }

    private final void isolateFailedTable(s2a database, Room19TableSpec spec, int oldVersion, Throwable cause) {
        String strFailedTableName = Room19CopySqlBuilder.INSTANCE.failedTableName(spec.getTableName(), oldVersion);
        String strH = dv9.h("room19_fallback_", Room19TableSpecs.INSTANCE.getAll().indexOf(spec));
        database.S("SAVEPOINT `" + strH + "`");
        try {
            if (tableExists(database, strFailedTableName)) {
                throw new IllegalStateException(("异常表已存在：" + strFailedTableName).toString());
            }
            database.S("ALTER TABLE `" + spec.getTableName() + "` RENAME TO `" + strFailedTableName + "`");
            database.S(spec.getCreateSql());
            StringBuilder sb = new StringBuilder("RELEASE SAVEPOINT `");
            sb.append(strH);
            sb.append("`");
            database.S(sb.toString());
            this.stateStore.recordFailedTable(spec.getTableName(), strFailedTableName, oldVersion, cause);
        } catch (Throwable th) {
            database.S("ROLLBACK TO SAVEPOINT `" + strH + "`");
            database.S("RELEASE SAVEPOINT `" + strH + "`");
            nd3.a(th, cause);
            throw th;
        }
    }

    private final boolean matchesFinalSchema(Map<String, ExistingColumn> existing, Room19TableSpec spec) {
        Set<String> setKeySet = existing.keySet();
        List<Room19ColumnSpec> columns = spec.getColumns();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = columns.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((Room19ColumnSpec) it.next()).getName());
        }
        if (!Intrinsics.b(setKeySet, linkedHashSet)) {
            return false;
        }
        List<Room19ColumnSpec> columns2 = spec.getColumns();
        if ((columns2 instanceof Collection) && columns2.isEmpty()) {
            return true;
        }
        for (Room19ColumnSpec room19ColumnSpec : columns2) {
            ExistingColumn existingColumn = existing.get(room19ColumnSpec.getName());
            if (existingColumn == null) {
                return false;
            }
            boolean zM = StringsKt.M(room19ColumnSpec.getDefinition(), "PRIMARY KEY", false);
            boolean zM2 = StringsKt.M(room19ColumnSpec.getDefinition(), "NOT NULL", false);
            String definition = room19ColumnSpec.getDefinition();
            String upperCase = StringsKt.q0(' ', definition, definition).toUpperCase(Locale.ROOT);
            upperCase.getClass();
            if (!Intrinsics.b(existingColumn.getType(), upperCase) || existingColumn.getPrimaryKey() != zM || existingColumn.getNotNull() != zM2) {
                return false;
            }
        }
        return true;
    }

    private final void normalizeTable(s2a database, Room19TableSpec spec, int oldVersion) {
        if (!tableExists(database, spec.getTableName())) {
            database.S(spec.getCreateSql());
            return;
        }
        LinkedHashMap<String, ExistingColumn> columns = readColumns(database, spec.getTableName());
        if (matchesFinalSchema(columns, spec)) {
            return;
        }
        String strE = do3.e(oldVersion, spec.getTableName(), "__room19_source_v");
        String strH = dv9.h("room19_", Room19TableSpecs.INSTANCE.getAll().indexOf(spec));
        database.S("SAVEPOINT `" + strH + "`");
        try {
            database.S("ALTER TABLE `" + spec.getTableName() + "` RENAME TO `" + strE + "`");
            database.S(spec.getCreateSql());
            Set<String> setKeySet = columns.keySet();
            setKeySet.getClass();
            Room19CopySqlBuilder room19CopySqlBuilder = Room19CopySqlBuilder.INSTANCE;
            Set<String> setMissingRequiredColumns = room19CopySqlBuilder.missingRequiredColumns(spec, setKeySet);
            if (!setMissingRequiredColumns.isEmpty()) {
                throw new IllegalStateException((spec.getTableName() + " 缺少必需列：" + CollectionsKt.U(setMissingRequiredColumns, null, null, null, null, 63)).toString());
            }
            database.S(room19CopySqlBuilder.build(spec, strE, setKeySet));
            database.S("DROP TABLE `" + strE + "`");
            database.S("RELEASE SAVEPOINT `" + strH + "`");
        } catch (Throwable th) {
            database.S("ROLLBACK TO SAVEPOINT `" + strH + "`");
            database.S("RELEASE SAVEPOINT `" + strH + "`");
            isolateFailedTable(database, spec, oldVersion, th);
        }
    }

    private final LinkedHashMap<String, ExistingColumn> readColumns(s2a database, String tableName) {
        LinkedHashMap<String, ExistingColumn> linkedHashMap = new LinkedHashMap<>();
        Cursor cursorR0 = database.r0("PRAGMA table_info(`" + tableName + "`)");
        try {
            Cursor cursor = cursorR0;
            int columnIndexOrThrow = cursor.getColumnIndexOrThrow("name");
            int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("type");
            int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("notnull");
            int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("pk");
            while (cursor.moveToNext()) {
                String string = cursor.getString(columnIndexOrThrow);
                String string2 = cursor.getString(columnIndexOrThrow2);
                string2.getClass();
                String upperCase = string2.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                boolean z = false;
                boolean z2 = cursor.getInt(columnIndexOrThrow3) != 0;
                if (cursor.getInt(columnIndexOrThrow4) != 0) {
                    z = true;
                }
                linkedHashMap.put(string, new ExistingColumn(upperCase, z2, z));
            }
            Unit unit = Unit.a;
            l8c.b(cursorR0, null);
            return linkedHashMap;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l8c.b(cursorR0, th);
                throw th2;
            }
        }
    }

    private final boolean tableExists(s2a database, String tableName) {
        Cursor cursorY = database.y(new String[]{tableName});
        try {
            boolean zMoveToFirst = cursorY.moveToFirst();
            l8c.b(cursorY, null);
            return zMoveToFirst;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l8c.b(cursorY, th);
                throw th2;
            }
        }
    }

    @Override // defpackage.nk6
    public void migrate(@NotNull s2a database) {
        database.getClass();
        Iterator<T> it = Room19TableSpecs.INSTANCE.getAll().iterator();
        while (it.hasNext()) {
            normalizeTable(database, (Room19TableSpec) it.next(), this.startVersion);
        }
    }
}
