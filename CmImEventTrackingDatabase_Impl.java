package com.crazymaple.im.tracking;

import android.content.Context;
import defpackage.d09;
import defpackage.jb1;
import defpackage.n22;
import defpackage.s2a;
import defpackage.t2a;
import defpackage.v2a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class CmImEventTrackingDatabase_Impl extends CmImEventTrackingDatabase {
    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        s2a writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.S("DELETE FROM `cm_im_event_tracking_marker`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.r0("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.u()) {
                writableDatabase.S("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    public final androidx.room.b createInvalidationTracker() {
        return new androidx.room.b(this, new HashMap(0), new HashMap(0), "cm_im_event_tracking_marker");
    }

    @Override // androidx.room.RoomDatabase
    public final v2a createOpenHelper(n22 n22Var) {
        d09 d09Var = new d09(n22Var, new jb1(this, 0), "f98409c0c0ceaeb18cad1eb87130c6e0", "cf165587ac845dde2435e40bb0b0d2d8");
        Context context = n22Var.a;
        context.getClass();
        return n22Var.c.b(new t2a(context, n22Var.b, d09Var, false, false));
    }

    @Override // androidx.room.RoomDatabase
    public final List getAutoMigrations(Map map) {
        return new ArrayList();
    }

    @Override // androidx.room.RoomDatabase
    public final Set getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public final Map getRequiredTypeConverters() {
        return new HashMap();
    }
}
