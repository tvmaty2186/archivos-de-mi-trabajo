package com.crazymaple.reelshort.comic.bookdetails;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.crazymaple.reelshort.comic.bookdetails.ComicBookDetailFragment;
import com.crazymaple.reelshort.comic.bookdetails.viewmodel.a;
import com.crazymaple.reelshort.common.bean.BookDetailCommonTitleModel;
import com.crazymaple.reelshort.common.bean.BookDetailEntity;
import com.crazymaple.reelshort.common.bean.BookInfoEntity;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import defpackage.cf1;
import defpackage.cz3;
import defpackage.df1;
import defpackage.dp0;
import defpackage.f6c;
import defpackage.fb;
import defpackage.goa;
import defpackage.ip0;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.kp0;
import defpackage.kq6;
import defpackage.lb0;
import defpackage.ob;
import defpackage.oh;
import defpackage.oz6;
import defpackage.rv;
import defpackage.u8b;
import defpackage.ue1;
import defpackage.x94;
import defpackage.ye1;
import defpackage.yo0;
import defpackage.z69;
import defpackage.ze1;
import java.util.Set;
import jp.wasabeef.glide.transformations.BlurTransformation;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/crazymaple/reelshort/comic/bookdetails/ComicBookDetailFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lcz3;", "Lcom/crazymaple/reelshort/comic/bookdetails/viewmodel/a;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ComicBookDetailFragment extends BaseVMFragment<cz3, a> {
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f792h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f793i;
    public final oz6 j;

    public ComicBookDetailFragment() {
        super(true);
        this.g = 3;
        this.f793i = kotlin.a.b(new ue1(this, 3));
        this.j = new oz6(this, 15);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_comic_book_detail;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        a aVar = (a) l();
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("_pre_page_name")) == null) {
            string = "";
        }
        aVar.m = string;
        if (arguments == null || (string2 = arguments.getString("book_id")) == null) {
            string2 = "";
        }
        aVar.g = string2;
        aVar.j = arguments != null ? arguments.getInt("shelf_id") : 0;
        if (arguments == null || (string3 = arguments.getString("play_trace_id")) == null) {
            string3 = "";
        }
        aVar.l = string3;
        if (arguments == null || (string4 = arguments.getString("report_info")) == null) {
            string4 = "";
        }
        aVar.k = string4;
        if (arguments == null || (string5 = arguments.getString(RequestParameters.POSITION)) == null) {
            string5 = "cover";
        }
        aVar.Z = string5;
        aVar.p = arguments != null ? arguments.getInt("hall_data_id") : -1;
        aVar.q = arguments != null ? arguments.getInt("first_channel_id") : -1;
        if (arguments != null && (string6 = arguments.getString("second_channel_id")) != null) {
            str = string6;
        }
        aVar.r = str;
        aVar.n = arguments != null ? arguments.getBoolean("is_from_deeplink") : false;
        a.E(aVar);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        FragmentActivity activity;
        goa.n(new ue1(this, 4), ((cz3) k()).t.q);
        ((cz3) k()).t.t.setText("");
        ((cz3) k()).t.t.setAlpha(0.0f);
        ((cz3) k()).y.setEmptyButtonText(ji1.o(R.string.try_again));
        ((cz3) k()).y.setEmptyErrorMsg(getString(R.string.data_is_empty));
        int i2 = 1;
        ((cz3) k()).y.setShowButtonToEmpty(true);
        ((cz3) k()).y.setOnClickRefresh(new ue1(this, 2));
        this.g = (z69.c || ((activity = getActivity()) != null && u8b.n(activity))) ? 4 : 3;
        this.f792h = z69.i();
        Context context = getContext();
        int i3 = 0;
        if (context != null) {
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((a) l()).V);
            observableListMultiTypeAdapter.register(ze1.class, (ItemViewDelegate) new cf1(getViewLifecycleOwner(), (a) l(), this.j));
            observableListMultiTypeAdapter.register(BookDetailCommonTitleModel.class, (ItemViewDelegate) new dp0());
            observableListMultiTypeAdapter.register(BookInfoEntity.class, (ItemViewDelegate) new ip0());
            RecyclerView recyclerView = ((cz3) k()).z;
            GridLayoutManager gridLayoutManager = new GridLayoutManager(context, this.g, 0);
            gridLayoutManager.g = (ye1) this.f793i.getValue();
            recyclerView.setLayoutManager(gridLayoutManager);
            RecyclerView recyclerView2 = ((cz3) k()).z;
            recyclerView2.getClass();
            lb0.Y(recyclerView2, new df1((a) l()));
            ((cz3) k()).z.setAdapter(observableListMultiTypeAdapter);
            ((cz3) k()).z.setItemAnimator(null);
            ((cz3) k()).z.addOnScrollListener(new ob(this, 4));
        }
        goa.n(new ue1(this, i3), ((cz3) k()).r);
        goa.n(new ue1(this, i2), ((cz3) k()).x);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        if (q()) {
            ((cz3) k()).v.clearAnimation();
            ViewPropertyAnimator viewPropertyAnimatorAnimate = ((cz3) k()).v.animate();
            if (viewPropertyAnimatorAnimate != null) {
                viewPropertyAnimatorAnimate.setListener(null);
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = ((cz3) k()).v.animate();
            if (viewPropertyAnimatorAnimate2 != null) {
                viewPropertyAnimatorAnimate2.cancel();
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        String str;
        super.onResume();
        a aVar = (a) l();
        FragmentActivity activity = getActivity();
        ComicBookDetailActivity comicBookDetailActivity = activity instanceof ComicBookDetailActivity ? (ComicBookDetailActivity) activity : null;
        if (comicBookDetailActivity == null || (str = comicBookDetailActivity.G) == null) {
            str = "";
        }
        aVar.X = str;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return a.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        final int i2 = 0;
        rv.Y(this, new Function1(this) { // from class: te1
            public final /* synthetic */ ComicBookDetailFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                FragmentActivity activity;
                BookInfoEntity bookInfo;
                int i3 = i2;
                ComicBookDetailFragment comicBookDetailFragment = this.b;
                switch (i3) {
                    case 0:
                        ((v69) obj).getClass();
                        try {
                            View view = ((cz3) comicBookDetailFragment.k()).D;
                            view.getClass();
                            u8b.a(view, Integer.valueOf(z69.i()), Integer.valueOf(z69.i()));
                            int i4 = (int) (((double) z69.i()) / 0.75d);
                            ImageView imageView = ((cz3) comicBookDetailFragment.k()).u;
                            imageView.getClass();
                            u8b.a(imageView, -1, Integer.valueOf(i4));
                            View view2 = ((cz3) comicBookDetailFragment.k()).C;
                            view2.getClass();
                            u8b.a(view2, -1, Integer.valueOf(i4));
                            ((cz3) comicBookDetailFragment.k()).D.setBackground(new oh(2));
                            BookDetailEntity bookDetailEntity = ((a) comicBookDetailFragment.l()).W;
                            if (bookDetailEntity != null && (bookInfo = bookDetailEntity.getBookInfo()) != null) {
                                kq6 kq6Var = new kq6(new RoundedCornersTransformation(12, 0), new BlurTransformation(25, 15));
                                Set set = x94.a;
                                String book_pic = bookInfo.getBook_pic();
                                ImageView imageView2 = ((cz3) comicBookDetailFragment.k()).u;
                                imageView2.getClass();
                                x94.m(book_pic, imageView2, 0, Integer.valueOf(R.drawable.icon_poster_default), null, null, kq6Var, new Pair(Integer.valueOf(z69.i()), Integer.valueOf(i4)), false, false, false, new ImageProcessOptions(Integer.valueOf(z69.i()), null, null, 6, null), 7984);
                            }
                            int i5 = z69.i();
                            int i6 = (z69.c || ((activity = comicBookDetailFragment.getActivity()) != null && u8b.n(activity))) ? 4 : 3;
                            if (comicBookDetailFragment.g != i6 || comicBookDetailFragment.f792h != i5) {
                                comicBookDetailFragment.g = i6;
                                comicBookDetailFragment.f792h = i5;
                                v layoutManager = ((cz3) comicBookDetailFragment.k()).z.getLayoutManager();
                                GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
                                if (gridLayoutManager != null) {
                                    gridLayoutManager.I(comicBookDetailFragment.g);
                                }
                                q adapter = ((cz3) comicBookDetailFragment.k()).z.getAdapter();
                                if (adapter != null) {
                                    adapter.notifyDataSetChanged();
                                }
                                ((cz3) comicBookDetailFragment.k()).z.requestLayout();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (num != null && num.intValue() == 2) {
                            rea.l(R.string.content_remove_toast);
                            LiveEventBus.get("book_offline").post(((a) comicBookDetailFragment.l()).g);
                            FragmentActivity activity2 = comicBookDetailFragment.getActivity();
                            if (activity2 != null) {
                                activity2.finish();
                            }
                        }
                        break;
                    default:
                        Integer num2 = (Integer) obj;
                        if (num2 != null && num2.intValue() == 1) {
                            ((cz3) comicBookDetailFragment.k()).y.k();
                        } else if (num2 != null && num2.intValue() == 11) {
                            ((cz3) comicBookDetailFragment.k()).y.i();
                        } else if ((num2 != null && num2.intValue() == 5) || num2 == null || num2.intValue() != -1) {
                            ((cz3) comicBookDetailFragment.k()).y.f();
                        } else {
                            ((cz3) comicBookDetailFragment.k()).y.f();
                            comicBookDetailFragment.v();
                        }
                        break;
                }
                return Unit.a;
            }
        });
        final int i3 = 1;
        ((a) l()).j().observe(this, new fb(12, new Function1(this) { // from class: te1
            public final /* synthetic */ ComicBookDetailFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                FragmentActivity activity;
                BookInfoEntity bookInfo;
                int i4 = i3;
                ComicBookDetailFragment comicBookDetailFragment = this.b;
                switch (i4) {
                    case 0:
                        ((v69) obj).getClass();
                        try {
                            View view = ((cz3) comicBookDetailFragment.k()).D;
                            view.getClass();
                            u8b.a(view, Integer.valueOf(z69.i()), Integer.valueOf(z69.i()));
                            int i5 = (int) (((double) z69.i()) / 0.75d);
                            ImageView imageView = ((cz3) comicBookDetailFragment.k()).u;
                            imageView.getClass();
                            u8b.a(imageView, -1, Integer.valueOf(i5));
                            View view2 = ((cz3) comicBookDetailFragment.k()).C;
                            view2.getClass();
                            u8b.a(view2, -1, Integer.valueOf(i5));
                            ((cz3) comicBookDetailFragment.k()).D.setBackground(new oh(2));
                            BookDetailEntity bookDetailEntity = ((a) comicBookDetailFragment.l()).W;
                            if (bookDetailEntity != null && (bookInfo = bookDetailEntity.getBookInfo()) != null) {
                                kq6 kq6Var = new kq6(new RoundedCornersTransformation(12, 0), new BlurTransformation(25, 15));
                                Set set = x94.a;
                                String book_pic = bookInfo.getBook_pic();
                                ImageView imageView2 = ((cz3) comicBookDetailFragment.k()).u;
                                imageView2.getClass();
                                x94.m(book_pic, imageView2, 0, Integer.valueOf(R.drawable.icon_poster_default), null, null, kq6Var, new Pair(Integer.valueOf(z69.i()), Integer.valueOf(i5)), false, false, false, new ImageProcessOptions(Integer.valueOf(z69.i()), null, null, 6, null), 7984);
                            }
                            int i6 = z69.i();
                            int i7 = (z69.c || ((activity = comicBookDetailFragment.getActivity()) != null && u8b.n(activity))) ? 4 : 3;
                            if (comicBookDetailFragment.g != i7 || comicBookDetailFragment.f792h != i6) {
                                comicBookDetailFragment.g = i7;
                                comicBookDetailFragment.f792h = i6;
                                v layoutManager = ((cz3) comicBookDetailFragment.k()).z.getLayoutManager();
                                GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
                                if (gridLayoutManager != null) {
                                    gridLayoutManager.I(comicBookDetailFragment.g);
                                }
                                q adapter = ((cz3) comicBookDetailFragment.k()).z.getAdapter();
                                if (adapter != null) {
                                    adapter.notifyDataSetChanged();
                                }
                                ((cz3) comicBookDetailFragment.k()).z.requestLayout();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (num != null && num.intValue() == 2) {
                            rea.l(R.string.content_remove_toast);
                            LiveEventBus.get("book_offline").post(((a) comicBookDetailFragment.l()).g);
                            FragmentActivity activity2 = comicBookDetailFragment.getActivity();
                            if (activity2 != null) {
                                activity2.finish();
                            }
                        }
                        break;
                    default:
                        Integer num2 = (Integer) obj;
                        if (num2 != null && num2.intValue() == 1) {
                            ((cz3) comicBookDetailFragment.k()).y.k();
                        } else if (num2 != null && num2.intValue() == 11) {
                            ((cz3) comicBookDetailFragment.k()).y.i();
                        } else if ((num2 != null && num2.intValue() == 5) || num2 == null || num2.intValue() != -1) {
                            ((cz3) comicBookDetailFragment.k()).y.f();
                        } else {
                            ((cz3) comicBookDetailFragment.k()).y.f();
                            comicBookDetailFragment.v();
                        }
                        break;
                }
                return Unit.a;
            }
        }));
        ((a) l()).c.observe(this, new fb(12, new yo0(16)));
        final int i4 = 2;
        ((a) l()).b.observe(this, new fb(12, new Function1(this) { // from class: te1
            public final /* synthetic */ ComicBookDetailFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                FragmentActivity activity;
                BookInfoEntity bookInfo;
                int i5 = i4;
                ComicBookDetailFragment comicBookDetailFragment = this.b;
                switch (i5) {
                    case 0:
                        ((v69) obj).getClass();
                        try {
                            View view = ((cz3) comicBookDetailFragment.k()).D;
                            view.getClass();
                            u8b.a(view, Integer.valueOf(z69.i()), Integer.valueOf(z69.i()));
                            int i6 = (int) (((double) z69.i()) / 0.75d);
                            ImageView imageView = ((cz3) comicBookDetailFragment.k()).u;
                            imageView.getClass();
                            u8b.a(imageView, -1, Integer.valueOf(i6));
                            View view2 = ((cz3) comicBookDetailFragment.k()).C;
                            view2.getClass();
                            u8b.a(view2, -1, Integer.valueOf(i6));
                            ((cz3) comicBookDetailFragment.k()).D.setBackground(new oh(2));
                            BookDetailEntity bookDetailEntity = ((a) comicBookDetailFragment.l()).W;
                            if (bookDetailEntity != null && (bookInfo = bookDetailEntity.getBookInfo()) != null) {
                                kq6 kq6Var = new kq6(new RoundedCornersTransformation(12, 0), new BlurTransformation(25, 15));
                                Set set = x94.a;
                                String book_pic = bookInfo.getBook_pic();
                                ImageView imageView2 = ((cz3) comicBookDetailFragment.k()).u;
                                imageView2.getClass();
                                x94.m(book_pic, imageView2, 0, Integer.valueOf(R.drawable.icon_poster_default), null, null, kq6Var, new Pair(Integer.valueOf(z69.i()), Integer.valueOf(i6)), false, false, false, new ImageProcessOptions(Integer.valueOf(z69.i()), null, null, 6, null), 7984);
                            }
                            int i7 = z69.i();
                            int i8 = (z69.c || ((activity = comicBookDetailFragment.getActivity()) != null && u8b.n(activity))) ? 4 : 3;
                            if (comicBookDetailFragment.g != i8 || comicBookDetailFragment.f792h != i7) {
                                comicBookDetailFragment.g = i8;
                                comicBookDetailFragment.f792h = i7;
                                v layoutManager = ((cz3) comicBookDetailFragment.k()).z.getLayoutManager();
                                GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
                                if (gridLayoutManager != null) {
                                    gridLayoutManager.I(comicBookDetailFragment.g);
                                }
                                q adapter = ((cz3) comicBookDetailFragment.k()).z.getAdapter();
                                if (adapter != null) {
                                    adapter.notifyDataSetChanged();
                                }
                                ((cz3) comicBookDetailFragment.k()).z.requestLayout();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (num != null && num.intValue() == 2) {
                            rea.l(R.string.content_remove_toast);
                            LiveEventBus.get("book_offline").post(((a) comicBookDetailFragment.l()).g);
                            FragmentActivity activity2 = comicBookDetailFragment.getActivity();
                            if (activity2 != null) {
                                activity2.finish();
                            }
                        }
                        break;
                    default:
                        Integer num2 = (Integer) obj;
                        if (num2 != null && num2.intValue() == 1) {
                            ((cz3) comicBookDetailFragment.k()).y.k();
                        } else if (num2 != null && num2.intValue() == 11) {
                            ((cz3) comicBookDetailFragment.k()).y.i();
                        } else if ((num2 != null && num2.intValue() == 5) || num2 == null || num2.intValue() != -1) {
                            ((cz3) comicBookDetailFragment.k()).y.f();
                        } else {
                            ((cz3) comicBookDetailFragment.k()).y.f();
                            comicBookDetailFragment.v();
                        }
                        break;
                }
                return Unit.a;
            }
        }));
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_DATA_SYNC).observe(this, new jc7(this) { // from class: xe1
            public final /* synthetic */ ComicBookDetailFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                BookInfoEntity bookInfo;
                int i5 = i2;
                ComicBookDetailFragment comicBookDetailFragment = this.b;
                switch (i5) {
                    case 0:
                        if (obj instanceof Pair) {
                            Pair pair = (Pair) obj;
                            if ((pair.getFirst() instanceof Boolean) && (pair.getSecond() instanceof String)) {
                                Object first = pair.getFirst();
                                first.getClass();
                                boolean zBooleanValue = ((Boolean) first).booleanValue();
                                Object second = pair.getSecond();
                                second.getClass();
                                if (((String) second).equals(((a) comicBookDetailFragment.l()).g)) {
                                    BookDetailEntity bookDetailEntity = ((a) comicBookDetailFragment.l()).W;
                                    if (bookDetailEntity != null && (bookInfo = bookDetailEntity.getBookInfo()) != null) {
                                        bookInfo.set_collect(zBooleanValue ? 1 : 0);
                                    }
                                    comicBookDetailFragment.v();
                                }
                                break;
                            }
                        }
                        break;
                    case 1:
                        kp0 kp0Var = (kp0) obj;
                        if (Intrinsics.b(kp0Var.a, ((a) comicBookDetailFragment.l()).g)) {
                            ((a) comicBookDetailFragment.l()).f808h = kp0Var.b;
                            ((a) comicBookDetailFragment.l()).f809i = kp0Var.d;
                            ((a) comicBookDetailFragment.l()).Y = kp0Var.c;
                            a.E((a) comicBookDetailFragment.l());
                        }
                        break;
                    default:
                        FragmentActivity activity = comicBookDetailFragment.getActivity();
                        if (activity != null) {
                            activity.finish();
                        }
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_COMIC_READER, kp0.class).observe(this, new jc7(this) { // from class: xe1
            public final /* synthetic */ ComicBookDetailFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                BookInfoEntity bookInfo;
                int i5 = i3;
                ComicBookDetailFragment comicBookDetailFragment = this.b;
                switch (i5) {
                    case 0:
                        if (obj instanceof Pair) {
                            Pair pair = (Pair) obj;
                            if ((pair.getFirst() instanceof Boolean) && (pair.getSecond() instanceof String)) {
                                Object first = pair.getFirst();
                                first.getClass();
                                boolean zBooleanValue = ((Boolean) first).booleanValue();
                                Object second = pair.getSecond();
                                second.getClass();
                                if (((String) second).equals(((a) comicBookDetailFragment.l()).g)) {
                                    BookDetailEntity bookDetailEntity = ((a) comicBookDetailFragment.l()).W;
                                    if (bookDetailEntity != null && (bookInfo = bookDetailEntity.getBookInfo()) != null) {
                                        bookInfo.set_collect(zBooleanValue ? 1 : 0);
                                    }
                                    comicBookDetailFragment.v();
                                }
                                break;
                            }
                        }
                        break;
                    case 1:
                        kp0 kp0Var = (kp0) obj;
                        if (Intrinsics.b(kp0Var.a, ((a) comicBookDetailFragment.l()).g)) {
                            ((a) comicBookDetailFragment.l()).f808h = kp0Var.b;
                            ((a) comicBookDetailFragment.l()).f809i = kp0Var.d;
                            ((a) comicBookDetailFragment.l()).Y = kp0Var.c;
                            a.E((a) comicBookDetailFragment.l());
                        }
                        break;
                    default:
                        FragmentActivity activity = comicBookDetailFragment.getActivity();
                        if (activity != null) {
                            activity.finish();
                        }
                        break;
                }
            }
        });
        LiveEventBus.get("book_offline", String.class).observe(this, new jc7(this) { // from class: xe1
            public final /* synthetic */ ComicBookDetailFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                BookInfoEntity bookInfo;
                int i5 = i4;
                ComicBookDetailFragment comicBookDetailFragment = this.b;
                switch (i5) {
                    case 0:
                        if (obj instanceof Pair) {
                            Pair pair = (Pair) obj;
                            if ((pair.getFirst() instanceof Boolean) && (pair.getSecond() instanceof String)) {
                                Object first = pair.getFirst();
                                first.getClass();
                                boolean zBooleanValue = ((Boolean) first).booleanValue();
                                Object second = pair.getSecond();
                                second.getClass();
                                if (((String) second).equals(((a) comicBookDetailFragment.l()).g)) {
                                    BookDetailEntity bookDetailEntity = ((a) comicBookDetailFragment.l()).W;
                                    if (bookDetailEntity != null && (bookInfo = bookDetailEntity.getBookInfo()) != null) {
                                        bookInfo.set_collect(zBooleanValue ? 1 : 0);
                                    }
                                    comicBookDetailFragment.v();
                                }
                                break;
                            }
                        }
                        break;
                    case 1:
                        kp0 kp0Var = (kp0) obj;
                        if (Intrinsics.b(kp0Var.a, ((a) comicBookDetailFragment.l()).g)) {
                            ((a) comicBookDetailFragment.l()).f808h = kp0Var.b;
                            ((a) comicBookDetailFragment.l()).f809i = kp0Var.d;
                            ((a) comicBookDetailFragment.l()).Y = kp0Var.c;
                            a.E((a) comicBookDetailFragment.l());
                        }
                        break;
                    default:
                        FragmentActivity activity = comicBookDetailFragment.getActivity();
                        if (activity != null) {
                            activity.finish();
                        }
                        break;
                }
            }
        });
    }

    public final void v() {
        BookInfoEntity bookInfo;
        View view = ((cz3) k()).D;
        view.getClass();
        u8b.a(view, Integer.valueOf(z69.i()), Integer.valueOf(z69.i()));
        int i2 = (int) (((double) z69.i()) / 0.75d);
        ImageView imageView = ((cz3) k()).u;
        imageView.getClass();
        u8b.a(imageView, -1, Integer.valueOf(i2));
        View view2 = ((cz3) k()).C;
        view2.getClass();
        u8b.a(view2, -1, Integer.valueOf(i2));
        ((cz3) k()).D.setBackground(new oh(2));
        ConstraintLayout constraintLayout = ((cz3) k()).q;
        constraintLayout.getClass();
        if (!goa.k(constraintLayout)) {
            ConstraintLayout constraintLayout2 = ((cz3) k()).q;
            constraintLayout2.getClass();
            constraintLayout2.setVisibility(0);
        }
        BookDetailEntity bookDetailEntity = ((a) l()).W;
        if (bookDetailEntity == null || (bookInfo = bookDetailEntity.getBookInfo()) == null) {
            return;
        }
        TextView textView = ((cz3) k()).t.t;
        String book_title = bookInfo.getBook_title();
        if (book_title == null) {
            book_title = "";
        }
        textView.setText(book_title);
        String vipOffDiscountText = bookInfo.getVipOffDiscountText();
        if (vipOffDiscountText == null || vipOffDiscountText.length() <= 0) {
            ImageView imageView2 = ((cz3) k()).w;
            imageView2.getClass();
            imageView2.setVisibility(8);
            AppCompatTextView appCompatTextView = ((cz3) k()).B;
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(8);
        } else {
            ImageView imageView3 = ((cz3) k()).w;
            imageView3.getClass();
            imageView3.setVisibility(0);
            AppCompatTextView appCompatTextView2 = ((cz3) k()).B;
            appCompatTextView2.getClass();
            appCompatTextView2.setVisibility(0);
            ((cz3) k()).B.setText(bookInfo.getVipOffDiscountText());
            f6c.A(((cz3) k()).w, bookInfo.getIconPic(), Integer.valueOf(R.drawable.icon_bell), null, null, new Pair(Integer.valueOf(z69.a(16.0f)), Integer.valueOf(z69.a(16.0f))), false, null, 8120);
        }
        kq6 kq6Var = new kq6(new RoundedCornersTransformation(12, 0), new BlurTransformation(25, 15));
        Set set = x94.a;
        String book_pic = bookInfo.getBook_pic();
        ImageView imageView4 = ((cz3) k()).u;
        imageView4.getClass();
        x94.m(book_pic, imageView4, 0, Integer.valueOf(R.drawable.icon_poster_default), null, null, kq6Var, new Pair(Integer.valueOf(z69.i()), Integer.valueOf(i2)), false, false, false, new ImageProcessOptions(Integer.valueOf(z69.i()), null, null, 6, null), 7984);
        ((cz3) k()).v.setImageResource(bookInfo.is_collect() == 1 ? R.drawable.icon_item_video_collect : R.drawable.icon_item_video_collect_empty);
    }
}
