package io.bidmachine;

import android.location.Location;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.appsflyer.AdRevenueScheme;
import com.cicada.player.utils.webVtt.VttCssStyle;
import defpackage.jl5;
import defpackage.oz;
import defpackage.sv8;
import io.bidmachine.utils.Gender;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\"\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001]B\u0007¢\u0006\u0004\b\u0003\u0010\u0004B\u001f\b\u0010\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0003\u0010\tJ\u0019\u0010\f\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0018\u001a\u00020\u00002\u0016\u0010\u0017\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\n0\u0016\"\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001f\u0010\rJ\u0019\u0010!\u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b!\u0010\rJ\u0019\u0010#\u001a\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b#\u0010\rJ\u0019\u0010%\u001a\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b%\u0010\rJ\u0019\u0010'\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b'\u0010\rJ'\u0010)\u001a\u00020\u00002\u0016\u0010(\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\n0\u0016\"\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b)\u0010\u0019J\u0019\u0010+\u001a\u00020\u00002\b\u0010*\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b+\u0010\rJ\u0019\u0010.\u001a\u00020\u00002\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u001f\u00103\u001a\u00020\u00002\u000e\u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u000100H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00002\u0006\u00105\u001a\u00020\nH\u0016¢\u0006\u0004\b6\u0010\rJ\u0017\u00108\u001a\u00020\u00002\u0006\u00107\u001a\u00020\nH\u0016¢\u0006\u0004\b8\u0010\rJ\u0017\u0010:\u001a\u00020\u00002\u0006\u00109\u001a\u00020\nH\u0016¢\u0006\u0004\b:\u0010\rJ\u0017\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u00020\u0000H\u0016¢\u0006\u0004\b=\u0010>J\u0011\u0010A\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b?\u0010@J\u000f\u0010D\u001a\u00020\u0005H\u0000¢\u0006\u0004\bB\u0010CJ\u000f\u0010E\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\bI\u0010JJ\u0015\u0010K\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u000100¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bO\u0010FJ\u000f\u0010P\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bP\u0010FJ\u000f\u0010Q\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bQ\u0010FJ\u000f\u0010R\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bR\u0010FJ\u000f\u0010S\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bS\u0010FJ\u0015\u0010T\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0016¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bV\u0010FJ\u000f\u0010W\u001a\u0004\u0018\u00010,¢\u0006\u0004\bW\u0010XJ\u0015\u0010Y\u001a\n\u0012\u0004\u0012\u000201\u0018\u000100¢\u0006\u0004\bY\u0010LJ\u000f\u0010Z\u001a\u00020\u0007H\u0002¢\u0006\u0004\bZ\u0010@R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010[R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\\¨\u0006^"}, d2 = {"Lio/bidmachine/TargetingParams;", "Lsv8;", "", "<init>", "()V", "Lio/bidmachine/TargetingParams$Data;", "data", "Lio/bidmachine/BlockedParams;", "blockedParams", "(Lio/bidmachine/TargetingParams$Data;Lio/bidmachine/BlockedParams;)V", "", "userId", "setUserId", "(Ljava/lang/String;)Lio/bidmachine/TargetingParams;", "Lio/bidmachine/utils/Gender;", "gender", "setGender", "(Lio/bidmachine/utils/Gender;)Lio/bidmachine/TargetingParams;", "", "birthdayYear", "setBirthdayYear", "(Ljava/lang/Integer;)Lio/bidmachine/TargetingParams;", "", "keywords", "setKeywords", "([Ljava/lang/String;)Lio/bidmachine/TargetingParams;", "Landroid/location/Location;", RequestParameters.SUBRESOURCE_LOCATION, "setDeviceLocation", "(Landroid/location/Location;)Lio/bidmachine/TargetingParams;", AdRevenueScheme.COUNTRY, "setCountry", "city", "setCity", "zip", "setZip", "url", "setStoreUrl", "storeCategory", "setStoreCategory", "storeSubCategories", "setStoreSubCategories", "framework", "setFramework", "", "paid", "setPaid", "(Ljava/lang/Boolean;)Lio/bidmachine/TargetingParams;", "", "Lio/bidmachine/ExternalUserId;", "externalUserIdList", "setExternalUserIds", "(Ljava/util/List;)Lio/bidmachine/TargetingParams;", "bundleOrPackage", "addBlockedApplication", "category", "addBlockedAdvertiserIABCategory", "domain", "addBlockedAdvertiserDomain", "instance", "", "merge", "(Lio/bidmachine/TargetingParams;)V", "getBlockedParams$bidmachine_android_sdk_ba_3_8_0", "()Lio/bidmachine/BlockedParams;", "getBlockedParams", "getData$bidmachine_android_sdk_ba_3_8_0", "()Lio/bidmachine/TargetingParams$Data;", "getData", "getUserId", "()Ljava/lang/String;", "getGender", "()Lio/bidmachine/utils/Gender;", "getBirthdayYear", "()Ljava/lang/Integer;", "getKeywords", "()Ljava/util/List;", "getDeviceLocation", "()Landroid/location/Location;", "getCountry", "getCity", "getZip", "getStoreUrl", "getStoreCategory", "getStoreSubCategories", "()[Ljava/lang/String;", "getFramework", "getPaid", "()Ljava/lang/Boolean;", "getExternalUserIdList", "prepareBlockParams", "Lio/bidmachine/TargetingParams$Data;", "Lio/bidmachine/BlockedParams;", "Data", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TargetingParams extends sv8 {

    @Nullable
    private BlockedParams blockedParams;

    @NotNull
    private Data data;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b+\b\u0080\b\u0018\u00002\u00020\u0001B¿\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\t¢\u0006\u0002\u0010\u0017J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010%J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\tHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÈ\u0001\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020\u00142\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020\u0007HÖ\u0001J\t\u0010@\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u0010&\u001a\u0004\b\u0013\u0010%R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b)\u0010!R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001cR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001c¨\u0006A"}, d2 = {"Lio/bidmachine/TargetingParams$Data;", "", "userId", "", "gender", "Lio/bidmachine/utils/Gender;", "birthdayYear", "", "keywords", "", "deviceLocation", "Landroid/location/Location;", AdRevenueScheme.COUNTRY, "city", "zip", "storeUrl", "storeCategory", "storeSubCategories", "framework", "isPaid", "", "externalUserIdList", "Lio/bidmachine/ExternalUserId;", "(Ljava/lang/String;Lio/bidmachine/utils/Gender;Ljava/lang/Integer;Ljava/util/List;Landroid/location/Location;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)V", "getBirthdayYear", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCity", "()Ljava/lang/String;", "getCountry", "getDeviceLocation", "()Landroid/location/Location;", "getExternalUserIdList", "()Ljava/util/List;", "getFramework", "getGender", "()Lio/bidmachine/utils/Gender;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getKeywords", "getStoreCategory", "getStoreSubCategories", "getStoreUrl", "getUserId", "getZip", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Lio/bidmachine/utils/Gender;Ljava/lang/Integer;Ljava/util/List;Landroid/location/Location;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)Lio/bidmachine/TargetingParams$Data;", "equals", "other", "hashCode", "toString", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Data {

        @Nullable
        private final Integer birthdayYear;

        @Nullable
        private final String city;

        @Nullable
        private final String country;

        @Nullable
        private final Location deviceLocation;

        @Nullable
        private final List<ExternalUserId> externalUserIdList;

        @Nullable
        private final String framework;

        @Nullable
        private final Gender gender;

        @Nullable
        private final Boolean isPaid;

        @Nullable
        private final List<String> keywords;

        @Nullable
        private final String storeCategory;

        @Nullable
        private final List<String> storeSubCategories;

        @Nullable
        private final String storeUrl;

        @Nullable
        private final String userId;

        @Nullable
        private final String zip;

        public /* synthetic */ Data(String str, Gender gender, Integer num, List list, Location location, String str2, String str3, String str4, String str5, String str6, List list2, String str7, Boolean bool, List list3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : gender, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : list, (i2 & 16) != 0 ? null : location, (i2 & 32) != 0 ? null : str2, (i2 & 64) != 0 ? null : str3, (i2 & 128) != 0 ? null : str4, (i2 & 256) != 0 ? null : str5, (i2 & 512) != 0 ? null : str6, (i2 & 1024) != 0 ? null : list2, (i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? null : str7, (i2 & 4096) != 0 ? null : bool, (i2 & 8192) != 0 ? null : list3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Data copy$default(Data data, String str, Gender gender, Integer num, List list, Location location, String str2, String str3, String str4, String str5, String str6, List list2, String str7, Boolean bool, List list3, int i2, Object obj) {
            return data.copy((i2 & 1) != 0 ? data.userId : str, (i2 & 2) != 0 ? data.gender : gender, (i2 & 4) != 0 ? data.birthdayYear : num, (i2 & 8) != 0 ? data.keywords : list, (i2 & 16) != 0 ? data.deviceLocation : location, (i2 & 32) != 0 ? data.country : str2, (i2 & 64) != 0 ? data.city : str3, (i2 & 128) != 0 ? data.zip : str4, (i2 & 256) != 0 ? data.storeUrl : str5, (i2 & 512) != 0 ? data.storeCategory : str6, (i2 & 1024) != 0 ? data.storeSubCategories : list2, (i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? data.framework : str7, (i2 & 4096) != 0 ? data.isPaid : bool, (i2 & 8192) != 0 ? data.externalUserIdList : list3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUserId() {
            return this.userId;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getStoreCategory() {
            return this.storeCategory;
        }

        @Nullable
        public final List<String> component11() {
            return this.storeSubCategories;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getFramework() {
            return this.framework;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final Boolean getIsPaid() {
            return this.isPaid;
        }

        @Nullable
        public final List<ExternalUserId> component14() {
            return this.externalUserIdList;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Gender getGender() {
            return this.gender;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getBirthdayYear() {
            return this.birthdayYear;
        }

        @Nullable
        public final List<String> component4() {
            return this.keywords;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Location getDeviceLocation() {
            return this.deviceLocation;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getCountry() {
            return this.country;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getCity() {
            return this.city;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getZip() {
            return this.zip;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getStoreUrl() {
            return this.storeUrl;
        }

        @NotNull
        public final Data copy(@Nullable String userId, @Nullable Gender gender, @Nullable Integer birthdayYear, @Nullable List<String> keywords, @Nullable Location deviceLocation, @Nullable String country, @Nullable String city, @Nullable String zip, @Nullable String storeUrl, @Nullable String storeCategory, @Nullable List<String> storeSubCategories, @Nullable String framework, @Nullable Boolean isPaid, @Nullable List<? extends ExternalUserId> externalUserIdList) {
            return new Data(userId, gender, birthdayYear, keywords, deviceLocation, country, city, zip, storeUrl, storeCategory, storeSubCategories, framework, isPaid, externalUserIdList);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            return Intrinsics.b(this.userId, data.userId) && this.gender == data.gender && Intrinsics.b(this.birthdayYear, data.birthdayYear) && Intrinsics.b(this.keywords, data.keywords) && Intrinsics.b(this.deviceLocation, data.deviceLocation) && Intrinsics.b(this.country, data.country) && Intrinsics.b(this.city, data.city) && Intrinsics.b(this.zip, data.zip) && Intrinsics.b(this.storeUrl, data.storeUrl) && Intrinsics.b(this.storeCategory, data.storeCategory) && Intrinsics.b(this.storeSubCategories, data.storeSubCategories) && Intrinsics.b(this.framework, data.framework) && Intrinsics.b(this.isPaid, data.isPaid) && Intrinsics.b(this.externalUserIdList, data.externalUserIdList);
        }

        @Nullable
        public final Integer getBirthdayYear() {
            return this.birthdayYear;
        }

        @Nullable
        public final String getCity() {
            return this.city;
        }

        @Nullable
        public final String getCountry() {
            return this.country;
        }

        @Nullable
        public final Location getDeviceLocation() {
            return this.deviceLocation;
        }

        @Nullable
        public final List<ExternalUserId> getExternalUserIdList() {
            return this.externalUserIdList;
        }

        @Nullable
        public final String getFramework() {
            return this.framework;
        }

        @Nullable
        public final Gender getGender() {
            return this.gender;
        }

        @Nullable
        public final List<String> getKeywords() {
            return this.keywords;
        }

        @Nullable
        public final String getStoreCategory() {
            return this.storeCategory;
        }

        @Nullable
        public final List<String> getStoreSubCategories() {
            return this.storeSubCategories;
        }

        @Nullable
        public final String getStoreUrl() {
            return this.storeUrl;
        }

        @Nullable
        public final String getUserId() {
            return this.userId;
        }

        @Nullable
        public final String getZip() {
            return this.zip;
        }

        public int hashCode() {
            String str = this.userId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Gender gender = this.gender;
            int iHashCode2 = (iHashCode + (gender == null ? 0 : gender.hashCode())) * 31;
            Integer num = this.birthdayYear;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            List<String> list = this.keywords;
            int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            Location location = this.deviceLocation;
            int iHashCode5 = (iHashCode4 + (location == null ? 0 : location.hashCode())) * 31;
            String str2 = this.country;
            int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.city;
            int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.zip;
            int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.storeUrl;
            int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.storeCategory;
            int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
            List<String> list2 = this.storeSubCategories;
            int iHashCode11 = (iHashCode10 + (list2 == null ? 0 : list2.hashCode())) * 31;
            String str7 = this.framework;
            int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
            Boolean bool = this.isPaid;
            int iHashCode13 = (iHashCode12 + (bool == null ? 0 : bool.hashCode())) * 31;
            List<ExternalUserId> list3 = this.externalUserIdList;
            return iHashCode13 + (list3 != null ? list3.hashCode() : 0);
        }

        @Nullable
        public final Boolean isPaid() {
            return this.isPaid;
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder("Data(userId=");
            sb.append(this.userId);
            sb.append(", gender=");
            sb.append(this.gender);
            sb.append(", birthdayYear=");
            sb.append(this.birthdayYear);
            sb.append(", keywords=");
            sb.append(this.keywords);
            sb.append(", deviceLocation=");
            sb.append(this.deviceLocation);
            sb.append(", country=");
            sb.append(this.country);
            sb.append(", city=");
            sb.append(this.city);
            sb.append(", zip=");
            sb.append(this.zip);
            sb.append(", storeUrl=");
            sb.append(this.storeUrl);
            sb.append(", storeCategory=");
            sb.append(this.storeCategory);
            sb.append(", storeSubCategories=");
            sb.append(this.storeSubCategories);
            sb.append(", framework=");
            sb.append(this.framework);
            sb.append(", isPaid=");
            sb.append(this.isPaid);
            sb.append(", externalUserIdList=");
            return jl5.k(sb, this.externalUserIdList, ')');
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Data(@Nullable String str, @Nullable Gender gender, @Nullable Integer num, @Nullable List<String> list, @Nullable Location location, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable List<String> list2, @Nullable String str7, @Nullable Boolean bool, @Nullable List<? extends ExternalUserId> list3) {
            this.userId = str;
            this.gender = gender;
            this.birthdayYear = num;
            this.keywords = list;
            this.deviceLocation = location;
            this.country = str2;
            this.city = str3;
            this.zip = str4;
            this.storeUrl = str5;
            this.storeCategory = str6;
            this.storeSubCategories = list2;
            this.framework = str7;
            this.isPaid = bool;
            this.externalUserIdList = list3;
        }

        public Data() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
        }
    }

    public /* synthetic */ TargetingParams(Data data, BlockedParams blockedParams, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new Data(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null) : data, (i2 & 2) != 0 ? null : blockedParams);
    }

    private final BlockedParams prepareBlockParams() {
        BlockedParams blockedParams = this.blockedParams;
        if (blockedParams != null) {
            return blockedParams;
        }
        BlockedParams blockedParams2 = new BlockedParams();
        this.blockedParams = blockedParams2;
        return blockedParams2;
    }

    @NotNull
    /* JADX INFO: renamed from: addBlockedAdvertiserDomain, reason: merged with bridge method [inline-methods] */
    public TargetingParams m721addBlockedAdvertiserDomain(@NotNull String domain) {
        domain.getClass();
        prepareBlockParams().m705addBlockedAdvertiserDomain(domain);
        return this;
    }

    @NotNull
    /* JADX INFO: renamed from: addBlockedAdvertiserIABCategory, reason: merged with bridge method [inline-methods] */
    public TargetingParams m722addBlockedAdvertiserIABCategory(@NotNull String category) {
        category.getClass();
        prepareBlockParams().m706addBlockedAdvertiserIABCategory(category);
        return this;
    }

    @NotNull
    /* JADX INFO: renamed from: addBlockedApplication, reason: merged with bridge method [inline-methods] */
    public TargetingParams m723addBlockedApplication(@NotNull String bundleOrPackage) {
        bundleOrPackage.getClass();
        prepareBlockParams().m707addBlockedApplication(bundleOrPackage);
        return this;
    }

    @Nullable
    public final Integer getBirthdayYear() {
        return this.data.getBirthdayYear();
    }

    /* JADX INFO: renamed from: getBlockedParams$bidmachine_android_sdk_ba_3_8_0, reason: from getter */
    public final /* synthetic */ BlockedParams getBlockedParams() {
        return this.blockedParams;
    }

    @Nullable
    public final String getCity() {
        return this.data.getCity();
    }

    @Nullable
    public final String getCountry() {
        return this.data.getCountry();
    }

    /* JADX INFO: renamed from: getData$bidmachine_android_sdk_ba_3_8_0, reason: from getter */
    public final /* synthetic */ Data getData() {
        return this.data;
    }

    @Nullable
    public final Location getDeviceLocation() {
        return this.data.getDeviceLocation();
    }

    @Nullable
    public final List<ExternalUserId> getExternalUserIdList() {
        return this.data.getExternalUserIdList();
    }

    @Nullable
    public final String getFramework() {
        return this.data.getFramework();
    }

    @Nullable
    public final Gender getGender() {
        return this.data.getGender();
    }

    @Nullable
    public final List<String> getKeywords() {
        return this.data.getKeywords();
    }

    @Nullable
    public final Boolean getPaid() {
        return this.data.isPaid();
    }

    @Nullable
    public final String getStoreCategory() {
        return this.data.getStoreCategory();
    }

    @Nullable
    public final String[] getStoreSubCategories() {
        List<String> storeSubCategories = this.data.getStoreSubCategories();
        if (storeSubCategories != null) {
            return (String[]) storeSubCategories.toArray(new String[0]);
        }
        return null;
    }

    @Nullable
    public final String getStoreUrl() {
        return this.data.getStoreUrl();
    }

    @Nullable
    public final String getUserId() {
        return this.data.getUserId();
    }

    @Nullable
    public final String getZip() {
        return this.data.getZip();
    }

    @Override // defpackage.sv8
    public void merge(@NotNull TargetingParams instance) {
        instance.getClass();
        Data data = this.data;
        String userId = data.getUserId();
        if (userId == null) {
            userId = instance.data.getUserId();
        }
        Gender gender = data.getGender();
        if (gender == null) {
            gender = instance.data.getGender();
        }
        Integer birthdayYear = data.getBirthdayYear();
        if (birthdayYear == null) {
            birthdayYear = instance.data.getBirthdayYear();
        }
        List<String> keywords = data.getKeywords();
        if (keywords == null) {
            keywords = instance.data.getKeywords();
        }
        Location deviceLocation = data.getDeviceLocation();
        if (deviceLocation == null) {
            deviceLocation = instance.data.getDeviceLocation();
        }
        String country = data.getCountry();
        if (country == null) {
            country = instance.data.getCountry();
        }
        String city = data.getCity();
        if (city == null) {
            city = instance.data.getCity();
        }
        String zip = data.getZip();
        if (zip == null) {
            zip = instance.data.getZip();
        }
        String storeUrl = data.getStoreUrl();
        if (storeUrl == null) {
            storeUrl = instance.data.getStoreUrl();
        }
        String storeCategory = data.getStoreCategory();
        if (storeCategory == null) {
            storeCategory = instance.data.getStoreCategory();
        }
        List<String> storeSubCategories = data.getStoreSubCategories();
        if (storeSubCategories == null) {
            storeSubCategories = instance.data.getStoreSubCategories();
        }
        String framework = data.getFramework();
        if (framework == null) {
            framework = instance.data.getFramework();
        }
        Boolean boolIsPaid = data.isPaid();
        if (boolIsPaid == null) {
            boolIsPaid = instance.data.isPaid();
        }
        List<ExternalUserId> externalUserIdList = data.getExternalUserIdList();
        if (externalUserIdList == null) {
            externalUserIdList = instance.data.getExternalUserIdList();
            data = data;
        }
        this.data = data.copy(userId, gender, birthdayYear, keywords, deviceLocation, country, city, zip, storeUrl, storeCategory, storeSubCategories, framework, boolIsPaid, externalUserIdList);
        BlockedParams blockedParams = instance.blockedParams;
        if (blockedParams != null) {
            if (this.blockedParams == null) {
                this.blockedParams = new BlockedParams();
            }
            BlockedParams blockedParams2 = this.blockedParams;
            if (blockedParams2 != null) {
                blockedParams2.merge(blockedParams);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
    
        if (r1 <= ((java.lang.Integer) defpackage.rya.c.get()).intValue()) goto L12;
     */
    @org.jetbrains.annotations.NotNull
    /* JADX INFO: renamed from: setBirthdayYear, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public io.bidmachine.TargetingParams m724setBirthdayYear(@org.jetbrains.annotations.Nullable java.lang.Integer r21) {
        /*
            r20 = this;
            r0 = r20
            if (r21 == 0) goto L25
            int r1 = r21.intValue()
            r2 = 1900(0x76c, float:2.662E-42)
            if (r1 < r2) goto L1b
            qp5 r2 = defpackage.rya.c
            java.lang.Object r2 = r2.get()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            if (r1 > r2) goto L1d
            goto L25
        L1b:
            android.os.Handler r1 = defpackage.rya.a
        L1d:
            java.lang.String r1 = "Birthday Year should be 4-digit integer, more or equal 1900 and less or equal than current year"
            hz5 r2 = defpackage.az5.d
            r2.p(r1)
            return r0
        L25:
            io.bidmachine.TargetingParams$Data r3 = r0.data
            r18 = 16379(0x3ffb, float:2.2952E-41)
            r19 = 0
            r4 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r6 = r21
            io.bidmachine.TargetingParams$Data r1 = io.bidmachine.TargetingParams.Data.copy$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r0.data = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.TargetingParams.m724setBirthdayYear(java.lang.Integer):io.bidmachine.TargetingParams");
    }

    @NotNull
    /* JADX INFO: renamed from: setCity, reason: merged with bridge method [inline-methods] */
    public TargetingParams m725setCity(@Nullable String city) {
        this.data = Data.copy$default(this.data, null, null, null, null, null, null, city, null, null, null, null, null, null, null, 16319, null);
        return this;
    }

    @NotNull
    /* JADX INFO: renamed from: setCountry, reason: merged with bridge method [inline-methods] */
    public TargetingParams m726setCountry(@Nullable String country) {
        this.data = Data.copy$default(this.data, null, null, null, null, null, country, null, null, null, null, null, null, null, null, 16351, null);
        return this;
    }

    @NotNull
    /* JADX INFO: renamed from: setDeviceLocation, reason: merged with bridge method [inline-methods] */
    public TargetingParams m727setDeviceLocation(@Nullable Location location) {
        this.data = Data.copy$default(this.data, null, null, null, null, location, null, null, null, null, null, null, null, null, null, 16367, null);
        return this;
    }

    @NotNull
    public TargetingParams setExternalUserIds(@Nullable List<? extends ExternalUserId> externalUserIdList) {
        this.data = Data.copy$default(this.data, null, null, null, null, null, null, null, null, null, null, null, null, null, externalUserIdList != null ? CollectionsKt.q0(externalUserIdList) : null, 8191, null);
        return this;
    }

    @NotNull
    /* JADX INFO: renamed from: setFramework, reason: merged with bridge method [inline-methods] */
    public TargetingParams m729setFramework(@Nullable String framework) {
        this.data = Data.copy$default(this.data, null, null, null, null, null, null, null, null, null, null, null, framework, null, null, 14335, null);
        return this;
    }

    @NotNull
    /* JADX INFO: renamed from: setGender, reason: merged with bridge method [inline-methods] */
    public TargetingParams m730setGender(@Nullable Gender gender) {
        this.data = Data.copy$default(this.data, null, gender, null, null, null, null, null, null, null, null, null, null, null, null, 16381, null);
        return this;
    }

    @NotNull
    /* JADX INFO: renamed from: setKeywords, reason: merged with bridge method [inline-methods] */
    public TargetingParams m731setKeywords(@NotNull String... keywords) {
        keywords.getClass();
        this.data = Data.copy$default(this.data, null, null, null, oz.v(keywords), null, null, null, null, null, null, null, null, null, null, 16375, null);
        return this;
    }

    @NotNull
    /* JADX INFO: renamed from: setPaid, reason: merged with bridge method [inline-methods] */
    public TargetingParams m732setPaid(@Nullable Boolean paid) {
        this.data = Data.copy$default(this.data, null, null, null, null, null, null, null, null, null, null, null, null, paid, null, 12287, null);
        return this;
    }

    @NotNull
    /* JADX INFO: renamed from: setStoreCategory, reason: merged with bridge method [inline-methods] */
    public TargetingParams m733setStoreCategory(@Nullable String storeCategory) {
        this.data = Data.copy$default(this.data, null, null, null, null, null, null, null, null, null, storeCategory, null, null, null, null, 15871, null);
        return this;
    }

    @NotNull
    /* JADX INFO: renamed from: setStoreSubCategories, reason: merged with bridge method [inline-methods] */
    public TargetingParams m734setStoreSubCategories(@NotNull String... storeSubCategories) {
        storeSubCategories.getClass();
        this.data = Data.copy$default(this.data, null, null, null, null, null, null, null, null, null, null, oz.v(storeSubCategories), null, null, null, 15359, null);
        return this;
    }

    @NotNull
    /* JADX INFO: renamed from: setStoreUrl, reason: merged with bridge method [inline-methods] */
    public TargetingParams m735setStoreUrl(@Nullable String url) {
        this.data = Data.copy$default(this.data, null, null, null, null, null, null, null, null, url, null, null, null, null, null, 16127, null);
        return this;
    }

    @NotNull
    /* JADX INFO: renamed from: setUserId, reason: merged with bridge method [inline-methods] */
    public TargetingParams m736setUserId(@Nullable String userId) {
        this.data = Data.copy$default(this.data, userId, null, null, null, null, null, null, null, null, null, null, null, null, null, 16382, null);
        return this;
    }

    @NotNull
    /* JADX INFO: renamed from: setZip, reason: merged with bridge method [inline-methods] */
    public TargetingParams m737setZip(@Nullable String zip) {
        this.data = Data.copy$default(this.data, null, null, null, null, null, null, null, zip, null, null, null, null, null, null, 16255, null);
        return this;
    }

    /* JADX INFO: renamed from: setExternalUserIds, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m728setExternalUserIds(List list) {
        return setExternalUserIds((List<? extends ExternalUserId>) list);
    }

    public TargetingParams() {
        this.data = new Data(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TargetingParams(@NotNull Data data, @Nullable BlockedParams blockedParams) {
        this();
        data.getClass();
        this.data = data;
        this.blockedParams = blockedParams;
    }
}
