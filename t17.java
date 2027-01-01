package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.facebook.imageutils.TiffUtil;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.SupperMultiViewBinder;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.foryou.bean.RemindStatus;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewBookFragment;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.d;
import com.newleaf.app.android.victor.notice.c;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.util.g;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class t17 extends SupperMultiViewBinder {
    public final ForYouNewBookFragment a;
    public final d b;
    public final Lazy c;
    public Pair d;
    public boolean e;

    public t17(ForYouNewBookFragment forYouNewBookFragment, d dVar) {
        super(forYouNewBookFragment);
        this.a = forYouNewBookFragment;
        this.b = dVar;
        this.c = a.b(new xt6(13));
        g gVar = g.a;
        this.e = g.j();
    }

    public static void b(tf5 tf5Var, int i2, int i3) {
        if (i2 == 0) {
            ImageView imageView = tf5Var.w;
            TextView textView = tf5Var.F;
            imageView.setImageResource(R.drawable.icon_coupons_gray);
            textView.getClass();
            textView.setVisibility(i3 > 0 ? 0 : 8);
            textView.setText(String.valueOf(i3));
            textView.setTextColor(pq1.getColor(textView.getContext(), R.color.color_ffffff_alpha_50));
            AppCompatTextView appCompatTextView = tf5Var.G;
            appCompatTextView.setText(appCompatTextView.getContext().getString(R.string.coming_soon));
            return;
        }
        if (i2 == 1) {
            ImageView imageView2 = tf5Var.w;
            TextView textView2 = tf5Var.F;
            imageView2.setImageResource(R.drawable.icon_coupons_white);
            textView2.getClass();
            textView2.setVisibility(i3 > 0 ? 0 : 8);
            textView2.setText(String.valueOf(i3));
            textView2.setTextColor(pq1.getColor(textView2.getContext(), R.color.color_ffffff_alpha_90));
            AppCompatTextView appCompatTextView2 = tf5Var.G;
            appCompatTextView2.setText(appCompatTextView2.getContext().getString(R.string.v_free_coupons));
            return;
        }
        if (i2 == 2 || i2 == 3) {
            ImageView imageView3 = tf5Var.w;
            TextView textView3 = tf5Var.F;
            imageView3.setImageResource(R.drawable.icon_coupons_gray);
            textView3.getClass();
            textView3.setVisibility(i3 > 0 ? 0 : 8);
            textView3.setText(String.valueOf(i3));
            textView3.setTextColor(pq1.getColor(textView3.getContext(), R.color.color_ffffff_alpha_50));
            AppCompatTextView appCompatTextView3 = tf5Var.G;
            appCompatTextView3.setText(appCompatTextView3.getContext().getString(R.string.v_receive_today));
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x01ec  */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(r17 r17Var, pf0 pf0Var) {
        int i2;
        ImageView imageView;
        Object objH;
        String string;
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        r17Var.getClass();
        pf0Var.getClass();
        final tf5 tf5Var = (tf5) r17Var.getDataBinding();
        int position = getPosition(r17Var);
        final HallBookBean hallBookBean = pf0Var.a;
        long online_at = hallBookBean.getOnline_at();
        final int i3 = 1;
        if (online_at > 0) {
            long j = online_at * 1000;
            String strI0 = mq5.i0(j, "MMM#dd#HH:mm");
            strI0.getClass();
            List listSplit$default = StringsKt__StringsKt.split$default(strI0, new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null);
            AppCompatTextView appCompatTextView = tf5Var.J;
            Context context = appCompatTextView.getContext();
            context.getClass();
            try {
                px8 px8Var = Result.Companion;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j);
                switch (calendar.get(2) + 1) {
                    case 1:
                        string = context.getString(R.string.v_month_1);
                        break;
                    case 2:
                        string = context.getString(R.string.v_month_2);
                        break;
                    case 3:
                        string = context.getString(R.string.v_month_3);
                        break;
                    case 4:
                        string = context.getString(R.string.v_month_4);
                        break;
                    case 5:
                        string = context.getString(R.string.v_month_5);
                        break;
                    case 6:
                        string = context.getString(R.string.v_month_6);
                        break;
                    case 7:
                        string = context.getString(R.string.v_month_7);
                        break;
                    case 8:
                        string = context.getString(R.string.v_month_8);
                        break;
                    case 9:
                        string = context.getString(R.string.v_month_9);
                        break;
                    case 10:
                        string = context.getString(R.string.v_month_10);
                        break;
                    case 11:
                        string = context.getString(R.string.v_month_11);
                        break;
                    case 12:
                        string = context.getString(R.string.v_month_12);
                        break;
                    default:
                        string = "";
                        break;
                }
                objH = Result.m806constructorimpl(string);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            if (Result.m812isFailureimpl(objH)) {
                objH = "";
            }
            appCompatTextView.setText((String) objH);
            tf5Var.H.setText((CharSequence) (1 < listSplit$default.size() ? listSplit$default.get(1) : ""));
            tf5Var.I.setText((CharSequence) (2 < listSplit$default.size() ? listSplit$default.get(2) : ""));
        } else {
            tf5Var.J.setText("");
            tf5Var.H.setText("");
            tf5Var.I.setText("");
        }
        TextView textView = tf5Var.E;
        ImageView imageView2 = tf5Var.v;
        ImageView imageView3 = tf5Var.x;
        ImageView imageView4 = tf5Var.y;
        TextView textView2 = tf5Var.D;
        ImageView imageView5 = tf5Var.z;
        textView.setText(hallBookBean.getBook_title());
        tf5Var.E.getClass();
        hallBookBean.getBook_title();
        textView2.setText(hallBookBean.getSpecial_desc());
        hallBookBean.getSpecial_desc();
        Set set = x94.a;
        String book_pic = hallBookBean.getBook_pic();
        imageView2.getClass();
        Pair pair = this.d;
        boolean zNeedLoadImageForARGB8888 = hallBookBean.needLoadImageForARGB8888();
        Pair pair2 = this.d;
        x94.g(book_pic, imageView2, numValueOf, numValueOf, null, pair, false, false, zNeedLoadImageForARGB8888, new ImageProcessOptions(pair2 != null ? (Integer) pair2.getFirst() : null, null, null, 6, null), 3024);
        List<TagBean> tag_list = hallBookBean.getTag_list();
        if (tag_list != null) {
            q adapter = tf5Var.C.getAdapter();
            MultiTypeAdapter multiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
            if (multiTypeAdapter != null) {
                ArrayList arrayList = new ArrayList();
                for (TagBean tagBean : tag_list) {
                    String tagName = tagBean.getTagName();
                    Lazy lazy = qy9.a;
                    if (tagName == null) {
                        tagName = "";
                    }
                    String book_id = hallBookBean.getBook_id();
                    if (book_id == null) {
                        book_id = "";
                    }
                    String tagId = tagBean.getTagId();
                    if (tagId == null) {
                        tagId = "";
                    }
                    arrayList.add(new oba(tagName, book_id, tagId, position, hallBookBean.getBook_type()));
                }
                i2 = position;
                if (!arrayList.isEmpty()) {
                    multiTypeAdapter.setItems(arrayList);
                    multiTypeAdapter.notifyDataSetChanged();
                }
            } else {
                i2 = position;
            }
        } else {
            i2 = position;
        }
        b((tf5) r17Var.getDataBinding(), hallBookBean.getGet_coupon_status(), hallBookBean.getLeftDays());
        int set_remind = hallBookBean.getSet_remind();
        AppCompatTextView appCompatTextView2 = tf5Var.K;
        if (set_remind == 1) {
            appCompatTextView2.setText(appCompatTextView2.getContext().getString(R.string.notice_reserved));
            imageView4.setImageResource(R.drawable.icon_reminded_fouyou);
        } else {
            appCompatTextView2.setText(appCompatTextView2.getContext().getString(R.string.remind_me));
            imageView4.setImageResource(R.drawable.icon_book_detail_notification);
        }
        imageView5.getClass();
        if (this.e) {
            imageView = imageView5;
            imageView.setImageResource(R.drawable.icon_sound_open_24);
            imageView.setContentDescription(ji1.o(R.string.description_autoplay_volacal));
        } else {
            imageView = imageView5;
            imageView.setImageResource(R.drawable.icon_sound_close_24);
            imageView.setContentDescription(ji1.o(R.string.description_autoplay_mute));
        }
        imageView.setVisibility(hallBookBean.getHave_trailer() ? 0 : 8);
        goa.n(new l25(this, 10), imageView);
        vb vbVar = new vb(this, i2, hallBookBean, 8);
        imageView3.getClass();
        imageView3.setVisibility(hallBookBean.getHave_trailer() ? 0 : 8);
        goa.n(vbVar, imageView3);
        if (hallBookBean.getHave_trailer()) {
            goa.n(vbVar, imageView2);
        } else {
            goa.n(new xt6(12), imageView2);
        }
        goa.n(new lp0(hallBookBean, i2, 3), tf5Var.t);
        final int i4 = 0;
        goa.n(new Function0() { // from class: p17
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                final tf5 tf5Var2 = tf5Var;
                t17 t17Var = this;
                final HallBookBean hallBookBean2 = hallBookBean;
                final int i6 = 1;
                switch (i5) {
                    case 0:
                        if (hallBookBean2.getGet_coupon_status() == 1 || hallBookBean2.getGet_coupon_status() == 2 || hallBookBean2.getGet_coupon_status() == 3) {
                            fp4.a((c) t17Var.c.getValue(), hallBookBean2.getBook_id(), Integer.valueOf(hallBookBean2.getGet_coupon_status()), null, 4);
                        } else {
                            rea.j(tf5Var2.q.getContext().getString(R.string.new_coming_soon_toast));
                        }
                        break;
                    default:
                        Lazy lazy2 = t17Var.c;
                        if (hallBookBean2.getSet_remind() == 1) {
                            final int i7 = 0;
                            fp4.a((c) lazy2.getValue(), hallBookBean2.getBook_id(), null, new Function1() { // from class: q17
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    int i8 = i7;
                                    tf5 tf5Var3 = tf5Var2;
                                    HallBookBean hallBookBean3 = hallBookBean2;
                                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                    switch (i8) {
                                        case 0:
                                            if (zBooleanValue) {
                                                hallBookBean3.setSet_remind(0);
                                                AppCompatTextView appCompatTextView3 = tf5Var3.K;
                                                appCompatTextView3.setText(appCompatTextView3.getContext().getString(R.string.remind_me));
                                                tf5Var3.y.setImageResource(R.drawable.icon_book_detail_notification);
                                            }
                                            break;
                                        default:
                                            if (zBooleanValue) {
                                                hallBookBean3.setSet_remind(1);
                                                AppCompatTextView appCompatTextView4 = tf5Var3.K;
                                                appCompatTextView4.setText(appCompatTextView4.getContext().getString(R.string.notice_reserved));
                                                tf5Var3.y.setImageResource(R.drawable.icon_reminded_fouyou);
                                            }
                                            break;
                                    }
                                    return Unit.a;
                                }
                            }, 2);
                        } else {
                            ((c) lazy2.getValue()).k(hallBookBean2.getBook_id(), new Function1() { // from class: q17
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    int i8 = i6;
                                    tf5 tf5Var3 = tf5Var2;
                                    HallBookBean hallBookBean3 = hallBookBean2;
                                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                    switch (i8) {
                                        case 0:
                                            if (zBooleanValue) {
                                                hallBookBean3.setSet_remind(0);
                                                AppCompatTextView appCompatTextView3 = tf5Var3.K;
                                                appCompatTextView3.setText(appCompatTextView3.getContext().getString(R.string.remind_me));
                                                tf5Var3.y.setImageResource(R.drawable.icon_book_detail_notification);
                                            }
                                            break;
                                        default:
                                            if (zBooleanValue) {
                                                hallBookBean3.setSet_remind(1);
                                                AppCompatTextView appCompatTextView4 = tf5Var3.K;
                                                appCompatTextView4.setText(appCompatTextView4.getContext().getString(R.string.notice_reserved));
                                                tf5Var3.y.setImageResource(R.drawable.icon_reminded_fouyou);
                                            }
                                            break;
                                    }
                                    return Unit.a;
                                }
                            });
                        }
                        break;
                }
                return Unit.a;
            }
        }, tf5Var.q);
        goa.n(new Function0() { // from class: p17
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i3;
                final tf5 tf5Var2 = tf5Var;
                t17 t17Var = this;
                final HallBookBean hallBookBean2 = hallBookBean;
                final int i6 = 1;
                switch (i5) {
                    case 0:
                        if (hallBookBean2.getGet_coupon_status() == 1 || hallBookBean2.getGet_coupon_status() == 2 || hallBookBean2.getGet_coupon_status() == 3) {
                            fp4.a((c) t17Var.c.getValue(), hallBookBean2.getBook_id(), Integer.valueOf(hallBookBean2.getGet_coupon_status()), null, 4);
                        } else {
                            rea.j(tf5Var2.q.getContext().getString(R.string.new_coming_soon_toast));
                        }
                        break;
                    default:
                        Lazy lazy2 = t17Var.c;
                        if (hallBookBean2.getSet_remind() == 1) {
                            final int i7 = 0;
                            fp4.a((c) lazy2.getValue(), hallBookBean2.getBook_id(), null, new Function1() { // from class: q17
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    int i8 = i7;
                                    tf5 tf5Var3 = tf5Var2;
                                    HallBookBean hallBookBean3 = hallBookBean2;
                                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                    switch (i8) {
                                        case 0:
                                            if (zBooleanValue) {
                                                hallBookBean3.setSet_remind(0);
                                                AppCompatTextView appCompatTextView3 = tf5Var3.K;
                                                appCompatTextView3.setText(appCompatTextView3.getContext().getString(R.string.remind_me));
                                                tf5Var3.y.setImageResource(R.drawable.icon_book_detail_notification);
                                            }
                                            break;
                                        default:
                                            if (zBooleanValue) {
                                                hallBookBean3.setSet_remind(1);
                                                AppCompatTextView appCompatTextView4 = tf5Var3.K;
                                                appCompatTextView4.setText(appCompatTextView4.getContext().getString(R.string.notice_reserved));
                                                tf5Var3.y.setImageResource(R.drawable.icon_reminded_fouyou);
                                            }
                                            break;
                                    }
                                    return Unit.a;
                                }
                            }, 2);
                        } else {
                            ((c) lazy2.getValue()).k(hallBookBean2.getBook_id(), new Function1() { // from class: q17
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    int i8 = i6;
                                    tf5 tf5Var3 = tf5Var2;
                                    HallBookBean hallBookBean3 = hallBookBean2;
                                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                    switch (i8) {
                                        case 0:
                                            if (zBooleanValue) {
                                                hallBookBean3.setSet_remind(0);
                                                AppCompatTextView appCompatTextView3 = tf5Var3.K;
                                                appCompatTextView3.setText(appCompatTextView3.getContext().getString(R.string.remind_me));
                                                tf5Var3.y.setImageResource(R.drawable.icon_book_detail_notification);
                                            }
                                            break;
                                        default:
                                            if (zBooleanValue) {
                                                hallBookBean3.setSet_remind(1);
                                                AppCompatTextView appCompatTextView4 = tf5Var3.K;
                                                appCompatTextView4.setText(appCompatTextView4.getContext().getString(R.string.notice_reserved));
                                                tf5Var3.y.setImageResource(R.drawable.icon_reminded_fouyou);
                                            }
                                            break;
                                    }
                                    return Unit.a;
                                }
                            });
                        }
                        break;
                }
                return Unit.a;
            }
        }, tf5Var.r);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj, List list) {
        r17 r17Var = (r17) c0Var;
        pf0 pf0Var = (pf0) obj;
        r17Var.getClass();
        pf0Var.getClass();
        HallBookBean hallBookBean = pf0Var.a;
        list.getClass();
        if (list.isEmpty()) {
            onBindViewHolder(r17Var, pf0Var);
            return;
        }
        Object objP = CollectionsKt.P(list);
        if (Intrinsics.b(objP, "SoundSwitch")) {
            ImageView imageView = ((tf5) r17Var.getDataBinding()).z;
            imageView.getClass();
            if (this.e) {
                imageView.setImageResource(R.drawable.icon_sound_open_24);
                imageView.setContentDescription(ji1.o(R.string.description_autoplay_volacal));
                return;
            } else {
                imageView.setImageResource(R.drawable.icon_sound_close_24);
                imageView.setContentDescription(ji1.o(R.string.description_autoplay_mute));
                return;
            }
        }
        if (Intrinsics.b(objP, "Reset")) {
            tf5 tf5Var = (tf5) r17Var.getDataBinding();
            if (hallBookBean.getHave_trailer()) {
                ImageView imageView2 = tf5Var.x;
                imageView2.getClass();
                imageView2.setVisibility(0);
            }
            ImageView imageView3 = tf5Var.v;
            imageView3.getClass();
            imageView3.setVisibility(0);
            return;
        }
        if (objP instanceof RemindStatus) {
            tf5 tf5Var2 = (tf5) r17Var.getDataBinding();
            if (hallBookBean.getSet_remind() == 1) {
                AppCompatTextView appCompatTextView = tf5Var2.K;
                appCompatTextView.setText(appCompatTextView.getContext().getString(R.string.notice_reserved));
                tf5Var2.y.setImageResource(R.drawable.icon_reminded_fouyou);
            } else {
                AppCompatTextView appCompatTextView2 = tf5Var2.K;
                appCompatTextView2.setText(appCompatTextView2.getContext().getString(R.string.remind_me));
                tf5Var2.y.setImageResource(R.drawable.icon_book_detail_notification);
            }
            b(tf5Var2, hallBookBean.getGet_coupon_status(), hallBookBean.getLeftDays());
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final c0 onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i2;
        int iA;
        layoutInflater.getClass();
        viewGroup.getClass();
        tf5 tf5Var = (tf5) z02.c(layoutInflater, R.layout.item_view_binder_foryou_newbook, viewGroup, false);
        tf5Var.s(getMLifecycleOwner());
        ConstraintLayout constraintLayout = tf5Var.s;
        FrameLayout frameLayout = tf5Var.u;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (z69.c) {
            i2 = z69.a(375.0f);
            iA = z69.a(32.0f);
        } else {
            i2 = z69.i();
            iA = z69.a(32.0f);
        }
        int i3 = i2 - iA;
        layoutParams.width = i3;
        int iA2 = (i3 - z69.a(45.0f)) - z69.a(24.0f);
        ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
        int i4 = (iA2 * 364) / TiffUtil.TIFF_TAG_ORIENTATION;
        layoutParams2.height = i4;
        frameLayout.setLayoutParams(layoutParams2);
        u8b.r(goa.e(8.0f), frameLayout);
        this.d = new Pair(Integer.valueOf(iA2), Integer.valueOf(i4));
        constraintLayout.setLayoutParams(layoutParams);
        RecyclerView recyclerView = tf5Var.C;
        recyclerView.getClass();
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(recyclerView.getContext());
        flexboxLayoutManager.E(0);
        recyclerView.setLayoutManager(flexboxLayoutManager);
        recyclerView.addItemDecoration(new rl9(0, goa.e(6.0f), goa.e(6.0f), true));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        observableListMultiTypeAdapter.register(oba.class, (ItemViewDelegate) new s17(this, this.a));
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        return new r17(tf5Var);
    }
}
