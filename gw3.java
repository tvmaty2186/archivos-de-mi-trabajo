package defpackage;

import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelInfo;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment;
import com.newleaf.app.android.victor.hall.foryou.manage.a;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.f;
import com.newleaf.app.android.victor.player.bean.AbBookReplace;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class gw3 implements jc7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ForYouNewFragment b;

    public /* synthetic */ gw3(ForYouNewFragment forYouNewFragment, int i2) {
        this.a = i2;
        this.b = forYouNewFragment;
    }

    @Override // defpackage.jc7
    public final void onChanged(Object obj) {
        ForYouChannelInfo forYouChannelInfo;
        int size;
        int size2;
        int size3;
        int i2 = this.a;
        ForYouNewFragment forYouNewFragment = this.b;
        switch (i2) {
            case 0:
                if (!((f) forYouNewFragment.l()).f2054i.isEmpty() || (forYouChannelInfo = forYouNewFragment.m) == null) {
                    return;
                }
                f.l((f) forYouNewFragment.l(), forYouChannelInfo, null, 19);
                return;
            case 1:
                ForYouChannelInfo forYouChannelInfo2 = forYouNewFragment.m;
                if (forYouChannelInfo2 != null) {
                    f.l((f) forYouNewFragment.l(), forYouChannelInfo2, null, 23);
                    return;
                }
                return;
            case 2:
                Integer num = (Integer) obj;
                a aVar = forYouNewFragment.k;
                if (aVar != null) {
                    if (num != null && num.intValue() == 1) {
                        aVar.g = true;
                    } else {
                        aVar.g = false;
                    }
                }
                if ((num != null && num.intValue() == 3) || !forYouNewFragment.isResumed()) {
                    return;
                }
                if (num != null && num.intValue() == 1) {
                    a aVar2 = forYouNewFragment.k;
                    if (aVar2 != null) {
                        je0 je0VarG = aVar2.g();
                        if (je0VarG == null || je0VarG.d() != 5) {
                            aVar2.f = false;
                            return;
                        } else {
                            aVar2.k("ForYouNewFragment.dialogObserver");
                            aVar2.f = true;
                            return;
                        }
                    }
                    return;
                }
                if (num != null && num.intValue() == 2) {
                    a aVar3 = forYouNewFragment.k;
                    if (aVar3 != null) {
                        aVar3.w();
                        return;
                    }
                    return;
                }
                a aVar4 = forYouNewFragment.k;
                if (aVar4 == null || !aVar4.f) {
                    return;
                }
                aVar4.w();
                return;
            case 3:
                Integer num2 = (Integer) obj;
                a aVar5 = forYouNewFragment.k;
                if (aVar5 != null) {
                    num2.getClass();
                    int iIntValue = num2.intValue();
                    ei1 ei1Var = aVar5.d.q;
                    synchronized (ei1Var.a) {
                        size = ei1Var.a.size();
                    }
                    if (size == 0 || aVar5.p == null) {
                        return;
                    }
                    rv.C("PlayForYou", "recycle Player in " + iIntValue + " device");
                    aVar5.C = num2;
                    aVar5.e(iIntValue);
                    return;
                }
                return;
            case 4:
                String str = (String) obj;
                ForYouChannelInfo forYouChannelInfo3 = forYouNewFragment.m;
                if (forYouChannelInfo3 != null) {
                    f.l((f) forYouNewFragment.l(), forYouChannelInfo3, str, 7);
                    return;
                }
                return;
            case 5:
                String str2 = (String) obj;
                if (str2 != null) {
                    a aVar6 = forYouNewFragment.k;
                    if (aVar6 != null) {
                        ei1 ei1Var2 = aVar6.d.q;
                        synchronized (ei1Var2.a) {
                            size2 = ei1Var2.a.size();
                        }
                        if (size2 != 0) {
                            aVar6.C = 0;
                            rv.C("PlayForYou", "need update URL rePlay again");
                        }
                    }
                    if (((f) forYouNewFragment.l()).f2054i.isEmpty()) {
                        ((f) forYouNewFragment.l()).m = str2;
                    }
                    ((f) forYouNewFragment.l()).n(str2);
                    return;
                }
                return;
            case 6:
                AbBookReplace abBookReplace = (AbBookReplace) obj;
                if (abBookReplace != null) {
                    a aVar7 = forYouNewFragment.k;
                    if (aVar7 != null) {
                        ei1 ei1Var3 = aVar7.d.q;
                        synchronized (ei1Var3.a) {
                            size3 = ei1Var3.a.size();
                        }
                        if (size3 != 0) {
                            aVar7.C = 0;
                            rv.C("PlayForYou", "need update URL rePlay again");
                        }
                    }
                    if (((f) forYouNewFragment.l()).f2054i.isEmpty()) {
                        ((f) forYouNewFragment.l()).m = abBookReplace.getFrom_book_id();
                    }
                    ((f) forYouNewFragment.l()).n(abBookReplace.getFrom_book_id());
                    return;
                }
                return;
            default:
                if (!forYouNewFragment.isResumed()) {
                    forYouNewFragment.f2045i = true;
                    return;
                }
                ForYouChannelInfo forYouChannelInfo4 = forYouNewFragment.m;
                if (forYouChannelInfo4 != null) {
                    f.l((f) forYouNewFragment.l(), forYouChannelInfo4, null, 19);
                    return;
                }
                return;
        }
    }
}
