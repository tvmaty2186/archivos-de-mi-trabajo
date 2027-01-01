package io.adjoe.core.net;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.applovin.sdk.AppLovinEventTypes;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class de extends Lambda implements Function0 {
    public final /* synthetic */ fe a;
    public final /* synthetic */ ArrayList b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de(fe feVar, ArrayList arrayList) {
        super(0);
        this.a = feVar;
        this.b = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SQLiteDatabase writableDatabase = ((sd) this.a.a.getValue()).getWritableDatabase();
        writableDatabase.beginTransaction();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            gd gdVar = (gd) obj;
            ContentValues contentValues = new ContentValues();
            contentValues.put(AppLovinEventTypes.USER_COMPLETED_LEVEL, Integer.valueOf(gdVar.a));
            contentValues.put(CampaignEx.JSON_KEY_PACKAGE_NAME, gdVar.b);
            contentValues.put("seconds", Long.valueOf(gdVar.c));
            contentValues.put("value", Long.valueOf(gdVar.d));
            contentValues.put("currency", gdVar.e);
            if (writableDatabase.insertWithOnConflict("RewardLevel", null, contentValues, 4) == -1) {
                String str = gdVar.b;
                str.getClass();
                writableDatabase.update("RewardLevel", contentValues, "package_name = ? AND level = ?", new String[]{str, String.valueOf(gdVar.a)});
            }
        }
        writableDatabase.setTransactionSuccessful();
        writableDatabase.endTransaction();
        return Unit.a;
    }
}
