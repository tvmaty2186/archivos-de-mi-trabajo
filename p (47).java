package com.newleaf.app.android.victor.util;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;
import defpackage.cd1;
import defpackage.fza;
import defpackage.gza;
import defpackage.l2c;
import defpackage.tka;
import defpackage.y94;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class p {
    public static final boolean n;
    public int d;
    public int e;
    public DecelerateInterpolator g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Function0 f2329h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function0 f2330i;
    public Function0 j;
    public Function1 k;
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public ValueAnimatorSet$State c = ValueAnimatorSet$State.IDLE;
    public ValueAnimatorSet$PlayMode f = ValueAnimatorSet$PlayMode.TOGETHER;
    public final Lazy l = kotlin.a.b(new tka(8));
    public final LinkedHashMap m = new LinkedHashMap();

    static {
        Map map = y94.a;
        n = !y94.b();
    }

    public static final void i(fza fzaVar, gza gzaVar, p pVar, Ref$BooleanRef ref$BooleanRef, Ref$BooleanRef ref$BooleanRef2, Ref$IntRef ref$IntRef) {
        ArrayList arrayList = gzaVar.a;
        ValueAnimatorSet$State valueAnimatorSet$State = pVar.c;
        if (valueAnimatorSet$State == ValueAnimatorSet$State.CANCELLED || valueAnimatorSet$State == ValueAnimatorSet$State.COMPLETED || valueAnimatorSet$State == ValueAnimatorSet$State.ERROR) {
            return;
        }
        if (ref$IntRef.element >= arrayList.size()) {
            if (ref$BooleanRef.element) {
                return;
            }
            fzaVar.invoke();
            return;
        }
        ValueAnimator valueAnimator = (ValueAnimator) arrayList.get(ref$IntRef.element);
        TimeInterpolator timeInterpolator = gzaVar.c;
        if (timeInterpolator == null) {
            timeInterpolator = pVar.g;
        }
        if (timeInterpolator != null) {
            valueAnimator.setInterpolator(timeInterpolator);
        }
        ref$IntRef.element++;
        try {
            valueAnimator.addListener(new m(fzaVar, gzaVar, pVar, ref$BooleanRef, ref$BooleanRef2, ref$IntRef));
            valueAnimator.start();
        } catch (Exception unused) {
            ValueAnimatorSet$State valueAnimatorSet$State2 = pVar.c;
            ValueAnimatorSet$State valueAnimatorSet$State3 = ValueAnimatorSet$State.ERROR;
            if (valueAnimatorSet$State2 == valueAnimatorSet$State3 || valueAnimatorSet$State2 == ValueAnimatorSet$State.CANCELLED) {
                return;
            }
            ref$BooleanRef.element = true;
            pVar.q(valueAnimatorSet$State3);
        }
    }

    public static final void j(p pVar, Ref$IntRef ref$IntRef, gza gzaVar, Ref$BooleanRef ref$BooleanRef, fza fzaVar) {
        ValueAnimatorSet$State valueAnimatorSet$State;
        ArrayList arrayList = gzaVar.a;
        ValueAnimatorSet$State valueAnimatorSet$State2 = pVar.c;
        ValueAnimatorSet$State valueAnimatorSet$State3 = ValueAnimatorSet$State.CANCELLED;
        if (valueAnimatorSet$State2 == valueAnimatorSet$State3 || valueAnimatorSet$State2 == ValueAnimatorSet$State.COMPLETED || valueAnimatorSet$State2 == (valueAnimatorSet$State = ValueAnimatorSet$State.ERROR)) {
            return;
        }
        if (ref$IntRef.element >= arrayList.size()) {
            if (ref$BooleanRef.element) {
                return;
            }
            fzaVar.invoke();
            return;
        }
        ValueAnimator valueAnimator = (ValueAnimator) arrayList.get(ref$IntRef.element);
        TimeInterpolator timeInterpolator = gzaVar.c;
        if (timeInterpolator == null) {
            timeInterpolator = pVar.g;
        }
        if (timeInterpolator != null) {
            valueAnimator.setInterpolator(timeInterpolator);
        }
        ref$IntRef.element++;
        k kVar = new k(pVar, valueAnimator, new h(pVar, ref$IntRef, gzaVar, ref$BooleanRef, fzaVar, 1));
        pVar.m.put(valueAnimator, kVar);
        try {
            kVar.a();
        } catch (Exception unused) {
            ValueAnimatorSet$State valueAnimatorSet$State4 = pVar.c;
            if (valueAnimatorSet$State4 == valueAnimatorSet$State || valueAnimatorSet$State4 == valueAnimatorSet$State3) {
                return;
            }
            ref$BooleanRef.element = true;
            pVar.q(valueAnimatorSet$State);
        }
    }

    public static final void k(gza gzaVar, p pVar, Ref$BooleanRef ref$BooleanRef, Ref$BooleanRef ref$BooleanRef2, Ref$BooleanRef ref$BooleanRef3, Ref$IntRef ref$IntRef) {
        ArrayList arrayList = gzaVar.a;
        ValueAnimatorSet$State valueAnimatorSet$State = pVar.c;
        if (valueAnimatorSet$State == ValueAnimatorSet$State.CANCELLED || valueAnimatorSet$State == ValueAnimatorSet$State.COMPLETED || valueAnimatorSet$State == ValueAnimatorSet$State.ERROR) {
            return;
        }
        if (ref$IntRef.element >= arrayList.size()) {
            if (ref$BooleanRef.element || ref$BooleanRef2.element) {
                return;
            }
            Function1 function1 = pVar.k;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(pVar.e));
            }
            pVar.e++;
            pVar.m();
            return;
        }
        ValueAnimator valueAnimator = (ValueAnimator) arrayList.get(ref$IntRef.element);
        TimeInterpolator timeInterpolator = gzaVar.c;
        if (timeInterpolator == null) {
            timeInterpolator = pVar.g;
        }
        if (timeInterpolator != null) {
            valueAnimator.setInterpolator(timeInterpolator);
        }
        ref$IntRef.element++;
        try {
            valueAnimator.addListener(new m(gzaVar, pVar, ref$BooleanRef, ref$BooleanRef2, ref$BooleanRef3, ref$IntRef));
            valueAnimator.start();
        } catch (Exception unused) {
            ValueAnimatorSet$State valueAnimatorSet$State2 = pVar.c;
            ValueAnimatorSet$State valueAnimatorSet$State3 = ValueAnimatorSet$State.ERROR;
            if (valueAnimatorSet$State2 == valueAnimatorSet$State3 || valueAnimatorSet$State2 == ValueAnimatorSet$State.CANCELLED) {
                return;
            }
            ref$BooleanRef.element = true;
            ref$BooleanRef2.element = true;
            pVar.q(valueAnimatorSet$State3);
        }
    }

    public static final void l(gza gzaVar, p pVar, Ref$BooleanRef ref$BooleanRef, Ref$BooleanRef ref$BooleanRef2, Ref$IntRef ref$IntRef) {
        ValueAnimatorSet$State valueAnimatorSet$State;
        ArrayList arrayList = gzaVar.a;
        ValueAnimatorSet$State valueAnimatorSet$State2 = pVar.c;
        ValueAnimatorSet$State valueAnimatorSet$State3 = ValueAnimatorSet$State.CANCELLED;
        if (valueAnimatorSet$State2 == valueAnimatorSet$State3 || valueAnimatorSet$State2 == ValueAnimatorSet$State.COMPLETED || valueAnimatorSet$State2 == (valueAnimatorSet$State = ValueAnimatorSet$State.ERROR)) {
            return;
        }
        if (ref$IntRef.element >= arrayList.size()) {
            if (ref$BooleanRef.element || ref$BooleanRef2.element) {
                return;
            }
            Function1 function1 = pVar.k;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(pVar.e));
            }
            pVar.e++;
            pVar.m();
            return;
        }
        ValueAnimator valueAnimator = (ValueAnimator) arrayList.get(ref$IntRef.element);
        TimeInterpolator timeInterpolator = gzaVar.c;
        if (timeInterpolator == null) {
            timeInterpolator = pVar.g;
        }
        if (timeInterpolator != null) {
            valueAnimator.setInterpolator(timeInterpolator);
        }
        ref$IntRef.element++;
        k kVar = new k(pVar, valueAnimator, new h(pVar, ref$IntRef, gzaVar, ref$BooleanRef, ref$BooleanRef2, 0));
        pVar.m.put(valueAnimator, kVar);
        try {
            kVar.a();
        } catch (Exception unused) {
            ValueAnimatorSet$State valueAnimatorSet$State4 = pVar.c;
            if (valueAnimatorSet$State4 == valueAnimatorSet$State || valueAnimatorSet$State4 == valueAnimatorSet$State3) {
                return;
            }
            ref$BooleanRef.element = true;
            ref$BooleanRef2.element = true;
            pVar.q(valueAnimatorSet$State);
        }
    }

    public static final void n(p pVar, Ref$IntRef ref$IntRef, Ref$BooleanRef ref$BooleanRef) {
        ValueAnimatorSet$State valueAnimatorSet$State = pVar.c;
        ArrayList arrayList = pVar.a;
        if (valueAnimatorSet$State == ValueAnimatorSet$State.CANCELLED || valueAnimatorSet$State == ValueAnimatorSet$State.COMPLETED || valueAnimatorSet$State == ValueAnimatorSet$State.ERROR) {
            return;
        }
        if (ref$IntRef.element >= arrayList.size()) {
            if (ref$BooleanRef.element) {
                return;
            }
            pVar.c();
            return;
        }
        ValueAnimator valueAnimator = (ValueAnimator) arrayList.get(ref$IntRef.element);
        DecelerateInterpolator decelerateInterpolator = pVar.g;
        if (decelerateInterpolator != null) {
            valueAnimator.setInterpolator(decelerateInterpolator);
        }
        ref$IntRef.element++;
        try {
            valueAnimator.addListener(new o(pVar, ref$IntRef, ref$BooleanRef, 0));
            valueAnimator.start();
        } catch (Exception unused) {
            ValueAnimatorSet$State valueAnimatorSet$State2 = pVar.c;
            ValueAnimatorSet$State valueAnimatorSet$State3 = ValueAnimatorSet$State.ERROR;
            if (valueAnimatorSet$State2 == valueAnimatorSet$State3 || valueAnimatorSet$State2 == ValueAnimatorSet$State.CANCELLED) {
                return;
            }
            ref$BooleanRef.element = true;
            pVar.q(valueAnimatorSet$State3);
        }
    }

    public static final void o(p pVar, Ref$IntRef ref$IntRef, Ref$BooleanRef ref$BooleanRef) {
        ValueAnimatorSet$State valueAnimatorSet$State;
        ValueAnimatorSet$State valueAnimatorSet$State2 = pVar.c;
        ArrayList arrayList = pVar.a;
        ValueAnimatorSet$State valueAnimatorSet$State3 = ValueAnimatorSet$State.CANCELLED;
        if (valueAnimatorSet$State2 == valueAnimatorSet$State3 || valueAnimatorSet$State2 == ValueAnimatorSet$State.COMPLETED || valueAnimatorSet$State2 == (valueAnimatorSet$State = ValueAnimatorSet$State.ERROR)) {
            return;
        }
        if (ref$IntRef.element >= arrayList.size()) {
            if (ref$BooleanRef.element) {
                return;
            }
            pVar.c();
            return;
        }
        ValueAnimator valueAnimator = (ValueAnimator) arrayList.get(ref$IntRef.element);
        DecelerateInterpolator decelerateInterpolator = pVar.g;
        if (decelerateInterpolator != null) {
            valueAnimator.setInterpolator(decelerateInterpolator);
        }
        ref$IntRef.element++;
        k kVar = new k(pVar, valueAnimator, new j(pVar, ref$IntRef, ref$BooleanRef, 1));
        pVar.m.put(valueAnimator, kVar);
        try {
            kVar.a();
        } catch (Exception unused) {
            ValueAnimatorSet$State valueAnimatorSet$State4 = pVar.c;
            if (valueAnimatorSet$State4 == valueAnimatorSet$State || valueAnimatorSet$State4 == valueAnimatorSet$State3) {
                return;
            }
            ref$BooleanRef.element = true;
            pVar.q(valueAnimatorSet$State);
        }
    }

    public final void a(ValueAnimator valueAnimator) {
        if (valueAnimator != null) {
            this.a.add(valueAnimator);
        }
    }

    public final void b(Function1 function1) {
        gza gzaVar = new gza();
        function1.invoke(gzaVar);
        this.b.add(gzaVar);
    }

    public final void c() {
        int i2 = this.d;
        if (i2 >= 0 || this.c != ValueAnimatorSet$State.RUNNING) {
            q(ValueAnimatorSet$State.COMPLETED);
            return;
        }
        this.d = i2 + 1;
        ValueAnimatorSet$PlayMode valueAnimatorSet$PlayMode = this.f;
        if (valueAnimatorSet$PlayMode == ValueAnimatorSet$PlayMode.BATCH_SEQUENTIALLY || valueAnimatorSet$PlayMode == ValueAnimatorSet$PlayMode.BATCH_TOGETHER) {
            this.e = 0;
        }
        this.c = ValueAnimatorSet$State.IDLE;
        g();
    }

    public final void d(long j) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((ValueAnimator) obj).setDuration(j);
        }
        ArrayList arrayList2 = this.b;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            gza gzaVar = (gza) obj2;
            if (gzaVar.b == null) {
                ArrayList arrayList3 = gzaVar.a;
                int size3 = arrayList3.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj3 = arrayList3.get(i4);
                    i4++;
                    ((ValueAnimator) obj3).setDuration(j);
                }
            }
        }
    }

    public final void e(DecelerateInterpolator decelerateInterpolator) {
        this.g = decelerateInterpolator;
    }

    public final void f(ValueAnimatorSet$PlayMode valueAnimatorSet$PlayMode) {
        valueAnimatorSet$PlayMode.getClass();
        this.f = valueAnimatorSet$PlayMode;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x007c, code lost:
    
        if (r3.isEmpty() == false) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g() {
        /*
            Method dump skipped, instruction units count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.util.p.g():void");
    }

    public final void h() {
        Ref$IntRef ref$IntRef;
        Ref$IntRef ref$IntRef2;
        Ref$BooleanRef ref$BooleanRef;
        fza fzaVar;
        p pVar = this;
        ValueAnimatorSet$State valueAnimatorSet$State = pVar.c;
        if (valueAnimatorSet$State == ValueAnimatorSet$State.CANCELLED || valueAnimatorSet$State == ValueAnimatorSet$State.COMPLETED || valueAnimatorSet$State == ValueAnimatorSet$State.ERROR) {
            return;
        }
        Ref$IntRef ref$IntRef3 = new Ref$IntRef();
        Ref$IntRef ref$IntRef4 = new Ref$IntRef();
        Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
        ArrayList arrayList = pVar.b;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            int i4 = i2 + 1;
            int i5 = i3 + 1;
            if (i3 < 0) {
                cd1.n();
                throw null;
            }
            gza gzaVar = (gza) obj;
            ArrayList arrayList2 = gzaVar.a;
            boolean zIsEmpty = arrayList2.isEmpty();
            int i6 = ref$IntRef3.element;
            if (zIsEmpty) {
                ref$IntRef3.element = i6 + 1;
                ref$IntRef4.element++;
                Function1 function1 = pVar.k;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(i3));
                }
                ref$IntRef = ref$IntRef4;
                ref$IntRef2 = ref$IntRef3;
                ref$BooleanRef = ref$BooleanRef2;
            } else {
                ref$IntRef3.element = i6 + 1;
                int i7 = l.$EnumSwitchMapping$1[gzaVar.d.ordinal()];
                boolean z = n;
                if (i7 == 1) {
                    Ref$BooleanRef ref$BooleanRef3 = ref$BooleanRef2;
                    pVar = this;
                    fza fzaVar2 = new fza(ref$IntRef4, pVar, i3, gzaVar, ref$IntRef3, ref$BooleanRef3, 0);
                    ref$IntRef = ref$IntRef4;
                    ref$IntRef2 = ref$IntRef3;
                    ref$BooleanRef = ref$BooleanRef3;
                    if (z) {
                        Ref$IntRef ref$IntRef5 = new Ref$IntRef();
                        ref$IntRef5.element = arrayList2.size();
                        Ref$BooleanRef ref$BooleanRef4 = new Ref$BooleanRef();
                        int size2 = arrayList2.size();
                        int i8 = 0;
                        while (i8 < size2) {
                            Object obj2 = arrayList2.get(i8);
                            i8++;
                            ValueAnimator valueAnimator = (ValueAnimator) obj2;
                            if (!ref$BooleanRef4.element && pVar.c != ValueAnimatorSet$State.CANCELLED) {
                                TimeInterpolator timeInterpolator = gzaVar.c;
                                if (timeInterpolator == null) {
                                    timeInterpolator = pVar.g;
                                }
                                if (timeInterpolator != null) {
                                    valueAnimator.setInterpolator(timeInterpolator);
                                }
                                k kVar = new k(pVar, valueAnimator, new i(pVar, ref$IntRef5, ref$BooleanRef4, fzaVar2));
                                pVar.m.put(valueAnimator, kVar);
                                try {
                                    kVar.a();
                                } catch (Exception unused) {
                                    if (pVar.c != ValueAnimatorSet$State.ERROR && pVar.c != ValueAnimatorSet$State.CANCELLED) {
                                        ref$BooleanRef4.element = true;
                                        pVar.q(ValueAnimatorSet$State.ERROR);
                                    }
                                }
                            }
                        }
                    } else {
                        Ref$IntRef ref$IntRef6 = new Ref$IntRef();
                        ref$IntRef6.element = arrayList2.size();
                        Ref$BooleanRef ref$BooleanRef5 = new Ref$BooleanRef();
                        Ref$BooleanRef ref$BooleanRef6 = new Ref$BooleanRef();
                        int size3 = arrayList2.size();
                        int i9 = 0;
                        while (i9 < size3) {
                            int i10 = i9 + 1;
                            ValueAnimator valueAnimator2 = (ValueAnimator) arrayList2.get(i9);
                            if (ref$BooleanRef5.element) {
                                fzaVar = fzaVar2;
                            } else {
                                fzaVar = fzaVar2;
                                if (pVar.c != ValueAnimatorSet$State.CANCELLED) {
                                    TimeInterpolator timeInterpolator2 = gzaVar.c;
                                    if (timeInterpolator2 == null) {
                                        timeInterpolator2 = pVar.g;
                                    }
                                    if (timeInterpolator2 != null) {
                                        valueAnimator2.setInterpolator(timeInterpolator2);
                                    }
                                    p pVar2 = pVar;
                                    gza gzaVar2 = gzaVar;
                                    Ref$BooleanRef ref$BooleanRef7 = ref$BooleanRef5;
                                    n nVar = new n(fzaVar, gzaVar2, pVar2, ref$BooleanRef7, ref$BooleanRef6, ref$IntRef6);
                                    fzaVar2 = fzaVar;
                                    ref$BooleanRef5 = ref$BooleanRef7;
                                    gzaVar = gzaVar2;
                                    pVar = pVar2;
                                    try {
                                        valueAnimator2.addListener(nVar);
                                        valueAnimator2.start();
                                    } catch (Exception unused2) {
                                        ValueAnimatorSet$State valueAnimatorSet$State2 = pVar.c;
                                        ValueAnimatorSet$State valueAnimatorSet$State3 = ValueAnimatorSet$State.ERROR;
                                        if (valueAnimatorSet$State2 != valueAnimatorSet$State3) {
                                            fzaVar = fzaVar2;
                                            if (valueAnimatorSet$State2 != ValueAnimatorSet$State.CANCELLED) {
                                                ref$BooleanRef5.element = true;
                                                pVar.q(valueAnimatorSet$State3);
                                            }
                                            i9 = i10;
                                            fzaVar2 = fzaVar;
                                        }
                                        i9 = i10;
                                        fzaVar2 = fzaVar;
                                    }
                                    fzaVar = fzaVar2;
                                }
                            }
                            i9 = i10;
                            fzaVar2 = fzaVar;
                        }
                    }
                } else {
                    if (i7 != 2) {
                        l2c.g();
                        return;
                    }
                    fza fzaVar3 = new fza(ref$IntRef4, pVar, i3, gzaVar, ref$IntRef3, ref$BooleanRef2, 1);
                    Ref$IntRef ref$IntRef7 = ref$IntRef4;
                    Ref$BooleanRef ref$BooleanRef8 = ref$BooleanRef2;
                    Ref$IntRef ref$IntRef8 = ref$IntRef3;
                    if (z) {
                        j(pVar, new Ref$IntRef(), gzaVar, new Ref$BooleanRef(), fzaVar3);
                    } else {
                        i(fzaVar3, gzaVar, pVar, new Ref$BooleanRef(), new Ref$BooleanRef(), new Ref$IntRef());
                    }
                    pVar = this;
                    ref$BooleanRef = ref$BooleanRef8;
                    ref$IntRef = ref$IntRef7;
                    ref$IntRef2 = ref$IntRef8;
                }
            }
            ref$IntRef3 = ref$IntRef2;
            i2 = i4;
            i3 = i5;
            ref$IntRef4 = ref$IntRef;
            ref$BooleanRef2 = ref$BooleanRef;
        }
    }

    public final void m() {
        p pVar;
        gza gzaVar;
        ValueAnimatorSet$State valueAnimatorSet$State = this.c;
        if (valueAnimatorSet$State == ValueAnimatorSet$State.CANCELLED || valueAnimatorSet$State == ValueAnimatorSet$State.COMPLETED || valueAnimatorSet$State == ValueAnimatorSet$State.ERROR) {
            return;
        }
        int i2 = this.e;
        ArrayList arrayList = this.b;
        if (i2 >= arrayList.size()) {
            c();
            return;
        }
        gza gzaVar2 = (gza) arrayList.get(this.e);
        ArrayList arrayList2 = gzaVar2.a;
        if (arrayList2.isEmpty()) {
            Function1 function1 = this.k;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(this.e));
            }
            this.e++;
            m();
            return;
        }
        int i3 = l.$EnumSwitchMapping$1[gzaVar2.d.ordinal()];
        boolean z = n;
        if (i3 != 1) {
            if (i3 != 2) {
                l2c.g();
                return;
            } else if (z) {
                l(gzaVar2, this, new Ref$BooleanRef(), new Ref$BooleanRef(), new Ref$IntRef());
                return;
            } else {
                k(gzaVar2, this, new Ref$BooleanRef(), new Ref$BooleanRef(), new Ref$BooleanRef(), new Ref$IntRef());
                return;
            }
        }
        gza gzaVar3 = gzaVar2;
        p pVar2 = this;
        int i4 = 0;
        if (!z) {
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            ref$IntRef.element = arrayList2.size();
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
            Ref$BooleanRef ref$BooleanRef3 = new Ref$BooleanRef();
            int size = arrayList2.size();
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                ValueAnimator valueAnimator = (ValueAnimator) obj;
                if (!ref$BooleanRef.element && pVar2.c != ValueAnimatorSet$State.CANCELLED) {
                    TimeInterpolator timeInterpolator = gzaVar3.c;
                    if (timeInterpolator == null) {
                        timeInterpolator = pVar2.g;
                    }
                    if (timeInterpolator != null) {
                        valueAnimator.setInterpolator(timeInterpolator);
                    }
                    try {
                        valueAnimator.addListener(new n(gzaVar3, pVar2, ref$BooleanRef, ref$BooleanRef2, ref$BooleanRef3, ref$IntRef));
                        valueAnimator.start();
                    } catch (Exception unused) {
                        ValueAnimatorSet$State valueAnimatorSet$State2 = pVar2.c;
                        ValueAnimatorSet$State valueAnimatorSet$State3 = ValueAnimatorSet$State.ERROR;
                        if (valueAnimatorSet$State2 != valueAnimatorSet$State3 && valueAnimatorSet$State2 != ValueAnimatorSet$State.CANCELLED) {
                            ref$BooleanRef.element = true;
                            ref$BooleanRef2.element = true;
                            pVar2.q(valueAnimatorSet$State3);
                        }
                    }
                }
            }
            return;
        }
        Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        ref$IntRef2.element = arrayList2.size();
        Ref$BooleanRef ref$BooleanRef4 = new Ref$BooleanRef();
        Ref$BooleanRef ref$BooleanRef5 = new Ref$BooleanRef();
        int size2 = arrayList2.size();
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            ValueAnimator valueAnimator2 = (ValueAnimator) obj2;
            if (ref$BooleanRef4.element || pVar2.c == ValueAnimatorSet$State.CANCELLED) {
                pVar = pVar2;
                gzaVar = gzaVar3;
            } else {
                TimeInterpolator timeInterpolator2 = gzaVar3.c;
                if (timeInterpolator2 == null) {
                    timeInterpolator2 = pVar2.g;
                }
                if (timeInterpolator2 != null) {
                    valueAnimator2.setInterpolator(timeInterpolator2);
                }
                pVar = pVar2;
                gzaVar = gzaVar3;
                k kVar = new k(pVar, valueAnimator2, new i(gzaVar, pVar, ref$BooleanRef4, ref$BooleanRef5, ref$IntRef2));
                pVar.m.put(valueAnimator2, kVar);
                try {
                    kVar.a();
                } catch (Exception unused2) {
                    if (pVar.c != ValueAnimatorSet$State.ERROR && pVar.c != ValueAnimatorSet$State.CANCELLED) {
                        ref$BooleanRef4.element = true;
                        ref$BooleanRef5.element = true;
                        pVar.q(ValueAnimatorSet$State.ERROR);
                    }
                }
            }
            gzaVar3 = gzaVar;
            pVar2 = pVar;
        }
    }

    public final void p() {
        boolean z = n;
        int i2 = 0;
        ArrayList arrayList = this.a;
        if (z) {
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            ref$IntRef.element = arrayList.size();
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ValueAnimator valueAnimator = (ValueAnimator) obj;
                if (!ref$BooleanRef.element && this.c != ValueAnimatorSet$State.CANCELLED) {
                    DecelerateInterpolator decelerateInterpolator = this.g;
                    if (decelerateInterpolator != null) {
                        valueAnimator.setInterpolator(decelerateInterpolator);
                    }
                    k kVar = new k(this, valueAnimator, new j(this, ref$IntRef, ref$BooleanRef, 0));
                    this.m.put(valueAnimator, kVar);
                    try {
                        kVar.a();
                    } catch (Exception unused) {
                        if (this.c != ValueAnimatorSet$State.ERROR && this.c != ValueAnimatorSet$State.CANCELLED) {
                            ref$BooleanRef.element = true;
                            q(ValueAnimatorSet$State.ERROR);
                        }
                    }
                }
            }
            return;
        }
        Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        ref$IntRef2.element = arrayList.size();
        Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
        int size2 = arrayList.size();
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            ValueAnimator valueAnimator2 = (ValueAnimator) obj2;
            if (!ref$BooleanRef2.element && this.c != ValueAnimatorSet$State.CANCELLED) {
                DecelerateInterpolator decelerateInterpolator2 = this.g;
                if (decelerateInterpolator2 != null) {
                    valueAnimator2.setInterpolator(decelerateInterpolator2);
                }
                try {
                    valueAnimator2.addListener(new o(this, ref$IntRef2, ref$BooleanRef2, 1));
                    valueAnimator2.start();
                } catch (Exception unused2) {
                    ValueAnimatorSet$State valueAnimatorSet$State = this.c;
                    ValueAnimatorSet$State valueAnimatorSet$State2 = ValueAnimatorSet$State.ERROR;
                    if (valueAnimatorSet$State != valueAnimatorSet$State2 && valueAnimatorSet$State != ValueAnimatorSet$State.CANCELLED) {
                        ref$BooleanRef2.element = true;
                        q(valueAnimatorSet$State2);
                    }
                }
            }
        }
    }

    public final void q(ValueAnimatorSet$State valueAnimatorSet$State) {
        Function0 function0;
        if (this.c == valueAnimatorSet$State) {
            return;
        }
        this.c = valueAnimatorSet$State;
        int i2 = l.$EnumSwitchMapping$2[valueAnimatorSet$State.ordinal()];
        if (i2 != 1) {
            if (i2 == 3 && (function0 = this.j) != null) {
                function0.invoke();
                return;
            }
            return;
        }
        Function0 function1 = this.f2330i;
        if (function1 != null) {
            function1.invoke();
        }
    }
}
