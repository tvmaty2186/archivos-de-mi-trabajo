package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.app.Activity;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static boolean a(m mVar) {
        WebView webView;
        m mVar2 = (m) e.a.get();
        if (mVar2 != null && !mVar2.equals(mVar)) {
            return false;
        }
        e.a = new WeakReference(null);
        ViewParent parent = (mVar2 == null || (webView = mVar2.c) == null) ? null : webView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(mVar2.c);
        }
        e.c = null;
        e.f = null;
        e.g = null;
        e.k = null;
        Activity activity = (Activity) e.b.get();
        if (activity != null) {
            activity.finish();
        }
        e.b = new WeakReference(null);
        return true;
    }
}
