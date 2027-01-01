package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.Handler;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.q;
import coil.memory.MemoryCache$Key;
import com.airbnb.lottie.LottieAnimationView;
import com.explorestack.protobuf.p;
import com.explorestack.protobuf.w3;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment;
import com.newleaf.app.android.victor.common.vote.v2.c;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryBookListFragmentV2;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingBookFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSecondChannelFragment;
import com.newleaf.app.android.victor.library.fragment.HistoryNewFragment;
import com.newleaf.app.android.victor.library.viewmodel.a;
import com.newleaf.app.android.victor.view.DeleteHistoryView;
import com.unity3d.services.core.fid.Constants;
import io.bidmachine.AdRequest;
import io.bidmachine.AdResponse;
import io.bidmachine.media3.common.ParserException;
import java.io.IOException;
import java.net.CookieHandler;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Internal;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class h9c implements ab0, bv, zp4, fs4, rz0, ud7, yga, f79, ln0, kz9, oq4, ch3, zq5, wr1 {
    public static h9c c;
    public static final p64 d = new p64(1);
    public final /* synthetic */ int a;
    public Object b;

    public h9c(int i2) {
        dj6 dj6Var;
        this.a = i2;
        switch (i2) {
            case 4:
                Choreographer choreographer = Choreographer.getInstance();
                choreographer.getClass();
                this.b = choreographer;
                break;
            case 10:
                this.b = new zg0(4);
                break;
            case 20:
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
                setNewSetFromMap.getClass();
                this.b = setNewSetFromMap;
                break;
            default:
                try {
                    int i3 = p.a;
                    dj6Var = (dj6) p.class.getDeclaredMethod(Constants.GET_INSTANCE, null).invoke(null, null);
                } catch (Exception unused) {
                    dj6Var = d;
                }
                dj6[] dj6VarArr = {p64.b, dj6Var};
                d56 d56Var = new d56();
                d56Var.a = dj6VarArr;
                Charset charset = w3.a;
                this.b = d56Var;
                break;
        }
    }

    public static synchronized h9c G(Context context) {
        h9c h9cVar;
        Context applicationContext = context.getApplicationContext();
        synchronized (h9c.class) {
            h9cVar = c;
            if (h9cVar == null) {
                h9cVar = new h9c(applicationContext);
                c = h9cVar;
            }
        }
        return h9cVar;
        return h9cVar;
    }

    public String A(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (str.length() > 0) {
                string = TextUtils.isEmpty(string) ? str : ((Resources) this.b).getString(R.string.exo_item_list, string, str);
            }
        }
        return string;
    }

    public void B(Exception exc) {
        hw6.X("MediaCodecAudioRenderer", "Audio sink error", exc);
        k30 k30Var = ((vb6) this.b).F0;
        Handler handler = k30Var.a;
        if (handler != null) {
            handler.post(new h30(k30Var, exc, 7));
        }
    }

    public void C(View view) {
        if (view.getParent() != null) {
            view.setVisibility(8);
        }
        ((mh0) this.b).a(0);
    }

    @Override // defpackage.f79
    public boolean D(View view) {
        int i2 = this.a;
        view.getClass();
        return false;
    }

    public void E(String str) {
        if (str != null) {
            this.b = str;
        } else {
            j2b.o("Null content");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0071, code lost:
    
        if (r6 >= 26) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0076, code lost:
    
        if (r6 >= 34) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int F(io.bidmachine.media3.common.b r6) {
        /*
            r5 = this;
            java.lang.String r5 = r6.n
            r0 = 0
            if (r5 == 0) goto L82
            boolean r5 = defpackage.rk6.m(r5)
            if (r5 != 0) goto Ld
            goto L82
        Ld:
            java.lang.String r5 = r6.n
            int r6 = defpackage.jya.a
            r5.getClass()
            int r1 = r5.hashCode()
            r2 = 4
            r3 = 1
            r4 = -1
            switch(r1) {
                case -1487656890: goto L61;
                case -1487464693: goto L56;
                case -1487464690: goto L4b;
                case -1487394660: goto L40;
                case -1487018032: goto L35;
                case -879272239: goto L2a;
                case -879258763: goto L1f;
                default: goto L1e;
            }
        L1e:
            goto L6b
        L1f:
            java.lang.String r1 = "image/png"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L28
            goto L6b
        L28:
            r4 = 6
            goto L6b
        L2a:
            java.lang.String r1 = "image/bmp"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L33
            goto L6b
        L33:
            r4 = 5
            goto L6b
        L35:
            java.lang.String r1 = "image/webp"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L3e
            goto L6b
        L3e:
            r4 = r2
            goto L6b
        L40:
            java.lang.String r1 = "image/jpeg"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L49
            goto L6b
        L49:
            r4 = 3
            goto L6b
        L4b:
            java.lang.String r1 = "image/heif"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L54
            goto L6b
        L54:
            r4 = 2
            goto L6b
        L56:
            java.lang.String r1 = "image/heic"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L5f
            goto L6b
        L5f:
            r4 = r3
            goto L6b
        L61:
            java.lang.String r1 = "image/avif"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L6a
            goto L6b
        L6a:
            r4 = r0
        L6b:
            switch(r4) {
                case 0: goto L74;
                case 1: goto L6f;
                case 2: goto L6f;
                case 3: goto L78;
                case 4: goto L78;
                case 5: goto L78;
                case 6: goto L78;
                default: goto L6e;
            }
        L6e:
            goto L7d
        L6f:
            r5 = 26
            if (r6 < r5) goto L7d
            goto L78
        L74:
            r5 = 34
            if (r6 < r5) goto L7d
        L78:
            int r5 = defpackage.tg0.a(r2, r0, r0, r0)
            return r5
        L7d:
            int r5 = defpackage.tg0.a(r3, r0, r0, r0)
            return r5
        L82:
            int r5 = defpackage.tg0.a(r0, r0, r0, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h9c.F(io.bidmachine.media3.common.b):int");
    }

    public synchronized void H() {
        uw9 uw9Var = (uw9) this.b;
        ReentrantLock reentrantLock = uw9Var.a;
        reentrantLock.lock();
        try {
            uw9Var.b.edit().clear().apply();
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // defpackage.oq4
    public ConstraintLayout L() {
        DiscoverFirstChannelFragment discoverFirstChannelFragmentW = ((EpisodeVoteChannelFragment) this.b).w();
        if (discoverFirstChannelFragmentW != null) {
            return discoverFirstChannelFragmentW.M();
        }
        return null;
    }

    @Override // defpackage.zq5
    public void a() {
        HistoryNewFragment historyNewFragment = (HistoryNewFragment) this.b;
        DeleteHistoryView deleteHistoryView = historyNewFragment.g;
        if (deleteHistoryView != null) {
            deleteHistoryView.r();
        }
        mr6 mr6Var = ((a) historyNewFragment.l()).f2116h;
        Boolean bool = Boolean.FALSE;
        mr6Var.setValue(bool);
        View view = ((e04) historyNewFragment.k()).t;
        view.getClass();
        view.setVisibility(8);
        LiveEventBus.get(EventBusConfigKt.EVENT_IS_EDIT_STYLE).post(bool);
        q adapter = ((e04) historyNewFragment.k()).r.getAdapter();
        if (adapter != null) {
            adapter.notifyItemRangeChanged(0, ((a) historyNewFragment.l()).g.size());
        }
        if (((a) historyNewFragment.l()).f2117i.isEmpty()) {
            return;
        }
        ((a) historyNewFragment.l()).l();
    }

    @Override // defpackage.oq4
    public View c() {
        DiscoverFirstChannelFragment discoverFirstChannelFragmentW = ((EpisodeVoteChannelFragment) this.b).w();
        if (discoverFirstChannelFragmentW != null) {
            return discoverFirstChannelFragmentW.P();
        }
        return null;
    }

    @Override // defpackage.tw8
    public void d(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        bitmap.getClass();
        ((Set) this.b).remove(bitmap);
        bitmap.recycle();
    }

    @Override // defpackage.oq4
    public void e() {
        String voteId;
        String bookId;
        EpisodeVoteChannelFragment episodeVoteChannelFragment = (EpisodeVoteChannelFragment) this.b;
        if (((c) episodeVoteChannelFragment.l()).I) {
            ((oz3) episodeVoteChannelFragment.k()).z.b();
            return;
        }
        RefreshScene refreshScene = episodeVoteChannelFragment.f2020i ? RefreshScene.CLICK_TAB : RefreshScene.DROP_DOWN;
        episodeVoteChannelFragment.f2020i = false;
        Arguments arguments = ((c) episodeVoteChannelFragment.l()).f1943i;
        if (arguments != null && arguments.getIsHall()) {
            ((c) episodeVoteChannelFragment.l()).k(refreshScene, false);
            return;
        }
        c cVar = (c) episodeVoteChannelFragment.l();
        Arguments arguments2 = ((c) episodeVoteChannelFragment.l()).f1943i;
        String str = "";
        if (arguments2 == null || (voteId = arguments2.getVoteId()) == null) {
            voteId = "";
        }
        Arguments arguments3 = ((c) episodeVoteChannelFragment.l()).f1943i;
        if (arguments3 != null && (bookId = arguments3.getBookId()) != null) {
            str = bookId;
        }
        Arguments arguments4 = ((c) episodeVoteChannelFragment.l()).f1943i;
        int needVotePage = arguments4 != null ? arguments4.getNeedVotePage() : 0;
        Arguments arguments5 = ((c) episodeVoteChannelFragment.l()).f1943i;
        cVar.m(needVotePage, arguments5 != null ? arguments5.getPageType() : 1, voteId, str);
    }

    @Override // defpackage.oq4
    public boolean f() {
        EpisodeVoteChannelFragment episodeVoteChannelFragment = (EpisodeVoteChannelFragment) this.b;
        if (((oz3) episodeVoteChannelFragment.k()).A.getScrollY() <= 0) {
            q adapter = ((oz3) episodeVoteChannelFragment.k()).M.getAdapter();
            if ((adapter != null ? adapter.getItemCount() : 0) > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.oq4
    public LottieAnimationView g() {
        DiscoverFirstChannelFragment discoverFirstChannelFragmentW = ((EpisodeVoteChannelFragment) this.b).w();
        if (discoverFirstChannelFragmentW != null) {
            return discoverFirstChannelFragmentW.D();
        }
        return null;
    }

    @Override // defpackage.w28
    public Object get(int i2) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, (int) Math.ceil(((double) i2) / 2.0d), Bitmap.Config.RGB_565);
        bitmapCreateBitmap.getClass();
        ((Set) this.b).add(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    @Override // defpackage.ch3
    public int getHeight() {
        return ((ExtendedFloatingActionButton) this.b).getCollapsedSize();
    }

    @Override // defpackage.ch3
    public ViewGroup.LayoutParams getLayoutParams() {
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) this.b;
        return new ViewGroup.LayoutParams(extendedFloatingActionButton.getCollapsedSize(), extendedFloatingActionButton.getCollapsedSize());
    }

    @Override // defpackage.ch3
    public int getPaddingEnd() {
        return ((ExtendedFloatingActionButton) this.b).getCollapsedPadding();
    }

    @Override // defpackage.ch3
    public int getPaddingStart() {
        return ((ExtendedFloatingActionButton) this.b).getCollapsedPadding();
    }

    @Override // defpackage.ch3
    public int getWidth() {
        return ((ExtendedFloatingActionButton) this.b).getCollapsedSize();
    }

    @Override // defpackage.kz9
    public void h(MemoryCache$Key memoryCache$Key, Bitmap bitmap, Map map) {
        ((m10) this.b).x(memoryCache$Key, bitmap, map, x20.o(bitmap));
    }

    @Override // defpackage.wr1
    public List i(vm4 vm4Var) {
        vm4Var.getClass();
        try {
            Map<String, List<String>> map = ((CookieHandler) this.b).get(vm4Var.l(), b.d());
            map.getClass();
            ArrayList arrayList = null;
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if ("Cookie".equalsIgnoreCase(key) || "Cookie2".equalsIgnoreCase(key)) {
                    value.getClass();
                    if (value.isEmpty()) {
                        continue;
                    } else {
                        for (String str : value) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            str.getClass();
                            ArrayList arrayList2 = new ArrayList();
                            int length = str.length();
                            int i2 = 0;
                            while (i2 < length) {
                                int iDelimiterOffset = Util.delimiterOffset(str, ";,", i2, length);
                                int iDelimiterOffset2 = Util.delimiterOffset(str, '=', i2, iDelimiterOffset);
                                String strTrimSubstring = Util.trimSubstring(str, i2, iDelimiterOffset2);
                                if (!d.y(strTrimSubstring, "$", false)) {
                                    String strTrimSubstring2 = iDelimiterOffset2 < iDelimiterOffset ? Util.trimSubstring(str, iDelimiterOffset2 + 1, iDelimiterOffset) : "";
                                    if (d.y(strTrimSubstring2, "\"", false) && d.o(strTrimSubstring2, "\"", false)) {
                                        strTrimSubstring2 = jl5.d(1, 1, strTrimSubstring2);
                                    }
                                    String str2 = strTrimSubstring2;
                                    if (!Intrinsics.b(StringsKt.x0(strTrimSubstring).toString(), strTrimSubstring)) {
                                        zg0.p("name is not trimmed");
                                        return null;
                                    }
                                    if (!Intrinsics.b(StringsKt.x0(str2).toString(), str2)) {
                                        zg0.p("value is not trimmed");
                                        return null;
                                    }
                                    String str3 = vm4Var.d;
                                    str3.getClass();
                                    String canonicalHost = HostnamesKt.toCanonicalHost(str3);
                                    if (canonicalHost == null) {
                                        zg0.p("unexpected domain: ".concat(str3));
                                        return null;
                                    }
                                    arrayList2.add(new vr1(strTrimSubstring, str2, 253402300799999L, canonicalHost, "/", false, false, false, false));
                                }
                                i2 = iDelimiterOffset + 1;
                            }
                            arrayList.addAll(arrayList2);
                        }
                    }
                }
            }
            if (arrayList == null) {
                return EmptyList.INSTANCE;
            }
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            listUnmodifiableList.getClass();
            return listUnmodifiableList;
        } catch (IOException e) {
            Platform platform = Platform.INSTANCE.get();
            StringBuilder sb = new StringBuilder("Loading cookies failed for ");
            vm4 vm4VarK = vm4Var.k("/...");
            vm4VarK.getClass();
            sb.append(vm4VarK);
            platform.log(sb.toString(), 5, e);
            return EmptyList.INSTANCE;
        }
    }

    @Override // defpackage.ab0
    public void k(eb0 eb0Var) {
        ((AdRequest) this.b).processApiRequestFail(eb0Var);
    }

    @Override // defpackage.ab0
    public void l(AdResponse adResponse) {
        ((AdRequest) this.b).processApiRequestSuccess(adResponse);
    }

    @Override // defpackage.wr1
    public void n(vm4 vm4Var, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Internal.cookieToString((vr1) it.next(), true));
        }
        try {
            ((CookieHandler) this.b).put(vm4Var.l(), t76.c(new Pair("Set-Cookie", arrayList)));
        } catch (IOException e) {
            Platform platform = Platform.INSTANCE.get();
            StringBuilder sb = new StringBuilder("Saving cookies failed for ");
            vm4 vm4VarK = vm4Var.k("/...");
            vm4VarK.getClass();
            sb.append(vm4VarK);
            platform.log(sb.toString(), 5, e);
        }
    }

    @Override // defpackage.rz0
    public void o(Typeface typeface) {
        com.google.android.material.internal.b bVar = (com.google.android.material.internal.b) this.b;
        if (bVar.m(typeface)) {
            bVar.i(false);
        }
    }

    @Override // defpackage.zp4
    public void onRenderingStart() {
        je0 je0Var = (je0) this.b;
        rf5 rf5Var = je0Var.d;
        if (rf5Var != null) {
            ImageView imageView = rf5Var.s;
            imageView.getClass();
            imageView.setVisibility(8);
        }
        je0Var.b();
    }

    @Override // defpackage.f79
    public boolean p(View view) {
        boolean zCanScrollVertically;
        int i2 = this.a;
        view.getClass();
        switch (i2) {
            case 17:
                zCanScrollVertically = ((uz3) ((DiscoverCategoryBookListFragmentV2) this.b).k()).r.canScrollVertically(1);
                break;
            default:
                zCanScrollVertically = ((lz3) ((DiscoverFilterRankingBookFragment) this.b).k()).r.canScrollVertically(1);
                break;
        }
        return !zCanScrollVertically;
    }

    @Override // defpackage.oq4
    public FrameLayout q() {
        DiscoverSecondChannelFragment discoverSecondChannelFragmentZ = ((EpisodeVoteChannelFragment) this.b).z();
        if (discoverSecondChannelFragmentZ != null) {
            return discoverSecondChannelFragmentZ.H();
        }
        return null;
    }

    @Override // defpackage.kz9
    public pg6 s(MemoryCache$Key memoryCache$Key) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:130:0x029a  */
    /* JADX WARN: Multi-variable type inference failed */
    public void t(int i2, int i3, di3 di3Var) throws ParserException {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        long j;
        int i10;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        int i14;
        t96 t96Var = (t96) this.b;
        oza ozaVar = t96Var.b;
        SparseArray sparseArray = t96Var.c;
        gl7 gl7Var = t96Var.k;
        gl7 gl7Var2 = t96Var.f4184i;
        int i15 = 1;
        int i16 = 0;
        if (i2 != 161 && i2 != 163) {
            if (i2 == 165) {
                if (t96Var.J != 2) {
                    return;
                }
                r96 r96Var = (r96) sparseArray.get(t96Var.P);
                int i17 = t96Var.S;
                gl7 gl7Var3 = t96Var.p;
                if (i17 != 4 || !"V_VP9".equals(r96Var.c)) {
                    di3Var.skipFully(i3);
                    return;
                } else {
                    gl7Var3.C(i3);
                    di3Var.readFully(gl7Var3.a, 0, i3);
                    return;
                }
            }
            if (i2 == 16877) {
                t96Var.f(i2);
                r96 r96Var2 = t96Var.x;
                int i18 = r96Var2.f4022h;
                if (i18 != 1685485123 && i18 != 1685480259) {
                    di3Var.skipFully(i3);
                    return;
                }
                byte[] bArr = new byte[i3];
                r96Var2.P = bArr;
                di3Var.readFully(bArr, 0, i3);
                return;
            }
            if (i2 == 16981) {
                t96Var.f(i2);
                byte[] bArr2 = new byte[i3];
                t96Var.x.j = bArr2;
                di3Var.readFully(bArr2, 0, i3);
                return;
            }
            if (i2 == 18402) {
                byte[] bArr3 = new byte[i3];
                di3Var.readFully(bArr3, 0, i3);
                t96Var.f(i2);
                t96Var.x.k = new aha(1, bArr3, 0, 0);
                return;
            }
            if (i2 == 21419) {
                Arrays.fill(gl7Var.a, (byte) 0);
                di3Var.readFully(gl7Var.a, 4 - i3, i3);
                gl7Var.F(0);
                t96Var.z = (int) gl7Var.v();
                return;
            }
            if (i2 == 25506) {
                t96Var.f(i2);
                byte[] bArr4 = new byte[i3];
                t96Var.x.l = bArr4;
                di3Var.readFully(bArr4, 0, i3);
                return;
            }
            if (i2 != 30322) {
                throw ParserException.createForMalformedContainer("Unexpected id: " + i2, null);
            }
            t96Var.f(i2);
            byte[] bArr5 = new byte[i3];
            t96Var.x.x = bArr5;
            di3Var.readFully(bArr5, 0, i3);
            return;
        }
        int i19 = 8;
        if (t96Var.J == 0) {
            t96Var.P = (int) ozaVar.c(di3Var, false, true, 8);
            t96Var.Q = ozaVar.c;
            t96Var.L = C.TIME_UNSET;
            t96Var.J = 1;
            gl7Var2.C(0);
        }
        r96 r96Var3 = (r96) sparseArray.get(t96Var.P);
        if (r96Var3 == null) {
            di3Var.skipFully(i3 - t96Var.Q);
            t96Var.J = 0;
            return;
        }
        r96Var3.Z.getClass();
        if (t96Var.J == 1) {
            t96Var.i(di3Var, 3);
            int i20 = (gl7Var2.a[2] & 6) >> 1;
            if (i20 == 0) {
                t96Var.N = 1;
                int[] iArr2 = t96Var.O;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length * 2, 1)];
                }
                t96Var.O = iArr2;
                iArr2[0] = (i3 - t96Var.Q) - 3;
            } else {
                t96Var.i(di3Var, 4);
                int i21 = (gl7Var2.a[3] & 255) + 1;
                t96Var.N = i21;
                int[] iArr3 = t96Var.O;
                if (iArr3 == null) {
                    iArr3 = new int[i21];
                    i5 = 4;
                } else {
                    i5 = 4;
                    if (iArr3.length < i21) {
                        iArr3 = new int[Math.max(iArr3.length * 2, i21)];
                    }
                }
                t96Var.O = iArr3;
                if (i20 == 2) {
                    int i22 = (i3 - t96Var.Q) - 4;
                    int i23 = t96Var.N;
                    Arrays.fill(iArr3, 0, i23, i22 / i23);
                } else {
                    if (i20 == 1) {
                        int i24 = 0;
                        int i25 = 0;
                        int i26 = i5;
                        while (true) {
                            i11 = t96Var.N - 1;
                            iArr = t96Var.O;
                            if (i24 >= i11) {
                                break;
                            }
                            iArr[i24] = 0;
                            while (true) {
                                i12 = i26 + 1;
                                t96Var.i(di3Var, i12);
                                int i27 = gl7Var2.a[i26] & 255;
                                int[] iArr4 = t96Var.O;
                                i13 = iArr4[i24] + i27;
                                iArr4[i24] = i13;
                                if (i27 != 255) {
                                    break;
                                } else {
                                    i26 = i12;
                                }
                            }
                            i25 += i13;
                            i24++;
                            i26 = i12;
                        }
                        iArr[i11] = ((i3 - t96Var.Q) - i26) - i25;
                    } else {
                        if (i20 != 3) {
                            throw ParserException.createForMalformedContainer("Unexpected lacing value: " + i20, null);
                        }
                        int i28 = 0;
                        int i29 = 0;
                        int i30 = i5;
                        while (true) {
                            int i31 = t96Var.N - i15;
                            int[] iArr5 = t96Var.O;
                            if (i28 >= i31) {
                                i4 = i15;
                                i6 = i16;
                                iArr5[i31] = ((i3 - t96Var.Q) - i30) - i29;
                                break;
                            }
                            iArr5[i28] = i16;
                            int i32 = i30 + 1;
                            t96Var.i(di3Var, i32);
                            if (gl7Var2.a[i30] == 0) {
                                throw ParserException.createForMalformedContainer("No valid varint length mask found", null);
                            }
                            int i33 = i16;
                            while (true) {
                                if (i33 >= i19) {
                                    i7 = i19;
                                    i8 = i15;
                                    i9 = i16;
                                    j = 0;
                                    i10 = i32;
                                    break;
                                }
                                i7 = i19;
                                int i34 = i15 << (7 - i33);
                                i8 = i15;
                                if ((gl7Var2.a[i30] & i34) != 0) {
                                    i10 = i32 + i33;
                                    t96Var.i(di3Var, i10);
                                    i9 = i16;
                                    j = (~i34) & gl7Var2.a[i30] & 255;
                                    while (i32 < i10) {
                                        j = (j << i7) | ((long) (gl7Var2.a[i32] & 255));
                                        i32++;
                                    }
                                    if (i28 <= 0) {
                                        break;
                                    }
                                    j -= (1 << ((i33 * 7) + 6)) - 1;
                                    break;
                                }
                                i33++;
                                i15 = i8;
                                i19 = i7;
                            }
                            if (j < -2147483648L || j > 2147483647L) {
                                throw ParserException.createForMalformedContainer("EBML lacing sample size out of range.", null);
                            }
                            int i35 = (int) j;
                            int[] iArr6 = t96Var.O;
                            if (i28 != 0) {
                                i35 += iArr6[i28 - 1];
                            }
                            iArr6[i28] = i35;
                            i29 += i35;
                            i28++;
                            i30 = i10;
                            i15 = i8;
                            i19 = i7;
                            i16 = i9;
                        }
                    }
                    byte[] bArr6 = gl7Var2.a;
                    t96Var.K = t96Var.k((bArr6[i4] & 255) | (bArr6[i6] << 8)) + t96Var.E;
                    if (r96Var3.e != 2 || (i2 == 163 && (gl7Var2.a[2] & 128) == 128)) {
                        i14 = i4;
                    } else {
                        i14 = i6;
                    }
                    t96Var.R = i14;
                    t96Var.J = 2;
                    t96Var.M = i6;
                }
            }
            i4 = 1;
            i6 = 0;
            byte[] bArr7 = gl7Var2.a;
            t96Var.K = t96Var.k((bArr7[i4] & 255) | (bArr7[i6] << 8)) + t96Var.E;
            if (r96Var3.e != 2) {
                i14 = i4;
            } else {
                i14 = i4;
            }
            t96Var.R = i14;
            t96Var.J = 2;
            t96Var.M = i6;
        } else {
            i4 = 1;
        }
        if (i2 == 163) {
            while (true) {
                int i36 = t96Var.M;
                if (i36 >= t96Var.N) {
                    t96Var.J = 0;
                    return;
                }
                t96Var.g(r96Var3, ((long) ((t96Var.M * r96Var3.f) / 1000)) + t96Var.K, t96Var.R, t96Var.l(di3Var, r96Var3, t96Var.O[i36], false), 0);
                t96Var.M++;
            }
        } else {
            while (true) {
                int i37 = t96Var.M;
                if (i37 >= t96Var.N) {
                    return;
                }
                int[] iArr7 = t96Var.O;
                boolean z = i4;
                iArr7[i37] = t96Var.l(di3Var, r96Var3, iArr7[i37], z);
                t96Var.M += z ? 1 : 0;
            }
        }
    }

    public i80 u() {
        String str = (String) this.b;
        if (str != null) {
            return new i80(str);
        }
        j2b.h("Missing required properties: content");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0034  */
    public String v(io.bidmachine.media3.common.b bVar) {
        String displayName;
        String str = bVar.d;
        String str2 = bVar.b;
        if (TextUtils.isEmpty(str) || C.LANGUAGE_UNDETERMINED.equals(str)) {
            displayName = "";
        } else {
            Locale localeForLanguageTag = Locale.forLanguageTag(str);
            Locale locale = jya.a >= 24 ? Locale.getDefault(Locale.Category.DISPLAY) : Locale.getDefault();
            displayName = localeForLanguageTag.getDisplayName(locale);
            if (TextUtils.isEmpty(displayName)) {
                displayName = "";
            } else {
                try {
                    int iOffsetByCodePoints = displayName.offsetByCodePoints(0, 1);
                    displayName = displayName.substring(0, iOffsetByCodePoints).toUpperCase(locale) + displayName.substring(iOffsetByCodePoints);
                } catch (IndexOutOfBoundsException unused) {
                }
            }
        }
        String strA = A(displayName, x(bVar));
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        return str2;
    }

    @Override // defpackage.ud7
    public ktb w(View view, ktb ktbVar) {
        itb itbVar = ktbVar.a;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.b;
        if (!Objects.equals(coordinatorLayout.m, ktbVar)) {
            coordinatorLayout.m = ktbVar;
            boolean z = ktbVar.d() > 0;
            coordinatorLayout.n = z;
            coordinatorLayout.setWillNotDraw(!z && coordinatorLayout.getBackground() == null);
            if (!itbVar.n()) {
                int childCount = coordinatorLayout.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = coordinatorLayout.getChildAt(i2);
                    WeakHashMap weakHashMap = d7b.a;
                    if (childAt.getFitsSystemWindows() && ((androidx.coordinatorlayout.widget.c) childAt.getLayoutParams()).a != null && itbVar.n()) {
                        break;
                    }
                }
            }
            coordinatorLayout.requestLayout();
        }
        return ktbVar;
    }

    public String x(io.bidmachine.media3.common.b bVar) {
        Resources resources = (Resources) this.b;
        int i2 = bVar.f;
        int i3 = bVar.f;
        String string = (i2 & 2) != 0 ? resources.getString(R.string.exo_track_role_alternate) : "";
        if ((i3 & 4) != 0) {
            string = A(string, resources.getString(R.string.exo_track_role_supplementary));
        }
        if ((i3 & 8) != 0) {
            string = A(string, resources.getString(R.string.exo_track_role_commentary));
        }
        return (i3 & 1088) != 0 ? A(string, resources.getString(R.string.exo_track_role_closed_captions)) : string;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    public String y(io.bidmachine.media3.common.b bVar) {
        String strV;
        String string;
        Resources resources = (Resources) this.b;
        String str = bVar.n;
        int i2 = bVar.j;
        int i3 = bVar.D;
        int i4 = bVar.v;
        int i5 = bVar.u;
        String str2 = bVar.k;
        int i6 = rk6.i(str);
        if (i6 == -1) {
            if (rk6.j(str2) != null) {
                i6 = 2;
            } else if (rk6.b(str2) != null) {
                i6 = 1;
            } else if (i5 != -1 || i4 != -1) {
                i6 = 2;
            } else if (i3 == -1 && bVar.E == -1) {
                i6 = -1;
            } else {
                i6 = 1;
            }
        }
        if (i6 == 2) {
            strV = A(x(bVar), (i5 == -1 || i4 == -1) ? "" : resources.getString(R.string.exo_track_resolution, Integer.valueOf(i5), Integer.valueOf(i4)), i2 != -1 ? resources.getString(R.string.exo_track_bitrate, Float.valueOf(i2 / 1000000.0f)) : "");
        } else if (i6 == 1) {
            String strV2 = v(bVar);
            if (i3 == -1 || i3 < 1) {
                string = "";
            } else if (i3 == 1) {
                string = resources.getString(R.string.exo_track_mono);
            } else if (i3 == 2) {
                string = resources.getString(R.string.exo_track_stereo);
            } else if (i3 == 6 || i3 == 7) {
                string = resources.getString(R.string.exo_track_surround_5_point_1);
            } else {
                string = i3 != 8 ? resources.getString(R.string.exo_track_surround) : resources.getString(R.string.exo_track_surround_7_point_1);
            }
            strV = A(strV2, string, i2 != -1 ? resources.getString(R.string.exo_track_bitrate, Float.valueOf(i2 / 1000000.0f)) : "");
        } else {
            strV = v(bVar);
        }
        if (strV.length() != 0) {
            return strV;
        }
        String str3 = bVar.d;
        return (str3 == null || str3.trim().isEmpty()) ? resources.getString(R.string.exo_track_unknown) : resources.getString(R.string.exo_track_unknown_name, str3);
    }

    public void z(int i2, long j) throws ParserException {
        t96 t96Var = (t96) this.b;
        if (i2 == 20529) {
            if (j == 0) {
                return;
            }
            throw ParserException.createForMalformedContainer("ContentEncodingOrder " + j + " not supported", null);
        }
        if (i2 == 20530) {
            if (j == 1) {
                return;
            }
            throw ParserException.createForMalformedContainer("ContentEncodingScope " + j + " not supported", null);
        }
        switch (i2) {
            case MRAID_JS_WRITE_FAILED_VALUE:
                t96Var.f(i2);
                t96Var.x.e = (int) j;
                return;
            case 136:
                t96Var.f(i2);
                t96Var.x.X = j == 1;
                return;
            case 155:
                t96Var.L = t96Var.k(j);
                return;
            case 159:
                t96Var.f(i2);
                t96Var.x.Q = (int) j;
                return;
            case 176:
                t96Var.f(i2);
                t96Var.x.n = (int) j;
                return;
            case 179:
                t96Var.a(i2);
                t96Var.F.a(t96Var.k(j));
                return;
            case 186:
                t96Var.f(i2);
                t96Var.x.o = (int) j;
                return;
            case 215:
                t96Var.f(i2);
                t96Var.x.d = (int) j;
                return;
            case 231:
                t96Var.E = t96Var.k(j);
                return;
            case 238:
                t96Var.S = (int) j;
                return;
            case 241:
                if (t96Var.H) {
                    return;
                }
                t96Var.a(i2);
                t96Var.G.a(j);
                t96Var.H = true;
                return;
            case 251:
                t96Var.T = true;
                return;
            case 16871:
                t96Var.f(i2);
                t96Var.x.f4022h = (int) j;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                throw ParserException.createForMalformedContainer("ContentCompAlgo " + j + " not supported", null);
            case 17029:
                if (j < 1 || j > 2) {
                    throw ParserException.createForMalformedContainer("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                throw ParserException.createForMalformedContainer("EBMLReadVersion " + j + " not supported", null);
            case 18401:
                if (j == 5) {
                    return;
                }
                throw ParserException.createForMalformedContainer("ContentEncAlgo " + j + " not supported", null);
            case 18408:
                if (j == 1) {
                    return;
                }
                throw ParserException.createForMalformedContainer("AESSettingsCipherMode " + j + " not supported", null);
            case 21420:
                t96Var.A = j + t96Var.s;
                return;
            case 21432:
                int i3 = (int) j;
                t96Var.f(i2);
                if (i3 == 0) {
                    t96Var.x.y = 0;
                    return;
                }
                if (i3 == 1) {
                    t96Var.x.y = 2;
                    return;
                } else if (i3 == 3) {
                    t96Var.x.y = 1;
                    return;
                } else {
                    if (i3 != 15) {
                        return;
                    }
                    t96Var.x.y = 3;
                    return;
                }
            case 21680:
                t96Var.f(i2);
                t96Var.x.q = (int) j;
                return;
            case 21682:
                t96Var.f(i2);
                t96Var.x.s = (int) j;
                return;
            case 21690:
                t96Var.f(i2);
                t96Var.x.r = (int) j;
                return;
            case 21930:
                t96Var.f(i2);
                t96Var.x.W = j == 1;
                return;
            case 21938:
                t96Var.f(i2);
                r96 r96Var = t96Var.x;
                r96Var.z = true;
                r96Var.p = (int) j;
                return;
            case 21998:
                t96Var.f(i2);
                t96Var.x.g = (int) j;
                return;
            case 22186:
                t96Var.f(i2);
                t96Var.x.T = j;
                return;
            case 22203:
                t96Var.f(i2);
                t96Var.x.U = j;
                return;
            case 25188:
                t96Var.f(i2);
                t96Var.x.R = (int) j;
                return;
            case 30114:
                t96Var.U = j;
                return;
            case 30321:
                t96Var.f(i2);
                int i4 = (int) j;
                if (i4 == 0) {
                    t96Var.x.t = 0;
                    return;
                }
                if (i4 == 1) {
                    t96Var.x.t = 1;
                    return;
                } else if (i4 == 2) {
                    t96Var.x.t = 2;
                    return;
                } else {
                    if (i4 != 3) {
                        return;
                    }
                    t96Var.x.t = 3;
                    return;
                }
            case 2352003:
                t96Var.f(i2);
                t96Var.x.f = (int) j;
                return;
            case 2807729:
                t96Var.t = j;
                return;
            default:
                switch (i2) {
                    case 21945:
                        t96Var.f(i2);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            t96Var.x.C = 2;
                            return;
                        } else {
                            if (i5 != 2) {
                                return;
                            }
                            t96Var.x.C = 1;
                            return;
                        }
                    case 21946:
                        t96Var.f(i2);
                        int iG = pd1.g((int) j);
                        if (iG != -1) {
                            t96Var.x.B = iG;
                            return;
                        }
                        return;
                    case 21947:
                        t96Var.f(i2);
                        t96Var.x.z = true;
                        int iF = pd1.f((int) j);
                        if (iF != -1) {
                            t96Var.x.A = iF;
                            return;
                        }
                        return;
                    case 21948:
                        t96Var.f(i2);
                        t96Var.x.D = (int) j;
                        return;
                    case 21949:
                        t96Var.f(i2);
                        t96Var.x.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    @Override // defpackage.kz9
    public void b(int i2) {
    }

    public void j(int i2) {
    }

    public void m(int i2) {
    }

    public void r(int i2, float f) {
    }

    public /* synthetic */ h9c(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    public h9c(Context context) {
        String strD;
        this.a = 0;
        uw9 uw9VarA = uw9.a(context);
        this.b = uw9VarA;
        uw9VarA.b();
        String strD2 = uw9VarA.d("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(strD2) || (strD = uw9VarA.d(uw9.g("googleSignInOptions", strD2))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.zab(strD);
        } catch (JSONException unused) {
        }
    }

    public h9c(CookieHandler cookieHandler) {
        this.a = 26;
        cookieHandler.getClass();
        this.b = cookieHandler;
    }

    public h9c(Resources resources) {
        this.a = 16;
        resources.getClass();
        this.b = resources;
    }

    public /* synthetic */ h9c(int i2, boolean z) {
        this.a = i2;
    }
}
