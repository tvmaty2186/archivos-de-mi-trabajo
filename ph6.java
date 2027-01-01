package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.ui.node.LayoutNode$LayoutState;
import androidx.compose.ui.node.e;
import androidx.recyclerview.widget.q;
import com.cms.ad.sdk.api.reward.EarnedRewardCallback;
import com.cms.ad.sdk.api.reward.RewardItem;
import com.facebook.hermes.intl.IPlatformDateTimeFormatter$DateStyle;
import com.facebook.hermes.intl.IPlatformDateTimeFormatter$TimeStyle;
import com.facebook.hermes.intl.JSRangeErrorException;
import com.google.ads.interactivemedia.v3.api.player.ContentProgressProvider;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.google.common.collect.ImmutableMap;
import com.google.common.reflect.c;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.dialog.g;
import com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountInfo;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.NewHistoryViewAllFragment;
import com.newleaf.app.android.victor.library.viewmodel.a;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.view.NewDeleteHistoryView;
import com.newleaf.app.android.victor.view.floatview.SubscribeLimitTimeDiscountFloatView;
import com.opensource.svgaplayer.d;
import com.vungle.ads.nativead.NativeVideoListener;
import io.bidmachine.nativead.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ph6 implements w39, b27, w29, ContentProgressProvider, r9b, qv8, EarnedRewardCallback, ee0, zq5, fh6, hwa, mo, NativeVideoListener {
    public final /* synthetic */ int a;
    public Object b;

    public ph6(int i2) {
        this.a = i2;
        switch (i2) {
            case 7:
                this.b = new es6(new e[16]);
                break;
            case 12:
                this.b = ConcurrentHashMap.newKeySet();
                break;
            case 18:
                this.b = new oya(16);
                break;
            case 21:
                this.b = new b8a();
                break;
            case 24:
                this.b = ImmutableMap.of();
                break;
            default:
                this.b = new u0c();
                break;
        }
    }

    public static void g(e eVar) {
        es6 es6Var;
        int i2;
        int i3 = 0;
        if (eVar.f146i == LayoutNode$LayoutState.Idle && !eVar.P && !eVar.O && eVar.t && (es6Var = eVar.L) != null && (i2 = es6Var.c) > 0) {
            Object[] objArr = es6Var.a;
            int i4 = 0;
            do {
                Pair pair = (Pair) objArr[i4];
                ((ie7) pair.getSecond()).x((no5) pair.getFirst());
                i4++;
            } while (i4 < i2);
        }
        eVar.M = false;
        es6 es6VarL = eVar.l();
        int i5 = es6VarL.c;
        if (i5 > 0) {
            Object[] objArr2 = es6VarL.a;
            do {
                g((e) objArr2[i3]);
                i3++;
            } while (i3 < i5);
        }
    }

    public static void h(StringBuilder sb, char[] cArr, char c) {
        for (int i2 = 0; i2 < sb.length(); i2++) {
            for (char c2 : cArr) {
                if (sb.charAt(i2) == c2) {
                    sb.setCharAt(i2, c);
                    break;
                }
            }
        }
    }

    public static int n(IPlatformDateTimeFormatter$DateStyle iPlatformDateTimeFormatter$DateStyle) throws JSRangeErrorException {
        int i2 = bs7.a[iPlatformDateTimeFormatter$DateStyle.ordinal()];
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 1;
        }
        if (i2 == 3) {
            return 2;
        }
        if (i2 == 4) {
            return 3;
        }
        throw new JSRangeErrorException("Invalid DateStyle: " + iPlatformDateTimeFormatter$DateStyle.toString());
    }

    public static int o(IPlatformDateTimeFormatter$TimeStyle iPlatformDateTimeFormatter$TimeStyle) throws JSRangeErrorException {
        int i2 = bs7.b[iPlatformDateTimeFormatter$TimeStyle.ordinal()];
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 1;
        }
        if (i2 == 3) {
            return 2;
        }
        if (i2 == 4) {
            return 3;
        }
        throw new JSRangeErrorException("Invalid DateStyle: " + iPlatformDateTimeFormatter$TimeStyle.toString());
    }

    @Override // defpackage.b27
    public void D() {
        Context context;
        y17 y17Var = ((NewDeleteHistoryView) this.b).t;
        if (y17Var != null) {
            NewHistoryViewAllFragment newHistoryViewAllFragment = (NewHistoryViewAllFragment) ((iy4) y17Var).a;
            if (((a) newHistoryViewAllFragment.l()).f2117i.isEmpty() || (context = newHistoryViewAllFragment.getContext()) == null) {
                return;
            }
            new w17(context, new h63(25, context, newHistoryViewAllFragment)).show();
        }
    }

    @Override // defpackage.w39
    public void P(t78 t78Var) {
        switch (this.a) {
            case 2:
                ((uq4) this.b).a();
                break;
            default:
                b bVar = (b) this.b;
                if (t78Var.a) {
                    bVar.getAdProcessCallback().processClickVerified(t78Var.b, null);
                }
                b.e(bVar);
                break;
        }
    }

    @Override // defpackage.zq5
    public void a() {
        ((ar5) this.b).dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.b27
    public void c(boolean z) {
        y17 y17Var = ((NewDeleteHistoryView) this.b).t;
        if (y17Var != null) {
            NewHistoryViewAllFragment newHistoryViewAllFragment = (NewHistoryViewAllFragment) ((iy4) y17Var).a;
            ((a) newHistoryViewAllFragment.l()).o = z;
            ((a) newHistoryViewAllFragment.l()).f2117i.clear();
            ObservableArrayList observableArrayList = ((a) newHistoryViewAllFragment.l()).g;
            int size = observableArrayList.size();
            int i2 = 0;
            while (i2 < size) {
                T t = observableArrayList.get(i2);
                i2++;
                if (t instanceof LibraryBookBean) {
                    ((LibraryBookBean) t).setCheck(z);
                    if (z) {
                        ((a) newHistoryViewAllFragment.l()).f2117i.add(t);
                    }
                }
            }
            newHistoryViewAllFragment.y();
            q adapter = ((z04) newHistoryViewAllFragment.k()).r.getAdapter();
            if (adapter != null) {
                adapter.notifyItemRangeChanged(0, ((a) newHistoryViewAllFragment.l()).g.size());
            }
        }
    }

    public void e(Iterable iterable) {
        iterable.getClass();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            ((ConcurrentHashMap.KeySetView) this.b).remove(Integer.valueOf(((Number) it.next()).intValue()));
        }
    }

    public jn8 f() {
        aw2 aw2VarC;
        h20 h20Var = (h20) this.b;
        coil.disk.a aVar = (coil.disk.a) h20Var.d;
        synchronized (aVar) {
            h20Var.c(true);
            aw2VarC = aVar.c(((zv2) h20Var.b).a);
        }
        if (aw2VarC != null) {
            return new jn8(aw2VarC);
        }
        return null;
    }

    @Override // defpackage.mo
    public iq3 get(int i2) {
        return (androidx.compose.animation.core.b) this.b;
    }

    @Override // defpackage.hwa
    public FileChannel getChannel() {
        return new FileInputStream((File) this.b).getChannel();
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.ContentProgressProvider
    public VideoProgressUpdate getContentProgress() {
        PlayerContainerView2 playerContainerView2 = (PlayerContainerView2) this.b;
        EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
        long duration = episodeEntity != null ? episodeEntity.getDuration() : 0L;
        if (duration > 0) {
            return new VideoProgressUpdate(playerContainerView2.getVideoPositionTime(), duration);
        }
        VideoProgressUpdate videoProgressUpdate = VideoProgressUpdate.VIDEO_TIME_NOT_READY;
        videoProgressUpdate.getClass();
        return videoProgressUpdate;
    }

    public Type i(TypeVariable typeVariable, ima imaVar) {
        Type type = (Type) ((ImmutableMap) this.b).get(new jma(typeVariable));
        if (type != null) {
            return new com.google.common.reflect.a(imaVar).b(type);
        }
        Type[] bounds = typeVariable.getBounds();
        if (bounds.length != 0) {
            Type[] typeArrC = new com.google.common.reflect.a(imaVar).c(bounds);
            if (!lna.a || !Arrays.equals(bounds, typeArrC)) {
                return c.e(typeVariable.getGenericDeclaration(), typeVariable.getName(), typeArrC);
            }
        }
        return typeVariable;
    }

    public void j(Serializable serializable, Object obj) {
        try {
            ((Field) this.b).set(serializable, obj);
        } catch (IllegalAccessException e) {
            zg0.o(e);
        }
    }

    public void k() {
        if (((b8a) this.b).i()) {
            return;
        }
        j2b.h("Cannot cancel a completed task.");
    }

    public void l(Exception exc) {
        b8a b8aVar = (b8a) this.b;
        synchronized (b8aVar.a) {
            if (b8aVar.b) {
                j2b.h("Cannot set the error on a completed task.");
                return;
            }
            b8aVar.b = true;
            b8aVar.e = exc;
            b8aVar.a.notifyAll();
            b8aVar.h();
        }
    }

    public void m(Object obj) {
        if (((b8a) this.b).j(obj)) {
            return;
        }
        j2b.h("Cannot set the result of a completed task.");
    }

    @Override // defpackage.ee0
    public void onClick(View view) {
        view.getClass();
        SubscribeLimitTimeDiscountFloatView subscribeLimitTimeDiscountFloatView = (SubscribeLimitTimeDiscountFloatView) this.b;
        SubscribeLimitTimeDiscountFloatView.n(subscribeLimitTimeDiscountFloatView, "click");
        Function1<VipLimitTimeDiscountInfo, Unit> viewClick = subscribeLimitTimeDiscountFloatView.getViewClick();
        if (viewClick != null) {
            viewClick.invoke(subscribeLimitTimeDiscountFloatView.B);
        }
    }

    @Override // com.cms.ad.sdk.api.reward.EarnedRewardCallback
    public void onEarnedReward(RewardItem rewardItem) {
        rewardItem.getClass();
        uc ucVar = (uc) this.b;
        if (ucVar != null) {
            ucVar.onUserEarnedReward(new p19(rewardItem));
        }
    }

    @Override // defpackage.w29
    public void onError() {
        ((g) this.b).dismiss();
    }

    @Override // com.vungle.ads.nativead.NativeVideoListener
    public void onVideoEnd() {
        ((ykb) this.b).b.onVideoComplete();
    }

    @Override // com.vungle.ads.nativead.NativeVideoListener
    public void onVideoMute() {
        ((ykb) this.b).b.onVideoMute();
    }

    @Override // com.vungle.ads.nativead.NativeVideoListener
    public void onVideoPause() {
        ((ykb) this.b).b.onVideoPause();
    }

    @Override // com.vungle.ads.nativead.NativeVideoListener
    public void onVideoPlay() {
        ((ykb) this.b).b.onVideoPlay();
    }

    @Override // com.vungle.ads.nativead.NativeVideoListener
    public void onVideoUnmute() {
        ((ykb) this.b).b.onVideoUnmute();
    }

    @Override // defpackage.w29
    public void s(d dVar) {
        dVar.getClass();
        g gVar = (g) this.b;
        WeakReference weakReference = g.q;
        gVar.s().t.setVisibility(0);
        gVar.s().t.setImageDrawable(new t29(dVar));
        gVar.s().t.d();
    }

    public String toString() {
        switch (this.a) {
            case 15:
                return super.toString() + "{fragment=" + ((nv8) this.b) + "}";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.fh6
    public void v(hh6 hh6Var) {
        Toolbar toolbar = (Toolbar) this.b;
        androidx.appcompat.widget.b bVar = toolbar.a.t;
        if (bVar == null || !bVar.m()) {
            Iterator it = toolbar.G.b.iterator();
            while (it.hasNext()) {
                ((k04) ((di6) it.next())).a.t(hh6Var);
            }
        }
        gb6 gb6Var = toolbar.O;
        if (gb6Var != null) {
            gb6Var.v(hh6Var);
        }
    }

    @Override // defpackage.fh6
    public boolean w(hh6 hh6Var, MenuItem menuItem) {
        return false;
    }

    public /* synthetic */ ph6(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    public ph6(ViewGroup viewGroup) {
        this.a = 27;
        this.b = viewGroup.getOverlay();
    }

    public ph6(String str, byte[] bArr) {
        this.a = 8;
        str.getClass();
        bArr.getClass();
        this.b = bArr;
    }

    public ph6(Field field) {
        this.a = 17;
        this.b = field;
        field.setAccessible(true);
    }

    public ph6(float f) {
        this.a = 26;
        this.b = new androidx.compose.animation.core.b(f, 0.01f);
    }
}
