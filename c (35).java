package io.bidmachine.rendering.internal.event;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.BuildConfig;
import defpackage.a91;
import defpackage.ao;
import defpackage.d8c;
import defpackage.dd1;
import defpackage.dh0;
import defpackage.e7c;
import defpackage.eb3;
import defpackage.f6c;
import defpackage.g07;
import defpackage.g5c;
import defpackage.gra;
import defpackage.h07;
import defpackage.h78;
import defpackage.h8a;
import defpackage.i54;
import defpackage.ij6;
import defpackage.j7c;
import defpackage.ji3;
import defpackage.jw0;
import defpackage.k8c;
import defpackage.ki1;
import defpackage.m3c;
import defpackage.mq5;
import defpackage.nib;
import defpackage.o;
import defpackage.oz;
import defpackage.p53;
import defpackage.qk9;
import defpackage.s43;
import defpackage.u4c;
import defpackage.uwa;
import defpackage.v0c;
import defpackage.x07;
import defpackage.x20;
import defpackage.x3c;
import defpackage.yk7;
import defpackage.z4c;
import defpackage.z81;
import defpackage.zyb;
import io.bidmachine.UserAgentManager;
import io.bidmachine.rendering.internal.controller.d;
import io.bidmachine.rendering.internal.controller.f$f$a;
import io.bidmachine.rendering.internal.controller.f$f$f;
import io.bidmachine.rendering.internal.controller.f$f$g;
import io.bidmachine.rendering.internal.controller.f$f$h;
import io.bidmachine.rendering.internal.controller.f$f$j;
import io.bidmachine.rendering.internal.controller.f$f$k;
import io.bidmachine.rendering.internal.controller.f$f$l;
import io.bidmachine.rendering.internal.controller.f$f$m;
import io.bidmachine.rendering.internal.controller.f$f$n;
import io.bidmachine.rendering.internal.controller.f$f$o;
import io.bidmachine.rendering.internal.controller.f$f$p;
import io.bidmachine.rendering.internal.controller.f$f$u;
import io.bidmachine.rendering.internal.controller.f$f$v;
import io.bidmachine.rendering.internal.controller.f$f$w;
import io.bidmachine.rendering.model.EventTaskType;
import io.bidmachine.rendering.model.EventType;
import io.bidmachine.rendering.utils.NetworkRequest$Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class c {
    public final io.bidmachine.rendering.internal.controller.b a;
    public final String b;

    public c(io.bidmachine.rendering.internal.controller.b bVar, String str) {
        bVar.getClass();
        str.getClass();
        this.a = bVar;
        this.b = str;
    }

    public static a91 a(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof a91) {
                arrayList.add(obj);
            }
        }
        return (a91) CollectionsKt.firstOrNull(arrayList);
    }

    public static String b(Object obj, List list) {
        String string = obj != null ? obj.toString() : null;
        return ((string != null && !StringsKt.V(string)) || list == null || list.isEmpty()) ? string : list.get(0).toString();
    }

    public static void k(final String str, final EventType eventType, final EventTaskType eventTaskType) {
        if (mq5.o) {
            l(new Function0() { // from class: io.bidmachine.rendering.internal.event.d$i
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "Could not find required params (" + str + ") for execute task (" + eventType + ", " + eventTaskType + ')';
                }
            });
        }
    }

    public static void l(Function0 function0) {
        if (mq5.o) {
            mq5.b("Event", (String) function0.invoke(), true, new Object[0]);
        }
    }

    public final void A(EventTaskType eventTaskType, EventType eventType, final String str, Function0 function0) {
        j(eventTaskType, eventType, new Function0() { // from class: io.bidmachine.rendering.internal.event.d$z
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "target - " + str;
            }
        });
        io.bidmachine.rendering.internal.controller.b bVar = this.a;
        bVar.getClass();
        str.getClass();
        d dVar = (d) bVar.b;
        io.bidmachine.rendering.internal.state.a aVar = dVar.c;
        ki1.C(aVar.i(), aVar.r.a(), null, new f$f$v(dVar, str, "unlockVisibility", nib.class, null), 2);
        function0.invoke();
    }

    public final void c(EventTaskType eventTaskType, EventType eventType, ao aoVar, Function0 function0) {
        Object objCast;
        Object objCast2;
        Object objCast3;
        Object objCast4;
        Unit unit = null;
        j(eventTaskType, eventType, null);
        io.bidmachine.rendering.internal.controller.b bVar = this.a;
        bVar.getClass();
        d dVar = (d) bVar.b;
        Iterator it = dVar.n.iterator();
        while (it.hasNext()) {
            try {
                objCast4 = z4c.class.cast((v0c) it.next());
            } catch (Throwable unused) {
                objCast4 = null;
            }
            if (objCast4 != null) {
                gra.a(new m3c(objCast4, 5));
            }
        }
        Iterator it2 = dVar.o.iterator();
        while (it2.hasNext()) {
            try {
                objCast3 = z4c.class.cast((v0c) it2.next());
            } catch (Throwable unused2) {
                objCast3 = null;
            }
            if (objCast3 != null) {
                gra.a(new m3c(objCast3, 6));
            }
        }
        Iterator it3 = dVar.p.iterator();
        while (it3.hasNext()) {
            try {
                objCast2 = z4c.class.cast((e7c) it3.next());
            } catch (Throwable unused3) {
                objCast2 = null;
            }
            if (objCast2 != null) {
                gra.a(new m3c(objCast2, 7));
            }
        }
        try {
            objCast = z4c.class.cast(dVar.x());
        } catch (Throwable unused4) {
            objCast = null;
        }
        if (objCast != null) {
            gra.a(new m3c(objCast, 8));
        }
        u4c u4cVar = dVar.w;
        if (u4cVar != null) {
            u4cVar.e(aoVar, function0);
            unit = Unit.a;
        }
        if (unit == null) {
            function0.invoke();
        }
    }

    public final void d(EventTaskType eventTaskType, EventType eventType, final String str, ao aoVar, Function0 function0) {
        j(eventTaskType, eventType, new Function0() { // from class: io.bidmachine.rendering.internal.event.d$f
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "target - " + str;
            }
        });
        io.bidmachine.rendering.internal.controller.b bVar = this.a;
        bVar.getClass();
        str.getClass();
        d dVar = (d) bVar.b;
        io.bidmachine.rendering.internal.state.a aVar = dVar.c;
        ki1.C(aVar.i(), aVar.r.a(), null, new f$f$f(dVar, str, "hide", function0, io.bidmachine.rendering.internal.adform.a.class, null, aoVar, function0), 2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0254  */
    /* JADX WARN: Failed to find 'out' block for switch in B:65:0x01a3. Please report as an issue. */
    public final void e(EventTaskType eventTaskType, EventType eventType, final String str, String str2, ao aoVar, Function0 function0) {
        final String string;
        p53 p53Var;
        boolean z;
        boolean z2;
        float fFloatValue;
        Object second;
        Object obj;
        Pair pairH;
        if (str2 == null || (string = str2.toString()) == null) {
            string = null;
        }
        if (string == null || StringsKt.V(string)) {
            p53Var = null;
        } else {
            if (StringsKt.V(string)) {
                p53Var = null;
            } else {
                boolean z3 = true;
                boolean z4 = false;
                Iterator it = StringsKt.d0(string, new char[]{';'}, 6).iterator();
                float fFloatValue2 = 0.0f;
                float fFloatValue3 = 0.0f;
                float f = 0.0f;
                float f2 = 0.0f;
                qk9 qk9VarC = null;
                qk9 qk9VarC2 = null;
                qk9 qk9VarC3 = null;
                qk9 qk9VarC4 = null;
                qk9 qk9VarC5 = null;
                qk9 qk9VarC6 = null;
                float fFloatValue4 = 0.0f;
                float fFloatValue5 = 0.0f;
                float fFloatValue6 = 0.0f;
                float fFloatValue7 = 0.0f;
                float fFloatValue8 = 0.0f;
                float fFloatValue9 = 0.0f;
                while (it.hasNext()) {
                    String str3 = (String) it.next();
                    Pair pairH2 = x20.h(str3, '=');
                    if (pairH2 == null) {
                        mq5.b("ElementLayoutParamsParser", "Invalid constraint - %s", z3, str3);
                        it = it;
                        z = z4;
                        fFloatValue2 = fFloatValue2;
                        z2 = z3;
                    } else {
                        String lowerCase = ((String) pairH2.getFirst()).toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        String string2 = StringsKt.x0(lowerCase).toString();
                        String str4 = (String) pairH2.getSecond();
                        if (!StringsKt.V(string2) && !StringsKt.V(str4)) {
                            Float fR = x20.R(str4);
                            if (fR == null) {
                                char c = '+';
                                char c2 = '-';
                                Float fR2 = fR;
                                char c3 = '*';
                                Character[] chArr = {'+', '-', '*'};
                                ArrayList arrayList = new ArrayList();
                                int i2 = 0;
                                int i3 = 0;
                                int i4 = 0;
                                while (i2 < str4.length()) {
                                    int i5 = i4 + 1;
                                    if (oz.u(chArr, Character.valueOf(str4.charAt(i2)))) {
                                        arrayList.add(str4.substring(i3, i4));
                                        if (i4 > i3) {
                                            i3 = i4;
                                        }
                                    }
                                    i2++;
                                    i4 = i5;
                                }
                                arrayList.add(str4.substring(i3, str4.length()));
                                int size = arrayList.size();
                                fFloatValue = 0.0f;
                                Object first = null;
                                second = null;
                                int i6 = 0;
                                while (i6 < size) {
                                    Object obj2 = arrayList.get(i6);
                                    i6++;
                                    String str5 = (String) obj2;
                                    size = size;
                                    if (StringsKt.i0(str5, c3)) {
                                        Float fR3 = x20.R(str5.substring(1, str5.length()));
                                        fFloatValue = fR3 != null ? fR3.floatValue() : 0.0f;
                                        size = size;
                                    } else {
                                        if (StringsKt.i0(str5, c) || StringsKt.i0(str5, c2)) {
                                            fR2 = x20.R(str5.substring(0, str5.length()));
                                            first = first;
                                        } else if (StringsKt.N(str5, '.') && (pairH = x20.h(str5, '.')) != null) {
                                            first = pairH.getFirst();
                                            second = pairH.getSecond();
                                        }
                                        c = '+';
                                        c2 = '-';
                                    }
                                    c3 = '*';
                                }
                                obj = first;
                                z = false;
                                fR = fR2;
                            } else {
                                fFloatValue = 0.0f;
                                second = null;
                                obj = null;
                                z = false;
                            }
                            if (fR == null) {
                                fR = Float.valueOf(0.0f);
                            }
                            switch (string2) {
                                case "bottom":
                                    z2 = true;
                                    qk9VarC4 = yk7.c((String) second, (String) obj);
                                    fFloatValue7 = fR.floatValue();
                                    break;
                                case "height":
                                    fFloatValue3 = fR.floatValue();
                                    f2 = fFloatValue;
                                    f = f;
                                    z2 = true;
                                    break;
                                case "top":
                                    qk9VarC2 = yk7.c((String) second, (String) obj);
                                    fFloatValue5 = fR.floatValue();
                                    fFloatValue3 = fFloatValue3;
                                    f = f;
                                    z2 = true;
                                    break;
                                case "left":
                                    qk9VarC = yk7.c((String) second, (String) obj);
                                    fFloatValue4 = fR.floatValue();
                                    fFloatValue3 = fFloatValue3;
                                    f = f;
                                    z2 = true;
                                    break;
                                case "right":
                                    qk9VarC3 = yk7.c((String) second, (String) obj);
                                    fFloatValue6 = fR.floatValue();
                                    fFloatValue3 = fFloatValue3;
                                    f = f;
                                    z2 = true;
                                    break;
                                case "width":
                                    fFloatValue2 = fR.floatValue();
                                    f = fFloatValue;
                                    fFloatValue3 = fFloatValue3;
                                    z2 = true;
                                    break;
                                case "centerx":
                                    qk9VarC5 = yk7.c((String) second, (String) obj);
                                    fFloatValue8 = fR.floatValue();
                                    fFloatValue3 = fFloatValue3;
                                    f = f;
                                    z2 = true;
                                    break;
                                case "centery":
                                    qk9VarC6 = yk7.c((String) second, (String) obj);
                                    fFloatValue9 = fR.floatValue();
                                    fFloatValue3 = fFloatValue3;
                                    f = f;
                                    z2 = true;
                                    break;
                                default:
                                    z2 = true;
                                    mq5.b("ElementLayoutParamsParser", "Unsupported SourceAnchor - %s", true, string2);
                                    break;
                            }
                        } else {
                            it = it;
                            fFloatValue2 = fFloatValue2;
                            fFloatValue3 = fFloatValue3;
                            f = f;
                            z = false;
                            z2 = true;
                            mq5.b("ElementLayoutParamsParser", "Invalid constraint params - %s", true, str3);
                        }
                        fFloatValue3 = fFloatValue3;
                        f = f;
                    }
                    z4 = z;
                    z3 = z2;
                    it = it;
                    fFloatValue2 = fFloatValue2;
                }
                p53Var = new p53(fFloatValue2, fFloatValue3, f, f2, qk9VarC, qk9VarC2, qk9VarC3, qk9VarC4, qk9VarC5, qk9VarC6, fFloatValue4, fFloatValue5, fFloatValue6, fFloatValue7, fFloatValue8, fFloatValue9, 0);
            }
            if (p53Var == null) {
                l(new Function0() { // from class: io.bidmachine.rendering.internal.event.d$d
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final String invoke() {
                        return "Can't parse change layout value to ElementLayoutParams - " + string;
                    }
                });
                function0.invoke();
                return;
            }
        }
        j(eventTaskType, eventType, new Function0() { // from class: io.bidmachine.rendering.internal.event.d$e
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "target - " + str + ", " + string;
            }
        });
        this.a.i(str, p53Var, aoVar, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r11v7, types: [T, java.lang.Boolean] */
    public final void f(EventTaskType eventTaskType, EventType eventType, final String str, String str2, List list, Function0 function0) {
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ?? Q = x20.Q(str2);
        ref$ObjectRef.element = Q;
        if (Q == 0 && list != null && !list.isEmpty()) {
            ref$ObjectRef.element = x20.Q(list.get(0));
        }
        if (ref$ObjectRef.element == 0) {
            k("visibility value", eventType, eventTaskType);
            function0.invoke();
            return;
        }
        j(eventTaskType, eventType, new Function0() { // from class: io.bidmachine.rendering.internal.event.d$g
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "target - " + str + ", lockVisibility - " + ref$ObjectRef.element;
            }
        });
        boolean zBooleanValue = ((Boolean) ref$ObjectRef.element).booleanValue();
        io.bidmachine.rendering.internal.controller.b bVar = this.a;
        bVar.getClass();
        str.getClass();
        d dVar = (d) bVar.b;
        io.bidmachine.rendering.internal.state.a aVar = dVar.c;
        ki1.C(aVar.i(), aVar.r.a(), null, new f$f$g(dVar, str, "lockVisibility", nib.class, null, zBooleanValue), 2);
        function0.invoke();
    }

    public final void g(EventTaskType eventTaskType, EventType eventType, final String str, String str2, Function0 function0) {
        Boolean boolQ = x20.Q(str2);
        if (boolQ == null) {
            k("activity value", eventType, eventTaskType);
            function0.invoke();
            return;
        }
        j(eventTaskType, eventType, new Function0() { // from class: io.bidmachine.rendering.internal.event.d$c
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "target - " + str;
            }
        });
        boolean zBooleanValue = boolQ.booleanValue();
        io.bidmachine.rendering.internal.controller.b bVar = this.a;
        bVar.getClass();
        str.getClass();
        d dVar = (d) bVar.b;
        io.bidmachine.rendering.internal.state.a aVar = dVar.c;
        ki1.C(aVar.i(), aVar.r.a(), null, new f$f$a(dVar, str, "changeActivity", i54.class, null, zBooleanValue), 2);
        function0.invoke();
    }

    public final void h(EventTaskType eventTaskType, EventType eventType, String str, List list, Function0 function0) {
        final String strB = b(str, list);
        if (strB == null || StringsKt.V(strB)) {
            k("notify open url", eventType, eventTaskType);
            function0.invoke();
            return;
        }
        j(eventTaskType, eventType, new Function0() { // from class: io.bidmachine.rendering.internal.event.d$k
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return strB;
            }
        });
        a91 a91VarA = a(list);
        io.bidmachine.rendering.internal.controller.b bVar = this.a;
        bVar.getClass();
        String str2 = this.b;
        str2.getClass();
        d dVar = (d) bVar.b;
        u4c u4cVar = dVar.w;
        if (u4cVar != null) {
            u4cVar.b();
        }
        uwa.b((Context) bVar.a, strB, new x3c(dVar, str2, a91VarA));
        function0.invoke();
    }

    public final void i(EventTaskType eventTaskType, EventType eventType, String str, Function0 function0) {
        final String string = str != null ? str.toString() : null;
        if (string == null || StringsKt.V(string)) {
            k("value", eventType, eventTaskType);
            function0.invoke();
            return;
        }
        h78 h78VarH = f6c.H(string);
        if (h78VarH == null) {
            k("value", eventType, eventTaskType);
            function0.invoke();
            return;
        }
        j(eventTaskType, eventType, new Function0() { // from class: io.bidmachine.rendering.internal.event.d$m
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return string;
            }
        });
        io.bidmachine.rendering.internal.controller.b bVar = this.a;
        bVar.getClass();
        u4c u4cVar = ((d) bVar.b).w;
        if (u4cVar != null) {
            u4cVar.h(h78VarH);
        }
        function0.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v9, types: [T, java.lang.String] */
    public final void j(EventTaskType eventTaskType, EventType eventType, Function0 function0) {
        if (mq5.o) {
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = "Event - " + eventType.getCom.tapjoy.TJKeyValueStorageKt.KEY java.lang.String() + " (source - " + this.b + "), Task - " + eventTaskType.getCom.tapjoy.TJKeyValueStorageKt.KEY java.lang.String();
            if (function0 != null) {
                StringBuilder sb = new StringBuilder();
                sb.append((String) ref$ObjectRef.element);
                sb.append(" (");
                ref$ObjectRef.element = ij6.i(')', (String) function0.invoke(), sb);
            }
            Function0 function1 = new Function0() { // from class: io.bidmachine.rendering.internal.event.d$h
                {
                    super(0);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return (String) ref$ObjectRef.element;
                }
            };
            if (mq5.o) {
                mq5.b("Event", (String) function1.invoke(), false, new Object[0]);
            }
        }
    }

    public final void m(EventTaskType eventTaskType, EventType eventType, final String str, List list, Function0 function0) {
        Object objFirstOrNull;
        j(eventTaskType, eventType, new Function0() { // from class: io.bidmachine.rendering.internal.event.d$j
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "target - " + str;
            }
        });
        Integer num = (list == null || (objFirstOrNull = CollectionsKt.firstOrNull(list)) == null) ? null : (Integer) x20.c.Y(objFirstOrNull, null);
        io.bidmachine.rendering.internal.controller.b bVar = this.a;
        bVar.getClass();
        str.getClass();
        d dVar = (d) bVar.b;
        io.bidmachine.rendering.internal.state.a aVar = dVar.c;
        ki1.C(aVar.i(), aVar.r.a(), null, new f$f$h(dVar, str, CampaignEx.JSON_NATIVE_VIDEO_MUTE, j7c.class, null, num), 2);
        function0.invoke();
    }

    public final void n(EventTaskType eventTaskType, EventType eventType, final String str, Function0 function0) {
        j(eventTaskType, eventType, new Function0() { // from class: io.bidmachine.rendering.internal.event.d$n
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "target - " + str;
            }
        });
        io.bidmachine.rendering.internal.controller.b bVar = this.a;
        bVar.getClass();
        str.getClass();
        d dVar = (d) bVar.b;
        io.bidmachine.rendering.internal.state.a aVar = dVar.c;
        ki1.C(aVar.i(), aVar.r.a(), null, new f$f$j(dVar, str, CampaignEx.JSON_NATIVE_VIDEO_PAUSE, d8c.class, null), 2);
        function0.invoke();
    }

    public final void o(EventTaskType eventTaskType, EventType eventType, final String str, ao aoVar, Function0 function0) {
        j(eventTaskType, eventType, new Function0() { // from class: io.bidmachine.rendering.internal.event.d$u
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "target - " + str;
            }
        });
        io.bidmachine.rendering.internal.controller.b bVar = this.a;
        bVar.getClass();
        str.getClass();
        d dVar = (d) bVar.b;
        io.bidmachine.rendering.internal.state.a aVar = dVar.c;
        ki1.C(aVar.i(), aVar.r.a(), null, new f$f$o(dVar, str, "show", function0, io.bidmachine.rendering.internal.adform.a.class, null, aoVar, function0), 2);
    }

    public final void p(EventTaskType eventTaskType, EventType eventType, final String str, String str2, Function0 function0) {
        Long lV;
        final long jLongValue = (str2 == null || (lV = x20.V(str2)) == null) ? Long.MIN_VALUE : lV.longValue();
        if (jLongValue < 0) {
            k("schedule time", eventType, eventTaskType);
            function0.invoke();
            return;
        }
        j(eventTaskType, eventType, new Function0() { // from class: io.bidmachine.rendering.internal.event.d$t
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "target - " + str + ", timeMs - " + jLongValue;
            }
        });
        io.bidmachine.rendering.internal.controller.b bVar = this.a;
        bVar.getClass();
        str.getClass();
        d dVar = (d) bVar.b;
        io.bidmachine.rendering.internal.state.a aVar = dVar.c;
        ki1.C(aVar.i(), aVar.r.a(), null, new f$f$n(dVar, str, "schedule", jw0.class, null, jLongValue), 2);
        function0.invoke();
    }

    public final void q(EventTaskType eventTaskType, EventType eventType, String str, List list, Function0 function0) {
        final String strB = b(str, list);
        if (strB == null || StringsKt.V(strB)) {
            k("open url", eventType, eventTaskType);
            function0.invoke();
            return;
        }
        j(eventTaskType, eventType, new Function0() { // from class: io.bidmachine.rendering.internal.event.d$l
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return strB;
            }
        });
        a91 a91VarA = a(list);
        io.bidmachine.rendering.internal.controller.b bVar = this.a;
        bVar.getClass();
        String str2 = this.b;
        str2.getClass();
        d dVar = (d) bVar.b;
        u4c u4cVar = dVar.w;
        if (u4cVar != null) {
            u4cVar.b();
        }
        uwa.b((Context) bVar.a, strB, new x3c(dVar, str2, a91VarA));
        function0.invoke();
    }

    public final void r(EventTaskType eventTaskType, EventType eventType, String str, Function0 function0) {
        final String string = str != null ? str.toString() : null;
        if (string == null || StringsKt.V(string)) {
            k("state groups value", eventType, eventTaskType);
            function0.invoke();
            return;
        }
        j(eventTaskType, eventType, new Function0() { // from class: io.bidmachine.rendering.internal.event.d$x
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return string;
            }
        });
        io.bidmachine.rendering.internal.controller.b bVar = this.a;
        bVar.getClass();
        zyb zybVar = (zyb) ((d) bVar.b).f3238i.getValue();
        zybVar.getClass();
        synchronized (zybVar.b) {
            try {
                List listSplit$default = StringsKt__StringsKt.split$default(string, new String[]{" "}, false, 0, 6, null);
                ArrayList arrayList = new ArrayList(dd1.o(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(StringsKt.x0((String) it.next()).toString());
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (!StringsKt.V((String) obj)) {
                        arrayList2.add(obj);
                    }
                }
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    String str2 = (String) obj2;
                    HashSet hashSet = zybVar.b;
                    if (kotlin.text.d.y(str2, "&", false)) {
                        String strSubstring = str2.substring(1);
                        if (!hashSet.contains(strSubstring)) {
                            hashSet.add(strSubstring);
                        }
                    } else if (kotlin.text.d.y(str2, "!", false)) {
                        String strSubstring2 = str2.substring(1);
                        if (!strSubstring2.equals(BuildConfig.FLAVOR)) {
                            hashSet.remove(strSubstring2);
                        }
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        function0.invoke();
    }

    public final void s(EventTaskType eventTaskType, EventType eventType, String str, List list, Function0 function0) {
        if (list == null || list.size() < 2) {
            k("progress parameters", eventType, eventTaskType);
            function0.invoke();
            return;
        }
        Long lV = x20.V(list.get(0));
        long jLongValue = lV != null ? lV.longValue() : Long.MIN_VALUE;
        Long lV2 = x20.V(list.get(1));
        long jLongValue2 = lV2 != null ? lV2.longValue() : Long.MIN_VALUE;
        if (jLongValue < 1 || jLongValue2 < 0) {
            k("maxProgressMs, currentProgressMs", eventType, eventTaskType);
            function0.invoke();
            return;
        }
        io.bidmachine.rendering.internal.controller.b bVar = this.a;
        bVar.getClass();
        str.getClass();
        d dVar = (d) bVar.b;
        io.bidmachine.rendering.internal.state.a aVar = dVar.c;
        ki1.C(aVar.i(), aVar.r.a(), null, new f$f$l(dVar, str, "progress", k8c.class, null, jLongValue, jLongValue2, (jLongValue2 * 100.0f) / jLongValue), 2);
        function0.invoke();
    }

    public final void t(EventTaskType eventTaskType, EventType eventType, final String str, Function0 function0) {
        j(eventTaskType, eventType, new Function0() { // from class: io.bidmachine.rendering.internal.event.d$o
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "target - " + str;
            }
        });
        io.bidmachine.rendering.internal.controller.b bVar = this.a;
        bVar.getClass();
        str.getClass();
        d dVar = (d) bVar.b;
        io.bidmachine.rendering.internal.state.a aVar = dVar.c;
        ki1.C(aVar.i(), aVar.r.a(), null, new f$f$k(dVar, str, "play", d8c.class, null), 2);
        function0.invoke();
    }

    public final void u(EventTaskType eventTaskType, EventType eventType, final String str, String str2, Function0 function0) {
        j(eventTaskType, eventType, new Function0() { // from class: io.bidmachine.rendering.internal.event.d$v
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "target - " + str;
            }
        });
        z81 z81Var = new z81(str2 != null ? str2.toString() : null, null, null);
        io.bidmachine.rendering.internal.controller.b bVar = this.a;
        bVar.getClass();
        str.getClass();
        d dVar = (d) bVar.b;
        io.bidmachine.rendering.internal.state.a aVar = dVar.c;
        ki1.C(aVar.i(), aVar.r.a(), null, new f$f$p(dVar, str, "simulateClick", v0c.class, null, z81Var), 2);
        function0.invoke();
    }

    public final void v(EventTaskType eventTaskType, EventType eventType, final String str, List list, Function0 function0) {
        Object objFirstOrNull;
        j(eventTaskType, eventType, new Function0() { // from class: io.bidmachine.rendering.internal.event.d$A
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "target - " + str;
            }
        });
        Integer num = (list == null || (objFirstOrNull = CollectionsKt.firstOrNull(list)) == null) ? null : (Integer) x20.c.Y(objFirstOrNull, null);
        io.bidmachine.rendering.internal.controller.b bVar = this.a;
        bVar.getClass();
        str.getClass();
        d dVar = (d) bVar.b;
        io.bidmachine.rendering.internal.state.a aVar = dVar.c;
        ki1.C(aVar.i(), aVar.r.a(), null, new f$f$w(dVar, str, CampaignEx.JSON_NATIVE_VIDEO_UNMUTE, j7c.class, null, num), 2);
        function0.invoke();
    }

    public final void w(EventTaskType eventTaskType, EventType eventType, String str, Function0 function0) {
        final String string = str != null ? str.toString() : null;
        if (string == null || StringsKt.V(string)) {
            k("track url", eventType, eventTaskType);
            function0.invoke();
            return;
        }
        j(eventTaskType, eventType, new Function0() { // from class: io.bidmachine.rendering.internal.event.d$y
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return string;
            }
        });
        this.a.getClass();
        NetworkRequest$Method networkRequest$Method = NetworkRequest$Method.Get;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        g5c g5cVar = io.bidmachine.rendering.a.b;
        String userAgent = g5cVar != null ? UserAgentManager.getUserAgent((Context) g5cVar.a) : null;
        if (!TextUtils.isEmpty(userAgent)) {
            map.put("User-Agent", userAgent);
        }
        h07 h07Var = new h07(string, networkRequest$Method, map, map2, null, null);
        x07 x07Var = h07.f2900i;
        h8a h8aVar = h07Var.g;
        g07 g07Var = h07Var.f2901h;
        if (h8aVar != null && g07Var != null) {
            ((dh0) h8aVar).c(g07Var, true);
        }
        h07Var.f2901h = null;
        h07Var.g = x07Var;
        g07 g07Var2 = new g07(h07Var);
        h07Var.f2901h = g07Var2;
        try {
            x07Var.execute(g07Var2);
        } catch (Throwable th) {
            h07Var.b(new eb3(th));
        }
        function0.invoke();
    }

    public final void x(EventTaskType eventTaskType, EventType eventType, final String str, Function0 function0) {
        j(eventTaskType, eventType, new Function0() { // from class: io.bidmachine.rendering.internal.event.d$q
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "target - " + str;
            }
        });
        io.bidmachine.rendering.internal.controller.b bVar = this.a;
        bVar.getClass();
        str.getClass();
        d dVar = (d) bVar.b;
        io.bidmachine.rendering.internal.state.a aVar = dVar.c;
        ki1.C(aVar.i(), aVar.r.a(), null, new f$f$m(dVar, str, "repeat", o.class, null), 2);
        function0.invoke();
    }

    public final void y(EventTaskType eventTaskType, EventType eventType, ao aoVar, Function0 function0) {
        Object objCast;
        Object objCast2;
        Object objCast3;
        Object objCast4;
        Unit unit = null;
        j(eventTaskType, eventType, null);
        io.bidmachine.rendering.internal.controller.b bVar = this.a;
        bVar.getClass();
        d dVar = (d) bVar.b;
        Iterator it = dVar.n.iterator();
        while (it.hasNext()) {
            try {
                objCast4 = s43.class.cast((v0c) it.next());
            } catch (Throwable unused) {
                objCast4 = null;
            }
            if (objCast4 != null) {
                gra.a(new m3c(objCast4, 9));
            }
        }
        Iterator it2 = dVar.o.iterator();
        while (it2.hasNext()) {
            try {
                objCast3 = s43.class.cast((v0c) it2.next());
            } catch (Throwable unused2) {
                objCast3 = null;
            }
            if (objCast3 != null) {
                gra.a(new m3c(objCast3, 10));
            }
        }
        Iterator it3 = dVar.p.iterator();
        while (it3.hasNext()) {
            try {
                objCast2 = s43.class.cast((e7c) it3.next());
            } catch (Throwable unused3) {
                objCast2 = null;
            }
            if (objCast2 != null) {
                gra.a(new m3c(objCast2, 11));
            }
        }
        try {
            objCast = s43.class.cast(dVar.x());
        } catch (Throwable unused4) {
            objCast = null;
        }
        if (objCast != null) {
            gra.a(new m3c(objCast, 12));
        }
        u4c u4cVar = dVar.w;
        if (u4cVar != null) {
            u4cVar.d(aoVar, function0);
            unit = Unit.a;
        }
        if (unit == null) {
            function0.invoke();
        }
    }

    public final void z(EventTaskType eventTaskType, EventType eventType, final String str, String str2, Function0 function0) {
        final String string = str2 != null ? str2.toString() : null;
        if (string == null || StringsKt.V(string)) {
            k("value", eventType, eventTaskType);
            function0.invoke();
            return;
        }
        j(eventTaskType, eventType, new Function0() { // from class: io.bidmachine.rendering.internal.event.d$w
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "target - " + str + ", value - " + string;
            }
        });
        io.bidmachine.rendering.internal.controller.b bVar = this.a;
        bVar.getClass();
        str.getClass();
        d dVar = (d) bVar.b;
        io.bidmachine.rendering.internal.state.a aVar = dVar.c;
        ki1.C(aVar.i(), aVar.r.a(), null, new f$f$u(dVar, str, "start", ji3.class, null, string), 2);
        function0.invoke();
    }
}
