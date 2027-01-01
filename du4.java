package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.view.TextureView;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c0;
import com.aliyun.player.bean.InfoBean;
import com.aliyun.player.bean.InfoCode;
import com.cms.ad.sdk.api.AdValue;
import com.cms.ad.sdk.api.OnPaidEventListener;
import com.cms.ad.sdk.api.nativeAd.NativeAd;
import com.crazymaple.common.base.AppConfig;
import com.explorestack.protobuf.j5;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.rtb.SignalCallbacks;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.cmsAd.c;
import com.newleaf.app.android.victor.ad.i;
import com.newleaf.app.android.victor.base.mvvm.CommonActivity;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.TestDialogActivity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractChapterProgress;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractClipEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewPlayerPanelView;
import com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerControlView;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.a;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.util.g;
import com.tapjoy.TJActionRequest;
import com.tapjoy.TJError;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.vungle.ads.BidTokenCallback;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.AdsFormat;
import io.bidmachine.NetworkConfig;
import io.bidmachine.NetworkConfigParams;
import io.bidmachine.rendering.internal.view.d;
import io.bidmachine.util.e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class du4 implements rx3, iza, w39, pe2, NetworkConfigParams, TJPlacementListener, t4b, la9, OnPaidEventListener, ud7, w4, ry6, v5, m4b, BidTokenCallback, q0c {
    public Object a;

    public du4() {
        this.a = new es6(new y57[16]);
    }

    @Override // defpackage.w39
    public void P(t78 t78Var) {
        ((uq4) this.a).a();
    }

    @Override // defpackage.iza
    public int a(Object obj) {
        return ((iza) this.a).a(((it1) obj).b.r());
    }

    @Override // defpackage.rx3
    public void c(qx3 qx3Var, ArrayList arrayList) {
        qx3Var.getClass();
        AppCompatActivity appCompatActivity = (AppCompatActivity) ((Activity) this.a);
        String string = appCompatActivity.getString(R.string.album_permission_tips);
        string.getClass();
        String string2 = appCompatActivity.getString(R.string.setting);
        string2.getClass();
        qx3Var.a(string, string2, appCompatActivity.getString(R.string.cancel), arrayList);
    }

    @Override // defpackage.t4b
    public void f() {
        InteractChapterProgress progress;
        PlayerContainerFragment playerContainerFragment = (PlayerContainerFragment) this.a;
        playerContainerFragment.J().V.e();
        ai aiVar = playerContainerFragment.t;
        aiVar.removeMessages(1021);
        aiVar.removeMessages(1020);
        playerContainerFragment.j0(false);
        WeakReference weakReference = u36.a;
        u36.b(4);
        if (playerContainerFragment.J().T) {
            playerContainerFragment.J().T = false;
        }
        c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(playerContainerFragment.j);
        if (c0VarFindViewHolderForLayoutPosition == null) {
            c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(playerContainerFragment.K().findFirstVisibleItemPosition());
        }
        if (c0VarFindViewHolderForLayoutPosition != null) {
            y25 y25Var = (y25) c0VarFindViewHolderForLayoutPosition;
            dz7 dz7Var = y25Var.c;
            dz7Var.C.f();
            dz7Var.w.setVisibility(8);
            InteractNewPlayerPanelView interactNewPlayerPanelView = y25Var.d;
            if (interactNewPlayerPanelView != null) {
                interactNewPlayerPanelView.setVisibility(8);
            }
        }
        InteractEntity interactEntity = playerContainerFragment.J().s;
        if (interactEntity != null) {
            oq8 oq8Var = playerContainerFragment.p;
            oq8Var.k = playerContainerFragment.L().c();
            oq8Var.b = 1.0f;
            oq8Var.o = playerContainerFragment.L().u;
            oq8Var.g = oq8Var.k;
            oq8Var.n = playerContainerFragment.L().s;
            String t_book_id = interactEntity.getT_book_id();
            String chapter_id = interactEntity.getChapter_id();
            int serial_number = interactEntity.getSerial_number();
            long j = playerContainerFragment.J().X;
            InteractClipEntity interactClipEntity = playerContainerFragment.J().t;
            if (interactClipEntity != null) {
                interactClipEntity.getDuration();
            }
            ps7 ps7Var = playerContainerFragment.J().V;
            oq8 oq8Var2 = playerContainerFragment.p;
            InteractClipEntity interactClipEntity2 = playerContainerFragment.J().t;
            String clip_id = interactClipEntity2 != null ? interactClipEntity2.getClip_id() : null;
            InteractClipEntity interactClipEntity3 = playerContainerFragment.J().t;
            p57.t(t_book_id, chapter_id, serial_number, j, 4, ps7Var, oq8Var2, null, null, null, clip_id, interactClipEntity3 != null ? Long.valueOf(interactClipEntity3.getDuration()) : null, 1792);
            playerContainerFragment.E(interactEntity);
            dv9.s(playerContainerFragment.J().V.g(), "onRenderFirstFrame=su,time=", "PlayInteract");
        }
        InteractEntity interactEntity2 = playerContainerFragment.J().s;
        String clip_id2 = (interactEntity2 == null || (progress = interactEntity2.getProgress()) == null) ? null : progress.getClip_id();
        InteractClipEntity interactClipEntity4 = playerContainerFragment.J().t;
        if (Intrinsics.b(clip_id2, interactClipEntity4 != null ? interactClipEntity4.getClip_id() : null)) {
            return;
        }
        InteractClipEntity interactClipEntity5 = playerContainerFragment.J().t;
        if (interactClipEntity5 == null || interactClipEntity5.getIsLastClip() != 1) {
            a.y(playerContainerFragment.J(), playerContainerFragment.M(), 6);
        } else {
            a.y(playerContainerFragment.J(), 0L, 4);
        }
    }

    @Override // defpackage.t4b
    public void g(InfoBean infoBean) {
        PlayerContainerFragment playerContainerFragment = (PlayerContainerFragment) this.a;
        InfoCode code = infoBean.getCode();
        int i2 = code == null ? -1 : pv7.$EnumSwitchMapping$0[code.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                return;
            }
            rv.S("PlayInteract", "AutoPlayStart");
            y25 y25VarG = ((r25) playerContainerFragment.k()).r.g();
            if (y25VarG == null) {
                return;
            }
            dz7 dz7Var = y25VarG.c;
            dz7Var.r.v.setImageResource(R.drawable.icon_pause2);
            dz7Var.r.v.setContentDescription(ji1.o(R.string.description_episode_status_pause));
            return;
        }
        long extraValue = infoBean.getExtraValue();
        try {
            Context context = playerContainerFragment.getContext();
            context.getClass();
            if (!((CommonActivity) context).x) {
                rv.C("PlayInteract", "onProgress: no resume than pausePlay");
                playerContainerFragment.U("pause_on");
            }
            if (extraValue == playerContainerFragment.M()) {
                return;
            }
            playerContainerFragment.J().g.setValue(Long.valueOf(extraValue));
            InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
            long jM = playerContainerFragment.M();
            y25 y25VarG2 = interactPlayerControlView.g();
            if (y25VarG2 == null || interactPlayerControlView.d) {
                return;
            }
            y25VarG2.c.K.setProgress((int) (jM / 1000));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // io.bidmachine.NetworkConfigParams
    public String getFromNetworkParams(String str) {
        return (String) ((NetworkConfig) this.a).networkParams.get(str);
    }

    @Override // defpackage.m4b
    public void h(eya eyaVar) {
        eyaVar.c(((WindowManager) this.a).getDefaultDisplay());
    }

    @Override // defpackage.w4
    public boolean i(View view) {
        SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.a;
        if (!swipeDismissBehavior.w(view)) {
            return false;
        }
        WeakHashMap weakHashMap = d7b.a;
        boolean z = view.getLayoutDirection() == 1;
        int i2 = swipeDismissBehavior.e;
        view.offsetLeftAndRight((!(i2 == 0 && z) && (i2 != 1 || z)) ? view.getWidth() : -view.getWidth());
        view.setAlpha(0.0f);
        h9c h9cVar = swipeDismissBehavior.b;
        if (h9cVar != null) {
            h9cVar.C(view);
        }
        return true;
    }

    @Override // defpackage.t4b
    public void j(int i2) {
        InteractEntity interactEntity;
        PlayerContainerFragment playerContainerFragment = (PlayerContainerFragment) this.a;
        ai aiVar = playerContainerFragment.t;
        if (i2 == 1) {
            rv.S("PlayInteract", "onPlayStateChange=initialized sId=" + playerContainerFragment.J().X);
            playerContainerFragment.J().X = System.currentTimeMillis();
            playerContainerFragment.Z("begin", false);
            InteractEntity interactEntity2 = playerContainerFragment.J().s;
            if (interactEntity2 != null) {
                String t_book_id = interactEntity2.getT_book_id();
                String chapter_id = interactEntity2.getChapter_id();
                int serial_number = interactEntity2.getSerial_number();
                long j = playerContainerFragment.J().X;
                Integer numValueOf = Integer.valueOf(playerContainerFragment.L().c());
                ps7 ps7Var = playerContainerFragment.J().V;
                InteractClipEntity interactClipEntity = playerContainerFragment.J().t;
                String clip_id = interactClipEntity != null ? interactClipEntity.getClip_id() : null;
                InteractClipEntity interactClipEntity2 = playerContainerFragment.J().t;
                p57.s(t_book_id, chapter_id, serial_number, j, 4, numValueOf, 1, ps7Var, null, null, null, false, false, clip_id, interactClipEntity2 != null ? Long.valueOf(interactClipEntity2.getDuration()) : null, 7936);
                return;
            }
            return;
        }
        if (i2 == 3) {
            aiVar.removeMessages(1021);
            dv9.s(playerContainerFragment.J().X, "onPlayStateChange=playing,sId=", "PlayInteract");
            aiVar.removeMessages(1020);
            playerContainerFragment.j0(false);
            return;
        }
        if (i2 == 4) {
            dv9.s(playerContainerFragment.J().X, "onPlayStateChange=paused sId=", "PlayInteract");
            return;
        }
        if (i2 != 5) {
            return;
        }
        rv.S("PlayInteract", "onPlayStateChange=stopped sId=" + playerContainerFragment.J().X);
        if (playerContainerFragment.J().X > 0 && (interactEntity = playerContainerFragment.J().s) != null) {
            String t_book_id2 = interactEntity.getT_book_id();
            String chapter_id2 = interactEntity.getChapter_id();
            int serial_number2 = interactEntity.getSerial_number();
            long j2 = playerContainerFragment.J().X;
            InteractClipEntity interactClipEntity3 = playerContainerFragment.J().t;
            Long lValueOf = interactClipEntity3 != null ? Long.valueOf(interactClipEntity3.getDuration()) : null;
            Long lValueOf2 = Long.valueOf(((ej) playerContainerFragment.L()).k().getPlayedDuration());
            Long lValueOf3 = Long.valueOf(playerContainerFragment.M());
            ps7 ps7Var2 = playerContainerFragment.J().V;
            oq8 oq8Var = playerContainerFragment.p;
            InteractClipEntity interactClipEntity4 = playerContainerFragment.J().t;
            String clip_id2 = interactClipEntity4 != null ? interactClipEntity4.getClip_id() : null;
            InteractClipEntity interactClipEntity5 = playerContainerFragment.J().t;
            p57.q(t_book_id2, chapter_id2, serial_number2, j2, 4, 0, lValueOf, lValueOf2, lValueOf3, ps7Var2, oq8Var, null, null, null, null, 0, clip_id2, interactClipEntity5 != null ? Long.valueOf(interactClipEntity5.getDuration()) : null, 63520);
        }
        playerContainerFragment.J().X = 0L;
    }

    @Override // defpackage.ry6
    public void k(String str, List list) {
        list.getClass();
        str.getClass();
        TestDialogActivity testDialogActivity = (TestDialogActivity) this.a;
        int i2 = qy6.r;
        l55.w(testDialogActivity, str, list).show();
    }

    @Override // defpackage.t4b
    public void m(TextureView textureView, String str) {
        PlayerContainerFragment playerContainerFragment = (PlayerContainerFragment) this.a;
        int i2 = playerContainerFragment.j;
        c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(i2);
        if (c0VarFindViewHolderForLayoutPosition != null) {
            if (textureView != null) {
                ((y25) c0VarFindViewHolderForLayoutPosition).c.V.addView(textureView, new FrameLayout.LayoutParams(-1, -1, 17));
            }
            playerContainerFragment.J().L(i2);
        }
    }

    public HashMap n(List list) {
        ArrayList arrayList;
        NetworkConfig networkConfig = (NetworkConfig) this.a;
        Iterator it = list.iterator();
        HashMap map = null;
        while (it.hasNext()) {
            String str = (String) it.next();
            List list2 = (List) networkConfig.typedMediationConfigs.get(str);
            if (list2 != null) {
                arrayList = null;
                for (int i2 = 0; i2 < list2.size(); i2++) {
                    Map map2 = (Map) list2.get(i2);
                    Map mapPrepareTypedMediationConfig = map2 != null ? networkConfig.prepareTypedMediationConfig(map2) : null;
                    if (mapPrepareTypedMediationConfig != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(mapPrepareTypedMediationConfig);
                    }
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                if (map == null) {
                    map = new HashMap();
                }
                map.put(str, arrayList);
            }
        }
        return map;
    }

    public j5 o() {
        j5 j5Var = (j5) this.a;
        List list = j5Var.a;
        if (list == null) {
            j5Var.a = Collections.EMPTY_LIST;
        } else {
            j5Var.a = Collections.unmodifiableList(list);
        }
        j5 j5Var2 = (j5) this.a;
        List list2 = j5Var2.b;
        if (list2 == null) {
            j5Var2.b = Collections.EMPTY_LIST;
        } else {
            j5Var2.b = Collections.unmodifiableList(list2);
        }
        j5 j5Var3 = (j5) this.a;
        List list3 = j5Var3.c;
        if (list3 == null) {
            j5Var3.c = Collections.EMPTY_LIST;
        } else {
            j5Var3.c = Collections.unmodifiableList(list3);
        }
        j5 j5Var4 = (j5) this.a;
        List list4 = j5Var4.d;
        if (list4 == null) {
            j5Var4.d = Collections.EMPTY_LIST;
        } else {
            j5Var4.d = Collections.unmodifiableList(list4);
        }
        j5 j5Var5 = (j5) this.a;
        List list5 = j5Var5.e;
        if (list5 == null) {
            j5Var5.e = Collections.EMPTY_LIST;
        } else {
            j5Var5.e = Collections.unmodifiableList(list5);
        }
        j5 j5Var6 = (j5) this.a;
        this.a = null;
        return j5Var6;
    }

    @Override // io.bidmachine.NetworkConfigParams
    public EnumMap obtainNetworkMediationConfigs(AdsFormat... adsFormatArr) {
        if (adsFormatArr == null || adsFormatArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (AdsFormat adsFormat : adsFormatArr) {
            arrayList.add(adsFormat.getRemoteName());
        }
        HashMap mapN = n(arrayList);
        if (mapN == null) {
            return null;
        }
        EnumMap enumMap = new EnumMap(AdsFormat.class);
        for (Map.Entry entry : mapN.entrySet()) {
            AdsFormat adsFormatByRemoteName = AdsFormat.byRemoteName((String) entry.getKey());
            if (adsFormatByRemoteName != null) {
                enumMap.put(adsFormatByRemoteName, (List) entry.getValue());
            }
        }
        return enumMap;
    }

    @Override // io.bidmachine.NetworkConfigParams
    public Map obtainNetworkParams() {
        return new HashMap(((NetworkConfig) this.a).networkParams);
    }

    @Override // com.vungle.ads.BidTokenCallback
    public void onBidTokenCollected(String str) {
        ((SignalCallbacks) this.a).onSuccess(str);
    }

    @Override // com.vungle.ads.BidTokenCallback
    public void onBidTokenError(String str) {
        AdError adError = new AdError(108, "Liftoff Monetize returned an empty bid token.", VungleMediationAdapter.ERROR_DOMAIN);
        adError.toString();
        ((SignalCallbacks) this.a).onFailure(adError);
    }

    @Override // defpackage.t4b
    public void onClick() {
        InteractEntity interactEntity;
        PlayerContainerFragment playerContainerFragment = (PlayerContainerFragment) this.a;
        if (playerContainerFragment.J().r == null) {
            return;
        }
        if ((playerContainerFragment.Q() || !playerContainerFragment.P()) && ((interactEntity = playerContainerFragment.J().s) == null || !interactEntity.isComplete())) {
            return;
        }
        InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
        interactPlayerControlView.getClass();
        yn4.a(interactPlayerControlView, true, false, 6);
    }

    @Override // defpackage.t4b
    public void onCompletion() {
        InteractClipEntity interactClipEntity;
        rv.C("PlayInteract", "onCompletion");
        LiveEventBus.get("interact_play_completed").post("");
        PlayerContainerFragment playerContainerFragment = (PlayerContainerFragment) this.a;
        if (playerContainerFragment.j != playerContainerFragment.J().j.size() - 1 || (interactClipEntity = playerContainerFragment.J().t) == null || interactClipEntity.getIsLastClip() != 1) {
            if (((r25) playerContainerFragment.k()).t.getScrollState() != 0) {
                ((r25) playerContainerFragment.k()).r.k();
                js1.q(playerContainerFragment.j, "onCompletion pausePlay nextPosition=", "PlayInteract");
                return;
            }
            InteractClipEntity interactClipEntity2 = playerContainerFragment.J().t;
            if (interactClipEntity2 == null) {
                return;
            }
            if (interactClipEntity2.getIsLastClip() == 1) {
                InteractEntity interactEntity = playerContainerFragment.J().s;
                if (interactEntity != null) {
                    interactEntity.setComplete(true);
                }
                playerContainerFragment.j++;
                ((sx7) playerContainerFragment.l()).f4153h = "";
                rv.S("PlayInteract", "onCompletion ClipEntity nextPosition=" + playerContainerFragment.j);
                ps7 ps7Var = playerContainerFragment.J().V;
                ps7Var.getClass();
                ps7Var.f = System.currentTimeMillis();
                ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                return;
            }
            if (!x05.c(interactClipEntity2) || interactClipEntity2.getWait_time() != 0) {
                if (x05.b(interactClipEntity2)) {
                    ((r25) playerContainerFragment.k()).r.k();
                    playerContainerFragment.L().e();
                    js1.q(playerContainerFragment.j, "onCompletion isInteractClip nextPosition=", "PlayInteract");
                    return;
                }
                return;
            }
            InteractClipEntity interactClipEntity3 = playerContainerFragment.J().t;
            if (interactClipEntity3 != null && interactClipEntity3.getIs_option_next() == 1) {
                a.y(playerContainerFragment.J(), 0L, 6);
            }
            InteractClipEntity interactClipEntity4 = playerContainerFragment.J().t;
            if (interactClipEntity4 != null) {
                interactClipEntity4.setComplete(true);
            }
            ps7 ps7Var2 = playerContainerFragment.J().V;
            ps7Var2.getClass();
            ps7Var2.f = System.currentTimeMillis();
            PlayerContainerFragment.v(playerContainerFragment);
            playerContainerFragment.J().V.d("PlayerContainerFragment_jumpClipWithCondition");
            js1.q(playerContainerFragment.j, "onCompletion ClipEntityJump nextPosition=", "PlayInteract");
            return;
        }
        InteractEntity interactEntity2 = playerContainerFragment.J().s;
        if (interactEntity2 != null) {
            interactEntity2.setComplete(true);
        }
        playerContainerFragment.a0(playerContainerFragment.J().s, playerContainerFragment.J().t, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
        playerContainerFragment.m = true;
        g gVar = g.a;
        if (k.k.p(g.f0())) {
            LiveEventBus.get(EventBusConfigKt.EVENT_HALL_SHOW_APP_RATE_DIALOG).post("book_end");
        }
        playerContainerFragment.J().z();
        InteractPlayletEntity interactPlayletEntity = playerContainerFragment.J().r;
        if (interactPlayletEntity != null) {
            interactPlayletEntity.getBook_title();
        }
        InteractPlayletEntity interactPlayletEntity2 = playerContainerFragment.J().r;
        if (interactPlayletEntity2 != null) {
            interactPlayletEntity2.getBook_id();
        }
        InteractEntity interactEntity3 = playerContainerFragment.J().s;
        if (interactEntity3 != null) {
            interactEntity3.getChapter_id();
        }
        InteractEntity interactEntity4 = playerContainerFragment.J().s;
        if (interactEntity4 != null) {
            interactEntity4.getSerial_number();
        }
        if (((r25) playerContainerFragment.k()).s.getVisibility() == 0) {
            playerContainerFragment.J();
            RecommendBook curBook = ((r25) playerContainerFragment.k()).s.getCurBook();
            playerContainerFragment.J();
            playerContainerFragment.J();
            if (ji1.s(null)) {
                rea.k(ji1.p(R.string.recommend_toast, curBook.getBook_title()));
            }
            String strJ = ji1.j(1, Sdk.SDKError.Reason.CONFIG_NOT_FOUND_ERROR_VALUE, ((r25) playerContainerFragment.k()).s.getCurPosition() + 1);
            playerContainerFragment.J();
            playerContainerFragment.O(curBook, strJ, Sdk.SDKError.Reason.CONFIG_NOT_FOUND_ERROR_VALUE, null);
            playerContainerFragment.J();
            ((r25) playerContainerFragment.k()).s.setVisibility(8);
        } else {
            playerContainerFragment.J();
            playerContainerFragment.J();
            if (ji1.s(null)) {
                ((r25) playerContainerFragment.k()).r.n("other", false);
                InteractEntity interactEntity5 = playerContainerFragment.J().s;
                if (interactEntity5 != null) {
                    interactEntity5.setComplete(true);
                }
                playerContainerFragment.z(true, true);
            } else {
                playerContainerFragment.J();
                playerContainerFragment.J();
                playerContainerFragment.J();
                rea.k(ji1.p(R.string.recommend_toast, null));
            }
        }
        js1.q(playerContainerFragment.j, "onCompletion doFinishRecommend nextPosition=", "PlayInteract");
    }

    @Override // com.tapjoy.TJPlacementListener
    public void onContentDismiss(TJPlacement tJPlacement) {
        ((i) this.a).a();
    }

    @Override // com.tapjoy.TJPlacementListener
    public void onContentReady(TJPlacement tJPlacement) {
        Handler mainHandler;
        if (tJPlacement == null || !tJPlacement.isContentReady()) {
            return;
        }
        i iVar = (i) this.a;
        if (iVar.a || !iVar.b || (mainHandler = AppConfig.INSTANCE.getMainHandler()) == null) {
            return;
        }
        mainHandler.postDelayed(new zo6(tJPlacement, 18), 0L);
    }

    @Override // com.tapjoy.TJPlacementListener
    public void onContentShow(TJPlacement tJPlacement) {
        Handler mainHandler;
        i iVar = (i) this.a;
        xw5 xw5Var = iVar.f;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        pc7 pc7Var = iVar.d;
        if (pc7Var == null || (mainHandler = AppConfig.INSTANCE.getMainHandler()) == null) {
            return;
        }
        mainHandler.removeCallbacks(pc7Var);
    }

    @Override // defpackage.t4b
    public void onError(int i2, String str) {
        str.getClass();
        rv.C("PlayInteract", " onError  errorCode=" + i2 + "   errorMsg=" + str + "  ");
        PlayerContainerFragment playerContainerFragment = (PlayerContainerFragment) this.a;
        try {
            InteractEntity interactEntity = playerContainerFragment.J().s;
            if (interactEntity != null) {
                playerContainerFragment.J().V.k = i2;
                String book_id = interactEntity.getBook_id();
                String chapter_id = interactEntity.getChapter_id();
                int serial_number = interactEntity.getSerial_number();
                long j = playerContainerFragment.J().X;
                InteractClipEntity interactClipEntity = playerContainerFragment.J().t;
                Long lValueOf = interactClipEntity != null ? Long.valueOf(interactClipEntity.getDuration()) : null;
                String strValueOf = String.valueOf(i2);
                ps7 ps7Var = playerContainerFragment.J().V;
                fy7 fy7VarL = playerContainerFragment.L();
                InteractClipEntity interactClipEntity2 = playerContainerFragment.J().t;
                String clip_id = interactClipEntity2 != null ? interactClipEntity2.getClip_id() : null;
                InteractClipEntity interactClipEntity3 = playerContainerFragment.J().t;
                p57.u(book_id, chapter_id, serial_number, Long.valueOf(j), strValueOf, str, lValueOf, ps7Var, fy7VarL, clip_id, interactClipEntity3 != null ? Long.valueOf(interactClipEntity3.getDuration()) : null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.t4b
    public void onLoadingBegin() {
        PlayerContainerFragment playerContainerFragment = (PlayerContainerFragment) this.a;
        playerContainerFragment.J().V.b(playerContainerFragment.L().r);
        playerContainerFragment.J().V.p(playerContainerFragment.L().r);
        playerContainerFragment.j0(true);
        LiveEventBus.get("interact_play_pause").post("");
        js1.q(playerContainerFragment.L().r, "StartBuffer,rea=", "PlayInteract");
    }

    @Override // defpackage.t4b
    public void onLoadingEnd() {
        PlayerContainerFragment playerContainerFragment = (PlayerContainerFragment) this.a;
        playerContainerFragment.j0(false);
        LiveEventBus.get("interact_play_start").post("");
        playerContainerFragment.J().V.c();
        rv.S("PlayInteract", "EndBuffer");
    }

    @Override // com.cms.ad.sdk.api.OnPaidEventListener
    public void onPaidEvent(AdValue adValue) {
        adValue.getClass();
        AdFromChannel adFromChannel = c.a;
        c.a((NativeAd) this.a, adValue.getValueMicros());
    }

    @Override // defpackage.t4b
    public void onPrepared() {
        rv.S("PlayInteract", "onPrepared");
    }

    @Override // com.tapjoy.TJPlacementListener
    public void onRequestFailure(TJPlacement tJPlacement, TJError tJError) {
        i iVar = (i) this.a;
        if (iVar.a) {
            return;
        }
        iVar.b(tJPlacement != null ? tJPlacement.isContentReady() : false);
    }

    public boolean p(LinkedHashMap linkedHashMap, no5 no5Var, hm9 hm9Var, boolean z) {
        no5Var.getClass();
        es6 es6Var = (es6) this.a;
        int i2 = es6Var.c;
        if (i2 <= 0) {
            return false;
        }
        Object[] objArr = es6Var.a;
        int i3 = 0;
        boolean z2 = false;
        do {
            z2 = ((y57) objArr[i3]).p(linkedHashMap, no5Var, hm9Var, z) || z2;
            i3++;
        } while (i3 < i2);
        return z2;
    }

    public void q(hm9 hm9Var) {
        es6 es6Var = (es6) this.a;
        int i2 = es6Var.c;
        while (true) {
            i2--;
            if (-1 >= i2) {
                return;
            }
            if (((y57) es6Var.a[i2]).c.i()) {
                es6Var.m(i2);
            }
        }
    }

    public void r(j5 j5Var) {
        if (!j5Var.a.isEmpty()) {
            j5 j5Var2 = (j5) this.a;
            if (j5Var2.a == null) {
                j5Var2.a = new ArrayList();
            }
            ((j5) this.a).a.addAll(j5Var.a);
        }
        if (!j5Var.b.isEmpty()) {
            j5 j5Var3 = (j5) this.a;
            if (j5Var3.b == null) {
                j5Var3.b = new ArrayList();
            }
            ((j5) this.a).b.addAll(j5Var.b);
        }
        if (!j5Var.c.isEmpty()) {
            j5 j5Var4 = (j5) this.a;
            if (j5Var4.c == null) {
                j5Var4.c = new ArrayList();
            }
            ((j5) this.a).c.addAll(j5Var.c);
        }
        if (!j5Var.d.isEmpty()) {
            j5 j5Var5 = (j5) this.a;
            if (j5Var5.d == null) {
                j5Var5.d = new ArrayList();
            }
            ((j5) this.a).d.addAll(j5Var.d);
        }
        if (j5Var.e.isEmpty()) {
            return;
        }
        j5 j5Var6 = (j5) this.a;
        if (j5Var6.e == null) {
            j5Var6.e = new ArrayList();
        }
        ((j5) this.a).e.addAll(j5Var.e);
    }

    @Override // io.bidmachine.NetworkConfigParams
    public String removeFromNetworkParams(String str) {
        return (String) ((NetworkConfig) this.a).networkParams.remove(str);
    }

    public void s(Exception exc) {
        te6.c0("MediaCodecAudioRenderer", "Audio sink error", exc);
        j30 j30Var = ((ub6) this.a).D0;
        Handler handler = j30Var.a;
        if (handler != null) {
            handler.post(new g30(j30Var, exc, 1));
        }
    }

    public void t() {
        int i2 = 0;
        while (true) {
            es6 es6Var = (es6) this.a;
            if (i2 >= es6Var.c) {
                return;
            }
            y57 y57Var = (y57) es6Var.a[i2];
            if (y57Var.b.b) {
                i2++;
                y57Var.t();
            } else {
                es6Var.m(i2);
                y57Var.v();
            }
        }
    }

    public void u() {
        ((WebSettingsBoundaryInterface) this.a).setPaymentRequestEnabled(true);
    }

    @Override // defpackage.ud7
    public ktb w(View view, ktb ktbVar) {
        ScrimInsetsFrameLayout scrimInsetsFrameLayout = (ScrimInsetsFrameLayout) this.a;
        if (scrimInsetsFrameLayout.b == null) {
            scrimInsetsFrameLayout.b = new Rect();
        }
        Rect rect = scrimInsetsFrameLayout.b;
        int iB = ktbVar.b();
        itb itbVar = ktbVar.a;
        rect.set(iB, ktbVar.d(), ktbVar.c(), ktbVar.a());
        scrimInsetsFrameLayout.e(ktbVar);
        scrimInsetsFrameLayout.setWillNotDraw(itbVar.k().equals(wy4.e) || scrimInsetsFrameLayout.a == null);
        WeakHashMap weakHashMap = d7b.a;
        scrimInsetsFrameLayout.postInvalidateOnAnimation();
        return itbVar.c();
    }

    public du4(e36 e36Var, iza izaVar) {
        this.a = izaVar;
    }

    public /* synthetic */ du4(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.q0c
    public void a() {
        d dVar = (d) this.a;
        e.g(dVar.a);
        e.j(dVar.b);
    }

    @Override // defpackage.m4b
    public void l() {
    }

    @Override // com.tapjoy.TJPlacementListener
    public void onRequestSuccess(TJPlacement tJPlacement) {
    }

    @Override // com.tapjoy.TJPlacementListener
    public void onClick(TJPlacement tJPlacement) {
    }

    @Override // com.tapjoy.TJPlacementListener
    public void onPurchaseRequest(TJPlacement tJPlacement, TJActionRequest tJActionRequest, String str) {
    }

    @Override // io.bidmachine.NetworkConfigParams
    public Map obtainNetworkMediationConfigs(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        return n(Arrays.asList(strArr));
    }

    @Override // defpackage.ry6
    public void onError(String str) {
        jl5.t("NegativeFeedBackTipsManager.prepareResources() error = ", str, "DiscoverFirstChannelFragment");
    }

    @Override // com.tapjoy.TJPlacementListener
    public void onRewardRequest(TJPlacement tJPlacement, TJActionRequest tJActionRequest, String str, int i2) {
    }
}
