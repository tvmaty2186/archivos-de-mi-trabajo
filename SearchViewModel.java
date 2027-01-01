package com.newleaf.app.android.victor.search;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserTestGroupInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.unity3d.ads.BuildConfig;
import defpackage.b46;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.f89;
import defpackage.h89;
import defpackage.hya;
import defpackage.i89;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.lf0;
import defpackage.lt8;
import defpackage.mr6;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qy9;
import defpackage.r32;
import defpackage.x89;
import defpackage.xxa;
import defpackage.ya1;
import defpackage.yt9;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class SearchViewModel extends com.newleaf.app.android.victor.base.mvvm.a {
    public static final CopyOnWriteArrayList A = new CopyOnWriteArrayList();
    public static String B = "";
    public static String C = "";
    public SearchTagItem m;
    public ArrayList q;
    public ArrayList r;
    public ArrayList s;
    public LinkedHashMap t;
    public ArrayList u;
    public yt9 v;
    public boolean x;
    public final int z;
    public final mr6 g = new mr6();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2322h = new mr6();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mr6 f2323i = new mr6("");
    public final mr6 j = new mr6();
    public final ObservableArrayList k = new ObservableArrayList();
    public final mr6 l = new mr6(PageType.DEFAULT);
    public String n = "";
    public String o = "";
    public String p = "";
    public int w = 1;
    public final long y = System.currentTimeMillis();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/newleaf/app/android/victor/search/SearchViewModel$PageType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "DEFAULT", "TAG", "BOOK_NAME", "DEFAULT_FILL", "HISTORY_SEARCH", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum PageType {
        DEFAULT(BuildConfig.FLAVOR),
        TAG("result"),
        BOOK_NAME("result"),
        DEFAULT_FILL("result"),
        HISTORY_SEARCH("result");

        private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

        @NotNull
        private final String value;

        PageType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/newleaf/app/android/victor/search/SearchViewModel$SearchAction;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "SEARCH_BAR_CLICK", "DEFAULT_PAGE_SHOW", "RESULT_PAGE_SHOW", "TAG_CLICK", "STORY_CLICK", "SEARCH_CLICK", "HISTORY_DELETE_CLICK", "HISTORY_BIN_CLICK", "SCROLL_SCREEN", "CANCEL_INPUT", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum SearchAction {
        SEARCH_BAR_CLICK("search_bar_click"),
        DEFAULT_PAGE_SHOW("default_page_show"),
        RESULT_PAGE_SHOW("result_page_show"),
        TAG_CLICK("tag_click"),
        STORY_CLICK("story_click"),
        SEARCH_CLICK("search_click"),
        HISTORY_DELETE_CLICK("history_delete_click"),
        HISTORY_BIN_CLICK("history_bin_click"),
        SCROLL_SCREEN("scroll_screen"),
        CANCEL_INPUT("cancel_input");

        private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

        @NotNull
        private final String value;

        SearchAction(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/newleaf/app/android/victor/search/SearchViewModel$WordSource;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "TAG_CLICK_FILL", "TYPING", "DEFAULT_FILL", "HISTORY_CLICK_FILL", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum WordSource {
        TAG_CLICK_FILL("tag_click_fill"),
        TYPING("typing"),
        DEFAULT_FILL("default_fill"),
        HISTORY_CLICK_FILL("history_click_fill");

        private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

        @NotNull
        private final String value;

        WordSource(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    public SearchViewModel() {
        UserTestGroupInfo userTestGroupInfo;
        String group;
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo2;
        l lVar = xxa.a;
        lVar.getClass();
        int iIntValue = 0;
        try {
            UserInfo userInfoB = lVar.B();
            if (userInfoB == null || (test_group = userInfoB.getTest_group()) == null) {
                userTestGroupInfo = null;
            } else {
                int size = test_group.size();
                int i2 = 0;
                do {
                    if (i2 >= size) {
                        userTestGroupInfo2 = null;
                        break;
                    } else {
                        userTestGroupInfo2 = test_group.get(i2);
                        i2++;
                    }
                } while (!"search_hold_time_395".equals(userTestGroupInfo2.getName()));
                userTestGroupInfo = userTestGroupInfo2;
            }
            Integer intOrNull = StringsKt.toIntOrNull((userTestGroupInfo == null || (group = userTestGroupInfo.getGroup()) == null) ? MBridgeConstans.ENDCARD_URL_TYPE_PL : group);
            if (intOrNull != null) {
                iIntValue = intOrNull.intValue();
            }
        } catch (Exception unused) {
        }
        Integer numValueOf = iIntValue > 0 ? Integer.valueOf(iIntValue) : null;
        this.z = numValueOf != null ? numValueOf.intValue() : 500;
    }

    public static final void j(SearchViewModel searchViewModel, PageType pageType, ArrayList arrayList, ArrayList arrayList2, List list) {
        ArrayList arrayList3;
        String book_id;
        searchViewModel.getClass();
        ArrayList arrayList4 = new ArrayList(dd1.o(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            f89 f89Var = (f89) obj;
            HallBookBean hallBookBean = f89Var.c;
            String hitFields = hallBookBean.getHitFields();
            String strH = (hitFields == null || hitFields.length() == 0) ? "" : jl5.h(SubSlotAdStatusManager.SPLIT_S, hallBookBean.getHitFields());
            arrayList4.add(f89Var.a + SubSlotAdStatusManager.SPLIT_S + hallBookBean.getBook_id() + strH);
        }
        if (list != null) {
            List<f89> list2 = list;
            ArrayList arrayList5 = new ArrayList(dd1.o(list2, 10));
            for (f89 f89Var2 : list2) {
                arrayList5.add(f89Var2.a + SubSlotAdStatusManager.SPLIT_S + f89Var2.c.getBook_id());
            }
            arrayList3 = arrayList5;
        } else {
            arrayList3 = null;
        }
        searchViewModel.s = arrayList4;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (i89 i89Var : arrayList2 == null ? EmptyList.INSTANCE : arrayList2) {
            String str = i89Var.b;
            if (str != null && str.length() != 0) {
                ArrayList arrayList6 = new ArrayList();
                Iterable iterable = i89Var.e;
                if (iterable == null) {
                    iterable = EmptyList.INSTANCE;
                }
                int i3 = 0;
                for (Object obj2 : iterable) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        cd1.n();
                        throw null;
                    }
                    BookDetailSeriesItem bookDetailSeriesItem = (BookDetailSeriesItem) obj2;
                    String book_id2 = bookDetailSeriesItem.getBook_id();
                    if (book_id2 == null || book_id2.length() == 0) {
                        HallBookBean book_info = bookDetailSeriesItem.getBook_info();
                        book_id = book_info != null ? book_info.getBook_id() : null;
                    } else {
                        book_id = bookDetailSeriesItem.getBook_id();
                    }
                    if (book_id != null && book_id.length() != 0) {
                        arrayList6.add(i4 + SubSlotAdStatusManager.SPLIT_S + book_id);
                    }
                    i3 = i4;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("rank", Integer.valueOf(i89Var.a));
                linkedHashMap2.put("book_ids", arrayList6);
                linkedHashMap.put(str, linkedHashMap2);
            }
        }
        searchViewModel.t = linkedHashMap;
        searchViewModel.u = arrayList3;
        r(searchViewModel, SearchAction.RESULT_PAGE_SHOW, null, pageType, (String) searchViewModel.f2323i.getValue(), l(pageType), null, null, arrayList4, searchViewModel.t, arrayList3, null, null, null, null, null, null, null, searchViewModel.y, 130146);
    }

    public static WordSource l(PageType pageType) {
        int i2 = pageType == null ? -1 : i.$EnumSwitchMapping$0[pageType.ordinal()];
        if (i2 == -1 || i2 == 1) {
            return null;
        }
        if (i2 == 2) {
            return WordSource.TAG_CLICK_FILL;
        }
        if (i2 == 3) {
            return WordSource.TYPING;
        }
        if (i2 == 4) {
            return WordSource.DEFAULT_FILL;
        }
        if (i2 == 5) {
            return WordSource.HISTORY_CLICK_FILL;
        }
        l2c.g();
        return null;
    }

    public static void r(SearchViewModel searchViewModel, SearchAction searchAction, String str, PageType pageType, String str2, WordSource wordSource, List list, List list2, List list3, LinkedHashMap linkedHashMap, List list4, String str3, Integer num, String str4, Integer num2, String str5, Integer num3, Boolean bool, long j, int i2) {
        String str6 = (i2 & 2) != 0 ? "search" : str;
        PageType pageType2 = (i2 & 4) != 0 ? null : pageType;
        String str7 = (i2 & 8) != 0 ? null : str2;
        WordSource wordSource2 = (i2 & 16) != 0 ? null : wordSource;
        List list5 = (i2 & 32) != 0 ? null : list;
        List list6 = (i2 & 64) != 0 ? null : list2;
        List list7 = (i2 & 128) != 0 ? null : list3;
        LinkedHashMap linkedHashMap2 = (i2 & 256) != 0 ? null : linkedHashMap;
        List list8 = (i2 & 512) != 0 ? null : list4;
        String str8 = (i2 & 1024) != 0 ? null : str3;
        Integer num4 = (i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? null : num;
        String str9 = (i2 & 4096) != 0 ? null : str4;
        Integer num5 = (i2 & 8192) != 0 ? null : num2;
        String str10 = (i2 & 16384) != 0 ? null : str5;
        Integer num6 = (i2 & 32768) != 0 ? null : num3;
        Boolean bool2 = (i2 & 65536) != 0 ? null : bool;
        searchViewModel.getClass();
        searchAction.getClass();
        str6.getClass();
        PageType pageType3 = pageType2;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        WordSource wordSource3 = wordSource2;
        Integer num7 = num4;
        linkedHashMap3.put("_action", searchAction.getValue());
        linkedHashMap3.put("_scene_name", str6.equals("for_you") ? "main_play_scene" : "main_scene");
        linkedHashMap3.put("_page_name", str6);
        if (pageType3 != null) {
            linkedHashMap3.put("page_type", pageType3.getValue());
        }
        if (str7 != null) {
            linkedHashMap3.put("search_word", str7);
        }
        if (wordSource3 != null) {
            linkedHashMap3.put("search_word_source", wordSource3.getValue());
        }
        if (list5 != null) {
            linkedHashMap3.put("rec_tags", list5);
        }
        if (list6 != null) {
            linkedHashMap3.put("rec_story_ids", list6);
        }
        if (list7 != null) {
            linkedHashMap3.put("search_story_ids", list7);
        }
        if ((searchAction == SearchAction.RESULT_PAGE_SHOW || searchAction == SearchAction.STORY_CLICK) && linkedHashMap2 != null) {
            linkedHashMap3.put("search_story_seasons", linkedHashMap2);
        }
        if (str8 != null) {
            linkedHashMap3.put("clicked_tag", str8);
        }
        if (num7 != null) {
            linkedHashMap3.put("clicked_tag_rank", Integer.valueOf(num7.intValue()));
        }
        if (str9 != null) {
            linkedHashMap3.put("clicked_story_id", str9);
        }
        if (num5 != null) {
            linkedHashMap3.put("clicked_story_rank", Integer.valueOf(num5.intValue()));
        }
        if (str10 != null) {
            linkedHashMap3.put("clicked_story_match_type", str10);
        }
        if (list8 != null) {
            linkedHashMap3.put("search_rec_story_ids", list8);
        }
        if (num6 != null) {
            linkedHashMap3.put("delete_amount", num6);
        }
        if (bool2 != null) {
            linkedHashMap3.put("history_module_show", Integer.valueOf(bool2.booleanValue() ? 1 : 0));
        }
        linkedHashMap3.put("search_session_id", Long.valueOf(j));
        lt8.a.I("m_custom_event", "search_stat", linkedHashMap3);
    }

    public final void k() {
        ya1 ya1VarL = hya.L(this);
        pa2 pa2Var = ow2.a;
        ki1.C(ya1VarL, b46.a, null, new SearchViewModel$getSearchHistory$1(this, null), 2);
    }

    public final void m(String str, boolean z, boolean z2) {
        PageType pageType;
        ObservableArrayList observableArrayList;
        str.getClass();
        if (this.p.length() == 0) {
            pageType = z2 ? PageType.HISTORY_SEARCH : PageType.BOOK_NAME;
        } else {
            pageType = PageType.DEFAULT_FILL;
        }
        PageType pageType2 = pageType;
        this.l.setValue(pageType2);
        this.n = StringsKt.x0(str).toString();
        int i2 = 0;
        if (!z && ((observableArrayList = this.k) == null || !observableArrayList.isEmpty())) {
            int size = observableArrayList.size();
            int i3 = 0;
            while (i3 < size) {
                T t = observableArrayList.get(i3);
                i3++;
                if ((t instanceof f89) || (t instanceof i89)) {
                    i2++;
                    if (i2 < 0) {
                        cd1.m();
                        throw null;
                    }
                }
            }
        }
        int i4 = i2;
        if (z) {
            this.w = 1;
            this.f2322h.setValue(UIStatus.STATE_ENABLE_LOADMORE);
            if (z2) {
                this.g.setValue(UIStatus.STATE_SHOW_LOADING);
            }
        }
        yt9 yt9Var = this.v;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.v = h("api/video/search/search", new lf0(z, this, 20), new SearchViewModel$reRequestSearch$2(this, i4, z, pageType2, null));
    }

    public final void n() {
        this.n = "";
        this.o = "";
        yt9 yt9Var = this.v;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.l.setValue(PageType.DEFAULT);
        CopyOnWriteArrayList copyOnWriteArrayList = A;
        boolean zIsEmpty = copyOnWriteArrayList.isEmpty();
        int i2 = 0;
        mr6 mr6Var = this.g;
        ObservableArrayList observableArrayList = this.k;
        if (zIsEmpty || !r32.s().equals(B) || !Intrinsics.b(xxa.a.A(), C)) {
            mr6Var.setValue(UIStatus.STATE_SHOW_LOADING);
            copyOnWriteArrayList.clear();
            observableArrayList.clear();
            h("api/video/search/getSearchDefault", new x89(this, i2), new SearchViewModel$requestDefaultData$2(this, null));
            return;
        }
        mr6Var.setValue(UIStatus.STATE_HIDE_LOADING);
        if (!observableArrayList.containsAll(copyOnWriteArrayList)) {
            h(null, null, new SearchViewModel$showDefaultReport$1(this, null));
            observableArrayList.clear();
            observableArrayList.addAll(new ArrayList(copyOnWriteArrayList));
            k();
            return;
        }
        boolean z = CollectionsKt.R(0, observableArrayList) instanceof h89;
        s();
        if (z) {
            return;
        }
        this.j.setValue(Unit.a);
    }

    public final void o(String str, boolean z, boolean z2) {
        str.getClass();
        if (z && Intrinsics.b(this.n, StringsKt.x0(str).toString())) {
            return;
        }
        m(str, z, z2);
    }

    public final void p(SearchTagItem searchTagItem) {
        searchTagItem.getClass();
        yt9 yt9Var = this.v;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.m = searchTagItem;
        this.g.setValue(UIStatus.STATE_SHOW_LOADING);
        String tagName = searchTagItem.getTagName();
        Lazy lazy = qy9.a;
        if (tagName == null) {
            tagName = "";
        }
        this.n = tagName;
        this.l.setValue(PageType.TAG);
        this.v = h("api/video/search/searchByTagTheme", new x89(this, 1), new SearchViewModel$requestTag$2(searchTagItem, this, null));
    }

    public final void q(SearchAction searchAction) {
        searchAction.getClass();
        String str = (String) this.f2323i.getValue();
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            String str2 = str;
            if (str2 == null) {
                return;
            }
            mr6 mr6Var = this.l;
            r(this, searchAction, null, (PageType) mr6Var.getValue(), str2, l((PageType) mr6Var.getValue()), null, null, this.s, this.t, this.u, null, null, null, null, null, null, null, this.y, 130146);
        }
    }

    public final void s() {
        if (CollectionsKt.R(0, this.k) instanceof h89) {
            k();
        }
    }
}
