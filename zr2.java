package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.newleaf.app.android.victor.dialog.c;
import com.newleaf.app.android.victor.dialog.e;
import com.newleaf.app.android.victor.hall.bean.BookSortInfo;
import com.newleaf.app.android.victor.hall.bean.DiscoverCategoryInfo;
import com.newleaf.app.android.victor.hall.bean.FilterTagInfo;
import com.newleaf.app.android.victor.hall.bean.HallChannelDetail;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
import com.newleaf.app.android.victor.hall.bean.RequestScene;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragmentV2;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSecondChannelFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.f;
import com.newleaf.app.android.victor.view.HallSecondChannelTabViewV2;
import com.newleaf.app.android.victor.view.HorizontalScrollTabView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class zr2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverSecondChannelFragment b;

    public /* synthetic */ zr2(DiscoverSecondChannelFragment discoverSecondChannelFragment, int i2) {
        this.a = i2;
        this.b = discoverSecondChannelFragment;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String json;
        ArrayList arrayListE;
        FilterTagInfo filterTagInfo;
        FilterTagInfo filterTagInfo2;
        View viewInflate;
        int iIntValue;
        df4 df4VarF;
        View viewInflate2;
        int i2 = this.a;
        DiscoverSecondChannelFragment discoverSecondChannelFragment = this.b;
        switch (i2) {
            case 0:
                ((v69) obj).getClass();
                int iD = discoverSecondChannelFragment.D();
                c cVar = discoverSecondChannelFragment.l;
                if (cVar != null) {
                    View view = cVar.a().w;
                    view.getClass();
                    u8b.a(view, -1, Integer.valueOf(iD));
                    cVar.setWidth(-1);
                    cVar.setHeight(-1);
                    cVar.a().s.e(goa.e(100.0f) + iD);
                    if (cVar.isShowing()) {
                        cVar.update(cVar.getWidth(), cVar.getHeight());
                    }
                }
                e eVar = discoverSecondChannelFragment.m;
                if (eVar != null) {
                    View view2 = eVar.b().s;
                    view2.getClass();
                    u8b.a(view2, -1, Integer.valueOf(iD));
                    eVar.setWidth(-1);
                    eVar.setHeight(-1);
                    if (eVar.isShowing()) {
                        eVar.update(eVar.getWidth(), eVar.getHeight());
                    }
                }
                break;
            case 1:
                BookSortInfo bookSortInfo = (BookSortInfo) obj;
                bookSortInfo.getClass();
                com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e eVarE = discoverSecondChannelFragment.E();
                if (eVarE != null) {
                    HallChannelDetail hallChannelDetail = ((f) discoverSecondChannelFragment.l()).j;
                    eVarE.q.put(hallChannelDetail != null ? hallChannelDetail.getTab_id() : 0, Integer.valueOf(bookSortInfo.getType()));
                }
                ((f) discoverSecondChannelFragment.l()).p = bookSortInfo.getType();
                Fragment fragmentC = discoverSecondChannelFragment.C();
                if (fragmentC instanceof DiscoverCategoryFragment) {
                    ((DiscoverCategoryFragment) fragmentC).M(((f) discoverSecondChannelFragment.l()).o, bookSortInfo.getType(), RequestScene.REQUEST_SORT);
                } else if (fragmentC instanceof DiscoverCategoryFragmentV2) {
                    ((DiscoverCategoryFragmentV2) fragmentC).H(((f) discoverSecondChannelFragment.l()).o, bookSortInfo.getType(), RequestScene.REQUEST_SORT);
                }
                ((f) discoverSecondChannelFragment.l()).r(bookSortInfo.getType(), "click");
                break;
            case 2:
                String str = (String) obj;
                df4 df4VarF2 = discoverSecondChannelFragment.F();
                if (df4VarF2 != null) {
                    df4VarF2.b(str);
                }
                break;
            case 3:
                List list = (List) obj;
                list.getClass();
                String strB = discoverSecondChannelFragment.B();
                ((f) discoverSecondChannelFragment.l()).o.clear();
                ((f) discoverSecondChannelFragment.l()).o.addAll(list);
                HallChannelDetail hallChannelDetail2 = ((f) discoverSecondChannelFragment.l()).j;
                if ((hallChannelDetail2 != null ? hallChannelDetail2.getTabCategory() : 0) == 0) {
                    List list2 = (List) ((f) discoverSecondChannelFragment.l()).l.getValue();
                    ((zz3) discoverSecondChannelFragment.k()).s.d((list2 != null ? list2.size() : 1) - 1, false);
                    discoverSecondChannelFragment.y(true);
                }
                Fragment fragmentC2 = discoverSecondChannelFragment.C();
                if (fragmentC2 instanceof DiscoverCategoryFragment) {
                    ((DiscoverCategoryFragment) fragmentC2).M(list, ((f) discoverSecondChannelFragment.l()).p, RequestScene.REQUEST_FILTER);
                } else if (fragmentC2 instanceof DiscoverCategoryFragmentV2) {
                    ((DiscoverCategoryFragmentV2) fragmentC2).H(list, ((f) discoverSecondChannelFragment.l()).p, RequestScene.REQUEST_FILTER);
                }
                f fVar = (f) discoverSecondChannelFragment.l();
                String str2 = "";
                try {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        ArrayList<FilterTagInfo> list3 = ((DiscoverCategoryInfo) obj2).getList();
                        if (list3 != null) {
                            int size = list3.size();
                            int i3 = 0;
                            do {
                                if (i3 >= size) {
                                    filterTagInfo2 = null;
                                    break;
                                }
                                filterTagInfo2 = list3.get(i3);
                                i3++;
                            } while (!filterTagInfo2.isSelect());
                            filterTagInfo = filterTagInfo2;
                        } else {
                            filterTagInfo = null;
                        }
                        if (filterTagInfo != null) {
                            arrayList.add(obj2);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        json = "";
                    } else {
                        HashMap map = new HashMap();
                        int size2 = arrayList.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj3 = arrayList.get(i4);
                            i4++;
                            DiscoverCategoryInfo discoverCategoryInfo = (DiscoverCategoryInfo) obj3;
                            Iterable list4 = discoverCategoryInfo.getList();
                            if (list4 == null) {
                                list4 = EmptyList.INSTANCE;
                            }
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj4 : list4) {
                                if (((FilterTagInfo) obj4).isSelect()) {
                                    arrayList2.add(obj4);
                                }
                            }
                            String strValueOf = String.valueOf(discoverCategoryInfo.getCategoryType());
                            if (!arrayList2.isEmpty()) {
                                int size3 = arrayList2.size();
                                int i5 = 0;
                                while (true) {
                                    if (i5 < size3) {
                                        Object obj5 = arrayList2.get(i5);
                                        i5++;
                                        if (((FilterTagInfo) obj5).isAll()) {
                                            arrayListE = cd1.e("all");
                                        }
                                    }
                                    map.put(strValueOf, arrayListE);
                                }
                            }
                            ArrayList arrayList3 = new ArrayList(dd1.o(arrayList2, 10));
                            int size4 = arrayList2.size();
                            int i6 = 0;
                            while (i6 < size4) {
                                Object obj6 = arrayList2.get(i6);
                                i6++;
                                String id = ((FilterTagInfo) obj6).getId();
                                if (id == null) {
                                    id = "";
                                }
                                arrayList3.add(id);
                            }
                            arrayListE = new ArrayList(arrayList3);
                            map.put(strValueOf, arrayListE);
                        }
                        json = qc4.a.toJson(map);
                    }
                    json.getClass();
                    str2 = json;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                f.q(fVar, "apply_click", strB, str2, 8);
                break;
            case 4:
                List list5 = (List) obj;
                if (discoverSecondChannelFragment.isAdded()) {
                    list5.getClass();
                    int i7 = 2;
                    if (list5.size() > 1) {
                        discoverSecondChannelFragment.v();
                        try {
                            FrameLayout frameLayout = ((zz3) discoverSecondChannelFragment.k()).q;
                            frameLayout.getClass();
                            if (!goa.k(frameLayout)) {
                                FrameLayout frameLayout2 = ((zz3) discoverSecondChannelFragment.k()).q;
                                frameLayout2.getClass();
                                frameLayout2.setVisibility(0);
                            }
                            if (discoverSecondChannelFragment.f2025i != null) {
                                ((zz3) discoverSecondChannelFragment.k()).q.removeAllViews();
                                discoverSecondChannelFragment.f2025i = null;
                            }
                            View view3 = discoverSecondChannelFragment.f2024h;
                            boolean z = view3 == null;
                            if (view3 == null) {
                                ViewStub viewStub = (ViewStub) ((zz3) discoverSecondChannelFragment.k()).u.a;
                                if (viewStub == null || (viewInflate2 = viewStub.inflate()) == null) {
                                    viewInflate2 = null;
                                } else {
                                    g8b g8bVar = (g8b) z02.a(viewInflate2);
                                    if (g8bVar != null) {
                                        HallSecondChannelTabViewV2 hallSecondChannelTabViewV2 = g8bVar.v;
                                        HorizontalScrollTabView horizontalScrollTabView = g8bVar.u;
                                        boolean zV = xxa.a.V();
                                        if (zV) {
                                            ConstraintLayout constraintLayout = g8bVar.q;
                                            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                                            layoutParams.height = goa.e(28.0f);
                                            constraintLayout.setLayoutParams(layoutParams);
                                        }
                                        horizontalScrollTabView.setVisibility(zV ? 8 : 0);
                                        hallSecondChannelTabViewV2.setVisibility(zV ? 0 : 8);
                                        (zV ? hallSecondChannelTabViewV2 : horizontalScrollTabView).setSelectAction(new zr2(discoverSecondChannelFragment, 5));
                                        goa.n(new as2(discoverSecondChannelFragment, g8bVar, i7), g8bVar.x);
                                    } else {
                                        g8bVar = null;
                                    }
                                    discoverSecondChannelFragment.j = g8bVar;
                                }
                                discoverSecondChannelFragment.f2024h = viewInflate2;
                            }
                            discoverSecondChannelFragment.K();
                            if (discoverSecondChannelFragment.I(list5, z) && (df4VarF = discoverSecondChannelFragment.F()) != null) {
                                df4VarF.setData(list5);
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    } else {
                        HallSecondChannelDetail hallSecondChannelDetail = (HallSecondChannelDetail) CollectionsKt.firstOrNull(list5);
                        if (hallSecondChannelDetail != null) {
                            int i8 = 3;
                            if (hallSecondChannelDetail.getTabCategory() == 3) {
                                discoverSecondChannelFragment.v();
                                if (xxa.a.R()) {
                                    FrameLayout frameLayout3 = ((zz3) discoverSecondChannelFragment.k()).q;
                                    frameLayout3.getClass();
                                    frameLayout3.setVisibility(8);
                                } else {
                                    try {
                                        FrameLayout frameLayout4 = ((zz3) discoverSecondChannelFragment.k()).q;
                                        frameLayout4.getClass();
                                        if (!goa.k(frameLayout4)) {
                                            FrameLayout frameLayout5 = ((zz3) discoverSecondChannelFragment.k()).q;
                                            frameLayout5.getClass();
                                            frameLayout5.setVisibility(0);
                                        }
                                        if (discoverSecondChannelFragment.f2024h != null) {
                                            ((zz3) discoverSecondChannelFragment.k()).q.removeAllViews();
                                            discoverSecondChannelFragment.f2024h = null;
                                            discoverSecondChannelFragment.o = null;
                                        }
                                        ViewStub viewStub2 = (ViewStub) ((zz3) discoverSecondChannelFragment.k()).t.a;
                                        if (viewStub2 == null || (viewInflate = viewStub2.inflate()) == null) {
                                            viewInflate = null;
                                        } else {
                                            f8b f8bVar = (f8b) z02.a(viewInflate);
                                            if (f8bVar != null) {
                                                goa.n(new bs2(discoverSecondChannelFragment, f8bVar, i7), f8bVar.u);
                                                goa.n(new bs2(discoverSecondChannelFragment, f8bVar, i8), f8bVar.v);
                                            } else {
                                                f8bVar = null;
                                            }
                                            discoverSecondChannelFragment.k = f8bVar;
                                        }
                                        discoverSecondChannelFragment.f2025i = viewInflate;
                                    } catch (Exception e3) {
                                        e3.printStackTrace();
                                    }
                                }
                            } else {
                                FrameLayout frameLayout6 = ((zz3) discoverSecondChannelFragment.k()).q;
                                frameLayout6.getClass();
                                frameLayout6.setVisibility(8);
                            }
                        }
                    }
                    ((zz3) discoverSecondChannelFragment.k()).s.setAdapter(new gs2(discoverSecondChannelFragment, discoverSecondChannelFragment, list5));
                    ((zz3) discoverSecondChannelFragment.k()).s.setOffscreenPageLimit(2);
                    if (list5.size() > 1) {
                        ((zz3) discoverSecondChannelFragment.k()).s.d(1, false);
                    }
                    int i9 = ((f) discoverSecondChannelFragment.l()).k;
                    Pair pair = ofa.f3804i;
                    if (pair != null && i9 == ((Number) pair.getFirst()).intValue()) {
                        iIntValue = ((Number) pair.getSecond()).intValue();
                        ofa.f3804i = null;
                        ofa.f3803h = null;
                    } else {
                        iIntValue = 0;
                    }
                    ((zz3) discoverSecondChannelFragment.k()).s.d(iIntValue, false);
                    df4 df4VarF3 = discoverSecondChannelFragment.F();
                    if (df4VarF3 != null) {
                        df4VarF3.setCurrentItem(iIntValue);
                    }
                    discoverSecondChannelFragment.K();
                }
                break;
            default:
                ((zz3) discoverSecondChannelFragment.k()).s.d(((Integer) obj).intValue(), false);
                discoverSecondChannelFragment.K();
                discoverSecondChannelFragment.y(false);
                break;
        }
        return Unit.a;
    }
}
