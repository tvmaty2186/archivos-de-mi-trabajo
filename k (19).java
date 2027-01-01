package androidx.room;

import defpackage.d38;
import defpackage.gc7;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.r32;
import defpackage.s8a;
import defpackage.ss1;
import defpackage.tka;
import defpackage.wa1;
import defpackage.zg0;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.SetBuilder;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static final String[] l = {"INSERT", "UPDATE", "DELETE"};
    public final RoomDatabase a;
    public final HashMap b;
    public final HashMap c;
    public final boolean d;
    public final Function1 e;
    public final String[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final gc7 f266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f f267i;
    public final AtomicBoolean j = new AtomicBoolean(false);
    public Function0 k = new tka(0);
    public final LinkedHashMap f = new LinkedHashMap();

    public k(RoomDatabase roomDatabase, HashMap map, HashMap map2, String[] strArr, boolean z, Function1 function1) {
        String lowerCase;
        this.a = roomDatabase;
        this.b = map;
        this.c = map2;
        this.d = z;
        this.e = function1;
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            String str = strArr[i2];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
            this.f.put(lowerCase2, Integer.valueOf(i2));
            String str2 = (String) this.b.get(strArr[i2]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i2] = lowerCase2;
        }
        this.g = strArr2;
        for (Map.Entry entry : this.b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = str3.toLowerCase(locale2);
            lowerCase3.getClass();
            if (this.f.containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                lowerCase4.getClass();
                LinkedHashMap linkedHashMap = this.f;
                linkedHashMap.put(lowerCase4, kotlin.collections.b.e(lowerCase3, linkedHashMap));
            }
        }
        this.f266h = new gc7(this.g.length);
        this.f267i = new f(this.g.length);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(k kVar, d38 d38Var, ContinuationImpl continuationImpl) {
        TriggerBasedInvalidationTracker$checkInvalidatedTables$1 triggerBasedInvalidationTracker$checkInvalidatedTables$1;
        kVar.getClass();
        if (continuationImpl instanceof TriggerBasedInvalidationTracker$checkInvalidatedTables$1) {
            triggerBasedInvalidationTracker$checkInvalidatedTables$1 = (TriggerBasedInvalidationTracker$checkInvalidatedTables$1) continuationImpl;
            int i2 = triggerBasedInvalidationTracker$checkInvalidatedTables$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                triggerBasedInvalidationTracker$checkInvalidatedTables$1.label = i2 - Integer.MIN_VALUE;
            } else {
                triggerBasedInvalidationTracker$checkInvalidatedTables$1 = new TriggerBasedInvalidationTracker$checkInvalidatedTables$1(kVar, continuationImpl);
            }
        } else {
            triggerBasedInvalidationTracker$checkInvalidatedTables$1 = new TriggerBasedInvalidationTracker$checkInvalidatedTables$1(kVar, continuationImpl);
        }
        Object objC = triggerBasedInvalidationTracker$checkInvalidatedTables$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = triggerBasedInvalidationTracker$checkInvalidatedTables$1.label;
        if (i3 == 0) {
            kotlin.b.b(objC);
            s8a s8aVar = new s8a(19);
            triggerBasedInvalidationTracker$checkInvalidatedTables$1.L$0 = d38Var;
            triggerBasedInvalidationTracker$checkInvalidatedTables$1.label = 1;
            objC = d38Var.c("SELECT * FROM room_table_modification_log WHERE invalidated = 1", s8aVar, triggerBasedInvalidationTracker$checkInvalidatedTables$1);
            if (objC != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Set set = (Set) triggerBasedInvalidationTracker$checkInvalidatedTables$1.L$0;
            kotlin.b.b(objC);
            return set;
        }
        d38Var = (d38) triggerBasedInvalidationTracker$checkInvalidatedTables$1.L$0;
        kotlin.b.b(objC);
        Set set2 = (Set) objC;
        if (!set2.isEmpty()) {
            triggerBasedInvalidationTracker$checkInvalidatedTables$1.L$0 = set2;
            triggerBasedInvalidationTracker$checkInvalidatedTables$1.label = 2;
            if (r32.j(d38Var, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", triggerBasedInvalidationTracker$checkInvalidatedTables$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return set2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Object b(k kVar, ContinuationImpl continuationImpl) throws Throwable {
        TriggerBasedInvalidationTracker$notifyInvalidation$1 triggerBasedInvalidationTracker$notifyInvalidation$1;
        wa1 wa1Var;
        Object value;
        int[] iArr;
        RoomDatabase roomDatabase = kVar.a;
        if (continuationImpl instanceof TriggerBasedInvalidationTracker$notifyInvalidation$1) {
            triggerBasedInvalidationTracker$notifyInvalidation$1 = (TriggerBasedInvalidationTracker$notifyInvalidation$1) continuationImpl;
            int i2 = triggerBasedInvalidationTracker$notifyInvalidation$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                triggerBasedInvalidationTracker$notifyInvalidation$1.label = i2 - Integer.MIN_VALUE;
            } else {
                triggerBasedInvalidationTracker$notifyInvalidation$1 = new TriggerBasedInvalidationTracker$notifyInvalidation$1(kVar, continuationImpl);
            }
        } else {
            triggerBasedInvalidationTracker$notifyInvalidation$1 = new TriggerBasedInvalidationTracker$notifyInvalidation$1(kVar, continuationImpl);
        }
        Object obj = triggerBasedInvalidationTracker$notifyInvalidation$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = triggerBasedInvalidationTracker$notifyInvalidation$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            wa1 closeBarrier$room_runtime = roomDatabase.getCloseBarrier$room_runtime();
            if (!closeBarrier$room_runtime.a()) {
                return EmptySet.INSTANCE;
            }
            try {
                if (!kVar.j.compareAndSet(true, false)) {
                    EmptySet emptySet = EmptySet.INSTANCE;
                    closeBarrier$room_runtime.b();
                    return emptySet;
                }
                if (!((Boolean) kVar.k.invoke()).booleanValue()) {
                    EmptySet emptySet2 = EmptySet.INSTANCE;
                    closeBarrier$room_runtime.b();
                    return emptySet2;
                }
                TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1 triggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1 = new TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1(kVar, null);
                triggerBasedInvalidationTracker$notifyInvalidation$1.L$0 = closeBarrier$room_runtime;
                triggerBasedInvalidationTracker$notifyInvalidation$1.label = 1;
                Object objUseConnection = roomDatabase.useConnection(false, triggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1, triggerBasedInvalidationTracker$notifyInvalidation$1);
                if (objUseConnection == coroutine_suspended) {
                    return coroutine_suspended;
                }
                wa1Var = closeBarrier$room_runtime;
                obj = objUseConnection;
            } catch (Throwable th) {
                th = th;
                wa1Var = closeBarrier$room_runtime;
                wa1Var.b();
                throw th;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wa1Var = (wa1) triggerBasedInvalidationTracker$notifyInvalidation$1.L$0;
            try {
                kotlin.b.b(obj);
            } catch (Throwable th2) {
                th = th2;
                wa1Var.b();
                throw th;
            }
        }
        Set set = (Set) obj;
        if (!set.isEmpty()) {
            f fVar = kVar.f267i;
            fVar.getClass();
            set.getClass();
            if (!set.isEmpty()) {
                f0 f0Var = fVar.a;
                do {
                    value = f0Var.getValue();
                    int[] iArr2 = (int[]) value;
                    int length = iArr2.length;
                    iArr = new int[length];
                    for (int i4 = 0; i4 < length; i4++) {
                        iArr[i4] = set.contains(Integer.valueOf(i4)) ? iArr2[i4] + 1 : iArr2[i4];
                    }
                } while (!f0Var.i(value, iArr));
            }
            kVar.e.invoke(set);
        }
        wa1Var.b();
        return set;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0096  */
    /* JADX WARN: Code duplicated, block: B:23:0x009c  */
    /* JADX WARN: Code duplicated, block: B:24:0x009f  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0082, code lost:
    
        if (defpackage.r32.j(r1, r3, r4) == r5) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00e2, code lost:
    
        if (defpackage.r32.j(r11, r3, r4) == r5) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e4, code lost:
    
        return r5;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00e2 -> B:28:0x00e5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(androidx.room.k r17, defpackage.gia r18, int r19, kotlin.coroutines.jvm.internal.ContinuationImpl r20) {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.k.c(androidx.room.k, gia, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0059  */
    /* JADX WARN: Code duplicated, block: B:18:0x008b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0089 -> B:19:0x008c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object d(androidx.room.k r8, defpackage.gia r9, int r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            r8.getClass()
            boolean r0 = r11 instanceof androidx.room.TriggerBasedInvalidationTracker$stopTrackingTable$1
            if (r0 == 0) goto L16
            r0 = r11
            androidx.room.TriggerBasedInvalidationTracker$stopTrackingTable$1 r0 = (androidx.room.TriggerBasedInvalidationTracker$stopTrackingTable$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            androidx.room.TriggerBasedInvalidationTracker$stopTrackingTable$1 r0 = new androidx.room.TriggerBasedInvalidationTracker$stopTrackingTable$1
            r0.<init>(r8, r11)
        L1b:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L45
            if (r2 != r3) goto L3e
            int r8 = r0.I$1
            int r9 = r0.I$0
            java.lang.Object r10 = r0.L$2
            java.lang.String[] r10 = (java.lang.String[]) r10
            java.lang.Object r2 = r0.L$1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r4 = r0.L$0
            d38 r4 = (defpackage.d38) r4
            kotlin.b.b(r11)
            r11 = r10
            r10 = r4
            goto L8c
        L3e:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r8)
            r8 = 0
            return r8
        L45:
            kotlin.b.b(r11)
            java.lang.String[] r8 = r8.g
            r8 = r8[r10]
            java.lang.String[] r10 = androidx.room.k.l
            r11 = 0
            r2 = 3
            r7 = r2
            r2 = r8
            r8 = r7
            r7 = r10
            r10 = r9
            r9 = r11
            r11 = r7
        L57:
            if (r9 >= r8) goto L8e
            r4 = r11[r9]
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "room_table_modification_trigger_"
            r5.<init>(r6)
            r5.append(r2)
            r6 = 95
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "DROP TRIGGER IF EXISTS `"
            r6 = 96
            java.lang.String r4 = defpackage.ij6.h(r6, r5, r4)
            r0.L$0 = r10
            r0.L$1 = r2
            r0.L$2 = r11
            r0.I$0 = r9
            r0.I$1 = r8
            r0.label = r3
            java.lang.Object r4 = defpackage.r32.j(r10, r4, r0)
            if (r4 != r1) goto L8c
            return r1
        L8c:
            int r9 = r9 + r3
            goto L57
        L8e:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.k.d(androidx.room.k, gia, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void e(Function0 function0, Function0 function1) {
        function0.getClass();
        function1.getClass();
        if (this.j.compareAndSet(false, true)) {
            function0.invoke();
            ki1.C(this.a.getCoroutineScope(), new ss1("Room Invalidation Tracker Refresh"), null, new TriggerBasedInvalidationTracker$refreshInvalidationAsync$3(this, function1, null), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(ContinuationImpl continuationImpl) {
        TriggerBasedInvalidationTracker$syncTriggers$1 triggerBasedInvalidationTracker$syncTriggers$1;
        wa1 wa1Var;
        if (continuationImpl instanceof TriggerBasedInvalidationTracker$syncTriggers$1) {
            triggerBasedInvalidationTracker$syncTriggers$1 = (TriggerBasedInvalidationTracker$syncTriggers$1) continuationImpl;
            int i2 = triggerBasedInvalidationTracker$syncTriggers$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                triggerBasedInvalidationTracker$syncTriggers$1.label = i2 - Integer.MIN_VALUE;
            } else {
                triggerBasedInvalidationTracker$syncTriggers$1 = new TriggerBasedInvalidationTracker$syncTriggers$1(this, continuationImpl);
            }
        } else {
            triggerBasedInvalidationTracker$syncTriggers$1 = new TriggerBasedInvalidationTracker$syncTriggers$1(this, continuationImpl);
        }
        Object obj = triggerBasedInvalidationTracker$syncTriggers$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = triggerBasedInvalidationTracker$syncTriggers$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            RoomDatabase roomDatabase = this.a;
            wa1 closeBarrier$room_runtime = roomDatabase.getCloseBarrier$room_runtime();
            if (closeBarrier$room_runtime.a()) {
                try {
                    TriggerBasedInvalidationTracker$syncTriggers$2$1 triggerBasedInvalidationTracker$syncTriggers$2$1 = new TriggerBasedInvalidationTracker$syncTriggers$2$1(this, null);
                    triggerBasedInvalidationTracker$syncTriggers$1.L$0 = closeBarrier$room_runtime;
                    triggerBasedInvalidationTracker$syncTriggers$1.label = 1;
                    if (roomDatabase.useConnection(false, triggerBasedInvalidationTracker$syncTriggers$2$1, triggerBasedInvalidationTracker$syncTriggers$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    wa1Var = closeBarrier$room_runtime;
                    wa1Var.b();
                } catch (Throwable th) {
                    th = th;
                    wa1Var = closeBarrier$room_runtime;
                    wa1Var.b();
                    throw th;
                }
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wa1Var = (wa1) triggerBasedInvalidationTracker$syncTriggers$1.L$0;
            try {
                kotlin.b.b(obj);
                wa1Var.b();
            } catch (Throwable th2) {
                th = th2;
                wa1Var.b();
                throw th;
            }
        }
        return Unit.a;
    }

    public final Pair g(String[] strArr) {
        strArr.getClass();
        SetBuilder setBuilder = new SetBuilder();
        for (String str : strArr) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Set set = (Set) this.c.get(lowerCase);
            if (set != null) {
                setBuilder.addAll(set);
            } else {
                setBuilder.add(str);
            }
        }
        String[] strArr2 = (String[]) setBuilder.build().toArray(new String[0]);
        int length = strArr2.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            String str2 = strArr2[i2];
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            Integer num = (Integer) this.f.get(lowerCase2);
            if (num == null) {
                zg0.p("There is no table with name ".concat(str2));
                return null;
            }
            iArr[i2] = num.intValue();
        }
        return new Pair(strArr2, iArr);
    }
}
