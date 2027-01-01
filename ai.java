package defpackage;

import android.content.DialogInterface;
import android.media.MediaCodec;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.media.MediaBrowserServiceCompat;
import androidx.preference.PreferenceFragmentCompat;
import androidx.recyclerview.widget.c0;
import com.facebook.internal.a1;
import com.newleaf.app.android.victor.bean.LotteryPopupConfig;
import com.newleaf.app.android.victor.dialog.web.CheckInWebDialog;
import com.newleaf.app.android.victor.dialog.web.ChristmasWebDialog;
import com.newleaf.app.android.victor.dialog.web.ComebackWebDialog;
import com.newleaf.app.android.victor.dialog.web.IAPGiftWebDialog;
import com.newleaf.app.android.victor.dialog.web.LotteryWebDialog;
import com.newleaf.app.android.victor.dialog.web.VoteRewardWebDialog;
import com.newleaf.app.android.victor.dialog.web.WebCustomDialog;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment;
import com.newleaf.app.android.victor.interackPlayer.InteractPlayerActivity;
import com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.a;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.newleaf.app.android.victor.player.view.h;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ai extends Handler {
    public final /* synthetic */ int a;
    public Object b;

    public ai(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
        this.a = 11;
        this.b = new fo4(mediaBrowserServiceCompat);
    }

    public void a(Runnable runnable) {
        if (Thread.currentThread() == getLooper().getThread()) {
            runnable.run();
        } else {
            post(runnable);
        }
    }

    /* JADX WARN: Code duplicated, block: B:184:0x0707  */
    /* JADX WARN: Code duplicated, block: B:192:0x0712 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:247:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:255:0x07c0 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:283:0x07b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:0x070a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        f10 f10Var;
        ArrayDeque arrayDeque;
        g10 g10Var;
        ArrayDeque arrayDeque2;
        int i2 = 1;
        f10 f10Var2 = null;
        g10Var = null;
        g10Var = null;
        g10 g10Var2 = null;
        f10Var2 = null;
        f10Var2 = null;
        f10Var2 = null;
        f10Var2 = null;
        f10Var2 = null;
        int i3 = 3;
        int i4 = 0;
        switch (this.a) {
            case 0:
                int i5 = message.what;
                if (i5 == -3 || i5 == -2 || i5 == -1) {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) ((WeakReference) this.b).get(), message.what);
                    return;
                } else {
                    if (i5 != 1) {
                        return;
                    }
                    ((DialogInterface) message.obj).dismiss();
                    return;
                }
            case 1:
                h10 h10Var = (h10) this.b;
                int i6 = message.what;
                if (i6 != 1) {
                    if (i6 == 2) {
                        f10Var = (f10) message.obj;
                        int i7 = f10Var.a;
                        MediaCodec.CryptoInfo cryptoInfo = f10Var.c;
                        long j = f10Var.d;
                        int i8 = f10Var.e;
                        try {
                            synchronized (h10.f2902h) {
                                try {
                                    h10Var.a.queueSecureInputBuffer(i7, 0, cryptoInfo, j, i8);
                                } catch (Throwable th) {
                                    throw th;
                                }
                                break;
                            }
                        } catch (RuntimeException e) {
                            AtomicReference atomicReference = h10Var.d;
                            while (!atomicReference.compareAndSet(null, e) && atomicReference.get() == null) {
                            }
                        }
                    } else if (i6 == 3) {
                        h10Var.e.c();
                    } else if (i6 != 4) {
                        AtomicReference atomicReference2 = h10Var.d;
                        IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i6));
                        while (!atomicReference2.compareAndSet(null, illegalStateException) && atomicReference2.get() == null) {
                        }
                    } else {
                        try {
                            h10Var.a.setParameters((Bundle) message.obj);
                            break;
                        } catch (RuntimeException e2) {
                            AtomicReference atomicReference3 = h10Var.d;
                            while (!atomicReference3.compareAndSet(null, e2) && atomicReference3.get() == null) {
                            }
                        }
                    }
                    if (f10Var2 != null) {
                        arrayDeque = h10.g;
                        synchronized (arrayDeque) {
                            arrayDeque.add(f10Var2);
                            break;
                        }
                        return;
                    }
                    return;
                }
                f10Var = (f10) message.obj;
                try {
                    h10Var.a.queueInputBuffer(f10Var.a, 0, f10Var.b, f10Var.d, f10Var.e);
                    break;
                } catch (RuntimeException e3) {
                    AtomicReference atomicReference4 = h10Var.d;
                    while (!atomicReference4.compareAndSet(null, e3) && atomicReference4.get() == null) {
                    }
                }
                f10Var2 = f10Var;
                if (f10Var2 != null) {
                    arrayDeque = h10.g;
                    synchronized (arrayDeque) {
                        arrayDeque.add(f10Var2);
                        return;
                    }
                }
                return;
            case 2:
                i10 i10Var = (i10) this.b;
                i10Var.getClass();
                int i9 = message.what;
                if (i9 != 0) {
                    if (i9 == 1) {
                        g10Var = (g10) message.obj;
                        int i10 = g10Var.a;
                        MediaCodec.CryptoInfo cryptoInfo2 = g10Var.c;
                        long j2 = g10Var.d;
                        int i11 = g10Var.e;
                        try {
                            synchronized (i10.f2982h) {
                                try {
                                    i10Var.a.queueSecureInputBuffer(i10, 0, cryptoInfo2, j2, i11);
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                                break;
                            }
                        } catch (RuntimeException e4) {
                            AtomicReference atomicReference5 = i10Var.d;
                            while (!atomicReference5.compareAndSet(null, e4) && atomicReference5.get() == null) {
                            }
                        }
                    } else if (i9 != 2) {
                        AtomicReference atomicReference6 = i10Var.d;
                        IllegalStateException illegalStateException2 = new IllegalStateException(String.valueOf(i9));
                        while (!atomicReference6.compareAndSet(null, illegalStateException2) && atomicReference6.get() == null) {
                        }
                    } else {
                        i10Var.e.c();
                    }
                    if (g10Var2 != null) {
                        arrayDeque2 = i10.g;
                        synchronized (arrayDeque2) {
                            arrayDeque2.add(g10Var2);
                            break;
                        }
                        return;
                    }
                    return;
                }
                g10Var = (g10) message.obj;
                try {
                    i10Var.a.queueInputBuffer(g10Var.a, 0, g10Var.b, g10Var.d, g10Var.e);
                    break;
                } catch (RuntimeException e5) {
                    AtomicReference atomicReference7 = i10Var.d;
                    while (!atomicReference7.compareAndSet(null, e5) && atomicReference7.get() == null) {
                    }
                }
                g10Var2 = g10Var;
                if (g10Var2 != null) {
                    arrayDeque2 = i10.g;
                    synchronized (arrayDeque2) {
                        arrayDeque2.add(g10Var2);
                        return;
                    }
                }
                return;
            case 3:
                CheckInWebDialog checkInWebDialog = (CheckInWebDialog) this.b;
                message.getClass();
                switch (message.what) {
                    case 91:
                        ((fj2) checkInWebDialog.o()).q.setVisibility(0);
                        ((fj2) checkInWebDialog.o()).s.setVisibility(8);
                        ((fj2) checkInWebDialog.o()).r.setVisibility(8);
                        ViewGroup.LayoutParams layoutParams = ((fj2) checkInWebDialog.o()).q.getLayoutParams();
                        layoutParams.getClass();
                        ((FrameLayout.LayoutParams) layoutParams).topMargin = (z69.h() - z69.a(128.0f)) / 2;
                        sendEmptyMessageDelayed(92, 2500L);
                        return;
                    case 92:
                        ((fj2) checkInWebDialog.o()).q.setVisibility(0);
                        ((fj2) checkInWebDialog.o()).s.setVisibility(0);
                        ((fj2) checkInWebDialog.o()).r.setVisibility(0);
                        return;
                    case 93:
                        zy5.a.f("WebView", "render timeout,dismiss web dialog");
                        ((fj2) checkInWebDialog.o()).q.setVisibility(8);
                        checkInWebDialog.H();
                        return;
                    default:
                        return;
                }
            case 4:
                ChristmasWebDialog christmasWebDialog = (ChristmasWebDialog) this.b;
                message.getClass();
                switch (message.what) {
                    case 91:
                        ((jj2) christmasWebDialog.o()).q.setVisibility(0);
                        ((jj2) christmasWebDialog.o()).s.setVisibility(8);
                        ((jj2) christmasWebDialog.o()).r.setVisibility(8);
                        ViewGroup.LayoutParams layoutParams2 = ((jj2) christmasWebDialog.o()).q.getLayoutParams();
                        layoutParams2.getClass();
                        ((FrameLayout.LayoutParams) layoutParams2).topMargin = (z69.h() - z69.a(128.0f)) / 2;
                        sendEmptyMessageDelayed(92, 2500L);
                        return;
                    case 92:
                        ((jj2) christmasWebDialog.o()).q.setVisibility(0);
                        ((jj2) christmasWebDialog.o()).s.setVisibility(0);
                        ((jj2) christmasWebDialog.o()).r.setVisibility(0);
                        return;
                    case 93:
                        zy5.a.f("WebView", "render timeout,dismiss web dialog");
                        ((jj2) christmasWebDialog.o()).q.setVisibility(8);
                        christmasWebDialog.H();
                        return;
                    default:
                        return;
                }
            case 5:
                ComebackWebDialog comebackWebDialog = (ComebackWebDialog) this.b;
                message.getClass();
                int i12 = message.what;
                if (i12 != 91) {
                    if (i12 != 92) {
                        return;
                    }
                    ((y0a) comebackWebDialog.o()).q.setVisibility(0);
                    ((y0a) comebackWebDialog.o()).s.setVisibility(0);
                    ((y0a) comebackWebDialog.o()).r.setVisibility(0);
                    return;
                }
                ((y0a) comebackWebDialog.o()).q.setVisibility(0);
                ((y0a) comebackWebDialog.o()).s.setVisibility(8);
                ((y0a) comebackWebDialog.o()).r.setVisibility(8);
                ViewGroup.LayoutParams layoutParams3 = ((y0a) comebackWebDialog.o()).q.getLayoutParams();
                layoutParams3.getClass();
                ((FrameLayout.LayoutParams) layoutParams3).topMargin = (z69.h() - z69.a(128.0f)) / 2;
                sendEmptyMessageDelayed(92, 2500L);
                Function0 function0 = comebackWebDialog.v;
                if (function0 == null) {
                    return;
                }
                comebackWebDialog.v = null;
                function0.invoke();
                return;
            case 6:
                message.getClass();
                int i13 = message.what;
                EpisodePlayerActivity episodePlayerActivity = (EpisodePlayerActivity) this.b;
                int i14 = episodePlayerActivity.F;
                if (i13 == i14) {
                    ((h) episodePlayerActivity.D()).v0();
                    sendEmptyMessageDelayed(i14, 30000L);
                    return;
                }
                return;
            case 7:
                message.getClass();
                if (message.what == 100) {
                    ((ForYouNewFragment) this.b).z(false);
                    return;
                }
                return;
            case 8:
                IAPGiftWebDialog iAPGiftWebDialog = (IAPGiftWebDialog) this.b;
                message.getClass();
                int i15 = message.what;
                if (i15 != 91) {
                    if (i15 != 92) {
                        return;
                    }
                    ((y0a) iAPGiftWebDialog.o()).q.setVisibility(0);
                    ((y0a) iAPGiftWebDialog.o()).s.setVisibility(0);
                    ((y0a) iAPGiftWebDialog.o()).r.setVisibility(0);
                    return;
                }
                ((y0a) iAPGiftWebDialog.o()).q.setVisibility(0);
                ((y0a) iAPGiftWebDialog.o()).s.setVisibility(8);
                ((y0a) iAPGiftWebDialog.o()).r.setVisibility(8);
                ViewGroup.LayoutParams layoutParams4 = ((y0a) iAPGiftWebDialog.o()).q.getLayoutParams();
                layoutParams4.getClass();
                ((FrameLayout.LayoutParams) layoutParams4).topMargin = (z69.h() - z69.a(128.0f)) / 2;
                sendEmptyMessageDelayed(92, 2500L);
                nr nrVar = iAPGiftWebDialog.m;
                if (nrVar == null) {
                    return;
                }
                iAPGiftWebDialog.m = null;
                nrVar.invoke();
                return;
            case 9:
                message.getClass();
                int i16 = message.what;
                InteractPlayerActivity interactPlayerActivity = (InteractPlayerActivity) this.b;
                int i17 = interactPlayerActivity.F;
                if (i16 == i17) {
                    ((a) interactPlayerActivity.D()).z();
                    sendEmptyMessageDelayed(i17, 30000L);
                    return;
                }
                return;
            case 10:
                LotteryWebDialog lotteryWebDialog = (LotteryWebDialog) this.b;
                message.getClass();
                switch (message.what) {
                    case 91:
                        ((fj2) lotteryWebDialog.o()).q.setVisibility(0);
                        ((fj2) lotteryWebDialog.o()).s.setVisibility(8);
                        ((fj2) lotteryWebDialog.o()).r.setVisibility(8);
                        ViewGroup.LayoutParams layoutParams5 = ((fj2) lotteryWebDialog.o()).q.getLayoutParams();
                        layoutParams5.getClass();
                        ((FrameLayout.LayoutParams) layoutParams5).topMargin = (z69.h() - z69.a(128.0f)) / 2;
                        sendEmptyMessageDelayed(92, 2500L);
                        return;
                    case 92:
                        ((fj2) lotteryWebDialog.o()).q.setVisibility(0);
                        ((fj2) lotteryWebDialog.o()).s.setVisibility(0);
                        ((fj2) lotteryWebDialog.o()).r.setVisibility(0);
                        return;
                    case 93:
                        LotteryPopupConfig lotteryPopupConfig = lotteryWebDialog.g;
                        rv.C("LotteryWebDialog", "stage=render_timeout,configId=" + (lotteryPopupConfig != null ? lotteryPopupConfig.getConfig_id() : null));
                        ((fj2) lotteryWebDialog.o()).q.setVisibility(8);
                        lotteryWebDialog.H();
                        return;
                    default:
                        return;
                }
            case 11:
                fo4 fo4Var = (fo4) this.b;
                Bundle data = message.getData();
                switch (message.what) {
                    case 1:
                        Bundle bundle = data.getBundle("data_root_hints");
                        te6.f0(bundle);
                        String string = data.getString("data_package_name");
                        int i18 = data.getInt("data_calling_pid");
                        int i19 = data.getInt("data_calling_uid");
                        si5 si5Var = new si5(message.replyTo, i3);
                        MediaBrowserServiceCompat mediaBrowserServiceCompat = (MediaBrowserServiceCompat) fo4Var.a;
                        if (string != null) {
                            String[] packagesForUid = mediaBrowserServiceCompat.getPackageManager().getPackagesForUid(i19);
                            int length = packagesForUid.length;
                            while (true) {
                                if (i4 >= length) {
                                    break;
                                }
                                if (packagesForUid[i4].equals(string)) {
                                    mediaBrowserServiceCompat.d.a(new hb6(fo4Var, si5Var, string, i18, i19, bundle));
                                    return;
                                } else {
                                    i4++;
                                    string = string;
                                    fo4Var = fo4Var;
                                }
                            }
                        }
                        zg0.p(jl5.f(i19, "Package/uid mismatch: uid=", " package=", string));
                        return;
                    case 2:
                        ((MediaBrowserServiceCompat) fo4Var.a).d.a(new ib6(fo4Var, new si5(message.replyTo, i3), i4));
                        return;
                    case 3:
                        Bundle bundle2 = data.getBundle("data_options");
                        te6.f0(bundle2);
                        ((MediaBrowserServiceCompat) fo4Var.a).d.a(new ns4((Object) fo4Var, (Object) new si5(message.replyTo, i3), data.getString("data_media_item_id"), (Object) data.getBinder("data_callback_token"), (Object) bundle2, 1));
                        return;
                    case 4:
                        ((MediaBrowserServiceCompat) fo4Var.a).d.a(new t01(fo4Var, new si5(message.replyTo, i3), data.getString("data_media_item_id"), data.getBinder("data_callback_token"), 3));
                        return;
                    case 5:
                        String string2 = data.getString("data_media_item_id");
                        ResultReceiver resultReceiver = (ResultReceiver) data.getParcelable("data_result_receiver");
                        si5 si5Var2 = new si5(message.replyTo, i3);
                        fo4Var.getClass();
                        if (TextUtils.isEmpty(string2) || resultReceiver == null) {
                            return;
                        }
                        ((MediaBrowserServiceCompat) fo4Var.a).d.a(new jb6(fo4Var, si5Var2, string2, resultReceiver));
                        return;
                    case 6:
                        Bundle bundle3 = data.getBundle("data_root_hints");
                        te6.f0(bundle3);
                        ((MediaBrowserServiceCompat) fo4Var.a).d.a(new hb6(fo4Var, new si5(message.replyTo, i3), data.getInt("data_calling_uid"), data.getString("data_package_name"), data.getInt("data_calling_pid"), bundle3));
                        return;
                    case 7:
                        ((MediaBrowserServiceCompat) fo4Var.a).d.a(new ib6(fo4Var, new si5(message.replyTo, i3), i2));
                        return;
                    case 8:
                        Bundle bundle4 = data.getBundle("data_search_extras");
                        te6.f0(bundle4);
                        String string3 = data.getString("data_search_query");
                        ResultReceiver resultReceiver2 = (ResultReceiver) data.getParcelable("data_result_receiver");
                        si5 si5Var3 = new si5(message.replyTo, i3);
                        fo4Var.getClass();
                        if (TextUtils.isEmpty(string3) || resultReceiver2 == null) {
                            return;
                        }
                        ((MediaBrowserServiceCompat) fo4Var.a).d.a(new jb6(fo4Var, si5Var3, string3, bundle4, resultReceiver2));
                        return;
                    case 9:
                        Bundle bundle5 = data.getBundle("data_custom_action_extras");
                        te6.f0(bundle5);
                        String string4 = data.getString("data_custom_action");
                        ResultReceiver resultReceiver3 = (ResultReceiver) data.getParcelable("data_result_receiver");
                        si5 si5Var4 = new si5(message.replyTo, i3);
                        fo4Var.getClass();
                        if (TextUtils.isEmpty(string4) || resultReceiver3 == null) {
                            return;
                        }
                        ((MediaBrowserServiceCompat) fo4Var.a).d.a(new t01(fo4Var, si5Var4, string4, bundle5, resultReceiver3));
                        return;
                    default:
                        message.toString();
                        return;
                }
            case 12:
                PlayerContainerFragment playerContainerFragment = (PlayerContainerFragment) this.b;
                message.getClass();
                int i20 = message.what;
                if (i20 == 1020) {
                    playerContainerFragment.j0(true);
                    return;
                }
                if (i20 != 1021) {
                    if (i20 == 1022) {
                        playerContainerFragment.J().J = true;
                        ((r25) playerContainerFragment.k()).q.q.setVisibility(8);
                        return;
                    }
                    return;
                }
                c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(playerContainerFragment.j);
                if (c0VarFindViewHolderForLayoutPosition == null || playerContainerFragment.P()) {
                    return;
                }
                ((y25) c0VarFindViewHolderForLayoutPosition).c.C.k();
                return;
            case 13:
                if (message.what != 1) {
                    return;
                }
                ((PreferenceFragmentCompat) this.b).b.getClass();
                return;
            case 14:
                VoteRewardWebDialog voteRewardWebDialog = (VoteRewardWebDialog) this.b;
                message.getClass();
                switch (message.what) {
                    case 91:
                        ((gn2) voteRewardWebDialog.o()).q.setVisibility(0);
                        ((gn2) voteRewardWebDialog.o()).s.setVisibility(8);
                        ((gn2) voteRewardWebDialog.o()).r.setVisibility(8);
                        ViewGroup.LayoutParams layoutParams6 = ((gn2) voteRewardWebDialog.o()).q.getLayoutParams();
                        layoutParams6.getClass();
                        ((FrameLayout.LayoutParams) layoutParams6).topMargin = (z69.h() - z69.a(128.0f)) / 2;
                        sendEmptyMessageDelayed(92, 2500L);
                        return;
                    case 92:
                        ((gn2) voteRewardWebDialog.o()).q.setVisibility(0);
                        ((gn2) voteRewardWebDialog.o()).s.setVisibility(0);
                        ((gn2) voteRewardWebDialog.o()).r.setVisibility(0);
                        return;
                    case 93:
                        zy5.a.f("WebView", "render timeout,dismiss web dialog");
                        ((gn2) voteRewardWebDialog.o()).q.setVisibility(8);
                        voteRewardWebDialog.F();
                        return;
                    default:
                        return;
                }
            case 15:
                WebCustomDialog webCustomDialog = (WebCustomDialog) this.b;
                message.getClass();
                int i21 = message.what;
                if (i21 != 91) {
                    if (i21 != 92) {
                        return;
                    }
                    ((y0a) webCustomDialog.o()).q.setVisibility(0);
                    ((y0a) webCustomDialog.o()).s.setVisibility(0);
                    ((y0a) webCustomDialog.o()).r.setVisibility(0);
                    return;
                }
                ((y0a) webCustomDialog.o()).q.setVisibility(0);
                ((y0a) webCustomDialog.o()).s.setVisibility(8);
                ((y0a) webCustomDialog.o()).r.setVisibility(8);
                ViewGroup.LayoutParams layoutParams7 = ((y0a) webCustomDialog.o()).q.getLayoutParams();
                layoutParams7.getClass();
                ((FrameLayout.LayoutParams) layoutParams7).topMargin = (z69.h() - z69.a(128.0f)) / 2;
                sendEmptyMessageDelayed(92, 2500L);
                Function0 function1 = webCustomDialog.y;
                if (function1 == null) {
                    return;
                }
                webCustomDialog.y = null;
                function1.invoke();
                return;
            default:
                if (st1.a.contains(this)) {
                    return;
                }
                try {
                    message.getClass();
                    a1 a1Var = (a1) this.b;
                    if (message.what == a1Var.g) {
                        Bundle data2 = message.getData();
                        if (data2.getString("com.facebook.platform.status.ERROR_TYPE") != null) {
                            a1Var.a(null);
                        } else {
                            a1Var.a(data2);
                        }
                        try {
                            a1Var.a.unbindService(a1Var);
                            return;
                        } catch (IllegalArgumentException unused) {
                            return;
                        }
                    }
                    return;
                } catch (Throwable th3) {
                    st1.a(this, th3);
                    return;
                }
        }
    }

    @Override // android.os.Handler
    public boolean sendMessageAtTime(Message message, long j) {
        switch (this.a) {
            case 11:
                Bundle data = message.getData();
                data.setClassLoader(ab6.class.getClassLoader());
                data.putInt("data_calling_uid", Binder.getCallingUid());
                int callingPid = Binder.getCallingPid();
                if (callingPid > 0) {
                    data.putInt("data_calling_pid", callingPid);
                } else if (!data.containsKey("data_calling_pid")) {
                    data.putInt("data_calling_pid", -1);
                }
                break;
        }
        return super.sendMessageAtTime(message, j);
    }

    public /* synthetic */ ai(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ai(Object obj, Looper looper, int i2) {
        super(looper);
        this.a = i2;
        this.b = obj;
    }

    public /* synthetic */ ai() {
        this.a = 0;
    }
}
