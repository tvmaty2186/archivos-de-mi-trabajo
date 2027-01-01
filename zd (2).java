package io.adjoe.core.net;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.applovin.sdk.AppLovinEventParameters;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class zd extends Lambda implements Function0 {
    public final /* synthetic */ fe a;
    public final /* synthetic */ List b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zd(fe feVar, List list) {
        super(0);
        this.a = feVar;
        this.b = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SQLiteDatabase writableDatabase = ((sd) this.a.a.getValue()).getWritableDatabase();
        writableDatabase.beginTransaction();
        for (c0 c0Var : this.b) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(CampaignEx.JSON_KEY_PACKAGE_NAME, c0Var.a);
            contentValues.put("start", Long.valueOf(c0Var.b));
            contentValues.put("stop", Long.valueOf(c0Var.c));
            contentValues.put("is_partner_app", Boolean.valueOf(c0Var.d));
            contentValues.put("is_sending", Boolean.valueOf(c0Var.e));
            contentValues.put(AppLovinEventParameters.CHECKOUT_TRANSACTION_IDENTIFIER, c0Var.f);
            contentValues.put("updated_at", Long.valueOf(c0Var.g));
            if (writableDatabase.insertWithOnConflict("AppActivityLog", null, contentValues, 4) == -1) {
                writableDatabase.update("AppActivityLog", contentValues, "package_name = ? AND start = ?", new String[]{c0Var.a, String.valueOf(c0Var.b)});
            }
        }
        writableDatabase.setTransactionSuccessful();
        writableDatabase.endTransaction();
        return Unit.a;
    }
}
