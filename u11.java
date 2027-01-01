package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.v;
import com.applovin.impl.x2;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinPostbackListener;
import com.crazymaple.reelshort.comic.read.fragment.ComicReadFragment;
import com.crazymaple.reelshort.novel.read.fragment.NovelReadFragment;
import com.facebook.react.modules.toast.ToastModule;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.common.h;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractCatalogBean;
import com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.tapjoy.TJAwardCurrencyListener;
import com.tapjoy.TJCurrency;
import com.tapjoy.TJSpendCurrencyListener;
import com.tapjoy.TapjoyConnectCore;
import com.unity3d.ads.InitializationListener;
import com.unity3d.services.core.properties.SdkProperties;
import com.vungle.ads.internal.util.i;
import com.vungle.ads.internal.util.j;
import io.adjoe.core.net.s;
import io.adjoe.core.net.t;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class u11 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ u11(int i2, Object obj, Object obj2, int i3) {
        this.a = i3;
        this.b = i2;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        float paddingTop;
        float height;
        float paddingStart;
        float paddingEnd;
        int i2 = 0;
        switch (this.a) {
            case 0:
                v vVar = (v) this.c;
                int i3 = this.b;
                Ref$IntRef ref$IntRef = (Ref$IntRef) this.d;
                if (vVar instanceof GridLayoutManager) {
                    ((GridLayoutManager) vVar).scrollToPositionWithOffset(i3, ref$IntRef.element);
                } else if (vVar instanceof StaggeredGridLayoutManager) {
                    ((StaggeredGridLayoutManager) vVar).scrollToPositionWithOffset(i3, ref$IntRef.element);
                }
                break;
            case 1:
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.c;
                int i4 = this.b;
                ComicReadFragment comicReadFragment = (ComicReadFragment) this.d;
                if (linearLayoutManager != null) {
                    linearLayoutManager.scrollToPositionWithOffset(i4, 0);
                }
                comicReadFragment.z().w().f(0);
                break;
            case 2:
                mk1 mk1Var = (mk1) this.c;
                int i5 = this.b;
                Serializable serializable = (Serializable) ((opb) this.d).b;
                String str = (String) mk1Var.a.get(Integer.valueOf(i5));
                if (str != null) {
                    ea eaVar = (ea) mk1Var.e.get(str);
                    if ((eaVar != null ? eaVar.a : null) == null) {
                        mk1Var.g.remove(str);
                        mk1Var.f.put(str, serializable);
                    } else {
                        y9 y9Var = eaVar.a;
                        y9Var.getClass();
                        if (mk1Var.d.remove(str)) {
                            y9Var.onActivityResult(serializable);
                        }
                    }
                    break;
                }
                break;
            case 3:
                ((mk1) this.c).a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.d));
                break;
            case 4:
                ((p88) ((yh2) this.c).c).g(this.b, this.d);
                break;
            case 5:
                ((StaggeredGridLayoutManager) this.c).scrollToPositionWithOffset(this.b, ((Ref$IntRef) this.d).element);
                break;
            case 6:
                ((LinearLayoutManager) this.c).scrollToPositionWithOffset(this.b, ((Ref$IntRef) this.d).element);
                break;
            case 7:
                List listA = (List) this.c;
                hg4 hg4Var = (hg4) this.d;
                int i6 = this.b;
                if (listA == null) {
                    listA = hg4Var.a();
                }
                List<TagBean> list = listA;
                ArrayList arrayList = new ArrayList(dd1.o(list, 10));
                for (TagBean tagBean : list) {
                    String tagId = tagBean.getTagId();
                    if (tagId == null && (tagId = tagBean.getTagName()) == null) {
                        tagId = "";
                    }
                    arrayList.add(tagId);
                }
                String str2 = hg4Var.c + "-" + i6 + "-" + qc4.a.toJson(arrayList);
                if (!ss2.a().contains(str2)) {
                    ss2.a().add(str2);
                    c.V0(lt8.a, hg4Var.a + 1, 1, hg4Var.c, hg4Var.d + 1, i6, arrayList, null, 192);
                }
                break;
            case 8:
                bg4 bg4Var = (bg4) this.c;
                int i7 = this.b;
                List list2 = (List) this.d;
                int i8 = bg4Var.c;
                int i9 = bg4Var.a;
                String json = qc4.a.toJson(list2);
                StringBuilder sbM = jl5.m(i8, i7, "actor-", "-", "-");
                sbM.append(i9);
                sbM.append("-");
                sbM.append(json);
                String string = sbM.toString();
                if (!ss2.a().contains(string)) {
                    ss2.a().add(string);
                    c.V0(lt8.a, bg4Var.a + 1, 3, bg4Var.c, bg4Var.d + 1, i7, list2, "", 128);
                }
                break;
            case 9:
                CopyOnWriteArraySet<ov5> copyOnWriteArraySet = (CopyOnWriteArraySet) this.c;
                int i10 = this.b;
                kv5 kv5Var = (kv5) this.d;
                for (ov5 ov5Var : copyOnWriteArraySet) {
                    if (!ov5Var.d) {
                        if (i10 != -1) {
                            ov5Var.b.a(i10);
                        }
                        ov5Var.c = true;
                        kv5Var.invoke(ov5Var.a);
                    }
                }
                break;
            case 10:
                CopyOnWriteArraySet<nv5> copyOnWriteArraySet2 = (CopyOnWriteArraySet) this.c;
                int i11 = this.b;
                jv5 jv5Var = (jv5) this.d;
                for (nv5 nv5Var : copyOnWriteArraySet2) {
                    if (!nv5Var.d) {
                        if (i11 != -1) {
                            nv5Var.b.a(i11);
                        }
                        nv5Var.c = true;
                        jv5Var.invoke(nv5Var.a);
                    }
                }
                break;
            case 11:
                int i12 = this.b;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.c;
                MainActivity mainActivity = (MainActivity) this.d;
                boolean z = MainActivity.P;
                if (!mainActivity.isDestroyed() && !mainActivity.isFinishing() && !mainActivity.I) {
                    if (!mainActivity.J) {
                        mainActivity.J = true;
                        mainActivity.K = (String) ref$ObjectRef.element;
                    }
                    mainActivity.E();
                    h hVar = h.a;
                    boolean z2 = MainActivity.P;
                    h.d(i12 + " AdDealay：" + xj6.d());
                    break;
                }
                break;
            case 12:
                ((MaxAdPlacer) this.c).a(this.b, (Collection) this.d);
                break;
            case 13:
                LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) this.c;
                int i13 = this.b;
                NovelReadFragment novelReadFragment = (NovelReadFragment) this.d;
                if (linearLayoutManager2 != null) {
                    linearLayoutManager2.scrollToPositionWithOffset(i13, 0);
                }
                novelReadFragment.y().w().f(0);
                break;
            case 14:
                int i14 = this.b;
                qf7 qf7Var = (qf7) this.c;
                lp0 lp0Var = (lp0) this.d;
                if (i14 == qf7Var.e && !qf7Var.d) {
                    qf7Var.c = true;
                    lp0Var.invoke();
                    break;
                }
                break;
            case 15:
                int i15 = this.b;
                qf7 qf7Var2 = (qf7) this.c;
                Function0 function0 = (Function0) this.d;
                if (i15 == qf7Var2.e) {
                    function0.invoke();
                }
                break;
            case 16:
                int i16 = this.b;
                com.newleaf.app.android.victor.player.opening.h hVar2 = (com.newleaf.app.android.victor.player.opening.h) this.c;
                v16 v16Var = (v16) this.d;
                if (i16 == hVar2.v) {
                    hVar2.f2228i = v16Var;
                    hVar2.a();
                    break;
                }
                break;
            case 17:
                InteractCatalogBean interactCatalogBean = (InteractCatalogBean) this.c;
                int i17 = this.b;
                PlayerContainerFragment playerContainerFragment = (PlayerContainerFragment) this.d;
                if (interactCatalogBean.is_lock() == 1 && i17 == playerContainerFragment.j) {
                    playerContainerFragment.i0(false);
                } else {
                    playerContainerFragment.j = i17;
                    ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                    ps7 ps7Var = playerContainerFragment.J().V;
                    ps7Var.getClass();
                    ps7Var.f = System.currentTimeMillis();
                }
                break;
            case 18:
                PvPage pvPage = (PvPage) this.c;
                int i18 = this.b;
                String str3 = (String) this.d;
                ArrayList arrayList2 = od8.b;
                int size = arrayList2.size();
                while (true) {
                    if (i2 >= size) {
                        obj = null;
                        break;
                    }
                    obj = arrayList2.get(i2);
                    i2++;
                    md8 md8Var = (md8) obj;
                    if (md8Var.a == pvPage && md8Var.b == i18 && TextUtils.equals(str3, md8Var.c)) {
                        break;
                    }
                }
                md8 md8Var2 = (md8) obj;
                if (md8Var2 != null) {
                    jd8 jd8Var = md8Var2.d;
                    yt9 yt9Var = jd8Var.b;
                    if (yt9Var != null) {
                        yt9Var.h(null);
                    }
                    md8Var2.a(true);
                    jd8Var.a.clear();
                }
                break;
            case 19:
                SdkProperties.lambda$notifyInitializationFailed$3((InitializationListener) this.c, this.b, (String) this.d);
                break;
            case 20:
                ((TJCurrency) this.c).a(this.b, (TJSpendCurrencyListener) this.d);
                break;
            case 21:
                ((TJCurrency) this.c).a(this.b, (TJAwardCurrencyListener) this.d);
                break;
            case 22:
                ((TapjoyConnectCore) this.c).a(this.b, (String) this.d);
                break;
            case 23:
                String[] strArr = (String[]) this.c;
                TextView textView = (TextView) this.d;
                int i19 = this.b;
                ArrayList arrayList3 = new ArrayList(strArr.length);
                int length = strArr.length;
                while (i2 < length) {
                    arrayList3.add(Integer.valueOf(Color.parseColor(strArr[i2])));
                    i2++;
                }
                int[] iArrP0 = CollectionsKt.p0(arrayList3);
                float fMeasureText = textView.getPaint().measureText(textView.getText().toString());
                if (i19 == 0) {
                    paddingStart = textView.getPaddingStart();
                    paddingEnd = fMeasureText - textView.getPaddingEnd();
                    paddingTop = 0.0f;
                    height = 0.0f;
                } else {
                    paddingTop = textView.getPaddingTop();
                    height = textView.getHeight() - textView.getPaddingBottom();
                    paddingStart = 0.0f;
                    paddingEnd = 0.0f;
                }
                textView.getPaint().setShader(new LinearGradient(paddingStart, paddingTop, paddingEnd, height, iArrP0, (float[]) null, Shader.TileMode.CLAMP));
                textView.invalidate();
                break;
            case 24:
                ToastModule.show$lambda$0((ToastModule) this.c, (String) this.d, this.b);
                break;
            case 25:
                i.a((j) this.c, (Bitmap) this.d, this.b);
                break;
            case 26:
                ((t) this.c).a(this.b, (s) this.d);
                break;
            case 27:
                x2.b((AppLovinAdRewardListener) this.c, (AppLovinAd) this.d, this.b);
                break;
            default:
                x2.b((AppLovinPostbackListener) this.c, (String) this.d, this.b);
                break;
        }
    }

    public /* synthetic */ u11(Object obj, int i2, Object obj2, int i3) {
        this.a = i3;
        this.c = obj;
        this.b = i2;
        this.d = obj2;
    }

    public /* synthetic */ u11(Object obj, Object obj2, int i2, int i3) {
        this.a = i3;
        this.c = obj;
        this.d = obj2;
        this.b = i2;
    }
}
