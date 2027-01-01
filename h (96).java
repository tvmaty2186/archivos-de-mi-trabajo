package com.newleaf.app.android.victor.util;

import defpackage.fza;
import defpackage.gza;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class h implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ p b;
    public final /* synthetic */ Ref$IntRef c;
    public final /* synthetic */ gza d;
    public final /* synthetic */ Ref$BooleanRef e;
    public final /* synthetic */ Object f;

    public /* synthetic */ h(p pVar, Ref$IntRef ref$IntRef, gza gzaVar, Ref$BooleanRef ref$BooleanRef, Object obj, int i2) {
        this.a = i2;
        this.b = pVar;
        this.c = ref$IntRef;
        this.d = gzaVar;
        this.e = ref$BooleanRef;
        this.f = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        Object obj = this.f;
        Ref$BooleanRef ref$BooleanRef = this.e;
        gza gzaVar = this.d;
        Ref$IntRef ref$IntRef = this.c;
        p pVar = this.b;
        switch (i2) {
            case 0:
                Ref$BooleanRef ref$BooleanRef2 = (Ref$BooleanRef) obj;
                ValueAnimatorSet$State valueAnimatorSet$State = pVar.c;
                if (valueAnimatorSet$State != ValueAnimatorSet$State.CANCELLED && valueAnimatorSet$State != ValueAnimatorSet$State.COMPLETED && valueAnimatorSet$State != ValueAnimatorSet$State.ERROR) {
                    p.l(gzaVar, pVar, ref$BooleanRef, ref$BooleanRef2, ref$IntRef);
                }
                break;
            default:
                fza fzaVar = (fza) obj;
                ValueAnimatorSet$State valueAnimatorSet$State2 = pVar.c;
                if (valueAnimatorSet$State2 != ValueAnimatorSet$State.CANCELLED && valueAnimatorSet$State2 != ValueAnimatorSet$State.COMPLETED && valueAnimatorSet$State2 != ValueAnimatorSet$State.ERROR) {
                    p.j(pVar, ref$IntRef, gzaVar, ref$BooleanRef, fzaVar);
                }
                break;
        }
        return Unit.a;
    }
}
