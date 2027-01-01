package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.newleaf.app.android.victor.common.h;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteActivity;
import com.newleaf.app.android.victor.common.vote.PreviousWinsResultPop;
import com.newleaf.app.android.victor.common.vote.VoteExpiredPopup;
import com.newleaf.app.android.victor.common.vote.v2.VoteCurrentRankingFragment;
import com.newleaf.app.android.victor.common.vote.v2.VoteHistoryFragment;
import com.newleaf.app.android.victor.common.vote.v2.VotePreviousWinsFragment;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.SubscribeSuccessDialog;
import com.newleaf.app.android.victor.dialog.TargetGuideDialog;
import com.newleaf.app.android.victor.fcm.b;
import com.newleaf.app.android.victor.hall.foryou.adapterMul.a;
import com.newleaf.app.android.victor.paylib.dialog.PaymentProtectionDialog;
import com.newleaf.app.android.victor.player.newunlock.VipListViewV2;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishActivity;
import com.newleaf.app.android.victor.profile.ugcPlayList.remove.UgcRemoveSeriesFragment;
import com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectSeriesBookFragment;
import com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectedPanelView;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.TestPlayerView;
import com.newleaf.app.android.victor.vip.v2.VipListViewV4;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataStoreProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class pr9 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pr9(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        oa3 oa3Var;
        int i2 = this.a;
        boolean z = false;
        z = false;
        int i3 = 1;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Function2 function2 = (Function2) obj;
                Object[] objArr = b.b != null;
                if (objArr != false) {
                    h hVar = h.a;
                    h.g("push");
                }
                com.newleaf.app.android.victor.deeplink.b bVar = com.newleaf.app.android.victor.deeplink.b.I;
                Object[] objArr2 = (bVar.f == null && bVar.e == null && bVar.g == null && bVar.b == null && bVar.f1946h == null && bVar.c == null && bVar.d == null && bVar.f1947i == null && bVar.j == null) ? false : true;
                if (objArr == false && objArr2 != false) {
                    h hVar2 = h.a;
                    h.c();
                }
                boolean z2 = objArr == true || !objArr2 == true;
                if (objArr == false && objArr2 == false) {
                    z = true;
                }
                function2.invoke(Boolean.valueOf(z2), Boolean.valueOf(z));
                return Unit.a;
            case 1:
                return new yx9((zx9) obj);
            case 2:
                ((SubscribeSuccessDialog) obj).dismissAllowingStateLoss();
                return Unit.a;
            case 3:
                ((TargetGuideDialog) obj).dismissAllowingStateLoss();
                return Unit.a;
            case 4:
                TestPlayerView testPlayerView = (TestPlayerView) obj;
                int i4 = TestPlayerView.d;
                ViewParent parent = testPlayerView.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(testPlayerView);
                }
                return Unit.a;
            case 5:
                oh ohVar = (oh) obj;
                return cd1.k(new LinearGradient(ohVar.getBounds().right, ohVar.getBounds().top, (ohVar.getBounds().width() * 0.7f) + ohVar.getBounds().left, ohVar.getBounds().right, new int[]{Color.parseColor("#CC810000"), Color.parseColor("#403E0909"), Color.parseColor("#00000000")}, new float[]{0.0f, 0.5f, 0.95f}, Shader.TileMode.CLAMP));
            case 6:
                ((EditText) obj).setText("");
                return Unit.a;
            case 7:
                FragmentActivity activity = ((UgcRemoveSeriesFragment) obj).getActivity();
                UgcPlaylistPublishActivity ugcPlaylistPublishActivity = activity instanceof UgcPlaylistPublishActivity ? (UgcPlaylistPublishActivity) activity : null;
                if (ugcPlaylistPublishActivity != null) {
                    ugcPlaylistPublishActivity.K();
                }
                return Unit.a;
            case 8:
                ((com.newleaf.app.android.victor.profile.ugcPlayList.select.b) ((UgcSelectSeriesBookFragment) obj).l()).k(true);
                return Unit.a;
            case 9:
                Function0 function0 = ((UgcSelectedPanelView) obj).onAddClick;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.a;
            case 10:
                oh ohVar2 = (oh) obj;
                return cd1.k(new LinearGradient(ohVar2.getBounds().right, ohVar2.getBounds().top, (ohVar2.getBounds().width() * 0.56f) + ohVar2.getBounds().left, ohVar2.getBounds().right, new int[]{Color.parseColor("#610000"), Color.parseColor("#280202"), -16777216}, new float[]{0.0f, 0.36f, 0.6f}, Shader.TileMode.CLAMP));
            case 11:
                return UniversalRequestDataStoreProvider.createDataStore$lambda$3((UniversalRequestDataStoreProvider) obj);
            case 12:
                int i5 = UnlockControlHelpView.q;
                ((Ref$BooleanRef) obj).element = true;
                return Unit.a;
            case 13:
                q adapter = ((RecyclerView) obj).getAdapter();
                aua auaVar = adapter instanceof aua ? (aua) adapter : null;
                return Integer.valueOf(auaVar != null ? auaVar.j : 0);
            case 14:
                ViewStub viewStub = (ViewStub) ((a) obj).m.A.a;
                View viewInflate = viewStub != null ? viewStub.inflate() : null;
                if (viewInflate != null) {
                    return (deb) z02.a(viewInflate);
                }
                return null;
            case 15:
                ((y4b) obj).invoke();
                return Unit.a;
            case 16:
                c5b c5bVar = (c5b) obj;
                if (c5bVar.c.t.isEnabled()) {
                    c5bVar.d.invoke(c5bVar.f);
                }
                return Unit.a;
            case 17:
                ((f25) obj).invoke();
                return Unit.a;
            case 18:
                int i6 = VipListViewV2.p;
                ((VipListViewV2) obj).h();
                return Unit.a;
            case 19:
                return VipListViewV4.d((VipListViewV4) obj);
            case 20:
                ((ghb) obj).b.invoke(null);
                return Unit.a;
            case 21:
                ((ejb) obj).dismiss();
                return Unit.a;
            case 22:
                Fragment fragmentRequireParentFragment = ((VoteCurrentRankingFragment) obj).requireParentFragment();
                fragmentRequireParentFragment.getClass();
                return fragmentRequireParentFragment;
            case 23:
                mjb mjbVar = (mjb) obj;
                VoteExpiredPopup voteExpiredPopup = (VoteExpiredPopup) mjbVar.k;
                if (voteExpiredPopup.isRankingPage()) {
                    String next_vote_id = voteExpiredPopup.getNext_vote_id();
                    if (next_vote_id != null && next_vote_id.length() != 0 && (oa3Var = (oa3) mjbVar.l) != null) {
                        oa3Var.invoke(voteExpiredPopup.getNext_vote_id());
                    }
                } else {
                    Observable observable = LiveEventBus.get(EventBusConfigKt.EVENT_VOTE_EXPIRED_DIALOG_DISMISS, String.class);
                    String next_vote_id2 = voteExpiredPopup.getNext_vote_id();
                    observable.post(next_vote_id2 != null ? next_vote_id2 : "");
                    String next_vote_id3 = voteExpiredPopup.getNext_vote_id();
                    if (next_vote_id3 != null) {
                        int i7 = EpisodeVoteActivity.E;
                        Context context = mjbVar.d;
                        context.getClass();
                        sa2.G(context, new t3b(i3, next_vote_id3, mjbVar));
                    }
                }
                mjbVar.dismiss();
                return Unit.a;
            case 24:
                Fragment fragmentRequireParentFragment2 = ((VoteHistoryFragment) obj).requireParentFragment();
                fragmentRequireParentFragment2.getClass();
                return fragmentRequireParentFragment2;
            case 25:
                w71 w71Var = (w71) obj;
                w71Var.dismiss();
                c cVar = lt8.a;
                p57.p("view_previous_click", Intrinsics.b(cVar.a, "player") ? "chap_play_scene" : "main_scene", cVar.a, null, null, 0, 0, 0, 0, 0, 0, null, null, null, ((PreviousWinsResultPop) w71Var.j).getHas_voted() ? 1 : 2, 16376);
                return Unit.a;
            case 26:
                Fragment fragmentRequireParentFragment3 = ((VotePreviousWinsFragment) obj).requireParentFragment();
                fragmentRequireParentFragment3.getClass();
                return fragmentRequireParentFragment3;
            case 27:
                return (Fragment) obj;
            case 28:
                ((w71) obj).dismiss();
                return Unit.a;
            default:
                Regex regex = WebFragment2.M;
                PaymentProtectionDialog paymentProtectionDialog = (PaymentProtectionDialog) ((du4) obj).a;
                String strJ = iw6.J("profile", "", "", "", "");
                if (strJ != null) {
                    try {
                        paymentProtectionDialog.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strJ)));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    break;
                }
                return Unit.a;
        }
    }
}
