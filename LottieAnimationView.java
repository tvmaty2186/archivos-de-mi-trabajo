package com.airbnb.lottie;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.newleaf.app.android.victor.R;
import defpackage.a26;
import defpackage.ao7;
import defpackage.cm1;
import defpackage.cs4;
import defpackage.dz5;
import defpackage.fl6;
import defpackage.g26;
import defpackage.ie8;
import defpackage.j72;
import defpackage.jl5;
import defpackage.k26;
import defpackage.k9a;
import defpackage.kl9;
import defpackage.ll;
import defpackage.lw3;
import defpackage.mna;
import defpackage.n16;
import defpackage.n26;
import defpackage.o16;
import defpackage.o26;
import defpackage.p52;
import defpackage.pq1;
import defpackage.q26;
import defpackage.qu3;
import defpackage.r26;
import defpackage.t26;
import defpackage.tr4;
import defpackage.um5;
import defpackage.v16;
import defpackage.v26;
import defpackage.x16;
import defpackage.xl5;
import defpackage.zg0;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class LottieAnimationView extends AppCompatImageView {
    public static final n16 n = new n16();
    public final o16 a;
    public final o16 b;
    public n26 c;
    public int d;
    public final b e;
    public String f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f475h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f476i;
    public boolean j;
    public final HashSet k;
    public final HashSet l;
    public t26 m;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class UserActionTaken {
        public static final UserActionTaken PLAY_OPTION;
        public static final UserActionTaken SET_ANIMATION;
        public static final UserActionTaken SET_IMAGE_ASSETS;
        public static final UserActionTaken SET_PROGRESS;
        public static final UserActionTaken SET_REPEAT_COUNT;
        public static final UserActionTaken SET_REPEAT_MODE;
        public static final /* synthetic */ UserActionTaken[] a;

        static {
            UserActionTaken userActionTaken = new UserActionTaken("SET_ANIMATION", 0);
            SET_ANIMATION = userActionTaken;
            UserActionTaken userActionTaken2 = new UserActionTaken("SET_PROGRESS", 1);
            SET_PROGRESS = userActionTaken2;
            UserActionTaken userActionTaken3 = new UserActionTaken("SET_REPEAT_MODE", 2);
            SET_REPEAT_MODE = userActionTaken3;
            UserActionTaken userActionTaken4 = new UserActionTaken("SET_REPEAT_COUNT", 3);
            SET_REPEAT_COUNT = userActionTaken4;
            UserActionTaken userActionTaken5 = new UserActionTaken("SET_IMAGE_ASSETS", 4);
            SET_IMAGE_ASSETS = userActionTaken5;
            UserActionTaken userActionTaken6 = new UserActionTaken("PLAY_OPTION", 5);
            PLAY_OPTION = userActionTaken6;
            a = new UserActionTaken[]{userActionTaken, userActionTaken2, userActionTaken3, userActionTaken4, userActionTaken5, userActionTaken6};
        }

        public static UserActionTaken valueOf(String str) {
            return (UserActionTaken) Enum.valueOf(UserActionTaken.class, str);
        }

        public static UserActionTaken[] values() {
            return (UserActionTaken[]) a.clone();
        }
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.a = new o16(this, 1);
        this.b = new o16(this, 0);
        this.d = 0;
        this.e = new b();
        this.f475h = false;
        this.f476i = false;
        this.j = true;
        this.k = new HashSet();
        this.l = new HashSet();
        g(null, R.attr.lottieAnimationViewStyle);
    }

    private void setCompositionTask(t26 t26Var) {
        r26 r26Var = t26Var.d;
        b bVar = this.e;
        if (r26Var != null && bVar == getDrawable() && bVar.a == r26Var.a) {
            return;
        }
        this.k.add(UserActionTaken.SET_ANIMATION);
        this.e.d();
        e();
        t26Var.b(this.a);
        t26Var.a(this.b);
        this.m = t26Var;
    }

    public final void c(Animator.AnimatorListener animatorListener) {
        this.e.b.addListener(animatorListener);
    }

    public final void d() {
        this.f476i = false;
        this.k.add(UserActionTaken.PLAY_OPTION);
        b bVar = this.e;
        bVar.g.clear();
        bVar.b.cancel();
        if (bVar.isVisible()) {
            return;
        }
        bVar.f = LottieDrawable$OnVisibleAction.NONE;
    }

    public final void e() {
        t26 t26Var = this.m;
        if (t26Var != null) {
            o16 o16Var = this.a;
            synchronized (t26Var) {
                t26Var.a.remove(o16Var);
            }
            t26 t26Var2 = this.m;
            o16 o16Var2 = this.b;
            synchronized (t26Var2) {
                t26Var2.b.remove(o16Var2);
            }
        }
    }

    public final void f(boolean z) {
        boolean zRemove;
        LottieFeatureFlag lottieFeatureFlag = LottieFeatureFlag.MergePathsApi19;
        b bVar = this.e;
        HashSet hashSet = (HashSet) bVar.o.b;
        if (!z) {
            zRemove = hashSet.remove(lottieFeatureFlag);
        } else if (Build.VERSION.SDK_INT < lottieFeatureFlag.minRequiredSdkVersion) {
            dz5.b(String.format("%s is not supported pre SDK %d", lottieFeatureFlag.name(), Integer.valueOf(lottieFeatureFlag.minRequiredSdkVersion)));
            zRemove = false;
        } else {
            zRemove = hashSet.add(lottieFeatureFlag);
        }
        if (bVar.a == null || !zRemove) {
            return;
        }
        bVar.c();
    }

    public final void g(AttributeSet attributeSet, int i2) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, ie8.a, i2, 0);
        this.j = typedArrayObtainStyledAttributes.getBoolean(4, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(16);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(11);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(21);
        if (zHasValue && zHasValue2) {
            zg0.p("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
            return;
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(16, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(11);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(21)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(10, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            this.f476i = true;
        }
        boolean z = typedArrayObtainStyledAttributes.getBoolean(14, false);
        b bVar = this.e;
        if (z) {
            bVar.b.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(19)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(19, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(18)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(18, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(20)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(20, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(6, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            setClipTextToBoundingBox(typedArrayObtainStyledAttributes.getBoolean(5, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(8)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(8));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(13));
        boolean zHasValue4 = typedArrayObtainStyledAttributes.hasValue(15);
        float f = typedArrayObtainStyledAttributes.getFloat(15, 0.0f);
        if (zHasValue4) {
            this.k.add(UserActionTaken.SET_PROGRESS);
        }
        bVar.w(f);
        f(typedArrayObtainStyledAttributes.getBoolean(9, false));
        setApplyingOpacityToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(0, false));
        setApplyingShadowToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(1, true));
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            bVar.a(new xl5("**"), q26.F, new j72(new kl9(pq1.getColorStateList(getContext(), typedArrayObtainStyledAttributes.getResourceId(7, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(17)) {
            RenderMode renderMode = RenderMode.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(17, renderMode.ordinal());
            if (iOrdinal >= RenderMode.values().length) {
                iOrdinal = renderMode.ordinal();
            }
            setRenderMode(RenderMode.values()[iOrdinal]);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            AsyncUpdates asyncUpdates = AsyncUpdates.AUTOMATIC;
            int iOrdinal2 = typedArrayObtainStyledAttributes.getInt(2, asyncUpdates.ordinal());
            if (iOrdinal2 >= RenderMode.values().length) {
                iOrdinal2 = asyncUpdates.ordinal();
            }
            setAsyncUpdates(AsyncUpdates.values()[iOrdinal2]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(12, false));
        if (typedArrayObtainStyledAttributes.hasValue(22)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(22, false));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public AsyncUpdates getAsyncUpdates() {
        AsyncUpdates asyncUpdates = this.e.O;
        return asyncUpdates != null ? asyncUpdates : um5.a;
    }

    public boolean getAsyncUpdatesEnabled() {
        AsyncUpdates asyncUpdates = this.e.O;
        if (asyncUpdates == null) {
            asyncUpdates = um5.a;
        }
        return asyncUpdates == AsyncUpdates.ENABLED;
    }

    public boolean getClipTextToBoundingBox() {
        return this.e.x;
    }

    public boolean getClipToCompositionBounds() {
        return this.e.q;
    }

    @Nullable
    public v16 getComposition() {
        Drawable drawable = getDrawable();
        b bVar = this.e;
        if (drawable == bVar) {
            return bVar.a;
        }
        return null;
    }

    public long getDuration() {
        v16 composition = getComposition();
        if (composition != null) {
            return (long) composition.b();
        }
        return 0L;
    }

    public int getFrame() {
        return (int) this.e.b.f4340h;
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.e.f478i;
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.e.p;
    }

    public float getMaxFrame() {
        return this.e.b.f();
    }

    public float getMinFrame() {
        return this.e.b.g();
    }

    @Nullable
    public ao7 getPerformanceTracker() {
        v16 v16Var = this.e.a;
        if (v16Var != null) {
            return v16Var.a;
        }
        return null;
    }

    public float getProgress() {
        return this.e.b.e();
    }

    public RenderMode getRenderMode() {
        return this.e.z ? RenderMode.SOFTWARE : RenderMode.HARDWARE;
    }

    public int getRepeatCount() {
        return this.e.b.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.e.b.getRepeatMode();
    }

    public float getSpeed() {
        return this.e.b.d;
    }

    public final void h() {
        this.f476i = false;
        this.e.k();
    }

    public final void i() {
        this.k.add(UserActionTaken.PLAY_OPTION);
        this.e.l();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if (drawable instanceof b) {
            if ((((b) drawable).z ? RenderMode.SOFTWARE : RenderMode.HARDWARE) == RenderMode.SOFTWARE) {
                this.e.invalidateSelf();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        b bVar = this.e;
        if (drawable2 == bVar) {
            super.invalidateDrawable(bVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public final void j() {
        this.e.b.removeAllListeners();
    }

    public final void k() {
        this.k.add(UserActionTaken.PLAY_OPTION);
        this.e.n();
    }

    public final void l(InputStream inputStream, String str) {
        setCompositionTask(a26.d(inputStream, str));
    }

    public final void m(ZipInputStream zipInputStream, String str) {
        setCompositionTask(a26.a(str, new ll(6, zipInputStream, str), new lw3(zipInputStream, 18)));
    }

    public final void n(String str, String str2) {
        setCompositionTask(a26.a(str2, new x16(getContext(), str, 0, str2), null));
    }

    public final void o(float f, float f2) {
        this.e.t(f, f2);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f476i) {
            return;
        }
        this.e.l();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f = savedState.a;
        UserActionTaken userActionTaken = UserActionTaken.SET_ANIMATION;
        HashSet hashSet = this.k;
        if (!hashSet.contains(userActionTaken) && !TextUtils.isEmpty(this.f)) {
            setAnimation(this.f);
        }
        this.g = savedState.b;
        if (!hashSet.contains(userActionTaken) && (i2 = this.g) != 0) {
            setAnimation(i2);
        }
        if (!hashSet.contains(UserActionTaken.SET_PROGRESS)) {
            this.e.w(savedState.c);
        }
        if (!hashSet.contains(UserActionTaken.PLAY_OPTION) && savedState.d) {
            i();
        }
        if (!hashSet.contains(UserActionTaken.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(savedState.e);
        }
        if (!hashSet.contains(UserActionTaken.SET_REPEAT_MODE)) {
            setRepeatMode(savedState.f);
        }
        if (hashSet.contains(UserActionTaken.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(savedState.g);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.f;
        savedState.b = this.g;
        b bVar = this.e;
        v26 v26Var = bVar.b;
        v26 v26Var2 = bVar.b;
        savedState.c = v26Var.e();
        if (bVar.isVisible()) {
            z = v26Var2.m;
        } else {
            LottieDrawable$OnVisibleAction lottieDrawable$OnVisibleAction = bVar.f;
            z = lottieDrawable$OnVisibleAction == LottieDrawable$OnVisibleAction.PLAY || lottieDrawable$OnVisibleAction == LottieDrawable$OnVisibleAction.RESUME;
        }
        savedState.d = z;
        savedState.e = bVar.f478i;
        savedState.f = v26Var2.getRepeatMode();
        savedState.g = v26Var2.getRepeatCount();
        return savedState;
    }

    public void setAnimation(final int i2) {
        t26 t26VarA;
        this.g = i2;
        final String str = null;
        this.f = null;
        if (isInEditMode()) {
            t26VarA = new t26(new tr4(this, i2, 1), true);
        } else if (this.j) {
            Context context = getContext();
            final String strL = a26.l(i2, context);
            final WeakReference weakReference = new WeakReference(context);
            final Context applicationContext = context.getApplicationContext();
            t26VarA = a26.a(strL, new Callable() { // from class: z16
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Context context2 = (Context) weakReference.get();
                    if (context2 == null) {
                        context2 = applicationContext;
                    }
                    return a26.g(context2, i2, strL);
                }
            }, null);
        } else {
            Context context2 = getContext();
            HashMap map = a26.a;
            final WeakReference weakReference2 = new WeakReference(context2);
            final Context applicationContext2 = context2.getApplicationContext();
            t26VarA = a26.a(null, new Callable() { // from class: z16
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Context context3 = (Context) weakReference2.get();
                    if (context3 == null) {
                        context3 = applicationContext2;
                    }
                    return a26.g(context3, i2, str);
                }
            }, null);
        }
        setCompositionTask(t26VarA);
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        l(new ByteArrayInputStream(str.getBytes()), null);
    }

    public void setAnimationFromUrl(String str) {
        t26 t26VarA;
        int i2 = 0;
        String str2 = null;
        if (this.j) {
            Context context = getContext();
            HashMap map = a26.a;
            String strH = jl5.h("url_", str);
            t26VarA = a26.a(strH, new x16(context, str, i2, strH), null);
        } else {
            t26VarA = a26.a(null, new x16(getContext(), str, i2, str2), null);
        }
        setCompositionTask(t26VarA);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.e.v = z;
    }

    public void setApplyingShadowToLayersEnabled(boolean z) {
        this.e.w = z;
    }

    public void setAsyncUpdates(AsyncUpdates asyncUpdates) {
        this.e.O = asyncUpdates;
    }

    public void setCacheComposition(boolean z) {
        this.j = z;
    }

    public void setClipTextToBoundingBox(boolean z) {
        b bVar = this.e;
        if (z != bVar.x) {
            bVar.x = z;
            bVar.invalidateSelf();
        }
    }

    public void setClipToCompositionBounds(boolean z) {
        b bVar = this.e;
        if (z != bVar.q) {
            bVar.q = z;
            cm1 cm1Var = bVar.r;
            if (cm1Var != null) {
                cm1Var.L = z;
            }
            bVar.invalidateSelf();
        }
    }

    public void setComposition(@NonNull v16 v16Var) {
        AsyncUpdates asyncUpdates = um5.a;
        b bVar = this.e;
        bVar.setCallback(this);
        boolean z = true;
        this.f475h = true;
        ArrayList arrayList = bVar.g;
        v26 v26Var = bVar.b;
        if (bVar.a == v16Var) {
            z = false;
        } else {
            bVar.N = true;
            bVar.d();
            bVar.a = v16Var;
            bVar.c();
            boolean z2 = v26Var.l == null;
            v26Var.l = v16Var;
            if (z2) {
                v26Var.l(Math.max(v26Var.j, v16Var.l), Math.min(v26Var.k, v16Var.m));
            } else {
                v26Var.l((int) v16Var.l, (int) v16Var.m);
            }
            float f = v26Var.f4340h;
            v26Var.f4340h = 0.0f;
            v26Var.g = 0.0f;
            v26Var.k((int) f);
            v26Var.c();
            bVar.w(v26Var.getAnimatedFraction());
            Iterator it = new ArrayList(arrayList).iterator();
            while (it.hasNext()) {
                k26 k26Var = (k26) it.next();
                if (k26Var != null) {
                    k26Var.run();
                }
                it.remove();
            }
            arrayList.clear();
            v16Var.a.a = bVar.t;
            bVar.e();
            Drawable.Callback callback = bVar.getCallback();
            if (callback instanceof ImageView) {
                ImageView imageView = (ImageView) callback;
                imageView.setImageDrawable(null);
                imageView.setImageDrawable(bVar);
            }
        }
        if (this.f476i) {
            bVar.l();
        }
        this.f475h = false;
        if (getDrawable() != bVar || z) {
            if (!z) {
                boolean zJ = bVar.j();
                setImageDrawable(null);
                setImageDrawable(bVar);
                if (zJ) {
                    bVar.n();
                }
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it2 = this.l.iterator();
            while (it2.hasNext()) {
                ((o26) it2.next()).a(v16Var);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        b bVar = this.e;
        bVar.l = str;
        p52 p52VarI = bVar.i();
        if (p52VarI != null) {
            p52VarI.f = str;
        }
    }

    public void setFailureListener(@Nullable n26 n26Var) {
        this.c = n26Var;
    }

    public void setFallbackResource(int i2) {
        this.d = i2;
    }

    public void setFontAssetDelegate(qu3 qu3Var) {
        b bVar = this.e;
        bVar.m = qu3Var;
        p52 p52Var = bVar.j;
        if (p52Var != null) {
            p52Var.e = qu3Var;
        }
    }

    public void setFontMap(@Nullable Map<String, Typeface> map) {
        b bVar = this.e;
        if (map == bVar.k) {
            return;
        }
        bVar.k = map;
        bVar.invalidateSelf();
    }

    public void setFrame(int i2) {
        this.e.o(i2);
    }

    @Deprecated
    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.e.d = z;
    }

    public void setImageAssetDelegate(cs4 cs4Var) {
        mna mnaVar = this.e.f477h;
    }

    public void setImageAssetsFolder(String str) {
        this.e.f478i = str;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.g = 0;
        this.f = null;
        e();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.g = 0;
        this.f = null;
        e();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i2) {
        this.g = 0;
        this.f = null;
        e();
        super.setImageResource(i2);
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.e.p = z;
    }

    public void setMaxFrame(int i2) {
        this.e.p(i2);
    }

    public void setMaxProgress(float f) {
        b bVar = this.e;
        v16 v16Var = bVar.a;
        if (v16Var == null) {
            bVar.g.add(new g26(bVar, f, 0));
            return;
        }
        v26 v26Var = bVar.b;
        v26Var.l(v26Var.j, fl6.f(v16Var.l, v16Var.m, f));
    }

    public void setMinAndMaxFrame(String str) {
        this.e.s(str);
    }

    public void setMinFrame(int i2) {
        this.e.u(i2);
    }

    public void setMinProgress(float f) {
        b bVar = this.e;
        v16 v16Var = bVar.a;
        if (v16Var == null) {
            bVar.g.add(new g26(bVar, f, 1));
        } else {
            bVar.u((int) fl6.f(v16Var.l, v16Var.m, f));
        }
    }

    public void setOutlineMasksAndMattes(boolean z) {
        b bVar = this.e;
        if (bVar.u == z) {
            return;
        }
        bVar.u = z;
        cm1 cm1Var = bVar.r;
        if (cm1Var != null) {
            cm1Var.p(z);
        }
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        b bVar = this.e;
        bVar.t = z;
        v16 v16Var = bVar.a;
        if (v16Var != null) {
            v16Var.a.a = z;
        }
    }

    public void setProgress(float f) {
        this.k.add(UserActionTaken.SET_PROGRESS);
        this.e.w(f);
    }

    public void setRenderMode(RenderMode renderMode) {
        b bVar = this.e;
        bVar.y = renderMode;
        bVar.e();
    }

    public void setRepeatCount(int i2) {
        this.k.add(UserActionTaken.SET_REPEAT_COUNT);
        this.e.b.setRepeatCount(i2);
    }

    public void setRepeatMode(int i2) {
        this.k.add(UserActionTaken.SET_REPEAT_MODE);
        this.e.b.setRepeatMode(i2);
    }

    public void setSafeMode(boolean z) {
        this.e.e = z;
    }

    public void setSpeed(float f) {
        this.e.b.d = f;
    }

    public void setTextDelegate(k9a k9aVar) {
        this.e.n = k9aVar;
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.e.b.n = z;
    }

    @Override // android.view.View
    public final void unscheduleDrawable(Drawable drawable) {
        b bVar;
        if (!this.f475h && drawable == (bVar = this.e) && bVar.j()) {
            h();
        } else if (!this.f475h && (drawable instanceof b)) {
            b bVar2 = (b) drawable;
            if (bVar2.j()) {
                bVar2.k();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void setMaxFrame(String str) {
        this.e.q(str);
    }

    public void setMinFrame(String str) {
        this.e.v(str);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public String a;
        public int b;
        public float c;
        public boolean d;
        public String e;
        public int f;
        public int g;

        private SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readString();
            this.c = parcel.readFloat();
            this.d = parcel.readInt() == 1;
            this.e = parcel.readString();
            this.f = parcel.readInt();
            this.g = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeString(this.a);
            parcel.writeFloat(this.c);
            parcel.writeInt(this.d ? 1 : 0);
            parcel.writeString(this.e);
            parcel.writeInt(this.f);
            parcel.writeInt(this.g);
        }

        public /* synthetic */ SavedState(int i2, Parcel parcel) {
            this(parcel);
        }
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new o16(this, 1);
        this.b = new o16(this, 0);
        this.d = 0;
        this.e = new b();
        this.f475h = false;
        this.f476i = false;
        this.j = true;
        this.k = new HashSet();
        this.l = new HashSet();
        g(attributeSet, R.attr.lottieAnimationViewStyle);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = new o16(this, 1);
        this.b = new o16(this, 0);
        this.d = 0;
        this.e = new b();
        this.f475h = false;
        this.f476i = false;
        this.j = true;
        this.k = new HashSet();
        this.l = new HashSet();
        g(attributeSet, i2);
    }

    public void setAnimation(String str) {
        t26 t26VarA;
        this.f = str;
        this.g = 0;
        int i2 = 1;
        if (isInEditMode()) {
            t26VarA = new t26(new ll(4, this, str), true);
        } else {
            String str2 = null;
            if (this.j) {
                Context context = getContext();
                HashMap map = a26.a;
                String strH = jl5.h("asset_", str);
                t26VarA = a26.a(strH, new x16(context.getApplicationContext(), str, i2, strH), null);
            } else {
                Context context2 = getContext();
                HashMap map2 = a26.a;
                t26VarA = a26.a(null, new x16(context2.getApplicationContext(), str, i2, str2), null);
            }
        }
        setCompositionTask(t26VarA);
    }
}
