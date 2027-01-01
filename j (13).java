package io.adjoe.sdk.internal;

import android.content.Context;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.vc;
import io.adjoe.core.net.a9;
import io.adjoe.core.net.ad;
import io.adjoe.core.net.c9;
import io.adjoe.core.net.cf;
import io.adjoe.core.net.d1;
import io.adjoe.core.net.d6;
import io.adjoe.core.net.d9;
import io.adjoe.core.net.e7;
import io.adjoe.core.net.f7;
import io.adjoe.core.net.g9;
import io.adjoe.core.net.ic;
import io.adjoe.core.net.jc;
import io.adjoe.core.net.k6;
import io.adjoe.core.net.kc;
import io.adjoe.core.net.lc;
import io.adjoe.core.net.q5;
import io.adjoe.core.net.r5;
import io.adjoe.core.net.xc;
import io.adjoe.core.net.z3;
import io.adjoe.core.net.z4;
import io.adjoe.internal.InitType;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.protection.AdjoeProtectionLibrary;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.custom.PlaytimeCampaignListener;
import io.adjoe.sdk.custom.PlaytimeCampaignResponseError;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class j implements ic {
    public final a9 a = new a9(true);
    public final HashMap b = new HashMap();
    public final k6 c = new k6();
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final Lazy e = kotlin.a.b(kc.a);
    public final Lazy f = kotlin.a.b(ad.a);
    public final Lazy g = kotlin.a.b(lc.a);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f3100h = kotlin.a.b(xc.a);

    public static void a(Context context, PlaytimeOptions playtimeOptions, jc jcVar, Function0 function0) {
        cf cfVar = (cf) z3.Z.getValue();
        Boolean bool = (Boolean) cfVar.a("i", Boolean.TYPE, Boolean.FALSE);
        if (bool != null ? bool.booleanValue() : false) {
            function0.invoke();
            return;
        }
        cfVar.a("i", Boolean.TRUE);
        LogTag logTag = o.a;
        cfVar.a("j", o.a(System.currentTimeMillis()));
        Playtime playtime = Playtime.INSTANCE;
        cfVar.a(CampaignEx.JSON_KEY_AD_K, 40502200);
        AdjoeProtectionLibrary.setTosAccepted(context, true);
        g9.a().execute(new vc((Object) context, (Object) playtimeOptions, function0, (Object) jcVar, (Object) cfVar, 11));
    }

    public final void a(String str) {
        str.getClass();
        JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info(str);
        logInfo.withTag(f7.b);
        logInfo.log();
    }

    public static final void a(Context context, PlaytimeOptions playtimeOptions, Function0 function0, PlaytimeCampaignListener playtimeCampaignListener, cf cfVar) {
        Context context2;
        context.getClass();
        playtimeOptions.getClass();
        function0.getClass();
        playtimeCampaignListener.getClass();
        cfVar.getClass();
        try {
            try {
                context2 = context;
                try {
                    z3.b().a(context2, playtimeOptions, true, false, InitType.IMPLICIT);
                    o.a(context2, false);
                    function0.invoke();
                } catch (Exception e) {
                    e = e;
                    Exception exc = e;
                    cfVar.a("i", Boolean.FALSE);
                    AdjoeProtectionLibrary.setTosAccepted(context2, false);
                    playtimeCampaignListener.onCampaignsReceivedError(new PlaytimeCampaignResponseError(exc));
                }
            } catch (Exception e2) {
                e = e2;
                context2 = context;
            }
        } catch (d1 e3) {
            if (e3.a != 406) {
                playtimeCampaignListener.onCampaignsReceivedError(new PlaytimeCampaignResponseError(e3));
            } else {
                function0.invoke();
            }
        }
    }

    public final void a() {
        if (d6.b.get() && this.d.compareAndSet(false, true)) {
            try {
                ((z4) z3.G.getValue()).a(z3.a(), new c9("first_impression", d9.USER), new r5(q5.STUDIO));
            } catch (Exception unused) {
            }
        }
    }
}
