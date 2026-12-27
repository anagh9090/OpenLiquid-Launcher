package o0;

import O.n0;
import P4.C0096d;
import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n.ExecutorC1965a;
import y4.InterfaceC2257c;
import z4.EnumC2273a;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public final TopicsManager f23257a;

    public f(TopicsManager topicsManager) {
        I4.d.e(topicsManager, "mTopicsManager");
        this.f23257a = topicsManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007e A[LOOP:0: B:11:0x0078->B:13:0x007e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object c(f fVar, C1980a c1980a, InterfaceC2257c<? super C1981b> interfaceC2257c) {
        e eVar;
        int i6;
        List topics;
        Iterator it;
        long taxonomyVersion;
        long modelVersion;
        int topicId;
        if (interfaceC2257c instanceof e) {
            eVar = (e) interfaceC2257c;
            int i7 = eVar.f23256q;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                eVar.f23256q = i7 - Integer.MIN_VALUE;
                Object obj = eVar.f23254o;
                EnumC2273a enumC2273a = EnumC2273a.f25177k;
                i6 = eVar.f23256q;
                if (i6 == 0) {
                    if (i6 == 1) {
                        fVar = eVar.f23253n;
                        com.bumptech.glide.e.V(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    com.bumptech.glide.e.V(obj);
                    GetTopicsRequest a6 = fVar.a(c1980a);
                    eVar.f23253n = fVar;
                    eVar.f23256q = 1;
                    C0096d c0096d = new C0096d(com.bumptech.glide.d.D(eVar));
                    c0096d.m();
                    fVar.f23257a.getTopics(a6, new ExecutorC1965a(1), new K.d(c0096d));
                    obj = c0096d.l();
                    if (obj == enumC2273a) {
                        return enumC2273a;
                    }
                }
                GetTopicsResponse i8 = n0.i(obj);
                fVar.getClass();
                I4.d.e(i8, "response");
                ArrayList arrayList = new ArrayList();
                topics = i8.getTopics();
                it = topics.iterator();
                while (it.hasNext()) {
                    Topic j6 = n0.j(it.next());
                    taxonomyVersion = j6.getTaxonomyVersion();
                    modelVersion = j6.getModelVersion();
                    topicId = j6.getTopicId();
                    arrayList.add(new C1982c(topicId, taxonomyVersion, modelVersion));
                }
                return new C1981b(arrayList);
            }
        }
        eVar = new e(fVar, interfaceC2257c);
        Object obj2 = eVar.f23254o;
        EnumC2273a enumC2273a2 = EnumC2273a.f25177k;
        i6 = eVar.f23256q;
        if (i6 == 0) {
        }
        GetTopicsResponse i82 = n0.i(obj2);
        fVar.getClass();
        I4.d.e(i82, "response");
        ArrayList arrayList2 = new ArrayList();
        topics = i82.getTopics();
        it = topics.iterator();
        while (it.hasNext()) {
        }
        return new C1981b(arrayList2);
    }

    public GetTopicsRequest a(C1980a c1980a) {
        GetTopicsRequest.Builder adsSdkName;
        GetTopicsRequest build;
        I4.d.e(c1980a, "request");
        adsSdkName = n0.e().setAdsSdkName("com.google.android.gms.ads");
        build = adsSdkName.build();
        I4.d.d(build, "Builder()\n            .s…ame)\n            .build()");
        return build;
    }

    public Object b(C1980a c1980a, InterfaceC2257c<? super C1981b> interfaceC2257c) {
        return c(this, c1980a, interfaceC2257c);
    }
}
