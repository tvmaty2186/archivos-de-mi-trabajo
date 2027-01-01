package com.facebook;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import androidx.fragment.app.Fragment;
import com.newleaf.app.android.victor.R;
import defpackage.ha;
import defpackage.pq1;
import defpackage.st1;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u0011\u0010\fR\u001a\u0010\u0017\u001a\u00020\u00128\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\u00128\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001c\u001a\u00020\r8$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000fR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b \u0010!R\u0013\u0010%\u001a\u0004\u0018\u00010\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u000fR\u0014\u0010+\u001a\u00020(8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u001a\u0010,\u001a\u00020\r8\u0014X\u0094D¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u000f¨\u0006/"}, d2 = {"Lcom/facebook/FacebookButtonBase;", "Landroid/widget/Button;", "Landroid/app/Fragment;", "fragment", "", "setFragment", "(Landroid/app/Fragment;)V", "Landroidx/fragment/app/Fragment;", "(Landroidx/fragment/app/Fragment;)V", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "", "getCompoundPaddingLeft", "()I", "getCompoundPaddingRight", "setInternalOnClickListener", "", "a", "Ljava/lang/String;", "getAnalyticsButtonCreatedEventName", "()Ljava/lang/String;", "analyticsButtonCreatedEventName", "b", "getAnalyticsButtonTappedEventName", "analyticsButtonTappedEventName", "getDefaultRequestCode", "defaultRequestCode", "getNativeFragment", "()Landroid/app/Fragment;", "nativeFragment", "getFragment", "()Landroidx/fragment/app/Fragment;", "Lha;", "getAndroidxActivityResultRegistryOwner", "()Lha;", "androidxActivityResultRegistryOwner", "getRequestCode", "requestCode", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "activity", "defaultStyleResource", "I", "getDefaultStyleResource", "facebook-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SuppressLint({"ResourceType"})
public abstract class FacebookButtonBase extends Button {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f885i = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String analyticsButtonCreatedEventName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String analyticsButtonTappedEventName;
    public View.OnClickListener c;
    public View.OnClickListener d;
    public boolean e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d f886h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacebookButtonBase(Context context, AttributeSet attributeSet, int i2, String str, String str2) {
        super(context, attributeSet, 0);
        context.getClass();
        int defaultStyleResource = getDefaultStyleResource();
        a(context, attributeSet, i2, defaultStyleResource == 0 ? R.style.com_facebook_button : defaultStyleResource);
        this.analyticsButtonCreatedEventName = str;
        this.analyticsButtonTappedEventName = str2;
        setClickable(true);
        setFocusable(true);
    }

    public void a(Context context, AttributeSet attributeSet, int i2, int i3) {
        Set set = st1.a;
        if (set.contains(this)) {
            return;
        }
        try {
            context.getClass();
            c(context, attributeSet, i2, i3);
            d(context, attributeSet, i2, i3);
            e(context, attributeSet, i2, i3);
            f(context, attributeSet, i2, i3);
            if (set.contains(this)) {
                return;
            }
            try {
                super.setOnClickListener(new y(this, 0));
            } catch (Throwable th) {
                st1.a(this, th);
            }
        } catch (Throwable th2) {
            st1.a(this, th2);
        }
    }

    public final int b(String str) {
        if (st1.a.contains(this)) {
            return 0;
        }
        try {
            return (int) Math.ceil(getPaint().measureText(str));
        } catch (Throwable th) {
            st1.a(this, th);
            return 0;
        }
    }

    public final void c(Context context, AttributeSet attributeSet, int i2, int i3) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            if (isInEditMode()) {
                return;
            }
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{android.R.attr.background}, i2, i3);
            typedArrayObtainStyledAttributes.getClass();
            try {
                if (typedArrayObtainStyledAttributes.hasValue(0)) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                    if (resourceId != 0) {
                        setBackgroundResource(resourceId);
                    } else {
                        setBackgroundColor(typedArrayObtainStyledAttributes.getColor(0, 0));
                    }
                } else {
                    setBackgroundColor(pq1.getColor(context, R.color.com_facebook_blue));
                }
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final void d(Context context, AttributeSet attributeSet, int i2, int i3) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{android.R.attr.drawableLeft, android.R.attr.drawableTop, android.R.attr.drawableRight, android.R.attr.drawableBottom, android.R.attr.drawablePadding}, i2, i3);
            typedArrayObtainStyledAttributes.getClass();
            try {
                setCompoundDrawablesWithIntrinsicBounds(typedArrayObtainStyledAttributes.getResourceId(0, 0), typedArrayObtainStyledAttributes.getResourceId(1, 0), typedArrayObtainStyledAttributes.getResourceId(2, 0), typedArrayObtainStyledAttributes.getResourceId(3, 0));
                int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
                typedArrayObtainStyledAttributes.recycle();
                setCompoundDrawablePadding(dimensionPixelSize);
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } catch (Throwable th2) {
            st1.a(this, th2);
        }
    }

    public final void e(Context context, AttributeSet attributeSet, int i2, int i3) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{android.R.attr.paddingLeft, android.R.attr.paddingTop, android.R.attr.paddingRight, android.R.attr.paddingBottom}, i2, i3);
            typedArrayObtainStyledAttributes.getClass();
            try {
                setPadding(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0));
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final void f(Context context, AttributeSet attributeSet, int i2, int i3) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{android.R.attr.textColor}, i2, i3);
            typedArrayObtainStyledAttributes.getClass();
            try {
                setTextColor(typedArrayObtainStyledAttributes.getColorStateList(0));
                typedArrayObtainStyledAttributes.recycle();
                TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{android.R.attr.gravity}, i2, i3);
                typedArrayObtainStyledAttributes2.getClass();
                try {
                    int i4 = typedArrayObtainStyledAttributes2.getInt(0, 17);
                    typedArrayObtainStyledAttributes2.recycle();
                    setGravity(i4);
                    TypedArray typedArrayObtainStyledAttributes3 = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{android.R.attr.textSize, android.R.attr.textStyle, android.R.attr.text}, i2, i3);
                    typedArrayObtainStyledAttributes3.getClass();
                    try {
                        setTextSize(0, typedArrayObtainStyledAttributes3.getDimensionPixelSize(0, 0));
                        setTypeface(Typeface.create(getTypeface(), 1));
                        String string = typedArrayObtainStyledAttributes3.getString(2);
                        typedArrayObtainStyledAttributes3.recycle();
                        setText(string);
                    } catch (Throwable th) {
                        typedArrayObtainStyledAttributes3.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    typedArrayObtainStyledAttributes2.recycle();
                    throw th2;
                }
            } catch (Throwable th3) {
                typedArrayObtainStyledAttributes.recycle();
                throw th3;
            }
        } catch (Throwable th4) {
            st1.a(this, th4);
        }
    }

    @NotNull
    public Activity getActivity() {
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            Context context = getContext();
            while (!(context instanceof Activity) && (context instanceof ContextWrapper)) {
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (context instanceof Activity) {
                return (Activity) context;
            }
            throw new FacebookException("Unable to get Activity.");
        } catch (Throwable th) {
            st1.a(this, th);
            return null;
        }
    }

    @NotNull
    public final String getAnalyticsButtonCreatedEventName() {
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            return this.analyticsButtonCreatedEventName;
        } catch (Throwable th) {
            st1.a(this, th);
            return null;
        }
    }

    @NotNull
    public final String getAnalyticsButtonTappedEventName() {
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            return this.analyticsButtonTappedEventName;
        } catch (Throwable th) {
            st1.a(this, th);
            return null;
        }
    }

    @Nullable
    public final ha getAndroidxActivityResultRegistryOwner() {
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            ComponentCallbacks2 activity = getActivity();
            if (activity instanceof ha) {
                return (ha) activity;
            }
            return null;
        } catch (Throwable th) {
            st1.a(this, th);
            return null;
        }
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (st1.a.contains(this)) {
            return 0;
        }
        try {
            return this.e ? this.f : super.getCompoundPaddingLeft();
        } catch (Throwable th) {
            st1.a(this, th);
            return 0;
        }
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        if (st1.a.contains(this)) {
            return 0;
        }
        try {
            return this.e ? this.g : super.getCompoundPaddingRight();
        } catch (Throwable th) {
            st1.a(this, th);
            return 0;
        }
    }

    public abstract int getDefaultRequestCode();

    public int getDefaultStyleResource() {
        st1.a.contains(this);
        return 0;
    }

    @Nullable
    public final Fragment getFragment() {
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            d dVar = this.f886h;
            if (dVar != null) {
                return (Fragment) dVar.b;
            }
            return null;
        } catch (Throwable th) {
            st1.a(this, th);
            return null;
        }
    }

    @Nullable
    public final android.app.Fragment getNativeFragment() {
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            d dVar = this.f886h;
            if (dVar != null) {
                return (android.app.Fragment) dVar.c;
            }
            return null;
        } catch (Throwable th) {
            st1.a(this, th);
            return null;
        }
    }

    public int getRequestCode() {
        if (st1.a.contains(this)) {
            return 0;
        }
        try {
            return getDefaultRequestCode();
        } catch (Throwable th) {
            st1.a(this, th);
            return 0;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        Set set = st1.a;
        if (set.contains(this)) {
            return;
        }
        try {
            super.onAttachedToWindow();
            if (isInEditMode()) {
                return;
            }
            Context context = getContext();
            if (set.contains(this)) {
                return;
            }
            try {
                com.facebook.appevents.k kVar = new com.facebook.appevents.k(context, (String) null);
                String str = this.analyticsButtonCreatedEventName;
                j0 j0Var = j0.a;
                if (y0.c()) {
                    kVar.g(null, str);
                    return;
                }
                return;
            } catch (Throwable th) {
                st1.a(this, th);
                return;
            }
            st1.a(this, th);
        } catch (Throwable th2) {
            st1.a(this, th2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            canvas.getClass();
            if ((getGravity() & 1) != 0) {
                int compoundPaddingLeft = getCompoundPaddingLeft();
                int compoundPaddingRight = getCompoundPaddingRight();
                int iMin = Math.min((((getWidth() - (getCompoundDrawablePadding() + compoundPaddingLeft)) - compoundPaddingRight) - b(getText().toString())) / 2, (compoundPaddingLeft - getPaddingLeft()) / 2);
                this.f = compoundPaddingLeft - iMin;
                this.g = compoundPaddingRight + iMin;
                this.e = true;
            }
            super.onDraw(canvas);
            this.e = false;
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final void setFragment(@NotNull android.app.Fragment fragment) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            fragment.getClass();
            this.f886h = new d(fragment);
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public void setInternalOnClickListener(@Nullable View.OnClickListener l) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            this.d = l;
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener l) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            this.c = l;
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final void setFragment(@NotNull Fragment fragment) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            fragment.getClass();
            this.f886h = new d(fragment);
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }
}
