package defpackage;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.webReward.EarnRewardWebView;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class kqb {
    public static final Stack a = new Stack();
    public static final Set b = bg9.a("EarnRewardWebFragment");
    public static final ConcurrentHashMap c = new ConcurrentHashMap();

    public static void a(EarnRewardWebView earnRewardWebView) {
        earnRewardWebView.getClass();
        try {
            earnRewardWebView.stopLoading();
            earnRewardWebView.setTag((Object) null);
            earnRewardWebView.setOnTouchListener(null);
            earnRewardWebView.setOnKeyListener(null);
            earnRewardWebView.setOnFocusChangeListener(null);
            ViewParent parent = earnRewardWebView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(earnRewardWebView);
            }
            earnRewardWebView.removeAllViews();
            earnRewardWebView.destroy();
        } catch (Throwable unused) {
            earnRewardWebView.destroy();
        }
    }

    public static EarnRewardWebView b(Context context, oq oqVar) {
        context.getClass();
        Stack stack = a;
        if (!stack.isEmpty()) {
            EarnRewardWebView earnRewardWebView = (EarnRewardWebView) stack.pop();
            if (earnRewardWebView.getContext() instanceof MutableContextWrapper) {
                Context context2 = earnRewardWebView.getContext();
                context2.getClass();
                ((MutableContextWrapper) context2).setBaseContext(context);
            }
            ViewParent parent = earnRewardWebView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(earnRewardWebView);
            }
            return earnRewardWebView;
        }
        try {
            return new EarnRewardWebView(new MutableContextWrapper(context), null, 6, 0);
        } catch (Exception e) {
            e.printStackTrace();
            zy5.a.e("WebViewCacheHolder", "createEarnRewardWebView exception: " + e);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("_err_code", "-99001");
            linkedHashMap.put("_err_info", "createEarnRewardWebView exception: " + e);
            c cVar = lt8.a;
            cVar.getClass();
            cVar.I("m_error_log", "", linkedHashMap);
            if (oqVar != null) {
                oqVar.invoke(e);
            }
            return null;
        }
    }

    public static void c(EarnRewardWebView earnRewardWebView, boolean z) {
        earnRewardWebView.getClass();
        jqb jqbVar = (jqb) c.get(Integer.valueOf(System.identityHashCode(earnRewardWebView)));
        if (jqbVar != null) {
            jqbVar.b = z;
        }
    }

    public static void d(EarnRewardWebView earnRewardWebView) {
        earnRewardWebView.getClass();
        try {
            c.remove(Integer.valueOf(System.identityHashCode(earnRewardWebView)));
            a(earnRewardWebView);
        } catch (Throwable unused) {
        }
    }
}
