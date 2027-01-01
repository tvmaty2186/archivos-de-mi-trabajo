package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.crazymaple.reelshort.comic.read.activity.c;
import com.crazymaple.reelshort.comic.read.adapter.viewholder.ComicUnlockPanelViewHolder$1;
import com.crazymaple.reelshort.comic.view.ComicNoTouchRecyclerView;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.ButtonBean;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class eh1 extends fh1 {
    public static final /* synthetic */ int k = 0;
    public final ds5 c;
    public final k75 d;
    public final c e;
    public final boolean f;
    public final Lazy g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f2682h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f2683i;
    public final Lazy j;

    /* JADX WARN: Illegal instructions before constructor call */
    public eh1(ds5 ds5Var, k75 k75Var, c cVar, boolean z) {
        ds5Var.getClass();
        cVar.getClass();
        View view = k75Var.d;
        view.getClass();
        super(view);
        this.c = ds5Var;
        this.d = k75Var;
        this.e = cVar;
        this.f = z;
        ComicNoTouchRecyclerView comicNoTouchRecyclerView = k75Var.s;
        comicNoTouchRecyclerView.setItemAnimator(null);
        comicNoTouchRecyclerView.setLayoutManager(new ComicUnlockPanelViewHolder$1(view.getContext()));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        observableListMultiTypeAdapter.register(ag1.class, (ItemViewDelegate) new bh1(this, ds5Var));
        comicNoTouchRecyclerView.setAdapter(observableListMultiTypeAdapter);
        final int i2 = 0;
        this.g = a.b(new Function0(this) { // from class: zg1
            public final /* synthetic */ eh1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                final eh1 eh1Var = this.b;
                switch (i3) {
                    case 0:
                        return new hc(eh1Var.c);
                    case 1:
                        final int i4 = 0;
                        return new jc7() { // from class: xg1
                            @Override // defpackage.jc7
                            public final void onChanged(Object obj) {
                                q adapter;
                                int i5 = i4;
                                eh1 eh1Var2 = eh1Var;
                                switch (i5) {
                                    case 0:
                                        if (Intrinsics.b((String) obj, "refresh_ad_num") && (adapter = eh1Var2.d.t.getAdapter()) != null) {
                                            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        ((Pair) obj).getClass();
                                        eh1Var2.g();
                                        break;
                                    default:
                                        eh1Var2.h(((Boolean) obj).booleanValue());
                                        break;
                                }
                            }
                        };
                    case 2:
                        final int i5 = 2;
                        return new jc7() { // from class: xg1
                            @Override // defpackage.jc7
                            public final void onChanged(Object obj) {
                                q adapter;
                                int i6 = i5;
                                eh1 eh1Var2 = eh1Var;
                                switch (i6) {
                                    case 0:
                                        if (Intrinsics.b((String) obj, "refresh_ad_num") && (adapter = eh1Var2.d.t.getAdapter()) != null) {
                                            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        ((Pair) obj).getClass();
                                        eh1Var2.g();
                                        break;
                                    default:
                                        eh1Var2.h(((Boolean) obj).booleanValue());
                                        break;
                                }
                            }
                        };
                    default:
                        final int i6 = 1;
                        return new jc7() { // from class: xg1
                            @Override // defpackage.jc7
                            public final void onChanged(Object obj) {
                                q adapter;
                                int i7 = i6;
                                eh1 eh1Var2 = eh1Var;
                                switch (i7) {
                                    case 0:
                                        if (Intrinsics.b((String) obj, "refresh_ad_num") && (adapter = eh1Var2.d.t.getAdapter()) != null) {
                                            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        ((Pair) obj).getClass();
                                        eh1Var2.g();
                                        break;
                                    default:
                                        eh1Var2.h(((Boolean) obj).booleanValue());
                                        break;
                                }
                            }
                        };
                }
            }
        });
        final int i3 = 1;
        this.f2682h = a.b(new Function0(this) { // from class: zg1
            public final /* synthetic */ eh1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                final eh1 eh1Var = this.b;
                switch (i4) {
                    case 0:
                        return new hc(eh1Var.c);
                    case 1:
                        final int i5 = 0;
                        return new jc7() { // from class: xg1
                            @Override // defpackage.jc7
                            public final void onChanged(Object obj) {
                                q adapter;
                                int i7 = i5;
                                eh1 eh1Var2 = eh1Var;
                                switch (i7) {
                                    case 0:
                                        if (Intrinsics.b((String) obj, "refresh_ad_num") && (adapter = eh1Var2.d.t.getAdapter()) != null) {
                                            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        ((Pair) obj).getClass();
                                        eh1Var2.g();
                                        break;
                                    default:
                                        eh1Var2.h(((Boolean) obj).booleanValue());
                                        break;
                                }
                            }
                        };
                    case 2:
                        final int i6 = 2;
                        return new jc7() { // from class: xg1
                            @Override // defpackage.jc7
                            public final void onChanged(Object obj) {
                                q adapter;
                                int i7 = i6;
                                eh1 eh1Var2 = eh1Var;
                                switch (i7) {
                                    case 0:
                                        if (Intrinsics.b((String) obj, "refresh_ad_num") && (adapter = eh1Var2.d.t.getAdapter()) != null) {
                                            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        ((Pair) obj).getClass();
                                        eh1Var2.g();
                                        break;
                                    default:
                                        eh1Var2.h(((Boolean) obj).booleanValue());
                                        break;
                                }
                            }
                        };
                    default:
                        final int i7 = 1;
                        return new jc7() { // from class: xg1
                            @Override // defpackage.jc7
                            public final void onChanged(Object obj) {
                                q adapter;
                                int i8 = i7;
                                eh1 eh1Var2 = eh1Var;
                                switch (i8) {
                                    case 0:
                                        if (Intrinsics.b((String) obj, "refresh_ad_num") && (adapter = eh1Var2.d.t.getAdapter()) != null) {
                                            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        ((Pair) obj).getClass();
                                        eh1Var2.g();
                                        break;
                                    default:
                                        eh1Var2.h(((Boolean) obj).booleanValue());
                                        break;
                                }
                            }
                        };
                }
            }
        });
        final int i4 = 2;
        this.f2683i = a.b(new Function0(this) { // from class: zg1
            public final /* synthetic */ eh1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                final eh1 eh1Var = this.b;
                switch (i5) {
                    case 0:
                        return new hc(eh1Var.c);
                    case 1:
                        final int i6 = 0;
                        return new jc7() { // from class: xg1
                            @Override // defpackage.jc7
                            public final void onChanged(Object obj) {
                                q adapter;
                                int i8 = i6;
                                eh1 eh1Var2 = eh1Var;
                                switch (i8) {
                                    case 0:
                                        if (Intrinsics.b((String) obj, "refresh_ad_num") && (adapter = eh1Var2.d.t.getAdapter()) != null) {
                                            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        ((Pair) obj).getClass();
                                        eh1Var2.g();
                                        break;
                                    default:
                                        eh1Var2.h(((Boolean) obj).booleanValue());
                                        break;
                                }
                            }
                        };
                    case 2:
                        final int i7 = 2;
                        return new jc7() { // from class: xg1
                            @Override // defpackage.jc7
                            public final void onChanged(Object obj) {
                                q adapter;
                                int i8 = i7;
                                eh1 eh1Var2 = eh1Var;
                                switch (i8) {
                                    case 0:
                                        if (Intrinsics.b((String) obj, "refresh_ad_num") && (adapter = eh1Var2.d.t.getAdapter()) != null) {
                                            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        ((Pair) obj).getClass();
                                        eh1Var2.g();
                                        break;
                                    default:
                                        eh1Var2.h(((Boolean) obj).booleanValue());
                                        break;
                                }
                            }
                        };
                    default:
                        final int i8 = 1;
                        return new jc7() { // from class: xg1
                            @Override // defpackage.jc7
                            public final void onChanged(Object obj) {
                                q adapter;
                                int i9 = i8;
                                eh1 eh1Var2 = eh1Var;
                                switch (i9) {
                                    case 0:
                                        if (Intrinsics.b((String) obj, "refresh_ad_num") && (adapter = eh1Var2.d.t.getAdapter()) != null) {
                                            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        ((Pair) obj).getClass();
                                        eh1Var2.g();
                                        break;
                                    default:
                                        eh1Var2.h(((Boolean) obj).booleanValue());
                                        break;
                                }
                            }
                        };
                }
            }
        });
        final int i5 = 3;
        this.j = a.b(new Function0(this) { // from class: zg1
            public final /* synthetic */ eh1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                final eh1 eh1Var = this.b;
                switch (i6) {
                    case 0:
                        return new hc(eh1Var.c);
                    case 1:
                        final int i7 = 0;
                        return new jc7() { // from class: xg1
                            @Override // defpackage.jc7
                            public final void onChanged(Object obj) {
                                q adapter;
                                int i9 = i7;
                                eh1 eh1Var2 = eh1Var;
                                switch (i9) {
                                    case 0:
                                        if (Intrinsics.b((String) obj, "refresh_ad_num") && (adapter = eh1Var2.d.t.getAdapter()) != null) {
                                            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        ((Pair) obj).getClass();
                                        eh1Var2.g();
                                        break;
                                    default:
                                        eh1Var2.h(((Boolean) obj).booleanValue());
                                        break;
                                }
                            }
                        };
                    case 2:
                        final int i8 = 2;
                        return new jc7() { // from class: xg1
                            @Override // defpackage.jc7
                            public final void onChanged(Object obj) {
                                q adapter;
                                int i9 = i8;
                                eh1 eh1Var2 = eh1Var;
                                switch (i9) {
                                    case 0:
                                        if (Intrinsics.b((String) obj, "refresh_ad_num") && (adapter = eh1Var2.d.t.getAdapter()) != null) {
                                            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        ((Pair) obj).getClass();
                                        eh1Var2.g();
                                        break;
                                    default:
                                        eh1Var2.h(((Boolean) obj).booleanValue());
                                        break;
                                }
                            }
                        };
                    default:
                        final int i9 = 1;
                        return new jc7() { // from class: xg1
                            @Override // defpackage.jc7
                            public final void onChanged(Object obj) {
                                q adapter;
                                int i10 = i9;
                                eh1 eh1Var2 = eh1Var;
                                switch (i10) {
                                    case 0:
                                        if (Intrinsics.b((String) obj, "refresh_ad_num") && (adapter = eh1Var2.d.t.getAdapter()) != null) {
                                            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        ((Pair) obj).getClass();
                                        eh1Var2.g();
                                        break;
                                    default:
                                        eh1Var2.h(((Boolean) obj).booleanValue());
                                        break;
                                }
                            }
                        };
                }
            }
        });
    }

    @Override // defpackage.fh1
    public final void a(ed0 ed0Var) {
        if (ed0Var instanceof wg1) {
            wg1 wg1Var = (wg1) ed0Var;
            ArrayList arrayList = wg1Var.g;
            f("show", wg1Var.f);
            k75 k75Var = this.d;
            k75Var.r.setImageDrawable(new xx1(cd1.k(new rx1(cd1.k(new qx1(Color.parseColor("#B2141414"), 0.0f), new qx1(Color.parseColor("#141414"), 0.6f)), CustomBackgroundLinearDrawable$Angle.TOP_BOTTOM)), 0.0f, null, 0.0f, 0.0f, null, 0.0f, 0.0f, EventTypeExtended.EVENT_TYPE_EXTENDED_REQUEST_DESTROYED_VALUE));
            i(wg1Var, true);
            q adapter = k75Var.s.getAdapter();
            adapter.getClass();
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = (ObservableListMultiTypeAdapter) adapter;
            observableListMultiTypeAdapter.setItems(arrayList);
            observableListMultiTypeAdapter.notifyItemRangeChanged(0, arrayList.size());
        }
    }

    @Override // defpackage.fh1
    public final void c() {
        c cVar = this.e;
        mr6 mr6VarQ = cVar.q();
        jc7 jc7Var = (jc7) this.f2682h.getValue();
        ds5 ds5Var = this.c;
        mr6VarQ.observe(ds5Var, jc7Var);
        cVar.v().observe(ds5Var, (jc7) this.f2683i.getValue());
        cVar.c0.observe(ds5Var, (jc7) this.j.getValue());
    }

    @Override // defpackage.fh1
    public final void d() {
        c cVar = this.e;
        cVar.q().removeObserver((jc7) this.f2682h.getValue());
        cVar.v().removeObserver((jc7) this.f2683i.getValue());
        cVar.c0.removeObserver((jc7) this.j.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(String str, BookChapterEntity bookChapterEntity) {
        int adv_limit_times;
        int jumpType;
        if (this.f) {
            Object obj = null;
            AdvUnlockEntity advUnlock = (str.equals("show") || str.equals("ad_unlock_click")) ? bookChapterEntity.getAdvUnlock() : null;
            c cVar = this.e;
            List<ButtonBean> buttons = cVar.D.getUnlockPanel().getButtons();
            if (buttons != null) {
                for (Object obj2 : buttons) {
                    if (((ButtonBean) obj2).getType() == 3) {
                        obj = obj2;
                        break;
                    }
                }
                obj = (ButtonBean) obj;
            }
            com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
            String book_id = bookChapterEntity.getBook_id();
            AdvUnlockEntity advUnlockEntity = advUnlock;
            String chapter_id = bookChapterEntity.getChapter_id();
            ButtonBean buttonBean = obj;
            int sequence = bookChapterEntity.getSequence();
            String t_book_id = bookChapterEntity.getT_book_id();
            if (t_book_id == null) {
                t_book_id = "";
            }
            Integer numValueOf = Integer.valueOf(advUnlockEntity != null ? advUnlockEntity.getAdv_chapters() : -1);
            Integer numValueOf2 = Integer.valueOf((str.equals("show") || str.equals("click")) ? bookChapterEntity.getUnlock_coins() : 0);
            int require_watch = advUnlockEntity != null ? advUnlockEntity.getRequire_watch() : -1;
            int adv_used_times = advUnlockEntity != null ? advUnlockEntity.getAdv_used_times() : -1;
            if (advUnlockEntity != null) {
                adv_limit_times = advUnlockEntity.getAdv_limit_times();
                jumpType = -1;
            } else {
                adv_limit_times = -1;
                jumpType = -1;
            }
            String str2 = cVar.l;
            Pair pair = (Pair) cVar.c0.getValue();
            int iIntValue = pair != null ? ((Number) pair.getSecond()).intValue() : 0;
            int iC = d12.C(bookChapterEntity);
            if (buttonBean != 0) {
                jumpType = buttonBean.getJumpType();
            }
            String str3 = t_book_id;
            int i2 = adv_limit_times;
            cVar2.f1(str, book_id, chapter_id, sequence, str3, numValueOf, numValueOf2, require_watch, adv_used_times, i2, str2, iIntValue, iC, Integer.valueOf(jumpType), Integer.valueOf(cVar.D.getPay_mode()), this.d.d.getResources().getConfiguration().orientation, 1, "comic_reader");
        }
    }

    public final void g() {
        CheckBox checkBox = this.d.q;
        Pair pair = (Pair) this.e.c0.getValue();
        boolean z = false;
        if (pair != null && ((Number) pair.getSecond()).intValue() == 1) {
            z = true;
        }
        checkBox.setChecked(z);
    }

    public final void h(boolean z) {
        k75 k75Var = this.d;
        RecyclerView recyclerView = k75Var.t;
        recyclerView.getClass();
        recyclerView.setVisibility(!z ? 4 : 0);
        AppCompatTextView appCompatTextView = k75Var.u;
        appCompatTextView.getClass();
        appCompatTextView.setVisibility(z ? 0 : 4);
        BookChapterEntity bookChapterEntityK = this.e.k();
        if (bookChapterEntityK != null && bookChapterEntityK.getAuto_unlock_switch() && z) {
            CheckBox checkBox = k75Var.q;
            checkBox.getClass();
            goa.s(checkBox);
        } else {
            CheckBox checkBox2 = k75Var.q;
            checkBox2.getClass();
            goa.j(checkBox2);
        }
    }

    public final void i(final wg1 wg1Var, boolean z) {
        String string;
        BookChapterEntity bookChapterEntity = wg1Var.f;
        k75 k75Var = this.d;
        View view = k75Var.d;
        web webVar = k75Var.v;
        CheckBox checkBox = k75Var.q;
        Context context = view.getContext();
        AppCompatTextView appCompatTextView = k75Var.u;
        appCompatTextView.getClass();
        try {
            r34.H(appCompatTextView, goa.e(8.0f), goa.e(18.0f));
        } catch (Exception e) {
            yz0.p("UnlockUIHelper.setTextViewAutoSize error=", e);
        }
        c cVar = this.e;
        if (cVar.D.isServiceData()) {
            string = cVar.D.getUnlockPanel().getTitle();
            if (string == null) {
                string = "";
            }
        } else {
            string = pq1.getString(context, R.string.unlock_panel_title);
        }
        appCompatTextView.setText(string);
        g();
        final int i2 = 0;
        if (bookChapterEntity.getAuto_unlock_switch()) {
            String autoUnlockTitle = cVar.D.getUnlockPanel().getAutoUnlockTitle();
            if (autoUnlockTitle == null) {
                autoUnlockTitle = pq1.getString(context, R.string.auto_unlock);
                autoUnlockTitle.getClass();
            }
            checkBox.setText(autoUnlockTitle);
            checkBox.setVisibility(0);
        } else {
            checkBox.getClass();
            checkBox.setVisibility(4);
        }
        final int i3 = 1;
        checkBox.setOnCheckedChangeListener(new g61(this, i3));
        RecyclerView recyclerView = k75Var.t;
        recyclerView.getClass();
        ArrayList arrayList = new ArrayList();
        List<ButtonBean> buttons = cVar.D.getUnlockPanel().getButtons();
        int i4 = 2;
        if (buttons != null) {
            for (ButtonBean buttonBean : buttons) {
                buttonBean.setIconRes(R.drawable.icon_coins_16);
                int type = buttonBean.getType();
                if (type == 2) {
                    arrayList.add(buttonBean);
                } else if (type == 3) {
                    arrayList.add(new ch1(buttonBean));
                }
            }
        }
        if (arrayList.isEmpty()) {
            String strO = ji1.o(R.string.unlock_now);
            strO.getClass();
            arrayList.add(new ButtonBean(2, strO, null, true, 0, 0, R.drawable.icon_coins_16, null, 180, null));
        }
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new rl9(0, 0, goa.e(12.0f), true));
        }
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(arrayList);
        Context context2 = recyclerView.getContext();
        if ((context2 instanceof AppCompatActivity ? (AppCompatActivity) context2 : null) != null) {
            int unlock_coins = bookChapterEntity.getUnlock_coins();
            observableListMultiTypeAdapter.register(ButtonBean.class, (ItemViewDelegate) ll4.M(this.c, (hc) this.g.getValue(), new Function0() { // from class: ah1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i2;
                    wg1 wg1Var2 = wg1Var;
                    switch (i5) {
                        case 0:
                            return wg1Var2.f.getAdvUnlock();
                        default:
                            BookChapterEntity bookChapterEntity2 = wg1Var2.f;
                            int limited_status = bookChapterEntity2.getLimited_status();
                            long limitedEndTime = bookChapterEntity2.getLimitedEndTime();
                            String discount_rate_text = bookChapterEntity2.getDiscount_rate_text();
                            if (discount_rate_text == null) {
                                discount_rate_text = "";
                            }
                            return new bua(limited_status, limitedEndTime, discount_rate_text, bookChapterEntity2.getOriginal_unlock_coins());
                    }
                }
            }, true, unlock_coins, new yg1(this, wg1Var, i3), new yg1(this, wg1Var, i4), new Function0() { // from class: ah1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i3;
                    wg1 wg1Var2 = wg1Var;
                    switch (i5) {
                        case 0:
                            return wg1Var2.f.getAdvUnlock();
                        default:
                            BookChapterEntity bookChapterEntity2 = wg1Var2.f;
                            int limited_status = bookChapterEntity2.getLimited_status();
                            long limitedEndTime = bookChapterEntity2.getLimitedEndTime();
                            String discount_rate_text = bookChapterEntity2.getDiscount_rate_text();
                            if (discount_rate_text == null) {
                                discount_rate_text = "";
                            }
                            return new bua(limited_status, limitedEndTime, discount_rate_text, bookChapterEntity2.getOriginal_unlock_coins());
                    }
                }
            }, new ba1(17), bookChapterEntity.getVip_off_button(), Integer.valueOf(bookChapterEntity.getOriginal_unlock_coins()), null, 4096));
            observableListMultiTypeAdapter.register(ch1.class, (ItemViewDelegate) new dh1(this, bookChapterEntity, recyclerView, recyclerView.getContext()));
        }
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        try {
            l lVar = xxa.a;
            if (lVar.n0()) {
                ConstraintLayout constraintLayout = webVar.q;
                constraintLayout.getClass();
                constraintLayout.setVisibility(0);
                webVar.w.setText(String.valueOf(lVar.j()));
                String balanceTitle = cVar.D.getUnlockPanel().getBalanceTitle();
                if (balanceTitle != null && balanceTitle.length() != 0) {
                    webVar.x.setText(cVar.D.getUnlockPanel().getBalanceTitle());
                }
                TextView textView = webVar.z;
                String balanceSubTitle = cVar.D.getUnlockPanel().getBalanceSubTitle();
                String strO2 = ji1.o(R.string.comics_only_unlocked_with_coins);
                strO2.getClass();
                textView.setText(qy9.a(balanceSubTitle, strO2));
                ImageView imageView = webVar.r;
                imageView.getClass();
                imageView.setVisibility(8);
                TextView textView2 = webVar.v;
                textView2.getClass();
                textView2.setVisibility(8);
                ImageView imageView2 = webVar.t;
                imageView2.getClass();
                imageView2.setVisibility(8);
                ImageView imageView3 = webVar.s;
                imageView3.getClass();
                imageView3.setVisibility(8);
                TextView textView3 = webVar.A;
                textView3.getClass();
                textView3.setVisibility(8);
                TextView textView4 = webVar.y;
                textView4.getClass();
                textView4.setVisibility(8);
            } else {
                ConstraintLayout constraintLayout2 = webVar.q;
                constraintLayout2.getClass();
                constraintLayout2.setVisibility(4);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (!z) {
            h(true);
        } else if (cVar.Z(bookChapterEntity)) {
            h(false);
        } else {
            h(true);
        }
    }
}
