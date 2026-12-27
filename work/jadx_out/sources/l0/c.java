package l0;

import A4.h;
import H4.p;
import P4.r;
import android.net.Uri;
import com.bumptech.glide.e;
import n0.C1969b;
import v4.f;
import y4.InterfaceC2257c;
import z4.EnumC2273a;

/* loaded from: classes.dex */
public final class c extends h implements p {

    /* renamed from: o, reason: collision with root package name */
    public int f22264o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ d f22265p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Uri f22266q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Uri uri, InterfaceC2257c interfaceC2257c) {
        super(interfaceC2257c);
        this.f22265p = dVar;
        this.f22266q = uri;
    }

    @Override // A4.a
    public final InterfaceC2257c a(Object obj, InterfaceC2257c interfaceC2257c) {
        return new c(this.f22265p, this.f22266q, interfaceC2257c);
    }

    @Override // H4.p
    public final Object e(Object obj, Object obj2) {
        return ((c) a((r) obj, (InterfaceC2257c) obj2)).f(f.f24398b);
    }

    @Override // A4.a
    public final Object f(Object obj) {
        EnumC2273a enumC2273a = EnumC2273a.f25177k;
        int i6 = this.f22264o;
        if (i6 != 0) {
            if (i6 == 1) {
                e.V(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            e.V(obj);
            C1969b c1969b = this.f22265p.f22267a;
            this.f22264o = 1;
            if (c1969b.d(this.f22266q, this) == enumC2273a) {
                return enumC2273a;
            }
        }
        return f.f24398b;
    }
}
