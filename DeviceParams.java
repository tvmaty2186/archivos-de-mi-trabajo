package io.bidmachine;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.os.PowerManager;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Size;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.BoolValue;
import com.explorestack.protobuf.StringValue;
import com.explorestack.protobuf.adcom.ConnectionType;
import com.explorestack.protobuf.adcom.OS;
import defpackage.ci2;
import defpackage.ih;
import defpackage.jr0;
import defpackage.lo0;
import defpackage.px8;
import defpackage.rya;
import defpackage.tv;
import defpackage.vy9;
import defpackage.x20;
import defpackage.y02;
import io.bidmachine.protobuf.RequestTokenPayload;
import io.bidmachine.protobuf.sdk.Device;
import io.bidmachine.protobuf.sdk.MaskedSignals;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J;\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019JA\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ5\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001fJ?\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001e\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#¨\u0006$"}, d2 = {"Lio/bidmachine/DeviceParams;", "", "Lio/bidmachine/DeviceConnectionParams;", "deviceConnectionParams", "<init>", "(Lio/bidmachine/DeviceConnectionParams;)V", "Landroid/content/Context;", "context", "Lio/bidmachine/protobuf/sdk/MaskedSignals$Builder;", "maskedSignalsBuilder", "Lio/bidmachine/internal/k;", "privacyGroupRestrictions", "Lio/bidmachine/internal/j;", "privacyDataMasker", "Lio/bidmachine/protobuf/sdk/Device$Builder;", "createDeviceBuilder", "(Landroid/content/Context;Lio/bidmachine/protobuf/sdk/MaskedSignals$Builder;Lio/bidmachine/internal/k;Lio/bidmachine/internal/j;)Lio/bidmachine/protobuf/sdk/Device$Builder;", "builder", "", "fillDeviceBuilder", "(Landroid/content/Context;Lio/bidmachine/protobuf/sdk/Device$Builder;Lio/bidmachine/protobuf/sdk/MaskedSignals$Builder;Lio/bidmachine/internal/k;Lio/bidmachine/internal/j;)V", "Lcom/explorestack/protobuf/adcom/ConnectionType;", "connectionType", "Lcom/explorestack/protobuf/adcom/Context$Device$Builder;", "createDeviceContextBuilder", "(Landroid/content/Context;Lio/bidmachine/protobuf/sdk/MaskedSignals$Builder;Lio/bidmachine/internal/k;Lio/bidmachine/internal/j;Lcom/explorestack/protobuf/adcom/ConnectionType;)Lcom/explorestack/protobuf/adcom/Context$Device$Builder;", "fillDeviceContextBuilder", "(Landroid/content/Context;Lcom/explorestack/protobuf/adcom/Context$Device$Builder;Lio/bidmachine/protobuf/sdk/MaskedSignals$Builder;Lio/bidmachine/internal/k;Lio/bidmachine/internal/j;Lcom/explorestack/protobuf/adcom/ConnectionType;)V", "Lio/bidmachine/protobuf/RequestTokenPayload$Builder;", "requestTokenPayloadBuilder", "build", "(Landroid/content/Context;Lio/bidmachine/protobuf/RequestTokenPayload$Builder;Lio/bidmachine/protobuf/sdk/MaskedSignals$Builder;Lio/bidmachine/internal/k;Lio/bidmachine/internal/j;)V", "Lcom/explorestack/protobuf/adcom/Context$Builder;", "contextBuilder", "(Landroid/content/Context;Lcom/explorestack/protobuf/adcom/Context$Builder;Lio/bidmachine/internal/k;Lio/bidmachine/protobuf/sdk/MaskedSignals$Builder;Lio/bidmachine/internal/j;Lcom/explorestack/protobuf/adcom/ConnectionType;)V", "Lio/bidmachine/DeviceConnectionParams;", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DeviceParams {

    @NotNull
    private final DeviceConnectionParams deviceConnectionParams;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a extends Lambda implements Function0 {
        final /* synthetic */ t a;
        final /* synthetic */ Device.Builder b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(t tVar, Device.Builder builder) {
            super(0);
            this.a = tVar;
            this.b = builder;
        }

        public final void a() {
            String str = (String) this.a.n.a;
            if (str != null) {
                Device.Builder builder = this.b;
                if (!StringsKt.V(str)) {
                    builder.setIfv(str);
                }
                EmptyList emptyList = EmptyList.INSTANCE;
                ArrayList arrayList = new ArrayList();
                for (Object obj : emptyList) {
                    if (obj instanceof vy9) {
                        arrayList.add(obj);
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b extends Lambda implements Function0 {
        final /* synthetic */ t a;
        final /* synthetic */ MaskedSignals.Builder b;
        final /* synthetic */ io.bidmachine.internal.j c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(t tVar, MaskedSignals.Builder builder, io.bidmachine.internal.j jVar) {
            super(0);
            this.a = tVar;
            this.b = builder;
            this.c = jVar;
        }

        public final void a() {
            String str = (String) this.a.n.a;
            if (str != null) {
                MaskedSignals.Builder builder = this.b;
                io.bidmachine.internal.j jVar = this.c;
                if (!StringsKt.V(str)) {
                    builder.setIfv(jr0.Y(jVar.a(tv.S(str))));
                }
                EmptyList emptyList = EmptyList.INSTANCE;
                ArrayList arrayList = new ArrayList();
                for (Object obj : emptyList) {
                    if (obj instanceof vy9) {
                        arrayList.add(obj);
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class c extends Lambda implements Function0 {
        final /* synthetic */ Context a;
        final /* synthetic */ Device.Builder b;
        final /* synthetic */ t c;
        final /* synthetic */ DeviceInfo d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, Device.Builder builder, t tVar, DeviceInfo deviceInfo) {
            super(0);
            this.a = context;
            this.b = builder;
            this.c = tVar;
            this.d = deviceInfo;
        }

        public final void a() {
            String str;
            HashSet hashSetU = x20.u(this.a);
            if (!hashSetU.isEmpty()) {
                this.b.addAllInputlanguage(hashSetU);
            }
            Double dQ = x20.q(this.a);
            if (dQ != null) {
                this.b.setBatterylevel((float) dQ.doubleValue());
            }
            String strT = x20.t(this.a);
            if (strT != null) {
                Device.Builder builder = this.b;
                if (!StringsKt.V(strT)) {
                    builder.setDevicename(strT);
                }
                EmptyList emptyList = EmptyList.INSTANCE;
                ArrayList arrayList = new ArrayList();
                for (Object obj : emptyList) {
                    if (obj instanceof vy9) {
                        arrayList.add(obj);
                    }
                }
            }
            Double dV = x20.v(this.a);
            if (dV != null) {
                this.b.setScreenbright((float) dV.doubleValue());
            }
            this.b.setTime(System.currentTimeMillis());
            this.b.setLastbootup(SystemClock.elapsedRealtime());
            this.b.setLastbootupV2(this.c.g(this.a));
            List listF = this.c.f(this.a);
            if (!listF.isEmpty()) {
                this.b.addAllLastbootupHistory(listF);
            }
            HashSet hashSetA = lo0.a(this.a);
            if (hashSetA != null) {
                if (hashSetA.isEmpty()) {
                    hashSetA = null;
                }
                if (hashSetA != null && (str = (String) CollectionsKt.Q(hashSetA)) != null) {
                    this.b.setHeadsetname(str);
                }
            }
            Long availableDiskSpaceInMB = this.d.getAvailableDiskSpaceInMB();
            if (availableDiskSpaceInMB != null) {
                this.b.setDiskspace(availableDiskSpaceInMB.longValue());
            }
            Long totalDiskSpaceInMB = this.d.getTotalDiskSpaceInMB();
            if (totalDiskSpaceInMB != null) {
                this.b.setTotaldisk(totalDiskSpaceInMB.longValue());
            }
            Long totalMemBytes = this.d.getRam().getTotalMemBytes();
            if (totalMemBytes != null) {
                this.b.setTotalmem(totalMemBytes.longValue());
            }
            Long freeMemBytes = this.d.getRam().getFreeMemBytes();
            if (freeMemBytes != null) {
                this.b.setFreemem(freeMemBytes.longValue());
            }
            String name = this.d.getCpu().getName();
            if (name != null) {
                if (name.length() <= 0) {
                    name = null;
                }
                if (name != null) {
                    this.b.setCpuname(name);
                }
            }
            String vendor = this.d.getCpu().getVendor();
            if (vendor != null) {
                if (vendor.length() <= 0) {
                    vendor = null;
                }
                if (vendor != null) {
                    this.b.setCpuvendor(vendor);
                }
            }
            String name2 = this.d.getGpu().getName();
            if (name2 != null) {
                if (name2.length() <= 0) {
                    name2 = null;
                }
                if (name2 != null) {
                    this.b.setGpuname(name2);
                }
            }
            String vendor2 = this.d.getGpu().getVendor();
            if (vendor2 != null) {
                if (vendor2.length() <= 0) {
                    vendor2 = null;
                }
                if (vendor2 != null) {
                    this.b.setGpuvendor(vendor2);
                }
            }
            String simCarrier = this.d.getSimCarrier();
            if (simCarrier != null) {
                String str2 = simCarrier.length() > 0 ? simCarrier : null;
                if (str2 != null) {
                    this.b.setSimCarrier(StringValue.of(str2));
                }
            }
            Float volumeLevel = this.d.getAudio().getVolumeLevel(this.a);
            if (volumeLevel != null) {
                this.b.setAudioContext(com.explorestack.protobuf.adcom.Context.Device.AudioContext.newBuilder().setVolumelevel(volumeLevel.floatValue()).build());
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class d extends Lambda implements Function0 {
        final /* synthetic */ Context a;
        final /* synthetic */ MaskedSignals.Builder b;
        final /* synthetic */ io.bidmachine.internal.j c;
        final /* synthetic */ t d;
        final /* synthetic */ DeviceInfo e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, MaskedSignals.Builder builder, io.bidmachine.internal.j jVar, t tVar, DeviceInfo deviceInfo) {
            super(0);
            this.a = context;
            this.b = builder;
            this.c = jVar;
            this.d = tVar;
            this.e = deviceInfo;
        }

        public final void a() {
            String str;
            HashSet hashSetU = x20.u(this.a);
            if (!hashSetU.isEmpty()) {
                this.b.setInputlanguage(jr0.Y(this.c.a(tv.T(hashSetU))));
            }
            Double dQ = x20.q(this.a);
            if (dQ != null) {
                this.b.setBatterylevel(jr0.Y(this.c.a(tv.P((float) dQ.doubleValue()))));
            }
            String strT = x20.t(this.a);
            if (strT != null) {
                MaskedSignals.Builder builder = this.b;
                io.bidmachine.internal.j jVar = this.c;
                if (!StringsKt.V(strT)) {
                    builder.setDevicename(jr0.Y(jVar.a(tv.S(strT))));
                }
                EmptyList emptyList = EmptyList.INSTANCE;
                ArrayList arrayList = new ArrayList();
                for (Object obj : emptyList) {
                    if (obj instanceof vy9) {
                        arrayList.add(obj);
                    }
                }
            }
            Double dV = x20.v(this.a);
            if (dV != null) {
                this.b.setScreenbright(jr0.Y(this.c.a(tv.P((float) dV.doubleValue()))));
            }
            this.b.setTime(jr0.Y(this.c.a(tv.R(System.currentTimeMillis()))));
            this.b.setLastbootup(jr0.Y(this.c.a(tv.R(SystemClock.elapsedRealtime()))));
            this.b.setLastbootupV2(jr0.Y(this.c.a(tv.R(this.d.g(this.a)))));
            List listF = this.d.f(this.a);
            if (!listF.isEmpty()) {
                this.b.setLastbootupHistory(jr0.Y(this.c.a(tv.T(listF))));
            }
            HashSet hashSetA = lo0.a(this.a);
            if (hashSetA != null) {
                if (hashSetA.isEmpty()) {
                    hashSetA = null;
                }
                if (hashSetA != null && (str = (String) CollectionsKt.Q(hashSetA)) != null) {
                    this.b.setHeadsetname(jr0.Y(this.c.a(tv.S(str))));
                }
            }
            Long availableDiskSpaceInMB = this.e.getAvailableDiskSpaceInMB();
            if (availableDiskSpaceInMB != null) {
                this.b.setDiskspace(jr0.Y(this.c.a(tv.R(availableDiskSpaceInMB.longValue()))));
            }
            Long totalDiskSpaceInMB = this.e.getTotalDiskSpaceInMB();
            if (totalDiskSpaceInMB != null) {
                this.b.setTotaldisk(jr0.Y(this.c.a(tv.R(totalDiskSpaceInMB.longValue()))));
            }
            Long totalMemBytes = this.e.getRam().getTotalMemBytes();
            if (totalMemBytes != null) {
                this.b.setTotalmem(jr0.Y(this.c.a(tv.R(totalMemBytes.longValue()))));
            }
            Long freeMemBytes = this.e.getRam().getFreeMemBytes();
            if (freeMemBytes != null) {
                this.b.setFreemem(jr0.Y(this.c.a(tv.R(freeMemBytes.longValue()))));
            }
            String name = this.e.getCpu().getName();
            if (name != null) {
                if (name.length() <= 0) {
                    name = null;
                }
                if (name != null) {
                    this.b.setCpuname(jr0.Y(this.c.a(tv.S(name))));
                }
            }
            String vendor = this.e.getCpu().getVendor();
            if (vendor != null) {
                if (vendor.length() <= 0) {
                    vendor = null;
                }
                if (vendor != null) {
                    this.b.setCpuvendor(jr0.Y(this.c.a(tv.S(vendor))));
                }
            }
            String name2 = this.e.getGpu().getName();
            if (name2 != null) {
                if (name2.length() <= 0) {
                    name2 = null;
                }
                if (name2 != null) {
                    this.b.setGpuname(jr0.Y(this.c.a(tv.S(name2))));
                }
            }
            String vendor2 = this.e.getGpu().getVendor();
            if (vendor2 != null) {
                if (vendor2.length() <= 0) {
                    vendor2 = null;
                }
                if (vendor2 != null) {
                    this.b.setGpuvendor(jr0.Y(this.c.a(tv.S(vendor2))));
                }
            }
            String simCarrier = this.e.getSimCarrier();
            if (simCarrier != null) {
                String str2 = simCarrier.length() > 0 ? simCarrier : null;
                if (str2 != null) {
                    this.b.setSimCarrier(jr0.Y(this.c.a(tv.S(str2))));
                }
            }
            Float volumeLevel = this.e.getAudio().getVolumeLevel(this.a);
            if (volumeLevel != null) {
                this.b.setVolumeLevel(jr0.Y(this.c.a(tv.P(volumeLevel.floatValue()))));
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class e extends Lambda implements Function0 {
        final /* synthetic */ com.explorestack.protobuf.adcom.Context.Device.Builder a;
        final /* synthetic */ DeviceInfo b;
        final /* synthetic */ Context c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(com.explorestack.protobuf.adcom.Context.Device.Builder builder, DeviceInfo deviceInfo, Context context) {
            super(0);
            this.a = builder;
            this.b = deviceInfo;
            this.c = context;
        }

        public final void a() {
            this.a.setPxratio(this.b.getScreenDensity());
            this.a.setPpi(this.b.getScreenDpi());
            this.a.setModel(this.b.getModel());
            String hwv = this.b.getHWV();
            if (hwv != null) {
                this.a.setHwv(hwv);
            }
            String userAgent = UserAgentManager.getUserAgent(this.c);
            if (userAgent != null) {
                com.explorestack.protobuf.adcom.Context.Device.Builder builder = this.a;
                if (!StringsKt.V(userAgent)) {
                    builder.setUa(userAgent);
                }
                EmptyList emptyList = EmptyList.INSTANCE;
                ArrayList arrayList = new ArrayList();
                for (Object obj : emptyList) {
                    if (obj instanceof vy9) {
                        arrayList.add(obj);
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class f extends Lambda implements Function0 {
        final /* synthetic */ MaskedSignals.Builder a;
        final /* synthetic */ io.bidmachine.internal.j b;
        final /* synthetic */ DeviceInfo c;
        final /* synthetic */ Context d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(MaskedSignals.Builder builder, io.bidmachine.internal.j jVar, DeviceInfo deviceInfo, Context context) {
            super(0);
            this.a = builder;
            this.b = jVar;
            this.c = deviceInfo;
            this.d = context;
        }

        public final void a() {
            this.a.setPxratio(jr0.Y(this.b.a(tv.P(this.c.getScreenDensity()))));
            this.a.setPpi(jr0.Y(this.b.a(tv.Q(this.c.getScreenDpi()))));
            this.a.setModel(jr0.Y(this.b.a(tv.S(this.c.getModel()))));
            String hwv = this.c.getHWV();
            if (hwv != null) {
                this.a.setHwv(jr0.Y(this.b.a(tv.S(hwv))));
            }
            String userAgent = UserAgentManager.getUserAgent(this.d);
            if (userAgent != null) {
                MaskedSignals.Builder builder = this.a;
                io.bidmachine.internal.j jVar = this.b;
                if (!StringsKt.V(userAgent)) {
                    builder.setUa(jr0.Y(jVar.a(tv.S(userAgent))));
                }
                EmptyList emptyList = EmptyList.INSTANCE;
                ArrayList arrayList = new ArrayList();
                for (Object obj : emptyList) {
                    if (obj instanceof vy9) {
                        arrayList.add(obj);
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class g extends Lambda implements Function0 {
        final /* synthetic */ com.explorestack.protobuf.adcom.Context.Device.Builder a;
        final /* synthetic */ Context b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(com.explorestack.protobuf.adcom.Context.Device.Builder builder, Context context) {
            super(0);
            this.a = builder;
            this.b = context;
        }

        public final void a() {
            this.a.setIfa(ih.a(this.b));
            com.explorestack.protobuf.adcom.Context.Device.Builder builder = this.a;
            AdvertisingDataManager$AdvertisingData advertisingDataManager$AdvertisingData = ih.d;
            builder.setLmt(advertisingDataManager$AdvertisingData != null && advertisingDataManager$AdvertisingData.isLimitAdTrackingEnabled());
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class h extends Lambda implements Function0 {
        final /* synthetic */ com.explorestack.protobuf.adcom.Context.Device.Builder a;
        final /* synthetic */ MaskedSignals.Builder b;
        final /* synthetic */ io.bidmachine.internal.j c;
        final /* synthetic */ Context d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(com.explorestack.protobuf.adcom.Context.Device.Builder builder, MaskedSignals.Builder builder2, io.bidmachine.internal.j jVar, Context context) {
            super(0);
            this.a = builder;
            this.b = builder2;
            this.c = jVar;
            this.d = context;
        }

        public final void a() {
            this.a.setIfa("00000000-0000-0000-0000-000000000000");
            MaskedSignals.Builder builder = this.b;
            io.bidmachine.internal.j jVar = this.c;
            String strA = ih.a(this.d);
            strA.getClass();
            builder.setIfa(jr0.Y(jVar.a(tv.S(strA))));
            MaskedSignals.Builder builder2 = this.b;
            io.bidmachine.internal.j jVar2 = this.c;
            AdvertisingDataManager$AdvertisingData advertisingDataManager$AdvertisingData = ih.d;
            builder2.setLmt(jr0.Y(jVar2.a(tv.Q((advertisingDataManager$AdvertisingData == null || !advertisingDataManager$AdvertisingData.isLimitAdTrackingEnabled()) ? 0 : 1))));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class i extends Lambda implements Function0 {
        final /* synthetic */ com.explorestack.protobuf.adcom.Context.Device.Builder a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(com.explorestack.protobuf.adcom.Context.Device.Builder builder) {
            super(0);
            this.a = builder;
        }

        public final void a() {
            this.a.setIfa("00000000-0000-0000-0000-000000000000");
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class j extends Lambda implements Function0 {
        final /* synthetic */ DeviceInfo a;
        final /* synthetic */ com.explorestack.protobuf.adcom.Context.Device.Builder b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(DeviceInfo deviceInfo, com.explorestack.protobuf.adcom.Context.Device.Builder builder) {
            super(0);
            this.a = deviceInfo;
            this.b = builder;
        }

        public final void a() {
            String phoneMCCMNC = this.a.getPhoneMCCMNC();
            if (phoneMCCMNC != null) {
                com.explorestack.protobuf.adcom.Context.Device.Builder builder = this.b;
                if (!StringsKt.V(phoneMCCMNC)) {
                    builder.setMccmnc(phoneMCCMNC);
                }
                EmptyList emptyList = EmptyList.INSTANCE;
                ArrayList arrayList = new ArrayList();
                for (Object obj : emptyList) {
                    if (obj instanceof vy9) {
                        arrayList.add(obj);
                    }
                }
            }
            String phoneCarrier = this.a.getPhoneCarrier();
            if (phoneCarrier != null) {
                com.explorestack.protobuf.adcom.Context.Device.Builder builder2 = this.b;
                if (!StringsKt.V(phoneCarrier)) {
                    builder2.setCarrier(phoneCarrier);
                }
                EmptyList emptyList2 = EmptyList.INSTANCE;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : emptyList2) {
                    if (obj2 instanceof vy9) {
                        arrayList2.add(obj2);
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class k extends Lambda implements Function0 {
        final /* synthetic */ DeviceInfo a;
        final /* synthetic */ MaskedSignals.Builder b;
        final /* synthetic */ io.bidmachine.internal.j c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(DeviceInfo deviceInfo, MaskedSignals.Builder builder, io.bidmachine.internal.j jVar) {
            super(0);
            this.a = deviceInfo;
            this.b = builder;
            this.c = jVar;
        }

        public final void a() {
            String phoneMCCMNC = this.a.getPhoneMCCMNC();
            if (phoneMCCMNC != null) {
                MaskedSignals.Builder builder = this.b;
                io.bidmachine.internal.j jVar = this.c;
                if (!StringsKt.V(phoneMCCMNC)) {
                    builder.setMccmnc(jr0.Y(jVar.a(tv.S(phoneMCCMNC))));
                }
                EmptyList emptyList = EmptyList.INSTANCE;
                ArrayList arrayList = new ArrayList();
                for (Object obj : emptyList) {
                    if (obj instanceof vy9) {
                        arrayList.add(obj);
                    }
                }
            }
            String phoneCarrier = this.a.getPhoneCarrier();
            if (phoneCarrier != null) {
                MaskedSignals.Builder builder2 = this.b;
                io.bidmachine.internal.j jVar2 = this.c;
                if (!StringsKt.V(phoneCarrier)) {
                    builder2.setCarrier(jr0.Y(jVar2.a(tv.S(phoneCarrier))));
                }
                EmptyList emptyList2 = EmptyList.INSTANCE;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : emptyList2) {
                    if (obj2 instanceof vy9) {
                        arrayList2.add(obj2);
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class l extends Lambda implements Function0 {
        final /* synthetic */ Context a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Context context) {
            super(0);
            this.a = context;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Location invoke() {
            Boolean boolValueOf;
            LocationManager locationManager;
            Context context = this.a;
            context.getClass();
            try {
                boolValueOf = Boolean.valueOf(context.checkPermission("android.permission.ACCESS_COARSE_LOCATION", Process.myPid(), Process.myUid()) == 0);
            } catch (Throwable unused) {
                boolValueOf = null;
            }
            try {
                if (!Intrinsics.b(boolValueOf, Boolean.TRUE)) {
                    return null;
                }
                try {
                    Object systemService = context.getSystemService(RequestParameters.SUBRESOURCE_LOCATION);
                    if (!(systemService instanceof LocationManager)) {
                        systemService = null;
                    }
                    locationManager = (LocationManager) systemService;
                } catch (Throwable unused2) {
                    locationManager = null;
                }
                if (locationManager == null) {
                    return null;
                }
                String bestProvider = Build.VERSION.SDK_INT >= 34 ? "fused" : locationManager.getBestProvider(new Criteria(), false);
                if (bestProvider == null) {
                    return null;
                }
                Location lastKnownLocation = locationManager.getLastKnownLocation(bestProvider);
                if (lastKnownLocation == null) {
                    List<String> allProviders = locationManager.getAllProviders();
                    allProviders.getClass();
                    if (allProviders.size() <= 1) {
                        return null;
                    }
                    for (String str : allProviders) {
                        if (str == null || str.equals(bestProvider) || (lastKnownLocation = locationManager.getLastKnownLocation(str)) == null) {
                        }
                    }
                    return null;
                }
                return lastKnownLocation;
            } catch (Exception unused3) {
                return null;
            }
        }
    }

    public DeviceParams(@NotNull DeviceConnectionParams deviceConnectionParams) {
        deviceConnectionParams.getClass();
        this.deviceConnectionParams = deviceConnectionParams;
    }

    private final Device.Builder createDeviceBuilder(Context context, MaskedSignals.Builder maskedSignalsBuilder, io.bidmachine.internal.k privacyGroupRestrictions, io.bidmachine.internal.j privacyDataMasker) {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            Device.Builder builderNewBuilder = Device.newBuilder();
            builderNewBuilder.getClass();
            fillDeviceBuilder(context, builderNewBuilder, maskedSignalsBuilder, privacyGroupRestrictions, privacyDataMasker);
            objH = Result.m806constructorimpl(builderNewBuilder);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        return (Device.Builder) objH;
    }

    private final com.explorestack.protobuf.adcom.Context.Device.Builder createDeviceContextBuilder(Context context, MaskedSignals.Builder maskedSignalsBuilder, io.bidmachine.internal.k privacyGroupRestrictions, io.bidmachine.internal.j privacyDataMasker, ConnectionType connectionType) {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            com.explorestack.protobuf.adcom.Context.Device.Builder builderNewBuilder = com.explorestack.protobuf.adcom.Context.Device.newBuilder();
            builderNewBuilder.getClass();
            fillDeviceContextBuilder(context, builderNewBuilder, maskedSignalsBuilder, privacyGroupRestrictions, privacyDataMasker, connectionType);
            objH = Result.m806constructorimpl(builderNewBuilder);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        return (com.explorestack.protobuf.adcom.Context.Device.Builder) objH;
    }

    private final void fillDeviceBuilder(Context context, Device.Builder builder, MaskedSignals.Builder maskedSignalsBuilder, io.bidmachine.internal.k privacyGroupRestrictions, io.bidmachine.internal.j privacyDataMasker) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        t tVarC = t.c();
        DeviceInfo deviceInfoObtain = DeviceInfo.INSTANCE.obtain(context);
        deviceInfoObtain.updateHwInfo(context);
        builder.setBmIfv(tVarC.e(context));
        io.bidmachine.internal.k.b(privacyGroupRestrictions, new a(tVarC, builder), new b(tVarC, maskedSignalsBuilder, privacyDataMasker));
        privacyGroupRestrictions.e(new c(context, builder, tVarC, deviceInfoObtain), new d(context, maskedSignalsBuilder, privacyDataMasker, tVarC, deviceInfoObtain));
        try {
            Intent intentK = x20.K(context, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentK != null) {
                int intExtra = intentK.getIntExtra("plugged", -1);
                boolValueOf = Boolean.valueOf(intExtra == 1 || intExtra == 2 || intExtra == 4);
            } else {
                boolValueOf = null;
            }
        } catch (Exception unused) {
        }
        if (boolValueOf != null) {
            builder.setCharging(boolValueOf.booleanValue());
        }
        int[] iArr = lo0.a;
        if (rya.j(context, "android.permission.BLUETOOTH")) {
            try {
                BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                boolValueOf2 = Boolean.valueOf((defaultAdapter != null ? defaultAdapter.getProfileConnectionState(1) : -1) == 2);
            } catch (Exception unused2) {
                boolValueOf2 = null;
            }
        } else {
            boolValueOf2 = null;
        }
        if (boolValueOf2 != null) {
            builder.setHeadset(boolValueOf2.booleanValue());
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        Boolean boolValueOf5 = powerManager != null ? Boolean.valueOf(powerManager.isPowerSaveMode()) : null;
        if (boolValueOf5 != null) {
            builder.setBatterysaver(boolValueOf5.booleanValue());
        }
        builder.setDarkmode((context.getResources().getConfiguration().uiMode & 48) == 32);
        try {
            boolValueOf3 = Boolean.valueOf(Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on") != 0);
        } catch (Exception unused3) {
            boolValueOf3 = null;
        }
        if (boolValueOf3 != null) {
            builder.setAirplane(boolValueOf3.booleanValue());
        }
        try {
            boolValueOf4 = Boolean.valueOf(Settings.Global.getInt(context.getContentResolver(), "zen_mode") != 0);
        } catch (Exception unused4) {
            boolValueOf4 = null;
        }
        if (boolValueOf4 != null) {
            builder.setDnd(boolValueOf4.booleanValue());
        }
        ConnectionType connectionTypeR = x20.r(context);
        connectionTypeR.getClass();
        this.deviceConnectionParams.build(context, builder, connectionTypeR);
        builder.setApilevel(Build.VERSION.SDK_INT);
        String id = TimeZone.getDefault().getID();
        if (id != null) {
            String str = id.length() > 0 ? id : null;
            if (str != null) {
                builder.setTimezone(str);
            }
        }
        builder.setJailbreak(deviceInfoObtain.isDeviceRooted());
        Boolean boolIsRingMuted = deviceInfoObtain.getAudio().isRingMuted(context);
        if (boolIsRingMuted != null) {
            builder.setRingmute(boolIsRingMuted.booleanValue());
        }
        String simCountry = deviceInfoObtain.getSimCountry();
        if (simCountry != null) {
            if (!StringsKt.V(simCountry)) {
                builder.setSimCountry(StringValue.of(simCountry));
            }
            EmptyList emptyList = EmptyList.INSTANCE;
            ArrayList arrayList = new ArrayList();
            for (Object obj : emptyList) {
                if (obj instanceof vy9) {
                    arrayList.add(obj);
                }
            }
        }
        Boolean boolIsNetworkInRoaming = deviceInfoObtain.isNetworkInRoaming();
        if (boolIsNetworkInRoaming != null) {
            builder.setNetworkRoaming(BoolValue.of(boolIsNetworkInRoaming.booleanValue()));
        }
    }

    private final void fillDeviceContextBuilder(Context context, com.explorestack.protobuf.adcom.Context.Device.Builder builder, MaskedSignals.Builder maskedSignalsBuilder, io.bidmachine.internal.k privacyGroupRestrictions, io.bidmachine.internal.j privacyDataMasker, ConnectionType connectionType) {
        DeviceInfo deviceInfoObtain = DeviceInfo.INSTANCE.obtain(context);
        builder.setType(DeviceInfoKt.toProtobufDeviceType(deviceInfoObtain.getDeviceType()));
        builder.setOs(OS.OS_ANDROID);
        builder.setOsv(Build.VERSION.RELEASE);
        builder.setMake(Build.MANUFACTURER);
        String language = Locale.getDefault().getLanguage();
        if (language != null && !StringsKt.V(language)) {
            builder.setLang(language);
        }
        EmptyList emptyList = EmptyList.INSTANCE;
        ArrayList arrayList = new ArrayList();
        for (Object obj : emptyList) {
            if (obj instanceof vy9) {
                arrayList.add(obj);
            }
        }
        if (connectionType == null) {
            connectionType = x20.r(context);
            connectionType.getClass();
        }
        builder.setContype(connectionType);
        this.deviceConnectionParams.build(context, builder, connectionType);
        Size sizeI = ci2.i(context);
        builder.setW(sizeI.getWidth());
        builder.setH(sizeI.getHeight());
        privacyGroupRestrictions.e(new e(builder, deviceInfoObtain, context), new f(maskedSignalsBuilder, privacyDataMasker, deviceInfoObtain, context));
        io.bidmachine.internal.k.a(privacyGroupRestrictions.a, new g(builder, context), new h(builder, maskedSignalsBuilder, privacyDataMasker, context), new i(builder));
        privacyGroupRestrictions.f(new j(deviceInfoObtain, builder), new k(deviceInfoObtain, maskedSignalsBuilder, privacyDataMasker));
        builder.setGeo(io.bidmachine.internal.b.a(maskedSignalsBuilder, privacyGroupRestrictions, privacyDataMasker, new l(context)).build());
    }

    public final void build(@NotNull Context context, @NotNull com.explorestack.protobuf.adcom.Context.Builder contextBuilder, @NotNull io.bidmachine.internal.k privacyGroupRestrictions, @NotNull MaskedSignals.Builder maskedSignalsBuilder, @NotNull io.bidmachine.internal.j privacyDataMasker, @Nullable ConnectionType connectionType) {
        Device deviceBuild;
        Any anyPack;
        context.getClass();
        contextBuilder.getClass();
        privacyGroupRestrictions.getClass();
        maskedSignalsBuilder.getClass();
        privacyDataMasker.getClass();
        com.explorestack.protobuf.adcom.Context.Device.Builder builderCreateDeviceContextBuilder = createDeviceContextBuilder(context, maskedSignalsBuilder, privacyGroupRestrictions, privacyDataMasker, connectionType);
        if (builderCreateDeviceContextBuilder == null) {
            return;
        }
        Device.Builder builderCreateDeviceBuilder = createDeviceBuilder(context, maskedSignalsBuilder, privacyGroupRestrictions, privacyDataMasker);
        if (builderCreateDeviceBuilder != null && (deviceBuild = builderCreateDeviceBuilder.build()) != null && (anyPack = Any.pack(deviceBuild)) != null) {
            builderCreateDeviceContextBuilder.addExtProto(anyPack);
        }
        contextBuilder.setDevice(builderCreateDeviceContextBuilder.build());
    }

    public final void build(@NotNull Context context, @NotNull RequestTokenPayload.Builder requestTokenPayloadBuilder, @NotNull MaskedSignals.Builder maskedSignalsBuilder, @NotNull io.bidmachine.internal.k privacyGroupRestrictions, @NotNull io.bidmachine.internal.j privacyDataMasker) {
        context.getClass();
        requestTokenPayloadBuilder.getClass();
        maskedSignalsBuilder.getClass();
        privacyGroupRestrictions.getClass();
        privacyDataMasker.getClass();
        Device.Builder builderCreateDeviceBuilder = createDeviceBuilder(context, maskedSignalsBuilder, privacyGroupRestrictions, privacyDataMasker);
        if (builderCreateDeviceBuilder != null) {
            requestTokenPayloadBuilder.setDeviceData(builderCreateDeviceBuilder);
        }
    }
}
