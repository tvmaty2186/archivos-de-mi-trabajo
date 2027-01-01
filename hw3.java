package defpackage;

import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.f;
import com.newleaf.app.android.victor.profile.preference.a;
import com.newleaf.app.android.victor.util.g;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class hw3 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ForYouNewFragment b;

    public /* synthetic */ hw3(ForYouNewFragment forYouNewFragment, int i2) {
        this.a = i2;
        this.b = forYouNewFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String strA;
        HallBookBean hallBookBeanF;
        int i2 = this.a;
        int i3 = 4;
        final int video_type = 0;
        final int i4 = 1;
        ForYouNewFragment forYouNewFragment = this.b;
        switch (i2) {
            case 0:
                ((v69) obj).getClass();
                q adapter = ((c04) forYouNewFragment.k()).u.getAdapter();
                if (adapter != null) {
                    adapter.notifyDataSetChanged();
                }
                break;
            case 1:
                Integer num = (Integer) obj;
                if (num != null && num.intValue() == 1) {
                    ((c04) forYouNewFragment.k()).r.k();
                } else if (num != null && num.intValue() == 4) {
                    ((c04) forYouNewFragment.k()).r.h();
                    ((c04) forYouNewFragment.k()).t.b();
                } else if (num != null && num.intValue() == 5) {
                    if (((c04) forYouNewFragment.k()).u.getChildCount() > 0) {
                        rea.g(R.string.network_exception_des);
                    } else {
                        ((c04) forYouNewFragment.k()).r.i();
                    }
                    ((c04) forYouNewFragment.k()).t.b();
                } else if (num != null && num.intValue() == 6) {
                    rea.g(R.string.network_exception_des);
                    ((c04) forYouNewFragment.k()).v.r(true);
                } else if (num != null && num.intValue() == 7) {
                    ((c04) forYouNewFragment.k()).v.r(true);
                } else if (num != null && num.intValue() == 2) {
                    forYouNewFragment.q = (HallBookBean) CollectionsKt.firstOrNull(((f) forYouNewFragment.l()).f2054i);
                    ((c04) forYouNewFragment.k()).u.scrollToPosition(0);
                    ((c04) forYouNewFragment.k()).r.f();
                    ((c04) forYouNewFragment.k()).t.b();
                    forYouNewFragment.y();
                    dx0.a();
                } else if (num != null && num.intValue() == 3) {
                    ((c04) forYouNewFragment.k()).v.r(true);
                    if (forYouNewFragment.l) {
                        ((c04) forYouNewFragment.k()).u.post(new lw3(forYouNewFragment, 0));
                    }
                    forYouNewFragment.l = false;
                    forYouNewFragment.y();
                } else {
                    ((c04) forYouNewFragment.k()).r.f();
                }
                break;
            case 2:
                List list = (List) obj;
                list.getClass();
                final f fVar = (f) forYouNewFragment.l();
                if (!fVar.z && (strA = a.a(list)) != null) {
                    a.e("save_click", "for_you", null, strA, 4);
                    fVar.z = true;
                    Boolean bool = Boolean.TRUE;
                    a.f(strA, bool, bool, hya.L(fVar), new jx1(fVar, 21), new Function1() { // from class: vw3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            int i5 = video_type;
                            f fVar2 = fVar;
                            switch (i5) {
                                case 0:
                                    ((Throwable) obj2).getClass();
                                    fVar2.z = false;
                                    fVar2.x.setValue(UIStatus.STATE_REQUEST_ERROR);
                                    break;
                                default:
                                    ((BaseResp) obj2).getClass();
                                    fVar2.z = false;
                                    fVar2.x.setValue(UIStatus.STATE_HIDE_DIALOG_LOADING);
                                    fVar2.y.setValue(null);
                                    break;
                            }
                            return Unit.a;
                        }
                    }, new Function1() { // from class: vw3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            int i5 = i4;
                            f fVar2 = fVar;
                            switch (i5) {
                                case 0:
                                    ((Throwable) obj2).getClass();
                                    fVar2.z = false;
                                    fVar2.x.setValue(UIStatus.STATE_REQUEST_ERROR);
                                    break;
                                default:
                                    ((BaseResp) obj2).getClass();
                                    fVar2.z = false;
                                    fVar2.x.setValue(UIStatus.STATE_HIDE_DIALOG_LOADING);
                                    fVar2.y.setValue(null);
                                    break;
                            }
                            return Unit.a;
                        }
                    });
                }
                break;
            case 3:
                int iIntValue = ((Integer) obj).intValue();
                forYouNewFragment.A();
                com.newleaf.app.android.victor.hall.foryou.manage.a aVar = forYouNewFragment.k;
                if (aVar != null && (hallBookBeanF = aVar.f(iIntValue)) != null) {
                    video_type = hallBookBeanF.getVideo_type();
                }
                com.newleaf.app.android.victor.hall.foryou.manage.a aVar2 = forYouNewFragment.k;
                if (video_type != 5) {
                    aVar2.getClass();
                    aVar2.f2935i = new hw3(forYouNewFragment, i3);
                } else if (aVar2 != null) {
                    aVar2.f2935i = null;
                }
                break;
            case 4:
                if (((Long) obj).longValue() >= 10000) {
                    com.newleaf.app.android.victor.hall.foryou.manage.a aVar3 = forYouNewFragment.k;
                    if (aVar3 != null) {
                        aVar3.f2935i = null;
                    }
                    g gVar = g.a;
                    if (g.y0()) {
                        forYouNewFragment.z(true);
                    }
                }
                break;
            case 5:
                ((Boolean) obj).getClass();
                com.newleaf.app.android.victor.hall.foryou.manage.a aVar4 = forYouNewFragment.k;
                if (aVar4 != null) {
                    aVar4.w();
                }
                break;
            default:
                Lazy lazy = forYouNewFragment.o;
                UIStatus uIStatus = (UIStatus) obj;
                int i5 = uIStatus == null ? -1 : nw3.$EnumSwitchMapping$0[uIStatus.ordinal()];
                if (i5 == 1) {
                    ((xw5) lazy.getValue()).show();
                } else if (i5 != 2) {
                    ((xw5) lazy.getValue()).dismiss();
                } else {
                    ((xw5) lazy.getValue()).dismiss();
                    rea.g(R.string.network_exception_des);
                }
                break;
        }
        return Unit.a;
    }
}
