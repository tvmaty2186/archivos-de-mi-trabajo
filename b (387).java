package com.crazymaple.eventtracking.internal.db;

import defpackage.v10;
import defpackage.wz8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final wz8 a;
    public final RoomDatabaseCoordinatorRegistry.UploadLocks b;
    public int c = 1;

    public b(wz8 wz8Var, RoomDatabaseCoordinatorRegistry.UploadLocks uploadLocks) {
        this.a = wz8Var;
        this.b = uploadLocks;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.a.equals(bVar.a) && this.b == bVar.b && this.c == bVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (this.a.a * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Entry(key=");
        sb.append(this.a);
        sb.append(", locks=");
        sb.append(this.b);
        sb.append(", references=");
        return v10.g(sb, this.c, ')');
    }
}
