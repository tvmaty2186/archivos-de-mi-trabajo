package com.opensource.svgaplayer;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.media.SoundPool;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.util.UrlConst;
import defpackage.c39;
import defpackage.fo4;
import defpackage.ky0;
import defpackage.o29;
import defpackage.qf1;
import defpackage.r29;
import defpackage.s29;
import defpackage.t29;
import defpackage.te8;
import defpackage.tv8;
import defpackage.u29;
import defpackage.wz1;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001:\u0003:;<B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u001c\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010&\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b$\u0010%\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010*\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u00104\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006="}, d2 = {"Lcom/opensource/svgaplayer/SVGAImageView;", "Landroid/widget/ImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/opensource/svgaplayer/d;", "videoItem", "", "setVideoItem", "(Lcom/opensource/svgaplayer/d;)V", "Ls29;", "clickListener", "setOnAnimKeyClickListener", "(Ls29;)V", "Lt29;", "getSVGADrawable", "()Lt29;", "b", "I", "getLoops", "()I", "setLoops", "(I)V", "loops", "", "c", "Z", "getClearsAfterStop", "()Z", "setClearsAfterStop", "(Z)V", "clearsAfterStop$annotations", "()V", "clearsAfterStop", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getClearsAfterDetached", "setClearsAfterDetached", "clearsAfterDetached", "Lcom/opensource/svgaplayer/SVGAImageView$FillMode;", "e", "Lcom/opensource/svgaplayer/SVGAImageView$FillMode;", "getFillMode", "()Lcom/opensource/svgaplayer/SVGAImageView$FillMode;", "setFillMode", "(Lcom/opensource/svgaplayer/SVGAImageView$FillMode;)V", "fillMode", "Lr29;", "callback", "Lr29;", "getCallback", "()Lr29;", "setCallback", "(Lr29;)V", "qf1", "wz1", "FillMode", "com.opensource.svgaplayer"}, k = 1, mv = {1, 4, 0})
public class SVGAImageView extends ImageView {
    public static final /* synthetic */ int m = 0;
    public final String a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int loops;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean clearsAfterStop;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean clearsAfterDetached;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public FillMode fillMode;
    public ValueAnimator f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f2430h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final qf1 f2431i;
    public final wz1 j;
    public int k;
    public int l;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/opensource/svgaplayer/SVGAImageView$FillMode;", "", "(Ljava/lang/String;I)V", "Backward", "Forward", "Clear", "com.opensource.svgaplayer"}, k = 1, mv = {1, 1, 15})
    public enum FillMode {
        Backward,
        Forward,
        Clear
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public SVGAImageView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.a = "SVGAImageView";
        FillMode fillMode = FillMode.Forward;
        this.fillMode = fillMode;
        this.g = true;
        this.f2430h = true;
        this.f2431i = new qf1(this);
        this.j = new wz1(this);
        if (attributeSet != null) {
            Context context2 = getContext();
            context2.getClass();
            TypedArray typedArrayObtainStyledAttributes = context2.getTheme().obtainStyledAttributes(attributeSet, te8.a, 0, 0);
            this.loops = typedArrayObtainStyledAttributes.getInt(5, 0);
            this.clearsAfterStop = typedArrayObtainStyledAttributes.getBoolean(3, false);
            this.clearsAfterDetached = typedArrayObtainStyledAttributes.getBoolean(2, false);
            this.g = typedArrayObtainStyledAttributes.getBoolean(0, true);
            this.f2430h = typedArrayObtainStyledAttributes.getBoolean(1, true);
            String string = typedArrayObtainStyledAttributes.getString(4);
            if (string != null) {
                switch (string.hashCode()) {
                    case 48:
                        if (string.equals(MBridgeConstans.ENDCARD_URL_TYPE_PL)) {
                            this.fillMode = FillMode.Backward;
                        }
                        break;
                    case 49:
                        if (string.equals("1")) {
                            this.fillMode = fillMode;
                        }
                        break;
                    case 50:
                        if (string.equals("2")) {
                            this.fillMode = FillMode.Clear;
                        }
                        break;
                }
            }
            String string2 = typedArrayObtainStyledAttributes.getString(6);
            if (string2 != null) {
                WeakReference weakReference = new WeakReference(this);
                c cVar = new c(getContext());
                if (kotlin.text.d.y(string2, "http://", false) || kotlin.text.d.y(string2, UrlConst.HTTPS, false)) {
                    cVar.g(new URL(string2), new fo4(weakReference));
                } else {
                    fo4 fo4Var = new fo4(weakReference);
                    if (cVar.a != null) {
                        StringBuilder sb = new StringBuilder("================ decode ");
                        sb.append(string2);
                        sb.append(" from assets ================");
                        c.e.execute(new ky0(cVar, 11, string2, fo4Var));
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static final void b(SVGAImageView sVGAImageView) {
        sVGAImageView.e(sVGAImageView.clearsAfterStop);
        t29 sVGADrawable = sVGAImageView.getSVGADrawable();
        if (sVGADrawable != null) {
            int i2 = u29.$EnumSwitchMapping$0[sVGAImageView.fillMode.ordinal()];
            if (i2 == 1) {
                int i3 = sVGAImageView.k;
                if (sVGADrawable.b == i3) {
                    return;
                }
                sVGADrawable.b = i3;
                sVGADrawable.invalidateSelf();
                return;
            }
            if (i2 != 2) {
                if (i2 != 3) {
                    return;
                }
                sVGADrawable.a(true);
            } else {
                int i4 = sVGAImageView.l;
                if (sVGADrawable.b == i4) {
                    return;
                }
                sVGADrawable.b = i4;
                sVGADrawable.invalidateSelf();
            }
        }
    }

    public static final void c(SVGAImageView sVGAImageView, ValueAnimator valueAnimator) {
        t29 sVGADrawable = sVGAImageView.getSVGADrawable();
        if (sVGADrawable != null) {
            Object animatedValue = valueAnimator != null ? valueAnimator.getAnimatedValue() : null;
            if (animatedValue == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            int iIntValue = ((Integer) animatedValue).intValue();
            if (sVGADrawable.b != iIntValue) {
                sVGADrawable.b = iIntValue;
                sVGADrawable.invalidateSelf();
            }
            sVGADrawable.e.getClass();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final t29 getSVGADrawable() {
        Drawable drawable = getDrawable();
        if (!(drawable instanceof t29)) {
            drawable = null;
        }
        return (t29) drawable;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x009e  */
    public final void d() {
        e(false);
        this.a.getClass();
        t29 sVGADrawable = getSVGADrawable();
        if (sVGADrawable != null) {
            t29 sVGADrawable2 = getSVGADrawable();
            if (sVGADrawable2 != null) {
                sVGADrawable2.a(false);
                ImageView.ScaleType scaleType = getScaleType();
                scaleType.getClass();
                sVGADrawable2.c = scaleType;
            }
            this.k = Math.max(0, 0);
            d dVar = sVGADrawable.e;
            int iMin = Math.min(dVar.e - 1, 2147483646);
            this.l = iMin;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.k, iMin);
            valueAnimatorOfInt.getClass();
            valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
            double d = (1000 / dVar.d) * ((this.l - this.k) + 1);
            double d2 = 1.0d;
            try {
                Class<?> cls = Class.forName("android.animation.ValueAnimator");
                Method declaredMethod = cls.getDeclaredMethod("getDurationScale", null);
                if (declaredMethod != null) {
                    Object objInvoke = declaredMethod.invoke(cls, null);
                    if (objInvoke == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Float");
                    }
                    double dFloatValue = ((Float) objInvoke).floatValue();
                    if (dFloatValue == 0.0d) {
                        try {
                            Method declaredMethod2 = cls.getDeclaredMethod("setDurationScale", Float.TYPE);
                            if (declaredMethod2 != null) {
                                declaredMethod2.setAccessible(true);
                                declaredMethod2.invoke(cls, Float.valueOf(1.0f));
                            } else {
                                d2 = dFloatValue;
                            }
                        } catch (Exception e) {
                            e = e;
                            d2 = dFloatValue;
                            e.printStackTrace();
                        }
                    } else {
                        d2 = dFloatValue;
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
            valueAnimatorOfInt.setDuration((long) (d / d2));
            int i2 = this.loops;
            valueAnimatorOfInt.setRepeatCount(i2 <= 0 ? DescriptorProtos$Edition.EDITION_99999_TEST_ONLY_VALUE : i2 - 1);
            valueAnimatorOfInt.addUpdateListener(this.j);
            valueAnimatorOfInt.addListener(this.f2431i);
            valueAnimatorOfInt.start();
            this.f = valueAnimatorOfInt;
        }
    }

    public final void e(boolean z) {
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.f;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllUpdateListeners();
        }
        t29 sVGADrawable = getSVGADrawable();
        if (sVGADrawable != null) {
            d dVar = sVGADrawable.e;
            Iterator it = dVar.g.iterator();
            while (it.hasNext()) {
                Integer num = ((o29) it.next()).d;
                if (num != null) {
                    int iIntValue = num.intValue();
                    int i2 = c39.a;
                    SoundPool soundPool = dVar.f2432h;
                    if (soundPool != null) {
                        soundPool.stop(iIntValue);
                    }
                }
            }
        }
        t29 sVGADrawable2 = getSVGADrawable();
        if (sVGADrawable2 != null) {
            sVGADrawable2.a(z);
        }
    }

    @Nullable
    public final r29 getCallback() {
        return null;
    }

    public final boolean getClearsAfterDetached() {
        return this.clearsAfterDetached;
    }

    public final boolean getClearsAfterStop() {
        return this.clearsAfterStop;
    }

    @NotNull
    public final FillMode getFillMode() {
        return this.fillMode;
    }

    public final int getLoops() {
        return this.loops;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e(this.clearsAfterDetached);
        if (this.clearsAfterDetached) {
            t29 sVGADrawable = getSVGADrawable();
            if (sVGADrawable != null) {
                sVGADrawable.a(true);
            }
            t29 sVGADrawable2 = getSVGADrawable();
            if (sVGADrawable2 != null) {
                d dVar = sVGADrawable2.e;
                for (o29 o29Var : dVar.g) {
                    Integer num = o29Var.d;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        int i2 = c39.a;
                        SoundPool soundPool = dVar.f2432h;
                        if (soundPool != null) {
                            soundPool.stop(iIntValue);
                        }
                    }
                    o29Var.d = null;
                }
                int i3 = c39.a;
                SoundPool soundPool2 = dVar.f2432h;
                if (soundPool2 != null) {
                    soundPool2.release();
                }
                dVar.f2432h = null;
                EmptyList emptyList = EmptyList.INSTANCE;
                dVar.g = emptyList;
                dVar.f = emptyList;
                dVar.f2433i.clear();
            }
            setImageDrawable(null);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null || motionEvent.getAction() != 0) {
            return super.onTouchEvent(motionEvent);
        }
        t29 sVGADrawable = getSVGADrawable();
        if (sVGADrawable == null) {
            return super.onTouchEvent(motionEvent);
        }
        for (Map.Entry entry : ((HashMap) sVGADrawable.f.f4235h).entrySet()) {
            int[] iArr = (int[]) entry.getValue();
            if (motionEvent.getX() >= iArr[0] && motionEvent.getX() <= iArr[2] && motionEvent.getY() >= iArr[1]) {
                motionEvent.getY();
                int i2 = iArr[3];
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setClearsAfterDetached(boolean z) {
        this.clearsAfterDetached = z;
    }

    public final void setClearsAfterStop(boolean z) {
        this.clearsAfterStop = z;
    }

    public final void setFillMode(@NotNull FillMode fillMode) {
        fillMode.getClass();
        this.fillMode = fillMode;
    }

    public final void setLoops(int i2) {
        this.loops = i2;
    }

    public final void setOnAnimKeyClickListener(@NotNull s29 clickListener) {
        clickListener.getClass();
    }

    public final void setVideoItem(@Nullable d videoItem) {
        tv8 tv8Var = new tv8();
        if (videoItem == null) {
            setImageDrawable(null);
            return;
        }
        t29 t29Var = new t29(videoItem, tv8Var);
        t29Var.a(true);
        setImageDrawable(t29Var);
    }

    public final void setCallback(@Nullable r29 r29Var) {
    }

    public SVGAImageView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ SVGAImageView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    public SVGAImageView(Context context) {
        this(context, null, 0, 6, null);
    }
}
