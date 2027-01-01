package com.crazymaple.reelshort.common.catalogmanager;

import com.crazymaple.reelshort.common.bean.BookCatalog;
import com.crazymaple.reelshort.common.bean.BookCatalogsEntity;
import com.crazymaple.reelshort.common.bean.BookInfoEntity;
import com.crazymaple.reelshort.common.bean.BookVolumeEntity;
import com.newleaf.app.android.victor.base.BaseResp;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rv;
import defpackage.v10;
import defpackage.ws1;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.common.catalogmanager.ComicCatalogManagerImpl$getCatalogByNet$2$invokeSuspend$$inlined$runOnMain$1", f = "ComicCatalogManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class ComicCatalogManagerImpl$getCatalogByNet$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Integer $pageIndex$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    final /* synthetic */ Function2 $successCallback$inlined;
    final /* synthetic */ String $volumeId$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComicCatalogManagerImpl$getCatalogByNet$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, a aVar, String str, Integer num, BaseResp baseResp, Function2 function2) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$volumeId$inlined = str;
        this.$pageIndex$inlined = num;
        this.$resp$inlined = baseResp;
        this.$successCallback$inlined = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ComicCatalogManagerImpl$getCatalogByNet$2$invokeSuspend$$inlined$runOnMain$1 comicCatalogManagerImpl$getCatalogByNet$2$invokeSuspend$$inlined$runOnMain$1 = new ComicCatalogManagerImpl$getCatalogByNet$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$volumeId$inlined, this.$pageIndex$inlined, this.$resp$inlined, this.$successCallback$inlined);
        comicCatalogManagerImpl$getCatalogByNet$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return comicCatalogManagerImpl$getCatalogByNet$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ComicCatalogManagerImpl$getCatalogByNet$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<BookVolumeEntity> volumeList;
        BookVolumeEntity bookVolumeEntity;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        a aVar = this.this$0;
        String volumeId = this.$volumeId$inlined;
        Integer num = this.$pageIndex$inlined;
        BookCatalogsEntity bookCatalogsEntity = (BookCatalogsEntity) this.$resp$inlined.data;
        String str = aVar.c;
        HashMap map = aVar.d;
        BookInfoEntity bookInfo = bookCatalogsEntity != null ? bookCatalogsEntity.getBookInfo() : null;
        if (bookInfo != null) {
            BookInfoEntity bookInfoEntity = (BookInfoEntity) aVar.b;
            if (bookInfoEntity != null && bookInfoEntity.getMenuVersion() != bookInfo.getMenuVersion()) {
                map.clear();
                BookInfoEntity bookInfoEntity2 = (BookInfoEntity) aVar.b;
                Integer numValueOf = bookInfoEntity2 != null ? Integer.valueOf(bookInfoEntity2.getMenuVersion()) : null;
                rv.S(str, "ComicCatalogManagerImpl  Catalog change clear cacheoldVersion=" + numValueOf + "  newVersion=" + bookInfo.getMenuVersion());
            }
            aVar.b = bookInfo;
        }
        List<BookCatalog> chaptersInfo = bookCatalogsEntity != null ? bookCatalogsEntity.getChaptersInfo() : null;
        if (chaptersInfo != null) {
            int currentPage = 1;
            if (!chaptersInfo.isEmpty()) {
                if (volumeId == null) {
                    volumeId = (bookInfo == null || (volumeList = bookInfo.getVolumeList()) == null || (bookVolumeEntity = (BookVolumeEntity) CollectionsKt.R(0, volumeList)) == null) ? null : bookVolumeEntity.getVolumeId();
                }
                if (num != null) {
                    currentPage = num.intValue();
                } else if (bookInfo != null) {
                    currentPage = bookInfo.getCurrentPage();
                }
                boolean zContainsKey = map.containsKey(volumeId);
                StringBuilder sbL = v10.l(currentPage, "ComicCatalogManagerImpl  getCatalogByNet firstVolumeId=", volumeId, "   realPage=", "   firstVolumeId list hasCache=");
                sbL.append(zContainsKey);
                rv.S(str, sbL.toString());
                if (volumeId != null && volumeId.length() > 0) {
                    HashMap map2 = (HashMap) map.get(volumeId);
                    if (map2 != null) {
                        map2.put(Integer.valueOf(currentPage), chaptersInfo);
                    } else {
                        map.put(volumeId, kotlin.collections.b.f(new Pair(Integer.valueOf(currentPage), chaptersInfo)));
                    }
                }
            }
        }
        Function2 function2 = this.$successCallback$inlined;
        if (function2 != null) {
            BookCatalogsEntity bookCatalogsEntity2 = (BookCatalogsEntity) this.$resp$inlined.data;
            BookInfoEntity bookInfo2 = bookCatalogsEntity2 != null ? bookCatalogsEntity2.getBookInfo() : null;
            BookCatalogsEntity bookCatalogsEntity3 = (BookCatalogsEntity) this.$resp$inlined.data;
            function2.invoke(bookInfo2, bookCatalogsEntity3 != null ? bookCatalogsEntity3.getChaptersInfo() : null);
        }
        return Unit.a;
    }
}
