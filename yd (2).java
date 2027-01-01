package io.adjoe.core.net;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class yd extends Lambda implements Function0 {
    public final /* synthetic */ fe a;
    public final /* synthetic */ Collection b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd(fe feVar, Collection collection) {
        super(0);
        this.a = feVar;
        this.b = collection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SQLiteDatabase writableDatabase = ((sd) this.a.a.getValue()).getWritableDatabase();
        writableDatabase.beginTransaction();
        for (h0 h0Var : this.b) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(CampaignEx.JSON_KEY_PACKAGE_NAME, h0Var.a);
            contentValues.put("installed_at", Long.valueOf(h0Var.b));
            contentValues.put("flags", Integer.valueOf(h0Var.c));
            contentValues.put("seconds_sum", Long.valueOf(h0Var.d));
            if (writableDatabase.insertWithOnConflict("AppList", null, contentValues, 4) == -1) {
                writableDatabase.update("AppList", contentValues, "package_name = ?", new String[]{h0Var.a});
            }
        }
        writableDatabase.setTransactionSuccessful();
        writableDatabase.endTransaction();
        return Unit.a;
    }
}
