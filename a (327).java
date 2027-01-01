package com.aliyun.player.videoview.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.aliyun.player.IPlayer;
import com.aliyun.player.videoview.AliDisplayView;
import com.cicada.player.utils.Logger;
import defpackage.jl5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    private static final String a = "AliDisplayView_a";
    private final ViewGroup b;
    protected h c = null;
    private int d = 0;
    private int e = 0;
    private int f = 0;
    private IPlayer.ScaleMode g = IPlayer.ScaleMode.SCALE_ASPECT_FIT;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private IPlayer.MirrorMode f495h = IPlayer.MirrorMode.MIRROR_MODE_NONE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private IPlayer.RotateMode f496i = IPlayer.RotateMode.ROTATE_0;
    private boolean j = false;
    private View k = null;

    /* JADX INFO: renamed from: com.aliyun.player.videoview.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class RunnableC0011a implements Runnable {
        public RunnableC0011a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.h();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.h();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.h();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.h();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class e implements Runnable {
        final /* synthetic */ IPlayer.MirrorMode a;

        public e(IPlayer.MirrorMode mirrorMode) {
            this.a = mirrorMode;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.a(this.a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.k.getParent() == a.this.b) {
                a.this.b.removeView(a.this.k);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b.addView(a.this.k, 0);
            a aVar = a.this;
            aVar.c(aVar.f495h);
            a aVar2 = a.this;
            aVar2.b(aVar2.g);
            a aVar3 = a.this;
            aVar3.c(aVar3.f496i);
            a.this.h();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface h {
        void onSurfaceCreated(Surface surface);

        void onSurfaceDestroy();

        void onSurfaceSizeChanged();

        void onViewCreated(AliDisplayView.DisplayViewType displayViewType);
    }

    public a(ViewGroup viewGroup) {
        this.b = viewGroup;
        Logger.v(a, this + " new IDisplayView()");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x0088 A[PHI: r4
      0x0088: PHI (r4v3 int) = (r4v2 int), (r4v5 int) binds: [B:35:0x0086, B:30:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x0092 A[PHI: r4
      0x0092: PHI (r4v4 int) = (r4v2 int), (r4v5 int) binds: [B:37:0x0090, B:32:0x007d] A[DONT_GENERATE, DONT_INLINE]] */
    public void h() {
        int i2;
        String str = a;
        Logger.v(str, "updateViewParams  ");
        if (!this.j) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (this.k.getParent() == this.b) {
                this.k.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (this.e == 0 || this.d == 0) {
            Logger.w(str, "updateViewParams ，unknow videoheight and width ");
            return;
        }
        int measuredWidth = this.b.getMeasuredWidth();
        int measuredHeight = this.b.getMeasuredHeight();
        if (measuredWidth == 0 || measuredHeight == 0) {
            Logger.w(str, "updateViewParams ，unknow parent height and width ");
            return;
        }
        if (a(this.f496i)) {
            int value = (int) (this.f + this.f496i.getValue());
            if (value == 90 || value == 270) {
                measuredWidth = this.b.getMeasuredHeight();
                measuredHeight = this.b.getMeasuredWidth();
            }
        }
        IPlayer.ScaleMode scaleMode = this.g;
        if (scaleMode != IPlayer.ScaleMode.SCALE_TO_FILL) {
            IPlayer.ScaleMode scaleMode2 = IPlayer.ScaleMode.SCALE_ASPECT_FILL;
            int i3 = this.d;
            if (scaleMode == scaleMode2) {
                int i4 = i3 * measuredHeight;
                i2 = this.e;
                int i5 = measuredWidth * i2;
                if (i4 > i5) {
                    measuredWidth = (int) (((measuredHeight * 1.0f) * i3) / i2);
                } else if (i4 < i5) {
                    measuredHeight = (int) (((measuredWidth * 1.0f) * i2) / i3);
                }
            } else {
                int i6 = i3 * measuredHeight;
                i2 = this.e;
                int i7 = measuredWidth * i2;
                if (i6 < i7) {
                    measuredWidth = (int) (((measuredHeight * 1.0f) * i3) / i2);
                } else if (i6 > i7) {
                    measuredHeight = (int) (((measuredWidth * 1.0f) * i2) / i3);
                }
            }
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.width = measuredWidth;
        layoutParams2.height = measuredHeight;
        layoutParams2.gravity = 17;
        if (this.k.getParent() == this.b) {
            this.k.setLayoutParams(layoutParams2);
        }
    }

    public abstract View a(Context context);

    public void a(int i2, int i3, int i4) {
        String str = a;
        StringBuilder sbM = jl5.m(i2, i3, "setVideoSize  ", " ， ", " ， ");
        sbM.append(i4);
        Logger.v(str, sbM.toString());
        this.d = i2;
        this.e = i3;
        this.f = i4;
        a(new c());
    }

    public abstract boolean a(IPlayer.MirrorMode mirrorMode);

    public abstract boolean a(IPlayer.RotateMode rotateMode);

    public void b(IPlayer.MirrorMode mirrorMode) {
        Logger.v(a, "setMirrorMode  " + mirrorMode);
        c(mirrorMode);
        this.k.post(new e(mirrorMode));
    }

    public abstract void b(boolean z);

    public void c() {
        this.k = a(this.b.getContext());
    }

    public void e() {
        Logger.v(a, "parentSizeChanged  ");
        a(new RunnableC0011a());
    }

    public abstract Bitmap f();

    public Bitmap g() {
        return f();
    }

    public boolean d() {
        return this.j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(IPlayer.MirrorMode mirrorMode) {
        if (mirrorMode != null) {
            this.f495h = mirrorMode;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(IPlayer.RotateMode rotateMode) {
        if (rotateMode != null) {
            this.f496i = rotateMode;
        }
    }

    public void b() {
        Logger.v(a, " detachView");
        a(new f());
    }

    public void a() {
        Logger.v(a, " attachView");
        a(new g());
    }

    public void b(IPlayer.RotateMode rotateMode) {
        Logger.v(a, "setRotateMode  " + rotateMode);
        c(rotateMode);
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(IPlayer.ScaleMode scaleMode) {
        if (scaleMode != null) {
            this.g = scaleMode;
        }
    }

    public void a(IPlayer.ScaleMode scaleMode) {
        Logger.v(a, "setScaleMode  " + scaleMode);
        b(scaleMode);
        a(new d());
    }

    public void a(h hVar) {
        Logger.v(a, this + " setOnViewStatusListener " + hVar);
        this.c = hVar;
    }

    private void a(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.b.post(runnable);
        }
    }

    public void a(boolean z) {
        Logger.v(a, "setRenderFlag  " + z);
        this.j = z;
        a(new b());
    }
}
