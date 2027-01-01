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
public final class ce extends Lambda implements Function0 {
    public final /* synthetic */ fe a;
    public final /* synthetic */ Collection b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce(fe feVar, Collection collection) {
        super(0);
        this.a = feVar;
        this.b = collection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SQLiteDatabase writableDatabase = ((sd) this.a.a.getValue()).getWritableDatabase();
        writableDatabase.beginTransaction();
        for (g7 g7Var : this.b) {
            ContentValues contentValues = new ContentValues(14);
            contentValues.put(CampaignEx.JSON_KEY_PACKAGE_NAME, g7Var.a);
            contentValues.put("install_clicked", Long.valueOf(g7Var.d));
            contentValues.put("installed", Boolean.valueOf(g7Var.e));
            contentValues.put("click_uuid", g7Var.f);
            contentValues.put("view_uuid", g7Var.g);
            contentValues.put("creative_set_uuid", g7Var.f3051h);
            contentValues.put("targeting_group_uuid", g7Var.f3052i);
            contentValues.put(CampaignEx.JSON_KEY_CLICK_URL, g7Var.j);
            contentValues.put("view_url", g7Var.k);
            contentValues.put("campaign_uuid", g7Var.l);
            contentValues.put("usage", Long.valueOf(g7Var.m));
            contentValues.put("last_reward_time", Long.valueOf(g7Var.n));
            contentValues.put("app_name", g7Var.b);
            contentValues.put("installed_at", Long.valueOf(g7Var.o));
            contentValues.put("post_install_reward_coins", Integer.valueOf(g7Var.p));
            contentValues.put("hide_engagement_notif", Boolean.valueOf(g7Var.q));
            contentValues.put("campaign_type", g7Var.c);
            if (writableDatabase.insertWithOnConflict("PartnerApp", null, contentValues, 4) == -1) {
                writableDatabase.update("PartnerApp", contentValues, "package_name = ?", new String[]{g7Var.a});
            }
        }
        writableDatabase.setTransactionSuccessful();
        writableDatabase.endTransaction();
        return Unit.a;
    }
}
