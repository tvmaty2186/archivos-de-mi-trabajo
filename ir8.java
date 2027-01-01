package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.text.RegexOption;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ir8 implements Function1 {
    public final /* synthetic */ int a;

    public ir8(int i2) {
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(RegexOption regexOption) {
        RegexOption regexOption2 = regexOption;
        return Boolean.valueOf((this.a & regexOption2.getMask()) == regexOption2.getValue());
    }
}
