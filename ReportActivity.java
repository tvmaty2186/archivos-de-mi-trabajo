package com.newleaf.app.android.victor.profile.report;

import android.content.Intent;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.profile.report.ReportActivity;
import com.newleaf.app.android.victor.util.e;
import com.newleaf.app.android.victor.view.LoadFailView;
import defpackage.ct8;
import defpackage.du8;
import defpackage.eu8;
import defpackage.fu8;
import defpackage.goa;
import defpackage.lb0;
import defpackage.lt8;
import defpackage.md5;
import defpackage.mr6;
import defpackage.ot8;
import defpackage.pq1;
import defpackage.qv7;
import defpackage.ts9;
import defpackage.v9;
import defpackage.va3;
import defpackage.vk;
import defpackage.ws8;
import defpackage.xs8;
import defpackage.xw5;
import defpackage.ys8;
import defpackage.yt8;
import defpackage.yz7;
import defpackage.zt8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/profile/report/ReportActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lv9;", "Lfu8;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReportActivity extends BaseVMActivity<v9, fu8> {
    public static final /* synthetic */ int L = 0;
    public final int[] E;
    public final Rect F;
    public int G;
    public xw5 H;
    public final yz7 I;
    public final vk J;
    public final Lazy K;

    public ReportActivity() {
        super(0);
        this.E = new int[2];
        this.F = new Rect();
        this.I = new yz7(this, 11);
        this.J = new vk(this, 6);
        this.K = kotlin.a.b(new ws8(this, 0));
    }

    public static final void K(ReportActivity reportActivity, md5 md5Var, zt8 zt8Var) {
        md5Var.r.setText(zt8Var.b);
        md5Var.q.setImageResource(zt8Var.c ? R.drawable.ic_report_reason_selected : R.drawable.ic_report_reason_unselected);
        goa.n(new qv7(18, reportActivity, zt8Var), md5Var.d);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_report;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        fu8 fu8Var = (fu8) D();
        Intent intent = getIntent();
        intent.getClass();
        fu8Var.o = intent.getIntExtra("extra_report_type", 0);
        String stringExtra = intent.getStringExtra("extra_report_play_list_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        fu8Var.p = stringExtra;
        String stringExtra2 = intent.getStringExtra("book_id");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        fu8Var.q = stringExtra2;
        String stringExtra3 = intent.getStringExtra("chapter_id");
        fu8Var.r = stringExtra3 != null ? stringExtra3 : "";
        M();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        goa.n(new ws8(this, 1), ((v9) C()).u.q);
        FrameLayout frameLayout = ((v9) C()).u.r;
        frameLayout.getClass();
        frameLayout.setVisibility(4);
        ((v9) C()).u.v.setText(R.string.v_report);
        LoadFailView loadFailView = ((v9) C()).r;
        loadFailView.setAsyncBackground(true);
        loadFailView.setOnClickRefresh(new ws8(this, 2));
        ((v9) C()).q.setText(((fu8) D()).s);
        AppCompatEditText appCompatEditText = ((v9) C()).q;
        appCompatEditText.getClass();
        appCompatEditText.addTextChangedListener(new ct8(this, 0));
        ((v9) C()).q.setOnFocusChangeListener(new xs8(this, 0));
        ((v9) C()).q.setOnClickListener(new ys8(this, 0));
        AppCompatTextView appCompatTextView = ((v9) C()).v;
        appCompatTextView.getClass();
        Object value = ((fu8) D()).j.getValue();
        Boolean bool = Boolean.TRUE;
        appCompatTextView.setVisibility(Intrinsics.b(value, bool) ? 0 : 8);
        ((v9) C()).w.setEnabled(Intrinsics.b(((fu8) D()).f2801i.getValue(), bool));
        goa.n(new Function0() { // from class: com.newleaf.app.android.victor.profile.report.a
            /* JADX WARN: Code duplicated, block: B:16:0x0043  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object obj;
                String content;
                String str;
                String str2;
                eu8 eu8Var;
                Object obj2;
                int i2 = ReportActivity.L;
                fu8 fu8Var = (fu8) this.a.D();
                mr6 mr6Var = fu8Var.k;
                ObservableArrayList observableArrayList = fu8Var.m;
                if (Intrinsics.b(fu8Var.f2801i.getValue(), Boolean.TRUE) && !fu8Var.n) {
                    int size = observableArrayList.size();
                    int i3 = 0;
                    do {
                        if (i3 >= size) {
                            obj = null;
                            break;
                        }
                        obj = observableArrayList.get(i3);
                        i3++;
                    } while (!((yt8) obj).b());
                    yt8 yt8Var = (yt8) obj;
                    if (yt8Var != null) {
                        boolean z = yt8Var instanceof ot8;
                        if (z) {
                            content = StringsKt.x0(fu8Var.t).toString();
                            if (content.length() <= 0) {
                                content = null;
                            }
                            if (content == null) {
                                eu8Var = null;
                            }
                        } else {
                            content = yt8Var.getContent();
                        }
                        String str3 = content;
                        String str4 = z ? str3 : null;
                        String string = StringsKt.x0(fu8Var.s).toString();
                        String str5 = string.length() > 0 ? string : null;
                        if (fu8Var.o == 1) {
                            String string2 = StringsKt.x0(fu8Var.p).toString();
                            if (string2.length() <= 0) {
                                string2 = null;
                            }
                            if (string2 == null) {
                                eu8Var = null;
                            } else {
                                str = string2;
                            }
                        } else {
                            str = null;
                        }
                        if (fu8Var.o == 1) {
                            str2 = null;
                        } else {
                            String string3 = StringsKt.x0(fu8Var.q).toString();
                            if (string3.length() <= 0) {
                                string3 = null;
                            }
                            if (string3 == null) {
                                eu8Var = null;
                            } else {
                                str2 = string3;
                            }
                        }
                        eu8Var = new eu8(str2, fu8Var.o == 1 ? null : StringsKt.x0(fu8Var.r).toString(), str4, yt8Var.c(), str5, str, fu8Var.o, str3);
                    } else {
                        eu8Var = null;
                    }
                    if (eu8Var == null) {
                        mr6Var.setValue(UIStatus.STATE_REQUEST_ERROR);
                    } else {
                        if (fu8Var.o == 1) {
                            int size2 = observableArrayList.size();
                            int i4 = 0;
                            do {
                                if (i4 >= size2) {
                                    obj2 = null;
                                    break;
                                }
                                obj2 = observableArrayList.get(i4);
                                i4++;
                            } while (!((yt8) obj2).b());
                            yt8 yt8Var2 = (yt8) obj2;
                            fu8.k(Integer.valueOf(yt8Var2 != null ? yt8Var2.c() : 0), "submit_click", fu8Var.p);
                        }
                        fu8Var.n = true;
                        fu8Var.m();
                        mr6Var.setValue(UIStatus.STATE_SHOW_LOADING);
                        fu8Var.h("api/video/book/report", new du8(fu8Var, 1), new ReportViewModel$submitReport$2(eu8Var, fu8Var, null));
                    }
                }
                return Unit.a;
            }
        }, ((v9) C()).w);
        RecyclerView recyclerView = ((v9) C()).s;
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter((ObservableListMultiTypeAdapter) this.K.getValue());
        lb0.Y(recyclerView, new ts9(pq1.getColor(this, R.color.rs_line_default_line_5), goa.g(0.5f), goa.g(16.0f), goa.g(16.0f)));
        this.G = ((v9) C()).t.getPaddingBottom();
        ((v9) C()).d.getViewTreeObserver().addOnGlobalLayoutListener(this.J);
        fu8 fu8Var = (fu8) D();
        if (fu8Var.o != 1) {
            return;
        }
        fu8.k(null, "show", fu8Var.p);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return fu8.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        final int i2 = 4;
        ((fu8) D()).g.observe(this, new va3(25, new Function1(this) { // from class: vs8
            public final /* synthetic */ ReportActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3;
                int i4 = i2;
                ReportActivity reportActivity = this.b;
                switch (i4) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        int i5 = ReportActivity.L;
                        AppCompatTextView appCompatTextView = ((v9) reportActivity.C()).v;
                        appCompatTextView.getClass();
                        bool.getClass();
                        appCompatTextView.setVisibility(bool.booleanValue() ? 0 : 8);
                        if (((v9) reportActivity.C()).q.hasFocus()) {
                            reportActivity.N();
                        }
                        break;
                    case 1:
                        UIStatus uIStatus = (UIStatus) obj;
                        int i6 = ReportActivity.L;
                        i3 = uIStatus != null ? zs8.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1;
                        if (i3 == 1) {
                            reportActivity.L(true);
                        } else if (i3 != 2) {
                            reportActivity.L(false);
                        } else {
                            reportActivity.L(false);
                            rea.g(R.string.network_exception_des);
                        }
                        break;
                    case 2:
                        int i7 = ReportActivity.L;
                        reportActivity.finish();
                        break;
                    case 3:
                        UIStatus uIStatus2 = (UIStatus) obj;
                        int i8 = ReportActivity.L;
                        i3 = uIStatus2 != null ? zs8.$EnumSwitchMapping$0[uIStatus2.ordinal()] : -1;
                        if (i3 == 1) {
                            ((v9) reportActivity.C()).r.k();
                        } else if (i3 == 2) {
                            ((v9) reportActivity.C()).r.i();
                        } else if (i3 != 3) {
                            ((v9) reportActivity.C()).r.f();
                        } else {
                            ((v9) reportActivity.C()).r.h();
                        }
                        break;
                    case 4:
                        au8 au8Var = (au8) obj;
                        int i9 = ReportActivity.L;
                        Integer numValueOf = Integer.valueOf(au8Var.a);
                        int i10 = au8Var.b;
                        List listI = cd1.i(numValueOf, Integer.valueOf(i10));
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : listI) {
                            int iIntValue = ((Number) obj2).intValue();
                            if (iIntValue >= 0 && iIntValue < ((fu8) reportActivity.D()).m.size()) {
                                arrayList.add(obj2);
                            }
                        }
                        Iterator it = CollectionsKt.q0(CollectionsKt.s0(arrayList)).iterator();
                        while (it.hasNext()) {
                            ((ObservableListMultiTypeAdapter) reportActivity.K.getValue()).notifyItemChanged(((Number) it.next()).intValue());
                        }
                        if (au8Var.c) {
                            ((v9) reportActivity.C()).s.postOnAnimation(new s20(reportActivity, i10, 20));
                        } else {
                            View viewFindFocus = ((v9) reportActivity.C()).d.findFocus();
                            if (viewFindFocus != null && viewFindFocus.getId() == R.id.et_other_description) {
                                viewFindFocus.clearFocus();
                                e.a(viewFindFocus);
                            }
                        }
                        break;
                    default:
                        Boolean bool2 = (Boolean) obj;
                        int i11 = ReportActivity.L;
                        AppCompatTextView appCompatTextView2 = ((v9) reportActivity.C()).w;
                        bool2.getClass();
                        appCompatTextView2.setEnabled(bool2.booleanValue());
                        break;
                }
                return Unit.a;
            }
        }));
        final int i3 = 5;
        ((fu8) D()).f2801i.observe(this, new va3(25, new Function1(this) { // from class: vs8
            public final /* synthetic */ ReportActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4;
                int i5 = i3;
                ReportActivity reportActivity = this.b;
                switch (i5) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        int i6 = ReportActivity.L;
                        AppCompatTextView appCompatTextView = ((v9) reportActivity.C()).v;
                        appCompatTextView.getClass();
                        bool.getClass();
                        appCompatTextView.setVisibility(bool.booleanValue() ? 0 : 8);
                        if (((v9) reportActivity.C()).q.hasFocus()) {
                            reportActivity.N();
                        }
                        break;
                    case 1:
                        UIStatus uIStatus = (UIStatus) obj;
                        int i7 = ReportActivity.L;
                        i4 = uIStatus != null ? zs8.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1;
                        if (i4 == 1) {
                            reportActivity.L(true);
                        } else if (i4 != 2) {
                            reportActivity.L(false);
                        } else {
                            reportActivity.L(false);
                            rea.g(R.string.network_exception_des);
                        }
                        break;
                    case 2:
                        int i8 = ReportActivity.L;
                        reportActivity.finish();
                        break;
                    case 3:
                        UIStatus uIStatus2 = (UIStatus) obj;
                        int i9 = ReportActivity.L;
                        i4 = uIStatus2 != null ? zs8.$EnumSwitchMapping$0[uIStatus2.ordinal()] : -1;
                        if (i4 == 1) {
                            ((v9) reportActivity.C()).r.k();
                        } else if (i4 == 2) {
                            ((v9) reportActivity.C()).r.i();
                        } else if (i4 != 3) {
                            ((v9) reportActivity.C()).r.f();
                        } else {
                            ((v9) reportActivity.C()).r.h();
                        }
                        break;
                    case 4:
                        au8 au8Var = (au8) obj;
                        int i10 = ReportActivity.L;
                        Integer numValueOf = Integer.valueOf(au8Var.a);
                        int i11 = au8Var.b;
                        List listI = cd1.i(numValueOf, Integer.valueOf(i11));
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : listI) {
                            int iIntValue = ((Number) obj2).intValue();
                            if (iIntValue >= 0 && iIntValue < ((fu8) reportActivity.D()).m.size()) {
                                arrayList.add(obj2);
                            }
                        }
                        Iterator it = CollectionsKt.q0(CollectionsKt.s0(arrayList)).iterator();
                        while (it.hasNext()) {
                            ((ObservableListMultiTypeAdapter) reportActivity.K.getValue()).notifyItemChanged(((Number) it.next()).intValue());
                        }
                        if (au8Var.c) {
                            ((v9) reportActivity.C()).s.postOnAnimation(new s20(reportActivity, i11, 20));
                        } else {
                            View viewFindFocus = ((v9) reportActivity.C()).d.findFocus();
                            if (viewFindFocus != null && viewFindFocus.getId() == R.id.et_other_description) {
                                viewFindFocus.clearFocus();
                                e.a(viewFindFocus);
                            }
                        }
                        break;
                    default:
                        Boolean bool2 = (Boolean) obj;
                        int i12 = ReportActivity.L;
                        AppCompatTextView appCompatTextView2 = ((v9) reportActivity.C()).w;
                        bool2.getClass();
                        appCompatTextView2.setEnabled(bool2.booleanValue());
                        break;
                }
                return Unit.a;
            }
        }));
        final int i4 = 0;
        ((fu8) D()).j.observe(this, new va3(25, new Function1(this) { // from class: vs8
            public final /* synthetic */ ReportActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5;
                int i6 = i4;
                ReportActivity reportActivity = this.b;
                switch (i6) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        int i7 = ReportActivity.L;
                        AppCompatTextView appCompatTextView = ((v9) reportActivity.C()).v;
                        appCompatTextView.getClass();
                        bool.getClass();
                        appCompatTextView.setVisibility(bool.booleanValue() ? 0 : 8);
                        if (((v9) reportActivity.C()).q.hasFocus()) {
                            reportActivity.N();
                        }
                        break;
                    case 1:
                        UIStatus uIStatus = (UIStatus) obj;
                        int i8 = ReportActivity.L;
                        i5 = uIStatus != null ? zs8.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1;
                        if (i5 == 1) {
                            reportActivity.L(true);
                        } else if (i5 != 2) {
                            reportActivity.L(false);
                        } else {
                            reportActivity.L(false);
                            rea.g(R.string.network_exception_des);
                        }
                        break;
                    case 2:
                        int i9 = ReportActivity.L;
                        reportActivity.finish();
                        break;
                    case 3:
                        UIStatus uIStatus2 = (UIStatus) obj;
                        int i10 = ReportActivity.L;
                        i5 = uIStatus2 != null ? zs8.$EnumSwitchMapping$0[uIStatus2.ordinal()] : -1;
                        if (i5 == 1) {
                            ((v9) reportActivity.C()).r.k();
                        } else if (i5 == 2) {
                            ((v9) reportActivity.C()).r.i();
                        } else if (i5 != 3) {
                            ((v9) reportActivity.C()).r.f();
                        } else {
                            ((v9) reportActivity.C()).r.h();
                        }
                        break;
                    case 4:
                        au8 au8Var = (au8) obj;
                        int i11 = ReportActivity.L;
                        Integer numValueOf = Integer.valueOf(au8Var.a);
                        int i12 = au8Var.b;
                        List listI = cd1.i(numValueOf, Integer.valueOf(i12));
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : listI) {
                            int iIntValue = ((Number) obj2).intValue();
                            if (iIntValue >= 0 && iIntValue < ((fu8) reportActivity.D()).m.size()) {
                                arrayList.add(obj2);
                            }
                        }
                        Iterator it = CollectionsKt.q0(CollectionsKt.s0(arrayList)).iterator();
                        while (it.hasNext()) {
                            ((ObservableListMultiTypeAdapter) reportActivity.K.getValue()).notifyItemChanged(((Number) it.next()).intValue());
                        }
                        if (au8Var.c) {
                            ((v9) reportActivity.C()).s.postOnAnimation(new s20(reportActivity, i12, 20));
                        } else {
                            View viewFindFocus = ((v9) reportActivity.C()).d.findFocus();
                            if (viewFindFocus != null && viewFindFocus.getId() == R.id.et_other_description) {
                                viewFindFocus.clearFocus();
                                e.a(viewFindFocus);
                            }
                        }
                        break;
                    default:
                        Boolean bool2 = (Boolean) obj;
                        int i13 = ReportActivity.L;
                        AppCompatTextView appCompatTextView2 = ((v9) reportActivity.C()).w;
                        bool2.getClass();
                        appCompatTextView2.setEnabled(bool2.booleanValue());
                        break;
                }
                return Unit.a;
            }
        }));
        final int i5 = 1;
        ((fu8) D()).k.observe(this, new va3(25, new Function1(this) { // from class: vs8
            public final /* synthetic */ ReportActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6;
                int i7 = i5;
                ReportActivity reportActivity = this.b;
                switch (i7) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        int i8 = ReportActivity.L;
                        AppCompatTextView appCompatTextView = ((v9) reportActivity.C()).v;
                        appCompatTextView.getClass();
                        bool.getClass();
                        appCompatTextView.setVisibility(bool.booleanValue() ? 0 : 8);
                        if (((v9) reportActivity.C()).q.hasFocus()) {
                            reportActivity.N();
                        }
                        break;
                    case 1:
                        UIStatus uIStatus = (UIStatus) obj;
                        int i9 = ReportActivity.L;
                        i6 = uIStatus != null ? zs8.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1;
                        if (i6 == 1) {
                            reportActivity.L(true);
                        } else if (i6 != 2) {
                            reportActivity.L(false);
                        } else {
                            reportActivity.L(false);
                            rea.g(R.string.network_exception_des);
                        }
                        break;
                    case 2:
                        int i10 = ReportActivity.L;
                        reportActivity.finish();
                        break;
                    case 3:
                        UIStatus uIStatus2 = (UIStatus) obj;
                        int i11 = ReportActivity.L;
                        i6 = uIStatus2 != null ? zs8.$EnumSwitchMapping$0[uIStatus2.ordinal()] : -1;
                        if (i6 == 1) {
                            ((v9) reportActivity.C()).r.k();
                        } else if (i6 == 2) {
                            ((v9) reportActivity.C()).r.i();
                        } else if (i6 != 3) {
                            ((v9) reportActivity.C()).r.f();
                        } else {
                            ((v9) reportActivity.C()).r.h();
                        }
                        break;
                    case 4:
                        au8 au8Var = (au8) obj;
                        int i12 = ReportActivity.L;
                        Integer numValueOf = Integer.valueOf(au8Var.a);
                        int i13 = au8Var.b;
                        List listI = cd1.i(numValueOf, Integer.valueOf(i13));
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : listI) {
                            int iIntValue = ((Number) obj2).intValue();
                            if (iIntValue >= 0 && iIntValue < ((fu8) reportActivity.D()).m.size()) {
                                arrayList.add(obj2);
                            }
                        }
                        Iterator it = CollectionsKt.q0(CollectionsKt.s0(arrayList)).iterator();
                        while (it.hasNext()) {
                            ((ObservableListMultiTypeAdapter) reportActivity.K.getValue()).notifyItemChanged(((Number) it.next()).intValue());
                        }
                        if (au8Var.c) {
                            ((v9) reportActivity.C()).s.postOnAnimation(new s20(reportActivity, i13, 20));
                        } else {
                            View viewFindFocus = ((v9) reportActivity.C()).d.findFocus();
                            if (viewFindFocus != null && viewFindFocus.getId() == R.id.et_other_description) {
                                viewFindFocus.clearFocus();
                                e.a(viewFindFocus);
                            }
                        }
                        break;
                    default:
                        Boolean bool2 = (Boolean) obj;
                        int i14 = ReportActivity.L;
                        AppCompatTextView appCompatTextView2 = ((v9) reportActivity.C()).w;
                        bool2.getClass();
                        appCompatTextView2.setEnabled(bool2.booleanValue());
                        break;
                }
                return Unit.a;
            }
        }));
        final int i6 = 2;
        ((fu8) D()).l.observe(this, new va3(25, new Function1(this) { // from class: vs8
            public final /* synthetic */ ReportActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7;
                int i8 = i6;
                ReportActivity reportActivity = this.b;
                switch (i8) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        int i9 = ReportActivity.L;
                        AppCompatTextView appCompatTextView = ((v9) reportActivity.C()).v;
                        appCompatTextView.getClass();
                        bool.getClass();
                        appCompatTextView.setVisibility(bool.booleanValue() ? 0 : 8);
                        if (((v9) reportActivity.C()).q.hasFocus()) {
                            reportActivity.N();
                        }
                        break;
                    case 1:
                        UIStatus uIStatus = (UIStatus) obj;
                        int i10 = ReportActivity.L;
                        i7 = uIStatus != null ? zs8.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1;
                        if (i7 == 1) {
                            reportActivity.L(true);
                        } else if (i7 != 2) {
                            reportActivity.L(false);
                        } else {
                            reportActivity.L(false);
                            rea.g(R.string.network_exception_des);
                        }
                        break;
                    case 2:
                        int i11 = ReportActivity.L;
                        reportActivity.finish();
                        break;
                    case 3:
                        UIStatus uIStatus2 = (UIStatus) obj;
                        int i12 = ReportActivity.L;
                        i7 = uIStatus2 != null ? zs8.$EnumSwitchMapping$0[uIStatus2.ordinal()] : -1;
                        if (i7 == 1) {
                            ((v9) reportActivity.C()).r.k();
                        } else if (i7 == 2) {
                            ((v9) reportActivity.C()).r.i();
                        } else if (i7 != 3) {
                            ((v9) reportActivity.C()).r.f();
                        } else {
                            ((v9) reportActivity.C()).r.h();
                        }
                        break;
                    case 4:
                        au8 au8Var = (au8) obj;
                        int i13 = ReportActivity.L;
                        Integer numValueOf = Integer.valueOf(au8Var.a);
                        int i14 = au8Var.b;
                        List listI = cd1.i(numValueOf, Integer.valueOf(i14));
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : listI) {
                            int iIntValue = ((Number) obj2).intValue();
                            if (iIntValue >= 0 && iIntValue < ((fu8) reportActivity.D()).m.size()) {
                                arrayList.add(obj2);
                            }
                        }
                        Iterator it = CollectionsKt.q0(CollectionsKt.s0(arrayList)).iterator();
                        while (it.hasNext()) {
                            ((ObservableListMultiTypeAdapter) reportActivity.K.getValue()).notifyItemChanged(((Number) it.next()).intValue());
                        }
                        if (au8Var.c) {
                            ((v9) reportActivity.C()).s.postOnAnimation(new s20(reportActivity, i14, 20));
                        } else {
                            View viewFindFocus = ((v9) reportActivity.C()).d.findFocus();
                            if (viewFindFocus != null && viewFindFocus.getId() == R.id.et_other_description) {
                                viewFindFocus.clearFocus();
                                e.a(viewFindFocus);
                            }
                        }
                        break;
                    default:
                        Boolean bool2 = (Boolean) obj;
                        int i15 = ReportActivity.L;
                        AppCompatTextView appCompatTextView2 = ((v9) reportActivity.C()).w;
                        bool2.getClass();
                        appCompatTextView2.setEnabled(bool2.booleanValue());
                        break;
                }
                return Unit.a;
            }
        }));
        final int i7 = 3;
        ((fu8) D()).f2800h.observe(this, new va3(25, new Function1(this) { // from class: vs8
            public final /* synthetic */ ReportActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i8;
                int i9 = i7;
                ReportActivity reportActivity = this.b;
                switch (i9) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        int i10 = ReportActivity.L;
                        AppCompatTextView appCompatTextView = ((v9) reportActivity.C()).v;
                        appCompatTextView.getClass();
                        bool.getClass();
                        appCompatTextView.setVisibility(bool.booleanValue() ? 0 : 8);
                        if (((v9) reportActivity.C()).q.hasFocus()) {
                            reportActivity.N();
                        }
                        break;
                    case 1:
                        UIStatus uIStatus = (UIStatus) obj;
                        int i11 = ReportActivity.L;
                        i8 = uIStatus != null ? zs8.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1;
                        if (i8 == 1) {
                            reportActivity.L(true);
                        } else if (i8 != 2) {
                            reportActivity.L(false);
                        } else {
                            reportActivity.L(false);
                            rea.g(R.string.network_exception_des);
                        }
                        break;
                    case 2:
                        int i12 = ReportActivity.L;
                        reportActivity.finish();
                        break;
                    case 3:
                        UIStatus uIStatus2 = (UIStatus) obj;
                        int i13 = ReportActivity.L;
                        i8 = uIStatus2 != null ? zs8.$EnumSwitchMapping$0[uIStatus2.ordinal()] : -1;
                        if (i8 == 1) {
                            ((v9) reportActivity.C()).r.k();
                        } else if (i8 == 2) {
                            ((v9) reportActivity.C()).r.i();
                        } else if (i8 != 3) {
                            ((v9) reportActivity.C()).r.f();
                        } else {
                            ((v9) reportActivity.C()).r.h();
                        }
                        break;
                    case 4:
                        au8 au8Var = (au8) obj;
                        int i14 = ReportActivity.L;
                        Integer numValueOf = Integer.valueOf(au8Var.a);
                        int i15 = au8Var.b;
                        List listI = cd1.i(numValueOf, Integer.valueOf(i15));
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : listI) {
                            int iIntValue = ((Number) obj2).intValue();
                            if (iIntValue >= 0 && iIntValue < ((fu8) reportActivity.D()).m.size()) {
                                arrayList.add(obj2);
                            }
                        }
                        Iterator it = CollectionsKt.q0(CollectionsKt.s0(arrayList)).iterator();
                        while (it.hasNext()) {
                            ((ObservableListMultiTypeAdapter) reportActivity.K.getValue()).notifyItemChanged(((Number) it.next()).intValue());
                        }
                        if (au8Var.c) {
                            ((v9) reportActivity.C()).s.postOnAnimation(new s20(reportActivity, i15, 20));
                        } else {
                            View viewFindFocus = ((v9) reportActivity.C()).d.findFocus();
                            if (viewFindFocus != null && viewFindFocus.getId() == R.id.et_other_description) {
                                viewFindFocus.clearFocus();
                                e.a(viewFindFocus);
                            }
                        }
                        break;
                    default:
                        Boolean bool2 = (Boolean) obj;
                        int i16 = ReportActivity.L;
                        AppCompatTextView appCompatTextView2 = ((v9) reportActivity.C()).w;
                        bool2.getClass();
                        appCompatTextView2.setEnabled(bool2.booleanValue());
                        break;
                }
                return Unit.a;
            }
        }));
    }

    public final void L(boolean z) {
        if (!z) {
            xw5 xw5Var = this.H;
            if (xw5Var != null) {
                xw5Var.dismiss();
                return;
            }
            return;
        }
        if (isFinishing() || isDestroyed()) {
            return;
        }
        xw5 xw5Var2 = this.H;
        if (xw5Var2 == null) {
            xw5Var2 = new xw5(this);
            this.H = xw5Var2;
        }
        if (xw5Var2.isShowing()) {
            return;
        }
        xw5Var2.show();
    }

    public final void M() {
        fu8 fu8Var = (fu8) D();
        int intExtra = getIntent().getIntExtra("extra_report_book_type", 0);
        boolean booleanExtra = getIntent().getBooleanExtra("extra_report_is_actor", false);
        fu8Var.f2800h.setValue(UIStatus.STATE_SHOW_LOADING);
        fu8Var.h("/api/video/book/reportTypes", new du8(fu8Var, 0), new ReportViewModel$getReportDataByType$2(intExtra, booleanExtra, fu8Var, null));
    }

    public final void N() {
        NestedScrollView nestedScrollView = ((v9) C()).t;
        yz7 yz7Var = this.I;
        nestedScrollView.removeCallbacks(yz7Var);
        ((v9) C()).t.post(yz7Var);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        ((v9) C()).t.removeCallbacks(this.I);
        ViewTreeObserver viewTreeObserver = ((v9) C()).d.getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            viewTreeObserver = null;
        }
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this.J);
        }
        ((v9) C()).s.setAdapter(null);
        ((ObservableListMultiTypeAdapter) this.K.getValue()).releaseChangedCallback();
        xw5 xw5Var = this.H;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        this.H = null;
        super.onDestroy();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((fu8) D()).g("main_scene", "general_report");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "general_report", this.D, null, false, null, null, 120);
        lt8.a.s1("general_report");
    }
}
