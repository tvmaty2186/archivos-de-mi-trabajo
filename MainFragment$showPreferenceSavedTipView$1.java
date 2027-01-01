package com.newleaf.app.android.victor.hall;

import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class MainFragment$showPreferenceSavedTipView$1 extends FunctionReferenceImpl implements Function0<String> {
    public MainFragment$showPreferenceSavedTipView$1(Object obj) {
        super(0, obj, MainFragment.class, "currentPrimaryPageName", "currentPrimaryPageName()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        MainFragment mainFragment = (MainFragment) this.receiver;
        LinkedHashSet linkedHashSet = MainFragment.L;
        return mainFragment.H();
    }
}
