package com.newleaf.app.android.victor.config;

import androidx.credentials.playservices.controllers.CredentialProviderBaseController;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b8\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/newleaf/app/android/victor/config/ModuleConfig;", "", "<init>", "()V", CredentialProviderBaseController.REQUEST_TAG, "", "STATIC", "BOOK_INFO", "DATA_INFO", "PAGE_LIMIT", "", "USER_TYPE_GUEST", "USER_TYPE_FACEBOOK", "USER_TYPE_GOOGLE", "USER_TYPE_EMAIL", "USER_TYPE_TIKTOK", "USER_TYPE_PHONE", "NEW_USER", "LOGIN_MODE_AUTO", "LOGIN_MODE_HAND", "BOOK_IN_POSITION", "BOOK_POSITION", "TYPE_PAYMENT_RECORD", "TYPE_UNLOCK_RECORD", "TYPE_BONUS_RECORD", "TYPE_ADS_FREE", "TYPE_RENT_RECORD", "TYPE_VIP_SUBSCRIBE", "TYPE_CHECK_IN_GIFT_PACK", "auto_unlock_cancel", "auto_unlock_enable", "BANNER_JUMP_HTML", "BANNER_JUMP_APP", "BANNER_JUMP_HTML_EXTRA", "BANNER_JUMP_H5_ACTIVITY", "BANNER_JUMP_APP_STORE", "BANNER_JUMP_APP_DETAIL", "BANNER_JUMP_APP_PLAYER", "BANNER_JUMP_APP_VIP_PAGE", "BANNER_JUMP_APP_VIP_TASK_PAGE", "BANNER_JUMP_H5_ACTIVITY_SPLASH", "BANNER_JUMP_VOTE_PAGE", "BANNER_JUMP_VOTE_PREVIOUS_WINS", "BANNER_JUMP_APP_MYLIST", "BANNER_JUMP_APP_MYCOUPONS", "BANNER_JUMP_APP_ACTOR_DETAIL", "BANNER_JUMP_APP_ACTOR_FOLLOW", "BANNER_JUMP_APP_EARN_REWARD", "BANNER_JUMP_APP_SERIES_DETAIL", "BANNER_JUMP_APP_SERIES_EDIT", "RATE_LOCATION_COLLECT", "RATE_LOCATION_WATCH", "RATE_LOCATION_PAYMENT", "RATE_LOCATION_SIGNIN", "THIRD_PAY_DO_NOTHING_BACK", "THIRD_PAY_SUCCESS", "THIRD_PAY_CANCEL", "STAGGERED_GRID_RECOMMEND_LAYOUT", "STAGGERED_GRID_TAG_LAYOUT", "STAGGERED_GRID_RANKING_LAYOUT", "STAGGERED_GRID_SIMPLE_IMAGE_LAYOUT", "STAGGERED_GRID_SERIES_COMBINE_LAYOUT", "STAGGERED_GRID_SERIES_BOOK_LIST_LAYOUT", "STAGGERED_GRID_SERIES_LIST_ITEM_LAYOUT", "STAGGERED_GRID_USER_PREFERENCE_LAYOUT", "STAGGERED_GRID_PLANT_GRASS_SERIES_ITEM_LAYOUT", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ModuleConfig {
    public static final int BANNER_JUMP_APP = 2;
    public static final int BANNER_JUMP_APP_ACTOR_DETAIL = 10;
    public static final int BANNER_JUMP_APP_ACTOR_FOLLOW = 11;
    public static final int BANNER_JUMP_APP_DETAIL = 2;
    public static final int BANNER_JUMP_APP_EARN_REWARD = 12;
    public static final int BANNER_JUMP_APP_MYCOUPONS = 9;
    public static final int BANNER_JUMP_APP_MYLIST = 8;
    public static final int BANNER_JUMP_APP_PLAYER = 3;
    public static final int BANNER_JUMP_APP_SERIES_DETAIL = 15;
    public static final int BANNER_JUMP_APP_SERIES_EDIT = 16;
    public static final int BANNER_JUMP_APP_STORE = 1;
    public static final int BANNER_JUMP_APP_VIP_PAGE = 4;
    public static final int BANNER_JUMP_APP_VIP_TASK_PAGE = 5;
    public static final int BANNER_JUMP_H5_ACTIVITY = 4;
    public static final int BANNER_JUMP_H5_ACTIVITY_SPLASH = 5;
    public static final int BANNER_JUMP_HTML = 1;
    public static final int BANNER_JUMP_HTML_EXTRA = 3;
    public static final int BANNER_JUMP_VOTE_PAGE = 6;
    public static final int BANNER_JUMP_VOTE_PREVIOUS_WINS = 7;

    @NotNull
    public static final String BOOK_INFO = "book_info";

    @NotNull
    public static final String BOOK_IN_POSITION = "book_position_whit_shelf";

    @NotNull
    public static final String BOOK_POSITION = "book_position_whit_shelf";

    @NotNull
    public static final String DATA_INFO = "data_info";

    @NotNull
    public static final ModuleConfig INSTANCE = new ModuleConfig();
    public static final int LOGIN_MODE_AUTO = 1;
    public static final int LOGIN_MODE_HAND = 2;
    public static final int NEW_USER = 1;
    public static final int PAGE_LIMIT = 15;
    public static final int RATE_LOCATION_COLLECT = 1;
    public static final int RATE_LOCATION_PAYMENT = 3;
    public static final int RATE_LOCATION_SIGNIN = 4;
    public static final int RATE_LOCATION_WATCH = 2;

    @NotNull
    public static final String REQUEST_TYPE = "requestType";
    public static final int STAGGERED_GRID_PLANT_GRASS_SERIES_ITEM_LAYOUT = 8;
    public static final int STAGGERED_GRID_RANKING_LAYOUT = 3;
    public static final int STAGGERED_GRID_RECOMMEND_LAYOUT = 1;
    public static final int STAGGERED_GRID_SERIES_BOOK_LIST_LAYOUT = 6;
    public static final int STAGGERED_GRID_SERIES_COMBINE_LAYOUT = 5;
    public static final int STAGGERED_GRID_SERIES_LIST_ITEM_LAYOUT = 7;
    public static final int STAGGERED_GRID_SIMPLE_IMAGE_LAYOUT = 4;
    public static final int STAGGERED_GRID_TAG_LAYOUT = 2;
    public static final int STAGGERED_GRID_USER_PREFERENCE_LAYOUT = 9;

    @NotNull
    public static final String STATIC = "static";
    public static final int THIRD_PAY_CANCEL = 10002;
    public static final int THIRD_PAY_DO_NOTHING_BACK = -10001;
    public static final int THIRD_PAY_SUCCESS = 10001;
    public static final int TYPE_ADS_FREE = 10000;
    public static final int TYPE_BONUS_RECORD = 3;
    public static final int TYPE_CHECK_IN_GIFT_PACK = 46;
    public static final int TYPE_PAYMENT_RECORD = 1;
    public static final int TYPE_RENT_RECORD = 10001;
    public static final int TYPE_UNLOCK_RECORD = 2;
    public static final int TYPE_VIP_SUBSCRIBE = 10002;
    public static final int USER_TYPE_EMAIL = 4;
    public static final int USER_TYPE_FACEBOOK = 2;
    public static final int USER_TYPE_GOOGLE = 3;
    public static final int USER_TYPE_GUEST = 0;
    public static final int USER_TYPE_PHONE = 7;
    public static final int USER_TYPE_TIKTOK = 5;
    public static final int auto_unlock_cancel = 0;
    public static final int auto_unlock_enable = 1;

    private ModuleConfig() {
    }
}
