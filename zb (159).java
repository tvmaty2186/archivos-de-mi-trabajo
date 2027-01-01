package com.bytedance.sdk.component.utils;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.view.View;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb {
    private static ycx ycx;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        ExecutorService sya();

        boolean ycx();

        boolean zb();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.zb$zb, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface InterfaceC0077zb {
        void ycx();

        void ycx(Throwable th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean sya(Context context, Intent intent, InterfaceC0077zb interfaceC0077zb) {
        if (context != null && intent != null) {
            try {
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                context.startActivity(intent);
                if (interfaceC0077zb == null) {
                    return true;
                }
                interfaceC0077zb.ycx();
                return true;
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "eu05nBW1fd61Xt5R", "X+EegQKufeaDXt5LhQW5", 67);
                if (interfaceC0077zb != null) {
                    interfaceC0077zb.ycx(th);
                }
            }
        }
        return false;
    }

    public static Activity ycx(View view) {
        View viewFindViewById;
        Context context;
        if (view == null) {
            return null;
        }
        Context context2 = view.getContext();
        if (context2 instanceof Activity) {
            return (Activity) context2;
        }
        View rootView = view.getRootView();
        if (rootView == null || (viewFindViewById = rootView.findViewById(R.id.content)) == null || (context = viewFindViewById.getContext()) == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (baseContext instanceof Activity) {
                return (Activity) baseContext;
            }
        }
        return null;
    }

    public static void ycx(final Context context, final Intent intent, final InterfaceC0077zb interfaceC0077zb) {
        ExecutorService executorServiceSya;
        ycx ycxVar = ycx;
        if (ycxVar != null && ycxVar.zb() && (executorServiceSya = ycx.sya()) != null) {
            executorServiceSya.execute(new Runnable() { // from class: com.bytedance.sdk.component.utils.zb.1
                @Override // java.lang.Runnable
                public void run() {
                    zb.sya(context, intent, interfaceC0077zb);
                }
            });
        } else {
            sya(context, intent, interfaceC0077zb);
        }
    }

    public static boolean ycx(final Context context, final Intent intent, final InterfaceC0077zb interfaceC0077zb, boolean z) {
        ycx ycxVar;
        ExecutorService executorServiceSya;
        if (z && (ycxVar = ycx) != null && ycxVar.ycx() && (executorServiceSya = ycx.sya()) != null) {
            executorServiceSya.execute(new Runnable() { // from class: com.bytedance.sdk.component.utils.zb.2
                @Override // java.lang.Runnable
                public void run() {
                    zb.sya(context, intent, interfaceC0077zb);
                }
            });
            return true;
        }
        return sya(context, intent, interfaceC0077zb);
    }

    public static void ycx(ycx ycxVar) {
        ycx = ycxVar;
    }

    public static boolean ycx(Activity activity) {
        return activity == null || activity.isFinishing() || activity.isDestroyed();
    }
}
