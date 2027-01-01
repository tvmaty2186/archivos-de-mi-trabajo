package com.newleaf.app.android.victor.database;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class PushIndexRepository$checkRemoveConfig$2$1$1 implements Function1<PushIndexEntity, CharSequence> {
    public static final PushIndexRepository$checkRemoveConfig$2$1$1 INSTANCE = new PushIndexRepository$checkRemoveConfig$2$1$1();

    @Override // kotlin.jvm.functions.Function1
    public final CharSequence invoke(PushIndexEntity pushIndexEntity) {
        pushIndexEntity.getClass();
        String str = pushIndexEntity.pushId;
        str.getClass();
        return str;
    }
}
