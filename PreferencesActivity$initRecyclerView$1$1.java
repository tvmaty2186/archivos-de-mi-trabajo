package com.newleaf.app.android.victor.profile.preference;

import defpackage.r58;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class PreferencesActivity$initRecyclerView$1$1 extends FunctionReferenceImpl implements Function1<r58, Unit> {
    public PreferencesActivity$initRecyclerView$1$1(Object obj) {
        super(1, obj, c.class, "togglePreferenceTag", "togglePreferenceTag(Lcom/newleaf/app/android/victor/profile/preference/PreferencesTagItem;)V", 0);
    }

    public final void invoke(r58 r58Var) {
        r58Var.getClass();
        c cVar = (c) this.receiver;
        cVar.getClass();
        r58Var.getClass();
        PreferenceTagInfo preferenceTagInfo = r58Var.c;
        preferenceTagInfo.setSelected(!preferenceTagInfo.isSelected());
        cVar.m();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((r58) obj);
        return Unit.a;
    }
}
