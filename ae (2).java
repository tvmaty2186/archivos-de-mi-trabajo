package io.adjoe.core.net;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ae extends Lambda implements Function0 {
    public final /* synthetic */ fe a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ae(fe feVar, String str, String str2) {
        super(0);
        this.a = feVar;
        this.b = str;
        this.c = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SQLiteDatabase writableDatabase = ((sd) this.a.a.getValue()).getWritableDatabase();
        ContentValues contentValues = new ContentValues(2);
        contentValues.put(CampaignEx.JSON_KEY_PACKAGE_NAME, this.b);
        contentValues.put(InAppPurchaseMetaData.KEY_SIGNATURE, this.c);
        writableDatabase.getClass();
        String str = this.b;
        writableDatabase.beginTransaction();
        try {
            if (writableDatabase.insertWithOnConflict("AppSignature", null, contentValues, 4) == -1) {
                writableDatabase.update("AppSignature", contentValues, "package_name = ?", new String[]{str});
            }
            Unit unit = Unit.a;
            writableDatabase.setTransactionSuccessful();
            return unit;
        } finally {
            writableDatabase.endTransaction();
        }
    }
}
