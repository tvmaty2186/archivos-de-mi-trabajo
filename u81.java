package defpackage;

import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.crazymaple.apm.crash.internal.engine.NativeInterface;
import com.crazymaple.apm.crash.internal.engine.NdkPlugin;
import com.crazymaple.apm.crash.internal.engine.ndk.NativeBridge;
import com.crazymaple.reelshort.comic.catalog.ComicCatalogDialog;
import com.crazymaple.reelshort.comic.catalog.ComicCatalogFragment;
import com.crazymaple.reelshort.comic.read.fragment.ComicControlPanelFragment;
import com.crazymaple.reelshort.common.bean.BookInfoEntity;
import com.crazymaple.reelshort.common.bean.CatalogOpenType;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.debug.DevMenuModule;
import com.facebook.react.modules.debug.DevSettingsModule;
import com.facebook.react.modules.devloading.DevLoadingModule;
import com.newleaf.app.android.victor.common.b;
import com.newleaf.app.android.victor.player.ad.view.CommonVideoCardView;
import com.newleaf.app.android.victor.player.dialog.ContinueToWatchTopHintDialog;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.DeleteHistoryView;
import com.newleaf.app.android.victor.view.DeleteLibraryView2;
import io.bidmachine.media3.ui.DefaultTimeBar;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u81 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u81(LinkedHashMap linkedHashMap, b bVar) {
        this.a = 29;
        this.b = linkedHashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BookInfoEntity bookInfoEntity;
        String vipOffDiscountText;
        NdkPlugin ndkPlugin;
        NativeBridge bridge;
        Unit unit;
        NdkPlugin ndkPlugin2;
        NativeBridge bridge2;
        int i2 = this.a;
        String json = null;
        unit = null;
        unit = null;
        Unit unit2 = null;
        int iE = 0;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((w81) obj).s(true);
                break;
            case 1:
                kc1 kc1Var = (kc1) obj;
                if (!st1.a.contains(kc1.class)) {
                    try {
                        kc1Var.d();
                    } catch (Throwable th) {
                        st1.a(kc1.class, th);
                        return;
                    }
                    break;
                }
                break;
            case 2:
                ComicCatalogFragment comicCatalogFragment = (ComicCatalogFragment) obj;
                Fragment parentFragment = comicCatalogFragment.getParentFragment();
                ComicCatalogDialog comicCatalogDialog = parentFragment instanceof ComicCatalogDialog ? (ComicCatalogDialog) parentFragment : null;
                if (comicCatalogDialog != null && (bookInfoEntity = comicCatalogDialog.f795i) != null && (vipOffDiscountText = bookInfoEntity.getVipOffDiscountText()) != null && vipOffDiscountText.length() > 0) {
                    iE = goa.e(56.0f);
                }
                float fG = (comicCatalogFragment.j == CatalogOpenType.READ.getValue() ? goa.g(195.0f) : goa.g(91.0f)) + iE;
                FragmentActivity activity = comicCatalogFragment.getActivity();
                if (activity == null || u8b.n(activity)) {
                    ((dz3) comicCatalogFragment.k()).s.d(0.8f, (int) fG);
                } else {
                    ((dz3) comicCatalogFragment.k()).s.d(0.8f, (int) fG);
                }
                ((dz3) comicCatalogFragment.k()).s.requestLayout();
                break;
            case 3:
                ((ez3) ((ComicControlPanelFragment) obj).k()).w.q.setVisibility(8);
                break;
            case 4:
                cg1 cg1Var = (cg1) obj;
                while (true) {
                    ed0 ed0Var = (ed0) cg1Var.a.poll();
                    if (ed0Var == null) {
                        break;
                    } else if (!ed0Var.i()) {
                        ConcurrentHashMap concurrentHashMap = sg1.a;
                        sg1.g(ed0Var);
                        if (!sg1.h()) {
                            break;
                        }
                    }
                }
                break;
            case 5:
                int i3 = CommonVideoCardView.v;
                ((CommonVideoCardView) obj).x(true);
                break;
            case 6:
                pj2 pj2Var = (pj2) obj;
                ScrollView scrollView = pj2Var.w;
                if (scrollView.getHeight() > z69.a(170.0f)) {
                    ViewGroup.LayoutParams layoutParams = scrollView.getLayoutParams();
                    layoutParams.height = z69.a(170.0f);
                    scrollView.setLayoutParams(layoutParams);
                    pj2Var.r.setBackground(new xi1(0));
                }
                break;
            case 7:
                lk1 lk1Var = (lk1) obj;
                Runnable runnable = lk1Var.b;
                if (runnable != null) {
                    runnable.run();
                    lk1Var.b = null;
                }
                break;
            case 8:
                pk1.a((pk1) obj);
                break;
            case 9:
                ContinueToWatchTopHintDialog continueToWatchTopHintDialog = (ContinueToWatchTopHintDialog) obj;
                Function1 function1 = continueToWatchTopHintDialog.f2180i;
                if (function1 != null) {
                    function1.invoke(0);
                }
                try {
                    continueToWatchTopHintDialog.dismissAllowingStateLoss();
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
                break;
            case 10:
                ((com.crazymaple.apm.runtime.capability.b) obj).a.d();
                break;
            case 11:
                ((mq) obj).invoke();
                break;
            case 12:
                com.crazymaple.apm.crash.b bVar = ((ot1) obj).a;
                if (bVar != null) {
                    NativeInterface.INSTANCE.setLaunching(false);
                    try {
                        px8 px8Var = Result.Companion;
                        yq yqVar = bVar.e;
                        if (yqVar == null || (ndkPlugin2 = yqVar.f) == null || (bridge2 = ndkPlugin2.getBridge()) == null) {
                            unit = null;
                        } else {
                            bridge2.updateIsLaunching(false);
                            unit = Unit.a;
                        }
                        Result.m806constructorimpl(unit);
                    } catch (Throwable th2) {
                        px8 px8Var2 = Result.Companion;
                        js1.u(th2);
                    }
                    try {
                        yq yqVar2 = bVar.e;
                        if (yqVar2 != null && (ndkPlugin = yqVar2.f) != null && (bridge = ndkPlugin.getBridge()) != null) {
                            bridge.refreshSymbolTable();
                            unit2 = Unit.a;
                        }
                        Result.m806constructorimpl(unit2);
                    } catch (Throwable th3) {
                        px8 px8Var3 = Result.Companion;
                        js1.u(th3);
                        return;
                    }
                }
                break;
            case 13:
                CredentialProviderCreatePublicKeyCredentialController.handleResponse$lambda$0((CredentialProviderCreatePublicKeyCredentialController) obj);
                break;
            case 14:
                c cVar = lt8.a;
                c.i0(cVar, "show", "goto_story", "main_scene", cVar.a, qc4.a.toJson(((w42) obj).m), 32);
                break;
            case 15:
                c cVar2 = lt8.a;
                c.i0(cVar2, "show", "goto_story_v2", "chap_play_scene", cVar2.a, qc4.a.toJson(((x42) obj).l), 32);
                break;
            case 16:
                r52 r52Var = (r52) obj;
                r52Var.I(r52Var.e(), 1028, new j52(20));
                y52 y52Var = r52Var.f;
                CopyOnWriteArraySet<ov5> copyOnWriteArraySet = (CopyOnWriteArraySet) y52Var.e;
                for (ov5 ov5Var : copyOnWriteArraySet) {
                    mv5 mv5Var = (mv5) y52Var.d;
                    ov5Var.d = true;
                    if (ov5Var.c) {
                        ov5Var.c = false;
                        mv5Var.g(ov5Var.a, ov5Var.b.c());
                    }
                }
                copyOnWriteArraySet.clear();
                y52Var.a = true;
                break;
            case 17:
                q52 q52Var = (q52) obj;
                q52Var.I(q52Var.D(), 1028, new j52(24));
                q52Var.f.d();
                break;
            case 18:
                i62 i62Var = (i62) obj;
                if (i62Var.h0 >= 300000) {
                    ((ub6) i62Var.r.a).O0 = true;
                    i62Var.h0 = 0L;
                }
                break;
            case 19:
                Function0 function0 = (Function0) ((Ref$ObjectRef) obj).element;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case 20:
                y14.b(4, (ArrayList) obj);
                break;
            case 21:
                int i4 = DefaultTimeBar.P;
                ((DefaultTimeBar) obj).d(false);
                break;
            case 22:
                int i5 = com.google.android.exoplayer2.ui.DefaultTimeBar.P;
                ((com.google.android.exoplayer2.ui.DefaultTimeBar) obj).d(false);
                break;
            case 23:
                DeleteHistoryView.q((DeleteHistoryView) obj);
                break;
            case 24:
                DeleteLibraryView2.q((DeleteLibraryView2) obj);
                break;
            case 25:
                DevLoadingModule.hide$lambda$1((DevLoadingModule) obj);
                break;
            case 26:
                DevMenuModule.reload$lambda$0((DevMenuModule) obj);
                break;
            case 27:
                DevSettingsModule.reload$lambda$0((DevSettingsModule) obj);
                break;
            case 28:
                DeviceEventManagerModule.invokeDefaultBackPressRunnable$lambda$0((f82) obj);
                break;
            default:
                try {
                    json = qc4.a.toJson((LinkedHashMap) obj);
                    break;
                } catch (Exception unused) {
                }
                if (json != null) {
                    ex0.j(b.h(), json);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ u81(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }
}
