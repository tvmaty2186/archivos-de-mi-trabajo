package com.newleaf.app.android.victor.util;

import defpackage.fza;
import defpackage.gza;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class i implements Function0 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ p b;
    public final /* synthetic */ Ref$IntRef c;
    public final /* synthetic */ Ref$BooleanRef d;
    public final /* synthetic */ Object e;

    public /* synthetic */ i(gza gzaVar, p pVar, Ref$BooleanRef ref$BooleanRef, Ref$BooleanRef ref$BooleanRef2, Ref$IntRef ref$IntRef) {
        this.b = pVar;
        this.c = ref$IntRef;
        this.d = ref$BooleanRef;
        this.e = ref$BooleanRef2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        Object obj = this.e;
        Ref$BooleanRef ref$BooleanRef = this.d;
        Ref$IntRef ref$IntRef = this.c;
        p pVar = this.b;
        switch (i2) {
            case 0:
                Ref$BooleanRef ref$BooleanRef2 = (Ref$BooleanRef) obj;
                ValueAnimatorSet$State valueAnimatorSet$State = pVar.c;
                if (valueAnimatorSet$State != ValueAnimatorSet$State.CANCELLED && valueAnimatorSet$State != ValueAnimatorSet$State.COMPLETED && valueAnimatorSet$State != ValueAnimatorSet$State.ERROR) {
                    int i3 = ref$IntRef.element - 1;
                    ref$IntRef.element = i3;
                    if (i3 == 0 && !ref$BooleanRef.element && !ref$BooleanRef2.element) {
                        Function1 function1 = pVar.k;
                        if (function1 != null) {
                            function1.invoke(Integer.valueOf(pVar.e));
                        }
                        pVar.e++;
                        pVar.m();
                    }
                }
                break;
            default:
                fza fzaVar = (fza) obj;
                ValueAnimatorSet$State valueAnimatorSet$State2 = pVar.c;
                if (valueAnimatorSet$State2 != ValueAnimatorSet$State.CANCELLED && valueAnimatorSet$State2 != ValueAnimatorSet$State.COMPLETED && valueAnimatorSet$State2 != ValueAnimatorSet$State.ERROR) {
                    int i4 = ref$IntRef.element - 1;
                    ref$IntRef.element = i4;
                    if (i4 == 0 && !ref$BooleanRef.element) {
                        fzaVar.invoke();
                    }
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ i(p pVar, Ref$IntRef ref$IntRef, Ref$BooleanRef ref$BooleanRef, fza fzaVar) {
        this.b = pVar;
        this.c = ref$IntRef;
        this.d = ref$BooleanRef;
        this.e = fzaVar;
    }
}
