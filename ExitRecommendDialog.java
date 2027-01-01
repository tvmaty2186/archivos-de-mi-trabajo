package com.newleaf.app.android.victor.player.exitRecommend;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import defpackage.u44;
import defpackage.w7b;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/player/exitRecommend/ExitRecommendDialog;", "Lw7b;", "B", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ExitRecommendDialog<B extends w7b> extends BaseBottomDialog<B> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u44 f2207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function1 f2208i;
    public Function0 j;

    public abstract void y();

    public final void z(Function0 function0) {
        this.j = function0;
    }
}
