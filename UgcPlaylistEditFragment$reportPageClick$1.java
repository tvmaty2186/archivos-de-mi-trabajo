package com.newleaf.app.android.victor.profile.ugcPlayList.edit;

import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.profile.ugcPlayList.bean.UgcDraftBook;
import defpackage.dd1;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.ugcPlayList.edit.UgcPlaylistEditFragment$reportPageClick$1", f = "UgcPlaylistEditFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class UgcPlaylistEditFragment$reportPageClick$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $action;
    int label;
    final /* synthetic */ UgcPlaylistEditFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UgcPlaylistEditFragment$reportPageClick$1(String str, UgcPlaylistEditFragment ugcPlaylistEditFragment, Continuation<? super UgcPlaylistEditFragment$reportPageClick$1> continuation) {
        super(2, continuation);
        this.$action = str;
        this.this$0 = ugcPlaylistEditFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UgcPlaylistEditFragment$reportPageClick$1(this.$action, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((UgcPlaylistEditFragment$reportPageClick$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.$action;
        UgcPlaylistEditFragment ugcPlaylistEditFragment = this.this$0;
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_scene_name", "main_scene");
        linkedHashMap.put("_page_name", "wl_create_edit");
        linkedHashMap.put("_pre_page_name", ugcPlaylistEditFragment.q);
        linkedHashMap.put("watch_list_id", ugcPlaylistEditFragment.w().f2294h);
        ObservableArrayList observableArrayList = ugcPlaylistEditFragment.w().l;
        ArrayList arrayList = new ArrayList(dd1.o(observableArrayList, 10));
        int size = observableArrayList.size();
        int i2 = 0;
        while (i2 < size) {
            T t = observableArrayList.get(i2);
            i2++;
            arrayList.add(((UgcDraftBook) t).getBookId());
        }
        linkedHashMap.put("story_ids", arrayList);
        lt8.a.I("m_custom_event", "wl_create_edit_page", linkedHashMap);
        return Unit.a;
    }
}
