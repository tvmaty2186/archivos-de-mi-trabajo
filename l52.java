package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.AutoCompleteTextView;
import androidx.fragment.app.FragmentActivity;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.internal.CheckableImageButton;
import com.google.common.collect.ImmutableList;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryBookListFragmentV2;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverContentFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingBookFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSeriesCombineFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.d;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.g;
import com.newleaf.app.android.victor.hall.ranking.FilterRankingBookFragment;
import com.newleaf.app.android.victor.hall.ranking.b;
import com.newleaf.app.android.victor.hall.tag.FilterTagBookActivity;
import com.newleaf.app.android.victor.library.activity.HistoryViewAllActivity;
import com.newleaf.app.android.victor.login.email.v2.EmailCodeActivity;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountReasonFragmentV2;
import com.newleaf.app.android.victor.view.CodeBoxView;
import java.util.WeakHashMap;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class l52 implements jv5, wb2, ud7, ne7, y9, mp4, d4, kv5, OnSuccessListener, kl0, ll0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l52(ak akVar, i42 i42Var) {
        this.a = 0;
        this.b = i42Var;
    }

    @Override // defpackage.kl0
    public long b(long j) {
        int i2 = this.a;
        wp3 wp3Var = (wp3) this.b;
        switch (i2) {
            case 28:
                return jya.i((j * ((long) wp3Var.f)) / 1000000, 0L, wp3Var.k - 1);
            default:
                return iya.i((j * ((long) wp3Var.f)) / 1000000, 0L, wp3Var.k - 1);
        }
    }

    @Override // defpackage.wb2
    public ImmutableList c(int i2, uga ugaVar, int[] iArr) {
        pb2 pb2Var = (pb2) this.b;
        ev4 ev4VarBuilder = ImmutableList.builder();
        for (int i3 = 0; i3 < ugaVar.a; i3++) {
            ev4VarBuilder.d(new kb2(i2, ugaVar, i3, pb2Var, iArr[i3]));
        }
        return ev4VarBuilder.b();
    }

    @Override // defpackage.jv5
    public void invoke(Object obj) {
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                i42 i42Var = (i42) obj2;
                fe6 fe6Var = (fe6) ((ck) obj);
                fe6Var.y += i42Var.f2989h;
                fe6Var.z += i42Var.f;
                break;
            case 13:
                ((ou7) obj).z((ce6) obj2);
                break;
            case 14:
                ((pu7) obj).A((be6) obj2);
                break;
            case 15:
                ((ou7) obj).u((nha) obj2);
                break;
            case 16:
                ((pu7) obj).y((mha) obj2);
                break;
            case 17:
                ((ou7) obj).v((dx1) obj2);
                break;
            case 18:
                ((ou7) obj).z(((lf3) obj2).a.P);
                break;
            case 19:
                ((pu7) obj).z((cx1) obj2);
                break;
            case 20:
                ((ou7) obj).r((uj6) obj2);
                break;
            case 21:
                ((pu7) obj).A(((mf3) obj2).a.P);
                break;
            case 22:
                ((pu7) obj).B((Metadata) obj2);
                break;
            default:
                ((pu7) obj).C((th2) obj2);
                break;
        }
    }

    @Override // defpackage.mp4
    public void k(uk4 uk4Var, int i2, int i3) {
        z9b z9bVar = (z9b) this.b;
        if (ji1.x()) {
            if (i2 != 1 || i3 != 3) {
                return;
            }
        } else if (i2 != 2 || i3 != 3) {
            return;
        }
        int i4 = HistoryViewAllActivity.F;
        Context context = z9bVar.q.getContext();
        context.getClass();
        ju1.F(context, "discover");
    }

    @Override // defpackage.ne7
    public void o(fr8 fr8Var) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 4:
                DiscoverCategoryBookListFragmentV2 discoverCategoryBookListFragmentV2 = (DiscoverCategoryBookListFragmentV2) obj;
                if (!discoverCategoryBookListFragmentV2.v().I) {
                    discoverCategoryBookListFragmentV2.v().E();
                } else {
                    ((uz3) discoverCategoryBookListFragmentV2.k()).s.r(true);
                }
                break;
            case 5:
                DiscoverCategoryFragment discoverCategoryFragment = (DiscoverCategoryFragment) obj;
                if (!((a) discoverCategoryFragment.l()).G) {
                    ((a) discoverCategoryFragment.l()).A();
                } else {
                    ((vz3) discoverCategoryFragment.k()).u.r(true);
                }
                break;
            case 6:
                DiscoverContentFragment discoverContentFragment = (DiscoverContentFragment) obj;
                if (!((c) discoverContentFragment.l()).I) {
                    ((c) discoverContentFragment.l()).F();
                } else {
                    ((xz3) discoverContentFragment.k()).t.r(true);
                }
                break;
            case 7:
                d.n((d) ((DiscoverFilterRankingBookFragment) obj).l(), 2);
                break;
            case 9:
                DiscoverSeriesCombineFragment discoverSeriesCombineFragment = (DiscoverSeriesCombineFragment) obj;
                if (!((g) discoverSeriesCombineFragment.l()).D) {
                    ((g) discoverSeriesCombineFragment.l()).A();
                } else {
                    ((a04) discoverSeriesCombineFragment.k()).t.r(true);
                }
                break;
            case 25:
                ((b) ((FilterRankingBookFragment) obj).l()).k(false);
                break;
            default:
                int i3 = FilterTagBookActivity.H;
                ((com.newleaf.app.android.victor.hall.tag.a) ((FilterTagBookActivity) obj).D()).j(false);
                break;
        }
    }

    @Override // defpackage.y9
    public void onActivityResult(Object obj) {
        FragmentActivity activity;
        DiscoverFirstChannelFragment discoverFirstChannelFragment = (DiscoverFirstChannelFragment) this.b;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (Build.VERSION.SDK_INT < 33 || (activity = discoverFirstChannelFragment.getActivity()) == null) {
            return;
        }
        boolean zH = i7.h(activity, "android.permission.POST_NOTIFICATIONS");
        if (zBooleanValue || zH) {
            return;
        }
        ji1.B(activity);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) throws JSONException {
        ((b73) this.b).invoke(obj);
    }

    @Override // defpackage.d4
    public void onTouchExplorationStateChanged(boolean z) {
        t23 t23Var = (t23) this.b;
        AutoCompleteTextView autoCompleteTextView = t23Var.f4164h;
        if (autoCompleteTextView == null || autoCompleteTextView.getInputType() != 0) {
            return;
        }
        CheckableImageButton checkableImageButton = t23Var.d;
        int i2 = z ? 2 : 1;
        WeakHashMap weakHashMap = d7b.a;
        checkableImageButton.setImportantForAccessibility(i2);
    }

    @Override // defpackage.ud7
    public ktb w(View view, ktb ktbVar) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 3:
                DeleteAccountReasonFragmentV2 deleteAccountReasonFragmentV2 = (DeleteAccountReasonFragmentV2) obj;
                view.getClass();
                itb itbVar = ktbVar.a;
                int i3 = itbVar.f(8).d - itbVar.f(7).d;
                if (i3 < 0) {
                    i3 = 0;
                }
                if (i3 > 0 || deleteAccountReasonFragmentV2.k != Integer.MAX_VALUE) {
                    ((jz3) deleteAccountReasonFragmentV2.k()).s.removeCallbacks(deleteAccountReasonFragmentV2.p);
                    deleteAccountReasonFragmentV2.l = 0;
                }
                deleteAccountReasonFragmentV2.x(i3, i3 > 0);
                break;
            default:
                EmailCodeActivity emailCodeActivity = (EmailCodeActivity) obj;
                int i4 = EmailCodeActivity.G;
                view.getClass();
                itb itbVar2 = ktbVar.a;
                boolean zP = itbVar2.p(8);
                emailCodeActivity.F = zP;
                if (zP) {
                    ((n7) emailCodeActivity.C()).s.b.a();
                    ((n7) emailCodeActivity.C()).s.b.x = false;
                } else {
                    CodeBoxView codeBoxView = ((n7) emailCodeActivity.C()).s.b;
                    ValueAnimator valueAnimator = codeBoxView.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    codeBoxView.r = null;
                    codeBoxView.q = false;
                    ((n7) emailCodeActivity.C()).s.b.x = true;
                }
                wy4 wy4VarF = itbVar2.f(7);
                wy4VarF.getClass();
                z69.q(wy4VarF);
                view.setPadding(wy4VarF.a, 0, wy4VarF.c, wy4VarF.d);
                break;
        }
        return ktbVar;
    }

    public /* synthetic */ l52(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }
}
