package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
@Deprecated
/* loaded from: classes.dex */
public class ReflectiveGenericLifecycleObserver implements p {

    /* renamed from: k, reason: collision with root package name */
    public final q f6269k;

    /* renamed from: l, reason: collision with root package name */
    public final C0198a f6270l;

    public ReflectiveGenericLifecycleObserver(q qVar) {
        this.f6269k = qVar;
        C0200c c0200c = C0200c.f6277c;
        Class<?> cls = qVar.getClass();
        C0198a c0198a = (C0198a) c0200c.f6278a.get(cls);
        this.f6270l = c0198a == null ? c0200c.a(cls, null) : c0198a;
    }

    @Override // androidx.lifecycle.p
    public final void a(r rVar, EnumC0209l enumC0209l) {
        HashMap hashMap = this.f6270l.f6273a;
        List list = (List) hashMap.get(enumC0209l);
        q qVar = this.f6269k;
        C0198a.a(list, rVar, enumC0209l, qVar);
        C0198a.a((List) hashMap.get(EnumC0209l.ON_ANY), rVar, enumC0209l, qVar);
    }
}
