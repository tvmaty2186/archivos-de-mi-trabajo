package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.MessageLite;
import com.explorestack.protobuf.MessageOrBuilder;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public interface RegsOrBuilder extends MessageOrBuilder {
    Regs.CMP getCmp();

    Regs.CMPOrBuilder getCmpOrBuilder();

    @Override // com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    /* synthetic */ MessageLite mo387getDefaultInstanceForType();

    MaskedSignals getMaskedSignals();

    MaskedSignalsOrBuilder getMaskedSignalsOrBuilder();

    RestrictionMode getPersistedMode();

    int getPersistedModeValue();

    Regs.Pub getPub();

    Regs.PubOrBuilder getPubOrBuilder();

    RestrictionKind getRestrictionKinds(int i2);

    int getRestrictionKindsCount();

    List<RestrictionKind> getRestrictionKindsList();

    int getRestrictionKindsValue(int i2);

    List<Integer> getRestrictionKindsValueList();

    boolean hasCmp();

    boolean hasMaskedSignals();

    boolean hasPub();

    @Override // com.explorestack.protobuf.MessageOrBuilder
    /* synthetic */ boolean isInitialized();
}
