package defpackage;

import com.crazymaple.reelshort.comic.bookdetails.viewmodel.a;
import com.crazymaple.reelshort.comic.read.activity.ComicActivity;
import com.crazymaple.reelshort.comic.read.activity.c;
import com.crazymaple.reelshort.common.dialog.BookIntroductionDialog;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.NoticeDetail;
import com.newleaf.app.android.victor.bean.SplashConfigBean;
import com.newleaf.app.android.victor.common.vote.CurVoteCountView;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.ChooseUidDialog;
import com.newleaf.app.android.victor.dialog.web.CheckInWebDialog;
import com.newleaf.app.android.victor.dialog.web.ChristmasWebDialog;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.ContinueBook;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.ContinuousWatchView2;
import com.newleaf.app.android.victor.login.phone.dialog.CountryRegionDialog;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.player.ad.view.CommonVideoCardView;
import com.newleaf.app.android.victor.player.dialog.ContinueToWatchTopHintDialog;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.b;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountConfirmDialog;
import com.newleaf.app.android.victor.webReward.ClosePageParams;
import com.unity3d.ads.core.data.datasource.CachedFIdDataSource;
import io.ktor.client.plugins.DefaultRequest;
import io.ktor.client.plugins.DefaultRequestKt;
import io.ktor.client.plugins.sse.DefaultClientSSESession;
import io.ktor.http.CodecsKt;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class op0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ op0(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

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
        kx8 kx8VarD;
        InputStream inputStreamByteStream;
        String strValueOf;
        lt0 lt0VarSource;
        String strO;
        int i2 = this.a;
        String str = "unknown";
        InputStream inputStream = null;
        boolean z = false;
        zK = false;
        zK = false;
        boolean zK = false;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((v69) obj).getClass();
                ((BookIntroductionDialog) obj2).m(true);
                return Unit.a;
            case 1:
                return CachedFIdDataSource._init_$lambda$1((CachedFIdDataSource) obj2, (Throwable) obj);
            case 2:
                ff4 ff4Var = (ff4) obj2;
                pd8 pd8Var = (pd8) obj;
                pd8Var.getClass();
                pd8Var.a = Integer.valueOf(ff4Var.a + 1);
                HallBookBean hallBookBean = ff4Var.b;
                pd8Var.b = hallBookBean.getBook_id();
                BookMarkInfo book_mark = hallBookBean.getBook_mark();
                pd8Var.c = book_mark != null ? Integer.valueOf(book_mark.getType()) : 0;
                pd8Var.d = Integer.valueOf(ff4Var.c);
                pd8Var.e = Integer.valueOf(ff4Var.d + 1);
                pd8Var.g = Integer.valueOf(ff4Var.l);
                pd8Var.f = -1;
                pd8Var.f3873h = "";
                pd8Var.l = hallBookBean.getReport();
                pd8Var.m = xxa.a.m0() ? y02.i(hallBookBean.getScore(), "1:") : y02.i(hallBookBean.getRead_count(), "2:");
                return Unit.a;
            case 3:
                z11 z11Var = (z11) obj2;
                z11 z11Var2 = (z11) obj;
                z11Var2.getClass();
                String str2 = z11Var2.b;
                return Boolean.valueOf(Intrinsics.b(str2, "ID_ALL") || Intrinsics.b(str2, z11Var.b));
            case 4:
                CheckInWebDialog checkInWebDialog = (CheckInWebDialog) obj2;
                ClosePageParams closePageParams = (ClosePageParams) obj;
                if (closePageParams != null && closePageParams.getNeedShowRewardPop()) {
                    LiveEventBus.get(EventBusConfigKt.EVENT_COMEBACK_CHECK_IN_WEB_DISMISS_AND_SHOW_REWARD_POP).post(Boolean.TRUE);
                }
                checkInWebDialog.H();
                return Unit.a;
            case 5:
                ChooseUidDialog chooseUidDialog = (ChooseUidDialog) obj2;
                ((v69) obj).getClass();
                chooseUidDialog.m(true);
                chooseUidDialog.y();
                return Unit.a;
            case 6:
                ((ChristmasWebDialog) obj2).H();
                return Unit.a;
            case 7:
                StringBuilder sb = (StringBuilder) obj2;
                Byte b = (Byte) obj;
                byte bByteValue = b.byteValue();
                if (bByteValue == 32) {
                    Set set = CodecsKt.a;
                    sb.append("%20");
                } else if (CodecsKt.a.contains(b) || CodecsKt.c.contains(b)) {
                    sb.append((char) bByteValue);
                } else {
                    sb.append(CodecsKt.g(bByteValue));
                }
                return Unit.a;
            case 8:
                ComicActivity comicActivity = (ComicActivity) obj2;
                Integer num = (Integer) obj;
                int i3 = ComicActivity.E;
                if (num != null && num.intValue() == -1) {
                    ((d7) comicActivity.C()).t.f();
                } else if (num != null && num.intValue() == 0) {
                    ((d7) comicActivity.C()).t.f();
                } else if (num != null && num.intValue() == 1) {
                    ((d7) comicActivity.C()).t.setNeedShowBack(((c) comicActivity.D()).k() == null);
                    ((d7) comicActivity.C()).t.k();
                } else if (num != null && num.intValue() == 11) {
                    ((d7) comicActivity.C()).t.setNeedShowBack(true);
                    ((d7) comicActivity.C()).t.i();
                }
                return Unit.a;
            case 9:
                ((i75) obj2).z.setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                return Unit.a;
            case 10:
                a aVar = (a) obj2;
                ((ErrException) obj).getClass();
                aVar.a0 = false;
                boolean zIsEmpty = aVar.V.isEmpty();
                mr6 mr6Var = aVar.b;
                if (zIsEmpty) {
                    mr6Var.postValue(11);
                } else {
                    mr6Var.postValue(5);
                }
                return Unit.a;
            case 11:
                c6 c6Var = (c6) obj2;
                ConcurrentHashMap concurrentHashMap = sg1.a;
                sg1.b().post(new pg1(c6Var, 2));
                rv.C("ComicResourceManager", "PreloadTask downloadUrl onError id:" + ((ed0) c6Var.b).e() + ", error:" + ((Throwable) obj));
                return Unit.a;
            case 12:
                ConcurrentHashMap concurrentHashMap2 = sg1.a;
                sg1.b().post(new s5((t01) obj2, 12, (Throwable) obj, z));
                return Unit.a;
            case 13:
                ErrException errException = (ErrException) obj;
                errException.getClass();
                ((hb) obj2).invoke(errException);
                return Unit.a;
            case 14:
                SplashConfigBean splashConfigBean = (SplashConfigBean) obj2;
                fx8 fx8Var = (fx8) obj;
                fx8Var.getClass();
                if (fx8Var.m() == 200 && (kx8VarD = fx8Var.d()) != null && (inputStreamByteStream = kx8VarD.byteStream()) != null) {
                    SplashConfigBean.ResourcesType resourcesType = splashConfigBean.getResourcesType();
                    if (resourcesType != null && (strValueOf = String.valueOf(resourcesType.getValue())) != null) {
                        str = strValueOf;
                    }
                    zK = ex0.k(inputStreamByteStream, ex0.g(str));
                }
                return Boolean.valueOf(zK);
            case 15:
                NoticeDetail noticeDetail = (NoticeDetail) obj2;
                fx8 fx8Var2 = (fx8) obj;
                fx8Var2.getClass();
                if (fx8Var2.d != 200) {
                    return "";
                }
                kx8 kx8Var = fx8Var2.g;
                if (kx8Var != null && (lt0VarSource = kx8Var.getSource()) != null) {
                    inputStream = lt0VarSource.inputStream();
                }
                String str3 = noticeDetail.get_id();
                String strE = ex0.e(str3 != null ? str3 : "unknown");
                strE.getClass();
                ex0.k(inputStream, strE);
                return strE;
            case 16:
                CommonVideoCardView commonVideoCardView = (CommonVideoCardView) obj2;
                if (((Boolean) obj).booleanValue()) {
                    commonVideoCardView.getMLoadingDialog().show();
                } else {
                    commonVideoCardView.getMLoadingDialog().dismiss();
                }
                return Unit.a;
            case 17:
                tj1 tj1Var = (tj1) obj2;
                if (((Boolean) obj).booleanValue()) {
                    tj1Var.n.show();
                } else {
                    tj1Var.n.dismiss();
                }
                return Unit.a;
            case 18:
                ContinueToWatchTopHintDialog continueToWatchTopHintDialog = (ContinueToWatchTopHintDialog) obj2;
                Integer num2 = (Integer) obj;
                num2.getClass();
                continueToWatchTopHintDialog.dismissAllowingStateLoss();
                Function1 function1 = continueToWatchTopHintDialog.f2180i;
                if (function1 != null) {
                    function1.invoke(num2);
                }
                return Unit.a;
            case 19:
                ContinueBook continueBook = (ContinueBook) obj2;
                v23 v23Var = (v23) obj;
                int i4 = ContinuousWatchView2.M;
                v23Var.getClass();
                Locale locale = Locale.ENGLISH;
                String strO2 = ji1.o(R.string.ep_d);
                strO2.getClass();
                v23Var.a(String.format(locale, strO2, Arrays.copyOf(new Object[]{Integer.valueOf(continueBook.getRead_progress())}, 1)), null);
                if (continueBook.getChapter_count() == 0) {
                    strO = ji1.o(R.string.trailer);
                } else {
                    String strO3 = ji1.o(R.string.ep_d);
                    strO3.getClass();
                    strO = String.format(locale, strO3, Arrays.copyOf(new Object[]{Integer.valueOf(continueBook.getChapter_count())}, 1));
                }
                v23Var.a(jl5.h("/", strO), new yo0(24));
                return Unit.a;
            case 20:
                ((g29) obj).getClass();
                return ((ivb) obj2).call();
            case 21:
                ((v69) obj).getClass();
                ((CountryRegionDialog) obj2).m(true);
                return Unit.a;
            case 22:
                JSONArray jSONArray = (JSONArray) obj2;
                int iIntValue = ((Integer) obj).intValue();
                return jSONArray.getJSONObject(iIntValue).optString("errorClass") + ':' + jSONArray.getJSONObject(iIntValue).optString("type");
            case 23:
                CurVoteCountView curVoteCountView = (CurVoteCountView) obj2;
                int iIntValue2 = ((Integer) obj).intValue();
                int i5 = CurVoteCountView.v;
                if (iIntValue2 == 1) {
                    curVoteCountView.q();
                    Function0 function0 = curVoteCountView.onSubVipSuccess;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
                return Unit.a;
            case 24:
                ((DefaultClientSSESession) obj2).e();
                return Unit.a;
            case 25:
                DefaultRequest.DefaultRequestBuilder defaultRequestBuilder = (DefaultRequest.DefaultRequestBuilder) obj;
                cz5 cz5Var = DefaultRequestKt.a;
                defaultRequestBuilder.getClass();
                ((com.moloco.sdk.internal.http.a) obj2).invoke(defaultRequestBuilder);
                return Unit.a;
            case 26:
                ((yh5) obj2).x0();
                return Unit.a;
            case 27:
                ((v69) obj).getClass();
                ((DeleteAccountConfirmDialog) obj2).z(true);
                return Unit.a;
            case 28:
                ((ErrException) obj).getClass();
                ((ie2) obj2).b.setValue(11);
                b.k("delete_fail", "delete_check", null);
                return Unit.a;
            default:
                com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b bVar = (com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) obj2;
                ErrException errException2 = (ErrException) obj;
                int i6 = com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b.R;
                errException2.getClass();
                bVar.I = false;
                bVar.b.setValue(5);
                bVar.c.setValue(errException2);
                rv.C("DiscoverCategoryViewModel", "--getDiscoverDataByNet exception=" + errException2 + " --");
                return Unit.a;
        }
    }
}
