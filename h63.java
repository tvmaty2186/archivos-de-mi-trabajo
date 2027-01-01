package defpackage;

import android.app.Notification;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.credentials.exceptions.GetCredentialCancellationException;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.r;
import androidx.recyclerview.widget.v;
import com.crazymaple.reelshort.common.bean.BookInfoEntity;
import com.crazymaple.reelshort.common.dialog.BookIntroductionDialog;
import com.crazymaple.reelshort.novel.bookdetails.NovelBookDetailFragment;
import com.facebook.react.bridge.Promise;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.NegativeFeedBackPanelInfo;
import com.newleaf.app.android.victor.bean.NoticeDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.cmsrn.bridge.permission.NativePermissionModule;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.NegativeFeedBackBookInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.discover.dialog.NegativeFeedBackDialog;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment;
import com.newleaf.app.android.victor.hall.foryou.manage.a;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.f;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewWatchAdDialog;
import com.newleaf.app.android.victor.interackPlayer.view.InteractUnlockControlHelpView;
import com.newleaf.app.android.victor.library.fragment.NewHistoryViewAllFragment;
import com.newleaf.app.android.victor.library.viewmodel.e;
import com.newleaf.app.android.victor.library.widget.NewMyListWatchListEditView;
import com.newleaf.app.android.victor.login.LoginNewActivity;
import com.newleaf.app.android.victor.login.email.EmailCodeVerifyActivity;
import com.newleaf.app.android.victor.login.email.EmailLoginActivity;
import com.newleaf.app.android.victor.login.email.EmailSignUpActivity;
import com.newleaf.app.android.victor.login.email.ForgetEmailPasswordActivity;
import com.newleaf.app.android.victor.login.email.v2.EnterEmailActivity;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.player.bean.AdUnlockGuidePopBean;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.dialog.PlayerMoreDialog;
import com.newleaf.app.android.victor.profile.language.LanguageActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.newleaf.app.android.victor.webReward.RewardWebActivity;
import com.tapjoy.TJKeyValueStorageKt;
import io.ktor.client.HttpClient;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.utils.ClientEventsKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class h63 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h63(h63 h63Var, String str, ww6 ww6Var) {
        this.a = 21;
        this.b = h63Var;
        this.c = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:146:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:253:0x0514  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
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
        AdvUnlockEntity advUnlock;
        String strO;
        Function0 function0;
        v layoutManager;
        r itemAnimator;
        int paddingTop;
        int height;
        int height2;
        int iMax;
        int iMin;
        int i2 = this.a;
        int i3 = -1;
        int i4 = 4;
        String str = "";
        int i5 = 0;
        int i6 = 1;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                p7 p7Var = (p7) obj3;
                EmailCodeVerifyActivity emailCodeVerifyActivity = (EmailCodeVerifyActivity) obj2;
                int i7 = EmailCodeVerifyActivity.F;
                ((String) obj).getClass();
                if (p7Var.r.getCode().length() != 4) {
                    p7Var.z.setEnabled(false);
                }
                TextView textView = ((p7) emailCodeVerifyActivity.C()).v;
                textView.getClass();
                textView.setVisibility(8);
                return Unit.a;
            case 1:
                EmailLoginActivity emailLoginActivity = (EmailLoginActivity) obj2;
                int i8 = EmailLoginActivity.F;
                TextView textView2 = ((q7) obj3).y;
                textView2.getClass();
                if (textView2.getVisibility() == 0) {
                    textView2.getClass();
                    textView2.setVisibility(8);
                }
                emailLoginActivity.L();
                return Unit.a;
            case 2:
                EmailSignUpActivity emailSignUpActivity = (EmailSignUpActivity) obj2;
                int i9 = EmailSignUpActivity.F;
                TextView textView3 = ((u7) obj3).y;
                textView3.getClass();
                if (textView3.getVisibility() == 0) {
                    textView3.getClass();
                    textView3.setVisibility(8);
                }
                emailSignUpActivity.L();
                return Unit.a;
            case 3:
                w7 w7Var = (w7) obj3;
                AppCompatEditText appCompatEditText = w7Var.r;
                TextView textView4 = w7Var.v;
                EnterEmailActivity enterEmailActivity = (EnterEmailActivity) obj2;
                CharSequence charSequence = (CharSequence) obj;
                int i10 = EnterEmailActivity.F;
                if ((charSequence != null ? charSequence.length() : 0) > 254) {
                    textView4.getClass();
                    if (textView4.getVisibility() != 0) {
                        textView4.setVisibility(0);
                        textView4.setText(enterEmailActivity.getString(R.string.invalid_email_format_tips));
                    }
                    appCompatEditText.setSelected(false);
                    appCompatEditText.setActivated(true);
                } else {
                    textView4.getClass();
                    if (textView4.getVisibility() == 0) {
                        textView4.getClass();
                        textView4.setVisibility(8);
                    }
                    appCompatEditText.setSelected(true);
                    appCompatEditText.setActivated(false);
                }
                ((w7) enterEmailActivity.C()).w.setEnabled(y02.j(((w7) enterEmailActivity.C()).r).length() > 0);
                return Unit.a;
            case 4:
                li3 li3Var = (li3) obj3;
                String str2 = (String) obj2;
                r77 r77Var = (r77) obj;
                r77Var.getClass();
                if (pq1.checkSelfPermission(li3Var.a, "android.permission.POST_NOTIFICATIONS") == 0) {
                    y87 y87Var = li3Var.c;
                    Notification notificationB = r77Var.b();
                    if (li3Var.b.f4708h) {
                        notificationB.flags = 32;
                    }
                    Unit unit = Unit.a;
                    y87Var.f(str2, 1001, notificationB);
                }
                return Unit.a;
            case 5:
                ForYouNewFragment forYouNewFragment = (ForYouNewFragment) obj3;
                String str3 = (String) obj2;
                NegativeFeedBackPanelInfo negativeFeedBackPanelInfo = (NegativeFeedBackPanelInfo) obj;
                negativeFeedBackPanelInfo.getClass();
                try {
                    ObservableArrayList observableArrayList = ((f) forYouNewFragment.l()).f2054i;
                    int size = observableArrayList.size();
                    int i11 = 0;
                    while (i11 < size) {
                        T t = observableArrayList.get(i11);
                        i11++;
                        if (Intrinsics.b(((HallBookBean) t).getBook_id(), str3)) {
                            i3 = i5;
                            break;
                        }
                        i5++;
                    }
                    if (i3 >= 0) {
                        if (str3 != null) {
                            ((f) forYouNewFragment.l()).n(str3);
                        }
                        q adapter = ((c04) forYouNewFragment.k()).u.getAdapter();
                        if (adapter != null) {
                            adapter.notifyItemRemoved(i3);
                        }
                    }
                    f fVar = (f) forYouNewFragment.l();
                    if (str3 != null) {
                        str = str3;
                    }
                    fVar.p(negativeFeedBackPanelInfo.getType(), str);
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return Unit.a;
            case 6:
                a aVar = (a) obj2;
                ((Boolean) obj).getClass();
                rf5 rf5Var = (rf5) ((j8c) obj3).b;
                ConstraintLayout constraintLayout = rf5Var != null ? rf5Var.q.u : null;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(0);
                }
                aVar.m(2, "close");
                return Unit.a;
            case 7:
                ForgetEmailPasswordActivity forgetEmailPasswordActivity = (ForgetEmailPasswordActivity) obj2;
                int i12 = ForgetEmailPasswordActivity.F;
                TextView textView5 = ((b8) obj3).v;
                textView5.getClass();
                if (textView5.getVisibility() == 0) {
                    textView5.getClass();
                    textView5.setVisibility(8);
                }
                forgetEmailPasswordActivity.K();
                return Unit.a;
            case 8:
                ((yg4) obj3).b.removeCallbacks((ld2) obj2);
                return Unit.a;
            case 9:
                Function1 function1 = (Function1) obj3;
                Function1 function2 = (Function1) obj2;
                obj.getClass();
                if (function1 != null) {
                    function1.invoke(obj);
                }
                function2.invoke(obj);
                return Unit.a;
            case 10:
                HttpClient httpClient = (HttpClient) obj3;
                HttpResponse httpResponse = (HttpResponse) obj2;
                if (((Throwable) obj) != null) {
                    httpClient.j.a(ClientEventsKt.e, httpResponse);
                }
                return Unit.a;
            case 11:
                Function0 function3 = (Function0) obj3;
                Function1 function4 = (Function1) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    function4.invoke(Boolean.TRUE);
                } else if (function3 != null) {
                    function3.invoke();
                }
                return Unit.a;
            case 12:
                com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVar2 = (com.newleaf.app.android.victor.interackPlayer.viewmodel.a) obj3;
                InteractUnlockControlHelpView interactUnlockControlHelpView = (InteractUnlockControlHelpView) obj2;
                VipSkuDetail vipSkuDetail = (VipSkuDetail) obj;
                int i13 = InteractUnlockControlHelpView.j;
                if (vipSkuDetail == null) {
                    InteractEntity interactEntity = aVar2.s;
                    if (interactEntity == null || (advUnlock = interactEntity.getAdvUnlock()) == null || advUnlock.getAdv_chapters() <= 0 || advUnlock.getAdv_used_times() >= advUnlock.getAdv_limit_times()) {
                        interactUnlockControlHelpView.g(aVar2);
                    } else {
                        AdUnlockGuidePopBean adUnlockPop = aVar2.R.getAdUnlockPop();
                        if (adUnlockPop == null || !adUnlockPop.getPop_switch()) {
                            interactUnlockControlHelpView.i();
                        } else {
                            Context context = interactUnlockControlHelpView.getContext();
                            context.getClass();
                            AppCompatActivity appCompatActivity = (AppCompatActivity) context;
                            if (appCompatActivity.isFinishing() || appCompatActivity.isDestroyed() || appCompatActivity.getSupportFragmentManager().N()) {
                                interactUnlockControlHelpView.a();
                            } else {
                                InteractNewWatchAdDialog interactNewWatchAdDialog = new InteractNewWatchAdDialog();
                                interactNewWatchAdDialog.f2094i = new t25(interactUnlockControlHelpView, i4);
                                interactUnlockControlHelpView.e = interactNewWatchAdDialog;
                                w supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                                supportFragmentManager.getClass();
                                interactNewWatchAdDialog.D(supportFragmentManager);
                            }
                            LiveEventBus.get("hide_new_unlock").post("");
                        }
                    }
                } else {
                    interactUnlockControlHelpView.i();
                }
                return Unit.a;
            case 13:
                ((ErrException) obj).getClass();
                com.newleaf.app.android.victor.interackPlayer.viewmodel.a.F((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) obj3, (String) obj2, true, 4);
                return Unit.a;
            case 14:
                Function1 function5 = (Function1) obj2;
                ErrException errException = (ErrException) obj;
                errException.getClass();
                ((com.newleaf.app.android.victor.interackPlayer.viewmodel.a) obj3).U = false;
                if (function5 != null) {
                    function5.invoke(errException);
                }
                return Unit.a;
            case 15:
                LanguageActivity languageActivity = (LanguageActivity) obj3;
                String str4 = (String) obj2;
                v17 v17Var = (v17) obj;
                int i14 = LanguageActivity.F;
                v17Var.getClass();
                switch (str4) {
                    case "ar":
                        strO = languageActivity.getString(R.string.arabic);
                        break;
                    case "bg":
                        strO = languageActivity.getString(R.string.bulgarian);
                        break;
                    case "cs":
                        strO = languageActivity.getString(R.string.czech);
                        break;
                    case "de":
                        strO = ji1.o(R.string.deutsch);
                        break;
                    case "es":
                        strO = ji1.o(R.string.spanish);
                        break;
                    case "fr":
                        strO = ji1.o(R.string.french);
                        break;
                    case "hi":
                        strO = ji1.o(R.string.hindi);
                        break;
                    case "in":
                        strO = ji1.o(R.string.indonesian);
                        break;
                    case "it":
                        strO = languageActivity.getString(R.string.italian);
                        break;
                    case "ja":
                        strO = ji1.o(R.string.japanes);
                        break;
                    case "ko":
                        strO = ji1.o(R.string.korean);
                        break;
                    case "pl":
                        strO = languageActivity.getString(R.string.polish);
                        break;
                    case "pt":
                        strO = ji1.o(R.string.portuguese);
                        break;
                    case "ro":
                        strO = languageActivity.getString(R.string.romanian);
                        break;
                    case "ru":
                        strO = ji1.o(R.string.russian);
                        break;
                    case "th":
                        strO = ji1.o(R.string.thai);
                        break;
                    case "tr":
                        strO = ji1.o(R.string.turkey);
                        break;
                    case "vi":
                        strO = languageActivity.getString(R.string.vietnamese);
                        break;
                    case "zh":
                        strO = ji1.o(R.string.chinse);
                        break;
                    case "fil":
                        strO = ji1.o(R.string.filipino);
                        break;
                    case "zh-TW":
                        strO = ji1.o(R.string.chinese_taiwan);
                        break;
                    default:
                        strO = ji1.o(R.string.english);
                        break;
                }
                v17Var.a = languageActivity.getString(R.string.switch_language_des, strO);
                v17Var.c = languageActivity.getString(R.string.cancel);
                v17Var.d = languageActivity.getString(R.string.confirm);
                v17Var.g = new r55(5, languageActivity, str4);
                return Unit.a;
            case 16:
                com.newleaf.app.android.victor.login.a aVar3 = (com.newleaf.app.android.victor.login.a) obj3;
                LoginNewActivity loginNewActivity = (LoginNewActivity) obj2;
                Throwable th = (Throwable) obj;
                th.getClass();
                zy5.a.e(aVar3.g, "-- new googleAccount Exception=" + th + " --");
                aVar3.f2126h.postValue(UIStatus.STATE_HIDE_LOADING);
                c.r(lt8.a, "-1", jl5.h("new googleAccount Exception: ", th.getMessage()), "binding", null, null, 120);
                if (th instanceof GetCredentialCancellationException) {
                    aVar3.f2127i.postValue(ji1.o(R.string.login_cancel));
                } else {
                    aVar3.s = true;
                    aVar3.s(loginNewActivity);
                }
                return Unit.a;
            case 17:
                uka ukaVar = (uka) obj3;
                jk9 jk9Var = (jk9) obj2;
                if (((Boolean) obj).booleanValue() && (function0 = ukaVar.p) != null && ((Boolean) function0.invoke()).booleanValue()) {
                    Unit unit2 = Unit.a;
                } else {
                    jk9Var.b.invoke();
                }
                return Unit.a;
            case 18:
                RecyclerView recyclerView = (RecyclerView) obj3;
                Ref$IntRef ref$IntRef = (Ref$IntRef) obj2;
                ((View) obj).getClass();
                q adapter2 = recyclerView.getAdapter();
                if (adapter2 != null && (layoutManager = recyclerView.getLayoutManager()) != null && recyclerView.getWidth() > 0 && recyclerView.getHeight() > 0 && adapter2.getItemCount() > 0 && layoutManager.getItemCount() > 0 && recyclerView.getChildCount() > 0 && !recyclerView.isComputingLayout() && !recyclerView.hasPendingAdapterUpdates() && (((itemAnimator = recyclerView.getItemAnimator()) == null || !itemAnimator.f()) && (height2 = (height = recyclerView.getHeight() - recyclerView.getPaddingBottom()) - (paddingTop = recyclerView.getPaddingTop())) > 0)) {
                    int childCount = recyclerView.getChildCount();
                    int i15 = 0;
                    for (int i16 = 0; i16 < childCount; i16++) {
                        View childAt = recyclerView.getChildAt(i16);
                        if (childAt != null && (iMin = Math.min(childAt.getBottom(), height)) > (iMax = Math.max(childAt.getTop(), paddingTop))) {
                            i15 += iMin - iMax;
                        }
                    }
                    if (i15 >= height2 * 0.6f) {
                        ref$IntRef.element++;
                    } else {
                        ref$IntRef.element = 0;
                    }
                } else {
                    ref$IntRef.element = 0;
                }
                return Boolean.valueOf(ref$IntRef.element >= 2);
            case 19:
                d81 d81Var = (d81) obj;
                d81Var.getClass();
                d81.a(d81Var, TJKeyValueStorageKt.KEY, ((KSerializer) obj3).getDescriptor());
                d81.a(d81Var, "value", ((KSerializer) obj2).getDescriptor());
                return Unit.a;
            case 20:
                com.newleaf.app.android.victor.profile.myprops.coupons.a aVar4 = (com.newleaf.app.android.victor.profile.myprops.coupons.a) obj3;
                ((ErrException) obj).getClass();
                mr6 mr6Var = aVar4.l;
                mr6Var.setValue(UIStatus.STATE_HIDE_LOADING);
                if (Intrinsics.b((String) obj2, "")) {
                    if (aVar4.k()) {
                        mr6Var.setValue(UIStatus.STATE_REQUEST_ERROR);
                    } else {
                        rea.g(R.string.network_exception_des);
                    }
                    aVar4.k.setValue(UIStatus.STATE_CLOSE_LOADMORE);
                } else {
                    aVar4.j.setValue(UIStatus.STATE_LOAD_MORE_FINISH);
                    rea.g(R.string.network_exception_des);
                }
                return Unit.a;
            case 21:
                ((h63) obj3).invoke(new ax6((String) obj2, ((Boolean) obj).booleanValue() ? "1" : "2"));
                return Unit.a;
            case 22:
                return NativePermissionModule.requestPermission$lambda$1$1((Promise) obj3, (NativePermissionModule) obj2, (ax6) obj);
            case 23:
                MaxHeightRecyclerView maxHeightRecyclerView = (MaxHeightRecyclerView) obj3;
                NegativeFeedBackDialog negativeFeedBackDialog = (NegativeFeedBackDialog) obj2;
                NegativeFeedBackPanelInfo negativeFeedBackPanelInfo2 = (NegativeFeedBackPanelInfo) obj;
                negativeFeedBackPanelInfo2.getClass();
                try {
                    g58 g58Var = g.b;
                    if (g58Var == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    long jLongValue = g58Var.d(0L, "click_negative_feedback_time").longValue();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - jLongValue > 3000) {
                        g58 g58Var2 = g.b;
                        if (g58Var2 == null) {
                            Intrinsics.h("preferences");
                            throw null;
                        }
                        g58Var2.i(jCurrentTimeMillis, "click_negative_feedback_time");
                        c cVar = lt8.a;
                        NegativeFeedBackBookInfo negativeFeedBackBookInfo = negativeFeedBackDialog.l;
                        String pageName = negativeFeedBackBookInfo != null ? negativeFeedBackBookInfo.getPageName() : null;
                        NegativeFeedBackBookInfo negativeFeedBackBookInfo2 = negativeFeedBackDialog.l;
                        String sceneName = negativeFeedBackBookInfo2 != null ? negativeFeedBackBookInfo2.getSceneName() : null;
                        NegativeFeedBackBookInfo negativeFeedBackBookInfo3 = negativeFeedBackDialog.l;
                        String bookId = negativeFeedBackBookInfo3 != null ? negativeFeedBackBookInfo3.getBookId() : null;
                        NegativeFeedBackBookInfo negativeFeedBackBookInfo4 = negativeFeedBackDialog.l;
                        int shelfId = negativeFeedBackBookInfo4 != null ? negativeFeedBackBookInfo4.getShelfId() : -1;
                        NegativeFeedBackBookInfo negativeFeedBackBookInfo5 = negativeFeedBackDialog.l;
                        int channelId = negativeFeedBackBookInfo5 != null ? negativeFeedBackBookInfo5.getChannelId() : -1;
                        NegativeFeedBackBookInfo negativeFeedBackBookInfo6 = negativeFeedBackDialog.l;
                        String sonChannelId = negativeFeedBackBookInfo6 != null ? negativeFeedBackBookInfo6.getSonChannelId() : null;
                        NegativeFeedBackBookInfo negativeFeedBackBookInfo7 = negativeFeedBackDialog.l;
                        String chapterId = negativeFeedBackBookInfo7 != null ? negativeFeedBackBookInfo7.getChapterId() : null;
                        NegativeFeedBackBookInfo negativeFeedBackBookInfo8 = negativeFeedBackDialog.l;
                        cVar.D("feedback_click", pageName, negativeFeedBackBookInfo8 != null ? negativeFeedBackBookInfo8.getChapterOrderId() : -1, sceneName, channelId, bookId, shelfId, chapterId, negativeFeedBackPanelInfo2.getType(), sonChannelId);
                        Function1 function6 = negativeFeedBackDialog.f2014i;
                        if (function6 != null) {
                            function6.invoke(negativeFeedBackPanelInfo2);
                        }
                        rea.i(negativeFeedBackDialog.getActivity(), negativeFeedBackDialog.getString(R.string.negative_feedback_success_toast));
                        negativeFeedBackDialog.dismissAllowingStateLoss();
                    } else {
                        rea.j(maxHeightRecyclerView.getContext().getString(R.string.negative_feedback_toast));
                        negativeFeedBackDialog.dismissAllowingStateLoss();
                    }
                    return Unit.a;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                break;
            case 24:
                qy6 qy6Var = (qy6) obj3;
                uk2 uk2Var = (uk2) obj2;
                if (((Integer) obj).intValue() >= qy6Var.m.size()) {
                    qy6Var.r().d.post(new my6(qy6Var, uk2Var, i6));
                }
                return Unit.a;
            case 25:
                Context context2 = (Context) obj3;
                v17 v17Var2 = (v17) obj;
                v17Var2.getClass();
                v17Var2.b = ji1.o(R.string.library_delete_dialog_tips3);
                v17Var2.c = context2.getString(R.string.cancel);
                v17Var2.d = context2.getString(R.string.remove);
                v17Var2.g = new e27((NewHistoryViewAllFragment) obj2, 6);
                return Unit.a;
            case 26:
                NewMyListWatchListEditView newMyListWatchListEditView = (NewMyListWatchListEditView) obj2;
                SeriesCombineInfo seriesCombineInfo = (SeriesCombineInfo) obj;
                int i17 = NewMyListWatchListEditView.z;
                seriesCombineInfo.getClass();
                return Boolean.valueOf(((e) obj3).A || CollectionsKt.H(newMyListWatchListEditView.v, seriesCombineInfo.getId()));
            case 27:
                com.newleaf.app.android.victor.dialog.g gVar = (com.newleaf.app.android.victor.dialog.g) obj3;
                NoticeDetail noticeDetail = (NoticeDetail) obj2;
                String str5 = (String) obj;
                str5.getClass();
                if (str5.length() > 0) {
                    int i18 = RewardWebActivity.H;
                    Context context3 = gVar.getContext();
                    context3.getClass();
                    w34.A(context3, new h63(28, str5, noticeDetail));
                }
                return Unit.a;
            case 28:
                WebPageParams webPageParams = (WebPageParams) obj;
                webPageParams.getClass();
                webPageParams.setPageUrl((String) obj3);
                webPageParams.setPageTitle(((NoticeDetail) obj2).getTitle());
                webPageParams.setAppEntry("activity_popup");
                return Unit.a;
            default:
                ((Integer) obj).getClass();
                gb6 gb6Var = ((k97) obj3).c;
                String special_desc = ((BookInfoEntity) obj2).getSpecial_desc();
                str = special_desc != null ? special_desc : "";
                gb6Var.getClass();
                w childFragmentManager = ((NovelBookDetailFragment) gb6Var.a).getChildFragmentManager();
                childFragmentManager.getClass();
                BookIntroductionDialog bookIntroductionDialog = new BookIntroductionDialog();
                Bundle bundle = new Bundle();
                bundle.putString("introduction", str);
                bookIntroductionDialog.setArguments(bundle);
                bookIntroductionDialog.show(childFragmentManager, "NovelIntroductionDialog");
                return Unit.a;
        }
    }

    public /* synthetic */ h63(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ h63(PlayerMoreDialog playerMoreDialog, ForYouNewFragment forYouNewFragment, String str) {
        this.a = 5;
        this.b = forYouNewFragment;
        this.c = str;
    }
}
