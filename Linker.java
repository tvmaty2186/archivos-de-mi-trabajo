package com.newleaf.app.android.victor.base.multitype;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.google.android.gms.ads.RequestConfiguration;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001d\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u0000H'¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/newleaf/app/android/victor/base/multitype/Linker;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", RequestParameters.POSITION, "item", "(ILjava/lang/Object;)I", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Linker<T> {
    int index(int position, T item);
}
