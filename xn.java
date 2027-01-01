package defpackage;

import android.os.SystemClock;
import android.view.Choreographer;
import androidx.transition.Transition;
import com.facebook.react.modules.core.JavaTimerManager;
import com.facebook.react.modules.core.ReactChoreographer$CallbackType;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class xn implements Choreographer.FrameCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xn(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x022a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0079  */
    /* JADX WARN: Code duplicated, block: B:31:0x009d  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x010e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0168  */
    /* JADX WARN: Code duplicated, block: B:50:0x0180  */
    /* JADX WARN: Code duplicated, block: B:52:0x018c  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:59:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:61:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:63:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:68:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:69:0x0204  */
    /* JADX WARN: Code duplicated, block: B:70:0x020d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0221  */
    /* JADX WARN: Code duplicated, block: B:77:0x0227  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [androidx.transition.Transition, androidx.transition.TransitionSet] */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v2, types: [int] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        long j2;
        long j3;
        boolean z;
        float f;
        xs9 xs9Var;
        float f2;
        xs9 xs9Var2;
        boolean z2;
        ArrayList arrayList;
        ThreadLocal threadLocal;
        yn ynVar;
        ArrayList arrayList2;
        int iIndexOf;
        Transition transition;
        int i2;
        ?? r7;
        long j4;
        int size;
        long j5;
        float f3;
        ija ijaVar;
        gha ghaVar;
        ?? r13;
        Transition transition2;
        im0 im0Var;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                yn ynVar2 = (yn) ((wt9) ((mna) this.b).c).b;
                long jUptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList3 = ynVar2.b;
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                boolean z4 = false;
                int i3 = 0;
                while (i3 < arrayList3.size()) {
                    ws9 ws9Var = (ws9) arrayList3.get(i3);
                    if (ws9Var == null) {
                        jUptimeMillis = jUptimeMillis;
                        j4 = jUptimeMillis2;
                    } else {
                        hl9 hl9Var = ynVar2.a;
                        Long l = (Long) hl9Var.get(ws9Var);
                        if (l != null) {
                            if (l.longValue() < jUptimeMillis2) {
                                hl9Var.remove(ws9Var);
                                j2 = ws9Var.f4519i;
                                if (j2 == 0) {
                                    ws9Var.f4519i = jUptimeMillis;
                                    ws9Var.b(ws9Var.b);
                                    jUptimeMillis = jUptimeMillis;
                                } else {
                                    j3 = jUptimeMillis - j2;
                                    ws9Var.f4519i = jUptimeMillis;
                                    z = ws9Var.o;
                                    f = ws9Var.n;
                                    if (z) {
                                        if (f != Float.MAX_VALUE) {
                                            ws9Var.m.f4584i = f;
                                            ws9Var.n = Float.MAX_VALUE;
                                        }
                                        ws9Var.b = (float) ws9Var.m.f4584i;
                                        ws9Var.a = 0.0f;
                                        ws9Var.o = z4;
                                        jUptimeMillis = jUptimeMillis;
                                        z2 = z3;
                                    } else {
                                        xs9Var = ws9Var.m;
                                        if (f != Float.MAX_VALUE) {
                                            double d = xs9Var.f4584i;
                                            long j6 = j3 / 2;
                                            d43 d43VarB = xs9Var.b(ws9Var.b, ws9Var.a, j6);
                                            xs9 xs9Var3 = ws9Var.m;
                                            xs9Var3.f4584i = ws9Var.n;
                                            ws9Var.n = Float.MAX_VALUE;
                                            d43 d43VarB2 = xs9Var3.b(d43VarB.a, d43VarB.b, j6);
                                            ws9Var.b = d43VarB2.a;
                                            ws9Var.a = d43VarB2.b;
                                        } else {
                                            d43 d43VarB3 = xs9Var.b(ws9Var.b, ws9Var.a, j3);
                                            ws9Var.b = d43VarB3.a;
                                            ws9Var.a = d43VarB3.b;
                                        }
                                        float fMax = Math.max(ws9Var.b, ws9Var.f4518h);
                                        ws9Var.b = fMax;
                                        float fMin = Math.min(fMax, ws9Var.g);
                                        ws9Var.b = fMin;
                                        f2 = ws9Var.a;
                                        xs9Var2 = ws9Var.m;
                                        xs9Var2.getClass();
                                        if (Math.abs(f2) < xs9Var2.e || Math.abs(fMin - ((float) xs9Var2.f4584i)) >= xs9Var2.d) {
                                            z2 = z4 ? 1 : 0;
                                        } else {
                                            ws9Var.b = (float) ws9Var.m.f4584i;
                                            ws9Var.a = 0;
                                            z2 = true;
                                        }
                                    }
                                    float fMin2 = Math.min(ws9Var.b, ws9Var.g);
                                    ws9Var.b = fMin2;
                                    float fMax2 = Math.max(fMin2, ws9Var.f4518h);
                                    ws9Var.b = fMax2;
                                    ws9Var.b(fMax2);
                                    if (z2) {
                                        arrayList = ws9Var.k;
                                        ws9Var.f = z4;
                                        threadLocal = yn.f;
                                        if (threadLocal.get() == null) {
                                            threadLocal.set(new yn());
                                        }
                                        ynVar = (yn) threadLocal.get();
                                        ynVar.a.remove(ws9Var);
                                        arrayList2 = ynVar.b;
                                        iIndexOf = arrayList2.indexOf(ws9Var);
                                        transition = null;
                                        if (iIndexOf >= 0) {
                                            arrayList2.set(iIndexOf, null);
                                            ynVar.e = true;
                                        }
                                        ws9Var.f4519i = 0L;
                                        ws9Var.c = z4;
                                        i2 = z4 ? 1 : 0;
                                        r7 = z4;
                                        while (i2 < arrayList.size()) {
                                            if (arrayList.get(i2) != null) {
                                                hja hjaVar = (hja) arrayList.get(i2);
                                                f3 = ws9Var.b;
                                                ijaVar = hjaVar.a;
                                                ghaVar = gha.c;
                                                r13 = ijaVar.g;
                                                if (f3 < 1.0f) {
                                                    long j7 = r13.y;
                                                    Transition transitionO = r13.O(r7);
                                                    transition2 = transitionO.s;
                                                    transitionO.s = transition;
                                                    j5 = jUptimeMillis2;
                                                    r13.E(-1L, ijaVar.a);
                                                    r13.E(j7, -1L);
                                                    ijaVar.a = j7;
                                                    im0Var = ijaVar.f;
                                                    if (im0Var != null) {
                                                        im0Var.run();
                                                    }
                                                    r13.u.clear();
                                                    if (transition2 != null) {
                                                        transition2.x(transition2, ghaVar, true);
                                                    }
                                                } else {
                                                    j5 = jUptimeMillis2;
                                                    r13.x(r13, ghaVar, r7);
                                                }
                                                i2++;
                                                jUptimeMillis2 = j5;
                                                r7 = 0;
                                                transition = null;
                                            } else {
                                                j5 = jUptimeMillis2;
                                            }
                                            i2++;
                                            jUptimeMillis2 = j5;
                                            r7 = 0;
                                            transition = null;
                                        }
                                        j4 = jUptimeMillis2;
                                        for (size = arrayList.size() - 1; size >= 0; size--) {
                                            if (arrayList.get(size) == null) {
                                                arrayList.remove(size);
                                            }
                                        }
                                    }
                                }
                            } else {
                                jUptimeMillis = jUptimeMillis;
                            }
                            j4 = jUptimeMillis2;
                        } else {
                            j2 = ws9Var.f4519i;
                            if (j2 == 0) {
                                ws9Var.f4519i = jUptimeMillis;
                                ws9Var.b(ws9Var.b);
                                jUptimeMillis = jUptimeMillis;
                                j4 = jUptimeMillis2;
                            } else {
                                j3 = jUptimeMillis - j2;
                                ws9Var.f4519i = jUptimeMillis;
                                z = ws9Var.o;
                                f = ws9Var.n;
                                if (z) {
                                    if (f != Float.MAX_VALUE) {
                                        ws9Var.m.f4584i = f;
                                        ws9Var.n = Float.MAX_VALUE;
                                    }
                                    ws9Var.b = (float) ws9Var.m.f4584i;
                                    ws9Var.a = 0.0f;
                                    ws9Var.o = z4;
                                    jUptimeMillis = jUptimeMillis;
                                    z2 = z3;
                                } else {
                                    xs9Var = ws9Var.m;
                                    if (f != Float.MAX_VALUE) {
                                        double d2 = xs9Var.f4584i;
                                        long j8 = j3 / 2;
                                        d43 d43VarB4 = xs9Var.b(ws9Var.b, ws9Var.a, j8);
                                        xs9 xs9Var4 = ws9Var.m;
                                        xs9Var4.f4584i = ws9Var.n;
                                        ws9Var.n = Float.MAX_VALUE;
                                        d43 d43VarB5 = xs9Var4.b(d43VarB4.a, d43VarB4.b, j8);
                                        ws9Var.b = d43VarB5.a;
                                        ws9Var.a = d43VarB5.b;
                                    } else {
                                        d43 d43VarB6 = xs9Var.b(ws9Var.b, ws9Var.a, j3);
                                        ws9Var.b = d43VarB6.a;
                                        ws9Var.a = d43VarB6.b;
                                    }
                                    float fMax3 = Math.max(ws9Var.b, ws9Var.f4518h);
                                    ws9Var.b = fMax3;
                                    float fMin3 = Math.min(fMax3, ws9Var.g);
                                    ws9Var.b = fMin3;
                                    f2 = ws9Var.a;
                                    xs9Var2 = ws9Var.m;
                                    xs9Var2.getClass();
                                    if (Math.abs(f2) < xs9Var2.e) {
                                        z2 = z4 ? 1 : 0;
                                    } else {
                                        z2 = z4 ? 1 : 0;
                                    }
                                }
                                float fMin4 = Math.min(ws9Var.b, ws9Var.g);
                                ws9Var.b = fMin4;
                                float fMax4 = Math.max(fMin4, ws9Var.f4518h);
                                ws9Var.b = fMax4;
                                ws9Var.b(fMax4);
                                if (z2) {
                                    arrayList = ws9Var.k;
                                    ws9Var.f = z4;
                                    threadLocal = yn.f;
                                    if (threadLocal.get() == null) {
                                        threadLocal.set(new yn());
                                    }
                                    ynVar = (yn) threadLocal.get();
                                    ynVar.a.remove(ws9Var);
                                    arrayList2 = ynVar.b;
                                    iIndexOf = arrayList2.indexOf(ws9Var);
                                    transition = null;
                                    if (iIndexOf >= 0) {
                                        arrayList2.set(iIndexOf, null);
                                        ynVar.e = true;
                                    }
                                    ws9Var.f4519i = 0L;
                                    ws9Var.c = z4;
                                    i2 = z4 ? 1 : 0;
                                    r7 = z4;
                                    while (i2 < arrayList.size()) {
                                        if (arrayList.get(i2) != null) {
                                            hja hjaVar2 = (hja) arrayList.get(i2);
                                            f3 = ws9Var.b;
                                            ijaVar = hjaVar2.a;
                                            ghaVar = gha.c;
                                            r13 = ijaVar.g;
                                            if (f3 < 1.0f) {
                                                long j9 = r13.y;
                                                Transition transitionO2 = r13.O(r7);
                                                transition2 = transitionO2.s;
                                                transitionO2.s = transition;
                                                j5 = jUptimeMillis2;
                                                r13.E(-1L, ijaVar.a);
                                                r13.E(j9, -1L);
                                                ijaVar.a = j9;
                                                im0Var = ijaVar.f;
                                                if (im0Var != null) {
                                                    im0Var.run();
                                                }
                                                r13.u.clear();
                                                if (transition2 != null) {
                                                    transition2.x(transition2, ghaVar, true);
                                                }
                                            } else {
                                                j5 = jUptimeMillis2;
                                                r13.x(r13, ghaVar, r7);
                                            }
                                            i2++;
                                            jUptimeMillis2 = j5;
                                            r7 = 0;
                                            transition = null;
                                        } else {
                                            j5 = jUptimeMillis2;
                                        }
                                        i2++;
                                        jUptimeMillis2 = j5;
                                        r7 = 0;
                                        transition = null;
                                    }
                                    j4 = jUptimeMillis2;
                                    while (size >= 0) {
                                        if (arrayList.get(size) == null) {
                                            arrayList.remove(size);
                                        }
                                    }
                                } else {
                                    j4 = jUptimeMillis2;
                                }
                            }
                        }
                    }
                    i3++;
                    jUptimeMillis2 = j4;
                    jUptimeMillis = jUptimeMillis;
                    z3 = true;
                    z4 = false;
                }
                if (ynVar2.e) {
                    for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                        if (arrayList3.get(size2) == null) {
                            arrayList3.remove(size2);
                        }
                    }
                    ynVar2.e = false;
                }
                if (arrayList3.size() > 0) {
                    if (ynVar2.d == null) {
                        ynVar2.d = new mna(ynVar2.c);
                    }
                    mna mnaVar = ynVar2.d;
                    ((Choreographer) mnaVar.b).postFrameCallback((xn) mnaVar.d);
                }
                break;
            case 1:
                if (!((JavaTimerManager) this.b).f934h.get() || ((JavaTimerManager) this.b).f935i.get()) {
                    uh5 uh5Var = ((JavaTimerManager) this.b).l;
                    if (uh5Var != null) {
                        uh5Var.b = true;
                    }
                    JavaTimerManager javaTimerManager = (JavaTimerManager) this.b;
                    uh5 uh5Var2 = new uh5(javaTimerManager, j);
                    javaTimerManager.l = uh5Var2;
                    javaTimerManager.a.runOnJSQueueThread(uh5Var2);
                    ((JavaTimerManager) this.b).c.b(ReactChoreographer$CallbackType.IDLE_EVENT, this);
                }
                break;
            default:
                ((w7b) this.b).a.run();
                break;
        }
    }
}
