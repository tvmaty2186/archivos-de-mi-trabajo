package com.newleaf.app.android.victor.hall.discover;

import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b#\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%¨\u0006&"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/PvPage;", "", "sceneName", "", "pageName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getSceneName", "()Ljava/lang/String;", "setSceneName", "(Ljava/lang/String;)V", "getPageName", "setPageName", "Discover", "ForYouWatchList", "ForYouPlaylistTab", "SeeAll", "CatalogStorySeason", "StorySeasonPage", "Search", "Rank", "Genre", "MyVip", "LandingPage", "History", "Library", "PlayerNextStory", "BookDetail", "SameTag", "SameActor", "PropsInteractiveList", "ActorDetail", "WatchList", "WatchListDetail", "CreatorStudio", "Categories", "VotedTab", "DiscoverVotedTab", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PvPage {
    Discover("main_scene", "discover"),
    ForYouWatchList("main_play_scene", "for_you"),
    ForYouPlaylistTab("main_scene", "for_you"),
    SeeAll("main_scene", "view_all"),
    CatalogStorySeason("chap_play_scene", "player"),
    StorySeasonPage("main_scene", "story_season"),
    Search("main_scene", "search"),
    Rank("main_scene", "rank"),
    Genre("main_scene", "genre"),
    MyVip("main_scene", "my_vip"),
    LandingPage("main_scene", "landing_page"),
    History("main_scene", "library_play_history"),
    Library("main_scene", "library_main"),
    PlayerNextStory("chap_play_scene", "player_next_story"),
    BookDetail("chap_play_scene", "story_detail"),
    SameTag("chap_play_scene", "story_detail"),
    SameActor("chap_play_scene", "story_detail"),
    PropsInteractiveList("main_scene", "props_interactive_list"),
    ActorDetail("main_scene", "actor_info"),
    WatchList("main_scene", "watch_list"),
    WatchListDetail("main_scene", "watch_list_detail"),
    CreatorStudio("main_scene", "wl_creator_studio"),
    Categories("main_scene", "categories"),
    VotedTab("main_scene", "ranking_vote_page"),
    DiscoverVotedTab("main_scene", "discover");

    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

    @NotNull
    private String pageName;

    @NotNull
    private String sceneName;

    PvPage(String str, String str2) {
        this.sceneName = str;
        this.pageName = str2;
    }

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getPageName() {
        return this.pageName;
    }

    @NotNull
    public final String getSceneName() {
        return this.sceneName;
    }

    public final void setPageName(@NotNull String str) {
        str.getClass();
        this.pageName = str;
    }

    public final void setSceneName(@NotNull String str) {
        str.getClass();
        this.sceneName = str;
    }
}
