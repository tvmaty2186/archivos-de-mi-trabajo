package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.BannerJumpParam;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.bean.Preload;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.database.NoticeDaoRepository;
import com.newleaf.app.android.victor.util.SBUtil;
import com.newleaf.app.android.victor.xbanner.entity.BaseBannerInfo;
import defpackage.dv9;
import defpackage.ep4;
import defpackage.ij6;
import defpackage.js1;
import defpackage.qc4;
import defpackage.xz8;
import defpackage.y02;
import defpackage.yz0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0010\u0000\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0099\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0014\u001a\u00020\u0004\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001aJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u001aJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u001aJ\u0011\u0010 \u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b \u0010\u001aJ\u000f\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010\"J\u0011\u0010$\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b$\u0010\u001aJ\u0011\u0010%\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b%\u0010\u001aJ\u0011\u0010&\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b&\u0010\u001aJ\u000f\u0010'\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010\"J\u0011\u0010(\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b(\u0010\u001aJ\r\u0010)\u001a\u00020\u0006¢\u0006\u0004\b)\u0010\u001aJ\u000f\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b+\u0010,J\r\u0010.\u001a\u00020-¢\u0006\u0004\b.\u0010/J\u0015\u00102\u001a\u0002012\u0006\u00100\u001a\u00020-¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020-¢\u0006\u0004\b4\u0010/J\r\u00105\u001a\u00020\u0004¢\u0006\u0004\b5\u0010\"J\r\u00107\u001a\u000206¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\u0004¢\u0006\u0004\b9\u0010\"J\r\u0010:\u001a\u00020\u0004¢\u0006\u0004\b:\u0010\"J\r\u0010;\u001a\u00020\u0006¢\u0006\u0004\b;\u0010\u001aJ\u000f\u0010<\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b<\u0010\u001aJ\u000f\u0010=\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b=\u0010\u001aJ\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u001aJ\u0017\u0010>\u001a\u0002012\b\u0010$\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u0002012\b\u0010@\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bA\u0010?J\u0017\u0010C\u001a\u0002012\b\u0010B\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bC\u0010?J\u0010\u0010D\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\bD\u0010\"J\u0012\u0010E\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bE\u0010\u001aJ\u0012\u0010F\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bF\u0010\u001aJ\u0010\u0010G\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bG\u0010\u001aJ\u0010\u0010H\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bH\u0010\u001aJ\u0010\u0010I\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\bI\u0010\"J\u0010\u0010J\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\bJ\u0010\"J\u0012\u0010K\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bK\u0010LJ\u0012\u0010M\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\bM\u0010NJ\u0010\u0010O\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\bO\u0010\"J\u0012\u0010P\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bP\u0010\u001aJ\u0012\u0010Q\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bQ\u0010\u001aJ\u0010\u0010R\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\bR\u0010\"J\u0012\u0010S\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bS\u0010\u001aJ\u0010\u0010T\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\bT\u0010\"J´\u0001\u0010U\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\bU\u0010VJ\u0010\u0010W\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\bW\u0010\u001aJ\u0010\u0010X\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bX\u0010\"J\u001a\u0010[\u001a\u0002062\b\u0010Z\u001a\u0004\u0018\u00010YHÖ\u0003¢\u0006\u0004\b[\u0010\\R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010]\u001a\u0004\b^\u0010\"\"\u0004\b_\u0010`R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010a\u001a\u0004\bb\u0010\u001a\"\u0004\bc\u0010?R$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010a\u001a\u0004\bd\u0010\u001a\"\u0004\be\u0010?R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010a\u001a\u0004\bf\u0010\u001aR\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010a\u001a\u0004\bg\u0010\u001aR\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010]\u001a\u0004\bh\u0010\"\"\u0004\bi\u0010`R\"\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010]\u001a\u0004\bj\u0010\"\"\u0004\bk\u0010`R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010l\u001a\u0004\bm\u0010L\"\u0004\bn\u0010oR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010p\u001a\u0004\bq\u0010N\"\u0004\br\u0010sR\"\u0010\u0011\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010]\u001a\u0004\bt\u0010\"\"\u0004\bu\u0010`R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010a\u001a\u0004\bv\u0010\u001aR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010a\u001a\u0004\bw\u0010\u001aR\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010]\u001a\u0004\bx\u0010\"R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010a\u001a\u0004\by\u0010\u001aR\"\u0010\u0016\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010]\u001a\u0004\b\u0016\u0010\"\"\u0004\bz\u0010`¨\u0006{"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/HallBannerInfo;", "Lcom/newleaf/app/android/victor/xbanner/entity/BaseBannerInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "Lep4;", "", "id", "", "title", "pic", "new_pic", "border_color", "jump_type", "app_page", "Lcom/newleaf/app/android/victor/bean/BannerJumpParam;", "jump_param", "Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;", "book_mark", "early_access_day", "pic_word", "pic_artistic_word", "play_button", "play_url", "is_collect", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/newleaf/app/android/victor/bean/BannerJumpParam;Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;I)V", "getPlayListId", "()Ljava/lang/String;", "getVoteId", "activityUrl", "activityId", "activityVersion", "getXBannerUrl", "getXBannerTitle", "actionType", "()I", "appPage", "bookId", "tBookId", "reportInfo", "bookType", "url", "getBookPic", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "getStartPlay", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "", "getOnlineCountDown", "()J", "countDown", "", "updateOnlineCountDown", "(J)V", "getOnlineAt", "getNetRemindState", "", "getRemindState", "()Z", "getCouponStatus", "getCouponCount", "getBookTitle", "getPreloadUrl", "getPreloadChapterId", "updateBookId", "(Ljava/lang/String;)V", "bookTitle", "updateBookTitle", "bookPic", "updateBookPic", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Lcom/newleaf/app/android/victor/bean/BannerJumpParam;", "component9", "()Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/newleaf/app/android/victor/bean/BannerJumpParam;Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;I)Lcom/newleaf/app/android/victor/hall/bean/HallBannerInfo;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getId", "setId", "(I)V", "Ljava/lang/String;", "getTitle", "setTitle", "getPic", "setPic", "getNew_pic", "getBorder_color", "getJump_type", "setJump_type", "getApp_page", "setApp_page", "Lcom/newleaf/app/android/victor/bean/BannerJumpParam;", "getJump_param", "setJump_param", "(Lcom/newleaf/app/android/victor/bean/BannerJumpParam;)V", "Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;", "getBook_mark", "setBook_mark", "(Lcom/newleaf/app/android/victor/hall/bean/BookMarkInfo;)V", "getEarly_access_day", "setEarly_access_day", "getPic_word", "getPic_artistic_word", "getPlay_button", "getPlay_url", "set_collect", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HallBannerInfo extends BaseBean implements BaseBannerInfo, ep4 {
    private int app_page;

    @Nullable
    private BookMarkInfo book_mark;

    @NotNull
    private final String border_color;
    private int early_access_day;

    @SerializedName("b_id")
    private int id;
    private int is_collect;

    @Nullable
    private BannerJumpParam jump_param;
    private int jump_type;

    @NotNull
    private final String new_pic;

    @Nullable
    private String pic;

    @Nullable
    private final String pic_artistic_word;

    @Nullable
    private final String pic_word;
    private final int play_button;

    @Nullable
    private final String play_url;

    @Nullable
    private String title;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/newleaf/app/android/victor/hall/bean/HallBannerInfo$a", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/newleaf/app/android/victor/bean/PlayInfo;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a extends TypeToken<List<? extends PlayInfo>> {
    }

    public /* synthetic */ HallBannerInfo(int i2, String str, String str2, String str3, String str4, int i3, int i4, BannerJumpParam bannerJumpParam, BookMarkInfo bookMarkInfo, int i5, String str5, String str6, int i6, String str7, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i8 & 2) != 0 ? null : str, (i8 & 4) != 0 ? null : str2, str3, str4, i3, i4, (i8 & 128) != 0 ? null : bannerJumpParam, (i8 & 256) != 0 ? null : bookMarkInfo, (i8 & 512) != 0 ? 0 : i5, str5, str6, i6, str7, (i8 & 16384) != 0 ? 0 : i7);
    }

    @Override // defpackage.ep4
    /* JADX INFO: renamed from: actionType, reason: from getter */
    public int getAction_type() {
        return this.jump_type;
    }

    @Override // defpackage.ep4
    @Nullable
    public String activityId() {
        BannerJumpParam bannerJumpParam = this.jump_param;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getActivity_id();
        }
        return null;
    }

    @Override // defpackage.ep4
    @Nullable
    public String activityUrl() {
        BannerJumpParam bannerJumpParam = this.jump_param;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getActivity_url();
        }
        return null;
    }

    @Override // defpackage.ep4
    @Nullable
    public String activityVersion() {
        BannerJumpParam bannerJumpParam = this.jump_param;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getVersion();
        }
        return null;
    }

    @Override // defpackage.ep4
    /* JADX INFO: renamed from: appPage, reason: from getter */
    public int getApp_page() {
        return this.app_page;
    }

    @Override // defpackage.ep4
    @Nullable
    /* JADX INFO: renamed from: bookId */
    public String getBook_id() {
        try {
            BannerJumpParam bannerJumpParam = this.jump_param;
            if (bannerJumpParam != null) {
                return bannerJumpParam.getBook_id();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // defpackage.ep4
    /* JADX INFO: renamed from: bookType */
    public int getBook_type() {
        try {
            BannerJumpParam bannerJumpParam = this.jump_param;
            if (bannerJumpParam != null) {
                return bannerJumpParam.getBook_type();
            }
        } catch (Exception unused) {
        }
        return 1;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getEarly_access_day() {
        return this.early_access_day;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPic_word() {
        return this.pic_word;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPic_artistic_word() {
        return this.pic_artistic_word;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getPlay_button() {
        return this.play_button;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getPlay_url() {
        return this.play_url;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getIs_collect() {
        return this.is_collect;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPic() {
        return this.pic;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNew_pic() {
        return this.new_pic;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBorder_color() {
        return this.border_color;
    }

    public final int component6() {
        return this.jump_type;
    }

    public final int component7() {
        return this.app_page;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final BannerJumpParam getJump_param() {
        return this.jump_param;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final BookMarkInfo getBook_mark() {
        return this.book_mark;
    }

    @NotNull
    public final HallBannerInfo copy(int id, @Nullable String title, @Nullable String pic, @NotNull String new_pic, @NotNull String border_color, int jump_type, int app_page, @Nullable BannerJumpParam jump_param, @Nullable BookMarkInfo book_mark, int early_access_day, @Nullable String pic_word, @Nullable String pic_artistic_word, int play_button, @Nullable String play_url, int is_collect) {
        new_pic.getClass();
        border_color.getClass();
        return new HallBannerInfo(id, title, pic, new_pic, border_color, jump_type, app_page, jump_param, book_mark, early_access_day, pic_word, pic_artistic_word, play_button, play_url, is_collect);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HallBannerInfo)) {
            return false;
        }
        HallBannerInfo hallBannerInfo = (HallBannerInfo) other;
        return this.id == hallBannerInfo.id && Intrinsics.b(this.title, hallBannerInfo.title) && Intrinsics.b(this.pic, hallBannerInfo.pic) && Intrinsics.b(this.new_pic, hallBannerInfo.new_pic) && Intrinsics.b(this.border_color, hallBannerInfo.border_color) && this.jump_type == hallBannerInfo.jump_type && this.app_page == hallBannerInfo.app_page && Intrinsics.b(this.jump_param, hallBannerInfo.jump_param) && Intrinsics.b(this.book_mark, hallBannerInfo.book_mark) && this.early_access_day == hallBannerInfo.early_access_day && Intrinsics.b(this.pic_word, hallBannerInfo.pic_word) && Intrinsics.b(this.pic_artistic_word, hallBannerInfo.pic_artistic_word) && this.play_button == hallBannerInfo.play_button && Intrinsics.b(this.play_url, hallBannerInfo.play_url) && this.is_collect == hallBannerInfo.is_collect;
    }

    @Override // defpackage.ep4
    @Nullable
    public /* bridge */ String getActorId() {
        return null;
    }

    public final int getApp_page() {
        return this.app_page;
    }

    @NotNull
    public final String getBookPic() {
        String book_pic;
        try {
            BannerJumpParam bannerJumpParam = this.jump_param;
            return (bannerJumpParam == null || (book_pic = bannerJumpParam.getBook_pic()) == null) ? "" : book_pic;
        } catch (Exception unused) {
        }
    }

    @NotNull
    public final String getBookTitle() {
        String book_title;
        try {
            BannerJumpParam bannerJumpParam = this.jump_param;
            return (bannerJumpParam == null || (book_title = bannerJumpParam.getBook_title()) == null) ? "" : book_title;
        } catch (Exception unused) {
        }
    }

    @Nullable
    public final BookMarkInfo getBook_mark() {
        return this.book_mark;
    }

    @NotNull
    public final String getBorder_color() {
        return this.border_color;
    }

    public final int getCouponCount() {
        BannerJumpParam bannerJumpParam = this.jump_param;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getToday_received_coupons();
        }
        return 0;
    }

    public final int getCouponStatus() {
        try {
            BannerJumpParam bannerJumpParam = this.jump_param;
            if (bannerJumpParam != null) {
                return bannerJumpParam.getGet_coupon_status();
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    public final int getEarly_access_day() {
        return this.early_access_day;
    }

    public final int getId() {
        return this.id;
    }

    @Nullable
    public final BannerJumpParam getJump_param() {
        return this.jump_param;
    }

    public final int getJump_type() {
        return this.jump_type;
    }

    @Override // defpackage.ep4
    public /* bridge */ int getMsgType() {
        return 0;
    }

    public final int getNetRemindState() {
        try {
            BannerJumpParam bannerJumpParam = this.jump_param;
            if (bannerJumpParam != null) {
                return bannerJumpParam.getSet_remind();
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    @NotNull
    public final String getNew_pic() {
        return this.new_pic;
    }

    public final long getOnlineAt() {
        try {
            BannerJumpParam bannerJumpParam = this.jump_param;
            if (bannerJumpParam != null) {
                return bannerJumpParam.getOnline_at();
            }
            return 0L;
        } catch (Exception unused) {
            return 0L;
        }
    }

    public final long getOnlineCountDown() {
        BannerJumpParam bannerJumpParam = this.jump_param;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getOnline_count_down();
        }
        return 0L;
    }

    @Nullable
    public final String getPic() {
        return this.pic;
    }

    @Nullable
    public final String getPic_artistic_word() {
        return this.pic_artistic_word;
    }

    @Nullable
    public final String getPic_word() {
        return this.pic_word;
    }

    @Override // defpackage.ep4
    @Nullable
    public String getPlayListId() {
        BannerJumpParam bannerJumpParam = this.jump_param;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getPlaylistId();
        }
        return null;
    }

    public final int getPlay_button() {
        return this.play_button;
    }

    @Nullable
    public final String getPlay_url() {
        return this.play_url;
    }

    @Nullable
    public final String getPreloadChapterId() {
        Preload preLoad;
        try {
            BannerJumpParam bannerJumpParam = this.jump_param;
            if (bannerJumpParam != null && (preLoad = bannerJumpParam.getPreLoad()) != null) {
                return preLoad.getChapter_id();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Nullable
    public final String getPreloadUrl() {
        String play_info;
        StartPlay start_play;
        try {
            BannerJumpParam bannerJumpParam = this.jump_param;
            if (bannerJumpParam == null || (start_play = bannerJumpParam.getStart_play()) == null || (play_info = start_play.getPlay_info()) == null) {
                play_info = "";
            }
            String playURL = ((PlayInfo) ((List) qc4.a.fromJson(xz8.z(SBUtil.PRIVATE_KEY_VERSION, play_info), new a().getType())).get(0)).getPlayURL();
            if (playURL == null) {
                return null;
            }
            return playURL;
        } catch (Exception unused) {
            return null;
        }
    }

    public final boolean getRemindState() {
        String bookId = getBook_id();
        return (bookId == null || bookId.length() == 0 || NoticeDaoRepository.INSTANCE.getInstance().queryNoticeWithBookId(bookId) == null) ? false : true;
    }

    @Nullable
    public final StartPlay getStartPlay() {
        try {
            BannerJumpParam bannerJumpParam = this.jump_param;
            if (bannerJumpParam != null) {
                return bannerJumpParam.getStart_play();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Override // defpackage.ep4
    @Nullable
    public String getVoteId() {
        BannerJumpParam bannerJumpParam = this.jump_param;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getVote_id();
        }
        return null;
    }

    @Override // com.newleaf.app.android.victor.xbanner.entity.BaseBannerInfo
    @Nullable
    public String getXBannerTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.pic;
        int iD = ij6.d(this.app_page, ij6.d(this.jump_type, y02.d(y02.d((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.new_pic), 31, this.border_color), 31), 31);
        BannerJumpParam bannerJumpParam = this.jump_param;
        int iHashCode3 = (iD + (bannerJumpParam == null ? 0 : bannerJumpParam.hashCode())) * 31;
        BookMarkInfo bookMarkInfo = this.book_mark;
        int iD2 = ij6.d(this.early_access_day, (iHashCode3 + (bookMarkInfo == null ? 0 : bookMarkInfo.hashCode())) * 31, 31);
        String str3 = this.pic_word;
        int iHashCode4 = (iD2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.pic_artistic_word;
        int iD3 = ij6.d(this.play_button, (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.play_url;
        return Integer.hashCode(this.is_collect) + ((iD3 + (str5 != null ? str5.hashCode() : 0)) * 31);
    }

    @Override // defpackage.ep4
    public /* bridge */ boolean isDirectShowBookDetailDialog() {
        return false;
    }

    public final int is_collect() {
        return this.is_collect;
    }

    @Override // defpackage.ep4
    @Nullable
    public String reportInfo() {
        try {
            BannerJumpParam bannerJumpParam = this.jump_param;
            if (bannerJumpParam != null) {
                return bannerJumpParam.getReport();
            }
            return null;
        } catch (Exception unused) {
            return " ";
        }
    }

    public final void setApp_page(int i2) {
        this.app_page = i2;
    }

    public final void setBook_mark(@Nullable BookMarkInfo bookMarkInfo) {
        this.book_mark = bookMarkInfo;
    }

    public final void setEarly_access_day(int i2) {
        this.early_access_day = i2;
    }

    public final void setId(int i2) {
        this.id = i2;
    }

    public final void setJump_param(@Nullable BannerJumpParam bannerJumpParam) {
        this.jump_param = bannerJumpParam;
    }

    public final void setJump_type(int i2) {
        this.jump_type = i2;
    }

    public final void setPic(@Nullable String str) {
        this.pic = str;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    public final void set_collect(int i2) {
        this.is_collect = i2;
    }

    @Override // defpackage.ep4
    @Nullable
    public String tBookId() {
        try {
            BannerJumpParam bannerJumpParam = this.jump_param;
            if (bannerJumpParam != null) {
                return bannerJumpParam.getT_book_id();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // defpackage.ep4
    @Nullable
    public String title() {
        return this.title;
    }

    @NotNull
    public String toString() {
        int i2 = this.id;
        String str = this.title;
        String str2 = this.pic;
        String str3 = this.new_pic;
        String str4 = this.border_color;
        int i3 = this.jump_type;
        int i4 = this.app_page;
        BannerJumpParam bannerJumpParam = this.jump_param;
        BookMarkInfo bookMarkInfo = this.book_mark;
        int i5 = this.early_access_day;
        String str5 = this.pic_word;
        String str6 = this.pic_artistic_word;
        int i6 = this.play_button;
        String str7 = this.play_url;
        int i7 = this.is_collect;
        StringBuilder sbN = dv9.n(i2, "HallBannerInfo(id=", ", title=", str, ", pic=");
        dv9.x(sbN, str2, ", new_pic=", str3, ", border_color=");
        yz0.l(i3, str4, ", jump_type=", ", app_page=", sbN);
        sbN.append(i4);
        sbN.append(", jump_param=");
        sbN.append(bannerJumpParam);
        sbN.append(", book_mark=");
        sbN.append(bookMarkInfo);
        sbN.append(", early_access_day=");
        sbN.append(i5);
        sbN.append(", pic_word=");
        dv9.x(sbN, str5, ", pic_artistic_word=", str6, ", play_button=");
        y02.p(i6, ", play_url=", str7, ", is_collect=", sbN);
        return js1.k(sbN, ")", i7);
    }

    public final void updateBookId(@Nullable String bookId) {
        BannerJumpParam bannerJumpParam = this.jump_param;
        if (bannerJumpParam != null) {
            bannerJumpParam.setBook_id(bookId);
        }
    }

    public final void updateBookPic(@Nullable String bookPic) {
        BannerJumpParam bannerJumpParam = this.jump_param;
        if (bannerJumpParam != null) {
            bannerJumpParam.setBook_pic(bookPic);
        }
    }

    public final void updateBookTitle(@Nullable String bookTitle) {
        BannerJumpParam bannerJumpParam = this.jump_param;
        if (bannerJumpParam != null) {
            if (bookTitle == null) {
                bookTitle = "";
            }
            bannerJumpParam.setBook_title(bookTitle);
        }
    }

    public final void updateOnlineCountDown(long countDown) {
        try {
            BannerJumpParam bannerJumpParam = this.jump_param;
            if (bannerJumpParam != null) {
                bannerJumpParam.setOnline_count_down(countDown);
            }
        } catch (Exception e) {
            yz0.p("updateOnlineCountDown() exception ", e);
        }
    }

    @Override // defpackage.ep4
    @Nullable
    public String url() {
        try {
            BannerJumpParam bannerJumpParam = this.jump_param;
            if (bannerJumpParam != null) {
                return bannerJumpParam.getUrl();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // com.newleaf.app.android.victor.xbanner.entity.BaseBannerInfo
    @Nullable
    public String getXBannerUrl() {
        return this.pic;
    }

    public HallBannerInfo(int i2, @Nullable String str, @Nullable String str2, @NotNull String str3, @NotNull String str4, int i3, int i4, @Nullable BannerJumpParam bannerJumpParam, @Nullable BookMarkInfo bookMarkInfo, int i5, @Nullable String str5, @Nullable String str6, int i6, @Nullable String str7, int i7) {
        str3.getClass();
        str4.getClass();
        this.id = i2;
        this.title = str;
        this.pic = str2;
        this.new_pic = str3;
        this.border_color = str4;
        this.jump_type = i3;
        this.app_page = i4;
        this.jump_param = bannerJumpParam;
        this.book_mark = bookMarkInfo;
        this.early_access_day = i5;
        this.pic_word = str5;
        this.pic_artistic_word = str6;
        this.play_button = i6;
        this.play_url = str7;
        this.is_collect = i7;
    }
}
