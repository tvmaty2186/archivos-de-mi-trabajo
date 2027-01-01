package com.newleaf.app.android.victor.database.room;

import defpackage.do3;
import defpackage.it8;
import defpackage.jl5;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/database/room/Room19TableSpec;", "", "tableName", "", "columns", "", "Lcom/newleaf/app/android/victor/database/room/Room19ColumnSpec;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTableName", "()Ljava/lang/String;", "getColumns", "()Ljava/util/List;", "createSql", "getCreateSql", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Room19TableSpec {

    @NotNull
    private final List<Room19ColumnSpec> columns;

    @NotNull
    private final String tableName;

    public Room19TableSpec(@NotNull String str, @NotNull List<Room19ColumnSpec> list) {
        str.getClass();
        list.getClass();
        this.tableName = str;
        this.columns = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence _get_createSql_$lambda$0(Room19ColumnSpec room19ColumnSpec) {
        room19ColumnSpec.getClass();
        return do3.j("`", room19ColumnSpec.getName(), "` ", room19ColumnSpec.getDefinition());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Room19TableSpec copy$default(Room19TableSpec room19TableSpec, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = room19TableSpec.tableName;
        }
        if ((i2 & 2) != 0) {
            list = room19TableSpec.columns;
        }
        return room19TableSpec.copy(str, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTableName() {
        return this.tableName;
    }

    @NotNull
    public final List<Room19ColumnSpec> component2() {
        return this.columns;
    }

    @NotNull
    public final Room19TableSpec copy(@NotNull String tableName, @NotNull List<Room19ColumnSpec> columns) {
        tableName.getClass();
        columns.getClass();
        return new Room19TableSpec(tableName, columns);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Room19TableSpec)) {
            return false;
        }
        Room19TableSpec room19TableSpec = (Room19TableSpec) other;
        return Intrinsics.b(this.tableName, room19TableSpec.tableName) && Intrinsics.b(this.columns, room19TableSpec.columns);
    }

    @NotNull
    public final List<Room19ColumnSpec> getColumns() {
        return this.columns;
    }

    @NotNull
    public final String getCreateSql() {
        return jl5.i("CREATE TABLE IF NOT EXISTS `", this.tableName, "` (", CollectionsKt.U(this.columns, null, null, null, new it8(8), 31), ")");
    }

    @NotNull
    public final String getTableName() {
        return this.tableName;
    }

    public int hashCode() {
        return this.columns.hashCode() + (this.tableName.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "Room19TableSpec(tableName=" + this.tableName + ", columns=" + this.columns + ")";
    }
}
