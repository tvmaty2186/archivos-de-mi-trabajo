package com.crazymaple.reelshort.comic.read.activity;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.w;
import com.crazymaple.reelshort.comic.read.fragment.ComicControlPanelFragment;
import com.crazymaple.reelshort.comic.read.fragment.ComicReadFragment;
import com.crazymaple.reelshort.comic.unlock.ComicUnlockHelperFragment;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.bean.UnlockMethod;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.bean.UserSysConfigInfo;
import com.newleaf.app.android.victor.common.PlayExitScene;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.foryou.view.ContinueWatchCardView;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.util.g;
import defpackage.d7;
import defpackage.d7b;
import defpackage.f0;
import defpackage.ji1;
import defpackage.lt8;
import defpackage.ltb;
import defpackage.mtb;
import defpackage.ntb;
import defpackage.op0;
import defpackage.qd0;
import defpackage.qp9;
import defpackage.qs7;
import defpackage.r6b;
import defpackage.rv;
import defpackage.xxa;
import defpackage.y02;
import defpackage.zg0;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/crazymaple/reelshort/comic/read/activity/ComicActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Ld7;", "Lcom/crazymaple/reelshort/comic/read/activity/c;", "<init>", "()V", "jna", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ComicActivity extends BaseVMActivity<d7, c> {
    public static final /* synthetic */ int E = 0;

    public ComicActivity() {
        super(0);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_comic;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        c cVar = (c) D();
        Intent intent = getIntent();
        intent.getClass();
        cVar.c0(intent);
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
        ((d7) C()).t.setBackNeedMarginStatusBar(true);
        ((d7) C()).t.setOnClickRefresh(new qd0(this, 15));
        ComicReadFragment comicReadFragment = new ComicReadFragment();
        w supportFragmentManager = getSupportFragmentManager();
        androidx.fragment.app.a aVarG = y02.g(supportFragmentManager, supportFragmentManager);
        aVarG.d(((d7) C()).r.getId(), comicReadFragment, "comic_read_fragment");
        aVarG.f(false);
        ComicControlPanelFragment comicControlPanelFragment = new ComicControlPanelFragment();
        w supportFragmentManager2 = getSupportFragmentManager();
        androidx.fragment.app.a aVarG2 = y02.g(supportFragmentManager2, supportFragmentManager2);
        aVarG2.d(((d7) C()).q.getId(), comicControlPanelFragment, "comic_control_panel");
        aVarG2.f(false);
        ComicUnlockHelperFragment comicUnlockHelperFragment = new ComicUnlockHelperFragment();
        w supportFragmentManager3 = getSupportFragmentManager();
        androidx.fragment.app.a aVarG3 = y02.g(supportFragmentManager3, supportFragmentManager3);
        aVarG3.d(((d7) C()).s.getId(), comicUnlockHelperFragment, "novel_unlock_helper");
        aVarG3.f(false);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return c.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((c) D()).b.observe(this, new f0(11, new op0(this, 8)));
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
        observable.post(new qs7(str, jI, playExitScene, 3, z));
        super.finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        BookChapterEntity bookChapterEntityK;
        super.onActivityResult(i2, i3, intent);
        if ((i3 == 101 || i3 == 103 || i3 == 106) && (bookChapterEntityK = ((c) D()).k()) != null) {
            ((c) D()).B(bookChapterEntityK.getChapter_id(), bookChapterEntityK.getUnlock_coins(), UnlockMethod.COINS);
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
            ((c) D()).e0(bookChapterEntityK, "play_exit", 0);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        ((c) D()).c0(intent);
        c cVar = (c) D();
        if (Intrinsics.b(cVar.g, cVar.S())) {
            cVar.I(cVar.f808h, null);
            return;
        }
        com.newleaf.app.android.victor.deeplink.b.I.I(cVar.g);
        cVar.b0(cVar.g, cVar.f808h);
        cVar.r().setValue(Boolean.TRUE);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        lt8.a.s1("comic_reader");
        com.newleaf.app.android.victor.base.mvvm.a aVarD = D();
        String str = ((c) D()).m;
        if (str == null) {
            str = "";
        }
        com.newleaf.app.android.victor.base.mvvm.a.f(aVarD, "chap_play_scene", "comic_reader", str, Integer.valueOf(((c) D()).j), false, null, com.newleaf.app.android.victor.fcm.b.d, 48);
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
            zg0 zg0Var = new zg0(29);
            WeakHashMap weakHashMap = d7b.a;
            r6b.u(decorView, zg0Var);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
