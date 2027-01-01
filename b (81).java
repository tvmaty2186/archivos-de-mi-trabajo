package io.bidmachine.nativead;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import defpackage.az5;
import defpackage.ci2;
import defpackage.eg6;
import defpackage.ev6;
import defpackage.ew6;
import defpackage.ex6;
import defpackage.fv6;
import defpackage.gf8;
import defpackage.gi5;
import defpackage.gw6;
import defpackage.h5c;
import defpackage.hu8;
import defpackage.hv6;
import defpackage.j8c;
import defpackage.kw3;
import defpackage.lw6;
import defpackage.md;
import defpackage.mw6;
import defpackage.n5c;
import defpackage.ora;
import defpackage.ph6;
import defpackage.pz;
import defpackage.qo0;
import defpackage.qp5;
import defpackage.rya;
import defpackage.uwa;
import defpackage.vra;
import defpackage.yza;
import defpackage.zk;
import io.bidmachine.AdObjectImpl;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.ContextProvider;
import io.bidmachine.ImageData;
import io.bidmachine.ImageDataImpl;
import io.bidmachine.MediaAssetType;
import io.bidmachine.RendererConfiguration;
import io.bidmachine.internal.l;
import io.bidmachine.nativead.view.MediaView;
import io.bidmachine.nativead.view.NativeMediaView;
import io.bidmachine.rendering.view.WatermarkView;
import io.bidmachine.util.c;
import io.bidmachine.util.e;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Timer;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b extends AdObjectImpl implements ew6, lw6, gw6, View.OnClickListener {
    public static final WeakHashMap p = new WeakHashMap(3);
    public final c a;
    public final qp5 b;
    public ViewGroup c;
    public MediaView d;
    public ProgressDialog e;
    public WatermarkView f;
    public ev6 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public l f3224h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Handler f3225i;
    public gi5 j;
    public ImageDataImpl k;
    public ImageDataImpl l;
    public Uri m;
    public yza n;
    public mw6 o;

    public b(ContextProvider contextProvider, AdProcessCallback adProcessCallback, ex6 ex6Var, md mdVar, vra vraVar) {
        super(contextProvider, adProcessCallback, ex6Var, mdVar, vraVar);
        this.a = new c("NativeAdObject");
        this.b = new qp5(new kw3(contextProvider, 21));
    }

    public static void e(b bVar) {
        Handler handler;
        ProgressDialog progressDialog = bVar.e;
        if (progressDialog != null && progressDialog.isShowing()) {
            bVar.e.dismiss();
            bVar.e = null;
        }
        gi5 gi5Var = bVar.j;
        if (gi5Var == null || (handler = bVar.f3225i) == null) {
            return;
        }
        handler.removeCallbacks(gi5Var);
        bVar.f3225i = null;
        bVar.j = null;
    }

    public static void f(b bVar, Context context, mw6 mw6Var) {
        c cVar = bVar.a;
        hv6 hv6Var = (hv6) ((ex6) bVar.getAdRequest()).getAdRequestParameters();
        final a aVar = new a(context, cVar, hv6Var, bVar.getAdProcessCallback(), mw6Var, bVar);
        String str = mw6Var.f3675h;
        String str2 = mw6Var.f3676i;
        if (hv6Var.a(MediaAssetType.Icon)) {
            aVar.c(mw6Var.e, new Function1() { // from class: io.bidmachine.nativead.AssetLoader$a
                {
                    super(1);
                }

                public final void a(Uri uri) {
                    uri.getClass();
                    ImageDataImpl imageDataImpl = aVar.e.k;
                    if (imageDataImpl != null) {
                        imageDataImpl.setLocalUri(uri);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((Uri) obj);
                    return Unit.a;
                }
            });
        }
        if (hv6Var.a(MediaAssetType.Image)) {
            aVar.c(mw6Var.f, new Function1() { // from class: io.bidmachine.nativead.AssetLoader$b
                {
                    super(1);
                }

                public final void a(Uri uri) {
                    uri.getClass();
                    ImageDataImpl imageDataImpl = aVar.e.l;
                    if (imageDataImpl != null) {
                        imageDataImpl.setLocalUri(uri);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((Uri) obj);
                    return Unit.a;
                }
            });
        }
        boolean zA = hv6Var.a(MediaAssetType.Video);
        CopyOnWriteArrayList copyOnWriteArrayList = aVar.g;
        if (zA) {
            Lazy lazy = aVar.f;
            if (str == null || str.length() == 0) {
                if (str2 != null && str2.length() != 0 && str2.length() != 0) {
                    copyOnWriteArrayList.add(new io.bidmachine.nativead.tasks.b(context, cVar, (hu8) lazy.getValue(), new j8c(aVar, context, false), str2));
                }
            } else if (str.length() != 0) {
                copyOnWriteArrayList.add(new io.bidmachine.nativead.tasks.c(cVar, (hu8) lazy.getValue(), new pz(aVar, context), str));
            }
        }
        if (copyOnWriteArrayList.isEmpty()) {
            aVar.b();
        } else {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                qo0.b().execute((Runnable) it.next());
            }
        }
        aVar.b();
    }

    public static void j(ViewGroup viewGroup) {
        WeakHashMap weakHashMap = p;
        WeakHashMap weakHashMap2 = (WeakHashMap) weakHashMap.get(viewGroup);
        if (weakHashMap2 != null) {
            for (Map.Entry entry : weakHashMap2.entrySet()) {
                if (entry != null && entry.getKey() != null) {
                    ((View) entry.getKey()).setOnClickListener(null);
                }
            }
            weakHashMap.remove(viewGroup);
        }
    }

    @Override // defpackage.ew6
    public final String a() {
        mw6 mw6Var = this.o;
        if (mw6Var != null) {
            return mw6Var.f3675h;
        }
        return null;
    }

    @Override // defpackage.ew6
    public final h5c b() {
        mw6 mw6Var = this.o;
        if (mw6Var != null) {
            return mw6Var.l;
        }
        return null;
    }

    @Override // defpackage.ew6
    public final String c() {
        mw6 mw6Var = this.o;
        if (mw6Var != null) {
            return mw6Var.f3676i;
        }
        return null;
    }

    @Override // io.bidmachine.AdObjectImpl, defpackage.jd
    public final ora createUnifiedCallback(AdProcessCallback adProcessCallback) {
        return new fv6(this, adProcessCallback);
    }

    public final void g(View view) {
        ImageView imageView;
        if (view instanceof ImageView) {
            imageView = (ImageView) view;
        } else if (view instanceof ViewGroup) {
            ImageView imageView2 = new ImageView(view.getContext());
            imageView2.setId(100);
            imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
            ViewGroup viewGroup = (ViewGroup) view;
            viewGroup.removeAllViews();
            viewGroup.addView(imageView2, ci2.a());
            imageView = imageView2;
        } else {
            imageView = null;
        }
        if (imageView == null || this.k == null) {
            return;
        }
        gf8.u(imageView.getContext(), imageView, this.k.getLocalUri(), this.k.getImage());
    }

    @Override // defpackage.bx6
    public final String getCallToAction() {
        mw6 mw6Var = this.o;
        String str = mw6Var != null ? mw6Var.c : null;
        return TextUtils.isEmpty(str) ? "Install" : str;
    }

    @Override // defpackage.bx6
    public final String getDescription() {
        mw6 mw6Var = this.o;
        if (mw6Var != null) {
            return mw6Var.b;
        }
        return null;
    }

    @Override // defpackage.bx6
    public final ImageData getIcon() {
        return this.k;
    }

    @Override // defpackage.bx6
    public final float getRating() {
        mw6 mw6Var = this.o;
        if (mw6Var != null) {
            return mw6Var.d;
        }
        return -1.0f;
    }

    @Override // defpackage.bx6
    public final String getTitle() {
        mw6 mw6Var = this.o;
        if (mw6Var != null) {
            return mw6Var.a;
        }
        return null;
    }

    public final void h(NativeMediaView nativeMediaView) {
        if (nativeMediaView == null) {
            return;
        }
        Context context = nativeMediaView.getContext();
        if (this.o != null) {
            context.getClass();
        }
        context.getClass();
        MediaView mediaView = new MediaView(context, null, 0, 14);
        mediaView.setId(200);
        hv6 hv6Var = (hv6) ((ex6) getAdRequest()).getAdRequestParameters();
        if (hv6Var.a(MediaAssetType.Image) || hv6Var.a(MediaAssetType.Video)) {
            mediaView.setNativeAdObject(this);
        }
        this.d = mediaView;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13, -1);
        try {
            nativeMediaView.removeAllViews();
            Unit unit = Unit.a;
        } catch (Throwable unused) {
        }
        e.c(2, mediaView, layoutParams, nativeMediaView);
    }

    public final void i(ViewGroup viewGroup, RendererConfiguration rendererConfiguration) {
        Drawable watermarkDrawable;
        View.OnLayoutChangeListener onLayoutChangeListener = this.g;
        if (onLayoutChangeListener != null) {
            viewGroup.removeOnLayoutChangeListener(onLayoutChangeListener);
            this.g = null;
        }
        WatermarkView watermarkView = this.f;
        if (watermarkView != null) {
            e.h(watermarkView);
            this.f = null;
        }
        if (rendererConfiguration == null || (watermarkDrawable = rendererConfiguration.getWatermarkDrawable(getApplicationContext())) == null) {
            return;
        }
        WatermarkView watermarkView2 = new WatermarkView(viewGroup.getContext().getApplicationContext());
        watermarkView2.setLayoutParams(ci2.a());
        watermarkView2.setWatermark(watermarkDrawable);
        this.f = watermarkView2;
        ev6 ev6Var = new ev6(watermarkView2);
        this.g = ev6Var;
        viewGroup.addOnLayoutChangeListener(ev6Var);
        viewGroup.addView(watermarkView2);
    }

    public final void k() {
        WeakReference weakReference;
        View view;
        try {
            stopViewabilityTracker();
            ViewGroup viewGroup = this.c;
            if (viewGroup != null) {
                ev6 ev6Var = this.g;
                if (ev6Var != null) {
                    viewGroup.removeOnLayoutChangeListener(ev6Var);
                    this.g = null;
                }
                j(this.c);
                this.c = null;
            }
            MediaView mediaView = this.d;
            if (mediaView != null) {
                Timer timer = mediaView.k;
                if (timer != null) {
                    timer.cancel();
                }
                mediaView.k = null;
                MediaView mediaView2 = this.d;
                mediaView2.getClass();
                new Thread(new eg6(mediaView2, 1)).start();
                this.d = null;
            }
            l lVar = this.f3224h;
            if (lVar != null) {
                n5c n5cVar = lVar.g;
                if (n5cVar != null && (weakReference = n5cVar.c) != null && (view = (View) weakReference.get()) != null) {
                    view.removeOnLayoutChangeListener(n5cVar);
                }
                lVar.g = null;
                e.h(lVar);
                this.f3224h = null;
            }
            WatermarkView watermarkView = this.f;
            if (watermarkView != null) {
                e.h(watermarkView);
                this.f = null;
            }
        } catch (Throwable th) {
            az5.d.f(this.a, th);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        getAdProcessCallback().processClicked(null, null);
    }

    @Override // io.bidmachine.AdObjectImpl, defpackage.jd
    public final Boolean onClicked() {
        ProgressDialog progressDialog;
        super.onClicked();
        mw6 mw6Var = this.o;
        String str = mw6Var != null ? mw6Var.g : null;
        if (TextUtils.isEmpty(str)) {
            return Boolean.FALSE;
        }
        Activity activity = getActivity();
        if (this.c != null && ((progressDialog = this.e) == null || !progressDialog.isShowing())) {
            Handler handler = rya.a;
            if (activity != null && activity.getWindow() != null && activity.getWindow().isActive() && activity.getWindow().getDecorView().getWindowToken() != null) {
                this.c.addOnAttachStateChangeListener(new zk(this, 6));
                ProgressDialog progressDialogShow = ProgressDialog.show(activity, "", "Loading...");
                this.e = progressDialogShow;
                progressDialogShow.setProgressStyle(0);
                this.e.setCancelable(false);
                this.j = new gi5(this, 9);
                Handler handler2 = new Handler(Looper.getMainLooper());
                this.f3225i = handler2;
                handler2.postDelayed(this.j, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
            }
        }
        uwa.b(getApplicationContext(), str, new ph6(this, 4));
        return Boolean.TRUE;
    }

    @Override // io.bidmachine.AdObjectImpl, defpackage.jd
    public final void onDestroy() {
        qp5 qp5Var = this.b;
        c cVar = this.a;
        try {
            super.onDestroy();
            k();
            ImageDataImpl imageDataImpl = this.k;
            if (imageDataImpl != null) {
                imageDataImpl.destroy();
            }
            ImageDataImpl imageDataImpl2 = this.l;
            if (imageDataImpl2 != null) {
                imageDataImpl2.destroy();
            }
            this.k = null;
            this.l = null;
        } catch (Throwable th) {
            try {
                az5.d.f(cVar, th);
            } finally {
                ((io.bidmachine.rendering.internal.repository.b) ((hu8) qp5Var.get())).o(cVar);
            }
        }
    }
}
