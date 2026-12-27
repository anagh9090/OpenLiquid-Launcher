package O;

import android.view.View;
import android.view.ViewGroup;
import y4.InterfaceC2257c;
import z4.EnumC2273a;

/* loaded from: classes.dex */
public final class W extends A4.a implements H4.p, I4.c {

    /* renamed from: l, reason: collision with root package name */
    public final int f2223l;

    /* renamed from: m, reason: collision with root package name */
    public int f2224m;

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f2225n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ View f2226o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(View view, InterfaceC2257c interfaceC2257c) {
        super(interfaceC2257c);
        this.f2226o = view;
        if (interfaceC2257c != null && interfaceC2257c.getContext() != y4.i.f25139k) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
        this.f2223l = 2;
    }

    @Override // A4.a
    public final InterfaceC2257c a(Object obj, InterfaceC2257c interfaceC2257c) {
        W w5 = new W(this.f2226o, interfaceC2257c);
        w5.f2225n = obj;
        return w5;
    }

    @Override // I4.c
    public final int b() {
        return this.f2223l;
    }

    @Override // H4.p
    public final Object e(Object obj, Object obj2) {
        return ((W) a((N4.c) obj, (InterfaceC2257c) obj2)).f(v4.f.f24398b);
    }

    @Override // A4.a
    public final Object f(Object obj) {
        Object obj2;
        Object obj3 = EnumC2273a.f25177k;
        int i6 = this.f2224m;
        View view = this.f2226o;
        if (i6 != 0) {
            Object obj4 = v4.f.f24398b;
            if (i6 != 1) {
                if (i6 == 2) {
                    com.bumptech.glide.e.V(obj);
                    return obj4;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            N4.c cVar = (N4.c) this.f2225n;
            com.bumptech.glide.e.V(obj);
            if (view instanceof ViewGroup) {
                this.f2225n = null;
                this.f2224m = 2;
                cVar.getClass();
                C0091y c0091y = new C0091y(new V(0, (ViewGroup) view));
                if (!c0091y.f2295l.hasNext()) {
                    obj2 = obj4;
                } else {
                    cVar.f2192m = c0091y;
                    cVar.f2190k = 2;
                    cVar.f2193n = this;
                    obj2 = obj3;
                }
                if (obj2 != obj3) {
                    obj2 = obj4;
                }
                if (obj2 == obj3) {
                    return obj3;
                }
            }
            return obj4;
        }
        com.bumptech.glide.e.V(obj);
        N4.c cVar2 = (N4.c) this.f2225n;
        this.f2225n = cVar2;
        this.f2224m = 1;
        cVar2.f2191l = view;
        cVar2.f2190k = 3;
        cVar2.f2193n = this;
        return obj3;
    }

    @Override // y4.InterfaceC2257c
    public final y4.h getContext() {
        return y4.i.f25139k;
    }

    @Override // A4.a
    public final String toString() {
        if (this.f164k == null) {
            I4.h.f1742a.getClass();
            String a6 = I4.i.a(this);
            I4.d.d(a6, "renderLambdaToString(...)");
            return a6;
        }
        return super.toString();
    }
}
