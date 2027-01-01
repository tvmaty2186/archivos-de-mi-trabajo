package com.google.ads.interactivemedia.v3.impl.data;

import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_InstrumentationData extends InstrumentationData {

    @Nullable
    private final AdErrorEvent adErrorEvent;

    @Nullable
    private final String androidDeviceInfoProtoBase64String;

    @Nullable
    private final InstrumentationData.Component component;

    @Nullable
    private final String latencyMeasurementProtoBase64String;

    @Nullable
    private final LoggableException loggableException;

    @Nullable
    private final InstrumentationData.Method method;
    private final long timestamp;

    public AutoValue_InstrumentationData(long j, @Nullable InstrumentationData.Component component, @Nullable InstrumentationData.Method method, @Nullable AdErrorEvent adErrorEvent, @Nullable LoggableException loggableException, @Nullable String str, @Nullable String str2) {
        this.timestamp = j;
        this.component = component;
        this.method = method;
        this.adErrorEvent = adErrorEvent;
        this.loggableException = loggableException;
        this.latencyMeasurementProtoBase64String = str;
        this.androidDeviceInfoProtoBase64String = str2;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.InstrumentationData
    @Nullable
    public AdErrorEvent adErrorEvent() {
        return this.adErrorEvent;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.InstrumentationData
    @Nullable
    public String androidDeviceInfoProtoBase64String() {
        return this.androidDeviceInfoProtoBase64String;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.InstrumentationData
    @Nullable
    public InstrumentationData.Component component() {
        return this.component;
    }

    public boolean equals(Object obj) {
        InstrumentationData.Component component;
        InstrumentationData.Method method;
        AdErrorEvent adErrorEvent;
        LoggableException loggableException;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof InstrumentationData) {
            InstrumentationData instrumentationData = (InstrumentationData) obj;
            if (this.timestamp == instrumentationData.timestamp() && ((component = this.component) != null ? component.equals(instrumentationData.component()) : instrumentationData.component() == null) && ((method = this.method) != null ? method.equals(instrumentationData.method()) : instrumentationData.method() == null) && ((adErrorEvent = this.adErrorEvent) != null ? adErrorEvent.equals(instrumentationData.adErrorEvent()) : instrumentationData.adErrorEvent() == null) && ((loggableException = this.loggableException) != null ? loggableException.equals(instrumentationData.loggableException()) : instrumentationData.loggableException() == null) && ((str = this.latencyMeasurementProtoBase64String) != null ? str.equals(instrumentationData.latencyMeasurementProtoBase64String()) : instrumentationData.latencyMeasurementProtoBase64String() == null) && ((str2 = this.androidDeviceInfoProtoBase64String) != null ? str2.equals(instrumentationData.androidDeviceInfoProtoBase64String()) : instrumentationData.androidDeviceInfoProtoBase64String() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        InstrumentationData.Component component = this.component;
        int iHashCode = component == null ? 0 : component.hashCode();
        long j = this.timestamp;
        InstrumentationData.Method method = this.method;
        int iHashCode2 = method == null ? 0 : method.hashCode();
        int i2 = iHashCode ^ ((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003);
        AdErrorEvent adErrorEvent = this.adErrorEvent;
        int iHashCode3 = ((((i2 * 1000003) ^ iHashCode2) * 1000003) ^ (adErrorEvent == null ? 0 : adErrorEvent.hashCode())) * 1000003;
        LoggableException loggableException = this.loggableException;
        int iHashCode4 = (iHashCode3 ^ (loggableException == null ? 0 : loggableException.hashCode())) * 1000003;
        String str = this.latencyMeasurementProtoBase64String;
        int iHashCode5 = (iHashCode4 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.androidDeviceInfoProtoBase64String;
        return iHashCode5 ^ (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.InstrumentationData
    @Nullable
    public String latencyMeasurementProtoBase64String() {
        return this.latencyMeasurementProtoBase64String;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.InstrumentationData
    @Nullable
    public LoggableException loggableException() {
        return this.loggableException;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.InstrumentationData
    @Nullable
    public InstrumentationData.Method method() {
        return this.method;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.InstrumentationData
    public long timestamp() {
        return this.timestamp;
    }

    public String toString() {
        LoggableException loggableException = this.loggableException;
        AdErrorEvent adErrorEvent = this.adErrorEvent;
        InstrumentationData.Method method = this.method;
        String strValueOf = String.valueOf(this.component);
        String strValueOf2 = String.valueOf(method);
        String strValueOf3 = String.valueOf(adErrorEvent);
        String strValueOf4 = String.valueOf(loggableException);
        long j = this.timestamp;
        int length = String.valueOf(j).length();
        int length2 = strValueOf.length();
        int length3 = strValueOf2.length();
        int length4 = strValueOf3.length();
        int length5 = strValueOf4.length();
        String str = this.latencyMeasurementProtoBase64String;
        int length6 = String.valueOf(str).length();
        String str2 = this.androidDeviceInfoProtoBase64String;
        StringBuilder sb = new StringBuilder(length + 42 + length2 + 9 + length3 + 15 + length4 + 20 + length5 + 38 + length6 + 37 + String.valueOf(str2).length() + 1);
        ij6.y(sb, j, "InstrumentationData{timestamp=", ", component=");
        dv9.x(sb, strValueOf, ", method=", strValueOf2, ", adErrorEvent=");
        dv9.x(sb, strValueOf3, ", loggableException=", strValueOf4, ", latencyMeasurementProtoBase64String=");
        return v10.j(sb, str, ", androidDeviceInfoProtoBase64String=", str2, "}");
    }
}
