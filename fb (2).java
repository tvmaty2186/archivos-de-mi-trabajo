package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.studio.PlaytimeExecuteEngagementListener;
import io.adjoe.sdk.studio.PlaytimeStudio;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class fb extends Lambda implements Function0 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ PlaytimeExecuteEngagementListener d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb(Context context, String str, String str2, PlaytimeExecuteEngagementListener playtimeExecuteEngagementListener) {
        super(0);
        this.a = context;
        this.b = str;
        this.c = str2;
        this.d = playtimeExecuteEngagementListener;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object obj;
        io.adjoe.sdk.internal.j jVar = PlaytimeStudio.a;
        Context context = this.a;
        String str = this.b;
        String str2 = this.c;
        PlaytimeExecuteEngagementListener playtimeExecuteEngagementListener = this.d;
        jVar.getClass();
        context.getClass();
        str.getClass();
        str2.getClass();
        playtimeExecuteEngagementListener.getClass();
        jVar.a();
        l5 l5Var = (l5) jVar.g.getValue();
        l5Var.getClass();
        context.getClass();
        str.getClass();
        str2.getClass();
        playtimeExecuteEngagementListener.getClass();
        synchronized (l5Var) {
            try {
                ArrayList arrayList = l5Var.e;
                int size = arrayList.size();
                int i2 = 0;
                do {
                    if (i2 >= size) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i2);
                    i2++;
                } while (!Intrinsics.b((String) obj, str));
                if (obj != null) {
                    JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("There is a ongoing executeEngagement method for this campaign");
                    logDebug.withData(new Pair("appID", str));
                    logDebug.withTag(f7.z);
                    logDebug.log();
                    playtimeExecuteEngagementListener.onAlreadyEngaging();
                } else {
                    JoeLogger.Log logDebug2 = ((JoeLogger) e7.a.getValue()).debug("Adding appID to in progress");
                    logDebug2.withData(new Pair("appID", str));
                    logDebug2.withTag(f7.z);
                    logDebug2.log();
                    l5Var.e.add(str);
                    f5 f5Var = new f5(l5Var, context, str2, playtimeExecuteEngagementListener, str);
                    g5 g5Var = new g5(playtimeExecuteEngagementListener, l5Var, str);
                    if (l5Var.c.a(str)) {
                        g5Var.invoke();
                    } else {
                        f5Var.invoke();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Unit.a;
    }
}
