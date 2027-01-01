package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.MessageLite;
import com.explorestack.protobuf.MessageOrBuilder;
import com.explorestack.protobuf.Timestamp;
import defpackage.uda;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public interface AppOrBuilder extends MessageOrBuilder {
    String getAppName();

    ByteString getAppNameBytes();

    String getAppVer();

    ByteString getAppVerBytes();

    @Override // com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    /* synthetic */ MessageLite mo387getDefaultInstanceForType();

    Timestamp getFirstLaunchTime();

    uda getFirstLaunchTimeOrBuilder();

    String getFmwname();

    ByteString getFmwnameBytes();

    Timestamp getInstallBeginServerTimestamp();

    uda getInstallBeginServerTimestampOrBuilder();

    Timestamp getInstallReferrerClickServerTimestamp();

    uda getInstallReferrerClickServerTimestampOrBuilder();

    Timestamp getInstallReferrerClickTimestamp();

    uda getInstallReferrerClickTimestampOrBuilder();

    String getInstallReferrerUrl();

    ByteString getInstallReferrerUrlBytes();

    Timestamp getInstallTime();

    uda getInstallTimeOrBuilder();

    String getInstallVersion();

    ByteString getInstallVersionBytes();

    boolean getIsGooglePlayInstant();

    com.explorestack.protobuf.adcom.Context.App.Release getRelease();

    com.explorestack.protobuf.adcom.Context.App.ReleaseOrBuilder getReleaseOrBuilder();

    Timestamp getSdkInstallTime();

    uda getSdkInstallTimeOrBuilder();

    String getStorecat();

    ByteString getStorecatBytes();

    String getStoresubcat(int i2);

    ByteString getStoresubcatBytes(int i2);

    int getStoresubcatCount();

    List<String> getStoresubcatList();

    boolean hasFirstLaunchTime();

    boolean hasInstallBeginServerTimestamp();

    boolean hasInstallReferrerClickServerTimestamp();

    boolean hasInstallReferrerClickTimestamp();

    boolean hasInstallTime();

    boolean hasRelease();

    boolean hasSdkInstallTime();

    @Override // com.explorestack.protobuf.MessageOrBuilder
    /* synthetic */ boolean isInitialized();
}
