package com.newleaf.app.android.victor.profile.v2;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.profile.v2.ProfileVipCardV2View;
import com.newleaf.app.android.victor.view.AutoPollRecyclerViewV2;
import defpackage.fdb;
import defpackage.goa;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.qhc;
import defpackage.u88;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u0013B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR0\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/profile/v2/ProfileVipCardV2View;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function1;", "", "u", "Lkotlin/jvm/functions/Function1;", "getOnCardClick", "()Lkotlin/jvm/functions/Function1;", "setOnCardClick", "(Lkotlin/jvm/functions/Function1;)V", "onCardClick", "u88", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ProfileVipCardV2View extends ConstraintLayout {
    public static final /* synthetic */ int w = 0;
    public final fdb s;
    public final u88 t;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public Function1 onCardClick;
    public int v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileVipCardV2View(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        final int i3 = 0;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_profile_vip_card_v2, (ViewGroup) this, false);
        addView(viewInflate);
        int i4 = R.id.content;
        LinearLayout linearLayout = (LinearLayout) qhc.z(R.id.content, viewInflate);
        if (linearLayout != null) {
            i4 = R.id.iv_crown;
            ImageView imageView = (ImageView) qhc.z(R.id.iv_crown, viewInflate);
            if (imageView != null) {
                i4 = R.id.iv_intersect;
                ImageView imageView2 = (ImageView) qhc.z(R.id.iv_intersect, viewInflate);
                if (imageView2 != null) {
                    i4 = R.id.rv_benefits;
                    AutoPollRecyclerViewV2 autoPollRecyclerViewV2 = (AutoPollRecyclerViewV2) qhc.z(R.id.rv_benefits, viewInflate);
                    if (autoPollRecyclerViewV2 != null) {
                        i4 = R.id.tv_action;
                        TextView textView = (TextView) qhc.z(R.id.tv_action, viewInflate);
                        if (textView != null) {
                            i4 = R.id.tv_discount;
                            TextView textView2 = (TextView) qhc.z(R.id.tv_discount, viewInflate);
                            if (textView2 != null) {
                                i4 = R.id.tv_subtitle;
                                AppCompatTextView appCompatTextView = (AppCompatTextView) qhc.z(R.id.tv_subtitle, viewInflate);
                                if (appCompatTextView != null) {
                                    i4 = R.id.tv_title;
                                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) qhc.z(R.id.tv_title, viewInflate);
                                    if (appCompatTextView2 != null) {
                                        i4 = R.id.v_discount;
                                        LinearLayout linearLayout2 = (LinearLayout) qhc.z(R.id.v_discount, viewInflate);
                                        if (linearLayout2 != null) {
                                            i4 = R.id.v_double_vip;
                                            LinearLayout linearLayout3 = (LinearLayout) qhc.z(R.id.v_double_vip, viewInflate);
                                            if (linearLayout3 != null) {
                                                i4 = R.id.v_double_vip_red_point;
                                                View viewZ = qhc.z(R.id.v_double_vip_red_point, viewInflate);
                                                if (viewZ != null) {
                                                    this.s = new fdb((ConstraintLayout) viewInflate, linearLayout, imageView, imageView2, autoPollRecyclerViewV2, textView, textView2, appCompatTextView, appCompatTextView2, linearLayout2, linearLayout3, viewZ);
                                                    final int i5 = 1;
                                                    u88 u88Var = new u88(1);
                                                    u88Var.j = EmptyList.INSTANCE;
                                                    this.t = u88Var;
                                                    boolean zX = ji1.x();
                                                    autoPollRecyclerViewV2.setLayoutDirection(zX ? 1 : 0);
                                                    autoPollRecyclerViewV2.setFirstInterval(500L);
                                                    autoPollRecyclerViewV2.setAnimInterval(4600L);
                                                    autoPollRecyclerViewV2.setResumeInterval(500L);
                                                    int iE = goa.e(92.0f);
                                                    autoPollRecyclerViewV2.setDistanceOnce(zX ? -iE : iE);
                                                    autoPollRecyclerViewV2.setLayoutManager(new LinearLayoutManager(context, 0, false));
                                                    autoPollRecyclerViewV2.setAdapter(u88Var);
                                                    autoPollRecyclerViewV2.setOnClickListener(new View.OnClickListener(this) { // from class: b98
                                                        public final /* synthetic */ ProfileVipCardV2View b;

                                                        {
                                                            this.b = this;
                                                        }

                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            int i6 = i3;
                                                            ProfileVipCardV2View profileVipCardV2View = this.b;
                                                            switch (i6) {
                                                                case 0:
                                                                    Function1 function1 = profileVipCardV2View.onCardClick;
                                                                    if (function1 != null) {
                                                                        function1.invoke(0);
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    Function1 function2 = profileVipCardV2View.onCardClick;
                                                                    if (function2 != null) {
                                                                        function2.invoke(0);
                                                                    }
                                                                    break;
                                                                case 2:
                                                                    Function1 function3 = profileVipCardV2View.onCardClick;
                                                                    if (function3 != null) {
                                                                        function3.invoke(Integer.valueOf(profileVipCardV2View.v));
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i7 = ProfileVipCardV2View.w;
                                                                    Lazy lazy = s2b.a;
                                                                    s2b.k().g("profile_vip_card_double_vip_tips_click", true);
                                                                    profileVipCardV2View.s.a.setVisibility(8);
                                                                    Function1 function4 = profileVipCardV2View.onCardClick;
                                                                    if (function4 != null) {
                                                                        function4.invoke(3);
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    setOnClickListener(new View.OnClickListener(this) { // from class: b98
                                                        public final /* synthetic */ ProfileVipCardV2View b;

                                                        {
                                                            this.b = this;
                                                        }

                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            int i6 = i5;
                                                            ProfileVipCardV2View profileVipCardV2View = this.b;
                                                            switch (i6) {
                                                                case 0:
                                                                    Function1 function1 = profileVipCardV2View.onCardClick;
                                                                    if (function1 != null) {
                                                                        function1.invoke(0);
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    Function1 function2 = profileVipCardV2View.onCardClick;
                                                                    if (function2 != null) {
                                                                        function2.invoke(0);
                                                                    }
                                                                    break;
                                                                case 2:
                                                                    Function1 function3 = profileVipCardV2View.onCardClick;
                                                                    if (function3 != null) {
                                                                        function3.invoke(Integer.valueOf(profileVipCardV2View.v));
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i7 = ProfileVipCardV2View.w;
                                                                    Lazy lazy = s2b.a;
                                                                    s2b.k().g("profile_vip_card_double_vip_tips_click", true);
                                                                    profileVipCardV2View.s.a.setVisibility(8);
                                                                    Function1 function4 = profileVipCardV2View.onCardClick;
                                                                    if (function4 != null) {
                                                                        function4.invoke(3);
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    final int i6 = 2;
                                                    textView.setOnClickListener(new View.OnClickListener(this) { // from class: b98
                                                        public final /* synthetic */ ProfileVipCardV2View b;

                                                        {
                                                            this.b = this;
                                                        }

                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            int i7 = i6;
                                                            ProfileVipCardV2View profileVipCardV2View = this.b;
                                                            switch (i7) {
                                                                case 0:
                                                                    Function1 function1 = profileVipCardV2View.onCardClick;
                                                                    if (function1 != null) {
                                                                        function1.invoke(0);
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    Function1 function2 = profileVipCardV2View.onCardClick;
                                                                    if (function2 != null) {
                                                                        function2.invoke(0);
                                                                    }
                                                                    break;
                                                                case 2:
                                                                    Function1 function3 = profileVipCardV2View.onCardClick;
                                                                    if (function3 != null) {
                                                                        function3.invoke(Integer.valueOf(profileVipCardV2View.v));
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i8 = ProfileVipCardV2View.w;
                                                                    Lazy lazy = s2b.a;
                                                                    s2b.k().g("profile_vip_card_double_vip_tips_click", true);
                                                                    profileVipCardV2View.s.a.setVisibility(8);
                                                                    Function1 function4 = profileVipCardV2View.onCardClick;
                                                                    if (function4 != null) {
                                                                        function4.invoke(3);
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    final int i7 = 3;
                                                    linearLayout3.setOnClickListener(new View.OnClickListener(this) { // from class: b98
                                                        public final /* synthetic */ ProfileVipCardV2View b;

                                                        {
                                                            this.b = this;
                                                        }

                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            int i8 = i7;
                                                            ProfileVipCardV2View profileVipCardV2View = this.b;
                                                            switch (i8) {
                                                                case 0:
                                                                    Function1 function1 = profileVipCardV2View.onCardClick;
                                                                    if (function1 != null) {
                                                                        function1.invoke(0);
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    Function1 function2 = profileVipCardV2View.onCardClick;
                                                                    if (function2 != null) {
                                                                        function2.invoke(0);
                                                                    }
                                                                    break;
                                                                case 2:
                                                                    Function1 function3 = profileVipCardV2View.onCardClick;
                                                                    if (function3 != null) {
                                                                        function3.invoke(Integer.valueOf(profileVipCardV2View.v));
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i9 = ProfileVipCardV2View.w;
                                                                    Lazy lazy = s2b.a;
                                                                    s2b.k().g("profile_vip_card_double_vip_tips_click", true);
                                                                    profileVipCardV2View.s.a.setVisibility(8);
                                                                    Function1 function4 = profileVipCardV2View.onCardClick;
                                                                    if (function4 != null) {
                                                                        function4.invoke(3);
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        j2b.o("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i4)));
        throw null;
    }

    @Nullable
    public final Function1<Integer, Unit> getOnCardClick() {
        return this.onCardClick;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        AutoPollRecyclerViewV2 autoPollRecyclerViewV2 = (AutoPollRecyclerViewV2) this.s.f2763i;
        autoPollRecyclerViewV2.c = false;
        autoPollRecyclerViewV2.removeCallbacks(autoPollRecyclerViewV2.a);
        autoPollRecyclerViewV2.stopScroll();
        super.onDetachedFromWindow();
    }

    public final void q() {
        boolean zIsAttachedToWindow = isAttachedToWindow();
        fdb fdbVar = this.s;
        if (!zIsAttachedToWindow || ((AutoPollRecyclerViewV2) fdbVar.f2763i).getVisibility() != 0 || this.t.getItemCount() <= 0) {
            AutoPollRecyclerViewV2 autoPollRecyclerViewV2 = (AutoPollRecyclerViewV2) fdbVar.f2763i;
            autoPollRecyclerViewV2.c = false;
            autoPollRecyclerViewV2.removeCallbacks(autoPollRecyclerViewV2.a);
            autoPollRecyclerViewV2.stopScroll();
            return;
        }
        AutoPollRecyclerViewV2 autoPollRecyclerViewV3 = (AutoPollRecyclerViewV2) fdbVar.f2763i;
        if (autoPollRecyclerViewV3.c) {
            return;
        }
        autoPollRecyclerViewV3.d = true;
        autoPollRecyclerViewV3.c = true;
        autoPollRecyclerViewV3.postDelayed(autoPollRecyclerViewV3.a, autoPollRecyclerViewV3.firstInterval);
    }

    public final void setOnCardClick(@Nullable Function1<? super Integer, Unit> function1) {
        this.onCardClick = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileVipCardV2View(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileVipCardV2View(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ ProfileVipCardV2View(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
