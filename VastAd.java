package io.bidmachine.iab.vast.processor;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.a0b;
import defpackage.sya;
import defpackage.wca;
import defpackage.yza;
import io.bidmachine.iab.vast.TrackingEvent;
import io.bidmachine.iab.vast.tags.AdVerificationsExtensionTag;
import io.bidmachine.iab.vast.tags.AppodealExtensionTag;
import io.bidmachine.iab.vast.tags.CompanionTag;
import io.bidmachine.iab.vast.tags.LinearCreativeTag;
import io.bidmachine.iab.vast.tags.MediaFileTag;
import io.bidmachine.iab.vast.tags.VideoClicksTag;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class VastAd implements Parcelable {
    public static final Parcelable.Creator<VastAd> CREATOR = new wca(3);
    private final LinearCreativeTag a;
    private final MediaFileTag b;
    private yza c;
    private ArrayList d;
    private ArrayList e;
    private ArrayList f;
    private ArrayList g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList f3177h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private EnumMap f3178i;
    private AppodealExtensionTag j;
    private List k = new ArrayList();

    public VastAd(Parcel parcel) {
        this.a = (LinearCreativeTag) parcel.readSerializable();
        this.b = (MediaFileTag) parcel.readSerializable();
        this.d = (ArrayList) parcel.readSerializable();
        this.e = parcel.createStringArrayList();
        this.f = parcel.createStringArrayList();
        this.g = parcel.createStringArrayList();
        this.f3177h = parcel.createStringArrayList();
        this.f3178i = (EnumMap) parcel.readSerializable();
        this.j = (AppodealExtensionTag) parcel.readSerializable();
        parcel.readList(this.k, AdVerificationsExtensionTag.class.getClassLoader());
    }

    public final void a(AppodealExtensionTag appodealExtensionTag) {
        this.j = appodealExtensionTag;
    }

    public final void c(ArrayList arrayList) {
        this.g = arrayList;
    }

    public final void d(EnumMap enumMap) {
        this.f3178i = enumMap;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final void e(ArrayList arrayList) {
        this.d = arrayList;
    }

    public final void f(ArrayList arrayList) {
        this.f = arrayList;
    }

    public final void g(ArrayList arrayList) {
        this.e = arrayList;
    }

    @Nullable
    public String getAdParameters() {
        return this.a.getAdParameters();
    }

    @NonNull
    public List<AdVerificationsExtensionTag> getAdVerificationsExtensionList() {
        return this.k;
    }

    @Nullable
    public AppodealExtensionTag getAppodealExtension() {
        return this.j;
    }

    @Nullable
    public CompanionTag getBanner(@NonNull Context context) {
        ArrayList arrayList = this.d;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = this.d;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                CompanionTag companionTag = (CompanionTag) obj;
                int width = companionTag.getWidth();
                int height = companionTag.getHeight();
                if (width > -1 && height > -1 && ((sya.f(context) && width == 728 && height == 90) || (!sya.f(context) && width == 320 && height == 50))) {
                    return companionTag;
                }
            }
        }
        return null;
    }

    @Nullable
    public String getClickThroughUrl() {
        VideoClicksTag videoClicksTag = this.a.getVideoClicksTag();
        if (videoClicksTag != null) {
            return videoClicksTag.getClickThroughUrl();
        }
        return null;
    }

    @Nullable
    public List<String> getClickTrackingUrlList() {
        return this.g;
    }

    @Nullable
    public CompanionTag getCompanion(int i2, int i3) {
        ArrayList arrayList = this.d;
        if (arrayList != null && !arrayList.isEmpty()) {
            HashMap map = new HashMap();
            ArrayList arrayList2 = this.d;
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                CompanionTag companionTag = (CompanionTag) obj;
                int width = companionTag.getWidth();
                int height = companionTag.getHeight();
                if (width > -1 && height > -1) {
                    float fMax = Math.max(width, height) / Math.min(width, height);
                    if (Math.min(width, height) >= 250 && fMax <= 2.5d && companionTag.hasCreative()) {
                        map.put(Float.valueOf(width / height), companionTag);
                    }
                }
            }
            if (!map.isEmpty()) {
                float f = i2 / i3;
                Set setKeySet = map.keySet();
                float fFloatValue = ((Float) setKeySet.iterator().next()).floatValue();
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    float fFloatValue2 = ((Float) it.next()).floatValue();
                    if (Math.abs(fFloatValue - f) > Math.abs(fFloatValue2 - f)) {
                        fFloatValue = fFloatValue2;
                    }
                }
                return (CompanionTag) map.get(Float.valueOf(fFloatValue));
            }
            yza yzaVar = this.c;
            if (yzaVar != null) {
                yzaVar.i(a0b.k);
            }
        }
        return null;
    }

    @Nullable
    public Float getDurationSec() {
        return this.a.getDurationSec();
    }

    @Nullable
    public List<String> getErrorUrlList() {
        return this.f;
    }

    @Nullable
    public List<String> getImpressionUrlList() {
        return this.e;
    }

    @NonNull
    public MediaFileTag getPickedMediaFileTag() {
        return this.b;
    }

    public int getSkipOffsetSec() {
        return this.a.getSkipOffsetSec();
    }

    @Nullable
    public Map<TrackingEvent, List<String>> getTrackingEventListMap() {
        return this.f3178i;
    }

    @Nullable
    public ArrayList<String> getWrapperCompanionClickTrackingUrlList() {
        return this.f3177h;
    }

    public void setAdVerificationsExtensionList(@NonNull List<AdVerificationsExtensionTag> list) {
        this.k = list;
    }

    public void setVastRequest(@Nullable yza yzaVar) {
        this.c = yzaVar;
    }

    public void setWrapperCompanionClickTrackingUrlList(@Nullable ArrayList<String> arrayList) {
        this.f3177h = arrayList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeSerializable(this.a);
        parcel.writeSerializable(this.b);
        parcel.writeSerializable(this.d);
        parcel.writeStringList(this.e);
        parcel.writeStringList(this.f);
        parcel.writeStringList(this.g);
        parcel.writeStringList(this.f3177h);
        parcel.writeSerializable(this.f3178i);
        parcel.writeSerializable(this.j);
        parcel.writeList(this.k);
    }

    public VastAd(LinearCreativeTag linearCreativeTag, MediaFileTag mediaFileTag) {
        this.a = linearCreativeTag;
        this.b = mediaFileTag;
    }
}
