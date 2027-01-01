package com.newleaf.app.android.victor.database.room;

import defpackage.dv9;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/database/room/Room19ColumnSpec;", "", "name", "", "definition", "missingExpression", "requiredFromLegacy", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getName", "()Ljava/lang/String;", "getDefinition", "getMissingExpression", "getRequiredFromLegacy", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Room19ColumnSpec {

    @NotNull
    private final String definition;

    @Nullable
    private final String missingExpression;

    @NotNull
    private final String name;
    private final boolean requiredFromLegacy;

    public Room19ColumnSpec(@NotNull String str, @NotNull String str2, @Nullable String str3, boolean z) {
        str.getClass();
        str2.getClass();
        this.name = str;
        this.definition = str2;
        this.missingExpression = str3;
        this.requiredFromLegacy = z;
    }

    public static /* synthetic */ Room19ColumnSpec copy$default(Room19ColumnSpec room19ColumnSpec, String str, String str2, String str3, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = room19ColumnSpec.name;
        }
        if ((i2 & 2) != 0) {
            str2 = room19ColumnSpec.definition;
        }
        if ((i2 & 4) != 0) {
            str3 = room19ColumnSpec.missingExpression;
        }
        if ((i2 & 8) != 0) {
            z = room19ColumnSpec.requiredFromLegacy;
        }
        return room19ColumnSpec.copy(str, str2, str3, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDefinition() {
        return this.definition;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMissingExpression() {
        return this.missingExpression;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getRequiredFromLegacy() {
        return this.requiredFromLegacy;
    }

    @NotNull
    public final Room19ColumnSpec copy(@NotNull String name, @NotNull String definition, @Nullable String missingExpression, boolean requiredFromLegacy) {
        name.getClass();
        definition.getClass();
        return new Room19ColumnSpec(name, definition, missingExpression, requiredFromLegacy);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Room19ColumnSpec)) {
            return false;
        }
        Room19ColumnSpec room19ColumnSpec = (Room19ColumnSpec) other;
        return Intrinsics.b(this.name, room19ColumnSpec.name) && Intrinsics.b(this.definition, room19ColumnSpec.definition) && Intrinsics.b(this.missingExpression, room19ColumnSpec.missingExpression) && this.requiredFromLegacy == room19ColumnSpec.requiredFromLegacy;
    }

    @NotNull
    public final String getDefinition() {
        return this.definition;
    }

    @Nullable
    public final String getMissingExpression() {
        return this.missingExpression;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final boolean getRequiredFromLegacy() {
        return this.requiredFromLegacy;
    }

    public int hashCode() {
        int iD = y02.d(this.name.hashCode() * 31, 31, this.definition);
        String str = this.missingExpression;
        return Boolean.hashCode(this.requiredFromLegacy) + ((iD + (str == null ? 0 : str.hashCode())) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.name;
        String str2 = this.definition;
        String str3 = this.missingExpression;
        boolean z = this.requiredFromLegacy;
        StringBuilder sbO = dv9.o("Room19ColumnSpec(name=", str, ", definition=", str2, ", missingExpression=");
        sbO.append(str3);
        sbO.append(", requiredFromLegacy=");
        sbO.append(z);
        sbO.append(")");
        return sbO.toString();
    }

    public /* synthetic */ Room19ColumnSpec(String str, String str2, String str3, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? false : z);
    }
}
