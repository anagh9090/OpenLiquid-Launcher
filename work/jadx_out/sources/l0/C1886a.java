package l0;

import A4.h;
import H4.p;
import P4.r;
import com.bumptech.glide.e;
import n0.C1969b;
import v4.f;
import y4.InterfaceC2257c;
import z4.EnumC2273a;

/* renamed from: l0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1886a extends h implements p {

    /* renamed from: o, reason: collision with root package name */
    public int f22258o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ d f22259p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1886a(d dVar, InterfaceC2257c interfaceC2257c) {
        super(interfaceC2257c);
        this.f22259p = dVar;
    }

    @Override // A4.a
    public final InterfaceC2257c a(Object obj, InterfaceC2257c interfaceC2257c) {
        return new C1886a(this.f22259p, interfaceC2257c);
    }

    @Override // H4.p
    public final Object e(Object obj, Object obj2) {
        return ((C1886a) a((r) obj, (InterfaceC2257c) obj2)).f(f.f24398b);
    }

    @Override // A4.a
    public final Object f(Object obj) {
        EnumC2273a enumC2273a = EnumC2273a.f25177k;
        int i6 = this.f22258o;
        if (i6 != 0) {
            if (i6 == 1) {
                e.V(obj);
                return obj;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        e.V(obj);
        C1969b c1969b = this.f22259p.f22267a;
        this.f22258o = 1;
        Object b2 = c1969b.b(this);
        if (b2 == enumC2273a) {
            return enumC2273a;
        }
        return b2;
    }
}
