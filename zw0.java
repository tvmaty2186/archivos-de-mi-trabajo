package defpackage;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.cmsrn.manifest.BundleListData;
import com.newleaf.app.android.victor.cmsrn.manifest.a;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lzw0;", "", "Lcom/newleaf/app/android/victor/cmsrn/manifest/a;", TtmlNode.TAG_BODY, "Lcom/newleaf/app/android/victor/base/BaseResp;", "Lcom/newleaf/app/android/victor/cmsrn/manifest/BundleListData;", "a", "(Lcom/newleaf/app/android/victor/cmsrn/manifest/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface zw0 {
    @POST("api/ms/v1/usercenter/bundlelist")
    @Nullable
    Object a(@Body @NotNull a aVar, @NotNull Continuation<? super BaseResp<BundleListData>> continuation);
}
