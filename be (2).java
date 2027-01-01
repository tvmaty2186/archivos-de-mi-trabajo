package io.adjoe.core.net;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class be extends Lambda implements Function0 {
    public final /* synthetic */ fe a;
    public final /* synthetic */ HashMap b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be(fe feVar, HashMap map) {
        super(0);
        this.a = feVar;
        this.b = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SQLiteDatabase writableDatabase = ((sd) this.a.a.getValue()).getWritableDatabase();
        for (Map.Entry entry : this.b.entrySet()) {
            ContentValues contentValues = new ContentValues(2);
            contentValues.put(CampaignEx.JSON_KEY_PACKAGE_NAME, (String) entry.getKey());
            contentValues.put("image_data", (byte[]) entry.getValue());
            writableDatabase.beginTransaction();
            if (writableDatabase.insertWithOnConflict("PartnerAppIcon", null, contentValues, 4) == -1) {
                writableDatabase.update("PartnerAppIcon", contentValues, "package_name = ?", new String[]{entry.getKey()});
            }
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
        }
        return Unit.a;
    }
}
