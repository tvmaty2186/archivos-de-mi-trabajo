package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.VipContainerView;
import com.newleaf.app.android.victor.view.roundview.RoundConstraintLayout;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.goa;
import defpackage.ji1;
import defpackage.mfb;
import defpackage.nw7;
import defpackage.re8;
import defpackage.u8b;
import defpackage.w34;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR#\u0010\u0014\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R0\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/newleaf/app/android/victor/view/VipContainerView;", "Lcom/newleaf/app/android/victor/view/roundview/RoundConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "setDefaultSelectStatus", "(I)V", "Lmfb;", "kotlin.jvm.PlatformType", "u", "Lkotlin/Lazy;", "getMBinding", "()Lmfb;", "mBinding", "Lkotlin/Function1;", "C", "Lkotlin/jvm/functions/Function1;", "getTabSelectAction", "()Lkotlin/jvm/functions/Function1;", "setTabSelectAction", "(Lkotlin/jvm/functions/Function1;)V", "tabSelectAction", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VipContainerView extends RoundConstraintLayout {
    public static final /* synthetic */ int D = 0;
    public final int A;
    public final float B;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public Function1 tabSelectAction;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Lazy mBinding;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipContainerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.mBinding = kotlin.a.b(new nw7(this, 20));
        this.v = R.drawable.bg_vip_center_left;
        this.w = R.drawable.bg_vip_center_right;
        this.x = R.drawable.bg_292929_to_000000;
        this.y = -1;
        this.z = -1;
        this.A = -1;
        this.B = 8.0f;
        final int i3 = 0;
        setClipChildren(false);
        final int i4 = 1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = null;
            try {
                try {
                    typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, re8.B);
                    this.v = typedArrayObtainStyledAttributes.getResourceId(1, R.drawable.bg_vip_center_left);
                    this.w = typedArrayObtainStyledAttributes.getResourceId(3, R.drawable.bg_vip_center_right);
                    this.x = typedArrayObtainStyledAttributes.getResourceId(0, R.drawable.bg_292929_to_000000);
                    this.y = typedArrayObtainStyledAttributes.getColor(5, -1);
                    this.z = typedArrayObtainStyledAttributes.getColor(2, -1);
                    this.A = typedArrayObtainStyledAttributes.getColor(4, -1);
                    this.B = typedArrayObtainStyledAttributes.getInteger(6, 8);
                } catch (Exception e) {
                    e.printStackTrace();
                    if (typedArrayObtainStyledAttributes != null) {
                    }
                    mfb mBinding = getMBinding();
                    setRadiusTopLeft(this.B);
                    setRadiusTopRight(this.B);
                    setBackgroundResource(this.x);
                    mBinding.t.setBackgroundResource(this.v);
                    mBinding.v.setBackgroundResource(this.w);
                    goa.n(new Function0(this) { // from class: ggb
                        public final /* synthetic */ VipContainerView b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i5 = i3;
                            VipContainerView vipContainerView = this.b;
                            switch (i5) {
                                case 0:
                                    int i6 = VipContainerView.D;
                                    vipContainerView.r(1);
                                    Function1 function1 = vipContainerView.tabSelectAction;
                                    if (function1 != null) {
                                        function1.invoke(1);
                                    }
                                    break;
                                default:
                                    int i7 = VipContainerView.D;
                                    vipContainerView.r(2);
                                    Function1 function2 = vipContainerView.tabSelectAction;
                                    if (function2 != null) {
                                        function2.invoke(2);
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    }, mBinding.q);
                    goa.n(new Function0(this) { // from class: ggb
                        public final /* synthetic */ VipContainerView b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i5 = i4;
                            VipContainerView vipContainerView = this.b;
                            switch (i5) {
                                case 0:
                                    int i6 = VipContainerView.D;
                                    vipContainerView.r(1);
                                    Function1 function1 = vipContainerView.tabSelectAction;
                                    if (function1 != null) {
                                        function1.invoke(1);
                                    }
                                    break;
                                default:
                                    int i7 = VipContainerView.D;
                                    vipContainerView.r(2);
                                    Function1 function2 = vipContainerView.tabSelectAction;
                                    if (function2 != null) {
                                        function2.invoke(2);
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    }, mBinding.r);
                }
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                if (typedArrayObtainStyledAttributes != null) {
                    typedArrayObtainStyledAttributes.recycle();
                }
                throw th;
            }
        }
        mfb mBinding2 = getMBinding();
        setRadiusTopLeft(this.B);
        setRadiusTopRight(this.B);
        setBackgroundResource(this.x);
        mBinding2.t.setBackgroundResource(this.v);
        mBinding2.v.setBackgroundResource(this.w);
        goa.n(new Function0(this) { // from class: ggb
            public final /* synthetic */ VipContainerView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i3;
                VipContainerView vipContainerView = this.b;
                switch (i5) {
                    case 0:
                        int i6 = VipContainerView.D;
                        vipContainerView.r(1);
                        Function1 function1 = vipContainerView.tabSelectAction;
                        if (function1 != null) {
                            function1.invoke(1);
                        }
                        break;
                    default:
                        int i7 = VipContainerView.D;
                        vipContainerView.r(2);
                        Function1 function2 = vipContainerView.tabSelectAction;
                        if (function2 != null) {
                            function2.invoke(2);
                        }
                        break;
                }
                return Unit.a;
            }
        }, mBinding2.q);
        goa.n(new Function0(this) { // from class: ggb
            public final /* synthetic */ VipContainerView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                VipContainerView vipContainerView = this.b;
                switch (i5) {
                    case 0:
                        int i6 = VipContainerView.D;
                        vipContainerView.r(1);
                        Function1 function1 = vipContainerView.tabSelectAction;
                        if (function1 != null) {
                            function1.invoke(1);
                        }
                        break;
                    default:
                        int i7 = VipContainerView.D;
                        vipContainerView.r(2);
                        Function1 function2 = vipContainerView.tabSelectAction;
                        if (function2 != null) {
                            function2.invoke(2);
                        }
                        break;
                }
                return Unit.a;
            }
        }, mBinding2.r);
    }

    private final mfb getMBinding() {
        return (mfb) this.mBinding.getValue();
    }

    @Nullable
    public final Function1<Integer, Unit> getTabSelectAction() {
        return this.tabSelectAction;
    }

    public final void r(int i2) {
        mfb mBinding = getMBinding();
        int i3 = this.y;
        if (i2 != 2) {
            View view = mBinding.t;
            ImageView imageView = mBinding.u;
            ImageView imageView2 = mBinding.s;
            view.getClass();
            view.setVisibility(8);
            View view2 = mBinding.v;
            view2.getClass();
            view2.setVisibility(0);
            mBinding.w.setTextColor(this.z);
            mBinding.x.setTextColor(i3);
            imageView2.getClass();
            u8b.a(imageView2, Integer.valueOf(goa.e(20.0f)), Integer.valueOf(goa.e(20.0f)));
            imageView.getClass();
            u8b.a(imageView, Integer.valueOf(goa.e(20.0f)), Integer.valueOf(goa.e(20.0f)));
            imageView2.setImageResource(R.drawable.icon_vip_common_wheat_left);
            imageView.setImageResource(R.drawable.icon_vip_common_wheat_right);
            AppCompatTextView appCompatTextView = mBinding.y;
            appCompatTextView.getClass();
            w34.J(appCompatTextView, new String[]{"#F2CA91", "#FFF0DC", "#F2CA91"}, 0);
            return;
        }
        View view3 = mBinding.v;
        ImageView imageView3 = mBinding.u;
        ImageView imageView4 = mBinding.s;
        view3.getClass();
        view3.setVisibility(8);
        View view4 = mBinding.t;
        view4.getClass();
        view4.setVisibility(0);
        mBinding.x.setTextColor(this.A);
        mBinding.w.setTextColor(i3);
        imageView4.getClass();
        u8b.a(imageView4, Integer.valueOf(goa.e(40.0f)), Integer.valueOf(goa.e(20.0f)));
        imageView3.getClass();
        u8b.a(imageView3, Integer.valueOf(goa.e(40.0f)), Integer.valueOf(goa.e(20.0f)));
        int i4 = R.drawable.icon_vip_common_line_left;
        imageView4.setImageResource(R.drawable.icon_vip_common_line_left);
        imageView3.setImageResource(R.drawable.icon_vip_common_line_right);
        int i5 = ji1.x() ? R.drawable.icon_vip_common_line_left : R.drawable.icon_vip_common_line_right;
        if (ji1.x()) {
            i4 = R.drawable.icon_vip_common_line_right;
        }
        imageView4.setImageResource(i4);
        imageView3.setImageResource(i5);
        AppCompatTextView appCompatTextView2 = mBinding.y;
        appCompatTextView2.getClass();
        w34.J(appCompatTextView2, new String[]{"#FFC6A3", "#FFE8DD", "#FFC6A3"}, 0);
    }

    public final void s(String str) {
        AppCompatTextView appCompatTextView;
        mfb mBinding = getMBinding();
        if (mBinding == null || (appCompatTextView = mBinding.y) == null) {
            return;
        }
        if (str == null) {
            str = "";
        }
        appCompatTextView.setText(str);
    }

    public final void setDefaultSelectStatus(int index) {
        r(index);
    }

    public final void setTabSelectAction(@Nullable Function1<? super Integer, Unit> function1) {
        this.tabSelectAction = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VipContainerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VipContainerView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ VipContainerView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
