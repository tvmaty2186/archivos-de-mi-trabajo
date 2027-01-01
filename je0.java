package defpackage;

import android.content.Context;
import android.os.Handler;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.c0;
import com.aliyun.player.IPlayer;
import com.aliyun.subtitle.SubTitleBase;
import com.cicada.player.utils.webVtt.VttSubtitleView;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.BackupInfo;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.bean.PlayMapInfo;
import com.newleaf.app.android.victor.bean.UserSysConfigInfo;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import com.newleaf.app.android.victor.player.realPlayer.ReelScaleMode;
import com.newleaf.app.android.victor.player.realPlayer.c;
import java.lang.ref.WeakReference;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class je0 extends c0 {
    public final Context c;
    public final rf5 d;
    public final wi e;
    public final VttSubtitleView f;
    public final c g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f3402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public fd0 f3403i;
    public String j;
    public String k;
    public boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je0(Context context, rf5 rf5Var, View view) {
        super(view);
        context.getClass();
        view.getClass();
        this.c = context;
        this.d = rf5Var;
        this.f3402h = "";
        this.j = String.valueOf(hashCode());
        wi wiVar = new wi(context);
        Controller controller = Controller.FOR_YOU;
        wiVar.c(controller);
        wiVar.o = context;
        this.e = wiVar;
        ((ViewGroup) view).addView(wiVar.m(), 0, new FrameLayout.LayoutParams(-1, -1, 17));
        wiVar.r = new h9c(this, 8);
        wiVar.v = new ab6(this, 7);
        wiVar.s = new gz6(this, 6);
        wiVar.t = new oz6(this, 9);
        wiVar.u = new wt9(this, 10);
        c cVar = new c(context, controller);
        this.g = cVar;
        this.f = new VttSubtitleView(context, cVar);
    }

    public final void a(ei1 ei1Var) {
        wi wiVar = this.e;
        if (wiVar != null) {
            wiVar.g(ei1Var);
        }
    }

    public final void b() {
        fd0 fd0Var = this.f3403i;
        if (fd0Var != null) {
            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
            if (mainHandler != null) {
                mainHandler.removeCallbacks(fd0Var);
            }
            this.f3403i = null;
        }
    }

    public final void c(int i2, int i3) {
        VttSubtitleView vttSubtitleView = this.f;
        if (vttSubtitleView == null) {
            return;
        }
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = i2;
        Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        ref$IntRef2.element = i3;
        int i4 = ref$IntRef.element;
        wi wiVar = this.e;
        if (i4 == 0 || i3 == 0) {
            ref$IntRef.element = wiVar != null ? wiVar.l() : 0;
            ref$IntRef2.element = wiVar != null ? wiVar.k() : 0;
        }
        if (wiVar != null) {
            TextureView textureViewA = wiVar.a();
            if (!textureViewA.isLaidOut() || textureViewA.isLayoutRequested()) {
                textureViewA.addOnLayoutChangeListener(new ie0(this, ref$IntRef, ref$IntRef2, 0));
                return;
            }
            SubTitleBase.VideoDimensions videoDimensionsWhenRenderChanged = SubTitleBase.getVideoDimensionsWhenRenderChanged(ref$IntRef.element, ref$IntRef2.element, wiVar.a().getMeasuredWidth(), wiVar.a().getMeasuredHeight(), wiVar.f3751i == ReelScaleMode.SCALE_ASPECT_FILL ? IPlayer.ScaleMode.SCALE_ASPECT_FILL : IPlayer.ScaleMode.SCALE_ASPECT_FIT);
            videoDimensionsWhenRenderChanged.getClass();
            vttSubtitleView.setVideoRenderSize(videoDimensionsWhenRenderChanged.videoDisplayWidth, videoDimensionsWhenRenderChanged.videoDisplayHeight);
        }
    }

    public final int d() {
        wi wiVar = this.e;
        if (wiVar != null) {
            return wiVar.p;
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    public final void e() {
        Pair pair;
        Integer numValueOf = Integer.valueOf(R.drawable.bg_transparent);
        rf5 rf5Var = this.d;
        if (rf5Var != null) {
            wi wiVar = this.e;
            Integer numValueOf2 = wiVar != null ? Integer.valueOf(wiVar.m.g) : null;
            if (numValueOf2 == null || numValueOf2.intValue() == 0) {
                UserSysConfigInfo userSysConfigInfoT = k.k.t();
                numValueOf2 = userSysConfigInfoT != null ? Integer.valueOf(userSysConfigInfoT.getDefaultDpi()) : null;
            }
            Pair pair2 = (Pair) rq8.a.get(numValueOf2);
            if (pair2 == null) {
                pair2 = new Pair(720, 1280);
            }
            if (wiVar != null) {
                oq8 oq8Var = wiVar.m;
                if (oq8Var.e > oq8Var.f) {
                    pair = new Pair(pair2.getSecond(), pair2.getFirst());
                } else {
                    pair = pair2;
                }
            } else {
                pair = pair2;
            }
            Set set = x94.a;
            String str = this.k;
            ImageView imageView = rf5Var.s;
            imageView.getClass();
            x94.j(str, imageView, numValueOf, numValueOf, pair, 976);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0099  */
    /* JADX WARN: Code duplicated, block: B:38:0x009f  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00de  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:83:0x0123 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0125  */
    /* JADX WARN: Code duplicated, block: B:86:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x012d  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public final void f(String str, PlayInfo playInfo, String str2, long j, int i2, boolean z, String str3, boolean z2, float f) {
        PlayMapInfo currentMapInfo;
        PlayMapInfo currentMapInfo2;
        String playURL;
        PlayMapInfo currentMapInfo3;
        int dpi;
        PlayMapInfo currentMapInfo4;
        int width;
        PlayMapInfo currentMapInfo5;
        int height;
        Integer multiBit;
        int iIntValue;
        String str4;
        String playURL2;
        str.getClass();
        wi wiVar = this.e;
        if (wiVar != null) {
            wiVar.c = z;
        }
        int height2 = 960;
        int width2 = 540;
        if (wiVar != null) {
            wiVar.w(j);
            if (!str3.equals("") && wiVar.I == null) {
                wiVar.I = str3;
            }
            if (playInfo != null) {
                if (z2) {
                    BackupInfo backupInfo = playInfo.getBackupInfo();
                    String playURL3 = backupInfo != null ? backupInfo.getPlayURL() : null;
                    if (playURL3 == null || playURL3.length() == 0) {
                        playURL = playInfo.getPlayURL();
                        if (playURL != null) {
                            if (playURL.length() > 0) {
                            }
                            if (str4 != null) {
                                wiVar.u(str4);
                            }
                        }
                        currentMapInfo3 = playInfo.getCurrentMapInfo();
                        if (currentMapInfo3 != null) {
                            dpi = currentMapInfo3.getDpi();
                        } else {
                            dpi = 270;
                        }
                        PlayMapInfo currentMapInfo6 = playInfo.getCurrentMapInfo();
                        int dpi2 = currentMapInfo6 != null ? currentMapInfo6.getDpi() : 270;
                        currentMapInfo4 = playInfo.getCurrentMapInfo();
                        if (currentMapInfo4 != null) {
                            width = currentMapInfo4.getWidth();
                        } else {
                            width = 0;
                        }
                        currentMapInfo5 = playInfo.getCurrentMapInfo();
                        if (currentMapInfo5 != null) {
                            height = currentMapInfo5.getHeight();
                        } else {
                            height = 0;
                        }
                        multiBit = playInfo.getMultiBit();
                        if (multiBit != null) {
                            iIntValue = multiBit.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        wiVar.d(0, dpi, dpi2, width, height, iIntValue, str2, false);
                    } else {
                        BackupInfo backupInfo2 = playInfo.getBackupInfo();
                        if (backupInfo2 != null && (playURL2 = backupInfo2.getPlayURL()) != null) {
                            wiVar.u(playURL2);
                        }
                        Pair pair = (Pair) rq8.a.get(540);
                        if (pair == null) {
                            pair = new Pair(540, 960);
                        }
                        int iIntValue2 = ((Number) pair.getFirst()).intValue();
                        int iIntValue3 = ((Number) pair.getSecond()).intValue();
                        Integer multiBit2 = playInfo.getMultiBit();
                        wiVar.d(0, 540, 540, iIntValue2, iIntValue3, multiBit2 != null ? multiBit2.intValue() : 0, str2, true);
                    }
                } else {
                    playURL = playInfo.getPlayURL();
                    if (playURL != null) {
                        str4 = playURL.length() > 0 ? playURL : null;
                        if (str4 != null) {
                            wiVar.u(str4);
                        }
                    }
                    currentMapInfo3 = playInfo.getCurrentMapInfo();
                    if (currentMapInfo3 != null) {
                        dpi = currentMapInfo3.getDpi();
                    } else {
                        dpi = 270;
                    }
                    PlayMapInfo currentMapInfo7 = playInfo.getCurrentMapInfo();
                    int dpi3 = currentMapInfo7 != null ? currentMapInfo7.getDpi() : 270;
                    currentMapInfo4 = playInfo.getCurrentMapInfo();
                    if (currentMapInfo4 != null) {
                        width = currentMapInfo4.getWidth();
                    } else {
                        width = 0;
                    }
                    currentMapInfo5 = playInfo.getCurrentMapInfo();
                    if (currentMapInfo5 != null) {
                        height = currentMapInfo5.getHeight();
                    } else {
                        height = 0;
                    }
                    multiBit = playInfo.getMultiBit();
                    if (multiBit != null) {
                        iIntValue = multiBit.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    wiVar.d(0, dpi, dpi3, width, height, iIntValue, str2, false);
                }
            }
        }
        if (playInfo != null && (currentMapInfo2 = playInfo.getCurrentMapInfo()) != null) {
            width2 = currentMapInfo2.getWidth();
        } else if (f != 0.0f) {
            width2 = 0;
        }
        if (playInfo == null || (currentMapInfo = playInfo.getCurrentMapInfo()) == null) {
            if (f != 0.0f) {
                height2 = 0;
            }
            if (a.e(i2, f, width2, height2) == 0) {
                if (wiVar != null) {
                    wiVar.v(ReelScaleMode.SCALE_ASPECT_FIT);
                }
            } else if (wiVar != null) {
                wiVar.v(ReelScaleMode.SCALE_ASPECT_FILL);
            }
        }
        height2 = currentMapInfo.getHeight();
        if (a.e(i2, f, width2, height2) == 0) {
            if (wiVar != null) {
                wiVar.v(ReelScaleMode.SCALE_ASPECT_FIT);
            }
        } else if (wiVar != null) {
            wiVar.v(ReelScaleMode.SCALE_ASPECT_FILL);
        }
    }

    public final void g(String str) {
        ij6.x("[ViewHolder] ", this.j, " pausePlay source=", str, "PlayForYou");
        wi wiVar = this.e;
        if (wiVar != null) {
            wiVar.o();
        }
    }

    public final void h() {
        boolean z;
        rf5 rf5Var;
        wi wiVar = this.e;
        Integer numValueOf = wiVar != null ? Integer.valueOf(wiVar.p()) : null;
        if (numValueOf == null || numValueOf.intValue() != 0 || (z = this.l) || z) {
            return;
        }
        if ((wiVar != null ? Intrinsics.b(wiVar.H, Boolean.TRUE) : false) || (rf5Var = this.d) == null || rf5Var.s.getVisibility() != 0) {
            return;
        }
        WeakReference weakReference = new WeakReference(this);
        b();
        fd0 fd0Var = new fd0(weakReference, this, 1);
        this.f3403i = fd0Var;
        Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
        if (mainHandler != null) {
            mainHandler.postDelayed(fd0Var, 1500L);
        }
    }

    public final void i() {
        wi wiVar = this.e;
        if (wiVar != null) {
            wiVar.s();
        }
        rf5 rf5Var = this.d;
        if (rf5Var != null) {
            ImageView imageView = rf5Var.q.t;
            imageView.getClass();
            imageView.setVisibility(8);
        }
    }

    public final void j(long j, boolean z) {
        if (z) {
            Context context = this.c;
            if ((context instanceof AppCompatActivity) && ((AppCompatActivity) context).getLifecycle().b() != Lifecycle$State.RESUMED) {
                return;
            }
        }
        wi wiVar = this.e;
        if (wiVar != null) {
            wiVar.t(j);
        }
    }

    public final void k() {
        wi wiVar = this.e;
        if (wiVar != null) {
            wiVar.x(null);
        }
    }

    public final void l(ei1 ei1Var) {
        wi wiVar = this.e;
        if (wiVar != null) {
            wiVar.B(ei1Var, false);
        }
        if (wiVar != null) {
            wiVar.h();
        }
        VttSubtitleView vttSubtitleView = this.f;
        if (vttSubtitleView != null) {
            vttSubtitleView.setVideoRenderSize(0, 0);
            vttSubtitleView.clearAll();
            vttSubtitleView.destroy();
            if (vttSubtitleView.getParent() != null) {
                ViewParent parent = vttSubtitleView.getParent();
                parent.getClass();
                ((ViewGroup) parent).removeView(vttSubtitleView);
            }
        }
        rf5 rf5Var = this.d;
        if (rf5Var != null) {
            rf5Var.s.setImageDrawable(null);
        }
        this.k = null;
        this.l = false;
        b();
    }

    public final void m(ei1 ei1Var) {
        wi wiVar = this.e;
        if (wiVar != null) {
            wiVar.B(ei1Var, false);
        }
        VttSubtitleView vttSubtitleView = this.f;
        if (vttSubtitleView != null) {
            vttSubtitleView.clearAll();
        }
    }

    public final void n() {
        if (!this.l) {
            this.l = true;
            b();
            rf5 rf5Var = this.d;
            if (rf5Var == null || rf5Var.s.getVisibility() != 0) {
                return;
            }
            wi wiVar = this.e;
            if ((wiVar != null ? Intrinsics.b(wiVar.H, Boolean.TRUE) : false) || this.k == null) {
                return;
            }
            e();
        }
    }
}
