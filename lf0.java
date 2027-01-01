package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.discover.viewmodel.k;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.d;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.f;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.g;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.h;
import com.newleaf.app.android.victor.hall.ranking.b;
import com.newleaf.app.android.victor.hall.series.c;
import com.newleaf.app.android.victor.library.viewmodel.e;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.profile.message.common.a;
import com.newleaf.app.android.victor.search.SearchViewModel;
import io.ktor.http.CodecsKt;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class lf0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lf0(Object obj, boolean z, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ObservableArrayList observableArrayList;
        switch (this.a) {
            case 0:
                boolean z = this.b;
                a aVar = (a) this.c;
                ErrException errException = (ErrException) obj;
                errException.getClass();
                if (z) {
                    aVar.f2264i.setValue(UIStatus.STATE_REQUEST_ERROR);
                } else {
                    aVar.j.setValue(UIStatus.STATE_LOAD_MORE_ERROR);
                }
                rea.g(R.string.network_exception_des);
                rv.C(aVar.g, "getNetData  isRefresh:" + z + "  error:" + errException);
                break;
            case 1:
                com.newleaf.app.android.victor.profile.wallet.bill.viewmodel.a aVar2 = (com.newleaf.app.android.victor.profile.wallet.bill.viewmodel.a) this.c;
                boolean z2 = this.b;
                ((ErrException) obj).getClass();
                if (z2) {
                    aVar2.j.setValue(UIStatus.STATE_REQUEST_ERROR);
                } else {
                    aVar2.k.setValue(UIStatus.STATE_LOAD_MORE_ERROR);
                    rea.g(R.string.no_network_check_network);
                }
                break;
            case 2:
                StringBuilder sb = (StringBuilder) this.c;
                boolean z3 = this.b;
                Byte b = (Byte) obj;
                byte bByteValue = b.byteValue();
                if (CodecsKt.a.contains(b) || CodecsKt.e.contains(b)) {
                    sb.append((char) bByteValue);
                } else if (z3 && bByteValue == 32) {
                    sb.append('+');
                } else {
                    sb.append(CodecsKt.g(bByteValue));
                }
                break;
            case 3:
                boolean z4 = this.b;
                com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a aVar3 = (com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a) this.c;
                int i2 = com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a.M;
                ((ErrException) obj).getClass();
                if (z4) {
                    aVar3.f2035i.clear();
                    aVar3.D.setValue(5);
                } else {
                    aVar3.r.setValue(Boolean.TRUE);
                }
                aVar3.w = false;
                break;
            case 4:
                boolean z5 = this.b;
                b bVar = (b) this.c;
                ((ErrException) obj).getClass();
                if (z5) {
                    bVar.g.clear();
                    bVar.j.setValue(UIStatus.STATE_REQUEST_ERROR);
                } else {
                    bVar.j.setValue(UIStatus.STATE_HIDE_LOADING);
                    bVar.k.setValue(UIStatus.STATE_ENABLE_LOADMORE);
                }
                bVar.y = false;
                break;
            case 5:
                boolean z6 = this.b;
                com.newleaf.app.android.victor.hall.tag.a aVar4 = (com.newleaf.app.android.victor.hall.tag.a) this.c;
                ErrException errException2 = (ErrException) obj;
                errException2.getClass();
                if (z6) {
                    aVar4.f2078i.clear();
                    aVar4.g.setValue(Intrinsics.b(errException2.getCode(), "-6") ? UIStatus.STATE_EMPTY_DATA : UIStatus.STATE_REQUEST_ERROR);
                } else {
                    aVar4.g.setValue(UIStatus.STATE_HIDE_LOADING);
                    aVar4.f2077h.setValue(UIStatus.STATE_ENABLE_LOADMORE);
                }
                aVar4.w = false;
                break;
            case 6:
                boolean z7 = this.b;
                d dVar = (d) this.c;
                ErrException errException3 = (ErrException) obj;
                if (z7) {
                    ObservableArrayList observableArrayList2 = dVar.k;
                    mr6 mr6Var = dVar.g;
                    if (observableArrayList2.isEmpty()) {
                        String code = errException3.getCode();
                        int iHashCode = code.hashCode();
                        if (iHashCode != 1445) {
                            if (iHashCode != 1448) {
                                if (iHashCode == 1449 && code.equals("-6")) {
                                    mr6Var.setValue(UIStatus.STATE_REQUEST_ERROR);
                                }
                            } else if (code.equals("-5")) {
                                mr6Var.setValue(UIStatus.STATE_REQUEST_ERROR);
                            }
                        } else if (code.equals("-2")) {
                            mr6Var.setValue(UIStatus.STATE_NET_ERROR);
                        }
                    }
                    if (Intrinsics.b(errException3.getCode(), "-3")) {
                        mr6Var.setValue(UIStatus.STATE_EMPTY_DATA);
                    }
                }
                String message = errException3.getMessage();
                if (message != null && message.length() > 0) {
                    rea.j(message);
                }
                break;
            case 7:
                f fVar = (f) this.c;
                boolean z8 = this.b;
                ErrException errException4 = (ErrException) obj;
                errException4.getClass();
                fVar.k = false;
                fVar.b.setValue(z8 ? 5 : 6);
                fVar.c.setValue(errException4);
                break;
            case 8:
                boolean z9 = this.b;
                com.newleaf.app.android.victor.library.viewmodel.a aVar5 = (com.newleaf.app.android.victor.library.viewmodel.a) this.c;
                ErrException errException5 = (ErrException) obj;
                errException5.getClass();
                if (z9) {
                    aVar5.b.setValue(5);
                } else {
                    aVar5.b.setValue(6);
                }
                aVar5.c.setValue(errException5);
                break;
            case 9:
                com.newleaf.app.android.victor.profile.myprops.interactivelist.a aVar6 = (com.newleaf.app.android.victor.profile.myprops.interactivelist.a) this.c;
                boolean z10 = this.b;
                ((ErrException) obj).getClass();
                if (z10) {
                    boolean zIsEmpty = aVar6.g.isEmpty();
                    mr6 mr6Var2 = aVar6.f2270h;
                    if (zIsEmpty) {
                        mr6Var2.setValue(UIStatus.STATE_REQUEST_ERROR);
                    } else {
                        mr6Var2.setValue(UIStatus.STATE_HIDE_LOADING);
                        rea.g(R.string.no_network_check_network);
                    }
                } else {
                    aVar6.f2271i.setValue(UIStatus.STATE_LOAD_MORE_FINISH);
                    rea.g(R.string.no_network_check_network);
                }
                break;
            case 10:
                boolean z11 = this.b;
                com.newleaf.app.android.victor.library.viewmodel.b bVar2 = (com.newleaf.app.android.victor.library.viewmodel.b) this.c;
                ErrException errException6 = (ErrException) obj;
                errException6.getClass();
                mr6 mr6Var3 = bVar2.b;
                if (z11) {
                    mr6Var3.setValue(5);
                    bVar2.p = null;
                } else {
                    mr6Var3.setValue(6);
                }
                bVar2.c.setValue(errException6);
                break;
            case 11:
                boolean z12 = this.b;
                com.newleaf.app.android.victor.profile.actor.a aVar7 = (com.newleaf.app.android.victor.profile.actor.a) this.c;
                ((ErrException) obj).getClass();
                if (z12) {
                    aVar7.g.clear();
                    aVar7.f2261h.setValue(UIStatus.STATE_REQUEST_ERROR);
                } else {
                    aVar7.f2261h.setValue(UIStatus.STATE_HIDE_LOADING);
                    aVar7.f2262i.setValue(UIStatus.STATE_ENABLE_LOADMORE);
                }
                aVar7.l = false;
                break;
            case 12:
                boolean z13 = this.b;
                com.newleaf.app.android.victor.library.viewmodel.d dVar2 = (com.newleaf.app.android.victor.library.viewmodel.d) this.c;
                ErrException errException7 = (ErrException) obj;
                if (z13) {
                    ObservableArrayList observableArrayList3 = dVar2.n;
                    mr6 mr6Var4 = dVar2.g;
                    if (observableArrayList3.isEmpty()) {
                        String code2 = errException7.getCode();
                        int iHashCode2 = code2.hashCode();
                        if (iHashCode2 != 1445) {
                            if (iHashCode2 != 1448) {
                                if (iHashCode2 == 1449 && code2.equals("-6")) {
                                    mr6Var4.setValue(UIStatus.STATE_REQUEST_ERROR);
                                }
                            } else if (code2.equals("-5")) {
                                mr6Var4.setValue(UIStatus.STATE_REQUEST_ERROR);
                            }
                        } else if (code2.equals("-2")) {
                            mr6Var4.setValue(UIStatus.STATE_NET_ERROR);
                        }
                    }
                    if (Intrinsics.b(errException7.getCode(), "-3")) {
                        mr6Var4.setValue(UIStatus.STATE_EMPTY_DATA);
                    }
                }
                String message2 = errException7.getMessage();
                if (message2 != null && message2.length() > 0) {
                    rea.j(message2);
                }
                break;
            case 13:
                boolean z14 = this.b;
                com.newleaf.app.android.victor.profile.myprops.props.a aVar8 = (com.newleaf.app.android.victor.profile.myprops.props.a) this.c;
                ((ErrException) obj).getClass();
                if (z14) {
                    boolean zIsEmpty2 = aVar8.g.isEmpty();
                    mr6 mr6Var5 = aVar8.j;
                    if (zIsEmpty2) {
                        mr6Var5.setValue(UIStatus.STATE_REQUEST_ERROR);
                    } else {
                        mr6Var5.setValue(UIStatus.STATE_HIDE_LOADING);
                        rea.g(R.string.network_exception_des);
                    }
                } else {
                    aVar8.f2272h.setValue(UIStatus.STATE_LOAD_MORE_FINISH);
                    rea.g(R.string.network_exception_des);
                }
                break;
            case 14:
                boolean z15 = this.b;
                e eVar = (e) this.c;
                ErrException errException8 = (ErrException) obj;
                if (z15) {
                    ObservableArrayList observableArrayList4 = eVar.t;
                    mr6 mr6Var6 = eVar.g;
                    if (observableArrayList4.isEmpty()) {
                        String code3 = errException8.getCode();
                        int iHashCode3 = code3.hashCode();
                        if (iHashCode3 != 1445) {
                            if (iHashCode3 != 1448) {
                                if (iHashCode3 == 1449 && code3.equals("-6")) {
                                    mr6Var6.setValue(UIStatus.STATE_REQUEST_ERROR);
                                }
                            } else if (code3.equals("-5")) {
                                mr6Var6.setValue(UIStatus.STATE_REQUEST_ERROR);
                            }
                        } else if (code3.equals("-2")) {
                            mr6Var6.setValue(UIStatus.STATE_NET_ERROR);
                        }
                    }
                    if (Intrinsics.b(errException8.getCode(), "-3")) {
                        mr6Var6.setValue(UIStatus.STATE_EMPTY_DATA);
                    }
                }
                String message3 = errException8.getMessage();
                if (message3 != null && message3.length() > 0) {
                    rea.j(message3);
                }
                break;
            case 15:
                boolean z16 = this.b;
                k kVar = (k) this.c;
                ((ErrException) obj).getClass();
                if (z16 && ((observableArrayList = kVar.m) == null || observableArrayList.isEmpty())) {
                    kVar.j.setValue(UIStatus.STATE_REQUEST_ERROR);
                }
                kVar.v = false;
                break;
            case 16:
                com.newleaf.app.android.victor.profile.myprops.history.a aVar9 = (com.newleaf.app.android.victor.profile.myprops.history.a) this.c;
                boolean z17 = this.b;
                ((ErrException) obj).getClass();
                if (z17) {
                    boolean zIsEmpty3 = aVar9.g.isEmpty();
                    mr6 mr6Var7 = aVar9.f2268h;
                    if (zIsEmpty3) {
                        mr6Var7.setValue(UIStatus.STATE_REQUEST_ERROR);
                    } else {
                        mr6Var7.setValue(UIStatus.STATE_HIDE_LOADING);
                        rea.g(R.string.no_network_check_network);
                    }
                } else {
                    aVar9.f2269i.setValue(UIStatus.STATE_LOAD_MORE_FINISH);
                    rea.g(R.string.no_network_check_network);
                }
                break;
            case 17:
                com.newleaf.app.android.victor.profile.record.a aVar10 = (com.newleaf.app.android.victor.profile.record.a) this.c;
                boolean z18 = this.b;
                ((ErrException) obj).getClass();
                mr6 mr6Var8 = aVar10.f2280h;
                if (z18) {
                    mr6Var8.setValue(UIStatus.STATE_REQUEST_ERROR);
                } else {
                    mr6Var8.setValue(UIStatus.STATE_LOAD_MORE_FINISH);
                    rea.g(R.string.no_network_check_network);
                }
                break;
            case 18:
                boolean z19 = this.b;
                g gVar = (g) this.c;
                mr6 mr6Var9 = gVar.g;
                ((ErrException) obj).getClass();
                if (z19) {
                    gVar.f2055h.clear();
                    mr6Var9.setValue(UIStatus.STATE_REQUEST_ERROR);
                } else {
                    mr6Var9.setValue(UIStatus.STATE_HIDE_LOADING);
                }
                break;
            case 19:
                boolean z20 = this.b;
                h hVar = (h) this.c;
                ((ErrException) obj).getClass();
                ObservableArrayList observableArrayList5 = hVar.f2058i;
                if (z20) {
                    observableArrayList5.clear();
                    hVar.g.setValue(UIStatus.STATE_REQUEST_ERROR);
                } else {
                    if (!observableArrayList5.isEmpty()) {
                        hVar.g.setValue(UIStatus.STATE_HIDE_LOADING);
                    }
                    hVar.f2057h.setValue(UIStatus.STATE_ENABLE_LOADMORE);
                    rea.g(R.string.network_exception_des);
                }
                hVar.v = false;
                break;
            case 20:
                boolean z21 = this.b;
                mr6 mr6Var10 = ((SearchViewModel) this.c).g;
                ErrException errException9 = (ErrException) obj;
                CopyOnWriteArrayList copyOnWriteArrayList = SearchViewModel.A;
                errException9.getClass();
                if (z21 && (Intrinsics.b(errException9.getCode(), "-5") || Intrinsics.b(errException9.getCode(), "-2"))) {
                    mr6Var10.setValue(UIStatus.STATE_REQUEST_ERROR);
                } else {
                    mr6Var10.setValue(UIStatus.STATE_HIDE_LOADING);
                }
                break;
            case 21:
                boolean z22 = this.b;
                com.newleaf.app.android.victor.hall.seeall.a aVar11 = (com.newleaf.app.android.victor.hall.seeall.a) this.c;
                ((ErrException) obj).getClass();
                if (z22) {
                    aVar11.f2065i.clear();
                    aVar11.g.setValue(UIStatus.STATE_REQUEST_ERROR);
                } else {
                    aVar11.g.setValue(UIStatus.STATE_HIDE_LOADING);
                    aVar11.f2064h.setValue(UIStatus.STATE_ENABLE_LOADMORE);
                }
                aVar11.t = false;
                break;
            case 22:
                boolean z23 = this.b;
                c cVar = (c) this.c;
                ((ErrException) obj).getClass();
                if (z23) {
                    cVar.j.clear();
                    cVar.g.setValue(UIStatus.STATE_REQUEST_ERROR);
                } else {
                    cVar.g.setValue(UIStatus.STATE_HIDE_LOADING);
                    cVar.f2070h.setValue(UIStatus.STATE_ENABLE_LOADMORE);
                }
                cVar.v = false;
                break;
            case 23:
                boolean z24 = this.b;
                com.newleaf.app.android.victor.hall.series.second.c cVar2 = (com.newleaf.app.android.victor.hall.series.second.c) this.c;
                ((ErrException) obj).getClass();
                mr6 mr6Var11 = cVar2.f2072h;
                if (z24) {
                    mr6Var11.setValue(UIStatus.STATE_REQUEST_ERROR);
                } else {
                    mr6Var11.setValue(UIStatus.STATE_LOAD_MORE_ERROR);
                    cVar2.f2073i.setValue(UIStatus.STATE_ENABLE_LOADMORE);
                    cVar2.o = true;
                }
                cVar2.v = false;
                break;
            case 24:
                boolean z25 = this.b;
                com.newleaf.app.android.victor.hall.serieslist.b bVar3 = (com.newleaf.app.android.victor.hall.serieslist.b) this.c;
                ((ErrException) obj).getClass();
                if (z25) {
                    bVar3.g.clear();
                    bVar3.f2075h.setValue(UIStatus.STATE_REQUEST_ERROR);
                } else {
                    bVar3.f2075h.setValue(UIStatus.STATE_LOAD_MORE_ERROR);
                    bVar3.f2076i.setValue(UIStatus.STATE_ENABLE_LOADMORE);
                }
                bVar3.p = false;
                break;
            case 25:
                boolean z26 = this.b;
                com.newleaf.app.android.victor.vip.v2.a aVar12 = (com.newleaf.app.android.victor.vip.v2.a) this.c;
                ((ErrException) obj).getClass();
                if (z26) {
                    aVar12.b.setValue(11);
                }
                break;
            default:
                com.newleaf.app.android.victor.profile.points.a aVar13 = (com.newleaf.app.android.victor.profile.points.a) this.c;
                boolean z27 = this.b;
                ((ErrException) obj).getClass();
                mr6 mr6Var12 = aVar13.f2274h;
                if (z27) {
                    mr6Var12.setValue(UIStatus.STATE_REQUEST_ERROR);
                } else {
                    mr6Var12.setValue(UIStatus.STATE_LOAD_MORE_FINISH);
                    rea.g(R.string.no_network_check_network);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ lf0(boolean z, com.newleaf.app.android.victor.base.mvvm.a aVar, int i2) {
        this.a = i2;
        this.b = z;
        this.c = aVar;
    }
}
