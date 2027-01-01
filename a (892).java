package com.fingerprintjs.android.fingerprint.fingerprinting_signals;

import android.os.Build;
import com.fingerprintjs.android.fingerprint.Fingerprinter$Version;
import com.fingerprintjs.android.fingerprint.info_providers.b;
import com.fingerprintjs.android.fingerprint.info_providers.c;
import com.fingerprintjs.android.fingerprint.info_providers.d;
import com.fingerprintjs.android.fingerprint.info_providers.e;
import com.fingerprintjs.android.fingerprint.info_providers.f;
import com.fingerprintjs.android.fingerprint.info_providers.g;
import com.fingerprintjs.android.fingerprint.info_providers.h;
import com.fingerprintjs.android.fingerprint.info_providers.i;
import com.fingerprintjs.android.fingerprint.info_providers.j;
import com.fingerprintjs.android.fingerprint.info_providers.k;
import com.fingerprintjs.android.fingerprint.info_providers.l;
import com.fingerprintjs.android.fingerprint.info_providers.m;
import com.fingerprintjs.android.fingerprint.info_providers.n;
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
import defpackage.dd1;
import defpackage.es1;
import defpackage.g56;
import defpackage.g9a;
import defpackage.h9a;
import defpackage.hm4;
import defpackage.hr;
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
import defpackage.oz;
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
import defpackage.z83;
import defpackage.zn3;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public final d a;
    public final j b;
    public final m c;
    public final i d;
    public final com.fingerprintjs.android.fingerprint.info_providers.a e;
    public final b f;
    public final h g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k f957h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f958i;
    public final f j;
    public final l k;
    public final n l;
    public final e m;
    public final g n;
    public final Lazy o = kotlin.a.b(new Function0<g56>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$manufacturerNameSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final g56 invoke() {
            return new g56(this.this$0.f957h.d());
        }
    });
    public final Lazy p = kotlin.a.b(new Function0<xl6>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$modelNameSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final xl6 invoke() {
            return new xl6(this.this$0.f957h.e());
        }
    });
    public final Lazy q = kotlin.a.b(new Function0<xfa>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$totalRamSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final xfa invoke() {
            return new xfa(this.this$0.b.b());
        }
    });
    public final Lazy r = kotlin.a.b(new Function0<wfa>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$totalInternalStorageSpaceSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final wfa invoke() {
            return new wfa(this.this$0.b.a());
        }
    });
    public final Lazy s = kotlin.a.b(new Function0<l78>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$procCpuInfoSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final l78 invoke() {
            return new l78(this.this$0.a.c());
        }
    });
    public final Lazy t = kotlin.a.b(new Function0<m78>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$procCpuInfoV2Signal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final m78 invoke() {
            return new m78(this.this$0.a.d());
        }
    });
    public final Lazy u = kotlin.a.b(new Function0<kb9>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$sensorsSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final kb9 invoke() {
            return new kb9(this.this$0.c.a());
        }
    });
    public final Lazy v = kotlin.a.b(new Function0<ky4>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$inputDevicesSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ky4 invoke() {
            return new ky4(this.this$0.d.a());
        }
    });
    public final Lazy w = kotlin.a.b(new Function0<ly4>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$inputDevicesV2Signal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ly4 invoke() {
            return new ly4(this.this$0.d.a());
        }
    });
    public final Lazy x = kotlin.a.b(new Function0<si0>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$batteryHealthSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final si0 invoke() {
            return new si0(this.this$0.e.a());
        }
    });
    public final Lazy y = kotlin.a.b(new Function0<ri0>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$batteryFullCapacitySignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ri0 invoke() {
            return new ri0(this.this$0.e.b());
        }
    });
    public final Lazy z = kotlin.a.b(new Function0<cz0>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$cameraListSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final cz0 invoke() {
            return new cz0(this.this$0.f.a());
        }
    });
    public final Lazy A = kotlin.a.b(new Function0<a94>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$glesVersionSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final a94 invoke() {
            return new a94(this.this$0.g.a());
        }
    });
    public final Lazy B = kotlin.a.b(new Function0<y>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$abiTypeSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final y invoke() {
            return new y(this.this$0.a.a());
        }
    });
    public final Lazy C = kotlin.a.b(new Function0<es1>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$coresCountSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final es1 invoke() {
            return new es1(this.this$0.a.b());
        }
    });
    public final Lazy D = kotlin.a.b(new Function0<wn3>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$fingerprintSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final wn3 invoke() {
            return new wn3(this.this$0.f957h.b());
        }
    });
    public final Lazy E = kotlin.a.b(new Function0<om>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$androidVersionSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final om invoke() {
            return new om(this.this$0.f957h.a());
        }
    });
    public final Lazy F = kotlin.a.b(new Function0<s79>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$sdkVersionSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final s79 invoke() {
            return new s79(this.this$0.f957h.f());
        }
    });
    public final Lazy G = kotlin.a.b(new Function0<il5>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$kernelVersionSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final il5 invoke() {
            return new il5(this.this$0.f957h.c());
        }
    });
    public final Lazy H = kotlin.a.b(new Function0<z83>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$encryptionStatusSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final z83 invoke() {
            return new z83(this.this$0.j.a());
        }
    });
    public final Lazy I = kotlin.a.b(new Function0<vb1>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$codecListSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final vb1 invoke() {
            List listA = this.this$0.f958i.a();
            if (listA == null) {
                listA = EmptyList.INSTANCE;
            }
            return new vb1(listA);
        }
    });
    public final Lazy J = kotlin.a.b(new Function0<c99>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$securityProvidersSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final c99 invoke() {
            return new c99(this.this$0.j.c());
        }
    });
    public final Lazy K = kotlin.a.b(new Function0<mx>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$applicationsListSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final mx invoke() {
            return new mx(this.this$0.k.a());
        }
    });
    public final Lazy L = kotlin.a.b(new Function0<d5a>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$systemApplicationsListSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final d5a invoke() {
            return new d5a(this.this$0.k.b());
        }
    });
    public final Lazy M = kotlin.a.b(new Function0<bg>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$adbEnabledSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final bg invoke() {
            return new bg(this.this$0.l.a("adb_enabled"));
        }
    });
    public final Lazy N = kotlin.a.b(new Function0<ph2>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$developmentSettingsEnabledSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ph2 invoke() {
            return new ph2(this.this$0.l.a("development_settings_enabled"));
        }
    });
    public final Lazy O = kotlin.a.b(new Function0<hm4>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$httpProxySignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final hm4 invoke() {
            return new hm4(this.this$0.l.a("http_proxy"));
        }
    });
    public final Lazy P = kotlin.a.b(new Function0<nja>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$transitionAnimationScaleSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final nja invoke() {
            return new nja(this.this$0.l.a("transition_animation_scale"));
        }
    });
    public final Lazy Q = kotlin.a.b(new Function0<csb>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$windowAnimationScaleSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final csb invoke() {
            return new csb(this.this$0.l.a("window_animation_scale"));
        }
    });
    public final Lazy R = kotlin.a.b(new Function0<w12>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$dataRoamingEnabledSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final w12 invoke() {
            return new w12(this.this$0.l.a("data_roaming"));
        }
    });
    public final Lazy S = kotlin.a.b(new Function0<s3>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$accessibilityEnabledSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final s3 invoke() {
            return new s3(this.this$0.l.b("accessibility_enabled"));
        }
    });
    public final Lazy T = kotlin.a.b(new Function0<t82>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$defaultInputMethodSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final t82 invoke() {
            return new t82(this.this$0.l.b("default_input_method"));
        }
    });
    public final Lazy U = kotlin.a.b(new Function0<a29>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$rttCallingModeSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final a29 invoke() {
            return new a29(Build.VERSION.SDK_INT >= 28 ? this.this$0.l.b("rtt_calling_mode") : "");
        }
    });
    public final Lazy V = kotlin.a.b(new Function0<bga>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$touchExplorationEnabledSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final bga invoke() {
            return new bga(this.this$0.l.b("touch_exploration_enabled"));
        }
    });
    public final Lazy W = kotlin.a.b(new Function0<uh>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$alarmAlertPathSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final uh invoke() {
            return new uh(this.this$0.l.c("alarm_alert"));
        }
    });
    public final Lazy X = kotlin.a.b(new Function0<o22>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$dateFormatSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final o22 invoke() {
            return new o22(this.this$0.l.c("date_format"));
        }
    });
    public final Lazy Y = kotlin.a.b(new Function0<a93>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$endButtonBehaviourSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final a93 invoke() {
            return new a93(this.this$0.l.c("end_button_behavior"));
        }
    });
    public final Lazy Z = kotlin.a.b(new Function0<lv3>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$fontScaleSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final lv3 invoke() {
            return new lv3(this.this$0.l.c("font_scale"));
        }
    });
    public final Lazy a0 = kotlin.a.b(new Function0<x69>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$screenOffTimeoutSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final x69 invoke() {
            return new x69(this.this$0.l.c("screen_off_timeout"));
        }
    });
    public final Lazy b0 = kotlin.a.b(new Function0<h9a>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$textAutoReplaceEnabledSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final h9a invoke() {
            return new h9a(this.this$0.l.c("auto_replace"));
        }
    });
    public final Lazy c0 = kotlin.a.b(new Function0<g9a>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$textAutoPunctuateSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final g9a invoke() {
            return new g9a(this.this$0.l.c("auto_punctuate"));
        }
    });
    public final Lazy d0 = kotlin.a.b(new Function0<nca>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$time12Or24Signal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final nca invoke() {
            return new nca(this.this$0.l.c("time_12_24"));
        }
    });
    public final Lazy e0 = kotlin.a.b(new Function0<w55>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$isPinSecurityEnabledSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final w55 invoke() {
            return new w55(this.this$0.j.b());
        }
    });
    public final Lazy f0 = kotlin.a.b(new Function0<vn3>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$fingerprintSensorStatusSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final vn3 invoke() {
            return new vn3(this.this$0.n.a().getStringDescription());
        }
    });
    public final Lazy g0 = kotlin.a.b(new Function0<hz8>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$ringtoneSourceSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final hz8 invoke() {
            return new hz8(this.this$0.m.d());
        }
    });
    public final Lazy h0 = kotlin.a.b(new Function0<ia0>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$availableLocalesSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ia0 invoke() {
            return new ia0(oz.N(this.this$0.m.a()));
        }
    });
    public final Lazy i0 = kotlin.a.b(new Function0<jr8>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$regionCountrySignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final jr8 invoke() {
            return new jr8(this.this$0.m.c());
        }
    });
    public final Lazy j0 = kotlin.a.b(new Function0<c92>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$defaultLanguageSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final c92 invoke() {
            return new c92(this.this$0.m.b());
        }
    });
    public final Lazy k0 = kotlin.a.b(new Function0<wda>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$timezoneSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final wda invoke() {
            return new wda(this.this$0.m.e());
        }
    });

    public a(d dVar, j jVar, m mVar, i iVar, com.fingerprintjs.android.fingerprint.info_providers.a aVar, b bVar, h hVar, k kVar, c cVar, f fVar, l lVar, n nVar, e eVar, g gVar) {
        this.a = dVar;
        this.b = jVar;
        this.c = mVar;
        this.d = iVar;
        this.e = aVar;
        this.f = bVar;
        this.g = hVar;
        this.f957h = kVar;
        this.f958i = cVar;
        this.j = fVar;
        this.k = lVar;
        this.l = nVar;
        this.m = eVar;
        this.n = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0393  */
    public final List a(Fingerprinter$Version fingerprinter$Version, StabilityLevel stabilityLevel) {
        ao3 ao3Var;
        fingerprinter$Version.getClass();
        stabilityLevel.getClass();
        List<Pair> listI = cd1.i(new Pair(g56.b, new Function0<g56>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final g56 invoke() {
                return (g56) this.this$0.o.getValue();
            }
        }), new Pair(xl6.b, new Function0<xl6>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final xl6 invoke() {
                return (xl6) this.this$0.p.getValue();
            }
        }), new Pair(xfa.b, new Function0<xfa>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final xfa invoke() {
                return (xfa) this.this$0.q.getValue();
            }
        }), new Pair(wfa.b, new Function0<wfa>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final wfa invoke() {
                return (wfa) this.this$0.r.getValue();
            }
        }), new Pair(l78.b, new Function0<l78>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final l78 invoke() {
                return (l78) this.this$0.s.getValue();
            }
        }), new Pair(m78.b, new Function0<m78>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final m78 invoke() {
                return (m78) this.this$0.t.getValue();
            }
        }), new Pair(kb9.b, new Function0<kb9>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$7
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final kb9 invoke() {
                return (kb9) this.this$0.u.getValue();
            }
        }), new Pair(ky4.b, new Function0<ky4>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$8
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ky4 invoke() {
                return (ky4) this.this$0.v.getValue();
            }
        }), new Pair(ly4.b, new Function0<ly4>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$9
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ly4 invoke() {
                return (ly4) this.this$0.w.getValue();
            }
        }), new Pair(si0.b, new Function0<si0>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$10
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final si0 invoke() {
                return (si0) this.this$0.x.getValue();
            }
        }), new Pair(ri0.b, new Function0<ri0>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$11
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ri0 invoke() {
                return (ri0) this.this$0.y.getValue();
            }
        }), new Pair(cz0.b, new Function0<cz0>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$12
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final cz0 invoke() {
                return (cz0) this.this$0.z.getValue();
            }
        }), new Pair(a94.b, new Function0<a94>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$13
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final a94 invoke() {
                return (a94) this.this$0.A.getValue();
            }
        }), new Pair(y.b, new Function0<y>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$14
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final y invoke() {
                return (y) this.this$0.B.getValue();
            }
        }), new Pair(es1.b, new Function0<es1>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$15
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final es1 invoke() {
                return (es1) this.this$0.C.getValue();
            }
        }), new Pair(wn3.b, new Function0<wn3>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$16
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final wn3 invoke() {
                return (wn3) this.this$0.D.getValue();
            }
        }), new Pair(om.b, new Function0<om>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$17
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final om invoke() {
                return (om) this.this$0.E.getValue();
            }
        }), new Pair(s79.b, new Function0<s79>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$18
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final s79 invoke() {
                return (s79) this.this$0.F.getValue();
            }
        }), new Pair(il5.b, new Function0<il5>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$19
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final il5 invoke() {
                return (il5) this.this$0.G.getValue();
            }
        }), new Pair(z83.b, new Function0<z83>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$20
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final z83 invoke() {
                return (z83) this.this$0.H.getValue();
            }
        }), new Pair(vb1.b, new Function0<vb1>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$21
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final vb1 invoke() {
                return (vb1) this.this$0.I.getValue();
            }
        }), new Pair(c99.b, new Function0<c99>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$22
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final c99 invoke() {
                return (c99) this.this$0.J.getValue();
            }
        }), new Pair(mx.b, new Function0<mx>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$23
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final mx invoke() {
                return (mx) this.this$0.K.getValue();
            }
        }), new Pair(d5a.b, new Function0<d5a>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$24
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final d5a invoke() {
                return (d5a) this.this$0.L.getValue();
            }
        }), new Pair(bg.b, new Function0<bg>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$25
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bg invoke() {
                return (bg) this.this$0.M.getValue();
            }
        }), new Pair(ph2.b, new Function0<ph2>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$26
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ph2 invoke() {
                return (ph2) this.this$0.N.getValue();
            }
        }), new Pair(hm4.b, new Function0<hm4>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$27
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final hm4 invoke() {
                return (hm4) this.this$0.O.getValue();
            }
        }), new Pair(nja.b, new Function0<nja>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$28
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final nja invoke() {
                return (nja) this.this$0.P.getValue();
            }
        }), new Pair(csb.b, new Function0<csb>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$29
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final csb invoke() {
                return (csb) this.this$0.Q.getValue();
            }
        }), new Pair(w12.b, new Function0<w12>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$30
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final w12 invoke() {
                return (w12) this.this$0.R.getValue();
            }
        }), new Pair(s3.b, new Function0<s3>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$31
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final s3 invoke() {
                return (s3) this.this$0.S.getValue();
            }
        }), new Pair(t82.b, new Function0<t82>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$32
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final t82 invoke() {
                return (t82) this.this$0.T.getValue();
            }
        }), new Pair(a29.b, new Function0<a29>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$33
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final a29 invoke() {
                return (a29) this.this$0.U.getValue();
            }
        }), new Pair(bga.b, new Function0<bga>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$34
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bga invoke() {
                return (bga) this.this$0.V.getValue();
            }
        }), new Pair(uh.b, new Function0<uh>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$35
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final uh invoke() {
                return (uh) this.this$0.W.getValue();
            }
        }), new Pair(o22.b, new Function0<o22>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$36
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final o22 invoke() {
                return (o22) this.this$0.X.getValue();
            }
        }), new Pair(a93.b, new Function0<a93>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$37
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final a93 invoke() {
                return (a93) this.this$0.Y.getValue();
            }
        }), new Pair(lv3.b, new Function0<lv3>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$38
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final lv3 invoke() {
                return (lv3) this.this$0.Z.getValue();
            }
        }), new Pair(x69.b, new Function0<x69>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$39
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final x69 invoke() {
                return (x69) this.this$0.a0.getValue();
            }
        }), new Pair(h9a.b, new Function0<h9a>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$40
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final h9a invoke() {
                return (h9a) this.this$0.b0.getValue();
            }
        }), new Pair(g9a.b, new Function0<g9a>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$41
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final g9a invoke() {
                return (g9a) this.this$0.c0.getValue();
            }
        }), new Pair(nca.b, new Function0<nca>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$42
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final nca invoke() {
                return (nca) this.this$0.d0.getValue();
            }
        }), new Pair(w55.b, new Function0<w55>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$43
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final w55 invoke() {
                return (w55) this.this$0.e0.getValue();
            }
        }), new Pair(vn3.b, new Function0<vn3>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$44
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final vn3 invoke() {
                return (vn3) this.this$0.f0.getValue();
            }
        }), new Pair(hz8.b, new Function0<hz8>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$45
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final hz8 invoke() {
                return (hz8) this.this$0.g0.getValue();
            }
        }), new Pair(ia0.b, new Function0<ia0>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$46
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ia0 invoke() {
                return (ia0) this.this$0.h0.getValue();
            }
        }), new Pair(jr8.b, new Function0<jr8>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$47
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final jr8 invoke() {
                return (jr8) this.this$0.i0.getValue();
            }
        }), new Pair(c92.b, new Function0<c92>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$48
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final c92 invoke() {
                return (c92) this.this$0.j0.getValue();
            }
        }), new Pair(wda.b, new Function0<wda>() { // from class: com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider$getSignalsMatching$allSignalsInfoToFactory$49
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final wda invoke() {
                return (wda) this.this$0.k0.getValue();
            }
        }));
        Fingerprinter$Version fingerprinter$Version2 = Fingerprinter$Version.V_1;
        Fingerprinter$Version.Companion.getClass();
        if (fingerprinter$Version.compareTo(Fingerprinter$Version.V_4) <= 0 && fingerprinter$Version.compareTo(fingerprinter$Version2) >= 0) {
            return CollectionsKt.i0(dd1.p(cd1.i(com.fingerprintjs.android.fingerprint.tools.a.b(this, fingerprinter$Version, stabilityLevel), com.fingerprintjs.android.fingerprint.tools.a.d(this, fingerprinter$Version, stabilityLevel), com.fingerprintjs.android.fingerprint.tools.a.a(this, fingerprinter$Version, stabilityLevel), com.fingerprintjs.android.fingerprint.tools.a.c(this, fingerprinter$Version, stabilityLevel))), new hr(listI, 2));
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
