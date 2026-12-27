package l0;

import A4.h;
import H4.p;
import P4.r;
import android.net.Uri;
import android.view.InputEvent;
import com.bumptech.glide.e;
import n0.C1969b;
import v4.f;
import y4.InterfaceC2257c;
import z4.EnumC2273a;

/* renamed from: l0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1887b extends h implements p {

    /* renamed from: o, reason: collision with root package name */
    public int f22260o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ d f22261p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Uri f22262q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InputEvent f22263r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1887b(d dVar, Uri uri, InputEvent inputEvent, InterfaceC2257c interfaceC2257c) {
        super(interfaceC2257c);
        this.f22261p = dVar;
        this.f22262q = uri;
        this.f22263r = inputEvent;
    }

    @Override // A4.a
    public final InterfaceC2257c a(Object obj, InterfaceC2257c interfaceC2257c) {
        return new C1887b(this.f22261p, this.f22262q, this.f22263r, interfaceC2257c);
    }

    @Override // H4.p
    public final Object e(Object obj, Object obj2) {
        return ((C1887b) a((r) obj, (InterfaceC2257c) obj2)).f(f.f24398b);
    }

    @Override // A4.a
    public final Object f(Object obj) {
        EnumC2273a enumC2273a = EnumC2273a.f25177k;
        int i6 = this.f22260o;
        if (i6 != 0) {
            if (i6 == 1) {
                e.V(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            e.V(obj);
            C1969b c1969b = this.f22261p.f22267a;
            this.f22260o = 1;
            if (c1969b.c(this.f22262q, this.f22263r, this) == enumC2273a) {
                return enumC2273a;
            }
        }
        return f.f24398b;
    }
}
