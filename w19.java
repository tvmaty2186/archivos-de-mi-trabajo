package defpackage;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.login.rstvauth.RstvAuthResponse;
import com.newleaf.app.android.victor.login.rstvauth.RstvProfileResponse;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.open.sdk.auth.constants.Keys;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0003\u0010\u0004J8\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\u00052\b\b\u0003\u0010\t\u001a\u00020\u0005H§@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lw19;", "", "Lcom/newleaf/app/android/victor/login/rstvauth/RstvProfileResponse;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "uid", "session", "challenge", TJAdUnitConstants.String.METHOD, "Lcom/newleaf/app/android/victor/login/rstvauth/RstvAuthResponse;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface w19 {
    @FormUrlEncoded
    @POST("/api/ms/user/authorizeNewProduct")
    @Nullable
    Object a(@Header("uid") @NotNull String str, @Header("session") @NotNull String str2, @Field(Keys.WebAuth.QUERY_CODE_CHALLENGE) @NotNull String str3, @Field("code_challenge_method") @NotNull String str4, @NotNull Continuation<? super RstvAuthResponse> continuation);

    @POST("/api/ms/v1/usercenter/user_profile_info")
    @Nullable
    Object b(@NotNull Continuation<? super RstvProfileResponse> continuation);
}
