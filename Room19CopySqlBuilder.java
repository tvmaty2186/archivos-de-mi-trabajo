package com.newleaf.app.android.victor.database.room;

import defpackage.dv9;
import defpackage.et6;
import defpackage.it8;
import defpackage.v10;
import defpackage.yz0;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J$\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u0016\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0010"}, d2 = {"Lcom/newleaf/app/android/victor/database/room/Room19CopySqlBuilder;", "", "<init>", "()V", "missingRequiredColumns", "", "", "spec", "Lcom/newleaf/app/android/victor/database/room/Room19TableSpec;", "sourceColumns", "build", "sourceTable", "failedTableName", "tableName", "oldVersion", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Room19CopySqlBuilder {

    @NotNull
    public static final Room19CopySqlBuilder INSTANCE = new Room19CopySqlBuilder();

    private Room19CopySqlBuilder() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence build$lambda$0(Room19ColumnSpec room19ColumnSpec) {
        room19ColumnSpec.getClass();
        return yz0.h("`", room19ColumnSpec.getName(), "`");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence build$lambda$1(Set set, Room19ColumnSpec room19ColumnSpec) {
        room19ColumnSpec.getClass();
        if (set.contains(room19ColumnSpec.getName())) {
            return yz0.h("`", room19ColumnSpec.getName(), "`");
        }
        String missingExpression = room19ColumnSpec.getMissingExpression();
        if (missingExpression != null) {
            return missingExpression;
        }
        zg0.p("Required value was null.");
        return null;
    }

    @NotNull
    public final String build(@NotNull Room19TableSpec spec, @NotNull String sourceTable, @NotNull Set<String> sourceColumns) {
        spec.getClass();
        sourceTable.getClass();
        sourceColumns.getClass();
        if (!missingRequiredColumns(spec, sourceColumns).isEmpty()) {
            zg0.p("Failed requirement.");
            return null;
        }
        String strU = CollectionsKt.U(spec.getColumns(), null, null, null, new it8(7), 31);
        return v10.j(dv9.o("INSERT OR ABORT INTO `", spec.getTableName(), "` (", strU, ") SELECT "), CollectionsKt.U(spec.getColumns(), null, null, null, new et6(3, sourceColumns), 31), " FROM `", sourceTable, "`");
    }

    @NotNull
    public final String failedTableName(@NotNull String tableName, int oldVersion) {
        tableName.getClass();
        return tableName + "__legacy_failed_v" + oldVersion;
    }

    @NotNull
    public final Set<String> missingRequiredColumns(@NotNull Room19TableSpec spec, @NotNull Set<String> sourceColumns) {
        spec.getClass();
        sourceColumns.getClass();
        List<Room19ColumnSpec> columns = spec.getColumns();
        ArrayList arrayList = new ArrayList();
        for (Object obj : columns) {
            Room19ColumnSpec room19ColumnSpec = (Room19ColumnSpec) obj;
            if (room19ColumnSpec.getRequiredFromLegacy() && !sourceColumns.contains(room19ColumnSpec.getName())) {
                arrayList.add(obj);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            linkedHashSet.add(((Room19ColumnSpec) obj2).getName());
        }
        return linkedHashSet;
    }
}
