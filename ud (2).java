package io.adjoe.core.net;

import android.database.sqlite.SQLiteDatabase;
import io.adjoe.logger.JoeLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ud extends Lambda implements Function0 {
    public final /* synthetic */ fe a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud(fe feVar) {
        super(0);
        this.a = feVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SQLiteDatabase writableDatabase = ((sd) this.a.a.getValue()).getWritableDatabase();
        writableDatabase.beginTransaction();
        int iDelete = writableDatabase.delete("AppActivityLog", null, null);
        JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Deleted records from app activity log");
        logTrace.withTag(fe.c);
        logTrace.withData("count", Integer.valueOf(iDelete));
        logTrace.withData("table", "AppActivityLog");
        logTrace.log();
        writableDatabase.setTransactionSuccessful();
        writableDatabase.endTransaction();
        return Unit.a;
    }
}
