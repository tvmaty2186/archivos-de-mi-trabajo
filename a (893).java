package com.fingerprintjs.android.fingerprint.tools;

import com.fingerprintjs.android.fingerprint.Fingerprinter$Version;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import defpackage.a29;
import defpackage.a93;
import defpackage.a94;
import defpackage.ao3;
import defpackage.bg;
import defpackage.bga;
import defpackage.c92;
import defpackage.c99;
import defpackage.cd1;
import defpackage.csb;
import defpackage.cz0;
import defpackage.d5a;
import defpackage.es1;
import defpackage.g56;
import defpackage.g9a;
import defpackage.h9a;
import defpackage.hm4;
import defpackage.hz8;
import defpackage.ia0;
import defpackage.il5;
import defpackage.jr8;
import defpackage.kb9;
import defpackage.ky4;
import defpackage.l78;
import defpackage.lv3;
import defpackage.ly4;
import defpackage.m78;
import defpackage.mx;
import defpackage.nca;
import defpackage.nja;
import defpackage.o22;
import defpackage.om;
import defpackage.ph2;
import defpackage.ri0;
import defpackage.s3;
import defpackage.s79;
import defpackage.si0;
import defpackage.t82;
import defpackage.uh;
import defpackage.vb1;
import defpackage.vn3;
import defpackage.w12;
import defpackage.w55;
import defpackage.wda;
import defpackage.wfa;
import defpackage.wn3;
import defpackage.x69;
import defpackage.xfa;
import defpackage.xl6;
import defpackage.y;
import defpackage.yn3;
import defpackage.z83;
import defpackage.zg0;
import defpackage.zn3;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    /* JADX WARN: Code duplicated, block: B:23:0x02db  */
    public static ArrayList a(final com.fingerprintjs.android.fingerprint.fingerprinting_signals.a aVar, Fingerprinter$Version fingerprinter$Version, StabilityLevel stabilityLevel) {
        ao3 ao3Var;
        List<Pair> listI;
        ao3 ao3Var2;
        fingerprinter$Version.getClass();
        stabilityLevel.getClass();
        Fingerprinter$Version.Companion.getClass();
        if (fingerprinter$Version.compareTo(Fingerprinter$Version.V_5) >= 0) {
            zg0.p("Failed requirement.");
            return null;
        }
        int[] iArr = yn3.$EnumSwitchMapping$0;
        StabilityLevel stabilityLevel2 = iArr[fingerprinter$Version.ordinal()] == 1 ? StabilityLevel.UNIQUE : stabilityLevel;
        if (iArr[fingerprinter$Version.ordinal()] == 1) {
            ao3Var = null;
            listI = cd1.i(new Pair(bg.b, new Function0<bg>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final bg invoke() {
                    return (bg) aVar.M.getValue();
                }
            }), new Pair(ph2.b, new Function0<ph2>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ph2 invoke() {
                    return (ph2) aVar.N.getValue();
                }
            }), new Pair(hm4.b, new Function0<hm4>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$3
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final hm4 invoke() {
                    return (hm4) aVar.O.getValue();
                }
            }), new Pair(nja.b, new Function0<nja>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$4
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final nja invoke() {
                    return (nja) aVar.P.getValue();
                }
            }), new Pair(csb.b, new Function0<csb>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$5
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final csb invoke() {
                    return (csb) aVar.Q.getValue();
                }
            }), new Pair(w12.b, new Function0<w12>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$6
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final w12 invoke() {
                    return (w12) aVar.R.getValue();
                }
            }), new Pair(s3.b, new Function0<s3>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$7
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final s3 invoke() {
                    return (s3) aVar.S.getValue();
                }
            }), new Pair(t82.b, new Function0<t82>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$8
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final t82 invoke() {
                    return (t82) aVar.T.getValue();
                }
            }), new Pair(a29.b, new Function0<a29>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$9
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final a29 invoke() {
                    return (a29) aVar.U.getValue();
                }
            }), new Pair(bga.b, new Function0<bga>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$10
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final bga invoke() {
                    return (bga) aVar.V.getValue();
                }
            }), new Pair(uh.b, new Function0<uh>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$11
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final uh invoke() {
                    return (uh) aVar.W.getValue();
                }
            }), new Pair(o22.b, new Function0<o22>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$12
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final o22 invoke() {
                    return (o22) aVar.X.getValue();
                }
            }), new Pair(a93.b, new Function0<a93>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$13
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final a93 invoke() {
                    return (a93) aVar.Y.getValue();
                }
            }), new Pair(lv3.b, new Function0<lv3>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$14
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final lv3 invoke() {
                    return (lv3) aVar.Z.getValue();
                }
            }), new Pair(x69.b, new Function0<x69>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$15
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final x69 invoke() {
                    return (x69) aVar.a0.getValue();
                }
            }), new Pair(h9a.b, new Function0<h9a>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$16
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final h9a invoke() {
                    return (h9a) aVar.b0.getValue();
                }
            }), new Pair(g9a.b, new Function0<g9a>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$17
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final g9a invoke() {
                    return (g9a) aVar.c0.getValue();
                }
            }), new Pair(nca.b, new Function0<nca>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$18
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final nca invoke() {
                    return (nca) aVar.d0.getValue();
                }
            }), new Pair(w55.b, new Function0<w55>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$19
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final w55 invoke() {
                    return (w55) aVar.e0.getValue();
                }
            }), new Pair(vn3.b, new Function0<vn3>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$20
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final vn3 invoke() {
                    return (vn3) aVar.f0.getValue();
                }
            }), new Pair(hz8.b, new Function0<hz8>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$21
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final hz8 invoke() {
                    return (hz8) aVar.g0.getValue();
                }
            }), new Pair(ia0.b, new Function0<ia0>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$22
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ia0 invoke() {
                    return (ia0) aVar.h0.getValue();
                }
            }));
        } else {
            ao3Var = null;
            listI = cd1.i(new Pair(bg.b, new Function0<bg>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$23
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final bg invoke() {
                    return (bg) aVar.M.getValue();
                }
            }), new Pair(ph2.b, new Function0<ph2>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$24
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ph2 invoke() {
                    return (ph2) aVar.N.getValue();
                }
            }), new Pair(hm4.b, new Function0<hm4>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$25
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final hm4 invoke() {
                    return (hm4) aVar.O.getValue();
                }
            }), new Pair(nja.b, new Function0<nja>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$26
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final nja invoke() {
                    return (nja) aVar.P.getValue();
                }
            }), new Pair(csb.b, new Function0<csb>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$27
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final csb invoke() {
                    return (csb) aVar.Q.getValue();
                }
            }), new Pair(w12.b, new Function0<w12>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$28
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final w12 invoke() {
                    return (w12) aVar.R.getValue();
                }
            }), new Pair(s3.b, new Function0<s3>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$29
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final s3 invoke() {
                    return (s3) aVar.S.getValue();
                }
            }), new Pair(t82.b, new Function0<t82>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$30
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final t82 invoke() {
                    return (t82) aVar.T.getValue();
                }
            }), new Pair(bga.b, new Function0<bga>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$31
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final bga invoke() {
                    return (bga) aVar.V.getValue();
                }
            }), new Pair(uh.b, new Function0<uh>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$32
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final uh invoke() {
                    return (uh) aVar.W.getValue();
                }
            }), new Pair(o22.b, new Function0<o22>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$33
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final o22 invoke() {
                    return (o22) aVar.X.getValue();
                }
            }), new Pair(a93.b, new Function0<a93>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$34
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final a93 invoke() {
                    return (a93) aVar.Y.getValue();
                }
            }), new Pair(lv3.b, new Function0<lv3>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$35
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final lv3 invoke() {
                    return (lv3) aVar.Z.getValue();
                }
            }), new Pair(x69.b, new Function0<x69>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$36
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final x69 invoke() {
                    return (x69) aVar.a0.getValue();
                }
            }), new Pair(nca.b, new Function0<nca>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$37
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final nca invoke() {
                    return (nca) aVar.d0.getValue();
                }
            }), new Pair(w55.b, new Function0<w55>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$38
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final w55 invoke() {
                    return (w55) aVar.e0.getValue();
                }
            }), new Pair(vn3.b, new Function0<vn3>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$39
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final vn3 invoke() {
                    return (vn3) aVar.f0.getValue();
                }
            }), new Pair(hz8.b, new Function0<hz8>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$40
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final hz8 invoke() {
                    return (hz8) aVar.g0.getValue();
                }
            }), new Pair(ia0.b, new Function0<ia0>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$41
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ia0 invoke() {
                    return (ia0) aVar.h0.getValue();
                }
            }), new Pair(jr8.b, new Function0<jr8>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$42
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final jr8 invoke() {
                    return (jr8) aVar.i0.getValue();
                }
            }), new Pair(wda.b, new Function0<wda>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$43
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final wda invoke() {
                    return (wda) aVar.k0.getValue();
                }
            }), new Pair(c92.b, new Function0<c92>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$44
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final c92 invoke() {
                    return (c92) aVar.j0.getValue();
                }
            }));
        }
        ArrayList arrayList = new ArrayList();
        for (Pair pair : listI) {
            zn3 zn3Var = (zn3) pair.getFirst();
            Function0 function0 = (Function0) pair.getSecond();
            stabilityLevel2.getClass();
            zn3Var.getClass();
            function0.getClass();
            if (zn3Var.c.atLeastAsStableAs$fingerprint_release(stabilityLevel2)) {
                Fingerprinter$Version fingerprinter$Version2 = zn3Var.a;
                Fingerprinter$Version fingerprinter$Version3 = zn3Var.b;
                fingerprinter$Version2.getClass();
                if (fingerprinter$Version.getIntValue() < fingerprinter$Version2.getIntValue() || (fingerprinter$Version3 != null && fingerprinter$Version.getIntValue() >= fingerprinter$Version3.getIntValue())) {
                    ao3Var2 = ao3Var;
                } else {
                    ao3Var2 = (ao3) function0.invoke();
                }
            } else {
                ao3Var2 = ao3Var;
            }
            if (ao3Var2 != null) {
                arrayList.add(ao3Var2);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0271  */
    public static ArrayList b(final com.fingerprintjs.android.fingerprint.fingerprinting_signals.a aVar, Fingerprinter$Version fingerprinter$Version, StabilityLevel stabilityLevel) {
        ao3 ao3Var;
        List<Pair> listI;
        ao3 ao3Var2;
        fingerprinter$Version.getClass();
        stabilityLevel.getClass();
        Fingerprinter$Version.Companion.getClass();
        if (fingerprinter$Version.compareTo(Fingerprinter$Version.V_5) >= 0) {
            zg0.p("Failed requirement.");
            return null;
        }
        if (yn3.$EnumSwitchMapping$0[fingerprinter$Version.ordinal()] == 1) {
            listI = cd1.i(new Pair(g56.b, new Function0<g56>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final g56 invoke() {
                    return (g56) aVar.o.getValue();
                }
            }), new Pair(xl6.b, new Function0<xl6>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final xl6 invoke() {
                    return (xl6) aVar.p.getValue();
                }
            }), new Pair(xfa.b, new Function0<xfa>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$3
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final xfa invoke() {
                    return (xfa) aVar.q.getValue();
                }
            }), new Pair(wfa.b, new Function0<wfa>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$4
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final wfa invoke() {
                    return (wfa) aVar.r.getValue();
                }
            }), new Pair(l78.b, new Function0<l78>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$5
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final l78 invoke() {
                    return (l78) aVar.s.getValue();
                }
            }), new Pair(kb9.b, new Function0<kb9>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$6
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final kb9 invoke() {
                    return (kb9) aVar.u.getValue();
                }
            }), new Pair(ky4.b, new Function0<ky4>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$7
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ky4 invoke() {
                    return (ky4) aVar.v.getValue();
                }
            }));
            ao3Var = null;
        } else {
            Fingerprinter$Version fingerprinter$Version2 = Fingerprinter$Version.V_2;
            if (fingerprinter$Version.compareTo(Fingerprinter$Version.V_3) > 0 || fingerprinter$Version.compareTo(fingerprinter$Version2) < 0) {
                ao3Var = null;
                listI = cd1.i(new Pair(g56.b, new Function0<g56>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$21
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final g56 invoke() {
                        return (g56) aVar.o.getValue();
                    }
                }), new Pair(xl6.b, new Function0<xl6>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$22
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final xl6 invoke() {
                        return (xl6) aVar.p.getValue();
                    }
                }), new Pair(xfa.b, new Function0<xfa>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$23
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final xfa invoke() {
                        return (xfa) aVar.q.getValue();
                    }
                }), new Pair(wfa.b, new Function0<wfa>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$24
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final wfa invoke() {
                        return (wfa) aVar.r.getValue();
                    }
                }), new Pair(l78.b, new Function0<l78>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$25
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final l78 invoke() {
                        return (l78) aVar.s.getValue();
                    }
                }), new Pair(m78.b, new Function0<m78>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$26
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final m78 invoke() {
                        return (m78) aVar.t.getValue();
                    }
                }), new Pair(kb9.b, new Function0<kb9>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$27
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final kb9 invoke() {
                        return (kb9) aVar.u.getValue();
                    }
                }), new Pair(ky4.b, new Function0<ky4>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$28
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final ky4 invoke() {
                        return (ky4) aVar.v.getValue();
                    }
                }), new Pair(ly4.b, new Function0<ly4>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$29
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final ly4 invoke() {
                        return (ly4) aVar.w.getValue();
                    }
                }), new Pair(si0.b, new Function0<si0>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$30
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final si0 invoke() {
                        return (si0) aVar.x.getValue();
                    }
                }), new Pair(ri0.b, new Function0<ri0>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$31
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final ri0 invoke() {
                        return (ri0) aVar.y.getValue();
                    }
                }), new Pair(cz0.b, new Function0<cz0>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$32
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final cz0 invoke() {
                        return (cz0) aVar.z.getValue();
                    }
                }), new Pair(a94.b, new Function0<a94>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$33
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final a94 invoke() {
                        return (a94) aVar.A.getValue();
                    }
                }), new Pair(y.b, new Function0<y>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$34
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final y invoke() {
                        return (y) aVar.B.getValue();
                    }
                }), new Pair(es1.b, new Function0<es1>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$35
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final es1 invoke() {
                        return (es1) aVar.C.getValue();
                    }
                }));
            } else {
                ao3Var = null;
                listI = cd1.i(new Pair(g56.b, new Function0<g56>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$8
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final g56 invoke() {
                        return (g56) aVar.o.getValue();
                    }
                }), new Pair(xl6.b, new Function0<xl6>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$9
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final xl6 invoke() {
                        return (xl6) aVar.p.getValue();
                    }
                }), new Pair(xfa.b, new Function0<xfa>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$10
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final xfa invoke() {
                        return (xfa) aVar.q.getValue();
                    }
                }), new Pair(wfa.b, new Function0<wfa>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$11
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final wfa invoke() {
                        return (wfa) aVar.r.getValue();
                    }
                }), new Pair(l78.b, new Function0<l78>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$12
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final l78 invoke() {
                        return (l78) aVar.s.getValue();
                    }
                }), new Pair(kb9.b, new Function0<kb9>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$13
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final kb9 invoke() {
                        return (kb9) aVar.u.getValue();
                    }
                }), new Pair(ky4.b, new Function0<ky4>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$14
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final ky4 invoke() {
                        return (ky4) aVar.v.getValue();
                    }
                }), new Pair(ri0.b, new Function0<ri0>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$15
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final ri0 invoke() {
                        return (ri0) aVar.y.getValue();
                    }
                }), new Pair(si0.b, new Function0<si0>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$16
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final si0 invoke() {
                        return (si0) aVar.x.getValue();
                    }
                }), new Pair(a94.b, new Function0<a94>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$17
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final a94 invoke() {
                        return (a94) aVar.A.getValue();
                    }
                }), new Pair(y.b, new Function0<y>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$18
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final y invoke() {
                        return (y) aVar.B.getValue();
                    }
                }), new Pair(es1.b, new Function0<es1>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$19
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final es1 invoke() {
                        return (es1) aVar.C.getValue();
                    }
                }), new Pair(cz0.b, new Function0<cz0>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$20
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final cz0 invoke() {
                        return (cz0) aVar.z.getValue();
                    }
                }));
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Pair pair : listI) {
            zn3 zn3Var = (zn3) pair.getFirst();
            Function0 function0 = (Function0) pair.getSecond();
            zn3Var.getClass();
            function0.getClass();
            if (zn3Var.c.atLeastAsStableAs$fingerprint_release(stabilityLevel)) {
                Fingerprinter$Version fingerprinter$Version3 = zn3Var.a;
                Fingerprinter$Version fingerprinter$Version4 = zn3Var.b;
                fingerprinter$Version3.getClass();
                if (fingerprinter$Version.getIntValue() < fingerprinter$Version3.getIntValue() || (fingerprinter$Version4 != null && fingerprinter$Version.getIntValue() >= fingerprinter$Version4.getIntValue())) {
                    ao3Var2 = ao3Var;
                } else {
                    ao3Var2 = (ao3) function0.invoke();
                }
            } else {
                ao3Var2 = ao3Var;
            }
            if (ao3Var2 != null) {
                arrayList.add(ao3Var2);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00b2  */
    public static ArrayList c(final com.fingerprintjs.android.fingerprint.fingerprinting_signals.a aVar, Fingerprinter$Version fingerprinter$Version, StabilityLevel stabilityLevel) {
        ao3 ao3Var;
        fingerprinter$Version.getClass();
        stabilityLevel.getClass();
        Fingerprinter$Version.Companion.getClass();
        if (fingerprinter$Version.compareTo(Fingerprinter$Version.V_5) >= 0) {
            zg0.p("Failed requirement.");
            return null;
        }
        int[] iArr = yn3.$EnumSwitchMapping$0;
        if (iArr[fingerprinter$Version.ordinal()] == 1) {
            stabilityLevel = StabilityLevel.UNIQUE;
        }
        List<Pair> listB = iArr[fingerprinter$Version.ordinal()] == 1 ? kotlin.collections.a.b(new Pair(mx.b, new Function0<mx>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getInstalledAppsSignals$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final mx invoke() {
                return (mx) aVar.K.getValue();
            }
        })) : cd1.i(new Pair(mx.b, new Function0<mx>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getInstalledAppsSignals$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final mx invoke() {
                return (mx) aVar.K.getValue();
            }
        }), new Pair(d5a.b, new Function0<d5a>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getInstalledAppsSignals$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final d5a invoke() {
                return (d5a) aVar.L.getValue();
            }
        }));
        ArrayList arrayList = new ArrayList();
        for (Pair pair : listB) {
            zn3 zn3Var = (zn3) pair.getFirst();
            Function0 function0 = (Function0) pair.getSecond();
            stabilityLevel.getClass();
            zn3Var.getClass();
            function0.getClass();
            if (zn3Var.c.atLeastAsStableAs$fingerprint_release(stabilityLevel)) {
                Fingerprinter$Version fingerprinter$Version2 = zn3Var.a;
                Fingerprinter$Version fingerprinter$Version3 = zn3Var.b;
                fingerprinter$Version2.getClass();
                if (fingerprinter$Version.getIntValue() < fingerprinter$Version2.getIntValue() || (fingerprinter$Version3 != null && fingerprinter$Version.getIntValue() >= fingerprinter$Version3.getIntValue())) {
                    ao3Var = null;
                } else {
                    ao3Var = (ao3) function0.invoke();
                }
            } else {
                ao3Var = null;
            }
            if (ao3Var != null) {
                arrayList.add(ao3Var);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00d5  */
    public static ArrayList d(final com.fingerprintjs.android.fingerprint.fingerprinting_signals.a aVar, Fingerprinter$Version fingerprinter$Version, StabilityLevel stabilityLevel) {
        ao3 ao3Var;
        fingerprinter$Version.getClass();
        stabilityLevel.getClass();
        Fingerprinter$Version.Companion.getClass();
        if (fingerprinter$Version.compareTo(Fingerprinter$Version.V_5) >= 0) {
            zg0.p("Failed requirement.");
            return null;
        }
        List<Pair> listB = yn3.$EnumSwitchMapping$0[fingerprinter$Version.ordinal()] == 1 ? kotlin.collections.a.b(new Pair(wn3.b, new Function0<wn3>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getOsBuildSignals$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final wn3 invoke() {
                return (wn3) aVar.D.getValue();
            }
        })) : cd1.i(new Pair(om.b, new Function0<om>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getOsBuildSignals$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final om invoke() {
                return (om) aVar.E.getValue();
            }
        }), new Pair(s79.b, new Function0<s79>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getOsBuildSignals$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final s79 invoke() {
                return (s79) aVar.F.getValue();
            }
        }), new Pair(il5.b, new Function0<il5>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getOsBuildSignals$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final il5 invoke() {
                return (il5) aVar.G.getValue();
            }
        }), new Pair(z83.b, new Function0<z83>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getOsBuildSignals$5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final z83 invoke() {
                return (z83) aVar.H.getValue();
            }
        }), new Pair(c99.b, new Function0<c99>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getOsBuildSignals$6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final c99 invoke() {
                return (c99) aVar.J.getValue();
            }
        }), new Pair(vb1.b, new Function0<vb1>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getOsBuildSignals$7
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final vb1 invoke() {
                return (vb1) aVar.I.getValue();
            }
        }));
        ArrayList arrayList = new ArrayList();
        for (Pair pair : listB) {
            zn3 zn3Var = (zn3) pair.getFirst();
            Function0 function0 = (Function0) pair.getSecond();
            zn3Var.getClass();
            function0.getClass();
            if (zn3Var.c.atLeastAsStableAs$fingerprint_release(stabilityLevel)) {
                Fingerprinter$Version fingerprinter$Version2 = zn3Var.a;
                Fingerprinter$Version fingerprinter$Version3 = zn3Var.b;
                fingerprinter$Version2.getClass();
                if (fingerprinter$Version.getIntValue() < fingerprinter$Version2.getIntValue() || (fingerprinter$Version3 != null && fingerprinter$Version.getIntValue() >= fingerprinter$Version3.getIntValue())) {
                    ao3Var = null;
                } else {
                    ao3Var = (ao3) function0.invoke();
                }
            } else {
                ao3Var = null;
            }
            if (ao3Var != null) {
                arrayList.add(ao3Var);
            }
        }
        return arrayList;
    }
}
