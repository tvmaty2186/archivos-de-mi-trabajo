package com.newleaf.app.android.victor.view;

import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.w;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.ap3;
import defpackage.wp8;
import defpackage.yz0;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/newleaf/app/android/victor/view/TryCrashStaggeredGridLayoutManager;", "Landroidx/recyclerview/widget/StaggeredGridLayoutManager;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TryCrashStaggeredGridLayoutManager extends StaggeredGridLayoutManager {
    public boolean y;
    public boolean z;

    public TryCrashStaggeredGridLayoutManager(int i2) {
        super(i2);
        this.y = true;
        this.z = true;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.v
    public final void onScrollStateChanged(int i2) {
        try {
            super.onScrollStateChanged(i2);
        } catch (Exception e) {
            yz0.n(e, "onScrollStateChanged error:", "TryCrashStaggeredGridLayoutManager");
            if (this.z) {
                FirebaseCrashlytics firebaseCrashlyticsC = ap3.c();
                if (firebaseCrashlyticsC != null) {
                    firebaseCrashlyticsC.recordException(e);
                }
                this.z = false;
            }
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.v
    public final int scrollVerticallyBy(int i2, w wVar, wp8 wp8Var) {
        try {
            return scrollBy(i2, wVar, wp8Var);
        } catch (Exception e) {
            yz0.n(e, "scrollVerticallyBy error:", "TryCrashStaggeredGridLayoutManager");
            if (this.y) {
                FirebaseCrashlytics firebaseCrashlyticsC = ap3.c();
                if (firebaseCrashlyticsC != null) {
                    firebaseCrashlyticsC.recordException(e);
                }
                this.y = false;
            }
            return 0;
        }
    }
}
