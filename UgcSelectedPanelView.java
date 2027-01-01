package com.newleaf.app.android.victor.profile.ugcPlayList.select;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.PathInterpolator;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.profile.ugcPlayList.bean.UgcDraftBook;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ara;
import defpackage.cd1;
import defpackage.e05;
import defpackage.gf7;
import defpackage.goa;
import defpackage.lb0;
import defpackage.m01;
import defpackage.mk3;
import defpackage.pr9;
import defpackage.ql9;
import defpackage.veb;
import defpackage.w7b;
import defpackage.xz8;
import defpackage.yqa;
import defpackage.z02;
import defpackage.zqa;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nR0\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR0\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u000f\u001a\u0004\b\u001f\u0010\u0011\"\u0004\b \u0010\u0013¨\u0006\""}, d2 = {"Lcom/newleaf/app/android/victor/profile/ugcPlayList/select/UgcSelectedPanelView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "getPanelHiddenTranslation", "()F", "Lkotlin/Function1;", "Lcom/newleaf/app/android/victor/profile/ugcPlayList/bean/UgcDraftBook;", "", "u", "Lkotlin/jvm/functions/Function1;", "getOnRemoveClick", "()Lkotlin/jvm/functions/Function1;", "setOnRemoveClick", "(Lkotlin/jvm/functions/Function1;)V", "onRemoveClick", "Lkotlin/Function0;", "v", "Lkotlin/jvm/functions/Function0;", "getOnAddClick", "()Lkotlin/jvm/functions/Function0;", "setOnAddClick", "(Lkotlin/jvm/functions/Function0;)V", "onAddClick", "", "w", "getOnPanelHeightChanged", "setOnPanelHeightChanged", "onPanelHeightChanged", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UgcSelectedPanelView extends ConstraintLayout {
    public static final /* synthetic */ int G = 0;
    public gf7 A;
    public int B;
    public final int C;
    public final PathInterpolator D;
    public final PathInterpolator E;
    public final ObservableListMultiTypeAdapter F;
    public final veb s;
    public final ObservableArrayList t;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public Function1 onRemoveClick;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public Function0 onAddClick;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public Function1 onPanelHeightChanged;
    public boolean x;
    public boolean y;
    public ValueAnimator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UgcSelectedPanelView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        w7b w7bVarC = z02.c(LayoutInflater.from(context), R.layout.view_ugc_selected_panel, this, true);
        w7bVarC.getClass();
        veb vebVar = (veb) w7bVarC;
        this.s = vebVar;
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.t = observableArrayList;
        this.C = vebVar.r.getPaddingBottom();
        this.D = new PathInterpolator(0.0f, 0.0f, 0.31325302f, 1.188755f);
        this.E = new PathInterpolator(0.7f, 0.0f, 1.0f, 0.5f);
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(observableArrayList);
        observableListMultiTypeAdapter.register(UgcDraftBook.class, (ItemViewDelegate) new zqa(this, xz8.D(this)));
        this.F = observableListMultiTypeAdapter;
        RecyclerView recyclerView = vebVar.t;
        recyclerView.getClass();
        lb0.Y(recyclerView, new ql9(goa.e(4.0f), 0, goa.e(4.0f), 0, 0, 0, null, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE));
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        goa.n(new pr9(this, 9), vebVar.q);
        addOnLayoutChangeListener(new m01(this, 8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getPanelHiddenTranslation() {
        return Math.max(goa.e(194.0f), Math.max(getHeight(), this.s.r.getHeight()));
    }

    @Nullable
    public final Function0<Unit> getOnAddClick() {
        return this.onAddClick;
    }

    @Nullable
    public final Function1<Integer, Unit> getOnPanelHeightChanged() {
        return this.onPanelHeightChanged;
    }

    @Nullable
    public final Function1<UgcDraftBook, Unit> getOnRemoveClick() {
        return this.onRemoveClick;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        u(0);
        if (!this.x) {
            setTranslationY(getPanelHiddenTranslation());
            return;
        }
        setVisibility(0);
        if (this.y) {
            return;
        }
        setTranslationY(0.0f);
        post(new yqa(this, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        r();
        animate().setUpdateListener(null);
        animate().cancel();
        this.y = false;
        if (this.x) {
            setTranslationY(0.0f);
        } else {
            setTranslationY(getPanelHiddenTranslation());
            setVisibility(8);
        }
        super.onDetachedFromWindow();
    }

    public final void r() {
        this.B++;
        gf7 gf7Var = this.A;
        if (gf7Var != null) {
            gf7Var.b();
        }
        this.A = null;
        ValueAnimator valueAnimator = this.z;
        this.z = null;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        u(0);
    }

    public final void s() {
        if (this.x && (!isLaidOut() || getHeight() <= 0 || this.s.r.getHeight() <= 0)) {
            this.x = false;
            r();
            animate().setUpdateListener(null);
            animate().cancel();
            this.y = false;
            setTranslationY(goa.e(194.0f));
            setVisibility(8);
            Function1 function1 = this.onPanelHeightChanged;
            if (function1 != null) {
                function1.invoke(0);
                return;
            }
            return;
        }
        float panelHiddenTranslation = getPanelHiddenTranslation();
        if (this.x) {
            this.x = false;
            this.y = true;
            r();
            animate().setUpdateListener(null);
            animate().cancel();
            Function1 function2 = this.onPanelHeightChanged;
            if (function2 != null) {
                function2.invoke(0);
            }
            animate().translationY(panelHiddenTranslation).setDuration(239L).setInterpolator(this.E).setUpdateListener(null).withEndAction(new yqa(this, 1)).start();
            return;
        }
        if (this.y) {
            return;
        }
        animate().cancel();
        setTranslationY(panelHiddenTranslation);
        setVisibility(8);
        Function1 function3 = this.onPanelHeightChanged;
        if (function3 != null) {
            function3.invoke(0);
        }
    }

    public final void setOnAddClick(@Nullable Function0<Unit> function0) {
        this.onAddClick = function0;
    }

    public final void setOnPanelHeightChanged(@Nullable Function1<? super Integer, Unit> function1) {
        this.onPanelHeightChanged = function1;
    }

    public final void setOnRemoveClick(@Nullable Function1<? super UgcDraftBook, Unit> function1) {
        this.onRemoveClick = function1;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0020 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void t(ObservableArrayList observableArrayList) {
        Integer numValueOf;
        if (observableArrayList == null || observableArrayList.isEmpty()) {
            s();
            return;
        }
        ObservableArrayList observableArrayList2 = this.t;
        observableArrayList2.getClass();
        observableArrayList.getClass();
        if (observableArrayList2.size() == observableArrayList.size() + 1) {
            int size = observableArrayList2.size();
            numValueOf = null;
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    if (numValueOf != null) {
                        int iIntValue = numValueOf.intValue();
                        Iterable iterableG = cd1.g(observableArrayList);
                        if (!(iterableG instanceof Collection) || !((Collection) iterableG).isEmpty()) {
                            e05 it = iterableG.iterator();
                            while (it.c) {
                                int iNextInt = it.nextInt();
                                if (!Intrinsics.b(observableArrayList2.get(iNextInt < iIntValue ? iNextInt : iNextInt + 1), observableArrayList.get(iNextInt))) {
                                }
                            }
                            break;
                        }
                        break;
                    }
                } else {
                    Iterable iterableG2 = cd1.g(observableArrayList);
                    if (!(iterableG2 instanceof Collection) || !((Collection) iterableG2).isEmpty()) {
                        e05 it2 = iterableG2.iterator();
                        while (true) {
                            if (it2.c) {
                                int iNextInt2 = it2.nextInt();
                                if (!Intrinsics.b(((UgcDraftBook) observableArrayList2.get(iNextInt2 < i2 ? iNextInt2 : iNextInt2 + 1)).getBookId(), ((UgcDraftBook) observableArrayList.get(iNextInt2)).getBookId())) {
                                }
                            } else if (numValueOf != null) {
                                numValueOf = Integer.valueOf(i2);
                            }
                        }
                    } else if (numValueOf != null) {
                        numValueOf = Integer.valueOf(i2);
                    }
                    i2++;
                }
                numValueOf = null;
                break;
            }
        } else {
            numValueOf = null;
            break;
        }
        if (numValueOf != null) {
            observableArrayList2.remove(numValueOf.intValue());
            int size2 = observableArrayList2.size() - numValueOf.intValue();
            if (size2 > 0) {
                this.F.notifyItemRangeChanged(numValueOf.intValue(), size2, mk3.v);
            }
        } else {
            observableArrayList2.setNewData(observableArrayList);
        }
        boolean z = observableArrayList2.size() < 5;
        String strValueOf = String.valueOf(observableArrayList2.size());
        veb vebVar = this.s;
        TextView textView = vebVar.u;
        Group group = vebVar.s;
        textView.setText(getContext().getString(R.string.ugc_series_count, strValueOf));
        if (observableArrayList2.isEmpty() || !z) {
            group.getClass();
            group.setVisibility(8);
        } else {
            group.getClass();
            group.setVisibility(0);
        }
        if (observableArrayList2.isEmpty()) {
            s();
        } else if (!this.x) {
            Float fValueOf = Float.valueOf(getTranslationY());
            if (!this.y) {
                fValueOf = null;
            }
            this.x = true;
            r();
            animate().setUpdateListener(null);
            animate().cancel();
            this.y = true;
            setTranslationY(fValueOf != null ? fValueOf.floatValue() : getPanelHiddenTranslation());
            u(0);
            setVisibility(0);
            int i3 = this.B + 1;
            this.B = i3;
            this.A = gf7.a(this, new ara(this, i3, this, fValueOf));
        }
        if (numValueOf != null || observableArrayList2.isEmpty()) {
            return;
        }
        vebVar.t.scrollToPosition(observableArrayList2.size() - 1);
    }

    public final void u(int i2) {
        ConstraintLayout constraintLayout = this.s.r;
        constraintLayout.getClass();
        if (i2 < 0) {
            i2 = 0;
        }
        int i3 = this.C + i2;
        if (constraintLayout.getPaddingBottom() == i3) {
            return;
        }
        constraintLayout.setPaddingRelative(constraintLayout.getPaddingStart(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingEnd(), i3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UgcSelectedPanelView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ UgcSelectedPanelView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
