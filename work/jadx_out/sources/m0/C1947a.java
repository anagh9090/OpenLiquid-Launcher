package m0;

import A4.h;
import H4.p;
import P4.r;
import com.bumptech.glide.e;
import o0.C1980a;
import v4.f;
import y4.InterfaceC2257c;
import z4.EnumC2273a;

/* renamed from: m0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1947a extends h implements p {

    /* renamed from: o, reason: collision with root package name */
    public int f22665o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1948b f22666p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1980a f22667q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1947a(C1948b c1948b, C1980a c1980a, InterfaceC2257c interfaceC2257c) {
        super(interfaceC2257c);
        this.f22666p = c1948b;
        this.f22667q = c1980a;
    }

    @Override // A4.a
    public final InterfaceC2257c a(Object obj, InterfaceC2257c interfaceC2257c) {
        return new C1947a(this.f22666p, this.f22667q, interfaceC2257c);
    }

    @Override // H4.p
    public final Object e(Object obj, Object obj2) {
        return ((C1947a) a((r) obj, (InterfaceC2257c) obj2)).f(f.f24398b);
    }

    @Override // A4.a
    public final Object f(Object obj) {
        EnumC2273a enumC2273a = EnumC2273a.f25177k;
        int i6 = this.f22665o;
        if (i6 != 0) {
            if (i6 == 1) {
                e.V(obj);
                return obj;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        e.V(obj);
        o0.f fVar = this.f22666p.f22668a;
        this.f22665o = 1;
        Object b2 = fVar.b(this.f22667q, this);
        if (b2 == enumC2273a) {
            return enumC2273a;
        }
        return b2;
    }
}
