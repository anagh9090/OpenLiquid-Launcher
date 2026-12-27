package Z0;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* renamed from: Z0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0145a extends WeakReference {

    /* renamed from: a, reason: collision with root package name */
    public final r f4191a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f4192b;

    /* renamed from: c, reason: collision with root package name */
    public z f4193c;

    public C0145a(r rVar, s sVar, ReferenceQueue referenceQueue) {
        super(sVar, referenceQueue);
        s1.f.c(rVar, "Argument must not be null");
        this.f4191a = rVar;
        boolean z5 = sVar.f4307k;
        this.f4193c = null;
        this.f4192b = z5;
    }
}
