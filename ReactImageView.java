package com.facebook.react.views.image;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.drawee.generic.RoundingParams$RoundingMethod;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.imagepipeline.core.DownsampleMode;
import com.facebook.imagepipeline.request.ImageRequest$CacheChoice;
import com.facebook.imagepipeline.request.ImageRequest$RequestLevel;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.modules.fresco.ImageCacheControl;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.LogicalEdge;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tapjoy.TJAdUnitConstants;
import defpackage.ak3;
import defpackage.au4;
import defpackage.b69;
import defpackage.c19;
import defpackage.c48;
import defpackage.cj8;
import defpackage.cx8;
import defpackage.d69;
import defpackage.d74;
import defpackage.dj8;
import defpackage.dw8;
import defpackage.e74;
import defpackage.ee6;
import defpackage.ej8;
import defpackage.ewb;
import defpackage.f09;
import defpackage.f60;
import defpackage.g19;
import defpackage.gf8;
import defpackage.hq6;
import defpackage.ht4;
import defpackage.it0;
import defpackage.j2b;
import defpackage.jl9;
import defpackage.jr0;
import defpackage.kw3;
import defpackage.l09;
import defpackage.lt4;
import defpackage.lu0;
import defpackage.lw8;
import defpackage.pr1;
import defpackage.qba;
import defpackage.qwa;
import defpackage.r09;
import defpackage.rs4;
import defpackage.s03;
import defpackage.s62;
import defpackage.t0;
import defpackage.t09;
import defpackage.tv;
import defpackage.ut4;
import defpackage.uv2;
import defpackage.vq5;
import defpackage.wj8;
import defpackage.wx3;
import defpackage.xt4;
import defpackage.xw8;
import defpackage.yg5;
import defpackage.z59;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001GJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u000eJ\u0015\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\nJ\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\nJ\u0015\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0007¢\u0006\u0004\b$\u0010\nJ\u0017\u0010'\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b-\u0010,J\u0015\u0010/\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u0002¢\u0006\u0004\b/\u0010\u0006J\u0015\u00101\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u000b¢\u0006\u0004\b1\u0010\u000eJ\u0017\u00104\u001a\u00020\u00042\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b4\u00105J\u001f\u00109\u001a\u00020\u00042\u000e\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u000106H\u0007¢\u0006\u0004\b9\u0010:R$\u0010B\u001a\u0004\u0018\u00010;8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0016\u0010F\u001a\u0004\u0018\u00010C8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006H"}, d2 = {"Lcom/facebook/react/views/image/ReactImageView;", "Lcom/facebook/drawee/view/GenericDraweeView;", "", "shouldNotify", "", "setShouldNotifyLoadEvents", "(Z)V", "", "blurRadius", "setBlurRadius", "(F)V", "", "backgroundColor", "setBackgroundColor", "(I)V", "borderColor", "setBorderColor", "overlayColor", "setOverlayColor", "borderWidth", "setBorderWidth", "borderRadius", "setBorderRadius", "Ld69;", "scaleType", "setScaleType", "(Ld69;)V", "Landroid/graphics/Shader$TileMode;", "tileMode", "setTileMode", "(Landroid/graphics/Shader$TileMode;)V", "Lcom/facebook/react/views/image/ImageResizeMethod;", "resizeMethod", "setResizeMethod", "(Lcom/facebook/react/views/image/ImageResizeMethod;)V", "multiplier", "setResizeMultiplier", "Lcom/facebook/react/bridge/ReadableArray;", "sources", "setSource", "(Lcom/facebook/react/bridge/ReadableArray;)V", "", "name", "setDefaultSource", "(Ljava/lang/String;)V", "setLoadingIndicatorSource", TJAdUnitConstants.String.ENABLED, "setProgressiveRenderingEnabled", "durationMs", "setFadeDuration", "Lcom/facebook/react/bridge/ReadableMap;", "headers", "setHeaders", "(Lcom/facebook/react/bridge/ReadableMap;)V", "Lpr1;", "Los4;", "controllerListener", "setControllerListener", "(Lpr1;)V", "Lau4;", CampaignEx.JSON_KEY_AD_K, "Lau4;", "getImageSource$ReactAndroid_release", "()Lau4;", "setImageSource$ReactAndroid_release", "(Lau4;)V", "imageSource", "Ldw8;", "getResizeOptions", "()Ldw8;", "resizeOptions", "cj8", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReactImageView extends GenericDraweeView {
    public static final Matrix B = new Matrix();
    public ImageResizeMethod A;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t0 f939h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f940i;
    public final ArrayList j;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public au4 imageSource;
    public au4 l;
    public Drawable m;
    public f60 n;
    public int o;
    public d69 p;
    public Shader.TileMode q;
    public boolean r;
    public cj8 s;
    public yg5 t;
    public ej8 u;
    public pr1 v;
    public int w;
    public boolean x;
    public ReadableMap y;
    public float z;

    public ReactImageView(qba qbaVar, t0 t0Var, Object obj) {
        qbaVar.getClass();
        e74 e74Var = new e74(qbaVar.getResources());
        g19 g19Var = new g19();
        g19Var.c = new float[8];
        Arrays.fill(g19Var.c, 0.0f);
        g19Var.f2823h = true;
        e74Var.p = g19Var;
        d74 d74VarA = e74Var.a();
        super(qbaVar);
        setHierarchy(d74VarA);
        this.f939h = t0Var;
        this.f940i = obj;
        this.j = new ArrayList();
        this.p = b69.w;
        this.q = Shader.TileMode.CLAMP;
        this.w = -1;
        this.z = 1.0f;
        this.A = ImageResizeMethod.AUTO;
        setLegacyVisibilityHandlingEnabled(true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0010, code lost:
    
        if (r1.equals(com.unity3d.ads.BuildConfig.FLAVOR) == false) goto L21;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.facebook.react.modules.fresco.ImageCacheControl d(java.lang.String r1) {
        /*
            if (r1 == 0) goto L39
            int r0 = r1.hashCode()
            switch(r0) {
                case -1564134880: goto L2b;
                case -934641255: goto L1f;
                case 706834161: goto L13;
                case 1544803905: goto La;
                default: goto L9;
            }
        L9:
            goto L33
        La:
            java.lang.String r0 = "default"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L39
            goto L33
        L13:
            java.lang.String r0 = "only-if-cached"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L1c
            goto L33
        L1c:
            com.facebook.react.modules.fresco.ImageCacheControl r1 = com.facebook.react.modules.fresco.ImageCacheControl.ONLY_IF_CACHED
            return r1
        L1f:
            java.lang.String r0 = "reload"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L28
            goto L33
        L28:
            com.facebook.react.modules.fresco.ImageCacheControl r1 = com.facebook.react.modules.fresco.ImageCacheControl.RELOAD
            return r1
        L2b:
            java.lang.String r0 = "force-cache"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L36
        L33:
            com.facebook.react.modules.fresco.ImageCacheControl r1 = com.facebook.react.modules.fresco.ImageCacheControl.DEFAULT
            return r1
        L36:
            com.facebook.react.modules.fresco.ImageCacheControl r1 = com.facebook.react.modules.fresco.ImageCacheControl.FORCE_CACHE
            return r1
        L39:
            com.facebook.react.modules.fresco.ImageCacheControl r1 = com.facebook.react.modules.fresco.ImageCacheControl.DEFAULT
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.image.ReactImageView.d(java.lang.String):com.facebook.react.modules.fresco.ImageCacheControl");
    }

    private final dw8 getResizeOptions() {
        int iRound = Math.round(getWidth() * this.z);
        int iRound2 = Math.round(getHeight() * this.z);
        if (iRound <= 0 || iRound2 <= 0) {
            return null;
        }
        return new dw8(iRound, iRound2);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0203  */
    /* JADX WARN: Code duplicated, block: B:103:0x0207  */
    /* JADX WARN: Code duplicated, block: B:104:0x020e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0220  */
    /* JADX WARN: Code duplicated, block: B:109:0x0224  */
    /* JADX WARN: Code duplicated, block: B:110:0x0231  */
    /* JADX WARN: Code duplicated, block: B:111:0x023d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0241  */
    /* JADX WARN: Code duplicated, block: B:117:0x0254  */
    /* JADX WARN: Code duplicated, block: B:133:0x028e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0292  */
    /* JADX WARN: Code duplicated, block: B:139:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:140:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:142:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:143:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:146:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:150:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:152:0x02de  */
    /* JADX WARN: Code duplicated, block: B:153:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:156:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:159:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:162:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:164:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:165:0x0306  */
    /* JADX WARN: Code duplicated, block: B:166:0x030e  */
    /* JADX WARN: Code duplicated, block: B:168:0x0311  */
    /* JADX WARN: Code duplicated, block: B:169:0x0316  */
    /* JADX WARN: Code duplicated, block: B:172:0x031b  */
    /* JADX WARN: Code duplicated, block: B:175:0x0377 A[LOOP:2: B:173:0x0371->B:175:0x0377, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:178:0x039f  */
    /* JADX WARN: Code duplicated, block: B:181:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:184:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:186:0x03db  */
    /* JADX WARN: Code duplicated, block: B:193:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:195:0x0403  */
    /* JADX WARN: Code duplicated, block: B:196:0x0406 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:197:0x0408  */
    /* JADX WARN: Code duplicated, block: B:200:0x040e  */
    /* JADX WARN: Code duplicated, block: B:202:0x0419  */
    /* JADX WARN: Code duplicated, block: B:203:0x0420  */
    /* JADX WARN: Code duplicated, block: B:212:0x02ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0132  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:95:0x01da  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f7  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void e() {
        ee6 ee6Var;
        au4 au4Var;
        boolean z;
        d74 hierarchy;
        d69 d69Var;
        Resources resources;
        z59 z59VarF;
        ak3 ak3Var;
        Drawable drawable;
        f60 f60Var;
        g19 g19Var;
        int i2;
        int i3;
        au4 au4Var2;
        Uri uri;
        ImageCacheControl imageCacheControl;
        ImageRequest$RequestLevel imageRequest$RequestLevel;
        ArrayList arrayList;
        yg5 yg5Var;
        cj8 cj8Var;
        int size;
        c48 hq6Var;
        dw8 resizeOptions;
        xt4 xt4VarD;
        l09 l09Var;
        ImageResizeMethod imageResizeMethod;
        ImageResizeMethod imageResizeMethod2;
        t0 t0Var;
        Object obj;
        au4 au4Var3;
        ej8 ej8Var;
        pr1 pr1Var;
        d74 hierarchy2;
        ej8 ej8Var2;
        xt4 xt4VarD2;
        jl9 jl9VarW;
        Iterator it;
        int i4;
        f09 f09Var;
        ColorDrawable colorDrawable;
        Drawable drawable2;
        int i5;
        s03 s03VarE;
        g19 g19Var2;
        Object drawable3;
        Drawable drawable4;
        b69 b69Var;
        z59 z59VarF2;
        d69 d69Var2;
        z59 z59VarF3;
        if (this.r) {
            ArrayList arrayList2 = this.j;
            if (arrayList2.size() <= 1 || (getWidth() > 0 && getHeight() > 0)) {
                this.imageSource = null;
                if (!arrayList2.isEmpty()) {
                    if (arrayList2.size() > 1) {
                        int width = getWidth();
                        int height = getHeight();
                        arrayList2.getClass();
                        if (arrayList2.isEmpty()) {
                            ee6Var = new ee6(4, null, null);
                        } else if (arrayList2.size() == 1) {
                            ee6Var = new ee6(4, (au4) arrayList2.get(0), null);
                        } else if (width <= 0 || height <= 0) {
                            ee6Var = new ee6(4, null, null);
                        } else {
                            lt4 lt4Var = lt4.o;
                            gf8.l(lt4Var, "ImagePipelineFactory was not initialized!");
                            ht4 ht4VarE = lt4Var.e();
                            ht4VarE.getClass();
                            double d = ((double) (width * height)) * 1.0d;
                            int size2 = arrayList2.size();
                            double d2 = Double.MAX_VALUE;
                            au4 au4Var4 = null;
                            double d3 = Double.MAX_VALUE;
                            au4 au4Var5 = null;
                            int i6 = 0;
                            while (i6 < size2) {
                                Object obj2 = arrayList2.get(i6);
                                i6++;
                                au4 au4Var6 = (au4) obj2;
                                double d4 = d;
                                double d5 = au4Var6.d;
                                Uri uri2 = au4Var6.c;
                                double dAbs = Math.abs(1.0d - (d5 / d4));
                                if (dAbs < d2) {
                                    au4Var5 = au4Var6;
                                    d2 = dAbs;
                                }
                                if (dAbs < d3 && au4Var6.b != ImageCacheControl.RELOAD) {
                                    if ((uri2 == null ? false : ht4VarE.f.e(new kw3(uri2, 5))) || ht4VarE.b(uri2, ImageRequest$CacheChoice.SMALL) || ht4VarE.b(uri2, ImageRequest$CacheChoice.DEFAULT) || ht4VarE.b(uri2, ImageRequest$CacheChoice.DYNAMIC)) {
                                        au4Var4 = au4Var6;
                                        d3 = dAbs;
                                    }
                                }
                                d = d4;
                            }
                            if (au4Var4 != null && au4Var5 != null && Intrinsics.b(au4Var4.a, au4Var5.a)) {
                                au4Var4 = null;
                            }
                            ee6Var = new ee6(4, au4Var5, au4Var4);
                        }
                        this.imageSource = (au4) ee6Var.b;
                        this.l = (au4) ee6Var.c;
                    }
                    au4Var = this.imageSource;
                    if (au4Var == null) {
                        return;
                    }
                    Uri uri3 = au4Var.c;
                    int i7 = dj8.$EnumSwitchMapping$1[this.A.ordinal()];
                    z = i7 != 1 ? "content".equals(qwa.b(uri3)) || "file".equals(qwa.b(uri3)) : i7 == 2;
                    if (z || (getWidth() > 0 && getHeight() > 0)) {
                        if (this.q != Shader.TileMode.CLAMP || (getWidth() > 0 && getHeight() > 0)) {
                            hierarchy = getHierarchy();
                            d69Var = this.p;
                            hierarchy.getClass();
                            resources = hierarchy.b;
                            d69Var.getClass();
                            z59VarF = hierarchy.f(2);
                            if (!tv.k(z59VarF.d, d69Var)) {
                                z59VarF.d = d69Var;
                                z59VarF.w();
                                z59VarF.invalidateSelf();
                            }
                            ak3Var = hierarchy.e;
                            drawable = this.m;
                            if (drawable != null) {
                                d69Var2 = this.p;
                                hierarchy.e(1).m(ewb.c(drawable, hierarchy.c, resources));
                                z59VarF3 = hierarchy.f(1);
                                d69Var2.getClass();
                                if (!tv.k(z59VarF3.d, d69Var2)) {
                                    z59VarF3.d = d69Var2;
                                    z59VarF3.w();
                                    z59VarF3.invalidateSelf();
                                }
                            }
                            f60Var = this.n;
                            if (f60Var != null) {
                                b69Var = b69.v;
                                hierarchy.e(1).m(ewb.c(f60Var, hierarchy.c, resources));
                                z59VarF2 = hierarchy.f(1);
                                if (!tv.k(z59VarF2.d, b69Var)) {
                                    z59VarF2.d = b69Var;
                                    z59VarF2.w();
                                    z59VarF2.invalidateSelf();
                                }
                            }
                            g19Var = hierarchy.c;
                            if (g19Var != null) {
                                i4 = this.o;
                                if (i4 != 0) {
                                    g19Var.d = i4;
                                    g19Var.a = RoundingParams$RoundingMethod.OVERLAY_COLOR;
                                } else {
                                    g19Var.a = RoundingParams$RoundingMethod.BITMAP_ONLY;
                                }
                                hierarchy.c = g19Var;
                                f09Var = hierarchy.d;
                                colorDrawable = ewb.a;
                                drawable2 = f09Var.a;
                                if (g19Var.a == RoundingParams$RoundingMethod.OVERLAY_COLOR) {
                                    if (drawable2 instanceof c19) {
                                        c19 c19Var = (c19) drawable2;
                                        ewb.b(c19Var, g19Var);
                                        c19Var.l = g19Var.d;
                                        c19Var.invalidateSelf();
                                    } else {
                                        f09Var.v(ewb.d(f09Var.v(colorDrawable), g19Var));
                                    }
                                } else if (drawable2 instanceof c19) {
                                    f09Var.v(((c19) drawable2).v(colorDrawable));
                                    colorDrawable.setCallback(null);
                                }
                                for (i5 = 0; i5 < ak3Var.c.length; i5++) {
                                    s03VarE = hierarchy.e(i5);
                                    g19Var2 = hierarchy.c;
                                    while (true) {
                                        drawable3 = s03VarE.getDrawable();
                                        if (drawable3 == s03VarE || !(drawable3 instanceof s03)) {
                                            break;
                                        } else {
                                            s03VarE = (s03) drawable3;
                                        }
                                    }
                                    drawable4 = s03VarE.getDrawable();
                                    if (g19Var2 == null && g19Var2.a == RoundingParams$RoundingMethod.BITMAP_ONLY) {
                                        if (drawable4 instanceof r09) {
                                            ewb.b((r09) drawable4, g19Var2);
                                        } else if (drawable4 != 0) {
                                            s03VarE.m(ewb.a);
                                            s03VarE.m(ewb.a(drawable4, g19Var2, resources));
                                        }
                                    } else if (drawable4 instanceof r09) {
                                        r09 r09Var = (r09) drawable4;
                                        r09Var.a(false);
                                        r09Var.f();
                                        r09Var.c(0.0f, 0);
                                        r09Var.e(0.0f);
                                        r09Var.s();
                                        r09Var.g(false);
                                        int i8 = t09.D;
                                        r09Var.h();
                                    }
                                }
                            }
                            i2 = this.w;
                            if (i2 >= 0) {
                                i3 = i2;
                            } else if (au4Var.e) {
                                i3 = 0;
                            } else {
                                i3 = 300;
                            }
                            ak3Var.l = i3;
                            if (ak3Var.k == 1) {
                                ak3Var.k = 0;
                            }
                            au4Var2 = this.imageSource;
                            if (au4Var2 != null) {
                                uri = au4Var2.c;
                                imageCacheControl = au4Var2.b;
                                if (dj8.$EnumSwitchMapping$0[imageCacheControl.ordinal()] == 1) {
                                    imageRequest$RequestLevel = ImageRequest$RequestLevel.DISK_CACHE;
                                } else {
                                    imageRequest$RequestLevel = ImageRequest$RequestLevel.FULL_FETCH;
                                }
                                arrayList = new ArrayList();
                                yg5Var = this.t;
                                if (yg5Var != null) {
                                    arrayList.add(yg5Var);
                                }
                                cj8Var = this.s;
                                if (cj8Var != null) {
                                    arrayList.add(cj8Var);
                                }
                                size = arrayList.size();
                                if (size != 0) {
                                    hq6Var = null;
                                } else if (size != 1) {
                                    hq6Var = new hq6(arrayList);
                                } else {
                                    hq6Var = (c48) arrayList.get(0);
                                }
                                if (z) {
                                    resizeOptions = getResizeOptions();
                                } else {
                                    resizeOptions = null;
                                }
                                if (imageCacheControl == ImageCacheControl.RELOAD) {
                                    lt4 lt4Var2 = lt4.o;
                                    gf8.l(lt4Var2, "ImagePipelineFactory was not initialized!");
                                    ht4 ht4VarE2 = lt4Var2.e();
                                    ht4VarE2.getClass();
                                    uri.getClass();
                                    kw3 kw3Var = new kw3(uri, 5);
                                    ht4VarE2.f.b(kw3Var);
                                    ht4VarE2.g.b(kw3Var);
                                    ut4 ut4VarA = xt4.d(uri).a();
                                    ht4VarE2.f2955h.getClass();
                                    jl9VarW = s62.w(ut4VarA.b);
                                    Object obj3 = ht4VarE2.c.get();
                                    obj3.getClass();
                                    uv2 uv2Var = (uv2) obj3;
                                    uv2Var.b().d(jl9VarW);
                                    uv2Var.c().d(jl9VarW);
                                    it = uv2Var.a().entrySet().iterator();
                                    while (it.hasNext()) {
                                        ((it0) ((Map.Entry) it.next()).getValue()).d(jl9VarW);
                                    }
                                }
                                xt4VarD = xt4.d(uri);
                                xt4VarD.k = hq6Var;
                                xt4VarD.d = resizeOptions;
                                l09Var = l09.c;
                                xt4VarD.e = l09Var;
                                xt4VarD.f4585h = this.x;
                                xt4VarD.b = imageRequest$RequestLevel;
                                imageResizeMethod = this.A;
                                imageResizeMethod2 = ImageResizeMethod.NONE;
                                if (imageResizeMethod == imageResizeMethod2) {
                                    xt4VarD.m = DownsampleMode.NEVER;
                                }
                                wj8 wj8Var = new wj8(xt4VarD, this.y, imageCacheControl);
                                t0Var = this.f939h;
                                t0Var.getClass();
                                t0Var.b();
                                t0Var.c = wj8Var;
                                t0Var.f = true;
                                t0Var.g = getController();
                                obj = this.f940i;
                                if (obj != null) {
                                    t0Var.b = obj;
                                }
                                au4Var3 = this.l;
                                if (au4Var3 != null) {
                                    xt4VarD2 = xt4.d(au4Var3.c);
                                    xt4VarD2.k = hq6Var;
                                    xt4VarD2.d = resizeOptions;
                                    xt4VarD2.e = l09Var;
                                    xt4VarD2.f4585h = this.x;
                                    if (this.A == imageResizeMethod2) {
                                        xt4VarD2.m = DownsampleMode.NEVER;
                                    }
                                    t0Var.d = xt4VarD2.a();
                                }
                                ej8Var = this.u;
                                if (ej8Var != null || this.v == null) {
                                    pr1Var = this.v;
                                    if (pr1Var != null) {
                                        t0Var.e = pr1Var;
                                    } else if (ej8Var != null) {
                                        t0Var.e = ej8Var;
                                    }
                                } else {
                                    wx3 wx3Var = new wx3();
                                    wx3Var.a(this.u);
                                    wx3Var.a(this.v);
                                    t0Var.e = wx3Var;
                                }
                                if (this.u != null) {
                                    hierarchy2 = getHierarchy();
                                    ej8Var2 = this.u;
                                    if (ej8Var2 == null) {
                                        hierarchy2.e.d(null, 3);
                                    } else {
                                        hierarchy2.e(3).m(ewb.c(ej8Var2, hierarchy2.c, hierarchy2.b));
                                    }
                                }
                                setController(t0Var.a());
                                t0Var.b();
                            }
                            this.r = false;
                        }
                        return;
                    }
                    return;
                }
                Context context = getContext();
                context.getClass();
                arrayList2.add(new au4(context, "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNkYAAAAAYAAjCB0C8AAAAASUVORK5CYII=", ImageCacheControl.DEFAULT, 12));
                this.imageSource = (au4) arrayList2.get(0);
                au4Var = this.imageSource;
                if (au4Var == null) {
                    return;
                }
                Uri uri4 = au4Var.c;
                int i9 = dj8.$EnumSwitchMapping$1[this.A.ordinal()];
                if (i9 != 1) {
                }
                if (z) {
                }
                if (this.q != Shader.TileMode.CLAMP) {
                }
                hierarchy = getHierarchy();
                d69Var = this.p;
                hierarchy.getClass();
                resources = hierarchy.b;
                d69Var.getClass();
                z59VarF = hierarchy.f(2);
                if (!tv.k(z59VarF.d, d69Var)) {
                    z59VarF.d = d69Var;
                    z59VarF.w();
                    z59VarF.invalidateSelf();
                }
                ak3Var = hierarchy.e;
                drawable = this.m;
                if (drawable != null) {
                    d69Var2 = this.p;
                    hierarchy.e(1).m(ewb.c(drawable, hierarchy.c, resources));
                    z59VarF3 = hierarchy.f(1);
                    d69Var2.getClass();
                    if (!tv.k(z59VarF3.d, d69Var2)) {
                        z59VarF3.d = d69Var2;
                        z59VarF3.w();
                        z59VarF3.invalidateSelf();
                    }
                }
                f60Var = this.n;
                if (f60Var != null) {
                    b69Var = b69.v;
                    hierarchy.e(1).m(ewb.c(f60Var, hierarchy.c, resources));
                    z59VarF2 = hierarchy.f(1);
                    if (!tv.k(z59VarF2.d, b69Var)) {
                        z59VarF2.d = b69Var;
                        z59VarF2.w();
                        z59VarF2.invalidateSelf();
                    }
                }
                g19Var = hierarchy.c;
                if (g19Var != null) {
                    i4 = this.o;
                    if (i4 != 0) {
                        g19Var.d = i4;
                        g19Var.a = RoundingParams$RoundingMethod.OVERLAY_COLOR;
                    } else {
                        g19Var.a = RoundingParams$RoundingMethod.BITMAP_ONLY;
                    }
                    hierarchy.c = g19Var;
                    f09Var = hierarchy.d;
                    colorDrawable = ewb.a;
                    drawable2 = f09Var.a;
                    if (g19Var.a == RoundingParams$RoundingMethod.OVERLAY_COLOR) {
                        if (drawable2 instanceof c19) {
                            c19 c19Var2 = (c19) drawable2;
                            ewb.b(c19Var2, g19Var);
                            c19Var2.l = g19Var.d;
                            c19Var2.invalidateSelf();
                        } else {
                            f09Var.v(ewb.d(f09Var.v(colorDrawable), g19Var));
                        }
                    } else if (drawable2 instanceof c19) {
                        f09Var.v(((c19) drawable2).v(colorDrawable));
                        colorDrawable.setCallback(null);
                    }
                    while (i5 < ak3Var.c.length) {
                        s03VarE = hierarchy.e(i5);
                        g19Var2 = hierarchy.c;
                        while (true) {
                            drawable3 = s03VarE.getDrawable();
                            if (drawable3 == s03VarE) {
                                break;
                            }
                            break;
                            break;
                            s03VarE = (s03) drawable3;
                        }
                        drawable4 = s03VarE.getDrawable();
                        if (g19Var2 == null) {
                            if (drawable4 instanceof r09) {
                                r09 r09Var2 = (r09) drawable4;
                                r09Var2.a(false);
                                r09Var2.f();
                                r09Var2.c(0.0f, 0);
                                r09Var2.e(0.0f);
                                r09Var2.s();
                                r09Var2.g(false);
                                int i10 = t09.D;
                                r09Var2.h();
                            }
                        } else if (drawable4 instanceof r09) {
                            r09 r09Var3 = (r09) drawable4;
                            r09Var3.a(false);
                            r09Var3.f();
                            r09Var3.c(0.0f, 0);
                            r09Var3.e(0.0f);
                            r09Var3.s();
                            r09Var3.g(false);
                            int i11 = t09.D;
                            r09Var3.h();
                        }
                    }
                }
                i2 = this.w;
                if (i2 >= 0) {
                    i3 = i2;
                } else if (au4Var.e) {
                    i3 = 0;
                } else {
                    i3 = 300;
                }
                ak3Var.l = i3;
                if (ak3Var.k == 1) {
                    ak3Var.k = 0;
                }
                au4Var2 = this.imageSource;
                if (au4Var2 != null) {
                    uri = au4Var2.c;
                    imageCacheControl = au4Var2.b;
                    if (dj8.$EnumSwitchMapping$0[imageCacheControl.ordinal()] == 1) {
                        imageRequest$RequestLevel = ImageRequest$RequestLevel.DISK_CACHE;
                    } else {
                        imageRequest$RequestLevel = ImageRequest$RequestLevel.FULL_FETCH;
                    }
                    arrayList = new ArrayList();
                    yg5Var = this.t;
                    if (yg5Var != null) {
                        arrayList.add(yg5Var);
                    }
                    cj8Var = this.s;
                    if (cj8Var != null) {
                        arrayList.add(cj8Var);
                    }
                    size = arrayList.size();
                    if (size != 0) {
                        hq6Var = null;
                    } else if (size != 1) {
                        hq6Var = new hq6(arrayList);
                    } else {
                        hq6Var = (c48) arrayList.get(0);
                    }
                    if (z) {
                        resizeOptions = getResizeOptions();
                    } else {
                        resizeOptions = null;
                    }
                    if (imageCacheControl == ImageCacheControl.RELOAD) {
                        lt4 lt4Var3 = lt4.o;
                        gf8.l(lt4Var3, "ImagePipelineFactory was not initialized!");
                        ht4 ht4VarE3 = lt4Var3.e();
                        ht4VarE3.getClass();
                        uri.getClass();
                        kw3 kw3Var2 = new kw3(uri, 5);
                        ht4VarE3.f.b(kw3Var2);
                        ht4VarE3.g.b(kw3Var2);
                        ut4 ut4VarA2 = xt4.d(uri).a();
                        ht4VarE3.f2955h.getClass();
                        jl9VarW = s62.w(ut4VarA2.b);
                        Object obj4 = ht4VarE3.c.get();
                        obj4.getClass();
                        uv2 uv2Var2 = (uv2) obj4;
                        uv2Var2.b().d(jl9VarW);
                        uv2Var2.c().d(jl9VarW);
                        it = uv2Var2.a().entrySet().iterator();
                        while (it.hasNext()) {
                            ((it0) ((Map.Entry) it.next()).getValue()).d(jl9VarW);
                        }
                    }
                    xt4VarD = xt4.d(uri);
                    xt4VarD.k = hq6Var;
                    xt4VarD.d = resizeOptions;
                    l09Var = l09.c;
                    xt4VarD.e = l09Var;
                    xt4VarD.f4585h = this.x;
                    xt4VarD.b = imageRequest$RequestLevel;
                    imageResizeMethod = this.A;
                    imageResizeMethod2 = ImageResizeMethod.NONE;
                    if (imageResizeMethod == imageResizeMethod2) {
                        xt4VarD.m = DownsampleMode.NEVER;
                    }
                    wj8 wj8Var2 = new wj8(xt4VarD, this.y, imageCacheControl);
                    t0Var = this.f939h;
                    t0Var.getClass();
                    t0Var.b();
                    t0Var.c = wj8Var2;
                    t0Var.f = true;
                    t0Var.g = getController();
                    obj = this.f940i;
                    if (obj != null) {
                        t0Var.b = obj;
                    }
                    au4Var3 = this.l;
                    if (au4Var3 != null) {
                        xt4VarD2 = xt4.d(au4Var3.c);
                        xt4VarD2.k = hq6Var;
                        xt4VarD2.d = resizeOptions;
                        xt4VarD2.e = l09Var;
                        xt4VarD2.f4585h = this.x;
                        if (this.A == imageResizeMethod2) {
                            xt4VarD2.m = DownsampleMode.NEVER;
                        }
                        t0Var.d = xt4VarD2.a();
                    }
                    ej8Var = this.u;
                    if (ej8Var != null) {
                        pr1Var = this.v;
                        if (pr1Var != null) {
                            t0Var.e = pr1Var;
                        } else if (ej8Var != null) {
                            t0Var.e = ej8Var;
                        }
                    } else {
                        pr1Var = this.v;
                        if (pr1Var != null) {
                            t0Var.e = pr1Var;
                        } else if (ej8Var != null) {
                            t0Var.e = ej8Var;
                        }
                    }
                    if (this.u != null) {
                        hierarchy2 = getHierarchy();
                        ej8Var2 = this.u;
                        if (ej8Var2 == null) {
                            hierarchy2.e.d(null, 3);
                        } else {
                            hierarchy2.e(3).m(ewb.c(ej8Var2, hierarchy2.c, hierarchy2.b));
                        }
                    }
                    setController(t0Var.a());
                    t0Var.b();
                }
                this.r = false;
            }
        }
    }

    @Nullable
    /* JADX INFO: renamed from: getImageSource$ReactAndroid_release, reason: from getter */
    public final au4 getImageSource() {
        return this.imageSource;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        lu0.p(this, canvas);
        try {
            super.onDraw(canvas);
        } catch (RuntimeException e) {
            if (this.u != null) {
                Context context = getContext();
                context.getClass();
                EventDispatcher eventDispatcherS = jr0.s((ReactContext) context, getId());
                if (eventDispatcherS != null) {
                    eventDispatcherS.d(new rs4(jr0.y(this), getId(), 1, e.getMessage(), null, 0, 0, 0, 0));
                }
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        boolean z = true;
        if (!this.r && this.j.size() <= 1 && this.q == Shader.TileMode.CLAMP) {
            z = false;
        }
        this.r = z;
        e();
    }

    @Override // android.view.View
    public void setBackgroundColor(int backgroundColor) {
        lu0.n0(this, Integer.valueOf(backgroundColor));
    }

    public final void setBlurRadius(float blurRadius) {
        int iU = ((int) jr0.U(blurRadius)) / 2;
        this.t = iU == 0 ? null : new yg5(iU);
        this.r = true;
    }

    public final void setBorderColor(int borderColor) {
        lu0.o0(this, LogicalEdge.ALL, Integer.valueOf(borderColor));
    }

    public final void setBorderRadius(float borderRadius) {
        lu0.p0(this, BorderRadiusProp.BORDER_RADIUS, Float.isNaN(borderRadius) ? null : new vq5(jr0.S(borderRadius), LengthPercentageType.POINT));
    }

    public final void setBorderWidth(float borderWidth) {
        lu0.r0(this, LogicalEdge.ALL, Float.valueOf(borderWidth));
    }

    public final void setControllerListener(@Nullable pr1 controllerListener) {
        this.v = controllerListener;
        this.r = true;
        e();
    }

    public final void setDefaultSource(@Nullable String name) {
        Context context = getContext();
        context.getClass();
        int iA = lw8.a(context, name);
        Drawable drawableA = null;
        if (iA > 0) {
            Resources resources = context.getResources();
            ThreadLocal threadLocal = cx8.a;
            drawableA = xw8.a(resources, iA, null);
        }
        if (Intrinsics.b(this.m, drawableA)) {
            return;
        }
        this.m = drawableA;
        this.r = true;
    }

    public final void setFadeDuration(int durationMs) {
        this.w = durationMs;
    }

    public final void setHeaders(@Nullable ReadableMap headers) {
        this.y = headers;
    }

    public final void setImageSource$ReactAndroid_release(@Nullable au4 au4Var) {
        this.imageSource = au4Var;
    }

    public final void setLoadingIndicatorSource(@Nullable String name) {
        Drawable drawableA;
        Context context = getContext();
        context.getClass();
        int iA = lw8.a(context, name);
        if (iA > 0) {
            Resources resources = context.getResources();
            ThreadLocal threadLocal = cx8.a;
            drawableA = xw8.a(resources, iA, null);
        } else {
            drawableA = null;
        }
        f60 f60Var = drawableA != null ? new f60(drawableA, 1000) : null;
        if (Intrinsics.b(this.n, f60Var)) {
            return;
        }
        this.n = f60Var;
        this.r = true;
    }

    public final void setOverlayColor(int overlayColor) {
        if (this.o != overlayColor) {
            this.o = overlayColor;
            this.r = true;
        }
    }

    public final void setProgressiveRenderingEnabled(boolean enabled) {
        this.x = enabled;
    }

    public final void setResizeMethod(@NotNull ImageResizeMethod resizeMethod) {
        resizeMethod.getClass();
        if (this.A != resizeMethod) {
            this.A = resizeMethod;
            this.r = true;
        }
    }

    public final void setResizeMultiplier(float multiplier) {
        if (Math.abs(this.z - multiplier) > 9.999999747378752E-5d) {
            this.z = multiplier;
            this.r = true;
        }
    }

    public final void setScaleType(@NotNull d69 scaleType) {
        scaleType.getClass();
        if (this.p != scaleType) {
            this.p = scaleType;
            this.r = true;
        }
    }

    public final void setShouldNotifyLoadEvents(boolean shouldNotify) {
        if (shouldNotify == (this.u != null)) {
            return;
        }
        if (shouldNotify) {
            Context context = getContext();
            context.getClass();
            this.u = new ej8(jr0.s((ReactContext) context, getId()), this);
        } else {
            this.u = null;
        }
        this.r = true;
    }

    public final void setSource(@Nullable ReadableArray sources) {
        ArrayList arrayList = new ArrayList();
        if (sources == null || sources.size() == 0) {
            Context context = getContext();
            context.getClass();
            arrayList.add(new au4(context, "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNkYAAAAAYAAjCB0C8AAAAASUVORK5CYII=", ImageCacheControl.DEFAULT, 12));
        } else {
            if (sources.size() == 1) {
                ReadableMap map = sources.getMap(0);
                if (map == null) {
                    j2b.h("Required value was null.");
                    return;
                }
                ImageCacheControl imageCacheControlD = d(map.getString("cache"));
                Context context2 = getContext();
                context2.getClass();
                au4 au4Var = new au4(context2, map.getString("uri"), imageCacheControlD, 12);
                if (Intrinsics.b(Uri.EMPTY, au4Var.c)) {
                    map.getString("uri");
                    Context context3 = getContext();
                    context3.getClass();
                    au4Var = new au4(context3, "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNkYAAAAAYAAjCB0C8AAAAASUVORK5CYII=", ImageCacheControl.DEFAULT, 12);
                }
                arrayList.add(au4Var);
            } else {
                int size = sources.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ReadableMap map2 = sources.getMap(i2);
                    if (map2 != null) {
                        ImageCacheControl imageCacheControlD2 = d(map2.getString("cache"));
                        Context context4 = getContext();
                        context4.getClass();
                        au4 au4Var2 = new au4(context4, map2.getString("uri"), map2.getDouble(TJAdUnitConstants.String.WIDTH), map2.getDouble(TJAdUnitConstants.String.HEIGHT), imageCacheControlD2);
                        if (Intrinsics.b(Uri.EMPTY, au4Var2.c)) {
                            map2.getString("uri");
                            Context context5 = getContext();
                            context5.getClass();
                            au4Var2 = new au4(context5, "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNkYAAAAAYAAjCB0C8AAAAASUVORK5CYII=", ImageCacheControl.DEFAULT, 12);
                        }
                        arrayList.add(au4Var2);
                    }
                }
            }
        }
        ArrayList arrayList2 = this.j;
        if (Intrinsics.b(arrayList2, arrayList)) {
            return;
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        this.r = true;
    }

    public final void setTileMode(@NotNull Shader.TileMode tileMode) {
        tileMode.getClass();
        if (this.q != tileMode) {
            this.q = tileMode;
            this.s = tileMode != Shader.TileMode.CLAMP ? new cj8(this) : null;
            this.r = true;
        }
    }
}
