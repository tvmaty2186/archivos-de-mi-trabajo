package io.bidmachine;

import androidx.annotation.NonNull;
import defpackage.pra;
import defpackage.s12;
import defpackage.u7a;
import io.bidmachine.AdRequestParameters;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class UnifiedAdRequestParamsImpl<AdRequestParametersType extends AdRequestParameters> implements pra {

    @NonNull
    private final AdRequestParametersType adRequestParameters;

    @NonNull
    private final s12 dataRestrictions;

    @NonNull
    private final u7a targetingInfo;

    public UnifiedAdRequestParamsImpl(@NonNull AdRequestParametersType adrequestparameterstype, @NonNull u7a u7aVar, @NonNull s12 s12Var) {
        this.adRequestParameters = adrequestparameterstype;
        this.targetingInfo = u7aVar;
        this.dataRestrictions = s12Var;
    }

    @Override // defpackage.pra
    @NonNull
    public AdRequestParametersType getAdRequestParameters() {
        return this.adRequestParameters;
    }

    @Override // io.bidmachine.GeneralParams
    @NonNull
    public s12 getDataRestrictions() {
        return this.dataRestrictions;
    }

    @Override // io.bidmachine.GeneralParams
    @NonNull
    public u7a getTargetingInfo() {
        return this.targetingInfo;
    }

    @Override // io.bidmachine.GeneralParams
    public boolean isTestMode() {
        return t.c().w;
    }
}
