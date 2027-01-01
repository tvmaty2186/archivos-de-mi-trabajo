package com.crazymaple.reelshort.novel.read.activity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.w;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.bean.BookChapterOfflinePopup;
import com.crazymaple.reelshort.common.bean.UnlockMethod;
import com.crazymaple.reelshort.novel.manager.ThemeColor;
import com.crazymaple.reelshort.novel.read.activity.NovelActivity;
import com.crazymaple.reelshort.novel.read.activity.c;
import com.crazymaple.reelshort.novel.read.fragment.NovelControlPanelFragment;
import com.crazymaple.reelshort.novel.read.fragment.NovelReadFragment;
import com.crazymaple.reelshort.novel.unlock.NovelUnlockHelperFragment;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.bean.UserSysConfigInfo;
import com.newleaf.app.android.victor.common.PlayExitScene;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.foryou.view.ContinueWatchCardView;
import com.newleaf.app.android.victor.login.phone.dialog.BindPhoneErrorDialog$State;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.util.g;
import defpackage.d7b;
import defpackage.j9;
import defpackage.ji1;
import defpackage.l25;
import defpackage.l57;
import defpackage.lt8;
import defpackage.ltb;
import defpackage.mtb;
import defpackage.nba;
import defpackage.ntb;
import defpackage.qp9;
import defpackage.qs7;
import defpackage.r6b;
import defpackage.rv;
import defpackage.va3;
import defpackage.xxa;
import defpackage.y02;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/crazymaple/reelshort/novel/read/activity/NovelActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lj9;", "Lcom/crazymaple/reelshort/novel/read/activity/c;", "<init>", "()V", "mf9", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NovelActivity extends BaseVMActivity<j9, c> {
    public static final /* synthetic */ int E = 0;

    public NovelActivity() {
        super(0);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_novel;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        nba.f();
        c cVar = (c) D();
        Intent intent = getIntent();
        intent.getClass();
        cVar.e0(intent);
        if (((c) D()).n) {
            ContinueWatchCardView.C = true;
        }
        com.newleaf.app.android.victor.deeplink.b bVar = com.newleaf.app.android.victor.deeplink.b.I;
        bVar.I(((c) D()).g);
        c cVar2 = (c) D();
        if (!cVar2.n || bVar.s || cVar2.g.length() <= 0) {
            return;
        }
        ((c) D()).p(((c) D()).g);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        ((j9) C()).u.setBackNeedMarginStatusBar(true);
        ((j9) C()).u.setOnClickRefresh(new l25(this, 11));
        NovelReadFragment novelReadFragment = new NovelReadFragment();
        w supportFragmentManager = getSupportFragmentManager();
        androidx.fragment.app.a aVarG = y02.g(supportFragmentManager, supportFragmentManager);
        aVarG.d(((j9) C()).s.getId(), novelReadFragment, "novel_read_fragment");
        aVarG.f(false);
        NovelControlPanelFragment novelControlPanelFragment = new NovelControlPanelFragment();
        w supportFragmentManager2 = getSupportFragmentManager();
        androidx.fragment.app.a aVarG2 = y02.g(supportFragmentManager2, supportFragmentManager2);
        aVarG2.d(((j9) C()).r.getId(), novelControlPanelFragment, "novel_control_panel");
        aVarG2.f(false);
        NovelUnlockHelperFragment novelUnlockHelperFragment = new NovelUnlockHelperFragment();
        w supportFragmentManager3 = getSupportFragmentManager();
        androidx.fragment.app.a aVarG3 = y02.g(supportFragmentManager3, supportFragmentManager3);
        aVarG3.d(((j9) C()).t.getId(), novelUnlockHelperFragment, "novel_unlock_helper");
        aVarG3.f(false);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return c.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        final int i2 = 0;
        ((c) D()).b.observe(this, new va3(12, new Function1(this) { // from class: a97
            public final /* synthetic */ NovelActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x0036  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i2;
                Object obj2 = null;
                NovelActivity novelActivity = this.b;
                switch (i3) {
                    case 0:
                        Integer num = (Integer) obj;
                        int i4 = NovelActivity.E;
                        if (num != null && num.intValue() == -1) {
                            ((j9) novelActivity.C()).u.f();
                        } else if (num != null && num.intValue() == 0) {
                            ((j9) novelActivity.C()).u.f();
                        } else if (num != null && num.intValue() == 1) {
                            ((j9) novelActivity.C()).u.setNeedShowBack(((c) novelActivity.D()).k() == null);
                            ((j9) novelActivity.C()).u.setBlackBack(nba.d().getBoard_bg_type() != 0);
                            ((j9) novelActivity.C()).u.k();
                        } else if (num != null && num.intValue() == 11) {
                            ((j9) novelActivity.C()).u.setNeedShowBack(true);
                            ((j9) novelActivity.C()).u.setBlackBack(false);
                            ((j9) novelActivity.C()).u.i();
                        }
                        break;
                    case 1:
                        int i5 = NovelActivity.E;
                        ((Integer) obj).getClass();
                        for (Object obj3 : nba.a()) {
                            if (((ThemeColor) obj3).getId() == nba.e()) {
                                obj2 = obj3;
                                break;
                            }
                        }
                        ThemeColor themeColor = (ThemeColor) obj2;
                        if (themeColor == null) {
                            themeColor = (ThemeColor) CollectionsKt.P(nba.a());
                        }
                        ((j9) novelActivity.C()).q.setBackgroundColor(Color.parseColor(themeColor.getBg_color()));
                        boolean z = nba.d().getBoard_bg_type() == 0;
                        int i6 = z ? R.color.backgrounds_background_2 : R.color.color_f4f4f4;
                        boolean z2 = !z;
                        Window window = novelActivity.getWindow();
                        window.setStatusBarColor(pq1.getColor(novelActivity, i6));
                        qp9 qp9Var = new qp9(window.getDecorView());
                        int i7 = Build.VERSION.SDK_INT;
                        (i7 >= 30 ? new ntb(window, qp9Var) : i7 >= 26 ? new mtb(window, qp9Var) : new ltb(window, qp9Var)).k0(z2);
                        Window window2 = novelActivity.getWindow();
                        int color = pq1.getColor(novelActivity, i6);
                        window2.setNavigationBarColor(color);
                        window2.getDecorView().setBackgroundColor(color);
                        qp9 qp9Var2 = new qp9(window2.getDecorView());
                        int i8 = Build.VERSION.SDK_INT;
                        (i8 >= 30 ? new ntb(window2, qp9Var2) : i8 >= 26 ? new mtb(window2, qp9Var2) : new ltb(window2, qp9Var2)).j0(z2);
                        break;
                    default:
                        BookChapterOfflinePopup bookChapterOfflinePopup = (BookChapterOfflinePopup) obj;
                        int i9 = NovelActivity.E;
                        if (bookChapterOfflinePopup != null) {
                            if (!novelActivity.isFinishing() && !novelActivity.isDestroyed()) {
                                int i10 = pm0.m;
                                String show_text = bookChapterOfflinePopup.getShow_text();
                                String button_text = bookChapterOfflinePopup.getButton_text();
                                if (button_text == null) {
                                    button_text = novelActivity.getString(R.string.ok);
                                    button_text.getClass();
                                } else {
                                    if (StringsKt.V(button_text)) {
                                        button_text = null;
                                    }
                                    if (button_text == null) {
                                        button_text = novelActivity.getString(R.string.ok);
                                        button_text.getClass();
                                    }
                                }
                                pm0 pm0Var = new pm0(novelActivity, BindPhoneErrorDialog$State.ERROR, show_text, button_text);
                                pm0Var.k = null;
                                pm0Var.show();
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        }));
        final int i3 = 1;
        ((c) D()).Z.observe(this, new va3(12, new Function1(this) { // from class: a97
            public final /* synthetic */ NovelActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x0036  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                Object obj2 = null;
                NovelActivity novelActivity = this.b;
                switch (i4) {
                    case 0:
                        Integer num = (Integer) obj;
                        int i5 = NovelActivity.E;
                        if (num != null && num.intValue() == -1) {
                            ((j9) novelActivity.C()).u.f();
                        } else if (num != null && num.intValue() == 0) {
                            ((j9) novelActivity.C()).u.f();
                        } else if (num != null && num.intValue() == 1) {
                            ((j9) novelActivity.C()).u.setNeedShowBack(((c) novelActivity.D()).k() == null);
                            ((j9) novelActivity.C()).u.setBlackBack(nba.d().getBoard_bg_type() != 0);
                            ((j9) novelActivity.C()).u.k();
                        } else if (num != null && num.intValue() == 11) {
                            ((j9) novelActivity.C()).u.setNeedShowBack(true);
                            ((j9) novelActivity.C()).u.setBlackBack(false);
                            ((j9) novelActivity.C()).u.i();
                        }
                        break;
                    case 1:
                        int i6 = NovelActivity.E;
                        ((Integer) obj).getClass();
                        for (Object obj3 : nba.a()) {
                            if (((ThemeColor) obj3).getId() == nba.e()) {
                                obj2 = obj3;
                                break;
                            }
                        }
                        ThemeColor themeColor = (ThemeColor) obj2;
                        if (themeColor == null) {
                            themeColor = (ThemeColor) CollectionsKt.P(nba.a());
                        }
                        ((j9) novelActivity.C()).q.setBackgroundColor(Color.parseColor(themeColor.getBg_color()));
                        boolean z = nba.d().getBoard_bg_type() == 0;
                        int i7 = z ? R.color.backgrounds_background_2 : R.color.color_f4f4f4;
                        boolean z2 = !z;
                        Window window = novelActivity.getWindow();
                        window.setStatusBarColor(pq1.getColor(novelActivity, i7));
                        qp9 qp9Var = new qp9(window.getDecorView());
                        int i8 = Build.VERSION.SDK_INT;
                        (i8 >= 30 ? new ntb(window, qp9Var) : i8 >= 26 ? new mtb(window, qp9Var) : new ltb(window, qp9Var)).k0(z2);
                        Window window2 = novelActivity.getWindow();
                        int color = pq1.getColor(novelActivity, i7);
                        window2.setNavigationBarColor(color);
                        window2.getDecorView().setBackgroundColor(color);
                        qp9 qp9Var2 = new qp9(window2.getDecorView());
                        int i9 = Build.VERSION.SDK_INT;
                        (i9 >= 30 ? new ntb(window2, qp9Var2) : i9 >= 26 ? new mtb(window2, qp9Var2) : new ltb(window2, qp9Var2)).j0(z2);
                        break;
                    default:
                        BookChapterOfflinePopup bookChapterOfflinePopup = (BookChapterOfflinePopup) obj;
                        int i10 = NovelActivity.E;
                        if (bookChapterOfflinePopup != null) {
                            if (!novelActivity.isFinishing() && !novelActivity.isDestroyed()) {
                                int i11 = pm0.m;
                                String show_text = bookChapterOfflinePopup.getShow_text();
                                String button_text = bookChapterOfflinePopup.getButton_text();
                                if (button_text == null) {
                                    button_text = novelActivity.getString(R.string.ok);
                                    button_text.getClass();
                                } else {
                                    if (StringsKt.V(button_text)) {
                                        button_text = null;
                                    }
                                    if (button_text == null) {
                                        button_text = novelActivity.getString(R.string.ok);
                                        button_text.getClass();
                                    }
                                }
                                pm0 pm0Var = new pm0(novelActivity, BindPhoneErrorDialog$State.ERROR, show_text, button_text);
                                pm0Var.k = null;
                                pm0Var.show();
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        }));
        final int i4 = 2;
        ((c) D()).f0.observe(this, new va3(12, new Function1(this) { // from class: a97
            public final /* synthetic */ NovelActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x0036  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = i4;
                Object obj2 = null;
                NovelActivity novelActivity = this.b;
                switch (i5) {
                    case 0:
                        Integer num = (Integer) obj;
                        int i6 = NovelActivity.E;
                        if (num != null && num.intValue() == -1) {
                            ((j9) novelActivity.C()).u.f();
                        } else if (num != null && num.intValue() == 0) {
                            ((j9) novelActivity.C()).u.f();
                        } else if (num != null && num.intValue() == 1) {
                            ((j9) novelActivity.C()).u.setNeedShowBack(((c) novelActivity.D()).k() == null);
                            ((j9) novelActivity.C()).u.setBlackBack(nba.d().getBoard_bg_type() != 0);
                            ((j9) novelActivity.C()).u.k();
                        } else if (num != null && num.intValue() == 11) {
                            ((j9) novelActivity.C()).u.setNeedShowBack(true);
                            ((j9) novelActivity.C()).u.setBlackBack(false);
                            ((j9) novelActivity.C()).u.i();
                        }
                        break;
                    case 1:
                        int i7 = NovelActivity.E;
                        ((Integer) obj).getClass();
                        for (Object obj3 : nba.a()) {
                            if (((ThemeColor) obj3).getId() == nba.e()) {
                                obj2 = obj3;
                                break;
                            }
                        }
                        ThemeColor themeColor = (ThemeColor) obj2;
                        if (themeColor == null) {
                            themeColor = (ThemeColor) CollectionsKt.P(nba.a());
                        }
                        ((j9) novelActivity.C()).q.setBackgroundColor(Color.parseColor(themeColor.getBg_color()));
                        boolean z = nba.d().getBoard_bg_type() == 0;
                        int i8 = z ? R.color.backgrounds_background_2 : R.color.color_f4f4f4;
                        boolean z2 = !z;
                        Window window = novelActivity.getWindow();
                        window.setStatusBarColor(pq1.getColor(novelActivity, i8));
                        qp9 qp9Var = new qp9(window.getDecorView());
                        int i9 = Build.VERSION.SDK_INT;
                        (i9 >= 30 ? new ntb(window, qp9Var) : i9 >= 26 ? new mtb(window, qp9Var) : new ltb(window, qp9Var)).k0(z2);
                        Window window2 = novelActivity.getWindow();
                        int color = pq1.getColor(novelActivity, i8);
                        window2.setNavigationBarColor(color);
                        window2.getDecorView().setBackgroundColor(color);
                        qp9 qp9Var2 = new qp9(window2.getDecorView());
                        int i10 = Build.VERSION.SDK_INT;
                        (i10 >= 30 ? new ntb(window2, qp9Var2) : i10 >= 26 ? new mtb(window2, qp9Var2) : new ltb(window2, qp9Var2)).j0(z2);
                        break;
                    default:
                        BookChapterOfflinePopup bookChapterOfflinePopup = (BookChapterOfflinePopup) obj;
                        int i11 = NovelActivity.E;
                        if (bookChapterOfflinePopup != null) {
                            if (!novelActivity.isFinishing() && !novelActivity.isDestroyed()) {
                                int i12 = pm0.m;
                                String show_text = bookChapterOfflinePopup.getShow_text();
                                String button_text = bookChapterOfflinePopup.getButton_text();
                                if (button_text == null) {
                                    button_text = novelActivity.getString(R.string.ok);
                                    button_text.getClass();
                                } else {
                                    if (StringsKt.V(button_text)) {
                                        button_text = null;
                                    }
                                    if (button_text == null) {
                                        button_text = novelActivity.getString(R.string.ok);
                                        button_text.getClass();
                                    }
                                }
                                pm0 pm0Var = new pm0(novelActivity, BindPhoneErrorDialog$State.ERROR, show_text, button_text);
                                pm0Var.k = null;
                                pm0Var.show();
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        }));
    }

    public final void K() {
        try {
            com.newleaf.app.android.victor.report.kissreport.c.y(lt8.a, ((c) D()).S(), ((c) D()).T(), Integer.valueOf(((c) D()).V()), ((c) D()).W(), 16);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0062  */
    @Override // android.app.Activity
    public final void finish() {
        boolean z;
        if (((c) D()).S != null) {
            LiveEventBus.get(EventBusConfigKt.EVENT_DEEPLINK_READ_BACK_DISCOVER_JUMP_CHANNEL).post(((c) D()).S);
        }
        Observable<Object> observable = LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER);
        String str = ((c) D()).g;
        g gVar = g.a;
        long jI = g.i();
        PlayExitScene playExitScene = ((c) D()).o ? PlayExitScene.DEEPLINK : PlayExitScene.NONE;
        if (((c) D()).o) {
            UserSysConfigInfo userSysConfigInfoT = k.k.t();
            z = userSysConfigInfoT != null ? userSysConfigInfoT.getDeepLinkRefreshHallSwitch() : true;
        }
        observable.post(new qs7(str, jI, playExitScene, 4, z));
        super.finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        BookChapterEntity bookChapterEntityK;
        super.onActivityResult(i2, i3, intent);
        if ((i3 == 101 || i3 == 103 || i3 == 106) && (bookChapterEntityK = ((c) D()).k()) != null) {
            if (i3 == 101 || xxa.a.p0()) {
                ((c) D()).B(bookChapterEntityK.getChapter_id(), bookChapterEntityK.getUnlock_coins(), i3 == 101 ? UnlockMethod.COINS : UnlockMethod.VIP);
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!xxa.a.b()) {
            getWindow().addFlags(8192);
        }
        getWindow().addFlags(128);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        BookChapterEntity bookChapterEntityK = ((c) D()).k();
        if (bookChapterEntityK != null) {
            ((c) D()).j0(bookChapterEntityK, "play_exit", 0);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        ((c) D()).e0(intent);
        c cVar = (c) D();
        cVar.f0.setValue(null);
        if (Intrinsics.b(cVar.g, cVar.S())) {
            cVar.J(cVar.f808h, null);
            return;
        }
        com.newleaf.app.android.victor.deeplink.b.I.I(cVar.g);
        cVar.d0(cVar.g, cVar.f808h);
        cVar.r().setValue(Boolean.TRUE);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        ((c) D()).h0();
        lt8.a.s1("novel_reader");
        com.newleaf.app.android.victor.base.mvvm.a aVarD = D();
        String str = ((c) D()).m;
        if (str == null) {
            str = "";
        }
        com.newleaf.app.android.victor.base.mvvm.a.f(aVarD, "chap_play_scene", "novel_reader", str, Integer.valueOf(((c) D()).j), false, null, com.newleaf.app.android.victor.fcm.b.d, 48);
        com.newleaf.app.android.victor.fcm.b.d = null;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity
    public final void w() {
        rv mtbVar;
        rv mtbVar2;
        try {
            View decorView = getWindow().getDecorView();
            decorView.getClass();
            Window window = getWindow();
            qp9 qp9Var = new qp9(getWindow().getDecorView());
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30) {
                mtbVar = new ntb(window, qp9Var);
            } else {
                mtbVar = i2 >= 26 ? new mtb(window, qp9Var) : new ltb(window, qp9Var);
            }
            mtbVar.k0(false);
            Window window2 = getWindow();
            qp9 qp9Var2 = new qp9(getWindow().getDecorView());
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                mtbVar2 = new ntb(window2, qp9Var2);
            } else {
                mtbVar2 = i3 >= 26 ? new mtb(window2, qp9Var2) : new ltb(window2, qp9Var2);
            }
            mtbVar2.j0(false);
            getWindow().getDecorView().setBackgroundColor(ji1.g(R.color.color_black));
            l57 l57Var = new l57(3);
            WeakHashMap weakHashMap = d7b.a;
            r6b.u(decorView, l57Var);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
