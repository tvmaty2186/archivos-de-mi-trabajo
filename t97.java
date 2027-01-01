package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Base64;
import android.util.Log;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.w;
import com.crazymaple.apm.runtime.internal.a;
import com.crazymaple.eventtracking.apm.ClientAPMConfig;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.bean.UnlockMethod;
import com.crazymaple.reelshort.novel.read.activity.c;
import com.crazymaple.reelshort.novel.read.fragment.NovelControlPanelFragment;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.bean.PurchaseItem;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.database.ComicBookCacheEntity;
import com.newleaf.app.android.victor.database.HistoryBookEntity;
import com.newleaf.app.android.victor.database.NovelBookCacheEntity;
import com.newleaf.app.android.victor.database.PlayStatisticsTaskVersionEntity;
import com.newleaf.app.android.victor.database.SearchHistoryEntity;
import com.newleaf.app.android.victor.database.VideoChapterAdEntity;
import com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl;
import com.newleaf.app.android.victor.dialog.TestDialogActivity;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailActivity;
import com.newleaf.app.android.victor.hall.plantgrass.b;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.paylib.dialog.RechargeMethodDialog;
import com.newleaf.app.android.victor.paylib.dialog.RechargeMethodV2Dialog;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.profile.store.StoreOldFragment;
import com.newleaf.app.android.victor.profile.ugcPlayList.creatorstudio.PlaylistCreatorStudioViewModel;
import com.newleaf.app.android.victor.report.entity.PerformanceParams;
import com.newleaf.app.android.victor.share.bean.ShareReportParams;
import com.newleaf.app.android.victor.splash.SplashScreenManage$SplashAdAction;
import com.newleaf.app.android.victor.webReward.RewardWebActivity;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class t97 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ t97(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InputStream inputStreamByteStream;
        String chapter_id;
        String chapter_id2;
        HashMap<String, Object> additionalInfo;
        HashMap<String, Object> additionalInfo2;
        Context context;
        int i2 = 3;
        boolean z = true;
        switch (this.a) {
            case 0:
                BookChapterEntity bookChapterEntity = (BookChapterEntity) this.b;
                NovelControlPanelFragment novelControlPanelFragment = (NovelControlPanelFragment) this.c;
                ((Throwable) obj).getClass();
                if (bookChapterEntity.is_like() == 1) {
                    bookChapterEntity.set_like(0);
                    bookChapterEntity.setLike_num(bookChapterEntity.getLike_num() - 1);
                } else {
                    bookChapterEntity.set_like(1);
                    bookChapterEntity.setLike_num(bookChapterEntity.getLike_num() + 1);
                }
                novelControlPanelFragment.x(bookChapterEntity);
                return Unit.a;
            case 1:
                ra7 ra7Var = (ra7) this.b;
                ka7 ka7Var = (ka7) this.c;
                c cVar = ra7Var.e;
                cVar.t().postValue(Boolean.FALSE);
                BookChapterEntity bookChapterEntity2 = ka7Var.d;
                cVar.B(bookChapterEntity2.getChapter_id(), bookChapterEntity2.getUnlock_coins(), UnlockMethod.COINS);
                return Unit.a;
            case 2:
                c cVar2 = (c) this.b;
                String str = (String) this.c;
                ((BookChapterEntity) obj).getClass();
                cVar2.m().setValue(str);
                return Unit.a;
            case 3:
                Function1 function1 = (Function1) this.b;
                c cVar3 = (c) this.c;
                BookChapterEntity bookChapterEntity3 = (BookChapterEntity) obj;
                if (function1 != null) {
                    function1.invoke(bookChapterEntity3);
                }
                c.L(cVar3, bookChapterEntity3);
                return Unit.a;
            case 4:
                zb7 zb7Var = (zb7) this.b;
                a aVar = (a) this.c;
                ClientAPMConfig clientAPMConfig = (ClientAPMConfig) obj;
                clientAPMConfig.getClass();
                kr.a().execute(new oi5(27, new ft6(zb7Var, i2, aVar, clientAPMConfig), "apm-protocol-config"));
                return Unit.a;
            case 5:
                xf7 xf7Var = (xf7) this.b;
                File file = (File) this.c;
                fx8 fx8Var = (fx8) obj;
                fx8Var.getClass();
                int i3 = fx8Var.d;
                if (i3 != 200) {
                    rv.C("OpeningAnim", "download " + xf7Var.a + " http=" + i3);
                    z = false;
                } else {
                    kx8 kx8Var = fx8Var.g;
                    if (kx8Var != null && (inputStreamByteStream = kx8Var.byteStream()) != null) {
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            try {
                                bxb.q(inputStreamByteStream, fileOutputStream);
                                fileOutputStream.close();
                                inputStreamByteStream.close();
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    l8c.b(fileOutputStream, th);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                l8c.b(inputStreamByteStream, th3);
                                throw th4;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 6:
                byte[] bArr = (byte[]) this.b;
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.c;
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.getClass();
                jSONObject.put("profiling_trace_base64", Base64.encodeToString(bArr, 2)).put("profiling_association", "unique_anr_time_window_60s").put("profiling_source", "framework_anr_trigger");
                mw4.b(jSONObject);
                ref$BooleanRef.element = true;
                return Unit.a;
            case 7:
                com.newleaf.app.android.victor.login.phone.viewmodel.c cVar4 = (com.newleaf.app.android.victor.login.phone.viewmodel.c) this.b;
                String str2 = (String) this.c;
                ErrException errException = (ErrException) obj;
                int i4 = com.newleaf.app.android.victor.login.phone.viewmodel.c.t;
                errException.getClass();
                cVar4.l.setValue(UIStatus.STATE_HIDE_LOADING);
                LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_FAILED).post("");
                rea.j(ji1.o(R.string.login_fail));
                com.newleaf.app.android.victor.report.kissreport.c cVar5 = lt8.a;
                String code = errException.getCode();
                String str3 = code == null ? "" : code;
                String message = errException.getMessage();
                com.newleaf.app.android.victor.report.kissreport.c.r(cVar5, str3, message == null ? "" : message, "binding", null, null, 120);
                com.newleaf.app.android.victor.login.phone.viewmodel.a.n("fail", cVar4.n, "login", str2, errException.getCode(), errException.getMsg());
                zy5.a.e(cVar4.r, "--login  exception=" + errException.getMessage() + "--");
                return Unit.a;
            case 8:
                or7 or7Var = (or7) this.b;
                PlantGrassSeriesDetailActivity plantGrassSeriesDetailActivity = (PlantGrassSeriesDetailActivity) this.c;
                ShareReportParams shareReportParams = (ShareReportParams) obj;
                int i5 = PlantGrassSeriesDetailActivity.G;
                shareReportParams.getClass();
                shareReportParams.setSceneName("main_scene");
                shareReportParams.setPageName("watch_list_detail");
                shareReportParams.setUserScene("watch_list");
                shareReportParams.setShareUrl(or7Var.g);
                shareReportParams.setWatchListId(((b) plantGrassSeriesDetailActivity.D()).m);
                return Unit.a;
            case 9:
                PlayletEntity playletEntity = (PlayletEntity) this.b;
                com.newleaf.app.android.victor.player.dialog.a aVar2 = (com.newleaf.app.android.victor.player.dialog.a) this.c;
                ShareReportParams shareReportParams2 = (ShareReportParams) obj;
                shareReportParams2.getClass();
                shareReportParams2.setSceneName("chap_play_scene");
                shareReportParams2.setPageName("player");
                String book_id = playletEntity.getBook_id();
                if (book_id == null) {
                    book_id = "";
                }
                shareReportParams2.setBookId(book_id);
                h hVar = aVar2.b;
                EpisodeEntity episodeEntity = hVar.F;
                if (episodeEntity == null || (chapter_id = episodeEntity.getChapter_id()) == null) {
                    chapter_id = "";
                }
                shareReportParams2.setChapterId(chapter_id);
                EpisodeEntity episodeEntity2 = hVar.F;
                shareReportParams2.setChapOrder(episodeEntity2 != null ? episodeEntity2.getSerial_number() : -1);
                String t_book_id = playletEntity.getT_book_id();
                if (t_book_id == null) {
                    t_book_id = "";
                }
                shareReportParams2.setTBookId(t_book_id);
                shareReportParams2.setTraceId(hVar.R0);
                shareReportParams2.setUserScene("");
                String str4 = hVar.x1;
                if (str4 == null) {
                    str4 = "";
                }
                shareReportParams2.setReportInfo(str4);
                String book_share_url = playletEntity.getBook_share_url();
                shareReportParams2.setShareUrl(book_share_url != null ? book_share_url : "");
                return Unit.a;
            case 10:
                InteractPlayletEntity interactPlayletEntity = (InteractPlayletEntity) this.b;
                PlayerContainerFragment playerContainerFragment = (PlayerContainerFragment) this.c;
                ShareReportParams shareReportParams3 = (ShareReportParams) obj;
                shareReportParams3.getClass();
                shareReportParams3.setSceneName("chap_play_scene");
                shareReportParams3.setPageName("player");
                String book_id2 = interactPlayletEntity.getBook_id();
                if (book_id2 == null) {
                    book_id2 = "";
                }
                shareReportParams3.setBookId(book_id2);
                InteractEntity interactEntity = playerContainerFragment.J().s;
                if (interactEntity == null || (chapter_id2 = interactEntity.getChapter_id()) == null) {
                    chapter_id2 = "";
                }
                shareReportParams3.setChapterId(chapter_id2);
                InteractEntity interactEntity2 = playerContainerFragment.J().s;
                shareReportParams3.setChapOrder(interactEntity2 != null ? interactEntity2.getSerial_number() : -1);
                String t_book_id2 = interactPlayletEntity.getT_book_id();
                if (t_book_id2 == null) {
                    t_book_id2 = "";
                }
                shareReportParams3.setTBookId(t_book_id2);
                shareReportParams3.setTraceId(playerContainerFragment.J().w);
                shareReportParams3.setUserScene("");
                shareReportParams3.setReportInfo(playerContainerFragment.J().W);
                String book_share_url2 = interactPlayletEntity.getBook_share_url();
                shareReportParams3.setShareUrl(book_share_url2 != null ? book_share_url2 : "");
                return Unit.a;
            case 11:
                PlayerContainerView2 playerContainerView2 = (PlayerContainerView2) this.b;
                fo8 fo8Var = (fo8) this.c;
                ((Boolean) obj).getClass();
                int i6 = PlayerContainerView2.m0;
                playerContainerView2.W(fo8Var);
                return Unit.a;
            case 12:
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.b;
                PlayerContainerView2 playerContainerView3 = (PlayerContainerView2) this.c;
                Integer num = (Integer) obj;
                num.getClass();
                int i7 = PlayerContainerView2.m0;
                linkedHashMap.put("is_manual_close", num);
                com.newleaf.app.android.victor.report.kissreport.c cVar6 = lt8.a;
                String json = qc4.a.toJson(linkedHashMap);
                Context context2 = playerContainerView3.getContext();
                context2.getClass();
                cVar6.h0(u8b.e((Activity) context2), "close", "history_toast", "chap_play_scene", "player", json);
                return Unit.a;
            case 13:
                PlaylistCreatorStudioViewModel playlistCreatorStudioViewModel = (PlaylistCreatorStudioViewModel) this.b;
                PlaylistCreatorStudioViewModel.RefreshType refreshType = (PlaylistCreatorStudioViewModel.RefreshType) this.c;
                ((ErrException) obj).getClass();
                playlistCreatorStudioViewModel.l = false;
                int i8 = com.newleaf.app.android.victor.profile.ugcPlayList.creatorstudio.b.$EnumSwitchMapping$0[refreshType.ordinal()];
                if (i8 == 1) {
                    playlistCreatorStudioViewModel.k.setValue(UIStatus.STATE_REFRESH_ERROR);
                } else if (i8 == 2) {
                    playlistCreatorStudioViewModel.k.setValue(UIStatus.STATE_LOAD_MORE_ERROR);
                } else if (i8 == 3) {
                    playlistCreatorStudioViewModel.g.clear();
                    playlistCreatorStudioViewModel.f2296h.setValue(UIStatus.STATE_REQUEST_ERROR);
                } else {
                    if (i8 != 4) {
                        l2c.g();
                        return null;
                    }
                    playlistCreatorStudioViewModel.f2296h.setValue(UIStatus.STATE_REQUEST_ERROR);
                }
                return Unit.a;
            case 14:
                d78 d78Var = (d78) this.b;
                p60 p60Var = (p60) this.c;
                ((ErrException) obj).getClass();
                d78Var.f2598i.setValue(Boolean.FALSE);
                p60Var.invoke();
                rea.g(R.string.network_exception_des);
                return Unit.a;
            case 15:
                ReactHostImpl reactHostImpl = (ReactHostImpl) this.b;
                JSBundleLoader jSBundleLoader = (JSBundleLoader) this.c;
                ReactInstance reactInstance = (ReactInstance) obj;
                AtomicInteger atomicInteger = ReactHostImpl.z;
                reactInstance.getClass();
                reactHostImpl.n.e("loadBundle()", "Execute");
                Trace.beginSection(rv.r0("ReactInstance.loadJSBundle"));
                jSBundleLoader.loadScript(new fo4(reactInstance));
                Trace.endSection();
                return Unit.a;
            case 16:
                RechargeMethodDialog rechargeMethodDialog = (RechargeMethodDialog) this.b;
                PurchaseItem purchaseItem = (PurchaseItem) this.c;
                HashMap map = (HashMap) obj;
                map.getClass();
                WebPayConfig webPayConfig = rechargeMethodDialog.f2160i;
                if (webPayConfig != null && (additionalInfo = webPayConfig.getAdditionalInfo()) != null) {
                    additionalInfo.putAll(map);
                }
                rechargeMethodDialog.D(purchaseItem);
                return Unit.a;
            case 17:
                RechargeMethodV2Dialog rechargeMethodV2Dialog = (RechargeMethodV2Dialog) this.b;
                PurchaseItem purchaseItem2 = (PurchaseItem) this.c;
                HashMap map2 = (HashMap) obj;
                map2.getClass();
                WebPayConfig webPayConfig2 = rechargeMethodV2Dialog.f2162i;
                if (webPayConfig2 != null && (additionalInfo2 = webPayConfig2.getAdditionalInfo()) != null) {
                    additionalInfo2.putAll(map2);
                }
                rechargeMethodV2Dialog.H(purchaseItem2);
                return Unit.a;
            case 18:
                com.newleaf.app.android.victor.upload.b bVar = (com.newleaf.app.android.victor.upload.b) this.b;
                File file2 = (File) this.c;
                try {
                    Log.i("BusinessLogUpload", "completed=" + ((Boolean) obj).booleanValue());
                    return Unit.a;
                } finally {
                    bVar.b();
                    vm3.k(file2);
                    com.newleaf.app.android.victor.performance.a.a.set(false);
                }
            case 19:
                HallBookBean hallBookBean = (HallBookBean) this.b;
                f89 f89Var = (f89) this.c;
                pd8 pd8Var = (pd8) obj;
                pd8Var.getClass();
                pd8Var.b = hallBookBean.getBook_id();
                pd8Var.a = 1;
                pd8Var.d = Integer.valueOf(f89Var.b);
                pd8Var.e = Integer.valueOf(f89Var.a);
                BookMarkInfo book_mark = hallBookBean.getBook_mark();
                pd8Var.c = book_mark != null ? Integer.valueOf(book_mark.getType()) : 0;
                pd8Var.l = hallBookBean.getReport();
                pd8Var.m = xxa.a.m0() ? y02.i(hallBookBean.getScore(), "1:") : y02.i(hallBookBean.getRead_count(), "2:");
                return Unit.a;
            case 20:
                com.newleaf.app.android.victor.splash.a aVar3 = (com.newleaf.app.android.victor.splash.a) this.b;
                Function0 function0 = (Function0) this.c;
                SplashScreenManage$SplashAdAction splashScreenManage$SplashAdAction = (SplashScreenManage$SplashAdAction) obj;
                if (!aVar3.c) {
                    aVar3.c = true;
                    aVar3.k();
                    if (splashScreenManage$SplashAdAction == SplashScreenManage$SplashAdAction.CLICK) {
                        aVar3.a = aVar3.b;
                    }
                    if (splashScreenManage$SplashAdAction != null) {
                        aVar3.l(splashScreenManage$SplashAdAction, Integer.valueOf(((int) (SystemClock.elapsedRealtime() - aVar3.d)) / 1000));
                    }
                    aVar3.k();
                    function0.invoke();
                }
                return Unit.a;
            case 21:
                StoreOldFragment storeOldFragment = (StoreOldFragment) this.b;
                ep4 ep4Var = (ep4) this.c;
                String str5 = (String) obj;
                str5.getClass();
                if (str5.length() > 0 && (context = storeOldFragment.getContext()) != null) {
                    ca caVar = storeOldFragment.t;
                    int i9 = RewardWebActivity.H;
                    caVar.b(w34.H(context, new kx9(str5, ep4Var)));
                }
                return Unit.a;
            case 22:
                TestDialogActivity testDialogActivity = (TestDialogActivity) this.b;
                WebFragment2 webFragment2 = (WebFragment2) this.c;
                zy5 zy5Var = zy5.a;
                zy5.a.f("reelshort", "discover web check in dialog gone");
                try {
                    WebFragment2 webFragment3 = testDialogActivity.L;
                    if (webFragment3 != null) {
                        w childFragmentManager = webFragment2.getChildFragmentManager();
                        childFragmentManager.getClass();
                        androidx.fragment.app.a aVar4 = new androidx.fragment.app.a(childFragmentManager);
                        aVar4.k(webFragment3);
                        aVar4.f(false);
                        testDialogActivity.L = null;
                    }
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                int i10 = TestDialogActivity.O;
                FragmentContainerView fragmentContainerView = ((ra) testDialogActivity.B()).q;
                fragmentContainerView.getClass();
                fragmentContainerView.setVisibility(8);
                return Unit.a;
            case 23:
                return ((VictorRoomDao_Impl) this.b).lambda$upsertComicBook$5((ComicBookCacheEntity) this.c, (g29) obj);
            case 24:
                return ((VictorRoomDao_Impl) this.b).lambda$upsertPlayStatisticsTaskVersion$1((PlayStatisticsTaskVersionEntity) this.c, (g29) obj);
            case 25:
                return ((VictorRoomDao_Impl) this.b).lambda$insertPerformance$17((PerformanceParams) this.c, (g29) obj);
            case 26:
                return ((VictorRoomDao_Impl) this.b).lambda$upsertNovelBook$10((NovelBookCacheEntity) this.c, (g29) obj);
            case 27:
                return ((VictorRoomDao_Impl) this.b).lambda$upsertVideoChapterAd$14((VideoChapterAdEntity) this.c, (g29) obj);
            case 28:
                return ((VictorRoomDao_Impl) this.b).lambda$upsertSearchHistory$13((SearchHistoryEntity) this.c, (g29) obj);
            default:
                return ((VictorRoomDao_Impl) this.b).lambda$upsertHistory$7((HistoryBookEntity) this.c, (g29) obj);
        }
    }
}
