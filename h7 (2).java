package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.logger.LogTag;
import java.lang.ref.WeakReference;
import java.util.Collections;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class h7 {
    public static h7 a;
    public static WeakReference b;

    public h7(Context context) {
        b = new WeakReference(context);
    }

    public static Unit a(Context context, String str, String str2) {
        td tdVar = fe.b;
        g7 g7VarC = tdVar.a(context).c(str);
        if (g7VarC == null) {
            g7VarC = new g7();
            g7VarC.a = str;
        }
        LogTag logTag = io.adjoe.sdk.internal.o.a;
        g7VarC.d = System.currentTimeMillis();
        g7VarC.f = str2;
        tdVar.a(context).b(Collections.singleton(g7VarC));
        return null;
    }

    public static void a(String str, String str2) {
        Context context = (Context) b.get();
        if (context == null) {
            return;
        }
        g9.a(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.t(context, str2, str, 1));
    }
}
