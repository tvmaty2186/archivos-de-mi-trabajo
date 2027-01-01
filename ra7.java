package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.crazymaple.common.base.AppConfig;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.bean.VipOffButtonInfo;
import com.crazymaple.reelshort.novel.htmltext.HtmlTextView;
import com.crazymaple.reelshort.novel.read.activity.c;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.cmsAd.CmsAdSdkConst$CmsAdPageName;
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
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ra7 extends sa7 {
    public static final /* synthetic */ int k = 0;
    public final ds5 c;
    public final xb5 d;
    public final c e;
    public final boolean f;
    public final Lazy g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f4025h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f4026i;
    public final Lazy j;

    /* JADX WARN: Illegal instructions before constructor call */
    public ra7(ds5 ds5Var, xb5 xb5Var, c cVar, boolean z) {
        ds5Var.getClass();
        cVar.getClass();
        View view = xb5Var.d;
        view.getClass();
        super(view);
        this.c = ds5Var;
        this.d = xb5Var;
        this.e = cVar;
        this.f = z;
        final int i2 = 0;
        this.g = a.b(new Function0(this) { // from class: na7
            public final /* synthetic */ ra7 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                final ra7 ra7Var = this.b;
                switch (i3) {
                    case 0:
                        return new hc(ra7Var.c);
                    case 1:
                        final int i4 = 2;
                        return new jc7() { // from class: la7
                            @Override // defpackage.jc7
                            public final void onChanged(Object obj) {
                                q adapter;
                                int i5 = i4;
                                ra7 ra7Var2 = ra7Var;
                                switch (i5) {
                                    case 0:
                                        ((Pair) obj).getClass();
                                        ra7Var2.e();
                                        break;
                                    case 1:
                                        ra7Var2.f(((Boolean) obj).booleanValue());
                                        break;
                                    default:
                                        if (Intrinsics.b((String) obj, "refresh_ad_num") && (adapter = ra7Var2.d.s.getAdapter()) != null) {
                                            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                    case 2:
                        final int i5 = 1;
                        return new jc7() { // from class: la7
                            @Override // defpackage.jc7
                            public final void onChanged(Object obj) {
                                q adapter;
                                int i6 = i5;
                                ra7 ra7Var2 = ra7Var;
                                switch (i6) {
                                    case 0:
                                        ((Pair) obj).getClass();
                                        ra7Var2.e();
                                        break;
                                    case 1:
                                        ra7Var2.f(((Boolean) obj).booleanValue());
                                        break;
                                    default:
                                        if (Intrinsics.b((String) obj, "refresh_ad_num") && (adapter = ra7Var2.d.s.getAdapter()) != null) {
                                            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                    default:
                        final int i6 = 0;
                        return new jc7() { // from class: la7
                            @Override // defpackage.jc7
                            public final void onChanged(Object obj) {
                                q adapter;
                                int i7 = i6;
                                ra7 ra7Var2 = ra7Var;
                                switch (i7) {
                                    case 0:
                                        ((Pair) obj).getClass();
                                        ra7Var2.e();
                                        break;
                                    case 1:
                                        ra7Var2.f(((Boolean) obj).booleanValue());
                                        break;
                                    default:
                                        if (Intrinsics.b((String) obj, "refresh_ad_num") && (adapter = ra7Var2.d.s.getAdapter()) != null) {
                                            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                }
            }
        });
        final int i3 = 1;
        this.f4025h = a.b(new Function0(this) { // from class: na7
            public final /* synthetic */ ra7 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                final ra7 ra7Var = this.b;
                switch (i4) {
                    case 0:
                        return new hc(ra7Var.c);
                    case 1:
                        final int i5 = 2;
                        return new jc7() { // from class: la7
                            @Override // defpackage.jc7
                            public final void onChanged(Object obj) {
                                q adapter;
                                int i7 = i5;
                                ra7 ra7Var2 = ra7Var;
                                switch (i7) {
                                    case 0:
                                        ((Pair) obj).getClass();
                                        ra7Var2.e();
                                        break;
                                    case 1:
                                        ra7Var2.f(((Boolean) obj).booleanValue());
                                        break;
                                    default:
                                        if (Intrinsics.b((String) obj, "refresh_ad_num") && (adapter = ra7Var2.d.s.getAdapter()) != null) {
                                            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                    case 2:
                        final int i6 = 1;
                        return new jc7() { // from class: la7
                            @Override // defpackage.jc7
                            public final void onChanged(Object obj) {
                                q adapter;
                                int i7 = i6;
                                ra7 ra7Var2 = ra7Var;
                                switch (i7) {
                                    case 0:
                                        ((Pair) obj).getClass();
                                        ra7Var2.e();
                                        break;
                                    case 1:
                                        ra7Var2.f(((Boolean) obj).booleanValue());
                                        break;
                                    default:
                                        if (Intrinsics.b((String) obj, "refresh_ad_num") && (adapter = ra7Var2.d.s.getAdapter()) != null) {
                                            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                    default:
                        final int i7 = 0;
                        return new jc7() { // from class: la7
                            @Override // defpackage.jc7
                            public final void onChanged(Object obj) {
                                q adapter;
                                int i8 = i7;
                                ra7 ra7Var2 = ra7Var;
                                switch (i8) {
                                    case 0:
                                        ((Pair) obj).getClass();
                                        ra7Var2.e();
                                        break;
                                    case 1:
                                        ra7Var2.f(((Boolean) obj).booleanValue());
                                        break;
                                    default:
                                        if (Intrinsics.b((String) obj, "refresh_ad_num") && (adapter = ra7Var2.d.s.getAdapter()) != null) {
                                            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                }
            }
        });
        final int i4 = 2;
        this.f4026i = a.b(new Function0(this) { // from class: na7
            public final /* synthetic */ ra7 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                final ra7 ra7Var = this.b;
                switch (i5) {
                    case 0:
                        return new hc(ra7Var.c);
                    case 1:
                        final int i6 = 2;
                        return new jc7() { // from class: la7
                            @Override // defpackage.jc7
                            public final void onChanged(Object obj) {
                                q adapter;
                                int i8 = i6;
                                ra7 ra7Var2 = ra7Var;
                                switch (i8) {
                                    case 0:
                                        ((Pair) obj).getClass();
                                        ra7Var2.e();
                                        break;
                                    case 1:
                                        ra7Var2.f(((Boolean) obj).booleanValue());
                                        break;
                                    default:
                                        if (Intrinsics.b((String) obj, "refresh_ad_num") && (adapter = ra7Var2.d.s.getAdapter()) != null) {
                                            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                    case 2:
                        final int i7 = 1;
                        return new jc7() { // from class: la7
                            @Override // defpackage.jc7
                            public final void onChanged(Object obj) {
                                q adapter;
                                int i8 = i7;
                                ra7 ra7Var2 = ra7Var;
                                switch (i8) {
                                    case 0:
                                        ((Pair) obj).getClass();
                                        ra7Var2.e();
                                        break;
                                    case 1:
                                        ra7Var2.f(((Boolean) obj).booleanValue());
                                        break;
                                    default:
                                        if (Intrinsics.b((String) obj, "refresh_ad_num") && (adapter = ra7Var2.d.s.getAdapter()) != null) {
                                            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                    default:
                        final int i8 = 0;
                        return new jc7() { // from class: la7
                            @Override // defpackage.jc7
                            public final void onChanged(Object obj) {
                                q adapter;
                                int i9 = i8;
                                ra7 ra7Var2 = ra7Var;
                                switch (i9) {
                                    case 0:
                                        ((Pair) obj).getClass();
                                        ra7Var2.e();
                                        break;
                                    case 1:
                                        ra7Var2.f(((Boolean) obj).booleanValue());
                                        break;
                                    default:
                                        if (Intrinsics.b((String) obj, "refresh_ad_num") && (adapter = ra7Var2.d.s.getAdapter()) != null) {
                                            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                }
            }
        });
        final int i5 = 3;
        this.j = a.b(new Function0(this) { // from class: na7
            public final /* synthetic */ ra7 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                final ra7 ra7Var = this.b;
                switch (i6) {
                    case 0:
                        return new hc(ra7Var.c);
                    case 1:
                        final int i7 = 2;
                        return new jc7() { // from class: la7
                            @Override // defpackage.jc7
                            public final void onChanged(Object obj) {
                                q adapter;
                                int i9 = i7;
                                ra7 ra7Var2 = ra7Var;
                                switch (i9) {
                                    case 0:
                                        ((Pair) obj).getClass();
                                        ra7Var2.e();
                                        break;
                                    case 1:
                                        ra7Var2.f(((Boolean) obj).booleanValue());
                                        break;
                                    default:
                                        if (Intrinsics.b((String) obj, "refresh_ad_num") && (adapter = ra7Var2.d.s.getAdapter()) != null) {
                                            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                    case 2:
                        final int i8 = 1;
                        return new jc7() { // from class: la7
                            @Override // defpackage.jc7
                            public final void onChanged(Object obj) {
                                q adapter;
                                int i9 = i8;
                                ra7 ra7Var2 = ra7Var;
                                switch (i9) {
                                    case 0:
                                        ((Pair) obj).getClass();
                                        ra7Var2.e();
                                        break;
                                    case 1:
                                        ra7Var2.f(((Boolean) obj).booleanValue());
                                        break;
                                    default:
                                        if (Intrinsics.b((String) obj, "refresh_ad_num") && (adapter = ra7Var2.d.s.getAdapter()) != null) {
                                            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                    default:
                        final int i9 = 0;
                        return new jc7() { // from class: la7
                            @Override // defpackage.jc7
                            public final void onChanged(Object obj) {
                                q adapter;
                                int i10 = i9;
                                ra7 ra7Var2 = ra7Var;
                                switch (i10) {
                                    case 0:
                                        ((Pair) obj).getClass();
                                        ra7Var2.e();
                                        break;
                                    case 1:
                                        ra7Var2.f(((Boolean) obj).booleanValue());
                                        break;
                                    default:
                                        if (Intrinsics.b((String) obj, "refresh_ad_num") && (adapter = ra7Var2.d.s.getAdapter()) != null) {
                                            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                }
            }
        });
    }

    @Override // defpackage.sa7
    public final void a(tf0 tf0Var) {
        if (tf0Var instanceof ka7) {
            ka7 ka7Var = (ka7) tf0Var;
            d("show", ka7Var.d);
            this.d.r.setImageDrawable(new xx1(cd1.k(new rx1(cd1.k(new qx1(Color.parseColor("#B2141414"), 0.0f), new qx1(Color.parseColor("#141414"), 0.6f)), CustomBackgroundLinearDrawable$Angle.TOP_BOTTOM)), 0.0f, null, 0.0f, 0.0f, null, 0.0f, 0.0f, EventTypeExtended.EVENT_TYPE_EXTENDED_REQUEST_DESTROYED_VALUE));
            h(ka7Var, true);
            g(ka7Var);
        }
    }

    @Override // defpackage.sa7
    public final void b() {
        c cVar = this.e;
        mr6 mr6VarQ = cVar.q();
        jc7 jc7Var = (jc7) this.f4025h.getValue();
        ds5 ds5Var = this.c;
        mr6VarQ.observe(ds5Var, jc7Var);
        cVar.v().observe(ds5Var, (jc7) this.f4026i.getValue());
        cVar.e0.observe(ds5Var, (jc7) this.j.getValue());
    }

    @Override // defpackage.sa7
    public final void c() {
        c cVar = this.e;
        cVar.q().removeObserver((jc7) this.f4025h.getValue());
        cVar.v().removeObserver((jc7) this.f4026i.getValue());
        cVar.e0.removeObserver((jc7) this.j.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(String str, BookChapterEntity bookChapterEntity) {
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
            Pair pair = (Pair) cVar.e0.getValue();
            int iIntValue = pair != null ? ((Number) pair.getSecond()).intValue() : 0;
            int iC = d12.C(bookChapterEntity);
            if (buttonBean != 0) {
                jumpType = buttonBean.getJumpType();
            }
            String str3 = t_book_id;
            int i2 = adv_limit_times;
            cVar2.f1(str, book_id, chapter_id, sequence, str3, numValueOf, numValueOf2, require_watch, adv_used_times, i2, str2, iIntValue, iC, Integer.valueOf(jumpType), Integer.valueOf(cVar.D.getPay_mode()), this.d.d.getResources().getConfiguration().orientation, 1, "novel_reader");
        }
    }

    public final void e() {
        CheckBox checkBox = this.d.q;
        Pair pair = (Pair) this.e.e0.getValue();
        boolean z = false;
        if (pair != null && ((Number) pair.getSecond()).intValue() == 1) {
            z = true;
        }
        checkBox.setChecked(z);
    }

    public final void f(boolean z) {
        xb5 xb5Var = this.d;
        RecyclerView recyclerView = xb5Var.s;
        recyclerView.getClass();
        recyclerView.setVisibility(!z ? 4 : 0);
        AppCompatTextView appCompatTextView = xb5Var.v;
        appCompatTextView.getClass();
        appCompatTextView.setVisibility(z ? 0 : 4);
        BookChapterEntity bookChapterEntityK = this.e.k();
        if (bookChapterEntityK != null && bookChapterEntityK.getAuto_unlock_switch() && z) {
            CheckBox checkBox = xb5Var.q;
            checkBox.getClass();
            goa.s(checkBox);
        } else {
            CheckBox checkBox2 = xb5Var.q;
            checkBox2.getClass();
            goa.j(checkBox2);
        }
    }

    public final void g(ka7 ka7Var) {
        int iC = nba.c();
        xb5 xb5Var = this.d;
        xb5Var.t.setTextSize(2, iC + 4);
        TextView textView = xb5Var.t;
        textView.setVisibility(0);
        AppConfig appConfig = AppConfig.INSTANCE;
        textView.setTypeface(cx8.b(R.font.noto_sans_0, appConfig.getApplication()));
        textView.setTextColor(nba.b());
        textView.setText(ka7Var.d.getChapter_name());
        HtmlTextView htmlTextView = xb5Var.u;
        htmlTextView.setTypeface(cx8.b(R.font.noto_sans_2, appConfig.getApplication()));
        htmlTextView.setTextSize(2, iC);
        htmlTextView.setTextColor(nba.b());
        SpannableStringBuilder spannableStringBuilder = ka7Var.c;
        if (spannableStringBuilder != null) {
            String string = spannableStringBuilder.toString();
            string.getClass();
            if (d.y(string, "\n", false)) {
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(1, spannableStringBuilder.length());
                charSequenceSubSequence.getClass();
                ka7Var.c = (SpannableStringBuilder) charSequenceSubSequence;
            }
        }
        htmlTextView.setSpan(ka7Var.c);
        htmlTextView.setText(ka7Var.c);
    }

    public final void h(final ka7 ka7Var, boolean z) {
        String string;
        BookChapterEntity bookChapterEntity = ka7Var.d;
        xb5 xb5Var = this.d;
        View view = xb5Var.d;
        web webVar = xb5Var.w;
        CheckBox checkBox = xb5Var.q;
        Context context = view.getContext();
        AppCompatTextView appCompatTextView = xb5Var.v;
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
        e();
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
        checkBox.setOnCheckedChangeListener(new g61(this, 6));
        RecyclerView recyclerView = xb5Var.s;
        recyclerView.getClass();
        ArrayList arrayList = new ArrayList();
        List<ButtonBean> buttons = cVar.D.getUnlockPanel().getButtons();
        int i3 = 2;
        final int i4 = 1;
        if (buttons != null) {
            for (ButtonBean buttonBean : buttons) {
                buttonBean.setIconRes(R.drawable.icon_coins_16);
                int type = buttonBean.getType();
                if (type == 1) {
                    AdvUnlockEntity advUnlock = bookChapterEntity.getAdvUnlock();
                    if (advUnlock != null && advUnlock.getAdv_chapters() > 0) {
                        arrayList.add(buttonBean);
                        if (advUnlock.getAdv_used_times() >= advUnlock.getAdv_limit_times()) {
                            AdFromChannel adFromChannel = com.newleaf.app.android.victor.ad.cmsAd.c.a;
                            com.newleaf.app.android.victor.ad.cmsAd.c.n(CmsAdSdkConst$CmsAdPageName.NOVEL_REWARD_UNLOCK_LIMIT);
                        } else {
                            AdFromChannel adFromChannel2 = com.newleaf.app.android.victor.ad.cmsAd.c.a;
                            com.newleaf.app.android.victor.ad.cmsAd.c.n(CmsAdSdkConst$CmsAdPageName.NOVEL_REWARD_UNLOCK);
                        }
                    }
                } else if (type == 2) {
                    arrayList.add(buttonBean);
                } else if (type == 3) {
                    arrayList.add(new pa7(buttonBean));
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
            hc hcVar = (hc) this.g.getValue();
            VipOffButtonInfo vip_off_button = bookChapterEntity.getVip_off_button();
            int original_unlock_coins = bookChapterEntity.getOriginal_unlock_coins();
            observableListMultiTypeAdapter.register(ButtonBean.class, (ItemViewDelegate) ll4.M(this.c, hcVar, new Function0() { // from class: oa7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i2;
                    ka7 ka7Var2 = ka7Var;
                    switch (i5) {
                        case 0:
                            return ka7Var2.d.getAdvUnlock();
                        default:
                            BookChapterEntity bookChapterEntity2 = ka7Var2.d;
                            int limited_status = bookChapterEntity2.getLimited_status();
                            long limitedEndTime = bookChapterEntity2.getLimitedEndTime();
                            String discount_rate_text = bookChapterEntity2.getDiscount_rate_text();
                            if (discount_rate_text == null) {
                                discount_rate_text = "";
                            }
                            return new bua(limited_status, limitedEndTime, discount_rate_text, bookChapterEntity2.getOriginal_unlock_coins());
                    }
                }
            }, true, unlock_coins, new ma7(this, ka7Var, i4), new ma7(this, ka7Var, i3), new Function0() { // from class: oa7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i4;
                    ka7 ka7Var2 = ka7Var;
                    switch (i5) {
                        case 0:
                            return ka7Var2.d.getAdvUnlock();
                        default:
                            BookChapterEntity bookChapterEntity2 = ka7Var2.d;
                            int limited_status = bookChapterEntity2.getLimited_status();
                            long limitedEndTime = bookChapterEntity2.getLimitedEndTime();
                            String discount_rate_text = bookChapterEntity2.getDiscount_rate_text();
                            if (discount_rate_text == null) {
                                discount_rate_text = "";
                            }
                            return new bua(limited_status, limitedEndTime, discount_rate_text, bookChapterEntity2.getOriginal_unlock_coins());
                    }
                }
            }, new r97(6), vip_off_button, Integer.valueOf(original_unlock_coins), bookChapterEntity.getVip_unlimited_read_text(), 32));
            observableListMultiTypeAdapter.register(pa7.class, (ItemViewDelegate) new qa7(this, bookChapterEntity, recyclerView, recyclerView.getContext()));
        }
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        try {
            l lVar = xxa.a;
            if (lVar.n0()) {
                ConstraintLayout constraintLayout = webVar.q;
                constraintLayout.getClass();
                constraintLayout.setVisibility(0);
                webVar.w.setText(String.valueOf(lVar.j()));
                webVar.v.setText(String.valueOf(lVar.g()));
                webVar.z.setText(ji1.p(R.string.d_coin, Integer.valueOf(lVar.k())));
                webVar.y.setText(ji1.p(R.string.d_bonus_v2, Integer.valueOf(lVar.h())));
                String balanceTitle = cVar.D.getUnlockPanel().getBalanceTitle();
                if (balanceTitle != null && balanceTitle.length() != 0) {
                    webVar.x.setText(cVar.D.getUnlockPanel().getBalanceTitle());
                }
            } else {
                ConstraintLayout constraintLayout2 = webVar.q;
                constraintLayout2.getClass();
                constraintLayout2.setVisibility(4);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (!z) {
            f(true);
        } else if (cVar.a0(bookChapterEntity)) {
            f(false);
        } else {
            f(true);
        }
    }
}
