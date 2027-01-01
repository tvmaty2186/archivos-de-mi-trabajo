package defpackage;

import com.crazymaple.reelshort.common.bean.BookCatalogsEntity;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.bean.BookDetailEntity;
import com.crazymaple.reelshort.common.bean.DramaPackageIdsEntity;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.player.bean.RecommendBean;
import com.newleaf.app.android.victor.player.bean.UnlockModelBean;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J<\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u000b\u0010\fJD\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\b\u001a\u00020\u00022\b\b\u0003\u0010\u000e\u001a\u00020\r2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\rH§@¢\u0006\u0004\b\u0011\u0010\u0012JT\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\rH§@¢\u0006\u0004\b\u0017\u0010\u0018J,\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0019\u001a\u00020\rH§@¢\u0006\u0004\b\u001b\u0010\u001cJ,\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0019\u001a\u00020\rH§@¢\u0006\u0004\b\u001d\u0010\u001cJD\u0010\u001e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\b\u001a\u00020\u00022\b\b\u0003\u0010\u000e\u001a\u00020\r2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\rH§@¢\u0006\u0004\b\u001e\u0010\u0012J0\u0010\u001f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u001f\u0010 JH\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\rH§@¢\u0006\u0004\b!\u0010\"J,\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b$\u0010 J,\u0010%\u001a\b\u0012\u0004\u0012\u00020#0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b%\u0010 J \u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b'\u0010\u0007¨\u0006(À\u0006\u0003"}, d2 = {"Lif8;", "", "", "bookId", "Lcom/newleaf/app/android/victor/base/BaseResp;", "Lcom/crazymaple/reelshort/common/bean/DramaPackageIdsEntity;", "a", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "chapterId", "comicPageIndex", "Lcom/crazymaple/reelshort/common/bean/BookDetailEntity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "unlockMethod", "setAuto", "Lcom/crazymaple/reelshort/common/bean/BookChapterEntity;", "c", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "volumeId", "page", "pageSize", "Lcom/crazymaple/reelshort/common/bean/BookCatalogsEntity;", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disable", "Lcom/newleaf/app/android/victor/player/bean/UnlockModelBean;", "f", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "l", "i", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lfx8;", CampaignEx.JSON_KEY_AD_K, "h", "Lcom/newleaf/app/android/victor/player/bean/RecommendBean;", "b", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface if8 {
    @GET("/api/ms/book/v1/drama-package-ids")
    @Nullable
    Object a(@NotNull @Query("book_id") String str, @NotNull Continuation<? super BaseResp<DramaPackageIdsEntity>> continuation);

    @FormUrlEncoded
    @POST("api/novel/reading/novelRecommend")
    @Nullable
    Object b(@Field("book_id") @NotNull String str, @NotNull Continuation<? super BaseResp<RecommendBean>> continuation);

    @FormUrlEncoded
    @POST("api/ms/comic/reading/chapter_detail")
    @Nullable
    Object c(@Field("book_id") @NotNull String str, @Field("chapter_id") @NotNull String str2, @Field("unlock_method") int i2, @Field("set_auto") @Nullable Integer num, @NotNull Continuation<? super BaseResp<BookChapterEntity>> continuation);

    @FormUrlEncoded
    @POST("api/ms/comic/reading/detail")
    @Nullable
    Object d(@Field("book_id") @NotNull String str, @Field("chapter_id") @Nullable String str2, @Field("comic_page_index") @Nullable String str3, @NotNull Continuation<? super BaseResp<BookDetailEntity>> continuation);

    @FormUrlEncoded
    @POST("api/novel/reading/getFastPayPanel")
    @Nullable
    Object e(@Field("book_id") @NotNull String str, @Field("disable_discount") int i2, @NotNull Continuation<? super BaseResp<UnlockModelBean>> continuation);

    @FormUrlEncoded
    @POST("api/comic/reading/getFastPayPanel")
    @Nullable
    Object f(@Field("book_id") @NotNull String str, @Field("disable_discount") int i2, @NotNull Continuation<? super BaseResp<UnlockModelBean>> continuation);

    @FormUrlEncoded
    @POST("api/ms/comic/reading/chapter_list")
    @Nullable
    Object g(@Field("book_id") @NotNull String str, @Field("volume_id") @Nullable String str2, @Field("chapter_id") @Nullable String str3, @Field("page") @Nullable Integer num, @Field("page_size") @Nullable Integer num2, @NotNull Continuation<? super BaseResp<BookCatalogsEntity>> continuation);

    @FormUrlEncoded
    @POST("/api/ms/comic/reading/count_record")
    @Nullable
    Object h(@Field("book_id") @NotNull String str, @Field("chapter_id") @Nullable String str2, @NotNull Continuation<? super BaseResp<fx8>> continuation);

    @FormUrlEncoded
    @POST("api/ms/novel/reading/detail")
    @Nullable
    Object i(@Field("book_id") @NotNull String str, @Field("chapter_id") @Nullable String str2, @NotNull Continuation<? super BaseResp<BookDetailEntity>> continuation);

    @FormUrlEncoded
    @POST("api/ms/novel/reading/chapter_list")
    @Nullable
    Object j(@Field("book_id") @NotNull String str, @Field("chapter_id") @Nullable String str2, @Field("page") @Nullable Integer num, @Field("page_size") @Nullable Integer num2, @NotNull Continuation<? super BaseResp<BookCatalogsEntity>> continuation);

    @FormUrlEncoded
    @POST("/api/ms/novel/reading/count_record")
    @Nullable
    Object k(@Field("book_id") @NotNull String str, @Field("chapter_id") @Nullable String str2, @NotNull Continuation<? super BaseResp<fx8>> continuation);

    @FormUrlEncoded
    @POST("api/ms/novel/reading/chapter_detail")
    @Nullable
    Object l(@Field("book_id") @NotNull String str, @Field("chapter_id") @NotNull String str2, @Field("unlock_method") int i2, @Field("set_auto") @Nullable Integer num, @NotNull Continuation<? super BaseResp<BookChapterEntity>> continuation);
}
