package com.newleaf.app.android.victor.hall.foryou.viewmodel;

import android.os.SystemClock;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.BackupInfo;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.bean.UrlTypeInfo;
import com.newleaf.app.android.victor.database.CollectRepository;
import com.newleaf.app.android.victor.database.HistoryRepository;
import com.newleaf.app.android.victor.hall.bean.ForYouResp;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.PreferenceEntryInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelInfo;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import defpackage.cd1;
import defpackage.cp3;
import defpackage.ei1;
import defpackage.f6c;
import defpackage.lf0;
import defpackage.lt8;
import defpackage.mr6;
import defpackage.ps7;
import defpackage.r32;
import defpackage.se7;
import defpackage.v10;
import defpackage.yz0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f extends com.newleaf.app.android.victor.base.mvvm.a {
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f2053h;
    public boolean k;
    public int l;
    public String m;
    public long n;
    public int t;
    public long u;
    public a v;
    public boolean z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableArrayList f2054i = new ObservableArrayList();
    public int j = 1;
    public String o = "";
    public final ps7 p = new ps7();
    public final ei1 q = new ei1(Controller.FOR_YOU);
    public final com.newleaf.app.android.victor.player.realPlayer.b r = new com.newleaf.app.android.victor.player.realPlayer.b();
    public final mr6 s = new mr6();
    public final mr6 w = new mr6();
    public final mr6 x = new mr6();
    public final cp3 y = new cp3(1);

    public static final ArrayList j(f fVar, ForYouResp forYouResp) {
        ArrayList arrayList;
        int i2;
        int iIntValue;
        Object obj;
        Object obj2;
        PlayInfo playInfo;
        PlayInfo playInfo2;
        Integer multiBit;
        fVar.getClass();
        ArrayList arrayList2 = new ArrayList();
        List<HallBookBean> lists = forYouResp.getLists();
        if (lists != null) {
            int i3 = 0;
            for (HallBookBean hallBookBean : lists) {
                if (hallBookBean.getItem_type() == 9) {
                    PreferenceEntryInfo userPreference = hallBookBean.getUserPreference();
                    if (userPreference != null) {
                        userPreference.setConvertList(com.newleaf.app.android.victor.profile.preference.a.g(userPreference.getTasteProfile(), false));
                    }
                    arrayList2.add(hallBookBean);
                } else {
                    List<PlayInfo> decodeInfo = hallBookBean.getDecodeInfo();
                    if (decodeInfo != null) {
                        arrayList = new ArrayList();
                        for (Object obj3 : decodeInfo) {
                            String playURL = ((PlayInfo) obj3).getPlayURL();
                            if (playURL != null && !StringsKt.V(playURL)) {
                                arrayList.add(obj3);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    if (arrayList != null && (!arrayList.isEmpty())) {
                        int size = arrayList.size();
                        int i4 = 0;
                        do {
                            if (i4 >= size) {
                                obj = null;
                                break;
                            }
                            obj = arrayList.get(i4);
                            i4++;
                            multiBit = ((PlayInfo) obj).getMultiBit();
                        } while ((multiBit != null ? multiBit.intValue() : 0) < 1);
                        PlayInfo playInfo3 = (PlayInfo) obj;
                        if (playInfo3 == null) {
                            playInfo3 = (PlayInfo) arrayList.get(0);
                        }
                        hallBookBean.setPlayInfo(playInfo3);
                        if (i3 < 3 && r32.z().booleanValue() && (playInfo2 = hallBookBean.getPlayInfo()) != null) {
                            playInfo2.setMultiDpi(540);
                        }
                        int size2 = arrayList.size();
                        int i5 = 0;
                        do {
                            if (i5 >= size2) {
                                obj2 = null;
                                break;
                            }
                            obj2 = arrayList.get(i5);
                            i5++;
                        } while (!Intrinsics.b(((PlayInfo) obj2).getEncode(), "H264"));
                        PlayInfo playInfo4 = (PlayInfo) obj2;
                        if (playInfo4 != null && (playInfo = hallBookBean.getPlayInfo()) != null) {
                            PlayInfo playInfo5 = hallBookBean.getPlayInfo();
                            playInfo.setBackupInfo(playInfo5 != null ? new BackupInfo(playInfo4.getPlayURL(), new UrlTypeInfo[]{f6c.w(playInfo5), f6c.w(playInfo4)}) : null);
                        }
                        if (hallBookBean.getContinue_watch() != null) {
                            hallBookBean.setStartPlayPosition(hallBookBean.getContinueWatchSec() * 1000);
                        }
                        i3++;
                    }
                    Map<String, String> jump_text_enum = forYouResp.getJump_text_enum();
                    hallBookBean.setJumpText(jump_text_enum != null ? jump_text_enum.get(hallBookBean.getJumpTextKey()) : null);
                    SeriesCombineInfo playList = hallBookBean.getPlayList();
                    List<SeriesCombineBookInfo> list = playList != null ? playList.getList() : null;
                    if (list == null) {
                        list = EmptyList.INSTANCE;
                    }
                    if (list.isEmpty()) {
                        hallBookBean.setForYouPlayListCardCandidate(false);
                        hallBookBean.setPlayListDisplayItems(EmptyList.INSTANCE);
                        hallBookBean.setPlayListSelectedIndex(0);
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj4 : list) {
                            String resolvedBookId = ((SeriesCombineBookInfo) obj4).getResolvedBookId();
                            if (resolvedBookId != null && resolvedBookId.length() != 0) {
                                arrayList3.add(obj4);
                            }
                        }
                        List<SeriesCombineBookInfo> listI0 = CollectionsKt.i0(arrayList3, new se7(15));
                        hallBookBean.setPlayListDisplayItems(listI0);
                        hallBookBean.setForYouPlayListCardCandidate(!listI0.isEmpty());
                        Iterator<SeriesCombineBookInfo> it = listI0.iterator();
                        int i6 = 0;
                        while (true) {
                            i2 = -1;
                            if (!it.hasNext()) {
                                i6 = -1;
                                break;
                            }
                            if (Intrinsics.b(it.next().getResolvedBookId(), hallBookBean.getBook_id())) {
                                break;
                            }
                            i6++;
                        }
                        Integer numValueOf = Integer.valueOf(i6);
                        if (i6 < 0) {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            Iterator<SeriesCombineBookInfo> it2 = listI0.iterator();
                            int i7 = 0;
                            while (it2.hasNext()) {
                                if (it2.next().isPlaying() == 1) {
                                    i2 = i7;
                                    break;
                                }
                                i7++;
                            }
                            Integer numValueOf2 = i2 >= 0 ? Integer.valueOf(i2) : null;
                            iIntValue = numValueOf2 != null ? numValueOf2.intValue() : 0;
                        }
                        hallBookBean.setPlayListSelectedIndex(iIntValue);
                        if (hallBookBean.getIsForYouPlayListCardCandidate()) {
                            hallBookBean.getPlayList();
                        }
                    }
                    arrayList2.add(hallBookBean);
                }
            }
        }
        return arrayList2;
    }

    public static final void k(f fVar, List list) {
        fVar.getClass();
        try {
            HallBookBean hallBookBean = (HallBookBean) CollectionsKt.firstOrNull(list);
            if (hallBookBean == null || hallBookBean.getItem_type() != 9) {
                return;
            }
            com.newleaf.app.android.victor.profile.preference.a.e("show", "for_you", null, null, 12);
        } catch (Exception e) {
            yz0.n(e, "report first preference show error: ", "ForYouViewModel");
        }
    }

    public static void l(f fVar, ForYouChannelInfo forYouChannelInfo, String str, int i2) {
        boolean z = (i2 & 1) != 0;
        boolean z2 = (i2 & 2) == 0;
        boolean z3 = (i2 & 4) == 0;
        if ((i2 & 16) != 0) {
            str = null;
        }
        String str2 = str;
        if (fVar.k) {
            return;
        }
        fVar.k = true;
        int i3 = 7;
        if (z || SystemClock.elapsedRealtime() - fVar.n >= 10000) {
            fVar.n = 0L;
            fVar.h("api/video/hall/forYouV4", new lf0(fVar, z, i3), new ForYouViewModel$getData$2(z, fVar, forYouChannelInfo, z3, str2, z2, null));
        } else {
            fVar.k = false;
            fVar.b.setValue(7);
        }
    }

    public static String m(String str, String str2) {
        if (str != null) {
            if (StringsKt.V(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        return str2;
    }

    public static HallBookBean r(HallBookBean hallBookBean, String str, String str2) {
        Object obj;
        List<SeriesCombineBookInfo> playListDisplayItems = hallBookBean.getPlayListDisplayItems();
        SeriesCombineInfo playList = hallBookBean.getPlayList();
        List<SeriesCombineBookInfo> list = playList != null ? playList.getList() : null;
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        ArrayList arrayListB0 = CollectionsKt.b0(list, playListDisplayItems);
        int size = arrayListB0.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayListB0.get(i2);
            i2++;
            HallBookBean bookInfo = ((SeriesCombineBookInfo) obj).getBookInfo();
            if (bookInfo != null && Intrinsics.b(bookInfo.getBook_id(), str) && (StringsKt.V(str2) || StringsKt.V(bookInfo.getChapter_id()) || Intrinsics.b(bookInfo.getChapter_id(), str2))) {
                break;
            }
        }
        SeriesCombineBookInfo seriesCombineBookInfo = (SeriesCombineBookInfo) obj;
        if (seriesCombineBookInfo != null) {
            return seriesCombineBookInfo.getBookInfo();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(String str) {
        str.getClass();
        ObservableArrayList observableArrayList = this.f2054i;
        int size = observableArrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            T t = observableArrayList.get(i3);
            i3++;
            int i4 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            if (Intrinsics.b(((HallBookBean) t).getBook_id(), str)) {
                CollectRepository.INSTANCE.getInstance().delCollectData(str);
                HistoryRepository.INSTANCE.getInstance().delete(str);
                observableArrayList.remove(i2);
                return;
            }
            i2 = i4;
        }
    }

    public final void o(int i2, int i3, String str) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "main_play_scene");
        yz0.t(linkedHashMapN, "_page_name", "for_you", i2, "sub_page_id");
        linkedHashMapN.put("sub_page_rank", Integer.valueOf(this.g));
        if (i3 > 0) {
            linkedHashMapN.put("duration", Integer.valueOf(i3));
        }
        lt8.a.I("m_custom_event", "sub_page_click", linkedHashMapN);
    }

    public final void p(int i2, String str) {
        this.w.setValue(Boolean.FALSE);
        h("api/video/user/addFeedbackRecords", null, new ForYouViewModel$requestFeedbackRecords$1(str, i2, this, null));
    }

    public final void q(ForYouResp forYouResp) {
        forYouResp.getClass();
        h(null, null, new ForYouViewModel$setNewData$1(this, forYouResp, null));
    }
}
