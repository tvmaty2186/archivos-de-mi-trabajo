package com.newleaf.app.android.victor.player.view;

import android.content.Context;
import com.newleaf.app.android.victor.base.mvvm.CommonActivity;
import defpackage.rp4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class PlayerContainerView2$showRecommendLayout$1$1 extends FunctionReferenceImpl implements Function2<Boolean, Boolean, Unit> {
    public PlayerContainerView2$showRecommendLayout$1$1(Object obj) {
        super(2, obj, PlayerContainerView2.class, "onSerialReminderDialogStateChanged", "onSerialReminderDialogStateChanged(ZZ)V", 0);
    }

    public final void invoke(boolean z, boolean z2) {
        PlayerContainerView2 playerContainerView2 = (PlayerContainerView2) this.receiver;
        playerContainerView2.r = z;
        if (z) {
            rp4.a(playerContainerView2, "PlayerContainerView2.serialReminderPermission", 6);
            return;
        }
        if (!z2) {
            playerContainerView2.s = null;
            return;
        }
        if (playerContainerView2.isUserPause || playerContainerView2.B) {
            return;
        }
        Context context = playerContainerView2.getContext();
        CommonActivity commonActivity = context instanceof CommonActivity ? (CommonActivity) context : null;
        if (commonActivity == null || !commonActivity.x) {
            return;
        }
        rp4.c(playerContainerView2, false, null, false, 7);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue());
        return Unit.a;
    }
}
