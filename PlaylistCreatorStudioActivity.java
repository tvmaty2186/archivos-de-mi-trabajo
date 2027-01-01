package com.newleaf.app.android.victor.profile.ugcPlayList.creatorstudio;

import android.content.Intent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.plantgrass.PlayListCollectItem;
import com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishActivity;
import com.newleaf.app.android.victor.profile.ugcPlayList.creatorstudio.PlaylistCreatorStudioActivity;
import com.newleaf.app.android.victor.profile.ugcPlayList.creatorstudio.PlaylistCreatorStudioViewModel;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import com.newleaf.app.android.victor.view.RefreshHeaderView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import defpackage.b18;
import defpackage.c18;
import defpackage.cd1;
import defpackage.ed9;
import defpackage.goa;
import defpackage.hr7;
import defpackage.jc7;
import defpackage.lb0;
import defpackage.lt8;
import defpackage.m9;
import defpackage.ql4;
import defpackage.ql9;
import defpackage.qv7;
import defpackage.t97;
import defpackage.u8b;
import defpackage.va3;
import defpackage.xxa;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/profile/ugcPlayList/creatorstudio/PlaylistCreatorStudioActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lm9;", "Lcom/newleaf/app/android/victor/profile/ugcPlayList/creatorstudio/PlaylistCreatorStudioViewModel;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlaylistCreatorStudioActivity extends BaseVMActivity<m9, PlaylistCreatorStudioViewModel> {
    public static final /* synthetic */ int G = 0;
    public boolean E;
    public final Lazy F;

    public PlaylistCreatorStudioActivity() {
        super(0);
        this.F = kotlin.a.b(new Function0() { // from class: com.newleaf.app.android.victor.profile.ugcPlayList.creatorstudio.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = PlaylistCreatorStudioActivity.G;
                PlaylistCreatorStudioActivity playlistCreatorStudioActivity = this.a;
                ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((PlaylistCreatorStudioViewModel) playlistCreatorStudioActivity.D()).g);
                observableListMultiTypeAdapter.register(hr7.class, (ItemViewDelegate) ql4.L(playlistCreatorStudioActivity, 3, playlistCreatorStudioActivity.D, new b18(playlistCreatorStudioActivity, 0), new PlaylistCreatorStudioActivity$listAdapter$2$1$2(playlistCreatorStudioActivity), 200));
                return observableListMultiTypeAdapter;
            }
        });
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_playlist_creator_studio;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        L(PlaylistCreatorStudioViewModel.RefreshType.STANDARD_REFRESH);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        ((m9) C()).t.t.setBackgroundResource(R.color.rs_fills_backgrounds_bg_1);
        ((m9) C()).t.v.setText(R.string.ugc_creator_studio);
        final int i2 = 0;
        goa.n(new Function0(this) { // from class: a18
            public final /* synthetic */ PlaylistCreatorStudioActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                PlaylistCreatorStudioActivity playlistCreatorStudioActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = PlaylistCreatorStudioActivity.G;
                        playlistCreatorStudioActivity.finish();
                        break;
                    default:
                        int i5 = PlaylistCreatorStudioActivity.G;
                        c.S(lt8.a, "main_scene", "create_watchlist_entry", null, null, null, 50021, 92);
                        playlistCreatorStudioActivity.K(null);
                        break;
                }
                return Unit.a;
            }
        }, ((m9) C()).t.q);
        FrameLayout frameLayout = ((m9) C()).t.r;
        frameLayout.getClass();
        frameLayout.setVisibility(4);
        final int i3 = 1;
        goa.n(new Function0(this) { // from class: a18
            public final /* synthetic */ PlaylistCreatorStudioActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                PlaylistCreatorStudioActivity playlistCreatorStudioActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = PlaylistCreatorStudioActivity.G;
                        playlistCreatorStudioActivity.finish();
                        break;
                    default:
                        int i6 = PlaylistCreatorStudioActivity.G;
                        c.S(lt8.a, "main_scene", "create_watchlist_entry", null, null, null, 50021, 92);
                        playlistCreatorStudioActivity.K(null);
                        break;
                }
                return Unit.a;
            }
        }, ((m9) C()).t.r);
        ImageView imageView = ((m9) C()).t.s;
        imageView.getClass();
        u8b.a(imageView, Integer.valueOf(goa.e(24.0f)), Integer.valueOf(goa.e(24.0f)));
        ((m9) C()).t.s.setPadding(0, 0, 0, 0);
        ((m9) C()).t.s.setImageResource(R.drawable.ic_rs_texticon_default_primary_add_16);
        ((m9) C()).t.r.setPadding(goa.e(16.0f), 0, goa.e(16.0f), 0);
        SmartRefreshLayout smartRefreshLayout = ((m9) C()).s;
        smartRefreshLayout.E(new RefreshHeaderView(this, null));
        smartRefreshLayout.D(new RefreshFooterView(this, null));
        smartRefreshLayout.B = true;
        smartRefreshLayout.A(false);
        smartRefreshLayout.W = new c18(this);
        smartRefreshLayout.C(new c18(this));
        RecyclerView recyclerView = ((m9) C()).r;
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter((ObservableListMultiTypeAdapter) this.F.getValue());
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        lb0.Y(recyclerView, new ql9(i4, i5, i6, goa.e(12.0f), goa.e(16.0f), goa.e(32.0f), null, 71));
        LoadFailView loadFailView = ((m9) C()).q;
        loadFailView.setAsyncBackground(true);
        loadFailView.setShowButtonToEmpty(xxa.a.j0());
        loadFailView.setEmptyErrorMsg(getString(R.string.ugc_creator_studio_empty));
        loadFailView.setEmptyButtonText(getString(R.string.ugc_create_now));
        loadFailView.setOnClickRefresh(new qv7(9, loadFailView, this));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return PlaylistCreatorStudioViewModel.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        final int i2 = 1;
        ((PlaylistCreatorStudioViewModel) D()).f2296h.observe(this, new va3(21, new b18(this, i2)));
        final int i3 = 2;
        ((PlaylistCreatorStudioViewModel) D()).j.observe(this, new va3(21, new b18(this, i3)));
        ((PlaylistCreatorStudioViewModel) D()).f2297i.observe(this, new va3(21, new b18(this, 3)));
        ((PlaylistCreatorStudioViewModel) D()).k.observe(this, new va3(21, new b18(this, 4)));
        final int i4 = 0;
        LiveEventBus.get(EventBusConfigKt.EVENT_UGC_PLAYLIST_CHANGED, String.class).observe(this, new jc7(this) { // from class: d18
            public final /* synthetic */ PlaylistCreatorStudioActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:55:0x00c1  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                SeriesCombineInfo seriesCombineInfo;
                SeriesCombineInfo seriesCombineInfo2;
                String id;
                String string;
                PlayListCollectItem playListCollectItem;
                Pair pair;
                String string2;
                SeriesCombineInfo seriesCombineInfo3;
                int i5 = i4;
                int i6 = 0;
                PlaylistCreatorStudioActivity playlistCreatorStudioActivity = this.b;
                switch (i5) {
                    case 0:
                        playlistCreatorStudioActivity.E = true;
                        return;
                    case 1:
                        String str = (String) obj;
                        int i7 = PlaylistCreatorStudioActivity.G;
                        PlaylistCreatorStudioViewModel playlistCreatorStudioViewModel = (PlaylistCreatorStudioViewModel) playlistCreatorStudioActivity.D();
                        if (str == null) {
                            str = "";
                        }
                        String string3 = StringsKt.x0(str).toString();
                        if (string3.length() == 0) {
                            return;
                        }
                        ObservableArrayList observableArrayList = playlistCreatorStudioViewModel.g;
                        if (observableArrayList != null && observableArrayList.isEmpty()) {
                            return;
                        }
                        int size = observableArrayList.size();
                        while (true) {
                            if (i6 >= size) {
                                return;
                            }
                            T t = observableArrayList.get(i6);
                            i6++;
                            hr7 hr7Var = t instanceof hr7 ? (hr7) t : null;
                            String id2 = (hr7Var == null || (seriesCombineInfo = hr7Var.f2952h) == null) ? null : seriesCombineInfo.getId();
                            if (id2 == null) {
                                id2 = "";
                            }
                            if (Intrinsics.b(StringsKt.x0(id2).toString(), string3)) {
                                playlistCreatorStudioActivity.E = true;
                                return;
                            }
                        }
                        break;
                    default:
                        ed9 ed9Var = (ed9) obj;
                        int i8 = PlaylistCreatorStudioActivity.G;
                        if (playlistCreatorStudioActivity.getLifecycle().b() == Lifecycle$State.RESUMED) {
                            return;
                        }
                        PlaylistCreatorStudioViewModel playlistCreatorStudioViewModel2 = (PlaylistCreatorStudioViewModel) playlistCreatorStudioActivity.D();
                        ed9Var.getClass();
                        if (playlistCreatorStudioViewModel2.l) {
                            return;
                        }
                        ObservableArrayList observableArrayList2 = playlistCreatorStudioViewModel2.g;
                        if (observableArrayList2.isEmpty()) {
                            return;
                        }
                        if (ed9Var.a) {
                            int size2 = observableArrayList2.size();
                            int i9 = 0;
                            int i10 = 0;
                            while (true) {
                                if (i10 >= size2) {
                                    return;
                                }
                                T t2 = observableArrayList2.get(i10);
                                i10++;
                                int i11 = i9 + 1;
                                if (i9 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                hr7 hr7Var2 = t2 instanceof hr7 ? (hr7) t2 : null;
                                if (hr7Var2 != null && (seriesCombineInfo3 = hr7Var2.f2952h) != null && seriesCombineInfo3.isCollect() == 1) {
                                    seriesCombineInfo3.setCollect(0);
                                    long collectCount = seriesCombineInfo3.getCollectCount();
                                    if (collectCount < 0) {
                                        collectCount = 0;
                                    }
                                    long j = collectCount - 1;
                                    if (j < 0) {
                                        j = 0;
                                    }
                                    seriesCombineInfo3.setCollectCount(j);
                                    observableArrayList2.notifyChanged(i9);
                                }
                                i9 = i11;
                            }
                        } else {
                            List<PlayListCollectItem> list = ed9Var.b;
                            ArrayList arrayList = new ArrayList();
                            for (PlayListCollectItem playListCollectItem2 : list) {
                                String playListId = playListCollectItem2.getPlayListId();
                                if (playListId == null || (string2 = StringsKt.x0(playListId).toString()) == null) {
                                    pair = null;
                                } else {
                                    if (string2.length() <= 0) {
                                        string2 = null;
                                    }
                                    if (string2 == null || !(playListCollectItem2.isCollect() == 0 || playListCollectItem2.isCollect() == 1)) {
                                        pair = null;
                                    } else {
                                        pair = new Pair(string2, playListCollectItem2);
                                    }
                                }
                                if (pair != null) {
                                    arrayList.add(pair);
                                }
                            }
                            Map mapO = b.o(arrayList);
                            if (mapO.isEmpty()) {
                                return;
                            }
                            int size3 = observableArrayList2.size();
                            int i12 = 0;
                            while (true) {
                                if (i12 >= size3) {
                                    return;
                                }
                                T t3 = observableArrayList2.get(i12);
                                i12++;
                                int i13 = i6 + 1;
                                if (i6 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                hr7 hr7Var3 = t3 instanceof hr7 ? (hr7) t3 : null;
                                if (hr7Var3 != null && (seriesCombineInfo2 = hr7Var3.f2952h) != null && (id = seriesCombineInfo2.getId()) != null && (string = StringsKt.x0(id).toString()) != null) {
                                    if (string.length() <= 0) {
                                        string = null;
                                    }
                                    if (string != null && (playListCollectItem = (PlayListCollectItem) mapO.get(string)) != null) {
                                        long collectCount2 = playListCollectItem.getCollectCount();
                                        if (collectCount2 < 0) {
                                            collectCount2 = 0;
                                        }
                                        if (seriesCombineInfo2.isCollect() != playListCollectItem.isCollect() || seriesCombineInfo2.getCollectCount() != collectCount2) {
                                            seriesCombineInfo2.setCollect(playListCollectItem.isCollect());
                                            seriesCombineInfo2.setCollectCount(collectCount2);
                                            observableArrayList2.notifyChanged(i6);
                                        }
                                    }
                                }
                                i6 = i13;
                            }
                        }
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_UGC_PLAYLIST_DELETE, String.class).observe(this, new jc7(this) { // from class: d18
            public final /* synthetic */ PlaylistCreatorStudioActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:55:0x00c1  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                SeriesCombineInfo seriesCombineInfo;
                SeriesCombineInfo seriesCombineInfo2;
                String id;
                String string;
                PlayListCollectItem playListCollectItem;
                Pair pair;
                String string2;
                SeriesCombineInfo seriesCombineInfo3;
                int i5 = i2;
                int i6 = 0;
                PlaylistCreatorStudioActivity playlistCreatorStudioActivity = this.b;
                switch (i5) {
                    case 0:
                        playlistCreatorStudioActivity.E = true;
                        return;
                    case 1:
                        String str = (String) obj;
                        int i7 = PlaylistCreatorStudioActivity.G;
                        PlaylistCreatorStudioViewModel playlistCreatorStudioViewModel = (PlaylistCreatorStudioViewModel) playlistCreatorStudioActivity.D();
                        if (str == null) {
                            str = "";
                        }
                        String string3 = StringsKt.x0(str).toString();
                        if (string3.length() == 0) {
                            return;
                        }
                        ObservableArrayList observableArrayList = playlistCreatorStudioViewModel.g;
                        if (observableArrayList != null && observableArrayList.isEmpty()) {
                            return;
                        }
                        int size = observableArrayList.size();
                        while (true) {
                            if (i6 >= size) {
                                return;
                            }
                            T t = observableArrayList.get(i6);
                            i6++;
                            hr7 hr7Var = t instanceof hr7 ? (hr7) t : null;
                            String id2 = (hr7Var == null || (seriesCombineInfo = hr7Var.f2952h) == null) ? null : seriesCombineInfo.getId();
                            if (id2 == null) {
                                id2 = "";
                            }
                            if (Intrinsics.b(StringsKt.x0(id2).toString(), string3)) {
                                playlistCreatorStudioActivity.E = true;
                                return;
                            }
                        }
                        break;
                    default:
                        ed9 ed9Var = (ed9) obj;
                        int i8 = PlaylistCreatorStudioActivity.G;
                        if (playlistCreatorStudioActivity.getLifecycle().b() == Lifecycle$State.RESUMED) {
                            return;
                        }
                        PlaylistCreatorStudioViewModel playlistCreatorStudioViewModel2 = (PlaylistCreatorStudioViewModel) playlistCreatorStudioActivity.D();
                        ed9Var.getClass();
                        if (playlistCreatorStudioViewModel2.l) {
                            return;
                        }
                        ObservableArrayList observableArrayList2 = playlistCreatorStudioViewModel2.g;
                        if (observableArrayList2.isEmpty()) {
                            return;
                        }
                        if (ed9Var.a) {
                            int size2 = observableArrayList2.size();
                            int i9 = 0;
                            int i10 = 0;
                            while (true) {
                                if (i10 >= size2) {
                                    return;
                                }
                                T t2 = observableArrayList2.get(i10);
                                i10++;
                                int i11 = i9 + 1;
                                if (i9 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                hr7 hr7Var2 = t2 instanceof hr7 ? (hr7) t2 : null;
                                if (hr7Var2 != null && (seriesCombineInfo3 = hr7Var2.f2952h) != null && seriesCombineInfo3.isCollect() == 1) {
                                    seriesCombineInfo3.setCollect(0);
                                    long collectCount = seriesCombineInfo3.getCollectCount();
                                    if (collectCount < 0) {
                                        collectCount = 0;
                                    }
                                    long j = collectCount - 1;
                                    if (j < 0) {
                                        j = 0;
                                    }
                                    seriesCombineInfo3.setCollectCount(j);
                                    observableArrayList2.notifyChanged(i9);
                                }
                                i9 = i11;
                            }
                        } else {
                            List<PlayListCollectItem> list = ed9Var.b;
                            ArrayList arrayList = new ArrayList();
                            for (PlayListCollectItem playListCollectItem2 : list) {
                                String playListId = playListCollectItem2.getPlayListId();
                                if (playListId == null || (string2 = StringsKt.x0(playListId).toString()) == null) {
                                    pair = null;
                                } else {
                                    if (string2.length() <= 0) {
                                        string2 = null;
                                    }
                                    if (string2 == null || !(playListCollectItem2.isCollect() == 0 || playListCollectItem2.isCollect() == 1)) {
                                        pair = null;
                                    } else {
                                        pair = new Pair(string2, playListCollectItem2);
                                    }
                                }
                                if (pair != null) {
                                    arrayList.add(pair);
                                }
                            }
                            Map mapO = b.o(arrayList);
                            if (mapO.isEmpty()) {
                                return;
                            }
                            int size3 = observableArrayList2.size();
                            int i12 = 0;
                            while (true) {
                                if (i12 >= size3) {
                                    return;
                                }
                                T t3 = observableArrayList2.get(i12);
                                i12++;
                                int i13 = i6 + 1;
                                if (i6 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                hr7 hr7Var3 = t3 instanceof hr7 ? (hr7) t3 : null;
                                if (hr7Var3 != null && (seriesCombineInfo2 = hr7Var3.f2952h) != null && (id = seriesCombineInfo2.getId()) != null && (string = StringsKt.x0(id).toString()) != null) {
                                    if (string.length() <= 0) {
                                        string = null;
                                    }
                                    if (string != null && (playListCollectItem = (PlayListCollectItem) mapO.get(string)) != null) {
                                        long collectCount2 = playListCollectItem.getCollectCount();
                                        if (collectCount2 < 0) {
                                            collectCount2 = 0;
                                        }
                                        if (seriesCombineInfo2.isCollect() != playListCollectItem.isCollect() || seriesCombineInfo2.getCollectCount() != collectCount2) {
                                            seriesCombineInfo2.setCollect(playListCollectItem.isCollect());
                                            seriesCombineInfo2.setCollectCount(collectCount2);
                                            observableArrayList2.notifyChanged(i6);
                                        }
                                    }
                                }
                                i6 = i13;
                            }
                        }
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_SERIES_COLLECT_DATA_SYNC, ed9.class).observe(this, new jc7(this) { // from class: d18
            public final /* synthetic */ PlaylistCreatorStudioActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:55:0x00c1  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                SeriesCombineInfo seriesCombineInfo;
                SeriesCombineInfo seriesCombineInfo2;
                String id;
                String string;
                PlayListCollectItem playListCollectItem;
                Pair pair;
                String string2;
                SeriesCombineInfo seriesCombineInfo3;
                int i5 = i3;
                int i6 = 0;
                PlaylistCreatorStudioActivity playlistCreatorStudioActivity = this.b;
                switch (i5) {
                    case 0:
                        playlistCreatorStudioActivity.E = true;
                        return;
                    case 1:
                        String str = (String) obj;
                        int i7 = PlaylistCreatorStudioActivity.G;
                        PlaylistCreatorStudioViewModel playlistCreatorStudioViewModel = (PlaylistCreatorStudioViewModel) playlistCreatorStudioActivity.D();
                        if (str == null) {
                            str = "";
                        }
                        String string3 = StringsKt.x0(str).toString();
                        if (string3.length() == 0) {
                            return;
                        }
                        ObservableArrayList observableArrayList = playlistCreatorStudioViewModel.g;
                        if (observableArrayList != null && observableArrayList.isEmpty()) {
                            return;
                        }
                        int size = observableArrayList.size();
                        while (true) {
                            if (i6 >= size) {
                                return;
                            }
                            T t = observableArrayList.get(i6);
                            i6++;
                            hr7 hr7Var = t instanceof hr7 ? (hr7) t : null;
                            String id2 = (hr7Var == null || (seriesCombineInfo = hr7Var.f2952h) == null) ? null : seriesCombineInfo.getId();
                            if (id2 == null) {
                                id2 = "";
                            }
                            if (Intrinsics.b(StringsKt.x0(id2).toString(), string3)) {
                                playlistCreatorStudioActivity.E = true;
                                return;
                            }
                        }
                        break;
                    default:
                        ed9 ed9Var = (ed9) obj;
                        int i8 = PlaylistCreatorStudioActivity.G;
                        if (playlistCreatorStudioActivity.getLifecycle().b() == Lifecycle$State.RESUMED) {
                            return;
                        }
                        PlaylistCreatorStudioViewModel playlistCreatorStudioViewModel2 = (PlaylistCreatorStudioViewModel) playlistCreatorStudioActivity.D();
                        ed9Var.getClass();
                        if (playlistCreatorStudioViewModel2.l) {
                            return;
                        }
                        ObservableArrayList observableArrayList2 = playlistCreatorStudioViewModel2.g;
                        if (observableArrayList2.isEmpty()) {
                            return;
                        }
                        if (ed9Var.a) {
                            int size2 = observableArrayList2.size();
                            int i9 = 0;
                            int i10 = 0;
                            while (true) {
                                if (i10 >= size2) {
                                    return;
                                }
                                T t2 = observableArrayList2.get(i10);
                                i10++;
                                int i11 = i9 + 1;
                                if (i9 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                hr7 hr7Var2 = t2 instanceof hr7 ? (hr7) t2 : null;
                                if (hr7Var2 != null && (seriesCombineInfo3 = hr7Var2.f2952h) != null && seriesCombineInfo3.isCollect() == 1) {
                                    seriesCombineInfo3.setCollect(0);
                                    long collectCount = seriesCombineInfo3.getCollectCount();
                                    if (collectCount < 0) {
                                        collectCount = 0;
                                    }
                                    long j = collectCount - 1;
                                    if (j < 0) {
                                        j = 0;
                                    }
                                    seriesCombineInfo3.setCollectCount(j);
                                    observableArrayList2.notifyChanged(i9);
                                }
                                i9 = i11;
                            }
                        } else {
                            List<PlayListCollectItem> list = ed9Var.b;
                            ArrayList arrayList = new ArrayList();
                            for (PlayListCollectItem playListCollectItem2 : list) {
                                String playListId = playListCollectItem2.getPlayListId();
                                if (playListId == null || (string2 = StringsKt.x0(playListId).toString()) == null) {
                                    pair = null;
                                } else {
                                    if (string2.length() <= 0) {
                                        string2 = null;
                                    }
                                    if (string2 == null || !(playListCollectItem2.isCollect() == 0 || playListCollectItem2.isCollect() == 1)) {
                                        pair = null;
                                    } else {
                                        pair = new Pair(string2, playListCollectItem2);
                                    }
                                }
                                if (pair != null) {
                                    arrayList.add(pair);
                                }
                            }
                            Map mapO = b.o(arrayList);
                            if (mapO.isEmpty()) {
                                return;
                            }
                            int size3 = observableArrayList2.size();
                            int i12 = 0;
                            while (true) {
                                if (i12 >= size3) {
                                    return;
                                }
                                T t3 = observableArrayList2.get(i12);
                                i12++;
                                int i13 = i6 + 1;
                                if (i6 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                hr7 hr7Var3 = t3 instanceof hr7 ? (hr7) t3 : null;
                                if (hr7Var3 != null && (seriesCombineInfo2 = hr7Var3.f2952h) != null && (id = seriesCombineInfo2.getId()) != null && (string = StringsKt.x0(id).toString()) != null) {
                                    if (string.length() <= 0) {
                                        string = null;
                                    }
                                    if (string != null && (playListCollectItem = (PlayListCollectItem) mapO.get(string)) != null) {
                                        long collectCount2 = playListCollectItem.getCollectCount();
                                        if (collectCount2 < 0) {
                                            collectCount2 = 0;
                                        }
                                        if (seriesCombineInfo2.isCollect() != playListCollectItem.isCollect() || seriesCombineInfo2.getCollectCount() != collectCount2) {
                                            seriesCombineInfo2.setCollect(playListCollectItem.isCollect());
                                            seriesCombineInfo2.setCollectCount(collectCount2);
                                            observableArrayList2.notifyChanged(i6);
                                        }
                                    }
                                }
                                i6 = i13;
                            }
                        }
                        break;
                }
            }
        });
    }

    public final void K(String str) {
        int i2 = 1 ^ ((str == null || StringsKt.V(str)) ? 1 : 0);
        Intent intent = new Intent(this, (Class<?>) UgcPlaylistPublishActivity.class);
        intent.putExtra("_pre_page_name", "wl_creator_studio");
        intent.putExtra("extra_mode", i2);
        intent.putExtra("extra_playlist_id", str);
        startActivity(intent);
    }

    public final void L(PlaylistCreatorStudioViewModel.RefreshType refreshType) {
        ObservableArrayList observableArrayList;
        PlaylistCreatorStudioViewModel playlistCreatorStudioViewModel = (PlaylistCreatorStudioViewModel) D();
        refreshType.getClass();
        if (playlistCreatorStudioViewModel.l) {
            playlistCreatorStudioViewModel.j(refreshType);
            return;
        }
        playlistCreatorStudioViewModel.l = true;
        int i2 = 0;
        boolean z = refreshType != PlaylistCreatorStudioViewModel.RefreshType.LOAD_MORE;
        if (refreshType == PlaylistCreatorStudioViewModel.RefreshType.STANDARD_REFRESH) {
            playlistCreatorStudioViewModel.f2296h.setValue(UIStatus.STATE_SHOW_LOADING);
        }
        int i3 = z ? 1 : 1 + playlistCreatorStudioViewModel.m;
        if (!z && ((observableArrayList = playlistCreatorStudioViewModel.g) == null || !observableArrayList.isEmpty())) {
            int size = observableArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                T t = observableArrayList.get(i4);
                i4++;
                if ((t instanceof hr7) && (i2 = i2 + 1) < 0) {
                    cd1.m();
                    throw null;
                }
            }
        }
        playlistCreatorStudioViewModel.h("api/ms/playlist/list", new t97(13, playlistCreatorStudioViewModel, refreshType), new PlaylistCreatorStudioViewModel$loadCreatorPlaylists$2(i3, i2, playlistCreatorStudioViewModel, z, refreshType, null));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        ((m9) C()).r.setAdapter(null);
        ((ObservableListMultiTypeAdapter) this.F.getValue()).releaseChangedCallback();
        super.onDestroy();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((PlaylistCreatorStudioViewModel) D()).g("main_scene", "wl_creator_studio");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "wl_creator_studio", this.D, null, false, null, null, 120);
        lt8.a.s1("wl_creator_studio");
        if (this.E) {
            this.E = false;
            L(PlaylistCreatorStudioViewModel.RefreshType.SILENT_REFRESH);
        }
    }
}
