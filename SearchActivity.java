package com.newleaf.app.android.victor.search;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.b;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.ScoringDialog;
import com.newleaf.app.android.victor.hall.series.SeriesBookActivity;
import com.newleaf.app.android.victor.search.SearchActivity;
import com.newleaf.app.android.victor.search.SearchActivity$observe$lambda$4$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.search.SearchViewModel;
import com.newleaf.app.android.victor.search.view.SearchHistoryFlowLayout;
import com.newleaf.app.android.victor.search.view.SearchHistoryItemView;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import defpackage.a89;
import defpackage.abc;
import defpackage.b89;
import defpackage.c89;
import defpackage.d89;
import defpackage.da8;
import defpackage.e05;
import defpackage.e89;
import defpackage.f89;
import defpackage.fr7;
import defpackage.g89;
import defpackage.goa;
import defpackage.h89;
import defpackage.i89;
import defpackage.j89;
import defpackage.ja;
import defpackage.jc7;
import defpackage.jg8;
import defpackage.ji1;
import defpackage.jl5;
import defpackage.jm0;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qy9;
import defpackage.r34;
import defpackage.sr5;
import defpackage.u82;
import defpackage.v79;
import defpackage.va3;
import defpackage.vd5;
import defpackage.w34;
import defpackage.w79;
import defpackage.w89;
import defpackage.yt9;
import defpackage.yz7;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0006\u0007B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/search/SearchActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lja;", "Lcom/newleaf/app/android/victor/search/SearchViewModel;", "<init>", "()V", "jr0", "z79", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SearchActivity extends BaseVMActivity<ja, SearchViewModel> {
    public static final /* synthetic */ int J = 0;
    public final Lazy E;
    public long F;
    public ScoringDialog G;
    public yt9 H;
    public boolean I;

    public SearchActivity() {
        super(0);
        this.E = kotlin.a.b(new v79(this, 5));
    }

    public static final void K(TextView textView, Object obj, String str, SearchActivity searchActivity, String str2, int i2, int i3) {
        String str3;
        int lineCount;
        try {
            if (textView.getTag(R.id.key_tag_search_highlight_token) == obj) {
                CharSequence text = textView.getText();
                if (Intrinsics.b(text != null ? text.toString() : null, str)) {
                    String str4 = "";
                    if (((SearchViewModel) searchActivity.D()).l.getValue() != SearchViewModel.PageType.DEFAULT && (str3 = ((SearchViewModel) searchActivity.D()).o) != null) {
                        str4 = str3;
                    }
                    if (str4.equals(str2)) {
                        int length = str.length();
                        Layout layout = textView.getLayout();
                        if (layout != null && (lineCount = layout.getLineCount()) > 0) {
                            int maxLines = textView.getMaxLines() > 0 ? textView.getMaxLines() : lineCount;
                            if (lineCount > maxLines) {
                                lineCount = maxLines;
                            }
                            int i4 = lineCount - 1;
                            length = jg8.d(layout.getEllipsisCount(i4) > 0 ? layout.getEllipsisStart(i4) + layout.getLineStart(i4) : layout.getLineEnd(i4), 0, length);
                        }
                        if (i2 >= length) {
                            return;
                        }
                        int length2 = str2.length() + i2;
                        if (length2 <= length) {
                            length = length2;
                        }
                        if (length <= i2) {
                            return;
                        }
                        SpannableString spannableString = new SpannableString(str);
                        spannableString.setSpan(new ForegroundColorSpan(i3), i2, length, 33);
                        textView.setText(spannableString);
                    }
                }
            }
        } catch (Exception unused) {
            CharSequence text2 = textView.getText();
            if (Intrinsics.b(text2 != null ? text2.toString() : null, str)) {
                textView.setText(str);
            }
        }
    }

    public static void O(vd5 vd5Var, boolean z) {
        ImageView imageView = vd5Var.s;
        SearchHistoryFlowLayout searchHistoryFlowLayout = vd5Var.t;
        imageView.getClass();
        imageView.setVisibility(!z ? 0 : 8);
        TextView textView = vd5Var.r;
        textView.getClass();
        textView.setVisibility(z ? 0 : 8);
        TextView textView2 = vd5Var.q;
        textView2.getClass();
        textView2.setVisibility(z ? 0 : 8);
        View view = vd5Var.u;
        view.getClass();
        view.setVisibility(z ? 0 : 8);
        searchHistoryFlowLayout.setExpandViewVisible(!z);
        e05 it = jg8.j(0, searchHistoryFlowLayout.getChildCount()).iterator();
        while (it.c) {
            View childAt = searchHistoryFlowLayout.getChildAt(it.nextInt());
            if (childAt instanceof SearchHistoryItemView) {
                ((SearchHistoryItemView) childAt).mBinding.a.setVisibility(z ? 0 : 8);
            }
        }
        searchHistoryFlowLayout.setIsExpand(z);
    }

    public static void Q(View view, int i2, int i3) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (layoutParams.width == i2 && layoutParams.height == i3) {
            return;
        }
        layoutParams.width = i2;
        layoutParams.height = i3;
        view.setLayoutParams(layoutParams);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_search;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        String stringExtra;
        Intent intent = getIntent();
        String stringExtra2 = intent != null ? intent.getStringExtra("page_from") : null;
        Lazy lazy = qy9.a;
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.D = stringExtra2;
        SearchViewModel searchViewModel = (SearchViewModel) D();
        Intent intent2 = getIntent();
        String stringExtra3 = intent2 != null ? intent2.getStringExtra("default_key") : null;
        searchViewModel.p = stringExtra3 != null ? stringExtra3 : "";
        Intent intent3 = getIntent();
        if (intent3 != null && (stringExtra = intent3.getStringExtra("specify_key")) != null && stringExtra.length() > 0) {
            ((ja) C()).t.k();
            ((SearchViewModel) D()).f2323i.setValue(stringExtra);
            ((ja) C()).q.post(new fr7(24, this, stringExtra));
        }
        SearchViewModel.r((SearchViewModel) D(), SearchViewModel.SearchAction.SEARCH_BAR_CLICK, this.D, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, ((SearchViewModel) D()).y, 131068);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        goa.n(new v79(this, 3), ((ja) C()).s);
        ((ja) C()).t.setOnClickRefresh(new v79(this, 4));
        if (((SearchViewModel) D()).p.length() > 0) {
            ((ja) C()).q.setHint(((SearchViewModel) D()).p);
        }
        EditText editText = ((ja) C()).q;
        editText.getClass();
        w34.l(editText);
        ((ja) C()).q.setTextAlignment(5);
        int i2 = 1;
        ((ja) C()).q.setFocusable(true);
        ((ja) C()).q.setFocusableInTouchMode(true);
        ((ja) C()).q.requestFocus();
        ((ja) C()).q.setOnKeyListener(new View.OnKeyListener() { // from class: com.newleaf.app.android.victor.search.b
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                SearchViewModel.PageType pageType;
                int i4 = SearchActivity.J;
                if (i3 == 66 && !ji1.t()) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    SearchActivity searchActivity = this.a;
                    searchActivity.F = jElapsedRealtime;
                    Editable text = ((ja) searchActivity.C()).q.getText();
                    String string = text != null ? text.toString() : null;
                    if ((string == null || string.length() == 0) && ((SearchViewModel) searchActivity.D()).p.length() > 0) {
                        ((SearchViewModel) searchActivity.D()).f2323i.setValue(((SearchViewModel) searchActivity.D()).p);
                        pageType = SearchViewModel.PageType.DEFAULT_FILL;
                    } else {
                        SearchViewModel searchViewModel = (SearchViewModel) searchActivity.D();
                        String string2 = ((ja) searchActivity.C()).q.getText().toString();
                        CopyOnWriteArrayList copyOnWriteArrayList = SearchViewModel.A;
                        searchViewModel.o(string2, true, false);
                        pageType = SearchViewModel.PageType.BOOK_NAME;
                    }
                    ((ja) searchActivity.C()).q.post(new yz7(searchActivity, 16));
                    sr5 sr5VarA = androidx.lifecycle.b.a(searchActivity);
                    pa2 pa2Var = ow2.a;
                    ki1.C(sr5VarA, u82.b, null, new SearchActivity$initSearchView$1$2(searchActivity, null), 2);
                    SearchViewModel searchViewModel2 = (SearchViewModel) searchActivity.D();
                    SearchViewModel.SearchAction searchAction = SearchViewModel.SearchAction.SEARCH_CLICK;
                    Object value = ((SearchViewModel) searchActivity.D()).l.getValue();
                    value.getClass();
                    SearchViewModel.PageType pageType2 = (SearchViewModel.PageType) value;
                    String str = (String) ((SearchViewModel) searchActivity.D()).f2323i.getValue();
                    SearchViewModel.r(searchViewModel2, searchAction, null, pageType2, str, SearchViewModel.l(pageType), null, null, null, null, null, null, null, null, null, null, null, null, ((SearchViewModel) searchActivity.D()).y, 131042);
                }
                return false;
            }
        });
        int i3 = 0;
        goa.n(new v79(this, i3), ((ja) C()).q);
        ((ja) C()).q.setOnFocusChangeListener(new jm0(this, 7));
        EditText editText2 = ((ja) C()).q;
        editText2.getClass();
        goa.a(editText2, new w79(this, i3));
        goa.n(new v79(this, i2), ((ja) C()).r);
        r34.g(getOnBackPressedDispatcher(), this, new w79(this, i2));
        ((ja) C()).v.B = false;
        ((ja) C()).v.K = true;
        ((ja) C()).v.D(new RefreshFooterView(this, null));
        ((ja) C()).v.C(new da8(this, 14));
        ((ja) C()).u.addOnScrollListener(new g(this));
        abc.I(this);
        RecyclerView recyclerView = ((ja) C()).u;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(((ja) C()).u.getContext(), 2);
        gridLayoutManager.g = (e89) this.E.getValue();
        recyclerView.setLayoutManager(gridLayoutManager);
        ((ja) C()).u.setAnimation(null);
        ((ja) C()).u.setItemAnimator(null);
        RecyclerView recyclerView2 = ((ja) C()).u;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((SearchViewModel) D()).k);
        observableListMultiTypeAdapter.register(j89.class, (ItemViewDelegate) new w89(this, R.layout.item_search_title, null));
        observableListMultiTypeAdapter.register(g89.class, (ItemViewDelegate) new w89(this, R.layout.item_search_empty, null));
        observableListMultiTypeAdapter.register(SearchTagItem.class, (ItemViewDelegate) new b89(this, R.layout.item_search_tag, new a(this, i3)));
        observableListMultiTypeAdapter.register(h89.class, (ItemViewDelegate) new c89(this));
        observableListMultiTypeAdapter.register(i89.class, (ItemViewDelegate) new d89(this));
        observableListMultiTypeAdapter.register(f89.class, (ItemViewDelegate) new h(this));
        recyclerView2.setAdapter(observableListMultiTypeAdapter);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return SearchViewModel.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((SearchViewModel) D()).f2323i.observe(this, new va3(27, new w79(this, 2)));
        ((SearchViewModel) D()).j.observe(this, new va3(27, new w79(this, 3)));
        ((SearchViewModel) D()).f2322h.observe(this, new va3(27, new w79(this, 4)));
        ((SearchViewModel) D()).l.observe(this, new va3(27, new w79(this, 5)));
        final int i2 = 0;
        LiveEventBus.get(EventBusConfigKt.EVENT_HALL_SHOW_APP_RATE_DIALOG, String.class).observe(this, new jc7(this) { // from class: y79
            public final /* synthetic */ SearchActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                Object obj2;
                int i3 = i2;
                SearchActivity searchActivity = this.b;
                switch (i3) {
                    case 0:
                        String str = (String) obj;
                        int i4 = SearchActivity.J;
                        if (searchActivity.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            ScoringDialog scoringDialog = new ScoringDialog();
                            scoringDialog.o = "main_scene";
                            scoringDialog.p = "search";
                            str.getClass();
                            scoringDialog.q = str;
                            searchActivity.G = scoringDialog;
                        } else {
                            try {
                                yt9 yt9Var = searchActivity.H;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                searchActivity.H = ki1.C(b.a(searchActivity), null, null, new SearchActivity$observe$lambda$4$$inlined$withOnResumed$1(searchActivity, null, searchActivity, str), 3);
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        break;
                    default:
                        Pair pair = (Pair) obj;
                        int i5 = SearchActivity.J;
                        if (searchActivity.getLifecycle().b() != Lifecycle$State.RESUMED && pair != null && (pair.getFirst() instanceof Boolean) && (pair.getSecond() instanceof String)) {
                            Object first = pair.getFirst();
                            first.getClass();
                            boolean zBooleanValue = ((Boolean) first).booleanValue();
                            Object second = pair.getSecond();
                            second.getClass();
                            String str2 = (String) second;
                            ObservableArrayList observableArrayList = ((SearchViewModel) searchActivity.D()).k;
                            int size = observableArrayList.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 >= size) {
                                    obj2 = null;
                                    break;
                                }
                                obj2 = observableArrayList.get(i6);
                                i6++;
                                if ((obj2 instanceof f89) && Intrinsics.b(((f89) obj2).c.getBook_id(), str2)) {
                                    break;
                                }
                            }
                            if (obj2 != null) {
                                ((f89) obj2).c.setCollect(zBooleanValue);
                                int iIndexOf = ((SearchViewModel) searchActivity.D()).k.indexOf(obj2);
                                if (iIndexOf != -1) {
                                    q adapter = ((ja) searchActivity.C()).u.getAdapter();
                                    ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
                                    if (observableListMultiTypeAdapter != null) {
                                        observableListMultiTypeAdapter.notifyItemChanged(iIndexOf);
                                    }
                                }
                            }
                            break;
                        }
                        break;
                }
            }
        });
        final int i3 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_DATA_SYNC, Pair.class).observe(this, new jc7(this) { // from class: y79
            public final /* synthetic */ SearchActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                Object obj2;
                int i4 = i3;
                SearchActivity searchActivity = this.b;
                switch (i4) {
                    case 0:
                        String str = (String) obj;
                        int i5 = SearchActivity.J;
                        if (searchActivity.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            ScoringDialog scoringDialog = new ScoringDialog();
                            scoringDialog.o = "main_scene";
                            scoringDialog.p = "search";
                            str.getClass();
                            scoringDialog.q = str;
                            searchActivity.G = scoringDialog;
                        } else {
                            try {
                                yt9 yt9Var = searchActivity.H;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                searchActivity.H = ki1.C(b.a(searchActivity), null, null, new SearchActivity$observe$lambda$4$$inlined$withOnResumed$1(searchActivity, null, searchActivity, str), 3);
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        break;
                    default:
                        Pair pair = (Pair) obj;
                        int i6 = SearchActivity.J;
                        if (searchActivity.getLifecycle().b() != Lifecycle$State.RESUMED && pair != null && (pair.getFirst() instanceof Boolean) && (pair.getSecond() instanceof String)) {
                            Object first = pair.getFirst();
                            first.getClass();
                            boolean zBooleanValue = ((Boolean) first).booleanValue();
                            Object second = pair.getSecond();
                            second.getClass();
                            String str2 = (String) second;
                            ObservableArrayList observableArrayList = ((SearchViewModel) searchActivity.D()).k;
                            int size = observableArrayList.size();
                            int i7 = 0;
                            while (true) {
                                if (i7 >= size) {
                                    obj2 = null;
                                    break;
                                }
                                obj2 = observableArrayList.get(i7);
                                i7++;
                                if ((obj2 instanceof f89) && Intrinsics.b(((f89) obj2).c.getBook_id(), str2)) {
                                    break;
                                }
                            }
                            if (obj2 != null) {
                                ((f89) obj2).c.setCollect(zBooleanValue);
                                int iIndexOf = ((SearchViewModel) searchActivity.D()).k.indexOf(obj2);
                                if (iIndexOf != -1) {
                                    q adapter = ((ja) searchActivity.C()).u.getAdapter();
                                    ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
                                    if (observableListMultiTypeAdapter != null) {
                                        observableListMultiTypeAdapter.notifyItemChanged(iIndexOf);
                                    }
                                }
                            }
                            break;
                        }
                        break;
                }
            }
        });
    }

    public final int L(Object obj) {
        ObservableArrayList observableArrayList = ((SearchViewModel) D()).k;
        int size = observableArrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i2 = -1;
                break;
            }
            Object obj2 = observableArrayList.get(i3);
            i3++;
            if (obj2 == obj) {
                break;
            }
            i2++;
        }
        Integer numValueOf = Integer.valueOf(i2);
        Object obj3 = null;
        if (i2 < 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : ((SearchViewModel) D()).k.indexOf(obj);
        if (iIntValue > 0) {
            for (int i4 = iIntValue - 1; -1 < i4; i4--) {
                Object objR = CollectionsKt.R(i4, ((SearchViewModel) D()).k);
                if (M(objR)) {
                    obj3 = objR;
                    break;
                }
            }
        }
        if (obj3 == null) {
            return goa.e(12.0f);
        }
        return ((obj instanceof i89) || (obj3 instanceof i89)) ? goa.e(24.0f) : goa.e(16.0f);
    }

    public final boolean M(Object obj) {
        if (((SearchViewModel) D()).l.getValue() == SearchViewModel.PageType.DEFAULT) {
            return false;
        }
        if (obj instanceof i89) {
            return true;
        }
        return (obj instanceof f89) && !((f89) obj).e;
    }

    public final void N(i89 i89Var) {
        i89Var.getClass();
        int i2 = i89Var.a;
        if (i2 < 0) {
            i2 = 0;
        }
        String str = i89Var.b;
        if (str == null) {
            str = "";
        }
        Intent intent = new Intent(this, (Class<?>) SeriesBookActivity.class);
        intent.putExtra("shelf_id", 12004);
        intent.putExtra("shelf_id_position", i2);
        intent.putExtra("channel_id", -1);
        intent.putExtra("book_id", "-1");
        intent.putExtra("series_id", str);
        intent.putExtra("_pre_page_name", "search");
        startActivity(intent);
    }

    public final void P(TextView textView, String str) {
        String str2;
        String str3 = str == null ? "" : str;
        String str4 = (((SearchViewModel) D()).l.getValue() == SearchViewModel.PageType.DEFAULT || (str2 = ((SearchViewModel) D()).o) == null) ? "" : str2;
        textView.setText(str3);
        if (str3.length() == 0 || str4.length() == 0) {
            textView.setTag(R.id.key_tag_search_highlight_token, null);
            return;
        }
        int iT = StringsKt.T(str3, str4, 0, true, 2);
        if (iT < 0) {
            textView.setTag(R.id.key_tag_search_highlight_token, null);
            return;
        }
        int iG = ji1.g(R.color.texticon_brand_normal);
        Object obj = new Object();
        textView.setTag(R.id.key_tag_search_highlight_token, obj);
        if (!textView.isLaidOut() || textView.isLayoutRequested()) {
            textView.addOnLayoutChangeListener(new a89(textView, obj, str3, this, str4, iT, iG));
        } else {
            K(textView, obj, str3, this, str4, iT, iG);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        try {
            q adapter = ((ja) C()).u.getAdapter();
            if (adapter != null && adapter.getItemCount() > 0) {
                adapter.notifyDataSetChanged();
            }
        } catch (Exception e) {
            jl5.t("refreshSearchListAfterScreenConfigChanged error: ", e.getMessage(), "SearchActivity");
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((SearchViewModel) D()).g("main_scene", "search");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "search", this.D, null, false, null, null, 120);
        lt8.a.s1("search");
        ScoringDialog scoringDialog = this.G;
        if (scoringDialog != null) {
            w supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            scoringDialog.x(supportFragmentManager);
        }
        this.G = null;
    }
}
