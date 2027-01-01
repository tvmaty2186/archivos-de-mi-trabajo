package defpackage;

import android.app.Activity;
import android.app.Notification;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import androidx.fragment.app.FragmentActivity;
import com.cms.ad.sdk.inner.InnerInterstitial;
import com.cms.ad.sdk.inner.InnerReward;
import com.cms.ad.sdk.inner.InnerSplash;
import com.cms.ad.sdk.strategy.CoroutineResult;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.BannerJumpParam;
import com.newleaf.app.android.victor.bean.NegativeFeedBackPanelInfo;
import com.newleaf.app.android.victor.bean.SimpleBookInfo;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.common.i;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.dialog.web.LotteryWebDialog;
import com.newleaf.app.android.victor.hall.PlayingDetailActivity;
import com.newleaf.app.android.victor.hall.bean.AdvertPopBean;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.a;
import com.newleaf.app.android.victor.hall.discover.b;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.hall.discover.viewmodel.k;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractCatalogBean;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.NewHistoryViewAllFragment;
import com.newleaf.app.android.victor.lottery.LotteryFloatingView;
import com.newleaf.app.android.victor.net.HttpException;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.player.bean.AdUnlockGuidePopBean;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PreLoadBean;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.bean.RecommendRequestInfo;
import com.newleaf.app.android.victor.player.exitRecommend.ExitRecommendV3Dialog;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import com.newleaf.app.android.victor.view.ExpandableFlowLayout;
import com.newleaf.app.android.victor.webReward.ClosePageParams;
import com.newleaf.app.android.victor.webReward.EarnRewardWebView;
import com.newleaf.app.android.victor.webReward.NativeProtocol;
import com.newleaf.app.android.victor.webReward.QueryWebRewardBean;
import com.newleaf.app.android.victor.webReward.ShareContentParams;
import com.newleaf.app.android.victor.webReward.WebProtocol;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.internal.f;
import io.ktor.client.engine.UtilsKt;
import io.ktor.client.plugins.cache.HttpCacheKt;
import io.ktor.http.ContentType;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.OutgoingContent;
import io.ktor.network.util.Timeout;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class wd0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wd0(b bVar, QuickMultiTypeViewHolder.Holder holder, HallBookBean hallBookBean, int i2) {
        this.a = 4;
        this.b = bVar;
        this.c = holder;
        this.d = hallBookBean;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0123 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:? A[SYNTHETIC] */
    private final Object a(Object obj) throws Throwable {
        Throwable th;
        RandomAccessFile randomAccessFile;
        Exception exc;
        InputStream inputStream;
        File parentFile;
        String str = (String) this.b;
        com.newleaf.app.android.victor.webReward.b bVar = (com.newleaf.app.android.victor.webReward.b) this.c;
        QueryWebRewardBean queryWebRewardBean = (QueryWebRewardBean) this.d;
        fx8 fx8Var = (fx8) obj;
        fx8Var.getClass();
        zy5 zy5Var = zy5.a;
        if (fx8Var.d != 200) {
            bVar.a.put(queryWebRewardBean.getH5id(), Boolean.FALSE);
            com.newleaf.app.android.victor.webReward.b.s(bVar, 1, queryWebRewardBean, str, Integer.valueOf(fx8Var.d), new HttpException(fx8Var).toString(), null, 32);
            return Unit.a;
        }
        kx8 kx8Var = fx8Var.g;
        if (kx8Var == null) {
            return new qv7(20, bVar, queryWebRewardBean);
        }
        Lazy lazy = com.newleaf.app.android.victor.webReward.b.d;
        File file = new File(v57.i(), dv9.k(queryWebRewardBean.getH5id(), File.separator, queryWebRewardBean.getVersion(), ".zip"));
        InputStream inputStream2 = null;
        try {
            try {
                if (file.exists()) {
                    ex0.d(file);
                }
                File parentFile2 = file.getParentFile();
                if (parentFile2 != null && !parentFile2.exists() && (parentFile = file.getParentFile()) != null) {
                    parentFile.mkdirs();
                }
                file.toString();
                InputStream inputStreamByteStream = kx8Var.byteStream();
                try {
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
                    try {
                        randomAccessFile2.seek(0L);
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int i2 = inputStreamByteStream.read(bArr);
                            if (i2 <= 0) {
                                break;
                            }
                            randomAccessFile2.write(bArr, 0, i2);
                        }
                        bVar.u(file, queryWebRewardBean, str);
                        bVar.a.put(queryWebRewardBean.getH5id(), Boolean.FALSE);
                        try {
                            inputStreamByteStream.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        randomAccessFile2.close();
                    } catch (Exception e2) {
                        inputStream = inputStreamByteStream;
                        exc = e2;
                        randomAccessFile = randomAccessFile2;
                        try {
                            exc.printStackTrace();
                            zy5.a.e("RewardWebManager", "download write file exception-->" + exc);
                            com.newleaf.app.android.victor.webReward.b.s(bVar, 1, queryWebRewardBean, str, null, exc.toString(), null, 40);
                            bVar.a.put(queryWebRewardBean.getH5id(), Boolean.FALSE);
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            }
                            if (randomAccessFile != null) {
                                randomAccessFile.close();
                            }
                            return Unit.a;
                        } catch (Throwable th2) {
                            th = th2;
                            inputStream2 = inputStream;
                            bVar.a.put(queryWebRewardBean.getH5id(), Boolean.FALSE);
                            if (inputStream2 != null) {
                                try {
                                    inputStream2.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            if (randomAccessFile != null) {
                                throw th;
                            }
                            try {
                                randomAccessFile.close();
                                throw th;
                            } catch (IOException e5) {
                                e5.printStackTrace();
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        inputStream2 = inputStreamByteStream;
                        th = th3;
                        randomAccessFile = randomAccessFile2;
                        bVar.a.put(queryWebRewardBean.getH5id(), Boolean.FALSE);
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                        if (randomAccessFile != null) {
                            throw th;
                        }
                        randomAccessFile.close();
                        throw th;
                    }
                } catch (Exception e6) {
                    inputStream = inputStreamByteStream;
                    exc = e6;
                    randomAccessFile = null;
                } catch (Throwable th4) {
                    randomAccessFile = null;
                    inputStream2 = inputStreamByteStream;
                    th = th4;
                }
            } catch (IOException e7) {
                e7.printStackTrace();
            }
        } catch (Exception e8) {
            exc = e8;
            inputStream = null;
            randomAccessFile = null;
        } catch (Throwable th5) {
            th = th5;
            randomAccessFile = null;
        }
        return Unit.a;
    }

    private final Object b(Object obj) {
        Function1 function1 = (Function1) this.b;
        WebProtocol webProtocol = (WebProtocol) this.c;
        ShareContentParams shareContentParams = (ShareContentParams) this.d;
        if (((Boolean) obj).booleanValue()) {
            String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), shareContentParams, 6, null));
            json.getClass();
            function1.invoke(json);
        } else {
            String json2 = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 2, "share cancel", webProtocol.getName(), null));
            json2.getClass();
            function1.invoke(json2);
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v17 */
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
        boolean z;
        RecommendBook recommendBook;
        String str;
        String chapter_id;
        String book_id;
        String book_id2;
        ExpandableFlowLayout expandableFlowLayout;
        ExpandableFlowLayout expandableFlowLayout2;
        TextView textView;
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        Drawable xx1Var;
        ObservableArrayList observableArrayList;
        String string;
        String str2;
        AdvUnlockEntity advUnlock;
        int i2 = this.a;
        int i3 = 6;
        int i4 = 2;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                ke0 ke0Var = (ke0) obj2;
                NegativeFeedBackPanelInfo negativeFeedBackPanelInfo = (NegativeFeedBackPanelInfo) obj;
                negativeFeedBackPanelInfo.getClass();
                c cVar = ((a) obj4).a;
                String book_id3 = ke0Var.b.getBook_id();
                cVar.getClass();
                ((QuickMultiTypeViewHolder.Holder) obj3).getClass();
                try {
                    cVar.u(book_id3);
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                cVar.v(negativeFeedBackPanelInfo.getType(), ke0Var.b.getBook_id());
                return Unit.a;
            case 1:
                com.newleaf.app.android.victor.login.phone.viewmodel.a aVar = (com.newleaf.app.android.victor.login.phone.viewmodel.a) obj4;
                ErrException errException = (ErrException) obj;
                int i5 = com.newleaf.app.android.victor.login.phone.viewmodel.a.q;
                errException.getClass();
                aVar.l.postValue(UIStatus.STATE_HIDE_LOADING);
                rea.j(ji1.o(R.string.no_network_check_network));
                com.newleaf.app.android.victor.login.phone.viewmodel.a.n("fail", aVar.n, (String) obj3, (String) obj2, errException.getCode(), errException.getMsg());
                return Unit.a;
            case 2:
                Timeout timeout = (Timeout) obj4;
                Ref$IntRef ref$IntRef = (Ref$IntRef) obj3;
                WritableByteChannel writableByteChannel = (WritableByteChannel) obj2;
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                while (byteBuffer.hasRemaining()) {
                    if (timeout == null) {
                        do {
                            ref$IntRef.element = writableByteChannel.write(byteBuffer);
                            if (!byteBuffer.hasRemaining()) {
                                break;
                            }
                        } while (ref$IntRef.element > 0);
                    } else {
                        timeout.a();
                        do {
                            try {
                                ref$IntRef.element = writableByteChannel.write(byteBuffer);
                                if (!byteBuffer.hasRemaining()) {
                                    break;
                                }
                            } catch (Throwable th) {
                                timeout.b();
                                throw th;
                            }
                        } while (ref$IntRef.element > 0);
                        Unit unit = Unit.a;
                        timeout.b();
                    }
                }
                return Unit.a;
            case 3:
                com.crazymaple.reelshort.comic.read.activity.c cVar2 = (com.crazymaple.reelshort.comic.read.activity.c) obj4;
                String str3 = (String) obj3;
                ((ErrException) obj).getClass();
                str3.getClass();
                com.crazymaple.reelshort.comic.read.activity.c.P(cVar2, str3, (String) obj2, false, false, false, null, null, null, new gh1(cVar2, 1), null, 764);
                return Unit.a;
            case 4:
                HallBookBean hallBookBean = (HallBookBean) obj2;
                NegativeFeedBackPanelInfo negativeFeedBackPanelInfo2 = (NegativeFeedBackPanelInfo) obj;
                negativeFeedBackPanelInfo2.getClass();
                c cVar3 = ((b) obj4).a;
                String book_id4 = hallBookBean.getBook_id();
                cVar3.getClass();
                ((QuickMultiTypeViewHolder.Holder) obj3).getClass();
                try {
                    cVar3.u(book_id4);
                    break;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                cVar3.v(negativeFeedBackPanelInfo2.getType(), hallBookBean.getBook_id());
                return Unit.a;
            case 5:
                com.newleaf.app.android.victor.deeplink.b bVar = (com.newleaf.app.android.victor.deeplink.b) obj4;
                String str4 = (String) obj3;
                SimpleBookInfo simpleBookInfo = (SimpleBookInfo) obj2;
                SimpleBookInfo simpleBookInfo2 = (SimpleBookInfo) obj;
                simpleBookInfo2.getClass();
                String str5 = bVar.a;
                rv.S(str5, "--jumpActionV2 getSimpleBookInfo complete");
                bVar.E = false;
                if (com.newleaf.app.android.victor.paylib.a.l.e) {
                    rv.S(str5, "--jumpActionV2 currently buying scene");
                    bVar.e(19);
                    return Unit.a;
                }
                if (!bVar.m()) {
                    rv.S(str5, "--jumpActionV2 current is not play scene");
                    if (bVar.d()) {
                        bVar.D = true;
                    }
                } else {
                    if (Intrinsics.b(str4, bVar.C)) {
                        rv.S(str5, "--jumpActionV2 current is playing same book");
                        bVar.e(8);
                        return Unit.a;
                    }
                    Activity activityD = os6.a.d();
                    if (activityD != null) {
                        bVar.D = true;
                        simpleBookInfo2.setChapter_id(simpleBookInfo != null ? simpleBookInfo.getChapter_id() : null);
                        simpleBookInfo2.setBook_type(simpleBookInfo != null ? simpleBookInfo.getBook_type() : null);
                        simpleBookInfo2.setClipboardLinkParams(simpleBookInfo != null ? simpleBookInfo.getClipboardLinkParams() : null);
                        simpleBookInfo2.setCustomLinkParams(simpleBookInfo != null ? simpleBookInfo.getCustomLinkParams() : null);
                        simpleBookInfo2.setGoogleUacLinkParams(simpleBookInfo != null ? simpleBookInfo.getGoogleUacLinkParams() : null);
                        simpleBookInfo2.setDeepLinkParams(simpleBookInfo != null ? simpleBookInfo.getDeepLinkParams() : null);
                        simpleBookInfo2.setApplovinParams(simpleBookInfo != null ? simpleBookInfo.getApplovinParams() : null);
                        simpleBookInfo2.setAppLinkParams(simpleBookInfo != null ? simpleBookInfo.getAppLinkParams() : null);
                        x42 x42Var = bVar.F;
                        if (x42Var == null || !x42Var.isShowing()) {
                            x42 x42Var2 = new x42(activityD, simpleBookInfo2, new y42(bVar, 2));
                            bVar.F = x42Var2;
                            x42Var2.show();
                            LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY).post(1);
                        }
                        rv.S(str5, "--jumpActionV2 current is play scene,show deeplink landing dialog");
                    } else {
                        rv.S(str5, "--jumpActionV2 context is null");
                        bVar.e(DescriptorProtos$Edition.EDITION_99999_TEST_ONLY_VALUE);
                    }
                }
                return Unit.a;
            case 6:
                ExitRecommendV3Dialog exitRecommendV3Dialog = (ExitRecommendV3Dialog) obj4;
                ro5 ro5Var = (ro5) obj3;
                Context context = (Context) obj2;
                int iIntValue = ((Integer) obj).intValue();
                Integer numValueOf = Integer.valueOf(R.drawable.bg_transparent);
                exitRecommendV3Dialog.r = iIntValue;
                no8 no8Var = exitRecommendV3Dialog.q;
                RecommendBook recommendBook2 = (no8Var == null || (observableArrayList = no8Var.k) == null) ? null : (RecommendBook) CollectionsKt.R(no8Var.a(iIntValue), observableArrayList);
                ro5 ro5Var2 = (ro5) exitRecommendV3Dialog.c;
                if (ro5Var2 == null || (constraintLayout = ro5Var2.s) == null) {
                    z = true;
                    recommendBook = recommendBook2;
                } else {
                    Integer numValueOf2 = recommendBook2 != null ? Integer.valueOf(recommendBook2.getEarnRewardTag()) : null;
                    if (numValueOf2 != null && numValueOf2.intValue() == 1) {
                        ImageView imageView = ro5Var.v;
                        TextView textView2 = ro5Var.z;
                        imageView.getClass();
                        imageView.setVisibility(0);
                        textView2.getClass();
                        textView2.setVisibility(0);
                        AppCompatTextView appCompatTextView = ro5Var.y;
                        appCompatTextView.getClass();
                        appCompatTextView.setVisibility(4);
                        Set set = x94.a;
                        recommendBook = recommendBook2;
                        String earnRewardTagIcon = recommendBook.getEarnRewardTagIcon();
                        ImageView imageView2 = ro5Var.v;
                        imageView2.getClass();
                        z = true;
                        constraintLayout2 = constraintLayout;
                        x94.g(earnRewardTagIcon, imageView2, numValueOf, null, null, new Pair(Integer.valueOf(z69.a(56.0f)), Integer.valueOf(z69.a(56.0f))), false, false, false, null, 8152);
                        w34.N(textView2, 2);
                        String[] strArr = (String[]) ExitRecommendV3Dialog.A(recommendBook).getSecond();
                        v23 v23Var = new v23();
                        v23Var.a(strArr[0], null);
                        v23Var.a(strArr[1], new b73(6));
                        v23Var.a(strArr[2], null);
                        Unit unit2 = Unit.a;
                        textView2.setText(v23Var.a);
                        xx1Var = new xx1(cd1.k(new rx1(cd1.k(new qx1(Color.parseColor("#180A02"), 0.84f), new qx1(Color.parseColor("#4A2306"), 0.92f), new qx1(Color.parseColor("#863B01"), 1.0f)), CustomBackgroundLinearDrawable$Angle.BOTTOM_TOP)), goa.e(12.0f), new rx1(cd1.k(new qx1(Color.parseColor("#CCDEAD93"), 0.0f), new qx1(Color.parseColor("#26FFFFFF"), 0.15f)), CustomBackgroundLinearDrawable$Angle.TOP_BOTTOM), z69.a(0.5f), 0.0f, null, 0.0f, 0.0f, 496);
                    } else {
                        z = true;
                        recommendBook = recommendBook2;
                        constraintLayout2 = constraintLayout;
                        if (numValueOf2 != null && numValueOf2.intValue() == 2) {
                            ImageView imageView3 = ro5Var.v;
                            TextView textView3 = ro5Var.z;
                            imageView3.getClass();
                            imageView3.setVisibility(0);
                            textView3.getClass();
                            textView3.setVisibility(0);
                            AppCompatTextView appCompatTextView2 = ro5Var.y;
                            appCompatTextView2.getClass();
                            appCompatTextView2.setVisibility(4);
                            Set set2 = x94.a;
                            String earnRewardTagIcon2 = recommendBook.getEarnRewardTagIcon();
                            ImageView imageView4 = ro5Var.v;
                            imageView4.getClass();
                            x94.g(earnRewardTagIcon2, imageView4, numValueOf, null, null, new Pair(Integer.valueOf(z69.a(56.0f)), Integer.valueOf(z69.a(56.0f))), false, false, false, null, 8152);
                            w34.N(textView3, 2);
                            String[] strArr2 = (String[]) ExitRecommendV3Dialog.A(recommendBook).getSecond();
                            v23 v23Var2 = new v23();
                            v23Var2.a(strArr2[0], null);
                            v23Var2.a(strArr2[1], new b73(7));
                            v23Var2.a(strArr2[2], null);
                            Unit unit3 = Unit.a;
                            textView3.setText(v23Var2.a);
                            xx1Var = new xx1(cd1.k(new rx1(cd1.k(new qx1(Color.parseColor("#180A02"), 0.84f), new qx1(Color.parseColor("#230202"), 0.92f), new qx1(Color.parseColor("#750505"), 1.0f)), CustomBackgroundLinearDrawable$Angle.BOTTOM_TOP)), goa.e(12.0f), new rx1(cd1.k(new qx1(Color.parseColor("#CCDEAD93"), 0.0f), new qx1(Color.parseColor("#26FFFFFF"), 0.15f)), CustomBackgroundLinearDrawable$Angle.TOP_BOTTOM), z69.a(0.5f), 0.0f, null, 0.0f, 0.0f, 496);
                        } else {
                            ImageView imageView5 = ro5Var.v;
                            TextView textView4 = ro5Var.z;
                            imageView5.getClass();
                            imageView5.setVisibility(8);
                            textView4.getClass();
                            textView4.setVisibility(8);
                            AppCompatTextView appCompatTextView3 = ro5Var.y;
                            appCompatTextView3.getClass();
                            appCompatTextView3.setVisibility(0);
                            w34.N(textView4, null);
                            xx1Var = pq1.getDrawable(context, R.drawable.bg_backgrounds_background_2_r12);
                        }
                    }
                    constraintLayout2.setBackground(xx1Var);
                }
                exitRecommendV3Dialog.p = recommendBook;
                ro5 ro5Var3 = (ro5) exitRecommendV3Dialog.c;
                if (ro5Var3 != null && (textView = ro5Var3.x) != null) {
                    textView.setText(recommendBook != null ? recommendBook.getBook_title() : null);
                }
                List<String> tag = recommendBook != null ? recommendBook.getTag() : null;
                Context context2 = exitRecommendV3Dialog.getContext();
                if (context2 != null) {
                    ro5 ro5Var4 = (ro5) exitRecommendV3Dialog.c;
                    if (ro5Var4 != null && (expandableFlowLayout2 = ro5Var4.w) != null) {
                        expandableFlowLayout2.setVisibility((tag == null || (tag.isEmpty() ^ true) != z) ? 8 : 0);
                    }
                    ro5 ro5Var5 = (ro5) exitRecommendV3Dialog.c;
                    if (ro5Var5 != null && (expandableFlowLayout = ro5Var5.w) != null) {
                        expandableFlowLayout.post(new be(exitRecommendV3Dialog, 25, tag, context2));
                    }
                }
                if (exitRecommendV3Dialog.n) {
                    exitRecommendV3Dialog.n = false;
                    str = "show";
                } else {
                    str = "book_switch";
                }
                String str6 = str;
                RecommendBook recommendBook3 = exitRecommendV3Dialog.p;
                String str7 = (recommendBook3 == null || (book_id2 = recommendBook3.getBook_id()) == null) ? "" : book_id2;
                BaseEpisodeEntity baseEpisodeEntity = exitRecommendV3Dialog.l;
                String str8 = (baseEpisodeEntity == null || (book_id = baseEpisodeEntity.getBook_id()) == null) ? "" : book_id;
                BaseEpisodeEntity baseEpisodeEntity2 = exitRecommendV3Dialog.l;
                String str9 = (baseEpisodeEntity2 == null || (chapter_id = baseEpisodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
                BaseEpisodeEntity baseEpisodeEntity3 = exitRecommendV3Dialog.l;
                int serial_number = baseEpisodeEntity3 != null ? baseEpisodeEntity3.getSerial_number() : 0;
                no8 no8Var2 = exitRecommendV3Dialog.q;
                int iA = no8Var2 != null ? no8Var2.a(iIntValue) : 0;
                RecommendBook recommendBook4 = exitRecommendV3Dialog.p;
                String recallLevel = recommendBook4 != null ? recommendBook4.getRecallLevel() : null;
                RecommendBook recommendBook5 = exitRecommendV3Dialog.p;
                String rankLevel = recommendBook5 != null ? recommendBook5.getRankLevel() : null;
                RecommendBook recommendBook6 = exitRecommendV3Dialog.p;
                Integer numIsManual = recommendBook6 != null ? recommendBook6.isManual() : null;
                String str10 = exitRecommendV3Dialog.m;
                RecommendBook recommendBook7 = exitRecommendV3Dialog.p;
                String report = recommendBook7 != null ? recommendBook7.getReport() : null;
                RecommendBook recommendBook8 = exitRecommendV3Dialog.p;
                com.newleaf.app.android.victor.player.report.a.b(str6, str7, str8, str9, serial_number, iA, recallLevel, rankLevel, numIsManual, str10, report, recommendBook8 != null ? recommendBook8.getEarnRewardTag() : 0, 8192);
                return Unit.a;
            case 7:
                AdvertPopBean advertPopBean = (AdvertPopBean) obj4;
                com.newleaf.app.android.victor.hall.foryou.manage.a aVar2 = (com.newleaf.app.android.victor.hall.foryou.manage.a) obj3;
                HallBookBean hallBookBean2 = (HallBookBean) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                try {
                    BannerJumpParam jump_param = advertPopBean.getJump_param();
                    StartPlay start_play = jump_param != null ? jump_param.getStart_play() : null;
                    if (!zBooleanValue) {
                        i4 = 1;
                    }
                    aVar2.m(i4, "click");
                    AdvertPopBean advert_pop = hallBookBean2.getAdvert_pop();
                    String video_id = hallBookBean2.getVideo_id();
                    i.a(advert_pop, 99001, video_id == null ? "" : video_id, null, 0, 0, 0, start_play, null, null, "for_you", 0, 0, null, null, "main_play_scene", 63220);
                    break;
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                return Unit.a;
            case 8:
                Context context3 = (Context) obj4;
                cx3 cx3Var = (cx3) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                r77 r77Var = (r77) obj;
                r77Var.getClass();
                try {
                    tn4 tn4Var = tc8.a;
                    Notification notificationB = r77Var.b();
                    notificationB.getClass();
                    context3.getClass();
                    tc8.c(context3, new rz7(notificationB, i3));
                    com.newleaf.app.android.victor.notification.a.f2154i = Integer.valueOf(cx3Var.f2577h);
                    com.newleaf.app.android.victor.notification.a.j = cx3Var.l;
                    com.newleaf.app.android.victor.notification.a.k = cx3Var.n;
                    com.newleaf.app.android.victor.notification.a.l = cx3Var.a;
                    com.newleaf.app.android.victor.notification.a.m = Integer.valueOf(cx3Var.f2578i);
                    com.newleaf.app.android.victor.notification.a.l(cx3Var.a, cx3Var.l, cx3Var.m, cx3Var.n, cx3Var.f2577h, cx3Var.p, null, cx3Var.o, null, 768, true);
                    break;
                } catch (Exception e4) {
                    yz0.n(e4, "startForeground error :", "ForegroundService");
                    com.newleaf.app.android.victor.notification.a.k(cx3Var.f2577h, cx3Var.o, cx3Var.a, cx3Var.l, cx3Var.m, cx3Var.n, cx3Var.p, CollectionsKt.U(arrayList, "-", null, null, null, 62), e4.toString(), false);
                }
                return Unit.a;
            case 9:
                OutgoingContent outgoingContent = (OutgoingContent) obj4;
                Function1 function1 = (Function1) obj3;
                Function1 function2 = (Function1) obj2;
                String str11 = (String) obj;
                cz5 cz5Var = HttpCacheKt.a;
                str11.getClass();
                HttpHeaders.a.getClass();
                if (str11.equals(HttpHeaders.f3300i)) {
                    Long lA = outgoingContent.a();
                    if (lA == null || (string = lA.toString()) == null) {
                        return "";
                    }
                } else {
                    if (!str11.equals(HttpHeaders.k)) {
                        String str12 = HttpHeaders.E;
                        if (!str11.equals(str12)) {
                            List listA = outgoingContent.c().a(str11);
                            if (listA == null && (listA = (List) function2.invoke(str11)) == null) {
                                listA = EmptyList.INSTANCE;
                            }
                            return CollectionsKt.U(listA, ";", null, null, null, 62);
                        }
                        String str13 = outgoingContent.c().get(str12);
                        if (str13 != null) {
                            return str13;
                        }
                        String str14 = (String) function1.invoke(str12);
                        if (str14 != null) {
                            return str14;
                        }
                        Set set3 = UtilsKt.a;
                        return "ktor-client";
                    }
                    ContentType b = outgoingContent.getB();
                    if (b == null || (string = b.toString()) == null) {
                        return "";
                    }
                }
                return string;
            case 10:
                zq zqVar = (zq) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) obj2;
                JSONObject jSONObject2 = (JSONObject) obj;
                jSONObject2.getClass();
                wg6.e.getClass();
                String str15 = zqVar.d;
                String str16 = zqVar.a;
                String str17 = zqVar.e;
                if (Intrinsics.b(str15, "anr")) {
                    jSONObject2.put("anr_evidence", jSONObject).put("anr_source", str17).put("anr_incident_id", str16);
                    if (!jSONObject2.optBoolean("ready")) {
                        jSONObject2.put("ready", true).put("ready_at_ms", System.currentTimeMillis());
                    }
                } else {
                    jSONObject2.put("crash_evidence", jSONObject).put("crash_kind", str15).put("crash_source", str17).put("crash_incident_id", str16);
                }
                mw4.b(jSONObject2);
                ref$BooleanRef.element = true;
                return Unit.a;
            case 11:
                return InnerInterstitial.show$lambda$0((InnerInterstitial) obj4, (Activity) obj3, (String) obj2, (CoroutineResult) obj);
            case 12:
                return InnerReward.show$lambda$0((InnerReward) obj4, (Activity) obj3, (String) obj2, (CoroutineResult) obj);
            case 13:
                return InnerSplash.show$lambda$0((InnerSplash) obj4, (Activity) obj3, (String) obj2, (CoroutineResult) obj);
            case 14:
                BaseEpisodeEntity baseEpisodeEntity4 = (BaseEpisodeEntity) obj4;
                InteractPlayletEntity interactPlayletEntity = (InteractPlayletEntity) obj3;
                com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVar3 = (com.newleaf.app.android.victor.interackPlayer.viewmodel.a) obj2;
                v23 v23Var3 = (v23) obj;
                v23Var3.getClass();
                if (baseEpisodeEntity4.getSerial_number() == 0 || baseEpisodeEntity4.getVideo_type() != 1) {
                    String strO = ji1.o(R.string.trailer);
                    strO.getClass();
                    v23Var3.a(strO, null);
                } else {
                    Locale locale = Locale.ENGLISH;
                    String strO2 = ji1.o(R.string.ep_d);
                    strO2.getClass();
                    v23Var3.a(String.format(locale, strO2, Arrays.copyOf(new Object[]{Integer.valueOf(baseEpisodeEntity4.getSerial_number())}, 1)), null);
                }
                if (!interactPlayletEntity.getIsInstanceEntity()) {
                    if ((baseEpisodeEntity4.getSerial_number() == 0 || baseEpisodeEntity4.getVideo_type() != 1) && aVar3.j.size() == 1) {
                        return Unit.a;
                    }
                    Locale locale2 = Locale.ENGLISH;
                    String strO3 = ji1.o(R.string.ep_d);
                    strO3.getClass();
                    InteractCatalogBean interactCatalogBean = (InteractCatalogBean) CollectionsKt.W(aVar3.j);
                    v23Var3.a("/".concat(String.format(locale2, strO3, Arrays.copyOf(new Object[]{Integer.valueOf(interactCatalogBean != null ? interactCatalogBean.getSerial_number() : interactPlayletEntity.getChapter_count())}, 1))), new b73(29));
                }
                return Unit.a;
            case 15:
                LotteryFloatingView lotteryFloatingView = (LotteryFloatingView) obj4;
                String str18 = (String) obj;
                int i6 = LotteryFloatingView.T;
                str18.getClass();
                lotteryFloatingView.L.post(new m91(lotteryFloatingView, (EarnRewardWebView) obj3, (Function1) obj2, str18, 10));
                return Unit.a;
            case 16:
                LotteryWebDialog lotteryWebDialog = (LotteryWebDialog) obj3;
                String str19 = (String) obj2;
                ClosePageParams closePageParams = (ClosePageParams) obj;
                FragmentActivity activity = ((WebFragment2) obj4).getActivity();
                if (activity != null) {
                    e16 e16Var = e16.a;
                    String gashaponFloatUrl = closePageParams != null ? closePageParams.getGashaponFloatUrl() : null;
                    Float floatWidth = closePageParams != null ? closePageParams.getFloatWidth() : null;
                    Float floatHeight = closePageParams != null ? closePageParams.getFloatHeight() : null;
                    String drawId = closePageParams != null ? closePageParams.getDrawId() : null;
                    str19.getClass();
                    e16Var.b(activity);
                    if (str19.equals(e16.c) && gashaponFloatUrl != null && !StringsKt.V(gashaponFloatUrl)) {
                        e16Var.a(gashaponFloatUrl, drawId, floatWidth, floatHeight);
                    }
                }
                lotteryWebDialog.H();
                return Unit.a;
            case 17:
                ws6 ws6Var = (ws6) obj4;
                LibraryBookBean libraryBookBean = (LibraryBookBean) obj2;
                pd8 pd8Var = (pd8) obj;
                pd8Var.getClass();
                pd8Var.a = Integer.valueOf(ws6Var.getPosition((QuickMultiTypeViewHolder2.Holder) obj3) + 1);
                pd8Var.b = libraryBookBean.getBook_id();
                pd8Var.d = Intrinsics.b(ws6Var.a, "300") ? 20010 : 20011;
                BookMarkInfo book_mark = libraryBookBean.getBook_mark();
                pd8Var.c = book_mark != null ? Integer.valueOf(book_mark.getType()) : 0;
                pd8Var.l = libraryBookBean.getReport();
                return Unit.a;
            case 18:
                LibraryBookBean libraryBookBean2 = (LibraryBookBean) obj4;
                NewHistoryViewAllFragment newHistoryViewAllFragment = (NewHistoryViewAllFragment) obj3;
                String str20 = (String) obj2;
                ImageView imageView6 = (ImageView) obj;
                imageView6.getClass();
                ?? r13 = libraryBookBean2.is_collect() == 0 ? 1 : 0;
                libraryBookBean2.set_collect(r13);
                if (r13 != 0) {
                    lb0.q(imageView6, R.drawable.icon_collect_yellow_16);
                } else {
                    lb0.s(imageView6, R.drawable.icon_collect_white_16);
                }
                CollectBookEntity collectBookEntityK = ((com.newleaf.app.android.victor.library.viewmodel.a) newHistoryViewAllFragment.l()).k(libraryBookBean2);
                StartPlay start_play2 = libraryBookBean2.getStart_play();
                net.a.b(collectBookEntityK, r13, "", -1, "main_scene", "library_play_history", newHistoryViewAllFragment, 0, start_play2 != null ? start_play2.getVideo_type() : 1, "library_play_history", str20, libraryBookBean2.getReport(), 640);
                return Unit.a;
            case 19:
                String str21 = (String) obj3;
                Function1 function3 = (Function1) obj2;
                Boolean bool = (Boolean) obj;
                bool.getClass();
                if (((AtomicBoolean) obj4).compareAndSet(false, true)) {
                    com.newleaf.app.android.victor.notice.c.f.remove(str21);
                    if (function3 != null) {
                        function3.invoke(bool);
                    }
                }
                return Unit.a;
            case 20:
                BookDetailSeriesItem bookDetailSeriesItem = (BookDetailSeriesItem) obj3;
                pd8 pd8Var2 = (pd8) obj;
                pd8Var2.getClass();
                pd8Var2.a = Integer.valueOf(((g08) obj4).n + 1);
                pd8Var2.b = te6.B0(bookDetailSeriesItem);
                pd8Var2.c = 0;
                pd8Var2.d = 50014;
                k kVar = ((j08) obj2).a;
                pd8Var2.e = Integer.valueOf(kVar.p + 1);
                pd8Var2.f = Integer.valueOf(kVar.r);
                pd8Var2.l = te6.C0(bookDetailSeriesItem);
                return Unit.a;
            case 21:
                ReactInstance reactInstance = (ReactInstance) obj;
                AtomicInteger atomicInteger = ReactHostImpl.z;
                reactInstance.getClass();
                reactInstance.callFunctionOnModule((String) obj4, (String) obj3, (NativeArray) obj2);
                return Unit.a;
            case 22:
                PreLoadBean preLoadBean = (PreLoadBean) obj3;
                List list = (List) obj2;
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
                linkedHashMap.getClass();
                linkedHashMap.put("book_id", (String) obj4);
                linkedHashMap.put("chapter_id", preLoadBean.getChapter_id());
                linkedHashMap.put("video_id", preLoadBean.getVideo_id());
                linkedHashMap.put("play_info", preLoadBean.getPlay_info());
                if (list == null) {
                    str2 = "decode_result_null";
                } else {
                    str2 = list.isEmpty() ? "decode_result_empty" : "play_url_empty";
                }
                linkedHashMap.put("reason", str2);
                linkedHashMap.put("decoded_count", Integer.valueOf(list != null ? list.size() : 0));
                linkedHashMap.put("request_context_present", Boolean.valueOf(preLoadBean.getRecommendRequestInfo() != null));
                RecommendRequestInfo recommendRequestInfo = preLoadBean.getRecommendRequestInfo();
                if (recommendRequestInfo != null) {
                    linkedHashMap.put("server_time", Integer.valueOf(recommendRequestInfo.getServerTime()));
                    linkedHashMap.put("clientTraceId", recommendRequestInfo.getClientTraceId());
                    linkedHashMap.put("local_request_id", recommendRequestInfo.getLocalRequestId());
                    linkedHashMap.put("request_time_ms", Long.valueOf(recommendRequestInfo.getRequestTimeMs()));
                    linkedHashMap.put("response_time_ms", Long.valueOf(recommendRequestInfo.getResponseTimeMs()));
                    linkedHashMap.put("request_uid", Long.valueOf(recommendRequestInfo.getRequestUid()));
                    linkedHashMap.put("request_book_id", recommendRequestInfo.getRequestBookId());
                    linkedHashMap.put("request_type", Integer.valueOf(recommendRequestInfo.getRequestType()));
                    linkedHashMap.put("request_api", recommendRequestInfo.getApi());
                }
                return Unit.a;
            case 23:
                return a(obj);
            case 24:
                UnlockControlHelpView unlockControlHelpView = (UnlockControlHelpView) obj3;
                h hVar = (h) obj2;
                ((Boolean) obj).getClass();
                int i7 = UnlockControlHelpView.q;
                if (((Ref$BooleanRef) obj4).element) {
                    unlockControlHelpView.C();
                } else {
                    EpisodeEntity episodeEntity = hVar.F;
                    if (episodeEntity == null || (advUnlock = episodeEntity.getAdvUnlock()) == null || advUnlock.getAdv_chapters() <= 0 || advUnlock.getAdv_used_times() >= advUnlock.getAdv_limit_times()) {
                        unlockControlHelpView.v(hVar);
                    } else {
                        AdUnlockGuidePopBean adUnlockPop = hVar.l1.getAdUnlockPop();
                        if (adUnlockPop == null || !adUnlockPop.getPop_switch()) {
                            unlockControlHelpView.C();
                        } else {
                            unlockControlHelpView.u();
                            LiveEventBus.get("hide_new_unlock").post("");
                        }
                    }
                }
                return Unit.a;
            case 25:
                UnlockControlHelpView unlockControlHelpView2 = (UnlockControlHelpView) obj4;
                EpisodeEntity episodeEntity2 = (EpisodeEntity) obj3;
                h hVar2 = (h) obj2;
                if (((Boolean) obj).booleanValue()) {
                    int i8 = UnlockControlHelpView.q;
                    unlockControlHelpView2.z(episodeEntity2, true);
                } else {
                    int i9 = UnlockControlHelpView.q;
                    unlockControlHelpView2.e(new kta(unlockControlHelpView2, hVar2, episodeEntity2), 2);
                }
                return Unit.a;
            case 26:
                HallBookBean hallBookBean3 = (HallBookBean) obj4;
                e5b e5bVar = (e5b) obj3;
                com.newleaf.app.android.victor.hall.foryou.adapterMul.a aVar4 = (com.newleaf.app.android.victor.hall.foryou.adapterMul.a) obj2;
                String str22 = (String) obj;
                str22.getClass();
                String book_id5 = hallBookBean3.getBook_id();
                if (book_id5 != null && book_id5.length() != 0 && hallBookBean3.getVideo_type() != 5) {
                    int i10 = PlayingDetailActivity.G;
                    FragmentActivity fragmentActivityRequireActivity = e5bVar.k.requireActivity();
                    fragmentActivityRequireActivity.getClass();
                    u57.j(fragmentActivityRequireActivity, "for_you", str22, hallBookBean3.getReport(), e5b.d(hallBookBean3), aVar4.f3402h, 64);
                }
                return Unit.a;
            case 27:
                Function1 function4 = (Function1) obj4;
                Function1 function5 = (Function1) obj3;
                WebProtocol webProtocol = (WebProtocol) obj2;
                int iIntValue2 = ((Integer) obj).intValue();
                if (iIntValue2 == 1) {
                    ix1 ix1Var = lt8.a.f2314i;
                    String str23 = ix1Var != null ? ix1Var.a : null;
                    String str24 = ix1Var != null ? ix1Var.b : null;
                    Integer numValueOf3 = ix1Var != null ? Integer.valueOf(ix1Var.c) : null;
                    LiveEventBus.get("recharge_success").post(new fo8(str23 == null ? "" : str23, str24 == null ? "" : str24, "reward_web", numValueOf3 != null ? numValueOf3.intValue() : 0, true, Intrinsics.b(function4.invoke("appEntry"), "interact") ? "interact" : "normal"));
                }
                String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), iIntValue2, null, webProtocol.getName(), null, 4, null));
                json.getClass();
                function5.invoke(json);
                return Unit.a;
            case 28:
                return b(obj);
            default:
                return ((f) obj4).a((PlaytimeParams) obj3, (Context) obj2, (Boolean) obj);
        }
    }

    public /* synthetic */ wd0(Object obj, int i2, Object obj2, Object obj3) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ wd0(j8c j8cVar, AdvertPopBean advertPopBean, com.newleaf.app.android.victor.hall.foryou.manage.a aVar, HallBookBean hallBookBean) {
        this.a = 7;
        this.b = advertPopBean;
        this.c = aVar;
        this.d = hallBookBean;
    }
}
