package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
import android.util.Base64;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.alibaba.sdk.android.oss.common.OSSConstants;
import com.crazymaple.reelshort.comic.bookdetails.ComicBookDetailFragment;
import com.crazymaple.reelshort.comic.read.fragment.ComicControlPanelFragment;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.bean.BookInfoEntity;
import com.crazymaple.reelshort.common.bean.UnlockMethod;
import com.crazymaple.reelshort.common.dialog.BookIntroductionDialog;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.actor.d;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.bean.CdnInfo;
import com.newleaf.app.android.victor.bean.NegativeFeedBackPanelInfo;
import com.newleaf.app.android.victor.cmsrn.bundle.c;
import com.newleaf.app.android.victor.cmsrn.engine.LoadState;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountInfo;
import com.newleaf.app.android.victor.hall.discover.dialog.BookDetailDialog;
import com.newleaf.app.android.victor.hall.discover.floating.BaseWebFloatingView;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSecondChannelFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.f;
import com.newleaf.app.android.victor.login.email.EmailBindingAccountActivity;
import com.newleaf.app.android.victor.login.email.v2.BindEmailActivityV3;
import com.newleaf.app.android.victor.login.phone.viewmodel.a;
import com.newleaf.app.android.victor.login.phone.viewmodel.b;
import com.newleaf.app.android.victor.net.HttpException;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.dialog.beforeComplete.BeforeCompleteRecommendDialog;
import com.newleaf.app.android.victor.rewards.bindemail.BindEmailV2Activity;
import com.newleaf.app.android.victor.share.bean.ShareReportParams;
import com.newleaf.app.android.victor.webReward.EarnRewardWebView;
import io.adjoe.sdk.internal.AdjoeActivity;
import io.ktor.utils.io.ByteChannel;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import okhttp3.internal.Util;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class hb implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hb(File file, nj0 nj0Var, String str, String str2) {
        this.a = 6;
        this.b = file;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        lt0 lt0VarSource;
        lt0 lt0VarSource2;
        boolean z = true;
        httpException = null;
        httpException = null;
        HttpException httpException = null;
        inputStream = null;
        InputStream inputStream = null;
        switch (this.a) {
            case 0:
                d dVar = (d) this.b;
                mr6 mr6Var = (mr6) this.c;
                ((ErrException) obj).getClass();
                dVar.g = false;
                if (dVar.m == null) {
                    mr6Var.postValue(11);
                } else {
                    mr6Var.postValue(5);
                }
                return Unit.a;
            case 1:
                return ((AdjoeActivity) this.b).a((String) this.c, (Boolean) obj);
            case 2:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.b;
                Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) this.c;
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.getClass();
                T t = ref$ObjectRef.element;
                if (t == 0) {
                    Intrinsics.h("incidents");
                    throw null;
                }
                ((kw4) t).a();
                T t2 = ref$ObjectRef.element;
                if (t2 == 0) {
                    Intrinsics.h("incidents");
                    throw null;
                }
                ((kw4) t2).b(jSONObject);
                T t3 = ref$ObjectRef2.element;
                if (t3 != 0) {
                    ((jw4) t3).a();
                    return Unit.a;
                }
                Intrinsics.h("delivery");
                throw null;
            case 3:
                r60 r60Var = (r60) this.b;
                p60 p60Var = (p60) this.c;
                ErrException errException = (ErrException) obj;
                errException.getClass();
                rv.C("setAutoUnlock", "error=" + errException);
                r60Var.f4017i.setValue(Boolean.FALSE);
                p60Var.invoke();
                rea.g(R.string.network_exception_des);
                return Unit.a;
            case 4:
                EarnRewardWebView earnRewardWebView = (EarnRewardWebView) this.b;
                BaseWebFloatingView baseWebFloatingView = (BaseWebFloatingView) this.c;
                String str = (String) obj;
                int i2 = BaseWebFloatingView.A;
                str.getClass();
                earnRewardWebView.post(new ae(27, baseWebFloatingView, str));
                return Unit.a;
            case 5:
                BeforeCompleteRecommendDialog beforeCompleteRecommendDialog = (BeforeCompleteRecommendDialog) this.b;
                List list = (List) this.c;
                int iIntValue = ((Integer) obj).intValue();
                zi0 zi0Var = (zi0) CollectionsKt.R(iIntValue, list);
                beforeCompleteRecommendDialog.z("tag_click", zi0Var != null ? zi0Var.a : null);
                ((nl2) beforeCompleteRecommendDialog.o()).C.d(iIntValue, false);
                return Unit.a;
            case 6:
                File file = (File) this.b;
                String str2 = (String) this.c;
                fx8 fx8Var = (fx8) obj;
                fx8Var.getClass();
                if (fx8Var.s()) {
                    kx8 kx8Var = fx8Var.g;
                    if (kx8Var != null && (lt0VarSource = kx8Var.getSource()) != null) {
                        inputStream = lt0VarSource.inputStream();
                    }
                    ex0.i(new FileOutputStream(file), inputStream);
                } else {
                    nj0.c(String.valueOf(fx8Var.d), str2, fx8Var.c);
                    z = false;
                }
                return Boolean.valueOf(z);
            case 7:
                w7 w7Var = (w7) this.b;
                AppCompatEditText appCompatEditText = w7Var.r;
                TextView textView = w7Var.v;
                BindEmailActivityV3 bindEmailActivityV3 = (BindEmailActivityV3) this.c;
                CharSequence charSequence = (CharSequence) obj;
                int i3 = BindEmailActivityV3.F;
                if ((charSequence != null ? charSequence.length() : 0) > 254) {
                    textView.getClass();
                    if (textView.getVisibility() != 0) {
                        textView.setVisibility(0);
                        textView.setText(bindEmailActivityV3.getString(R.string.bind_email_input_valid_email));
                    }
                    appCompatEditText.setSelected(false);
                    appCompatEditText.setActivated(true);
                } else {
                    textView.getClass();
                    if (textView.getVisibility() == 0) {
                        textView.getClass();
                        textView.setVisibility(8);
                    }
                    appCompatEditText.setSelected(true);
                    appCompatEditText.setActivated(false);
                }
                ((w7) bindEmailActivityV3.C()).w.setEnabled(y02.j(((w7) bindEmailActivityV3.C()).r).length() > 0);
                return Unit.a;
            case 8:
                ErrException errException2 = (ErrException) obj;
                ((cm0) this.b).j(0, "verify_page_resend_complete", (String) this.c, errException2.getCode());
                String code = errException2.getCode();
                int iHashCode = code.hashCode();
                if (iHashCode != 1445) {
                    if (iHashCode != 1448) {
                        rea.g(R.string.net_request_failed_toast);
                    } else {
                        rea.g(R.string.net_request_failed_toast);
                    }
                } else if (!code.equals("-2")) {
                    String message = errException2.getMessage();
                    if (message != null) {
                        rea.j(message);
                    }
                } else if (ji1.v()) {
                    rea.g(R.string.net_request_timeout_toast);
                } else {
                    String message2 = errException2.getMessage();
                    if (message2 != null) {
                        rea.j(message2);
                    }
                }
                return Unit.a;
            case 9:
                BindEmailV2Activity bindEmailV2Activity = (BindEmailV2Activity) this.b;
                t6 t6Var = (t6) this.c;
                TextView textView2 = t6Var.v;
                AppCompatEditText appCompatEditText2 = t6Var.r;
                CharSequence charSequence2 = (CharSequence) obj;
                if (!bindEmailV2Activity.F) {
                    bindEmailV2Activity.F = true;
                    ((lm0) bindEmailV2Activity.D()).j((12 & 4) != 0 ? -1 : 1, "bind_page_input", StringsKt.x0(appCompatEditText2.getEditableText().toString()).toString(), "");
                }
                if ((charSequence2 != null ? charSequence2.length() : 0) > 254) {
                    textView2.getClass();
                    if (textView2.getVisibility() != 0) {
                        textView2.setVisibility(0);
                        textView2.setText(bindEmailV2Activity.getString(R.string.bind_email_input_valid_email));
                    }
                    appCompatEditText2.setSelected(false);
                    appCompatEditText2.setActivated(true);
                } else {
                    textView2.getClass();
                    if (textView2.getVisibility() == 0) {
                        textView2.getClass();
                        textView2.setVisibility(8);
                    }
                    appCompatEditText2.setSelected(true);
                    appCompatEditText2.setActivated(false);
                }
                ((t6) bindEmailV2Activity.C()).w.setEnabled(y02.j(((t6) bindEmailV2Activity.C()).r).length() > 0);
                return Unit.a;
            case 10:
                ErrException errException3 = (ErrException) obj;
                ((lm0) this.b).j(0, "bind_page_verify_complete", (String) this.c, errException3.getCode());
                String code2 = errException3.getCode();
                int iHashCode2 = code2.hashCode();
                if (iHashCode2 != 1445) {
                    if (iHashCode2 != 1448) {
                        rea.g(R.string.net_request_failed_toast);
                    } else {
                        rea.g(R.string.net_request_failed_toast);
                    }
                } else if (!code2.equals("-2")) {
                    String message3 = errException3.getMessage();
                    if (message3 != null) {
                        rea.j(message3);
                    }
                } else if (ji1.v()) {
                    rea.g(R.string.net_request_timeout_toast);
                } else {
                    String message4 = errException3.getMessage();
                    if (message4 != null) {
                        rea.j(message4);
                    }
                }
                return Unit.a;
            case 11:
                b bVar = (b) this.b;
                String str3 = (String) this.c;
                ErrException errException4 = (ErrException) obj;
                int i4 = b.v;
                errException4.getClass();
                bVar.l.setValue(UIStatus.STATE_HIDE_LOADING);
                rea.j(ji1.o(R.string.login_fail));
                a.n("fail", bVar.n, bVar.t == 2 ? "change_phone" : "binding", str3, errException4.getCode(), errException4.getMsg());
                zy5.a.e(bVar.r, "--login  exception=" + errException4.getMessage() + "--");
                return Unit.a;
            case 12:
                BookDetailDialog bookDetailDialog = (BookDetailDialog) this.b;
                PlayletEntity playletEntity = (PlayletEntity) this.c;
                ShareReportParams shareReportParams = (ShareReportParams) obj;
                shareReportParams.getClass();
                shareReportParams.setSceneName(bookDetailDialog.k);
                String str4 = bookDetailDialog.g;
                if (str4 == null) {
                    str4 = "";
                }
                shareReportParams.setPageName(str4);
                String book_id = playletEntity.getBook_id();
                if (book_id == null) {
                    book_id = "";
                }
                shareReportParams.setBookId(book_id);
                shareReportParams.setChapterId("");
                shareReportParams.setChapOrder(-1);
                shareReportParams.setTBookId("");
                String str5 = bookDetailDialog.f2012i;
                if (str5 == null) {
                    str5 = "";
                }
                shareReportParams.setTraceId(str5);
                shareReportParams.setUserScene("");
                String str6 = bookDetailDialog.j;
                if (str6 == null) {
                    str6 = "";
                }
                shareReportParams.setReportInfo(str6);
                String book_share_url = playletEntity.getBook_share_url();
                shareReportParams.setShareUrl(book_share_url != null ? book_share_url : "");
                return Unit.a;
            case 13:
                au0 au0Var = (au0) this.b;
                xt0 xt0Var = (xt0) this.c;
                synchronized (c.d) {
                    c.c.remove(au0Var, xt0Var);
                }
                return Unit.a;
            case 14:
                ByteChannel byteChannel = (ByteChannel) this.b;
                ByteChannel byteChannel2 = (ByteChannel) this.c;
                Throwable th = (Throwable) obj;
                if (th == null) {
                    return Unit.a;
                }
                byteChannel.a(th);
                byteChannel2.a(th);
                return Unit.a;
            case 15:
                com.newleaf.app.android.victor.cmsrn.engine.a aVar = (com.newleaf.app.android.victor.cmsrn.engine.a) this.b;
                String str7 = (String) this.c;
                if (((Boolean) obj).booleanValue()) {
                    gz6 gz6Var = aVar.c;
                    LoadState loadState = LoadState.SUCCESS;
                    gz6Var.getClass();
                    loadState.getClass();
                    gu0 gu0Var = (gu0) ((ConcurrentHashMap) gz6Var.b).get(str7);
                    if (gu0Var != null) {
                        gu0Var.a = loadState;
                    }
                }
                return Unit.a;
            case 16:
                Ref$LongRef ref$LongRef = (Ref$LongRef) this.b;
                CdnInfo cdnInfo = (CdnInfo) this.c;
                fx8 fx8Var2 = (fx8) obj;
                q21 q21Var = q21.a;
                fx8Var2.getClass();
                cdnInfo.setAskTime(SystemClock.elapsedRealtime() - ref$LongRef.element);
                cdnInfo.setHost(fx8Var2.a.a.d);
                if (!fx8Var2.s()) {
                    cdnInfo.setType(-1);
                    q21.c(q21Var, cdnInfo.getCdn(), 0L, 0L, new HttpException(fx8Var2), 6);
                    return Unit.a;
                }
                cdnInfo.setType(0);
                long jHeadersContentLength = Util.headersContentLength(fx8Var2);
                String strC = fx8Var2.f.c("Content-Md5");
                if (strC == null) {
                    strC = "";
                }
                String string = StringsKt.x0(strC).toString();
                kx8 kx8Var2 = fx8Var2.g;
                if (kx8Var2 == null || (lt0VarSource2 = kx8Var2.getSource()) == null) {
                    return null;
                }
                MessageDigest messageDigest = string.length() > 0 ? MessageDigest.getInstance(SameMD5.TAG) : null;
                ref$LongRef.element = SystemClock.elapsedRealtime();
                byte[] bArr = new byte[1024];
                long j = 0;
                long j2 = 0;
                while (true) {
                    int i5 = lt0VarSource2.read(bArr);
                    if (i5 <= 0) {
                        break;
                    }
                    if (messageDigest != null) {
                        messageDigest.update(bArr, 0, i5);
                    }
                    j2 += (long) i5;
                    j = 0;
                }
                cdnInfo.setDownloadTime(SystemClock.elapsedRealtime() - ref$LongRef.element);
                if (messageDigest != null) {
                    byte[] bArrEncode = Base64.encode(messageDigest.digest(), 0);
                    bArrEncode.getClass();
                    Charset charset = StandardCharsets.UTF_8;
                    charset.getClass();
                    String string2 = StringsKt.x0(new String(bArrEncode, charset)).toString();
                    if (!string.equals(string2)) {
                        httpException = new HttpException(do3.j("Download file fail Content-Md5 = ", string, ",Actual download Md5 = ", string2));
                    }
                } else if (jHeadersContentLength > j) {
                    if (jHeadersContentLength != j2) {
                        StringBuilder sbR = ij6.r(jHeadersContentLength, "Download file fail  Content-Length = ", ",Actual download length = ");
                        sbR.append(j2);
                        httpException = new HttpException(sbR.toString());
                    }
                } else if (j2 < OSSConstants.MIN_PART_SIZE_LIMIT) {
                    httpException = new HttpException(ij6.l(j2, "Download file fail no Content-Length and no Content-Md5 and length = ", " < 100k"));
                }
                HttpException httpException2 = httpException;
                if (httpException2 == null) {
                    cdnInfo.setType(1);
                    q21.c(q21Var, cdnInfo.getCdn(), cdnInfo.getAskTime(), cdnInfo.getDownloadTime(), null, 8);
                } else {
                    cdnInfo.setType(-3);
                    q21.c(q21Var, cdnInfo.getCdn(), 0L, 0L, httpException2, 6);
                }
                return Unit.a;
            case 17:
                cf1 cf1Var = (cf1) this.b;
                BookInfoEntity bookInfoEntity = (BookInfoEntity) this.c;
                ((Integer) obj).getClass();
                oz6 oz6Var = cf1Var.c;
                String special_desc = bookInfoEntity.getSpecial_desc();
                if (special_desc == null) {
                    special_desc = "";
                }
                oz6Var.getClass();
                w childFragmentManager = ((ComicBookDetailFragment) oz6Var.b).getChildFragmentManager();
                childFragmentManager.getClass();
                BookIntroductionDialog bookIntroductionDialog = new BookIntroductionDialog();
                Bundle bundle = new Bundle();
                bundle.putString("introduction", special_desc);
                bookIntroductionDialog.setArguments(bundle);
                bookIntroductionDialog.show(childFragmentManager, "NovelIntroductionDialog");
                return Unit.a;
            case 18:
                BookChapterEntity bookChapterEntity = (BookChapterEntity) this.b;
                ComicControlPanelFragment comicControlPanelFragment = (ComicControlPanelFragment) this.c;
                ((Throwable) obj).getClass();
                if (bookChapterEntity.is_like() == 1) {
                    bookChapterEntity.set_like(0);
                    bookChapterEntity.setLike_num(bookChapterEntity.getLike_num() - 1);
                } else {
                    bookChapterEntity.set_like(1);
                    bookChapterEntity.setLike_num(bookChapterEntity.getLike_num() + 1);
                }
                comicControlPanelFragment.x(bookChapterEntity);
                return Unit.a;
            case 19:
                ((ed0) this.b).a = null;
                ((rn4) this.c).onError((Throwable) obj);
                return Unit.a;
            case 20:
                eh1 eh1Var = (eh1) this.b;
                wg1 wg1Var = (wg1) this.c;
                com.crazymaple.reelshort.comic.read.activity.c cVar = eh1Var.e;
                cVar.t().postValue(Boolean.FALSE);
                BookChapterEntity bookChapterEntity2 = wg1Var.f;
                cVar.B(bookChapterEntity2.getChapter_id(), bookChapterEntity2.getUnlock_coins(), UnlockMethod.COINS);
                return Unit.a;
            case 21:
                com.crazymaple.reelshort.comic.read.activity.c cVar2 = (com.crazymaple.reelshort.comic.read.activity.c) this.b;
                String str8 = (String) this.c;
                ((BookChapterEntity) obj).getClass();
                cVar2.m().setValue(str8);
                return Unit.a;
            case 22:
                Function1 function1 = (Function1) this.b;
                com.crazymaple.reelshort.comic.read.activity.c cVar3 = (com.crazymaple.reelshort.comic.read.activity.c) this.c;
                BookChapterEntity bookChapterEntity3 = (BookChapterEntity) obj;
                if (function1 != null) {
                    function1.invoke(bookChapterEntity3);
                }
                com.crazymaple.reelshort.comic.read.activity.c.K(cVar3, bookChapterEntity3);
                return Unit.a;
            case 23:
                com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c cVar4 = (com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) this.b;
                pd9 pd9Var = (pd9) this.c;
                ErrException errException5 = (ErrException) obj;
                int i6 = com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c.Z;
                errException5.getClass();
                rv.C(cVar4.B, "getSeriesBookshelves bs_id=" + pd9Var.b + " exception=" + errException5.getMessage());
                return Unit.a;
            case 24:
                com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.d dVar2 = (com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.d) this.b;
                RefreshScene refreshScene = (RefreshScene) this.c;
                ErrException errException6 = (ErrException) obj;
                errException6.getClass();
                dVar2.n.clear();
                dVar2.l = false;
                dVar2.p(UIStatus.STATE_REQUEST_ERROR, refreshScene);
                rv.C("DiscoverFilterRankingViewModel", "getNetData exception=" + errException6 + " --");
                return Unit.a;
            case 25:
                DiscoverFirstChannelFragment discoverFirstChannelFragment = (DiscoverFirstChannelFragment) this.b;
                VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo = (VipLimitTimeDiscountInfo) this.c;
                VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo2 = (VipLimitTimeDiscountInfo) obj;
                DiscoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1 discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1 = discoverFirstChannelFragment.m;
                if (discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1 != null) {
                    discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1.setVisibility(8);
                }
                if (vipLimitTimeDiscountInfo2 != null) {
                    vipLimitTimeDiscountInfo = vipLimitTimeDiscountInfo2;
                }
                discoverFirstChannelFragment.K(vipLimitTimeDiscountInfo, false);
                return Unit.a;
            case 26:
                or2 or2Var = (or2) this.b;
                ke0 ke0Var = (ke0) this.c;
                NegativeFeedBackPanelInfo negativeFeedBackPanelInfo = (NegativeFeedBackPanelInfo) obj;
                negativeFeedBackPanelInfo.getClass();
                com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar5 = or2Var.b;
                String book_id2 = ke0Var.b.getBook_id();
                cVar5.getClass();
                try {
                    cVar5.u(book_id2);
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                or2Var.b.v(negativeFeedBackPanelInfo.getType(), ke0Var.b.getBook_id());
                return Unit.a;
            case 27:
                DiscoverSecondChannelFragment discoverSecondChannelFragment = (DiscoverSecondChannelFragment) this.b;
                FragmentActivity fragmentActivity = (FragmentActivity) this.c;
                xw5 xw5Var = (xw5) discoverSecondChannelFragment.p.getValue();
                try {
                    if (xw5Var.isShowing()) {
                        xw5Var.dismiss();
                    }
                    break;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                rea.j(fragmentActivity.getString(R.string.network_exception_des));
                return Unit.a;
            case 28:
                f fVar = (f) this.b;
                Function1 function2 = (Function1) this.c;
                ErrException errException7 = (ErrException) obj;
                errException7.getClass();
                fVar.b.setValue(5);
                if (function2 != null) {
                    function2.invoke(errException7);
                }
                return Unit.a;
            default:
                m7 m7Var = (m7) this.b;
                EmailBindingAccountActivity emailBindingAccountActivity = (EmailBindingAccountActivity) this.c;
                int i7 = EmailBindingAccountActivity.F;
                TextView textView3 = m7Var.z;
                textView3.getClass();
                if (textView3.getVisibility() == 0) {
                    textView3.getClass();
                    textView3.setVisibility(8);
                }
                emailBindingAccountActivity.L();
                return Unit.a;
        }
    }

    public /* synthetic */ hb(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }
}
