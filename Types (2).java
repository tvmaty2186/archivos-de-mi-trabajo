package com.newleaf.app.android.victor.base.multitype;

import com.google.android.gms.ads.RequestConfiguration;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0006\u001a\u00020\u0007\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\nH&J\u0014\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000eH&J\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\b0\n\"\u0004\b\u0000\u0010\b2\u0006\u0010\u0010\u001a\u00020\u0003H&J\u0014\u0010\u0011\u001a\u00020\u00032\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000eH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/newleaf/app/android/victor/base/multitype/Types;", "", TJAdUnitConstants.String.SIZE, "", "getSize", "()I", "register", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "type", "Lcom/newleaf/app/android/victor/base/multitype/Type;", "unregister", "", "clazz", "Ljava/lang/Class;", "getType", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "firstIndexOf", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Types {
    int firstIndexOf(@NotNull Class<?> clazz);

    int getSize();

    @NotNull
    <T> Type<T> getType(int index);

    <T> void register(@NotNull Type<T> type);

    boolean unregister(@NotNull Class<?> clazz);
}
