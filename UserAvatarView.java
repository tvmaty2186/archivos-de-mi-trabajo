package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import defpackage.f6c;
import defpackage.ji1;
import defpackage.re8;
import defpackage.u8b;
import defpackage.w7b;
import defpackage.yeb;
import defpackage.z02;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/newleaf/app/android/victor/view/UserAvatarView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UserAvatarView extends FrameLayout {
    public yeb a;
    public final int b;
    public final int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserAvatarView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, re8.y);
                this.b = (int) typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
                this.c = (int) typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Exception e) {
                e.printStackTrace();
                if (typedArrayObtainStyledAttributes != null) {
                    typedArrayObtainStyledAttributes.recycle();
                }
            }
        } catch (Throwable th) {
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
            throw th;
        }
    }

    public static void a(UserAvatarView userAvatarView, String str, int i2, int i3, int i4) {
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        ImageView imageView4;
        ImageView imageView5;
        String str2 = (i4 & 1) != 0 ? null : str;
        int i5 = (i4 & 2) != 0 ? 0 : R.drawable.icon_user_head_gery;
        if ((i4 & 8) != 0) {
            i2 = 0;
        }
        if ((i4 & 16) != 0) {
            i3 = 0;
        }
        int i6 = userAvatarView.c;
        int i7 = userAvatarView.b;
        try {
            if (userAvatarView.a == null) {
                w7b w7bVarC = z02.c(LayoutInflater.from(userAvatarView.getContext()), R.layout.view_user_avatar_layout, userAvatarView, true);
                w7bVarC.getClass();
                yeb yebVar = (yeb) w7bVarC;
                userAvatarView.a = yebVar;
                ImageView imageView6 = yebVar.r;
                imageView6.getClass();
                u8b.a(imageView6, Integer.valueOf(i7 > 0 ? i7 : -1), Integer.valueOf(i6 > 0 ? i6 : -1));
            }
            if (i3 == 0) {
                i3 = R.drawable.icon_default_head;
            }
            if (i5 != 0) {
                yeb yebVar2 = userAvatarView.a;
                if (yebVar2 != null && (imageView5 = yebVar2.r) != null) {
                    imageView5.setImageResource(i5);
                }
            } else if (str2 == null || str2.length() <= 0) {
                yeb yebVar3 = userAvatarView.a;
                if (yebVar3 != null && (imageView = yebVar3.r) != null) {
                    imageView.setImageDrawable(ji1.h(i3));
                }
            } else {
                yeb yebVar4 = userAvatarView.a;
                f6c.A(yebVar4 != null ? yebVar4.r : null, str2, Integer.valueOf(i3), null, null, new Pair(Integer.valueOf(i7), Integer.valueOf(i6)), false, null, 8088);
            }
            yeb yebVar5 = userAvatarView.a;
            if (i2 == 0) {
                if (yebVar5 == null || (imageView2 = yebVar5.q) == null) {
                    return;
                }
                imageView2.setVisibility(8);
                return;
            }
            if (yebVar5 != null && (imageView4 = yebVar5.q) != null) {
                imageView4.setVisibility(0);
            }
            yeb yebVar6 = userAvatarView.a;
            if (yebVar6 == null || (imageView3 = yebVar6.q) == null) {
                return;
            }
            imageView3.setImageResource(i2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a != null) {
            return;
        }
        w7b w7bVarC = z02.c(LayoutInflater.from(getContext()), R.layout.view_user_avatar_layout, this, true);
        w7bVarC.getClass();
        yeb yebVar = (yeb) w7bVarC;
        this.a = yebVar;
        ImageView imageView = yebVar.r;
        imageView.getClass();
        int i2 = this.b;
        if (i2 <= 0) {
            i2 = -1;
        }
        Integer numValueOf = Integer.valueOf(i2);
        int i3 = this.c;
        u8b.a(imageView, numValueOf, Integer.valueOf(i3 > 0 ? i3 : -1));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserAvatarView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserAvatarView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ UserAvatarView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
