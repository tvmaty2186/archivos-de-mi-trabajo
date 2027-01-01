package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers;

import androidx.core.app.NotificationCompat;
import com.moloco.sdk.internal.MolocoLogger;
import defpackage.bg9;
import defpackage.e94;
import defpackage.ki1;
import defpackage.uq1;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.b0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a {
    public final uq1 a;
    public final b0 b;
    public final b0 c;

    public h(uq1 uq1Var) {
        this.a = uq1Var;
        b0 b0VarD = e94.d(0, 0, null, 7);
        this.b = b0VarD;
        this.c = b0VarD;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a
    public final void a(JSONObject jSONObject) throws JSONException {
        i.a aVar;
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.debug$default(molocoLogger, "PlayListItemDisplayingEventHandler", jSONObject + " displaying.", false, 4, null);
        if (!Intrinsics.b(jSONObject.getString(NotificationCompat.CATEGORY_EVENT), CollectionsKt.O(bg9.a("playlistItemDisplaying")))) {
            MolocoLogger.debug$default(molocoLogger, "PlayListItemDisplayingEventHandler", "Event not supported: " + jSONObject.getString(NotificationCompat.CATEGORY_EVENT), false, 4, null);
            return;
        }
        String string = jSONObject.getString("creativeType");
        g gVar = i.a.b;
        string.getClass();
        gVar.getClass();
        i.a[] aVarArrValues = i.a.values();
        int length = aVarArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                aVar = null;
                break;
            }
            i.a aVar2 = aVarArrValues[i2];
            if (Intrinsics.b(aVar2.c(), string)) {
                aVar = aVar2;
                break;
            }
            i2++;
        }
        MolocoLogger.debug$default(molocoLogger, "PlayListItemDisplayingEventHandler", aVar + " displaying.", false, 4, null);
        if (aVar != null) {
            ki1.C(this.a, null, null, new i.b(this, aVar, null), 3);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a
    public final String b() {
        return "PlayListItemDisplayingEventHandler";
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a
    public final Set a() {
        return bg9.a("playlistItemDisplaying");
    }
}
