package com.facebook.login.widget;

import android.content.Context;
import android.content.IntentFilter;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.AccessToken;
import com.facebook.LoggingBehavior;
import com.facebook.Profile;
import com.facebook.e;
import com.facebook.g;
import com.facebook.internal.n0;
import com.facebook.internal.p0;
import com.facebook.internal.t0;
import com.facebook.login.m0;
import com.facebook.m;
import com.facebook.u0;
import com.newleaf.app.android.victor.R;
import defpackage.au;
import defpackage.h20;
import defpackage.kc1;
import defpackage.kw3;
import defpackage.st1;
import defpackage.w88;
import defpackage.zg0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001)B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0003¢\u0006\u0004\b\u0011\u0010\u000fR.\u0010\u001a\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u001b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010(\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010*\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00102\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u0010\u001f\"\u0004\b1\u0010!¨\u00063"}, d2 = {"Lcom/facebook/login/widget/ProfilePictureView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Bitmap;", "inputBitmap", "", "setDefaultProfilePicture", "(Landroid/graphics/Bitmap;)V", "imageBitmap", "setImageBitmap", "", "value", "g", "Ljava/lang/String;", "getProfileId", "()Ljava/lang/String;", "setProfileId", "(Ljava/lang/String;)V", "profileId", "", "h", "Z", "isCropped", "()Z", "setCropped", "(Z)V", "i", "I", "getPresetSize", "()I", "setPresetSize", "(I)V", "presetSize", "Lw88;", "onErrorListener", "Lw88;", "getOnErrorListener", "()Lw88;", "setOnErrorListener", "(Lw88;)V", "getShouldUpdateOnProfileChange", "setShouldUpdateOnProfileChange", "shouldUpdateOnProfileChange", "facebook-login_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ProfilePictureView extends FrameLayout {
    public final ImageView a;
    public int b;
    public int c;
    public n0 d;
    public Bitmap e;
    public h20 f;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public String profileId;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public boolean isCropped;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public int presetSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfilePictureView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.a = new ImageView(getContext());
        this.isCropped = true;
        this.presetSize = -1;
        c();
        d(attributeSet);
    }

    public static void a(ProfilePictureView profilePictureView, h20 h20Var) {
        if (st1.a.contains(profilePictureView)) {
            return;
        }
        try {
            if (Intrinsics.b((n0) h20Var.b, profilePictureView.d)) {
                profilePictureView.d = null;
                Bitmap bitmap = (Bitmap) h20Var.d;
                Exception exc = (Exception) h20Var.c;
                if (exc != null) {
                    g gVar = t0.d;
                    g.q(LoggingBehavior.REQUESTS, "ProfilePictureView", exc.toString());
                } else if (bitmap != null) {
                    profilePictureView.setImageBitmap(bitmap);
                    if (h20Var.a) {
                        profilePictureView.f(false);
                    }
                }
            }
        } catch (Throwable th) {
            st1.a(profilePictureView, th);
        }
    }

    private final void setImageBitmap(Bitmap imageBitmap) {
        if (st1.a.contains(this) || imageBitmap == null) {
            return;
        }
        try {
            this.a.setImageBitmap(imageBitmap);
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x001e, code lost:
    
        if (r0 != (-1)) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(boolean r5) {
        /*
            r4 = this;
            java.util.Set r0 = defpackage.st1.a
            boolean r0 = r0.contains(r4)
            r1 = 0
            if (r0 == 0) goto La
            goto L20
        La:
            int r0 = r4.presetSize     // Catch: java.lang.Throwable -> L31
            r2 = -1
            if (r0 != r2) goto L12
            if (r5 != 0) goto L12
            goto L20
        L12:
            r5 = -4
            if (r0 == r5) goto L25
            r5 = -3
            r3 = 2131165302(0x7f070076, float:1.7944817E38)
            if (r0 == r5) goto L28
            r5 = -2
            if (r0 == r5) goto L21
            if (r0 == r2) goto L28
        L20:
            return r1
        L21:
            r3 = 2131165303(0x7f070077, float:1.794482E38)
            goto L28
        L25:
            r3 = 2131165301(0x7f070075, float:1.7944815E38)
        L28:
            android.content.res.Resources r5 = r4.getResources()     // Catch: java.lang.Throwable -> L31
            int r4 = r5.getDimensionPixelSize(r3)     // Catch: java.lang.Throwable -> L31
            return r4
        L31:
            r5 = move-exception
            defpackage.st1.a(r4, r5)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.login.widget.ProfilePictureView.b(boolean):int");
    }

    public final void c() {
        ImageView imageView = this.a;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            removeAllViews();
            imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            addView(imageView);
            this.f = new h20(this);
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final void d(AttributeSet attributeSet) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, m0.b);
            typedArrayObtainStyledAttributes.getClass();
            setPresetSize(typedArrayObtainStyledAttributes.getInt(1, -1));
            setCropped(typedArrayObtainStyledAttributes.getBoolean(0, true));
            typedArrayObtainStyledAttributes.recycle();
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final void e(boolean z) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            boolean zH = h();
            String str = this.profileId;
            if (str != null && str.length() != 0) {
                if (!(this.c == 0 && this.b == 0)) {
                    if (!zH && !z) {
                        return;
                    }
                    f(true);
                    return;
                }
            }
            g();
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005a A[Catch: all -> 0x0092, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0092, blocks: (B:6:0x000b, B:17:0x002a, B:34:0x0076, B:30:0x005a), top: B:54:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0081 A[Catch: all -> 0x0085, TryCatch #1 {all -> 0x0085, blocks: (B:37:0x007d, B:39:0x0081, B:42:0x0088), top: B:56:0x007d }] */
    public final void f(boolean z) {
        ProfilePictureView profilePictureView;
        Throwable th;
        String token;
        n0 n0Var;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            try {
                AccessToken.Companion.getClass();
                String str = "";
                if (e.f()) {
                    try {
                        AccessToken accessTokenD = e.d();
                        if (accessTokenD != null && (token = accessTokenD.getToken()) != null) {
                            str = token;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        profilePictureView = this;
                    }
                }
                Profile.Companion.getClass();
                Profile profileB = u0.b();
                if (profileB != null) {
                    AccessToken accessToken = m.f.j().c;
                    Uri profilePictureUri = accessToken != null && !accessToken.isExpired() && accessToken.isInstagramToken() ? profileB.getProfilePictureUri(this.c, this.b) : p0.d(this.c, this.b, this.profileId, str);
                    Uri uri = profilePictureUri;
                    Context context = getContext();
                    context.getClass();
                    uri.getClass();
                    profilePictureView = this;
                    n0 n0Var2 = new n0(context, uri, new kw3(this, 28), z, profilePictureView);
                    n0Var = profilePictureView.d;
                    if (n0Var != null) {
                        com.facebook.internal.m0.c(n0Var);
                    }
                    profilePictureView.d = n0Var2;
                    com.facebook.internal.m0.d(n0Var2);
                    return;
                }
                try {
                    Uri uri2 = profilePictureUri;
                    Context context2 = getContext();
                    context2.getClass();
                    uri2.getClass();
                    profilePictureView = this;
                    try {
                        n0 n0Var3 = new n0(context2, uri2, new kw3(this, 28), z, profilePictureView);
                        try {
                            n0Var = profilePictureView.d;
                            if (n0Var != null) {
                                com.facebook.internal.m0.c(n0Var);
                            }
                            profilePictureView.d = n0Var3;
                            com.facebook.internal.m0.d(n0Var3);
                            return;
                        } catch (Throwable th3) {
                            th = th3;
                            th = th;
                            st1.a(profilePictureView, th);
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        th = th;
                        st1.a(profilePictureView, th);
                    }
                } catch (Throwable th5) {
                    th = th5;
                    profilePictureView = this;
                    th = th;
                    st1.a(profilePictureView, th);
                }
            } catch (Throwable th6) {
                th = th6;
                profilePictureView = this;
            }
        } catch (Throwable th7) {
            th = th7;
            profilePictureView = this;
        }
        st1.a(profilePictureView, th);
    }

    public final void g() {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            n0 n0Var = this.d;
            if (n0Var != null) {
                com.facebook.internal.m0.c(n0Var);
            }
            Bitmap bitmap = this.e;
            if (bitmap == null) {
                setImageBitmap(BitmapFactory.decodeResource(getResources(), this.isCropped ? R.drawable.com_facebook_profile_picture_blank_square : R.drawable.com_facebook_profile_picture_blank_portrait));
                return;
            }
            h();
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, this.c, this.b, false);
            bitmapCreateScaledBitmap.getClass();
            setImageBitmap(bitmapCreateScaledBitmap);
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    @Nullable
    public final w88 getOnErrorListener() {
        return null;
    }

    public final int getPresetSize() {
        return this.presetSize;
    }

    @Nullable
    public final String getProfileId() {
        return this.profileId;
    }

    public final boolean getShouldUpdateOnProfileChange() {
        h20 h20Var = this.f;
        if (h20Var != null) {
            return h20Var.a;
        }
        return false;
    }

    public final boolean h() {
        if (st1.a.contains(this)) {
            return false;
        }
        try {
            int height = getHeight();
            int width = getWidth();
            boolean z = true;
            if (width >= 1 && height >= 1) {
                int iB = b(false);
                if (iB != 0) {
                    height = iB;
                    width = height;
                }
                boolean z2 = this.isCropped;
                if (width <= height) {
                    height = z2 ? width : 0;
                } else {
                    width = z2 ? height : 0;
                }
                if (width == this.c && height == this.b) {
                    z = false;
                }
                this.c = width;
                this.b = height;
                return z;
            }
            return false;
        } catch (Throwable th) {
            st1.a(this, th);
            return false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d = null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        e(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        boolean z;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z2 = true;
        if (View.MeasureSpec.getMode(i3) == 1073741824 || layoutParams.height != -2) {
            z = false;
        } else {
            size = b(true);
            i3 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
            z = true;
        }
        if (View.MeasureSpec.getMode(i2) == 1073741824 || layoutParams.width != -2) {
            z2 = z;
        } else {
            size2 = b(true);
            i2 = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
        }
        if (!z2) {
            super.onMeasure(i2, i3);
        } else {
            setMeasuredDimension(size2, size);
            measureChildren(i2, i3);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        parcelable.getClass();
        if (!parcelable.getClass().equals(Bundle.class)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("ProfilePictureView_superState"));
        setProfileId(bundle.getString("ProfilePictureView_profileId"));
        setPresetSize(bundle.getInt("ProfilePictureView_presetSize"));
        setCropped(bundle.getBoolean("ProfilePictureView_isCropped"));
        this.c = bundle.getInt("ProfilePictureView_width");
        this.b = bundle.getInt("ProfilePictureView_height");
        e(true);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("ProfilePictureView_superState", parcelableOnSaveInstanceState);
        bundle.putString("ProfilePictureView_profileId", this.profileId);
        bundle.putInt("ProfilePictureView_presetSize", this.presetSize);
        bundle.putBoolean("ProfilePictureView_isCropped", this.isCropped);
        bundle.putInt("ProfilePictureView_width", this.c);
        bundle.putInt("ProfilePictureView_height", this.b);
        bundle.putBoolean("ProfilePictureView_refresh", this.d != null);
        return bundle;
    }

    public final void setCropped(boolean z) {
        this.isCropped = z;
        e(false);
    }

    public final void setDefaultProfilePicture(@Nullable Bitmap inputBitmap) {
        this.e = inputBitmap;
    }

    public final void setPresetSize(int i2) {
        if (i2 != -4 && i2 != -3 && i2 != -2 && i2 != -1) {
            zg0.p("Must use a predefined preset size");
        } else {
            this.presetSize = i2;
            requestLayout();
        }
    }

    public final void setProfileId(@Nullable String str) {
        String str2 = this.profileId;
        boolean z = true;
        if (str2 == null || str2.length() == 0 || !d.q(this.profileId, str, true)) {
            g();
        } else {
            z = false;
        }
        this.profileId = str;
        e(z);
    }

    public final void setShouldUpdateOnProfileChange(boolean z) {
        h20 h20Var = this.f;
        if (!z) {
            if (h20Var == null || !h20Var.a) {
                return;
            }
            ((kc1) h20Var.c).i((au) h20Var.b);
            h20Var.a = false;
            return;
        }
        if (h20Var == null || h20Var.a) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        ((kc1) h20Var.c).e((au) h20Var.b, intentFilter);
        h20Var.a = true;
    }

    public final void setOnErrorListener(@Nullable w88 w88Var) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfilePictureView(@NotNull Context context, @NotNull AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        attributeSet.getClass();
        this.a = new ImageView(getContext());
        this.isCropped = true;
        this.presetSize = -1;
        c();
        d(attributeSet);
    }
}
