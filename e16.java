package defpackage;

import android.R;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a;
import androidx.fragment.app.w;
import com.crazymaple.common.base.AppConfig;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.base.mvvm.CommonActivity;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.lottery.LotteryFloatingView;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e16 {
    public static boolean b = false;
    public static String c = "";
    public static boolean e;
    public static String f;
    public static String g;
    public static long j;
    public static final e16 a = new e16();
    public static final LinkedHashSet d = new LinkedHashSet();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static float f2654h = 64.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static float f2655i = 68.0f;
    public static WeakReference k = new WeakReference(null);
    public static final LinkedHashMap l = new LinkedHashMap();
    public static final WeakHashMap m = new WeakHashMap();
    public static final zv4 n = new zv4(1);

    public static void c() {
        LinkedHashMap linkedHashMap = l;
        List listQ0 = CollectionsKt.q0(linkedHashMap.values());
        linkedHashMap.clear();
        Iterator it = listQ0.iterator();
        while (it.hasNext()) {
            ((LotteryFloatingView) it.next()).p();
        }
    }

    public static void d(boolean z) {
        String str;
        if (z && (str = g) != null) {
            d.add(str);
        }
        f = null;
        g = null;
        j++;
        c();
    }

    public static void e() {
        i();
        Activity activity = (Activity) k.get();
        if (activity == null) {
            activity = os6.a.c;
        }
        h("gashapon_status");
        if (activity instanceof EpisodePlayerActivity) {
            EpisodePlayerActivity episodePlayerActivity = (EpisodePlayerActivity) activity;
            if (episodePlayerActivity.isFinishing() || episodePlayerActivity.isDestroyed()) {
                return;
            }
            for (EpisodeEntity episodeEntity : ((h) episodePlayerActivity.D()).P()) {
                String book_id = episodeEntity.getBook_id();
                PlayletEntity playletEntity = ((h) episodePlayerActivity.D()).E;
                if (Intrinsics.b(book_id, playletEntity != null ? playletEntity.getBook_id() : null)) {
                    String chapter_id = episodeEntity.getChapter_id();
                    EpisodeEntity episodeEntity2 = ((h) episodePlayerActivity.D()).F;
                    if (!Intrinsics.b(chapter_id, episodeEntity2 != null ? episodeEntity2.getChapter_id() : null) && episodeEntity.getViewType() == 0 && episodeEntity.getIs_lock() == 1) {
                        episodeEntity.setRealServiceData(false);
                    }
                }
            }
            ((h) episodePlayerActivity.D()).t0();
        }
    }

    public static void f(Activity activity) {
        w supportFragmentManager;
        WebPageParams webPageParams;
        activity.getClass();
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null || supportFragmentManager.J) {
            return;
        }
        List listF = supportFragmentManager.c.f();
        listF.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF) {
            if (obj instanceof WebFragment2) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            WebFragment2 webFragment2 = (WebFragment2) obj2;
            if (webFragment2.s == null) {
                Bundle arguments = webFragment2.getArguments();
                if (Intrinsics.b((arguments == null || (webPageParams = (WebPageParams) arguments.getParcelable(CommonWebViewConfigKt.WEBPAGE_CONFIG)) == null) ? null : webPageParams.getTag(), "LotteryFloatingView")) {
                    arrayList2.add(obj2);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        a aVar = new a(supportFragmentManager);
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            aVar.k((WebFragment2) obj3);
        }
        aVar.f(true);
    }

    public static boolean g() {
        i();
        if (xxa.a.I() != 1) {
            return false;
        }
        if (f != null) {
            h("vip_valid");
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0029  */
    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0061  */
    /* JADX WARN: Code duplicated, block: B:41:0x004b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x006c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:? A[LOOP:1: B:29:0x005b->B:49:?, LOOP_END, SYNTHETIC] */
    public static void h(String str) {
        Iterator it;
        Object next;
        LotteryFloatingView lotteryFloatingView;
        LotteryFloatingView lotteryFloatingView2;
        if (f == null) {
            return;
        }
        Activity activity = (Activity) k.get();
        Object obj = null;
        LinkedHashMap linkedHashMap = l;
        if (activity == null || (lotteryFloatingView = (LotteryFloatingView) linkedHashMap.get(activity)) == null) {
            it = linkedHashMap.values().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                lotteryFloatingView2 = (LotteryFloatingView) next;
                if (!lotteryFloatingView2.S && lotteryFloatingView2.getVisibility() == 0) {
                    break;
                }
            }
            lotteryFloatingView = (LotteryFloatingView) next;
            if (lotteryFloatingView == null) {
                for (Object obj2 : linkedHashMap.values()) {
                    if (((LotteryFloatingView) obj2).S) {
                        obj = obj2;
                        break;
                    }
                }
                lotteryFloatingView = (LotteryFloatingView) obj;
            }
        } else {
            if (!lotteryFloatingView.S || lotteryFloatingView.getVisibility() != 0) {
                lotteryFloatingView = null;
            }
            if (lotteryFloatingView == null) {
                it = linkedHashMap.values().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        lotteryFloatingView2 = (LotteryFloatingView) next;
                        if (!lotteryFloatingView2.S) {
                        }
                    }
                }
                lotteryFloatingView = (LotteryFloatingView) next;
                if (lotteryFloatingView == null) {
                    while (r0.hasNext()) {
                        if (((LotteryFloatingView) obj2).S) {
                            obj = obj2;
                            break;
                        }
                    }
                    lotteryFloatingView = (LotteryFloatingView) obj;
                }
            }
        }
        if (lotteryFloatingView == null) {
            d(false);
        } else {
            hd1.v(linkedHashMap.entrySet(), new d16(lotteryFloatingView, 0));
            lotteryFloatingView.r(str);
        }
    }

    public static void i() {
        String str = c;
        l lVar = xxa.a;
        if (Intrinsics.b(str, lVar.A())) {
            return;
        }
        d(false);
        c = lVar.A();
        d.clear();
        e = false;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0037  */
    /* JADX WARN: Code duplicated, block: B:27:0x0043  */
    /* JADX WARN: Code duplicated, block: B:42:0x006e  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0019 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void a(String str, String str2, Float f2, Float f3) {
        Object objH;
        float fFloatValue;
        float fFloatValue2;
        if (e || g()) {
            return;
        }
        if (str2 == null) {
            try {
                px8 px8Var = Result.Companion;
                objH = Result.m806constructorimpl(Uri.parse(str).getQueryParameter("draw_id"));
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            if (Result.m812isFailureimpl(objH)) {
                objH = null;
            }
            str2 = (String) objH;
            if (str2 != null || StringsKt.V(str2)) {
                str2 = null;
            }
        } else {
            if (StringsKt.V(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                px8 px8Var3 = Result.Companion;
                objH = Result.m806constructorimpl(Uri.parse(str).getQueryParameter("draw_id"));
                if (Result.m812isFailureimpl(objH)) {
                    objH = null;
                }
                str2 = (String) objH;
                if (str2 != null) {
                    str2 = null;
                } else {
                    str2 = null;
                }
            }
        }
        if (str2 == null || !d.contains(str2)) {
            if (f2 != null) {
                float fFloatValue3 = f2.floatValue();
                if (Math.abs(fFloatValue3) > Float.MAX_VALUE || fFloatValue3 <= 0.0f) {
                    f2 = null;
                }
                if (f2 != null) {
                    fFloatValue = f2.floatValue();
                } else {
                    fFloatValue = 64.0f;
                }
            } else {
                fFloatValue = 64.0f;
            }
            f2654h = fFloatValue;
            if (f3 != null) {
                float fFloatValue4 = f3.floatValue();
                if (Math.abs(fFloatValue4) > Float.MAX_VALUE || fFloatValue4 <= 0.0f) {
                    f3 = null;
                }
                if (f3 != null) {
                    fFloatValue2 = f3.floatValue();
                } else {
                    fFloatValue2 = 68.0f;
                }
            } else {
                fFloatValue2 = 68.0f;
            }
            f2655i = fFloatValue2;
            if (!Intrinsics.b(g, str2) || !Intrinsics.b(f, str)) {
                c();
                f = str;
                g = str2;
                j++;
                j();
                return;
            }
            for (LotteryFloatingView lotteryFloatingView : l.values()) {
                float f4 = f2654h;
                float f5 = f2655i;
                if (!lotteryFloatingView.M && (lotteryFloatingView.A != f4 || lotteryFloatingView.B != f5)) {
                    lotteryFloatingView.A = f4;
                    lotteryFloatingView.B = f5;
                    ViewGroup.LayoutParams layoutParams = lotteryFloatingView.getLayoutParams();
                    layoutParams.width = lotteryFloatingView.e(f4 + 8.0f);
                    layoutParams.height = lotteryFloatingView.e(f5 + 20.0f);
                    lotteryFloatingView.setLayoutParams(layoutParams);
                }
            }
            j();
        }
    }

    public final void b(Activity activity) {
        activity.getClass();
        f(activity);
        if (!b) {
            b = true;
            c = xxa.a.A();
            activity.getApplication().registerActivityLifecycleCallbacks(n);
            LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).observeForever(new fr5(1));
            LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGOUT_SUCCESS).observeForever(new fr5(2));
            LiveEventBus.get(EventBusConfigKt.UPDATE_USER_ACCOUNT).observeForever(new fr5(3));
            LiveEventBus.get(EventBusConfigKt.EVENT_USER_INFO_UPDATE).observeForever(new fr5(4));
            LiveEventBus.get(EventBusConfigKt.EVENT_VIP_SUBSCRIBE_SUCCESS).observeForever(new fr5(5));
        }
        i();
        if (k.get() == null || os6.a.c == activity) {
            k = new WeakReference(activity);
        }
        j();
    }

    public final void j() {
        boolean z;
        Activity activity = (Activity) k.get();
        int i2 = 0;
        if (activity instanceof MainActivity) {
            MainActivity mainActivity = (MainActivity) activity;
            Fragment fragmentD = mainActivity.getSupportFragmentManager().D(AppConfig.TAG);
            if (fragmentD != null && fragmentD.isResumed()) {
                MainFragment mainFragment = mainActivity.A;
                if ((mainFragment != null ? mainFragment.F() : null) != TabType.HOME) {
                    MainFragment mainFragment2 = mainActivity.A;
                    if ((mainFragment2 != null ? mainFragment2.F() : null) == TabType.LIBRARY) {
                    }
                }
            }
        } else {
            z = (activity instanceof EpisodePlayerActivity) && !Intrinsics.b(m.get(activity), Boolean.TRUE);
        }
        boolean z2 = e;
        LinkedHashMap linkedHashMap = l;
        if (!z2) {
            Collection collectionValues = linkedHashMap.values();
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator it = collectionValues.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((LotteryFloatingView) it.next()).getCloseRequestSent()) {
                        }
                    }
                }
            }
            if (g()) {
                return;
            }
            Iterator it2 = linkedHashMap.values().iterator();
            while (it2.hasNext()) {
                ((LotteryFloatingView) it2.next()).setVisibility(8);
            }
            String str = f;
            if (str == null || activity == null || activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            if ((activity instanceof MainActivity) || (activity instanceof EpisodePlayerActivity)) {
                LotteryFloatingView lotteryFloatingView = (LotteryFloatingView) linkedHashMap.get(activity);
                int i3 = 4;
                if (lotteryFloatingView == null) {
                    FrameLayout frameLayout = (FrameLayout) ((CommonActivity) activity).findViewById(R.id.content);
                    if (frameLayout == null) {
                        return;
                    }
                    long j2 = j;
                    lotteryFloatingView = new LotteryFloatingView(activity, f2654h, f2655i, new b16(activity, i2), new le(j2, this), new c16(j2, this), new an5(j2, this));
                    linkedHashMap.put(activity, lotteryFloatingView);
                    frameLayout.addView(lotteryFloatingView);
                    lotteryFloatingView.setVisibility(4);
                    lotteryFloatingView.K.postDelayed(new f16(lotteryFloatingView, 3), 10000L);
                    lotteryFloatingView.post(new h16(lotteryFloatingView, str, i2));
                    lotteryFloatingView.post(new f16(lotteryFloatingView, i3));
                }
                b16 b16Var = lotteryFloatingView.C;
                WebPageParams webPageParams = lotteryFloatingView.H;
                if (webPageParams != null) {
                    webPageParams.setPageName((String) b16Var.invoke());
                }
                WebPageParams webPageParams2 = lotteryFloatingView.H;
                if (webPageParams2 != null) {
                    webPageParams2.setAppEntry((String) b16Var.invoke());
                }
                lotteryFloatingView.setVisibility((z && lotteryFloatingView.S) ? 0 : 4);
                if (!z) {
                    lotteryFloatingView.setVisibility(8);
                }
                if (z) {
                    lotteryFloatingView.m();
                    return;
                }
                return;
            }
            return;
        }
        Iterator it3 = linkedHashMap.values().iterator();
        while (it3.hasNext()) {
            ((LotteryFloatingView) it3.next()).setVisibility(8);
        }
    }
}
