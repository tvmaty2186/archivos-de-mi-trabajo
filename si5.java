package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import coil.decode.DataSource;
import coil.intercept.b;
import coil.memory.MemoryCache$Key;
import coil.size.Scale;
import com.bumptech.glide.manager.SupportRequestManagerFragment;
import com.cms.ad.sdk.api.AdValue;
import com.cms.ad.sdk.api.OnPaidEventListener;
import com.cms.ad.sdk.api.interstitial.InterstitialAd;
import com.google.ads.mediation.unity.UnityMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.rtb.SignalCallbacks;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.library.widget.MyListEditView;
import com.newleaf.app.android.victor.library.widget.NewMyListWatchListEditView;
import com.newleaf.app.android.victor.profile.rewards.EarnRewardsActivity;
import com.newleaf.app.android.victor.view.floatview.Test3WatchTaskFloatChildView;
import com.newleaf.app.android.victor.view.floatview.Test3WatchTaskFloatView;
import com.newleaf.app.android.victor.view.floatview.c;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import com.unity3d.ads.IUnityAdsTokenListener;
import io.bidmachine.InternalNetworkInitializationCallback;
import io.bidmachine.NetworkAdapter;
import io.bidmachine.NetworkInitializationCallback;
import io.bidmachine.iab.mraid.MraidView;
import io.bidmachine.iab.mraid.d;
import io.bidmachine.iab.mraid.e;
import io.bidmachine.iab.vast.activity.VastView;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class si5 implements t86, np6, zq5, NetworkInitializationCallback, v27, x34, yp4, bq8, OnPaidEventListener, er8, u83, qv8, ee0, IUnityAdsTokenListener {
    public final /* synthetic */ int a;
    public Object b;

    public si5(int i2) {
        this.a = i2;
        switch (i2) {
            case 5:
                break;
            case 12:
                this.b = new xp3(1);
                break;
            case 18:
                long[] jArr = e69.a;
                this.b = new sr6();
                break;
            case 24:
                this.b = new SparseArray();
                break;
            case 25:
                this.b = new SparseIntArray();
                break;
            default:
                this.b = new HashSet();
                break;
        }
    }

    public static si5 A() {
        return new si5(new a53(String.valueOf(' '), 2), 0);
    }

    public static d2a y(o35 o35Var, vt4 vt4Var, MemoryCache$Key memoryCache$Key, pg6 pg6Var) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(vt4Var.a.getResources(), pg6Var.a);
        DataSource dataSource = DataSource.MEMORY_CACHE;
        Map map = pg6Var.b;
        Object obj = map.get("coil#disk_cache_key");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("coil#is_sampled");
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        boolean z = false;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Bitmap.Config[] configArr = i.a;
        if ((o35Var instanceof b) && ((b) o35Var).g) {
            z = true;
        }
        return new d2a(bitmapDrawable, vt4Var, dataSource, memoryCache$Key, str, zBooleanValue, z);
    }

    public boolean B(Object obj, Object obj2) {
        sr6 sr6Var = (sr6) this.b;
        Object objE = sr6Var.e(obj);
        if (objE == null) {
            return false;
        }
        if (!(objE instanceof ur6)) {
            if (!objE.equals(obj2)) {
                return false;
            }
            sr6Var.g(obj);
            return true;
        }
        ur6 ur6Var = (ur6) objE;
        boolean zJ = ur6Var.j(obj2);
        if (zJ && ur6Var.b()) {
            sr6Var.g(obj);
        }
        return zJ;
    }

    public void C(Object obj) {
        boolean zB;
        sr6 sr6Var = (sr6) this.b;
        long[] jArr = sr6Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j = jArr[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j) < 128) {
                        int i5 = (i2 << 3) + i4;
                        Object obj2 = sr6Var.b[i5];
                        Object obj3 = sr6Var.c[i5];
                        if (obj3 instanceof ur6) {
                            ur6 ur6Var = (ur6) obj3;
                            ur6Var.j(obj);
                            zB = ur6Var.b();
                        } else {
                            zB = obj3 == obj;
                        }
                        if (zB) {
                            sr6Var.h(i5);
                        }
                    }
                    j >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    @Override // defpackage.np6
    public void D(MraidView mraidView, yq4 yq4Var) {
        e.a("MraidInterstitial", "ViewListener - onExpired (%s)", yq4Var);
        d dVar = (d) this.b;
        dp6 dp6Var = dVar.f;
        if (dp6Var != null) {
            dp6Var.n(dVar, yq4Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0040 A[PHI: r5
      0x0040: PHI (r5v3 vn2) = (r5v2 vn2), (r5v6 vn2) binds: [B:16:0x0034, B:18:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:9:0x0022 A[PHI: r5
      0x0022: PHI (r5v8 vn2) = (r5v7 vn2), (r5v11 vn2) binds: [B:6:0x0016, B:8:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    public si5 E(yq8 yq8Var) {
        vn2 vn2Var;
        boolean z;
        vn2 vn2Var2 = vn2.c;
        vn2[] vn2VarArr = vn2.f4396h;
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) this.b;
        if (yq8Var.equals(smartRefreshLayout.t0)) {
            vn2 vn2Var3 = smartRefreshLayout.j0;
            boolean z2 = vn2Var3.a;
            if (z2) {
                if (z2) {
                    vn2Var3 = vn2VarArr[vn2Var3.b - 1];
                    if (!vn2Var3.a) {
                        vn2Var2 = vn2Var3;
                    }
                } else {
                    vn2Var2 = vn2Var3;
                }
                smartRefreshLayout.j0 = vn2Var2;
                return this;
            }
        } else if (yq8Var.equals(smartRefreshLayout.u0) && (z = (vn2Var = smartRefreshLayout.l0).a)) {
            if (z) {
                vn2Var = vn2VarArr[vn2Var.b - 1];
                if (!vn2Var.a) {
                    vn2Var2 = vn2Var;
                }
            } else {
                vn2Var2 = vn2Var;
            }
            smartRefreshLayout.l0 = vn2Var2;
        }
        return this;
    }

    public void F(RefreshState refreshState) {
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) this.b;
        boolean z = smartRefreshLayout.H;
        switch (do9.a[refreshState.ordinal()]) {
            case 1:
                RefreshState refreshState2 = smartRefreshLayout.z0;
                RefreshState refreshState3 = RefreshState.None;
                if (refreshState2 != refreshState3 && smartRefreshLayout.b == 0) {
                    smartRefreshLayout.y(refreshState3);
                } else if (smartRefreshLayout.b != 0) {
                    t(0);
                }
                break;
            case 2:
                if (!smartRefreshLayout.z0.isOpening && smartRefreshLayout.v(smartRefreshLayout.B)) {
                    smartRefreshLayout.y(RefreshState.PullDownToRefresh);
                } else {
                    smartRefreshLayout.setViceState(RefreshState.PullDownToRefresh);
                }
                break;
            case 3:
                if (smartRefreshLayout.v(smartRefreshLayout.C)) {
                    RefreshState refreshState4 = smartRefreshLayout.z0;
                    if (!refreshState4.isOpening && !refreshState4.isFinishing && (!smartRefreshLayout.T || !z || !smartRefreshLayout.U)) {
                        smartRefreshLayout.y(RefreshState.PullUpToLoad);
                    }
                }
                smartRefreshLayout.setViceState(RefreshState.PullUpToLoad);
                break;
            case 4:
                if (!smartRefreshLayout.z0.isOpening && smartRefreshLayout.v(smartRefreshLayout.B)) {
                    smartRefreshLayout.y(RefreshState.PullDownCanceled);
                    F(RefreshState.None);
                } else {
                    smartRefreshLayout.setViceState(RefreshState.PullDownCanceled);
                }
                break;
            case 5:
                if (!smartRefreshLayout.v(smartRefreshLayout.C) || smartRefreshLayout.z0.isOpening || (smartRefreshLayout.T && z && smartRefreshLayout.U)) {
                    smartRefreshLayout.setViceState(RefreshState.PullUpCanceled);
                } else {
                    smartRefreshLayout.y(RefreshState.PullUpCanceled);
                    F(RefreshState.None);
                }
                break;
            case 6:
                if (!smartRefreshLayout.z0.isOpening && smartRefreshLayout.v(smartRefreshLayout.B)) {
                    smartRefreshLayout.y(RefreshState.ReleaseToRefresh);
                } else {
                    smartRefreshLayout.setViceState(RefreshState.ReleaseToRefresh);
                }
                break;
            case 7:
                if (smartRefreshLayout.v(smartRefreshLayout.C)) {
                    RefreshState refreshState5 = smartRefreshLayout.z0;
                    if (!refreshState5.isOpening && !refreshState5.isFinishing && (!smartRefreshLayout.T || !z || !smartRefreshLayout.U)) {
                        smartRefreshLayout.y(RefreshState.ReleaseToLoad);
                    }
                }
                smartRefreshLayout.setViceState(RefreshState.ReleaseToLoad);
                break;
            case 8:
                if (!smartRefreshLayout.z0.isOpening && smartRefreshLayout.v(smartRefreshLayout.B)) {
                    smartRefreshLayout.y(RefreshState.ReleaseToTwoLevel);
                } else {
                    smartRefreshLayout.setViceState(RefreshState.ReleaseToTwoLevel);
                }
                break;
            case 9:
                if (!smartRefreshLayout.z0.isOpening && smartRefreshLayout.v(smartRefreshLayout.B)) {
                    smartRefreshLayout.y(RefreshState.RefreshReleased);
                } else {
                    smartRefreshLayout.setViceState(RefreshState.RefreshReleased);
                }
                break;
            case 10:
                if (!smartRefreshLayout.z0.isOpening && smartRefreshLayout.v(smartRefreshLayout.C)) {
                    smartRefreshLayout.y(RefreshState.LoadReleased);
                } else {
                    smartRefreshLayout.setViceState(RefreshState.LoadReleased);
                }
                break;
            case 11:
                smartRefreshLayout.setStateRefreshing(true);
                break;
            case 12:
                smartRefreshLayout.setStateLoading(true);
                break;
            default:
                smartRefreshLayout.y(refreshState);
                break;
        }
    }

    @Override // defpackage.np6
    public void J(MraidView mraidView) {
        e.a("MraidInterstitial", "ViewListener - onClose", new Object[0]);
        d dVar = (d) this.b;
        dVar.c.set(true);
        d.b(dVar);
        if (dVar.f3165h) {
            return;
        }
        dVar.f3165h = true;
        dp6 dp6Var = dVar.f;
        if (dp6Var != null) {
            dp6Var.m(dVar);
        }
        if (dVar.j) {
            dVar.d();
        }
    }

    @Override // defpackage.zq5
    public void a() {
        com.newleaf.app.android.victor.library.viewmodel.d viewModel;
        ArrayList arrayList;
        LiveEventBus.get(EventBusConfigKt.EVENT_IS_EDIT_STYLE).post(Boolean.FALSE);
        MyListEditView myListEditView = (MyListEditView) this.b;
        com.newleaf.app.android.victor.library.viewmodel.d viewModel2 = myListEditView.getViewModel();
        if (((viewModel2 == null || (arrayList = viewModel2.f2122h) == null) ? 0 : arrayList.size()) == 0 || (viewModel = myListEditView.getViewModel()) == null) {
            return;
        }
        viewModel.l();
    }

    @Override // defpackage.np6
    public void b(MraidView mraidView, String str, uq4 uq4Var) {
        e.a("MraidInterstitial", "ViewListener - onCalendarEvent (%s)", str);
        d dVar = (d) this.b;
        dp6 dp6Var = dVar.f;
        if (dp6Var != null) {
            dp6Var.h(dVar, str, uq4Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.v27
    public void c(boolean z) {
        com.newleaf.app.android.victor.library.viewmodel.e eVar;
        ObservableArrayList observableArrayList;
        NewMyListWatchListEditView newMyListWatchListEditView = (NewMyListWatchListEditView) this.b;
        LinkedHashSet linkedHashSet = newMyListWatchListEditView.v;
        com.newleaf.app.android.victor.library.viewmodel.e eVar2 = newMyListWatchListEditView.viewModel;
        if (eVar2 != null) {
            eVar2.A = z;
        }
        linkedHashSet.clear();
        if (z && (eVar = newMyListWatchListEditView.viewModel) != null && (observableArrayList = eVar.w) != null) {
            int size = observableArrayList.size();
            int i2 = 0;
            while (i2 < size) {
                T t = observableArrayList.get(i2);
                i2++;
                String id = ((SeriesCombineInfo) t).getId();
                if (id != null) {
                    linkedHashSet.add(id);
                }
            }
        }
        newMyListWatchListEditView.t();
    }

    @Override // defpackage.np6
    public void d(MraidView mraidView, String str, uq4 uq4Var) {
        e.a("MraidInterstitial", "ViewListener - onOpenBrowser (%s)", str);
        d dVar = (d) this.b;
        dp6 dp6Var = dVar.f;
        if (dp6Var != null) {
            dp6Var.i(dVar, str, uq4Var);
        }
    }

    @Override // defpackage.bq8
    public boolean e() {
        return !((RecyclerView) ((ee6) this.b).b).canScrollVertically(1);
    }

    @Override // defpackage.np6
    public void h(MraidView mraidView, yq4 yq4Var) {
        e.a("MraidInterstitial", "ViewListener - onLoadFailed (%s)", yq4Var);
        d dVar = (d) this.b;
        d.b(dVar);
        dVar.g = false;
        dVar.f3166i = true;
        dp6 dp6Var = dVar.f;
        if (dp6Var != null) {
            dp6Var.p(dVar, yq4Var);
        }
    }

    @Override // defpackage.np6
    public void i(MraidView mraidView) {
        e.a("MraidInterstitial", "ViewListener - onShown", new Object[0]);
        d dVar = (d) this.b;
        dVar.b.set(true);
        dp6 dp6Var = dVar.f;
        if (dp6Var != null) {
            dp6Var.k(dVar);
        }
    }

    @Override // defpackage.np6
    public void j(MraidView mraidView, String str) {
        e.a("MraidInterstitial", "ViewListener - onPlayVideo (%s)", str);
        d dVar = (d) this.b;
        dp6 dp6Var = dVar.f;
        if (dp6Var != null) {
            dp6Var.v(dVar, str);
        }
    }

    @Override // defpackage.yp4
    public void k(int i2, int i3) {
        lo8.c((lo8) this.b, i2, i3);
    }

    public void l(float f, int i2, int i3) {
        VastView vastView = (VastView) this.b;
        String str = vastView.a;
        LinkedList linkedList = vastView.T;
        if (linkedList.size() == 2 && ((Integer) linkedList.getFirst()).intValue() > ((Integer) linkedList.getLast()).intValue()) {
            uza.b(str, "Playing progressing error: seek", new Object[0]);
            linkedList.removeFirst();
        }
        if (linkedList.size() == 19) {
            Integer num = (Integer) linkedList.getFirst();
            int iIntValue = num.intValue();
            Integer num2 = (Integer) linkedList.getLast();
            int iIntValue2 = num2.intValue();
            uza.a(str, "Playing progressing position: last=%d, first=%d)", num2, num);
            if (iIntValue2 > iIntValue) {
                linkedList.removeFirst();
            } else {
                int i4 = vastView.U + 1;
                vastView.U = i4;
                if (i4 >= 3) {
                    vastView.o(yq4.a("Playing progressing error: video hang detected"));
                    return;
                }
            }
        }
        try {
            linkedList.addLast(Integer.valueOf(i3));
            if (i2 == 0 || i3 <= 0 || vastView.l == null) {
                return;
            }
            uza.a(str, "Playing progressing percent: %s", Float.valueOf(f));
            if (vastView.V < f) {
                vastView.V = f;
                int i5 = i2 / 1000;
                vastView.l.h(f, Math.min(i5, (int) Math.ceil(i3 / 1000.0f)), i5);
            }
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.np6
    public void m(MraidView mraidView, yq4 yq4Var) {
        e.a("MraidInterstitial", "ViewListener - onShowFailed (%s)", yq4Var);
        d dVar = (d) this.b;
        d.b(dVar);
        dVar.g = false;
        dVar.f3166i = true;
        dVar.c(yq4Var);
    }

    @Override // defpackage.bq8
    public boolean n() {
        return !((RecyclerView) ((ee6) this.b).b).canScrollVertically(-1);
    }

    @Override // defpackage.u83
    public boolean o(Object obj, File file, ih7 ih7Var) throws Throwable {
        InputStream inputStream = (InputStream) obj;
        a36 a36Var = (a36) this.b;
        byte[] bArr = (byte[]) a36Var.d(65536, byte[].class);
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            while (true) {
                try {
                    int i2 = inputStream.read(bArr);
                    if (i2 == -1) {
                        break;
                    }
                    fileOutputStream2.write(bArr, 0, i2);
                } catch (IOException unused) {
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    a36Var.h(bArr);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    a36Var.h(bArr);
                    throw th;
                }
            }
            fileOutputStream2.close();
            try {
                fileOutputStream2.close();
            } catch (IOException unused4) {
            }
            a36Var.h(bArr);
            return true;
        } catch (IOException unused5) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // defpackage.ee0
    public void onClick(View view) {
        Test3WatchTaskFloatChildView test3WatchTaskFloatChildView;
        view.getClass();
        if (ji1.t() || (test3WatchTaskFloatChildView = ((Test3WatchTaskFloatView) this.b).B) == null) {
            return;
        }
        if (test3WatchTaskFloatChildView.getContext() instanceof Activity) {
            Context context = test3WatchTaskFloatChildView.getContext();
            context.getClass();
            Activity activityB = a.b(context);
            Activity activity = activityB != null ? activityB : null;
            if (activity != null) {
                int i2 = EarnRewardsActivity.H;
                mf9.p(activity, "player", 8);
            }
        } else {
            int i3 = EarnRewardsActivity.H;
            Context context2 = test3WatchTaskFloatChildView.getContext();
            context2.getClass();
            mf9.m(context2, "player", null, 24);
        }
        c cVar = test3WatchTaskFloatChildView.c;
        if (cVar != null) {
            cVar.d("click");
        }
    }

    @Override // io.bidmachine.NetworkInitializationCallback
    public void onFail(String str) {
        NetworkAdapter networkAdapter = (NetworkAdapter) this.b;
        networkAdapter.isInitialized.set(false);
        networkAdapter.isInitializing.set(false);
        Iterator it = networkAdapter.initializeCallbackSet.iterator();
        while (it.hasNext()) {
            ((InternalNetworkInitializationCallback) it.next()).onFail(networkAdapter, str);
        }
        networkAdapter.initializeCallbackSet.clear();
    }

    @Override // com.cms.ad.sdk.api.OnPaidEventListener
    public void onPaidEvent(AdValue adValue) {
        adValue.getClass();
        AdFromChannel adFromChannel = com.newleaf.app.android.victor.ad.cmsAd.c.a;
        com.newleaf.app.android.victor.ad.cmsAd.c.a((InterstitialAd) this.b, adValue.getValueMicros());
    }

    @Override // io.bidmachine.NetworkInitializationCallback
    public void onSuccess() {
        NetworkAdapter networkAdapter = (NetworkAdapter) this.b;
        networkAdapter.isInitialized.set(true);
        networkAdapter.isInitializing.set(false);
        Iterator it = networkAdapter.initializeCallbackSet.iterator();
        while (it.hasNext()) {
            ((InternalNetworkInitializationCallback) it.next()).onSuccess(networkAdapter);
        }
        networkAdapter.initializeCallbackSet.clear();
    }

    @Override // com.unity3d.ads.IUnityAdsTokenListener
    public void onUnityAdsTokenReady(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        SignalCallbacks signalCallbacks = (SignalCallbacks) this.b;
        if (zIsEmpty) {
            signalCallbacks.onFailure(new AdError(112, "Unity Ads returned a null or empty bidding token.", UnityMediationAdapter.ADAPTER_ERROR_DOMAIN));
        } else {
            signalCallbacks.onSuccess(str);
        }
    }

    @Override // defpackage.v27
    public void p() {
        NewMyListWatchListEditView newMyListWatchListEditView = (NewMyListWatchListEditView) this.b;
        if (newMyListWatchListEditView.v.isEmpty()) {
            return;
        }
        Context context = newMyListWatchListEditView.getContext();
        context.getClass();
        Activity activityB = a.b(context);
        if (activityB != null) {
            new w17(activityB, new ks6(newMyListWatchListEditView, 9)).show();
        }
    }

    public void q(Object obj, Object obj2) {
        sr6 sr6Var = (sr6) this.b;
        int iD = sr6Var.d(obj);
        boolean z = iD < 0;
        Object obj3 = z ? null : sr6Var.c[iD];
        if (obj3 != null) {
            if (obj3 instanceof ur6) {
                ((ur6) obj3).d(obj2);
            } else if (obj3 != obj2) {
                ur6 ur6Var = new ur6();
                ur6Var.d(obj3);
                ur6Var.d(obj2);
                obj2 = ur6Var;
            }
            obj2 = obj3;
        }
        if (!z) {
            sr6Var.c[iD] = obj2;
            return;
        }
        int i2 = ~iD;
        sr6Var.b[i2] = obj;
        sr6Var.c[i2] = obj2;
    }

    @Override // defpackage.np6
    public void r(MraidView mraidView, h78 h78Var) {
        e.a("MraidInterstitial", "ViewListener - onOpenPrivacySheet (%s)", h78Var.toString());
        d dVar = (d) this.b;
        dp6 dp6Var = dVar.f;
        if (dp6Var != null) {
            dp6Var.u(dVar, h78Var);
        }
    }

    public void s(int i2, boolean z) {
        xp3 xp3Var = (xp3) this.b;
        if (z) {
            xp3Var.a(i2);
        } else {
            xp3Var.getClass();
        }
    }

    public ValueAnimator t(int i2) {
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) this.b;
        return smartRefreshLayout.m(i2, 0, smartRefreshLayout.z, smartRefreshLayout.f);
    }

    public String toString() {
        switch (this.a) {
            case 22:
                return super.toString() + "{fragment=" + ((SupportRequestManagerFragment) this.b) + "}";
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0157 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0144 A[PHI: r16 r18
      0x0144: PHI (r16v1 pg6) = (r16v0 pg6), (r16v0 pg6), (r16v2 pg6) binds: [B:89:0x0141, B:84:0x0135, B:77:0x0122] A[DONT_GENERATE, DONT_INLINE]
      0x0144: PHI (r18v2 double) = (r18v1 double), (r18v1 double), (r18v3 double) binds: [B:89:0x0141, B:84:0x0135, B:77:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:99:0x0152 A[PHI: r16
      0x0152: PHI (r16v3 pg6) = (r16v1 pg6), (r16v1 pg6), (r16v5 pg6) binds: [B:98:0x0150, B:94:0x0149, B:53:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    public pg6 u(vt4 vt4Var, MemoryCache$Key memoryCache$Key, jm9 jm9Var, Scale scale) {
        pg6 pg6VarS;
        double d;
        pg6 pg6Var;
        boolean zEquals;
        pg6 pg6Var2;
        if (vt4Var.n.getReadEnabled()) {
            rg6 rg6Var = (rg6) ((coil.b) this.b).f469h.getValue();
            if (rg6Var != null) {
                ln8 ln8Var = (ln8) rg6Var;
                pg6VarS = ln8Var.a.s(memoryCache$Key);
                if (pg6VarS == null) {
                    m10 m10Var = ln8Var.b;
                    synchronized (m10Var) {
                        try {
                            ArrayList arrayList = (ArrayList) ((LinkedHashMap) m10Var.c).get(memoryCache$Key);
                            if (arrayList == null) {
                                pg6VarS = null;
                            } else {
                                int size = arrayList.size();
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= size) {
                                        pg6Var2 = null;
                                        break;
                                    }
                                    rn8 rn8Var = (rn8) arrayList.get(i2);
                                    Bitmap bitmap = (Bitmap) rn8Var.b.get();
                                    pg6Var2 = bitmap != null ? new pg6(bitmap, rn8Var.c) : null;
                                    if (pg6Var2 != null) {
                                        break;
                                    }
                                    i2++;
                                }
                                int i3 = m10Var.b;
                                m10Var.b = i3 + 1;
                                if (i3 >= 10) {
                                    m10Var.k();
                                }
                                pg6VarS = pg6Var2;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } else {
                pg6VarS = null;
            }
            if (pg6VarS != null) {
                Bitmap bitmap2 = pg6VarS.a;
                Bitmap.Config config = bitmap2.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                if (rl7.a0(vt4Var, config)) {
                    Object obj = pg6VarS.b.get("coil#is_sampled");
                    Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    if (Intrinsics.b(jm9Var, jm9.c)) {
                        pg6Var = null;
                        if (zBooleanValue) {
                            zEquals = false;
                        } else {
                            zEquals = true;
                        }
                    } else {
                        String str = memoryCache$Key.getExtras().get("coil#transformation_size");
                        if (str != null) {
                            zEquals = str.equals(jm9Var.toString());
                        } else {
                            int width = bitmap2.getWidth();
                            int height = bitmap2.getHeight();
                            d12 d12Var = jm9Var.a;
                            int i4 = d12Var instanceof tn2 ? ((tn2) d12Var).q : Integer.MAX_VALUE;
                            d12 d12Var2 = jm9Var.b;
                            int i5 = d12Var2 instanceof tn2 ? ((tn2) d12Var2).q : Integer.MAX_VALUE;
                            double dI = yzb.i(width, height, i4, i5, scale);
                            boolean zA = g.a(vt4Var);
                            if (zA) {
                                double d2 = dI > 1.0d ? 1.0d : dI;
                                pg6Var = null;
                                d = 1.0d;
                                if (Math.abs(((double) i4) - (((double) width) * d2)) > 1.0d && Math.abs(((double) i5) - (d2 * ((double) height))) > 1.0d) {
                                    if ((dI == d && !zA) || (dI > d && zBooleanValue)) {
                                        zEquals = false;
                                    }
                                }
                            } else {
                                d = 1.0d;
                                pg6Var = null;
                                if ((i4 != Integer.MIN_VALUE && i4 != Integer.MAX_VALUE && Math.abs(i4 - width) > 1) || (i5 != Integer.MIN_VALUE && i5 != Integer.MAX_VALUE && Math.abs(i5 - height) > 1)) {
                                    if (dI == d) {
                                        zEquals = false;
                                    } else {
                                        zEquals = false;
                                    }
                                }
                            }
                            zEquals = true;
                        }
                    }
                    if (zEquals) {
                        return pg6VarS;
                    }
                    return pg6Var;
                }
                zEquals = false;
                pg6Var = null;
                if (zEquals) {
                    return pg6VarS;
                }
                return pg6Var;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0094  */
    public si5 v(int i2, boolean z) {
        float f;
        v57 v57Var;
        v57 v57Var2;
        int i3;
        boolean z2;
        ar8 ar8Var;
        br8 br8Var;
        ar8 ar8Var2;
        yq8 yq8Var;
        yq8 yq8Var2;
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) this.b;
        boolean z3 = smartRefreshLayout.G;
        boolean z4 = smartRefreshLayout.F;
        si5 si5Var = smartRefreshLayout.y0;
        if (smartRefreshLayout.b != i2 || (((yq8Var = smartRefreshLayout.t0) != null && ((SimpleComponent) yq8Var).a()) || ((yq8Var2 = smartRefreshLayout.u0) != null && ((SimpleComponent) yq8Var2).a()))) {
            int i4 = smartRefreshLayout.b;
            smartRefreshLayout.b = i2;
            if (z) {
                RefreshState refreshState = smartRefreshLayout.A0;
                if (refreshState.isDragging || refreshState.isOpening) {
                    if (i2 > smartRefreshLayout.i0 * smartRefreshLayout.q0) {
                        if (smartRefreshLayout.z0 != RefreshState.ReleaseToTwoLevel) {
                            si5Var.F(RefreshState.ReleaseToRefresh);
                        }
                    } else if ((-i2) > smartRefreshLayout.k0 * smartRefreshLayout.r0 && !smartRefreshLayout.T) {
                        si5Var.F(RefreshState.ReleaseToLoad);
                    } else if (i2 < 0 && !smartRefreshLayout.T) {
                        si5Var.F(RefreshState.PullUpToLoad);
                    } else if (i2 > 0) {
                        si5Var.F(RefreshState.PullDownToRefresh);
                    }
                }
            }
            zq8 zq8Var = smartRefreshLayout.v0;
            or9 or9Var = or9.c;
            if (zq8Var != null) {
                if (i2 < 0) {
                    i3 = 0;
                    z2 = false;
                } else {
                    if (smartRefreshLayout.w(z4, smartRefreshLayout.t0)) {
                        i3 = i2;
                    } else if (i4 < 0) {
                        i3 = 0;
                    } else {
                        i3 = 0;
                        z2 = false;
                    }
                    z2 = true;
                }
                if (i2 <= 0) {
                    if (smartRefreshLayout.w(z3, smartRefreshLayout.u0)) {
                        i3 = i2;
                    } else if (i4 > 0) {
                        i3 = 0;
                    }
                    z2 = true;
                }
                if (z2) {
                    smartRefreshLayout.v0.d(i3, smartRefreshLayout.s, smartRefreshLayout.t);
                    if (smartRefreshLayout.T && smartRefreshLayout.U && smartRefreshLayout.H && (ar8Var2 = smartRefreshLayout.u0) != null && ar8Var2.getSpinnerStyle() == or9Var && smartRefreshLayout.v(smartRefreshLayout.C)) {
                        smartRefreshLayout.u0.getView().setTranslationY(Math.max(0, i3));
                    }
                    boolean z5 = smartRefreshLayout.D;
                    or9 or9Var2 = or9.d;
                    boolean z6 = (z5 && (br8Var = smartRefreshLayout.t0) != null && br8Var.getSpinnerStyle() == or9Var2) || smartRefreshLayout.C0 != 0;
                    boolean z7 = (smartRefreshLayout.E && (ar8Var = smartRefreshLayout.u0) != null && ar8Var.getSpinnerStyle() == or9Var2) || smartRefreshLayout.D0 != 0;
                    if ((z6 && (i3 >= 0 || i4 > 0)) || (z7 && (i3 <= 0 || i4 < 0))) {
                        smartRefreshLayout.invalidate();
                    }
                }
            }
            if ((i2 >= 0 || i4 > 0) && smartRefreshLayout.t0 != null) {
                int iMax = Math.max(i2, 0);
                int i5 = smartRefreshLayout.i0;
                int i6 = (int) (i5 * smartRefreshLayout.o0);
                float f2 = (iMax * 1.0f) / (i5 == 0 ? 1 : i5);
                if (smartRefreshLayout.v(smartRefreshLayout.B)) {
                    f = 1.0f;
                } else {
                    f = 1.0f;
                    if (smartRefreshLayout.z0 == RefreshState.RefreshFinish && !z) {
                    }
                    if (i4 != smartRefreshLayout.b && (v57Var = smartRefreshLayout.b0) != null && smartRefreshLayout.t0 != null) {
                        v57Var.getClass();
                    }
                }
                if (i4 != smartRefreshLayout.b) {
                    or9 spinnerStyle = smartRefreshLayout.t0.getSpinnerStyle();
                    br8 br8Var2 = smartRefreshLayout.t0;
                    if (spinnerStyle == or9Var) {
                        br8Var2.getView().setTranslationY(smartRefreshLayout.b);
                        if (smartRefreshLayout.C0 != 0 && smartRefreshLayout.w0 != null && !smartRefreshLayout.w(z4, smartRefreshLayout.t0)) {
                            smartRefreshLayout.invalidate();
                        }
                    } else if (br8Var2.getSpinnerStyle().b) {
                        View view = smartRefreshLayout.t0.getView();
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : SmartRefreshLayout.J0;
                        view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max((smartRefreshLayout.b - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), 1073741824));
                        int i7 = marginLayoutParams.leftMargin;
                        int i8 = marginLayoutParams.topMargin + smartRefreshLayout.m0;
                        view.layout(i7, i8, view.getMeasuredWidth() + i7, view.getMeasuredHeight() + i8);
                    }
                    ((SimpleComponent) smartRefreshLayout.t0).d(z, f2, iMax, i5, i6);
                }
                if (z && ((SimpleComponent) smartRefreshLayout.t0).a()) {
                    int i9 = (int) smartRefreshLayout.j;
                    int width = smartRefreshLayout.getWidth();
                    ((SimpleComponent) smartRefreshLayout.t0).c(smartRefreshLayout.j / (width == 0 ? 1 : width), i9, width);
                }
                if (i4 != smartRefreshLayout.b) {
                    v57Var.getClass();
                }
            } else {
                f = 1.0f;
            }
            if ((i2 <= 0 || i4 < 0) && smartRefreshLayout.u0 != null) {
                int i10 = -Math.min(i2, 0);
                int i11 = smartRefreshLayout.k0;
                int i12 = (int) (i11 * smartRefreshLayout.p0);
                float f3 = (i10 * f) / (i11 == 0 ? 1 : i11);
                if (smartRefreshLayout.v(smartRefreshLayout.C) || (smartRefreshLayout.z0 == RefreshState.LoadFinish && !z)) {
                    if (i4 != smartRefreshLayout.b) {
                        or9 spinnerStyle2 = smartRefreshLayout.u0.getSpinnerStyle();
                        ar8 ar8Var3 = smartRefreshLayout.u0;
                        if (spinnerStyle2 == or9Var) {
                            ar8Var3.getView().setTranslationY(smartRefreshLayout.b);
                            if (smartRefreshLayout.D0 != 0 && smartRefreshLayout.w0 != null && !smartRefreshLayout.w(z3, smartRefreshLayout.u0)) {
                                smartRefreshLayout.invalidate();
                            }
                        } else if (ar8Var3.getSpinnerStyle().b) {
                            View view2 = smartRefreshLayout.u0.getView();
                            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : SmartRefreshLayout.J0;
                            view2.measure(View.MeasureSpec.makeMeasureSpec(view2.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(((-smartRefreshLayout.b) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0), 1073741824));
                            int i13 = marginLayoutParams2.leftMargin;
                            int measuredHeight = (smartRefreshLayout.getMeasuredHeight() + marginLayoutParams2.topMargin) - smartRefreshLayout.n0;
                            view2.layout(i13, measuredHeight - view2.getMeasuredHeight(), view2.getMeasuredWidth() + i13, measuredHeight);
                        }
                        ((SimpleComponent) smartRefreshLayout.u0).d(z, f3, i10, i11, i12);
                    }
                    if (z && ((SimpleComponent) smartRefreshLayout.u0).a()) {
                        int i14 = (int) smartRefreshLayout.j;
                        int width2 = smartRefreshLayout.getWidth();
                        ((SimpleComponent) smartRefreshLayout.u0).c(smartRefreshLayout.j / (width2 == 0 ? 1 : width2), i14, width2);
                    }
                }
                if (i4 != smartRefreshLayout.b && (v57Var2 = smartRefreshLayout.b0) != null && smartRefreshLayout.u0 != null) {
                    v57Var2.getClass();
                }
            }
        }
        return this;
    }

    @Override // defpackage.np6
    public void w(MraidView mraidView, String str, uq4 uq4Var) {
        e.a("MraidInterstitial", "ViewListener - onCalendarEvent (%s)", str);
        d dVar = (d) this.b;
        dp6 dp6Var = dVar.f;
        if (dp6Var != null) {
            dp6Var.q(dVar, str, uq4Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MemoryCache$Key x(vt4 vt4Var, Object obj, kh7 kh7Var, oc3 oc3Var) {
        Map map;
        String strA;
        Map mapD;
        Object[] objArr;
        vt4Var.getClass();
        List list = vt4Var.f;
        List list2 = ((coil.b) this.b).j.c;
        int size = list2.size();
        int i2 = 0;
        while (true) {
            map = null;
            objArr = 0;
            if (i2 >= size) {
                strA = null;
                break;
            }
            Pair pair = (Pair) list2.get(i2);
            gm5 gm5Var = (gm5) pair.component1();
            if (((Class) pair.component2()).isAssignableFrom(obj.getClass())) {
                gm5Var.getClass();
                strA = gm5Var.a(obj, kh7Var);
                if (strA != null) {
                    break;
                }
            }
            i2++;
        }
        if (strA == null) {
            return null;
        }
        Map map2 = vt4Var.x.a;
        if (map2.isEmpty()) {
            mapD = kotlin.collections.b.d();
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = map2.entrySet().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getValue().getClass();
                j2b.c();
                return null;
            }
            mapD = linkedHashMap;
        }
        if (list.isEmpty() && mapD.isEmpty()) {
            return new MemoryCache$Key(strA, map, 2, objArr == true ? 1 : 0);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(mapD);
        if (!list.isEmpty()) {
            if (list.size() > 0) {
                list.get(0).getClass();
                j2b.c();
                return null;
            }
            linkedHashMap2.put("coil#transformation_size", kh7Var.c.toString());
        }
        return new MemoryCache$Key(strA, linkedHashMap2);
    }

    @Override // defpackage.np6
    public void z(MraidView mraidView) {
        e.a("MraidInterstitial", "ViewListener - onLoaded", new Object[0]);
        d dVar = (d) this.b;
        dVar.g = true;
        dp6 dp6Var = dVar.f;
        if (dp6Var != null) {
            dp6Var.c(dVar);
        }
    }

    @Override // defpackage.np6
    public void f(MraidView mraidView) {
    }

    public /* synthetic */ si5(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    public si5(coil.b bVar, rl7 rl7Var) {
        this.a = 4;
        this.b = bVar;
    }

    public si5(vk7 vk7Var) {
        this.a = 10;
        this.b = kotlin.collections.b.r(vk7Var.a);
    }

    public si5(UUID uuid, int i2, byte[] bArr, UUID[] uuidArr) {
        this.a = 13;
        this.b = uuid;
    }
}
