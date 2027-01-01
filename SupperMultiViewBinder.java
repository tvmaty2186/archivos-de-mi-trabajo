package com.newleaf.app.android.victor.base.multitype;

import androidx.recyclerview.widget.c0;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ds5;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B\u0011\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Lcom/newleaf/app/android/victor/base/multitype/SupperMultiViewBinder;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/recyclerview/widget/c0;", "VH", "Lcom/newleaf/app/android/victor/base/multitype/ItemViewBinder;", "Lds5;", "mLifecycleOwner", "<init>", "(Lds5;)V", "Lds5;", "getMLifecycleOwner", "()Lds5;", "setMLifecycleOwner", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SupperMultiViewBinder<T, VH extends c0> extends ItemViewBinder<T, VH> {

    @Nullable
    private ds5 mLifecycleOwner;

    public SupperMultiViewBinder(@Nullable ds5 ds5Var) {
        this.mLifecycleOwner = ds5Var;
    }

    @Nullable
    public final ds5 getMLifecycleOwner() {
        return this.mLifecycleOwner;
    }

    public final void setMLifecycleOwner(@Nullable ds5 ds5Var) {
        this.mLifecycleOwner = ds5Var;
    }
}
