package com.newleaf.app.android.victor.hall;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.q;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.bean.BannerDetail;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.PlayingDetailFragment;
import com.newleaf.app.android.victor.hall.discover.viewmodel.k;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.util.SharedPUtil$SerialBookFollowGuideScene;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import defpackage.c08;
import defpackage.cd1;
import defpackage.f08;
import defpackage.fe;
import defpackage.g08;
import defpackage.gd7;
import defpackage.gf7;
import defpackage.h08;
import defpackage.i08;
import defpackage.j08;
import defpackage.j14;
import defpackage.jc7;
import defpackage.jf0;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.ki1;
import defpackage.o57;
import defpackage.ob;
import defpackage.pz7;
import defpackage.qc9;
import defpackage.qs7;
import defpackage.qv7;
import defpackage.qz7;
import defpackage.rv;
import defpackage.sp4;
import defpackage.t01;
import defpackage.te6;
import defpackage.uz7;
import defpackage.v57;
import defpackage.va3;
import defpackage.wz7;
import defpackage.x08;
import defpackage.x94;
import defpackage.xxa;
import defpackage.xz7;
import defpackage.y08;
import defpackage.ya;
import defpackage.z69;
import defpackage.zz7;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/hall/PlayingDetailFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lj14;", "Lcom/newleaf/app/android/victor/hall/discover/viewmodel/k;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlayingDetailFragment extends BaseVMFragment<j14, k> {
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public sp4 f1993h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1994i;
    public boolean j;

    public PlayingDetailFragment() {
        super(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_playing_detail;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        String string;
        String string2;
        String string3;
        k kVar = (k) l();
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("_pre_page_name")) == null) {
            string = "";
        }
        kVar.g = string;
        k kVar2 = (k) l();
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString(RequestParameters.POSITION)) == null) {
            string2 = "";
        }
        kVar2.f2037i = string2;
        k kVar3 = (k) l();
        Bundle arguments3 = getArguments();
        kVar3.s = arguments3 != null ? arguments3.getString("report_info") : null;
        k kVar4 = (k) l();
        Bundle arguments4 = getArguments();
        if (arguments4 != null && (string3 = arguments4.getString("forURecommendReason")) != null) {
            str = string3;
        }
        kVar4.u = str;
        k kVar5 = (k) l();
        Bundle arguments5 = getArguments();
        kVar5.l = (sp4) (arguments5 != null ? arguments5.getSerializable("playletEntity") : null);
        sp4 sp4Var = ((k) l()).l;
        if (sp4Var != null) {
            ((j14) k()).r.t.getClass();
            sp4Var.getBook_title();
            ((j14) k()).r.t.setText(sp4Var.getBook_title());
        }
        y(((k) l()).l);
        Set set = x94.a;
        sp4 sp4Var2 = ((k) l()).l;
        String book_pic = sp4Var2 != null ? sp4Var2.getBook_pic() : null;
        ImageView imageView = ((j14) k()).s;
        imageView.getClass();
        x94.g(book_pic, imageView, null, null, null, new Pair(Integer.valueOf(z69.i()), Integer.valueOf(z69.a(200.0f))), false, false, false, new ImageProcessOptions(Integer.valueOf(z69.i()), null, null, 6, null), 4060);
        ((k) l()).k(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        int i2 = 2;
        rv.Y(this, new zz7(this, i2));
        ImageView imageView = ((j14) k()).r.q;
        imageView.getClass();
        int i3 = 7;
        jr0.L(new uz7(this, i3), imageView);
        ((j14) k()).r.t.setAlpha(0.0f);
        FrameLayout frameLayout = ((j14) k()).v;
        frameLayout.getClass();
        jr0.L(new uz7(this, 8), frameLayout);
        LinearLayout linearLayout = ((j14) k()).u;
        linearLayout.getClass();
        jr0.L(new uz7(this, 9), linearLayout);
        Context context = getContext();
        int i4 = 1;
        if (context != null) {
            ((j14) k()).z.D(new RefreshFooterView(context, null));
            ((j14) k()).z.B = false;
            ((j14) k()).z.A(false);
            ((j14) k()).z.L = false;
            ((j14) k()).z.K = true;
            ((j14) k()).z.C(new xz7(this));
            ((j14) k()).z.W = new xz7(this);
            ((j14) k()).z.b0 = new v57(14);
        }
        Context context2 = getContext();
        int i5 = 10;
        if (context2 != null) {
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((k) l()).m);
            observableListMultiTypeAdapter.register(qz7.class, (ItemViewDelegate) new wz7(this, (k) l()));
            observableListMultiTypeAdapter.register(BannerDetail.class, (ItemViewDelegate) new pz7(this, ((k) l()).l(), new uz7(this, i4)));
            observableListMultiTypeAdapter.register(x08.class, (ItemViewDelegate) new y08(this, new uz7(this, i2), new uz7(this, 3), new fe(this, i5), new uz7(this, 4), new uz7(this, 5), new qv7(i3, this, context2), new uz7(this, 6)));
            observableListMultiTypeAdapter.register(h08.class, (ItemViewDelegate) new i08(this, 0, R.layout.item_playing_detail_related_book_title));
            observableListMultiTypeAdapter.register(g08.class, (ItemViewDelegate) new j08(this, (k) l(), new ya(this, 26)));
            observableListMultiTypeAdapter.register(c08.class, (ItemViewDelegate) new f08(this, (k) l()));
            observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) new jf0(this, 4, R.layout.foot_view_no_more_data_layout));
            z69.a(z69.c ? 10.0f : 12.0f);
            ((j14) k()).y.setLayoutManager(new LinearLayoutManager(context2, 1, false));
            ((j14) k()).y.setAdapter(observableListMultiTypeAdapter);
        }
        ((j14) k()).y.setItemAnimator(null);
        ((j14) k()).y.addOnScrollListener(new ob(this, 29));
        ((j14) k()).x.setEmptyButtonText(ji1.o(R.string.try_again));
        ((j14) k()).x.setEmptyErrorMsg(getString(R.string.data_is_empty));
        ((j14) k()).x.setShowButtonToEmpty(true);
        ((j14) k()).x.setOnClickRefresh(new uz7(this, 10));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return k.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        ((k) l()).c.observe(this, new va3(20, new gd7(14)));
        final int i2 = 0;
        ((k) l()).j.observe(this, new va3(20, new zz7(this, i2)));
        final int i3 = 1;
        ((k) l()).k.observe(this, new va3(20, new zz7(this, i3)));
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_ADD, String.class).observe(this, new jc7(this) { // from class: a08
            public final /* synthetic */ PlayingDetailFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i2;
                PlayingDetailFragment playingDetailFragment = this.b;
                String str = (String) obj;
                switch (i4) {
                    case 0:
                        playingDetailFragment.v(str, true);
                        break;
                    default:
                        playingDetailFragment.v(str, false);
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_DEL, String.class).observe(this, new jc7(this) { // from class: a08
            public final /* synthetic */ PlayingDetailFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                PlayingDetailFragment playingDetailFragment = this.b;
                String str = (String) obj;
                switch (i4) {
                    case 0:
                        playingDetailFragment.v(str, true);
                        break;
                    default:
                        playingDetailFragment.v(str, false);
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_ACTOR_FOLLOW_CHANGE_ADD, String.class).observe(this, new jc7(this) { // from class: com.newleaf.app.android.victor.hall.d
            public final /* synthetic */ PlayingDetailFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i2;
                PlayingDetailFragment playingDetailFragment = this.b;
                switch (i4) {
                    case 0:
                        String str = (String) obj;
                        if (playingDetailFragment.isAdded()) {
                            if (playingDetailFragment.f1994i || playingDetailFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                                playingDetailFragment.l().h(null, null, new PlayingDetailFragment$notifyItemFollow$1(str, playingDetailFragment, true, null));
                            }
                        }
                        break;
                    case 1:
                        String str2 = (String) obj;
                        if (playingDetailFragment.isAdded()) {
                            if (playingDetailFragment.f1994i || playingDetailFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                                playingDetailFragment.l().h(null, null, new PlayingDetailFragment$notifyItemFollow$1(str2, playingDetailFragment, false, null));
                            }
                        }
                        break;
                    default:
                        qs7 qs7Var = (qs7) obj;
                        String str3 = qs7Var.a;
                        if (str3 != null && str3.length() != 0) {
                            String str4 = qs7Var.a;
                            sp4 sp4Var = ((k) playingDetailFragment.l()).l;
                            if (Intrinsics.b(str4, sp4Var != null ? sp4Var.getBookId() : null)) {
                                try {
                                    ki1.C(androidx.lifecycle.b.a(playingDetailFragment), null, null, new PlayingDetailFragment$observe$8$1$1(playingDetailFragment, null), 3);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                            break;
                        }
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_ACTOR_FOLLOW_CHANGE_DEL, String.class).observe(this, new jc7(this) { // from class: com.newleaf.app.android.victor.hall.d
            public final /* synthetic */ PlayingDetailFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                PlayingDetailFragment playingDetailFragment = this.b;
                switch (i4) {
                    case 0:
                        String str = (String) obj;
                        if (playingDetailFragment.isAdded()) {
                            if (playingDetailFragment.f1994i || playingDetailFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                                playingDetailFragment.l().h(null, null, new PlayingDetailFragment$notifyItemFollow$1(str, playingDetailFragment, true, null));
                            }
                        }
                        break;
                    case 1:
                        String str2 = (String) obj;
                        if (playingDetailFragment.isAdded()) {
                            if (playingDetailFragment.f1994i || playingDetailFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                                playingDetailFragment.l().h(null, null, new PlayingDetailFragment$notifyItemFollow$1(str2, playingDetailFragment, false, null));
                            }
                        }
                        break;
                    default:
                        qs7 qs7Var = (qs7) obj;
                        String str3 = qs7Var.a;
                        if (str3 != null && str3.length() != 0) {
                            String str4 = qs7Var.a;
                            sp4 sp4Var = ((k) playingDetailFragment.l()).l;
                            if (Intrinsics.b(str4, sp4Var != null ? sp4Var.getBookId() : null)) {
                                try {
                                    ki1.C(androidx.lifecycle.b.a(playingDetailFragment), null, null, new PlayingDetailFragment$observe$8$1$1(playingDetailFragment, null), 3);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                            break;
                        }
                        break;
                }
            }
        });
        final int i4 = 2;
        LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER, qs7.class).observe(this, new jc7(this) { // from class: com.newleaf.app.android.victor.hall.d
            public final /* synthetic */ PlayingDetailFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i5 = i4;
                PlayingDetailFragment playingDetailFragment = this.b;
                switch (i5) {
                    case 0:
                        String str = (String) obj;
                        if (playingDetailFragment.isAdded()) {
                            if (playingDetailFragment.f1994i || playingDetailFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                                playingDetailFragment.l().h(null, null, new PlayingDetailFragment$notifyItemFollow$1(str, playingDetailFragment, true, null));
                            }
                        }
                        break;
                    case 1:
                        String str2 = (String) obj;
                        if (playingDetailFragment.isAdded()) {
                            if (playingDetailFragment.f1994i || playingDetailFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                                playingDetailFragment.l().h(null, null, new PlayingDetailFragment$notifyItemFollow$1(str2, playingDetailFragment, false, null));
                            }
                        }
                        break;
                    default:
                        qs7 qs7Var = (qs7) obj;
                        String str3 = qs7Var.a;
                        if (str3 != null && str3.length() != 0) {
                            String str4 = qs7Var.a;
                            sp4 sp4Var = ((k) playingDetailFragment.l()).l;
                            if (Intrinsics.b(str4, sp4Var != null ? sp4Var.getBookId() : null)) {
                                try {
                                    ki1.C(androidx.lifecycle.b.a(playingDetailFragment), null, null, new PlayingDetailFragment$observe$8$1$1(playingDetailFragment, null), 3);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                            break;
                        }
                        break;
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d9 A[PHI: r4 r5
      0x00d9: PHI (r4v12 java.lang.String) = (r4v2 java.lang.String), (r4v2 java.lang.String), (r4v14 java.lang.String) binds: [B:20:0x0060, B:22:0x006a, B:66:0x00d9] A[DONT_GENERATE, DONT_INLINE]
      0x00d9: PHI (r5v6 java.util.List) = (r5v3 java.util.List), (r5v3 java.util.List), (r5v8 java.util.List) binds: [B:20:0x0060, B:22:0x006a, B:66:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void v(String str, boolean z) {
        String str2;
        List list;
        sp4 sp4Var = this.f1993h;
        if ((sp4Var == null && (sp4Var = ((k) l()).l) == null) || str == null || str.length() == 0) {
            return;
        }
        String str3 = ",";
        int i2 = 0;
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, null);
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            qc9.a.g((String) it.next(), z);
        }
        ObservableArrayList observableArrayList = ((k) l()).m;
        int size = observableArrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            T t = observableArrayList.get(i4);
            i4++;
            int i5 = i3 + 1;
            if (i3 < 0) {
                cd1.n();
                throw null;
            }
            if (!(t instanceof x08)) {
                str2 = str3;
                list = listSplit$default;
                break;
                break;
            }
            ObservableArrayList observableArrayList2 = ((x08) t).m;
            if (!observableArrayList2.isEmpty()) {
                int size2 = observableArrayList2.size();
                int i6 = i2;
                while (true) {
                    if (i6 >= size2) {
                        str2 = str3;
                        list = listSplit$default;
                        break;
                        break;
                    }
                    Object obj = observableArrayList2.get(i6);
                    i6++;
                    if ((obj instanceof BookDetailSeriesItem) && (!(listSplit$default instanceof Collection) || !listSplit$default.isEmpty())) {
                        Iterator it2 = listSplit$default.iterator();
                        Object obj2 = obj;
                        while (it2.hasNext()) {
                            str2 = str3;
                            list = listSplit$default;
                            BookDetailSeriesItem bookDetailSeriesItem = (BookDetailSeriesItem) obj2;
                            Object obj3 = obj2;
                            if (TextUtils.equals((String) it2.next(), te6.B0(bookDetailSeriesItem))) {
                                bookDetailSeriesItem.set_collect(z ? 1 : 0);
                                q adapter = ((j14) k()).y.getAdapter();
                                if (adapter == null) {
                                    break;
                                }
                                adapter.notifyItemChanged(i3);
                                break;
                            }
                            listSplit$default = list;
                            str3 = str2;
                            obj2 = obj3;
                        }
                    }
                    listSplit$default = listSplit$default;
                    str3 = str3;
                }
            } else {
                str2 = str3;
                list = listSplit$default;
                break;
            }
            i3 = i5;
            listSplit$default = list;
            str3 = str2;
            i2 = 0;
        }
        List listSplit$default2 = StringsKt__StringsKt.split$default(str, new String[]{str3}, false, 0, 6, null);
        if ((listSplit$default2 instanceof Collection) && listSplit$default2.isEmpty()) {
            return;
        }
        Iterator it3 = listSplit$default2.iterator();
        while (it3.hasNext()) {
            if (TextUtils.equals((String) it3.next(), sp4Var.getBookId())) {
                sp4Var.setCollect(z ? 1 : 0);
                y(sp4Var);
                return;
            }
        }
    }

    public final void w() {
        if (this.j) {
            return;
        }
        sp4 sp4Var = this.f1993h;
        if (sp4Var == null) {
            sp4Var = ((k) l()).l;
        }
        PlayletEntity playletEntity = sp4Var instanceof PlayletEntity ? (PlayletEntity) sp4Var : null;
        if (playletEntity != null && xxa.a.i0() && playletEntity.getSerial_status() == 1) {
            SharedPUtil$SerialBookFollowGuideScene sharedPUtil$SerialBookFollowGuideScene = SharedPUtil$SerialBookFollowGuideScene.DETAIL;
            g gVar = g.a;
            if (g.U(sharedPUtil$SerialBookFollowGuideScene)) {
                return;
            }
            FrameLayout frameLayout = ((j14) k()).v;
            frameLayout.getClass();
            gf7.a(frameLayout, new t01(5, frameLayout, this, frameLayout, sharedPUtil$SerialBookFollowGuideScene, false));
        }
    }

    public final void x(int i2) {
        if (i2 >= ((j14) k()).r.s.getMeasuredHeight()) {
            ((j14) k()).r.t.setAlpha(1.0f);
            ((j14) k()).q.setAlpha(0.0f);
            return;
        }
        float measuredHeight = (float) (1.0d * ((((double) i2) * 1.0d) / ((double) ((j14) k()).r.s.getMeasuredHeight())));
        ((j14) k()).r.t.setAlpha(measuredHeight > 1.0f ? 1.0f : measuredHeight);
        FrameLayout frameLayout = ((j14) k()).q;
        if (measuredHeight > 1.0f) {
            measuredHeight = 1.0f;
        }
        frameLayout.setAlpha(1.0f - measuredHeight);
    }

    public final void y(sp4 sp4Var) {
        if (sp4Var == null) {
            sp4Var = this.f1993h;
        }
        this.f1993h = sp4Var;
        boolean z = false;
        if (sp4Var != null && sp4Var.getIs_collect() == 1) {
            z = true;
        }
        ((j14) k()).t.setImageResource(z ? R.drawable.icon_item_video_collect : R.drawable.icon_item_video_collect_empty);
        String strO = ji1.o(z ? R.string.description_un_collect : R.string.description_collect);
        ((j14) k()).t.setContentDescription(strO);
        ((j14) k()).v.setContentDescription(strO);
        w();
    }
}
