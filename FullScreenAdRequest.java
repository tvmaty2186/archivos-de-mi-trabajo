package io.bidmachine;

import androidx.annotation.NonNull;
import defpackage.br7;
import defpackage.e44;
import defpackage.s12;
import defpackage.u7a;
import defpackage.ura;
import io.bidmachine.FullScreenAdRequest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class FullScreenAdRequest<SelfType extends FullScreenAdRequest<SelfType>> extends AdRequest<SelfType, FullScreenAdRequestParameters, ura> {
    public FullScreenAdRequest(@NonNull FullScreenAdRequestParameters fullScreenAdRequestParameters) {
        super(fullScreenAdRequestParameters);
    }

    @NonNull
    public AdContentType getAdContentType() {
        return getAdRequestParameters().getAdContentType();
    }

    @Override // io.bidmachine.AdRequest
    public boolean isPlacementBuilderMatch(@NonNull br7 br7Var) {
        return super.isPlacementBuilderMatch(br7Var) && getAdRequestParameters().isContentTypeMatch(br7Var.a);
    }

    @Override // io.bidmachine.AdRequest
    @NonNull
    public ura createUnifiedAdRequestParams(@NonNull FullScreenAdRequestParameters fullScreenAdRequestParameters, @NonNull u7a u7aVar, @NonNull s12 s12Var) {
        return new e44(fullScreenAdRequestParameters, u7aVar, s12Var);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class FullScreenRequestBuilder<SelfType extends FullScreenRequestBuilder<SelfType, ReturnType>, ReturnType extends FullScreenAdRequest<ReturnType>> extends AdRequest.AdRequestBuilderImpl<SelfType, ReturnType, FullScreenAdRequestParameters> {
        public FullScreenRequestBuilder(@NonNull AdPlacementConfig adPlacementConfig) {
            super(adPlacementConfig);
        }

        public SelfType setAdContentType(@NonNull AdContentType adContentType) {
            return this;
        }
    }
}
