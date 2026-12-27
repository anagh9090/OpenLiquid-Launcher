package o0;

import y4.InterfaceC2257c;

/* loaded from: classes.dex */
public final class e extends A4.c {

    /* renamed from: n, reason: collision with root package name */
    public f f23253n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f23254o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ f f23255p;

    /* renamed from: q, reason: collision with root package name */
    public int f23256q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, InterfaceC2257c interfaceC2257c) {
        super(interfaceC2257c);
        this.f23255p = fVar;
    }

    @Override // A4.a
    public final Object f(Object obj) {
        this.f23254o = obj;
        this.f23256q |= Integer.MIN_VALUE;
        return f.c(this.f23255p, null, this);
    }
}
