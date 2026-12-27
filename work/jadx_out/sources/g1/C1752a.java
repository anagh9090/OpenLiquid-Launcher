package g1;

import a1.C0156f;
import a1.InterfaceC0151a;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.InputStream;
import java.util.ArrayDeque;

/* renamed from: g1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1752a implements X0.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21435a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f21436b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f21437c;

    public /* synthetic */ C1752a(int i6, Object obj, Object obj2) {
        this.f21435a = i6;
        this.f21436b = obj;
        this.f21437c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.io.InputStream] */
    @Override // X0.k
    public final Z0.z a(Object obj, int i6, int i7, X0.i iVar) {
        w wVar;
        boolean z5;
        s1.e eVar;
        s1.e eVar2;
        switch (this.f21435a) {
            case 0:
                Z0.z a6 = ((X0.k) this.f21436b).a(obj, i6, i7, iVar);
                if (a6 == null) {
                    return null;
                }
                return new C1755d((Resources) this.f21437c, a6);
            case 1:
                Z0.z c6 = ((i1.d) this.f21436b).c((Uri) obj, iVar);
                if (c6 == null) {
                    return null;
                }
                return r.a((InterfaceC0151a) this.f21437c, (Drawable) ((i1.c) c6).get(), i6, i7);
            default:
                InputStream inputStream = (InputStream) obj;
                if (inputStream instanceof w) {
                    wVar = (w) inputStream;
                    z5 = false;
                } else {
                    wVar = new w(inputStream, (C0156f) this.f21437c);
                    z5 = true;
                }
                ArrayDeque arrayDeque = s1.e.f23981m;
                synchronized (arrayDeque) {
                    eVar = (s1.e) arrayDeque.poll();
                    eVar2 = eVar;
                }
                if (eVar == null) {
                    eVar2 = new InputStream();
                }
                s1.e eVar3 = eVar2;
                eVar3.f23982k = wVar;
                s1.j jVar = new s1.j(eVar3);
                g2.g gVar = new g2.g(21, wVar, eVar3);
                try {
                    p pVar = (p) this.f21436b;
                    C1755d a7 = pVar.a(new g2.e(jVar, pVar.f21471d, pVar.f21470c), i6, i7, iVar, gVar);
                    eVar3.a();
                    if (z5) {
                        wVar.c();
                    }
                    return a7;
                } finally {
                }
        }
    }

    @Override // X0.k
    public final boolean b(Object obj, X0.i iVar) {
        switch (this.f21435a) {
            case 0:
                return ((X0.k) this.f21436b).b(obj, iVar);
            case 1:
                return "android.resource".equals(((Uri) obj).getScheme());
            default:
                ((p) this.f21436b).getClass();
                return true;
        }
    }

    public C1752a(Resources resources, X0.k kVar) {
        this.f21435a = 0;
        this.f21437c = resources;
        this.f21436b = kVar;
    }
}
